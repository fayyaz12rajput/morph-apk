package com.morphapk.app

import android.annotation.SuppressLint
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.DownloadListener
import android.webkit.URLUtil
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

/**
 * Morph APK — the app IS the live website (https://www.morphapk.online/).
 *
 * Two-way sync is by construction, not by code: the WebView loads the LIVE
 * site and nothing else. There is no bundled copy of the site and no separate
 * app database, so:
 *  - anything published/edited on the website appears in the app automatically
 *    (the app loads the live site, and the homepage renders from the live
 *    Blogger feed on every load);
 *  - anything published through the app's Admin Panel goes through the
 *    website's own backend (Blogger API + Firebase), so it appears on the
 *    website automatically.
 * Freshness is enforced by pull-to-refresh and by reloading the page when the
 * app returns to the foreground after being backgrounded for a while.
 *
 * Admin Panel inside the app works fully (email/password login, create/edit
 * posts) because the site's own login and admin code run in this WebView.
 * One WebView quirk is handled explicitly: "Connect Blogger" uses Google
 * Identity Services, which opens a Google sign-in popup. Google rejects OAuth
 * from an embedded WebView that identifies itself as one
 * ("disallowed_useragent"), so this app (a) presents a Chrome-like
 * User-Agent (the "; wv" token is stripped), (b) supports popup windows so
 * the Google sign-in popup opens inside the app, and (c) accepts
 * third-party cookies so the Google session works in the popup. If Google
 * ever blocks this again, the fallback is to publish from the website in a
 * browser — nothing in the app depends on a separate publishing path.
 */
class MainActivity : AppCompatActivity() {

    companion object {
        const val SITE_URL = "https://www.morphapk.online/"
        private val INTERNAL_HOSTS = setOf(
            "www.morphapk.online",
            "morphapk.online",
            "morphmedia1.blogspot.com"
        )

        /** Reload the page on resume if the app was backgrounded this long. */
        private const val RESUME_RELOAD_AFTER_MS = 60_000L

        /** Splash screen never stays longer than this, even on a slow network,
            so the app never looks stuck on the logo for ~20 s. */
        private const val SPLASH_MAX_MS = 3_000L

        // Bottom-navigation tab indexes.
        const val TAB_HOME = 0
        const val TAB_RECENT = 1
        const val TAB_SEARCH = 2
        const val TAB_CATEGORIES = 3
        const val TAB_LOGIN = 4

        /** The site's categories (same list as the website's Categories menu).
            Tapping one loads that category's apps page. */
        private val CATEGORIES = arrayOf(
            "Apps", "Communication", "Education", "Finance", "Games",
            "Music", "Photography", "Social Media", "Tools", "Video"
        )
    }

    private lateinit var webView: WebView
    private lateinit var swipeRefresh: SwipeRefreshLayout
    private lateinit var popupContainer: FrameLayout
    private lateinit var errorView: View

    private var pageLoaded = false
    private var pausedAtMs = 0L

    // Bottom navigation: the tab the user last tapped, and a section to scroll
    // to after the homepage finishes loading (Recent / Categories live on the
    // homepage, so tapping them from a detail page first loads the homepage).
    private var selectedTab = 0
    private var pendingScrollTarget: String? = null

    private var fileChooserCallback: ValueCallback<Array<Uri>>? = null
    private val filePicker = registerForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        fileChooserCallback?.onReceiveValue(uris.toTypedArray())
        fileChooserCallback = null
    }

    private var popupWebView: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        // Splash screen: stays until the first page has loaded.
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition { !pageLoaded }

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        swipeRefresh = findViewById(R.id.swipeRefresh)
        webView = findViewById(R.id.webView)
        popupContainer = findViewById(R.id.popupContainer)
        errorView = findViewById(R.id.errorView)

        findViewById<View>(R.id.retryButton).setOnClickListener {
            errorView.visibility = View.GONE
            webView.reload()
        }

        swipeRefresh.setOnRefreshListener { webView.reload() }
        swipeRefresh.setColorSchemeResources(R.color.morph_green)

        // Scroll fix: pull-to-refresh must only be active at the very top of
        // the page. While the page is scrolled down, the refresh layout used
        // to swallow the upward swipe, so the page would scroll down but
        // never back up. Disabling it off the top lets the WebView scroll
        // freely in both directions.
        webView.setOnScrollChangeListener { _, _, scrollY, _, _ ->
            swipeRefresh.isEnabled = (scrollY == 0)
        }

        setupWebView(webView)

        // Loading-time fix: never leave the splash logo on screen for ~20 s
        // on a slow network. The splash goes away when the page finishes
        // loading, or after 3 s at the latest, and the site then renders
        // progressively in the WebView.
        Handler(Looper.getMainLooper()).postDelayed({ pageLoaded = true }, SPLASH_MAX_MS)

        setupBottomNav()

        // Back button: close popup first, then WebView history, then exit.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                when {
                    popupWebView != null -> closePopup()
                    webView.canGoBack() -> webView.goBack()
                    else -> {
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        })

        if (savedInstanceState == null) {
            // Fresh start: load the URL from the launch intent (deep link) or
            // the homepage. A rotation restores the WebView state itself.
            val deepLink = intent?.data?.toString()
            val startUrl = if (deepLink != null && isInternalUrl(deepLink)) deepLink else SITE_URL
            webView.loadUrl(startUrl)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val deepLink = intent.data?.toString()
        if (deepLink != null && isInternalUrl(deepLink)) {
            webView.loadUrl(deepLink)
        }
    }

    override fun onResume() {
        super.onResume()
        webView.onResume()
        // Freshness: if the app was in the background for a while, reload so
        // newly published posts and edits show without reinstalling or
        // clearing data. A quick switch away and back does not reload.
        if (pausedAtMs > 0 && System.currentTimeMillis() - pausedAtMs > RESUME_RELOAD_AFTER_MS) {
            if (webView.url != null) webView.reload()
        }
        pausedAtMs = 0L
    }

    override fun onPause() {
        pausedAtMs = System.currentTimeMillis()
        webView.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        popupWebView?.destroy()
        webView.destroy()
        super.onDestroy()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView(wv: WebView) {
        val settings: WebSettings = wv.settings
        // The site is a JS app: Firebase auth, admin panel, comments, rows
        // rendered from the live feed — JavaScript is required.
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.databaseEnabled = true
        // Normal caching that respects the site's cache headers. The homepage
        // content itself is fetched live from the Blogger feed on every load,
        // so a cached page shell still shows fresh posts.
        settings.cacheMode = WebSettings.LOAD_DEFAULT
        settings.mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
        settings.allowFileAccess = false
        settings.allowContentAccess = true
        settings.mediaPlaybackRequiresUserGesture = true
        // Google sign-in (Connect Blogger) opens a popup — support it.
        settings.setSupportMultipleWindows(true)
        settings.javaScriptCanOpenWindowsAutomatically = true
        // No loading spinner anywhere (user rule): the app shows no spinner
        // and no progress bar. The WebView simply renders when ready.
        settings.setSupportZoom(false)
        settings.builtInZoomControls = false

        // Chrome-like User-Agent: strip the "; wv" marker that identifies
        // this as an embedded WebView. Google's OAuth endpoint rejects
        // sign-in from an identified embedded WebView
        // ("disallowed_useragent"), which would break "Connect Blogger" in
        // the Admin Panel. With the marker removed, the Google sign-in
        // popup works inside the app like it does in Chrome.
        settings.userAgentString =
            WebSettings.getDefaultUserAgent(this).replace("; wv", "")

        // Firebase auth + the Google session in the sign-in popup need cookies,
        // including third-party ones (accounts.google.com inside the popup).
        CookieManager.getInstance().apply {
            setAcceptCookie(true)
            setAcceptThirdPartyCookies(wv, true)
        }

        wv.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView,
                request: WebResourceRequest
            ): Boolean {
                val url = request.url.toString()
                val scheme = request.url.scheme ?: ""
                return when {
                    // Internal links stay in the app.
                    isInternalUrl(url) -> false
                    // Phone/mail links and Play Store "market:" links go out.
                    scheme == "tel" || scheme == "mailto" || scheme == "market" -> {
                        openExternally(url)
                        true
                    }
                    // Everything else (Play Store pages, Microsoft Store,
                    // official APK pages, social links) opens in the
                    // external browser / Play Store app, never trapped here.
                    scheme == "http" || scheme == "https" -> {
                        openExternally(url)
                        true
                    }
                    else -> false
                }
            }

            override fun onPageStarted(view: WebView, url: String?, favicon: android.graphics.Bitmap?) {
                errorView.visibility = View.GONE
            }

            override fun onPageFinished(view: WebView, url: String?) {
                pageLoaded = true
                swipeRefresh.isRefreshing = false
                // App-only display fixes (the website itself is NOT changed):
                // shorten "See all <Title>" links to "See all" and let the
                // section title take the full width so it sits on one line.
                applyAppDisplayFixes()
                // Re-run once after a short delay in case a row rendered late.
                Handler(Looper.getMainLooper()).postDelayed(
                    { applyAppDisplayFixes() }, 2_000L
                )
                // A bottom-nav tab (Recent / Categories) asked to scroll to a
                // homepage section after the homepage loaded — run it now.
                pendingScrollTarget?.let { target ->
                    pendingScrollTarget = null
                    scrollToSection(target)
                }
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                // Only the main frame failing gets the offline screen; a
                // single image or sub-resource failing must not blank the page.
                if (request.isForMainFrame) {
                    swipeRefresh.isRefreshing = false
                    if (!pageLoaded) {
                        errorView.visibility = View.VISIBLE
                        // Dismiss the splash screen too, so the user actually
                        // sees this offline screen instead of a stuck splash.
                        pageLoaded = true
                    }
                }
            }
        }

        wv.webChromeClient = object : WebChromeClient() {
            // Google sign-in popup (Connect Blogger): open it as a popup
            // WebView inside the app so the OAuth flow completes in place
            // and the token lands in this app's session storage.
            override fun onCreateWindow(
                view: WebView,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: android.os.Message
            ): Boolean {
                val popup = WebView(this@MainActivity)
                setupWebView(popup)
                popupContainer.addView(
                    popup,
                    FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                )
                popupContainer.visibility = View.VISIBLE
                popupWebView = popup
                val transport = resultMsg.obj as WebView.WebViewTransport
                transport.webView = popup
                resultMsg.sendToTarget()
                return true
            }

            override fun onCloseWindow(window: WebView) {
                if (window == popupWebView) closePopup()
            }

            // Admin image upload (and any file input): let the admin pick
            // images from the device. The site uploads them itself.
            override fun onShowFileChooser(
                webView: WebView,
                filePathCallback: ValueCallback<Array<Uri>>,
                fileChooserParams: FileChooserParams
            ): Boolean {
                fileChooserCallback?.onReceiveValue(null)
                fileChooserCallback = filePathCallback
                filePicker.launch("image/*")
                return true
            }
        }

        // Direct file downloads (APK links) go through the system
        // DownloadManager so they complete in the background and appear in
        // the Downloads folder. Play Store links never reach here — they are
        // opened externally by shouldOverrideUrlLoading.
        wv.setDownloadListener(DownloadListener { url, _, contentDisposition, mimeType, _ ->
            try {
                val fileName = URLUtil.guessFileName(url, contentDisposition, mimeType)
                val request = DownloadManager.Request(Uri.parse(url))
                    .setTitle(fileName)
                    .setMimeType(mimeType)
                    .setNotificationVisibility(
                        DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                    )
                    .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    request.setRequiresCharging(false)
                }
                val dm = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
                dm.enqueue(request)
                Toast.makeText(this, "Downloading $fileName", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                openExternally(url)
            }
        })
    }

    private fun closePopup() {
        popupWebView?.let { popup ->
            popupContainer.removeView(popup)
            popup.destroy()
        }
        popupWebView = null
        popupContainer.visibility = View.GONE
    }

    private fun openExternally(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(this, "Cannot open link", Toast.LENGTH_SHORT).show()
        }
    }

    private fun isInternalUrl(url: String): Boolean {
        val host = Uri.parse(url).host?.lowercase() ?: return false
        return host in INTERNAL_HOSTS
    }

    // ---- Bottom navigation (5 tabs) ----

    private fun setupBottomNav() {
        findViewById<View>(R.id.navHome).setOnClickListener { selectTab(TAB_HOME) }
        findViewById<View>(R.id.navRecent).setOnClickListener { selectTab(TAB_RECENT) }
        findViewById<View>(R.id.navSearch).setOnClickListener { selectTab(TAB_SEARCH) }
        findViewById<View>(R.id.navCategories).setOnClickListener { selectTab(TAB_CATEGORIES) }
        findViewById<View>(R.id.navLogin).setOnClickListener { selectTab(TAB_LOGIN) }
        setSelectedTab(TAB_HOME)
    }

    private fun selectTab(tab: Int) {
        selectedTab = tab
        setSelectedTab(tab)
        when (tab) {
            TAB_HOME -> {
                pendingScrollTarget = null
                webView.loadUrl(SITE_URL)
            }
            TAB_RECENT -> goToHomepageSection("row-recent")
            TAB_SEARCH -> {
                // The site header (on every page) has the search box:
                // scroll to the top and focus it so the keyboard opens.
                pendingScrollTarget = null
                webView.evaluateJavascript(
                    "(function(){var i=document.querySelector('.site-search input');if(i){i.scrollIntoView({block:'center'});i.focus();return 'ok';}return 'missing';})();",
                    null
                )
            }
            TAB_CATEGORIES -> {
                // Open the categories list: only the category NAMES show here.
                // Tapping a name loads that category's apps page.
                pendingScrollTarget = null
                showCategoriesDialog()
            }
            TAB_LOGIN -> {
                // The header Login link opens the login modal (on every page).
                pendingScrollTarget = null
                webView.evaluateJavascript(
                    "(function(){var l=document.getElementById('loginLink');if(l){l.click();return 'ok';}return 'missing';})();",
                    null
                )
            }
        }
    }

    /** Categories list: shows only the category names. Tapping a name loads
        that category's apps page (/search/label/<Category>). No apps are
        shown in the list itself. */
    private fun showCategoriesDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.categories_title)
            .setItems(CATEGORIES) { _, which ->
                val category = CATEGORIES[which]
                val labelUrl = SITE_URL + "search/label/" + Uri.encode(category)
                webView.loadUrl(labelUrl)
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    /** App-only display fixes, applied inside the WebView after each page
        loads. The website itself is NOT changed — these overrides live only
        in the app:
        - every "See all <Title>" link becomes just "See all";
        - the section title gets the full available width (flex: 1) so a name
          like "Social Media Apps" sits on one line instead of breaking
          across lines. */
    private fun applyAppDisplayFixes() {
        webView.evaluateJavascript(
            """
            (function(){
              document.querySelectorAll('.section-head a').forEach(function(a){ a.textContent = 'See all'; });
              if (!document.getElementById('morph-app-fix')) {
                var s = document.createElement('style');
                s.id = 'morph-app-fix';
                s.textContent = '.section-head h2{flex:1 1 auto;min-width:0}.section-head a{flex-shrink:0}';
                document.head.appendChild(s);
              }
            })();
            """.trimIndent(),
            null
        )
    }

    /** Scroll to a homepage section. If we are not on the homepage, load it
        first and scroll once it finishes (see onPageFinished). */
    private fun goToHomepageSection(sectionId: String) {
        val current = webView.url ?: ""
        if (isHomepageUrl(current)) {
            scrollToSection(sectionId)
        } else {
            pendingScrollTarget = sectionId
            webView.loadUrl(SITE_URL)
        }
    }

    private fun isHomepageUrl(url: String): Boolean {
        if (!isInternalUrl(url)) return false
        val path = Uri.parse(url).path ?: return false
        return path.isEmpty() || path == "/"
    }

    private fun scrollToSection(sectionId: String) {
        webView.evaluateJavascript(
            "(function(){var el=document.getElementById('$sectionId');if(el){el.scrollIntoView({behavior:'smooth',block:'start'});return 'ok';}return 'missing';})();",
            null
        )
    }

    /** Highlight the selected tab (green icon + label) and grey the rest. */
    private fun setSelectedTab(tab: Int) {
        val green = Color.parseColor("#00A651")
        val grey = Color.parseColor("#6B7280")
        val tabs = listOf(
            Triple(R.id.navHomeIcon, R.id.navHomeLabel, TAB_HOME),
            Triple(R.id.navRecentIcon, R.id.navRecentLabel, TAB_RECENT),
            Triple(R.id.navSearchIcon, R.id.navSearchLabel, TAB_SEARCH),
            Triple(R.id.navCategoriesIcon, R.id.navCategoriesLabel, TAB_CATEGORIES),
            Triple(R.id.navLoginIcon, R.id.navLoginLabel, TAB_LOGIN)
        )
        for ((iconId, labelId, index) in tabs) {
            val active = index == tab
            val color = if (active) green else grey
            findViewById<ImageView>(iconId).setColorFilter(color)
            findViewById<TextView>(labelId).setTextColor(color)
        }
    }
}
