# Morph APK — Blogger Template: Build Note

**Blog:** Morph APK — https://morphmedia1.blogspot.com (Blogger account: mfayyazrajput1@gmail.com)
**Template file:** [morph-apk-template.xml](sandbox://workspace/morph-apk/morph-apk-template.xml)
**Status:** Built 2026-12-06. **NOT applied to the live blog yet** — this file must be installed by hand (see §1) and the placeholders in §2 must be filled first.
**Design:** Original code, inspired by the *layout pattern* of Uptodown (featured slider, app rows, app detail page, old versions list). No Uptodown text, images or code were copied.
**Full replacement:** this template replaces the old Morph Media template completely. No old branding, colors or layout are carried over. The blog's posts were not touched.

---

## 1. How to install the template in Blogger

1. In the Blogger dashboard (Morph APK blog), go to **Theme**.
2. Click **Customize → Edit HTML** (or the "Edit HTML" option on the theme page).
3. Select all existing code, delete it, and paste the full contents of `morph-apk-template.xml`.
4. Click **Save theme**. If Blogger reports an error, check the message — the file was verified as well-formed XML, but Blogger also validates its own tags (see §9 if a label filter is rejected).
5. After installing, set **Settings → Posts → "Show at most"** to **50 or 100 posts on the main page**. Blogger only sends a limited number of posts to the homepage per render; the template's JavaScript tops rows up from the public JSON feed, but a higher limit makes the server-rendered homepage fuller (better for SEO and AdSense).
6. Create the static pages the footer links to: **Pages → New page** — About, Contact, Privacy Policy, Terms of Service, DMCA / Disclaimer. Their URLs must be `/p/about.html`, `/p/contact.html`, `/p/privacy-policy.html`, `/p/terms.html`, `/p/dmca.html` (Blogger creates these addresses automatically from the page titles).
7. Set the favicon: **Settings → Favicon** → upload `morph-apk-icon.webp` (if Blogger rejects webp, convert it to PNG first). The template also has a `FAVICON_URL_TO_REPLACE` link as a backup.

## 2. Placeholders — replace ALL of these before the site works fully

| Placeholder | Where it goes | How to get the value |
|---|---|---|
| `LOGO_URL_TO_REPLACE` | Header logo image + template header comment | Upload `morph-apk-logo.webp` to the blog (create a draft post, insert the image, copy its URL) or any image host, then paste the direct image URL |
| `LOGO_ICON_URL_TO_REPLACE` | Fallback app icon on cards/slides/app page + favicon backup | Upload `morph-apk-icon.webp` the same way, paste its URL |
| `FAVICON_URL_TO_REPLACE` | `<link rel="icon">` in `<head>` | Same hosted icon URL as above |
| `FIREBASE_WEB_API_KEY_TO_REPLACE` | `MORPH_CONFIG.firebaseConfig.apiKey` | Firebase console → your project → Project settings → "Your apps" → Web app → config. **Do NOT use the New Flex Android API key**: it is restricted to Android apps and will not work on the web. Create a **Web app** in the Firebase project (a new Firebase project just for this website is cleanest) and paste its web config values |
| `FIREBASE_AUTH_DOMAIN_TO_REPLACE` | `firebaseConfig.authDomain` | Same web config |
| `FIREBASE_PROJECT_ID_TO_REPLACE` | `firebaseConfig.projectId` | Same web config |
| `FIREBASE_STORAGE_BUCKET_TO_REPLACE` | `firebaseConfig.storageBucket` | Same web config |
| `FIREBASE_MESSAGING_SENDER_ID_TO_REPLACE` | `firebaseConfig.messagingSenderId` | Same web config |
| `FIREBASE_APP_ID_TO_REPLACE` | `firebaseConfig.appId` | Same web config |
| `BLOGGER_OAUTH_CLIENT_ID_TO_REPLACE` | `MORPH_CONFIG.bloggerOAuthClientId` | Google Cloud Console → create/select a project → enable **Blogger API v3** → Credentials → Create **OAuth client ID (Web application)** → Authorized JavaScript origins: `https://morphmedia1.blogspot.com` → paste the Client ID. (See §5.) No client secret is used or stored in the template |
| `ADMIN_EMAIL_TO_CONFIGURE` | `MORPH_CONFIG.adminEmailsBootstrap` | The admin Gmail — already collected separately through the Secure Vault. **Do not paste passwords anywhere in the template.** Once the first admin has signed in, manage admins in the Firestore `admins` collection instead (see §4) |
| `GA_MEASUREMENT_ID_TO_REPLACE` | Google Analytics gtag snippet in `<head>` (currently commented out — uncomment and paste the ID) | Google Analytics console → create a GA4 property for this site (own property, do not reuse the New Flex property) → copy its Measurement ID (`G-XXXXXXXXXX`) |
| `ADSENSE_PUBLISHER_ID_TO_REPLACE` | Google AdSense script in `<head>` (currently commented out — uncomment and paste the ID **after AdSense approval**) | AdSense console → Account → publisher ID (`ca-pub-XXXXXXXXXXXXXXXX`). Also paste each ad unit's code into the matching empty `<div class="ad-slot">` (§7) |

**Already filled in (verify, don't change):** `blogId: '5681982990655644127'` (the Morph APK blog's Blogger ID, taken from the Blogger dashboard). Admin display name: **Mr Fayyaz** (shown as "Welcome, Mr Fayyaz" in the admin panel).

**Logo/icon files (in this folder):**
- `morph-apk-logo.webp` — website header logo (green/teal "M" + download arrow, "Morph APK" text)
- `morph-apk-icon.webp` — square icon (favicon / app icon fallback)

---

## 3. What the template contains (Uptodown-style structure)

- **Header:** Morph APK logo + name, search bar (Blogger's built-in search), menu: Home, Apps, Games, Categories, Login. When logged in: user chip + Logout + Admin Panel link (admins only). Hamburger menu on mobile.
- **Category bar:** horizontal scrolling category chips. Static fallback list is in the template; when Firebase is configured, JavaScript replaces it with the admin-managed list from Firestore (`categories` collection).
- **Homepage:** featured slider (posts labelled `Featured`, with an `Editors Choice` badge option), then rows: **Trending Apps, New Apps, Games, Sports Apps, Tools, Popular Apps**. App cards show icon, name, one-line description, star rating, Download button.
- **App page (post page):** app icon, name, tagline, star rating + ratings count, downloads count, "Safe & verified" badge, version / size / Android version / price (Free), big **Download APK** button, screenshot gallery (up to 6 images), optional YouTube video embed, long description with headings, **Additional Details** table, **Old Versions** list (apk/xapk, version number, Android version, date, download link), related apps.
- **Category / label pages** (`/search/label/<name>`) and search results: heading + the same app cards.
- **Footer:** About blurb, Quick Links, Legal (About, Contact, Privacy Policy, Terms, DMCA) + copyright line.
- **Responsive:** mobile-first CSS. Mobile (≤480px): 2-column card grid, stacked app header, hamburger menu, full-width Download button. Tablet (≤1024px): 4 columns. Desktop: 6 columns, 1200px container. Verified by code inspection (not on a live device — check on a phone after installing).
- **AdSense-ready:** clearly marked empty ad-slot placeholders (header leaderboard, below hero, in-article, above footer) as HTML comments + `<div class="ad-slot">`. **No ad code and no AdSense client ID are in the template.** Empty slots are hidden by CSS (`.ad-slot:empty { display: none; }`) so the layout stays clean until code is pasted after approval.

## 4. Login system (Firebase Auth + Firestore)

- **Guest mode:** browsing posts, categories and app pages needs **no login**.
- **Persistent login:** Firebase Auth is set to `browserLocalPersistence` — once a user logs in, they stay logged in when the site is closed and reopened. There is no auto-logout. Logout only happens via the Logout button.
- **Download — login offered, NEVER required:** clicking a post's Download button while logged out opens the login/signup modal, which also shows a **"Continue as Guest — Download without login"** button. Guests download without an account — the download is never blocked. After logging in, the modal shows a **"Download APK"** button (a real click, so no popup blocker can stop it). Logged-in users download directly with no prompt.
- **Three login options** (user's choice, all via Firebase Auth):
  1. **Google** — direct Google sign-in (`GoogleAuthProvider`).
  2. **Email / Password (Gmail)** — signup + login with email and password. On signup the name field is shown; the account is saved in Firebase Auth **and** in the Firestore `users` collection (`users/{uid}`: email, displayName, provider, createdAt, lastLoginAt) so the user can log in anytime.
  3. **GitHub** — `GithubAuthProvider`, wired to the "Continue with GitHub" button. **Needs a GitHub OAuth App first** (see below) — if it is not configured in the Firebase console, the button shows the Firebase error ("This sign-in method is not enabled yet").
- **Forgot Password (full flow):** on the login view there is a **"Forgot Password?"** link. The user types the Gmail their account was made with. The template FIRST checks whether an account exists on that Gmail (`fetchSignInMethodsForEmail`): if **no account exists**, it shows **"This account is not registered on this Gmail"** and sends nothing; if the account exists, a reset link is emailed (link points back to this blog with `?mode=resetPassword&oobCode=...`). On that page the user enters the **new password TWICE** (new + confirm, must match) and it becomes their updated login password. It applies to **email/password accounts only** — Google/GitHub users sign in through their provider and don't need it. **Setup note:** add `morphmedia1.blogspot.com` to Firebase → Authentication → Settings → **Authorized domains**, or the reset link will not open on the blog.
- **Admin role:** after login, the template checks whether the user is an admin: (a) the bootstrap email list in the config (`adminEmailsBootstrap`, currently the `ADMIN_EMAIL_TO_CONFIGURE` placeholder), or (b) the Firestore **`admins`** collection — a document with field `email` equal to the user's email, or a document whose ID is the user's UID. **The owner grants admin approval by adding an email to `admins`.** The admin Gmail/password themselves live in the Secure Vault, never in the template.
- **Admin display name:** the admin panel greets the admin as **"Welcome, Mr Fayyaz"** (config `adminDisplayName`, falling back to the signed-in account's display name).

### Firebase setup (one-time, in the Firebase console)
1. Create a **Web app** in the Firebase project (or a new project for this website) and paste its config into the placeholders (§2).
2. **Authentication → Sign-in method:** enable **Google**, **Email/Password**, and **GitHub**.
   - **GitHub (the one extra API needed):** in GitHub, create an **OAuth App** (Settings → Developer settings → OAuth Apps): Homepage URL `https://morphmedia1.blogspot.com`, Authorization callback URL `https://<your-firebase-project-id>.firebaseapp.com/__/auth/handler`. Copy its **Client ID** and **Client Secret** into the Firebase console (Authentication → Sign-in method → GitHub → paste both, then Enable). The Client ID/Secret go **in the Firebase console only — never in the template**.
   - Google and Email/Password need no extra API or credentials.
3. **Firestore:** create the database and these collections:
   - `users` — created automatically on signup/login (one document per user, ID = UID).
   - `admins` — add one document per admin: field `email` = the admin's Gmail (any document ID), or a document whose ID is the admin's UID.
   - `categories` — managed from the admin panel (fields: `name`, `order`, `createdAt`). The site menu and the post form read this list.
   - Recommended Firestore rules (paste in Firestore → Rules):
     ```
     rules_version = '2';
     service cloud.firestore {
       match /databases/{database}/documents {
         match /users/{uid} {
           allow read, write: if request.auth != null && request.auth.uid == uid;
         }
         match /admins/{id} {
           allow read: if request.auth != null;
           allow write: if false; // admins are added by the owner in the console
         }
         match /categories/{id} {
           allow read: if true;
           allow write: if request.auth != null
             && exists(/databases/$(database)/documents/admins/$(request.auth.uid));
         }
       }
     }
     ```
4. **Firebase Storage — Blaze warning:** the template's image-upload button uses Firebase Storage **only if configured**. Firebase Storage requires the **Blaze (pay-as-you-go) plan** on the Firebase project, which the user has **NOT approved**. Until/unless Blaze is approved, Storage upload is disabled with an on-screen message and the admin must upload images in the Blogger dashboard (or any image host) and paste the URL. **Do not enable Blaze without the owner's explicit approval.** (APK files are never uploaded through the site — see §5.)

## 5. Admin panel — posting DIRECTLY to Blogger (Blogger API v3 + OAuth)

The admin panel is a full-screen view inside the template, visible only to signed-in admins (header → **Admin Panel**).

**How posting works (real, not simulated):** the panel calls the **Blogger API v3** (`blogger.googleapis.com/v3`) with an OAuth 2.0 access token obtained from the **blog-owner Google account**:
- `POST /blogs/{blogId}/posts` — create (posts.insert)
- `PATCH /blogs/{blogId}/posts/{postId}` — edit (rename = change the title, edit = change content/labels)
- `DELETE /blogs/{blogId}/posts/{postId}` — delete
- `GET /blogs/{blogId}/posts` — list posts for the panel's Posts tab

The post is published **directly as a Blogger post** — it appears in the Blogger dashboard/Posts and on the blog, and its public link opens the site's app page. **Regular users have no upload/publish path at all** — the panel, the post form and the download-link field exist only for admins.

**One-time setup needed (before the panel can post):**
1. Google Cloud Console → project → enable **Blogger API v3**.
2. Credentials → create **OAuth client ID → Web application** → Authorized JavaScript origins: `https://morphmedia1.blogspot.com` → paste the Client ID into `BLOGGER_OAUTH_CLIENT_ID_TO_REPLACE`. (No client secret is used — web clients use the implicit/token flow.)
3. In the admin panel, press **Connect Blogger** and sign in with the **blog-owner Google account** (mfayyazrajput1@gmail.com) and allow the Blogger permission. The access token is kept only in that browser session (`sessionStorage`, ~1 hour); when it expires the panel asks to connect again. Nothing is stored on any server.

**If this is too much setup:** the fallback is to create/edit posts in the **Blogger dashboard** itself (Posts → New post) and use the admin panel only for categories and for editing a post's metadata — the post format is the same (see §5). A Google Apps Script bridge is an alternative to the in-template OAuth flow, but it is not included here; the in-template flow above is the simplest working approach and needs no backend.

### The post format (fixed to Uptodown's format)
When the admin saves a post, the panel builds the post content as:
1. The **app icon image** first (so Blogger uses it as the post's featured image on cards).
2. A hidden **metadata block** (`<div class="morph-app-meta" data-app='{...json...}'>`) carrying: one-line description, category, sections, icon URL, version, size, Android version, rating, ratings count, downloads, **download link**, screenshot URLs (up to 6), YouTube link, old versions list. The template's JavaScript reads this block on the app page and builds the Uptodown-style layout (hero, gallery, video, details table, old versions).
3. The **long description** (HTML allowed — headings, paragraphs, lists).

**Important:** always edit app posts in the admin panel or in Blogger's **HTML view**. Blogger's visual (Compose) editor can strip the hidden metadata block. If an app page ever shows as a plain post (no hero/download button), re-save it from the admin panel to restore the metadata block.

### Download link (admin-provided link only)
- The APK file itself is **never uploaded through the site**.
- In the post form there is an **"APK download link (ADMIN ONLY)"** field. The admin pastes the file's download URL (e.g. a Drive/direct link) there.
- The template attaches that URL to the **Download button** on the app's page — clicking it downloads the file from that link. Only the admin can set or change it (the field exists only in the admin panel).

### What the admin panel controls (everything about posts)
- **Posts:** create, edit (title/content/labels), delete.
- **Categories:** the admin chooses each post's category from the managed list, and manages the list itself (add / rename / delete) in the **Categories** tab. The site menu and the post form both read this list. (Renaming/deleting a category does not rewrite labels on old posts — re-save those posts to update them.)
- **Display:** per post, the admin controls: **Featured** (appears in the homepage slider), **Editor's Choice** badge, section rows (**Trending, Games, Sports, Tools, Popular**), and **order** via the Display date (newest first). These are saved as Blogger **labels** on the post; the homepage rows are rendered from those labels.
- **How the controls map to the site:** labels → homepage rows and category pages (`/search/label/<name>`); Featured label → hero slider; Display date → ordering within each row; the post format itself (icon, rating, version, size, Download button, screenshots, description, Old Versions) is fixed to Uptodown's format and is rendered by the template from the post's metadata block.

**Honest boundary:** the template defines *which* rows/sections exist on the homepage and their order (Trending, New, Games, Sports, Tools, Popular); the admin controls *which posts* appear in them, whether they are featured, and their order. The row list itself lives in the template because Blogger has no server-side code — it cannot be edited from the panel.

## 6. Images (screenshots, icons)

- **Default (no Blaze):** the admin uploads images in the **Blogger dashboard** (post editor → image button) or any image host, then pastes the image URL into the post form (icon, up to 6 screenshots). Blogger-hosted images need no paid plan.
- **Optional (needs Blaze):** the post form has an "Upload to Storage" button that uploads an image to Firebase Storage and fills the next empty screenshot slot. It is disabled with an explanatory message until Firebase Storage is configured (which needs the Blaze plan — **not approved**). See §4.4.

## 7. AdSense

Build the site to get approval, then link it:
- **Approval checklist (already built in):** original content per app (the admin writes a real description for each APK — do not copy Uptodown's descriptions), About / Contact / Privacy Policy / Terms / DMCA pages (§1.6), clean mobile-friendly responsive template, fast layout, no copied content.
- **Do NOT put on the site:** pirated, cracked or paid-app APKs, or copyrighted content you don't have the right to distribute. Those violate AdSense policy and get the site rejected.
- **After approval:** uncomment the AdSense script in `<head>` (replace `ADSENSE_PUBLISHER_ID_TO_REPLACE`), then paste each AdSense ad unit's code inside the matching empty `<div class="ad-slot">` (header leaderboard, below hero, in-article, above footer). Until approval, the script stays commented out and the slots stay empty (and hidden).
- **Linking:** the AdSense account check from 2026-12-05 found **no AdSense account on this Google account** — re-check at link time in the AdSense console; if there is no account, create one first and then link the site (AdSense → Sites → Add site → verify → request review).

## 8. File list

- [morph-apk-template.xml](sandbox://workspace/morph-apk/morph-apk-template.xml) — the Blogger template (2,022 lines, verified well-formed XML; module JS passes `node --check`).
- [BUILD_NOTE.md](sandbox://workspace/morph-apk/BUILD_NOTE.md) — this note.
- [morph-apk-logo.webp](sandbox://workspace/morph-apk/morph-apk-logo.webp) — header logo (upload + paste URL).
- [morph-apk-icon.webp](sandbox://workspace/morph-apk/morph-apk-icon.webp) — square icon / favicon.

## 9. Honest limitations (what could not be fully built in-template)

1. **Blogger has no server-side code.** Everything dynamic (login, admin panel, Blogger API calls, row top-ups) runs as client-side JavaScript. If JavaScript is disabled, the site still shows posts (server-rendered cards + post pages) but login/admin/download gating will not work.
2. **Blogger API needs the one-time setup in §5** (Cloud project + OAuth Client ID + owner authorization). Until that is done, the admin panel can manage categories (Firestore) but cannot publish posts — use the Blogger dashboard for posting in the meantime.
3. **Access tokens expire (~1 hour).** The admin must press "Connect Blogger" again each session.
4. **Label filtering uses Blogger's lambda expressions** (`data:post.labels any (l => l.name == "...")`). These are a documented Blogger feature, but if Blogger's theme editor ever rejects them, the JavaScript feed fallback still fills the rows (ratings, icons, row contents) — the homepage will still work, just with client-side rendering.
5. **Ordering = publish/display date.** Within a row, posts sort newest-first by their publish date; the panel's Display date controls this. There is no drag-and-drop ordering — Blogger does not offer it.
6. **Images:** no direct image upload to Blogger from the panel (Blogger API v3 has no image-upload endpoint). Use pasted URLs (Blogger dashboard upload) or Firebase Storage if Blaze is approved.
7. **Old versions are admin-entered metadata**, not auto-synced with any app store. The admin types each old version's number/date/link.
8. **Ratings/downloads are admin-entered** (or blank). The site has no user-rating system yet — that would need Firestore voting, which is not in this build.
9. **GitHub login needs the GitHub OAuth App** (§4.2). Until configured, the GitHub button shows a clear error.
10. **Firebase Storage needs Blaze** (§4.4, not approved).
11. **Responsive design was verified by code inspection only** (breakpoints at 480px/768px/1024px, hamburger menu, stacked app hero). Check it on a real phone/tablet/desktop after installing.
12. **The template was validated as XML, not by Blogger itself.** The final check is saving it in Blogger's theme editor — if Blogger flags a tag, report the exact error and it can be fixed in one edit.
13. **Password-reset links need the blog domain authorized in Firebase** (Authentication → Settings → Authorized domains → add `morphmedia1.blogspot.com`), or the emailed link will not open on the blog. **JSON-LD note:** post titles should not contain double quotes (`"`) — a quote in a title would break the JSON-LD block in `<head>`; keep titles clean (e.g. "Spotify APK").

---

## 10. Updates (2026-12-06) — forgot password, guest download, GA/AdSense, auto-SEO, policy compliance

1. **Forgot password — full flow (§4):** email check first ("This account is not registered on this Gmail" if no account), reset link to the Gmail, new password entered twice on the blog before it updates.
2. **Download — login offered, never required (§4):** the download modal shows the login options **and** a "Continue as Guest" button; guests download without logging in.
3. **Google Analytics + AdSense placeholders (§2):** gtag and AdSense script blocks in `<head>`, commented out with `GA_MEASUREMENT_ID_TO_REPLACE` / `ADSENSE_PUBLISHER_ID_TO_REPLACE`. Uncomment and paste the real IDs at install time (GA: own GA4 property for this site; AdSense: after approval).
4. **Auto-SEO on every post:** on item (post) pages the template auto-generates from the post's own fields — meta keywords (from the post title), a `SoftwareApplication` JSON-LD block (name = post title, operatingSystem = Android, URL = post URL, price = free; the app-page script enriches it with version, rating/ratings count and download URL from the post's hidden `.morph-app-meta` block). Blogger's built-in `all-head-content` supplies the meta description, canonical URL, Open Graph and Twitter Card tags from the same post. **No `noindex` is used anywhere** — posts must be indexable. In Blogger Settings → Crawlers and indexing, keep Post and page robots tags on **all** (and Archive/search pages on noindex). Post URLs/slugs are auto-generated by Blogger from the post title — keep titles clean and descriptive (e.g. "Spotify APK — Latest Version") so slugs stay clean.
5. **Blogger policy compliance:** the template contains nothing that violates Blogger's Content Policy (the Dec 16, 2026 update only changed the Enforcement section; the content rules are unchanged). The real Download button is the single clearly-labelled green "Download APK" button — no fake or misleading download buttons, no hidden/misleading ads (ad slots are empty and hidden until real AdSense code is pasted).
6. **Blog widget fix (2026-12-06):** the first install rendered header/footer but `<main>` was EMPTY — Blogger's Layout showed no Blog Posts gadget, so the version-2 Blog widget was never registered. Cause: the `<html>` tag was missing `b:layoutsVersion='3'` (and `b:defaultwidgetversion='2'`, `b:responsive='true'`). Fix: added all three attributes to the `<html>` tag. Apply the same one-line change to any live theme installed from an older copy of this file.

### Policy compliance checklist (admin checks this for EVERY post)

- [ ] Only **legal, free apps** — no pirated, cracked, modded or paid apps.
- [ ] No **malware** or suspicious download links — the download link must point to the named app and version.
- [ ] **Original description** — written by the admin, never copied from Google Play, Uptodown or any other site.
- [ ] **Honest download button/link** — the link matches the app name and version shown on the page; no fake "Download" buttons or deceptive UI anywhere.
- [ ] No adult, hate, violent or otherwise policy-violating content (text or images).
- [ ] Screenshots and icon are the app's own images, used lawfully.
- [ ] If a takedown request arrives, follow the DMCA process below.

### Footer legal pages — what each must say (create as Blogger static pages, §1.6)

- **About:** what Morph APK is (a free Android app download site), who runs it (Mr Fayyaz), that apps listed are free apps and that descriptions are written by the site.
- **Contact:** how to reach the site owner (email / contact form) for questions, corrections and takedown requests.
- **Privacy Policy:** what data the site collects (Firebase login data — email, display name; Google Analytics if enabled; AdSense cookies if ads are shown), that no passwords are stored by the site, how users can request deletion of their account/data, and links to Google's privacy policy for Analytics/AdSense.
- **Terms of Service:** the site lists free apps only; downloads are used at the visitor's own risk; the site is not affiliated with the app developers; users must not upload or share pirated content; the owner may remove any post.
- **DMCA / Disclaimer:** the site respects copyright; if a rights holder believes content infringes, they can send a takedown notice (with the app name, post URL and proof of ownership) to the Contact email and the post will be removed promptly; a disclaimer that trademarks belong to their owners.

---

## 11. Template v3 (2026-12-06) — Blogger Layout sections (every part is its own gadget)

The template was restructured so Blogger → Layout shows **separate sections and gadgets for every part** of the page, exactly like Blogger's own default templates. The user can add gadgets (every section has `showaddelement='yes'` and **no** `maxwidgets` limit — add Google's own gadgets such as Blog Archive, Labels, HTML/JavaScript from the "Add a Gadget" picker), reorder gadgets by dragging, and remove any gadget — **except Blog1**, which stays `locked='true'` (removing it would break the whole blog: no posts/pages would render). Every other widget is `locked='false'`.

**File:** `morph-apk-template.xml` — 1,853 lines (was 1,479). Validated: XML parses with `python xml.etree.ElementTree`; the module JS passes `node --check`. The `<html>` tag is unchanged (`b:defaultwidgetversion='2' b:layoutsVersion='3' b:responsive='true' b:version='2'` — required for widgets to register). No loading spinner anywhere. No new libraries or scripts.

### Sections and widgets

| Section (id / Layout name) | Widgets | What the user can change from Layout |
|---|---|---|
| `header` / Header | Header1 (Header) | Logo image + site title. The logo is the PNG icon URL `https://raw.githubusercontent.com/fayyaz12rajput/morph-apk/main/morph-apk-icon.png`; the wide logo URL is `https://raw.githubusercontent.com/fayyaz12rajput/morph-apk/main/morph-apk-logo.png` (paste it in the Header gadget to use the wide logo). `LOGO_URL_TO_REPLACE` is now only a JS fallback for cards/slider/app-page icons — the header logo does **not** come from it any more. |
| `nav` / Menu | LinkList1 (LinkList) | Menu links (Home, Apps, Games, Categories). Login / Admin Panel / Logout stay in the template — they are auth controls, not links. |
| `catBar` / Categories | LinkList4–LinkList13 (one LinkList per category: Apps, Games, Sports, Tools, Music, Video, Education, Communication, Photography, Finance) | Each category chip is its own gadget: rename it (edit the link text), reorder it (drag), remove it (delete the gadget). See "Categories" below. |
| `ads-leaderboard` / Ads — Leaderboard | HTML1 (HTML) | Paste AdSense code here after approval. Empty/hidden until then. |
| `main` / Main | Blog1 (Blog, **locked**) | The blog itself — hero slider, label/search results, app pages, static pages. Do not remove. |
| `rows` / Homepage Rows | HTML10–HTML15 (one HTML gadget per row: Trending Apps, New Apps, Games, Sports Apps, Tools, Popular Apps) | Rename a row (edit the gadget title — it becomes the row heading), reorder rows (drag), remove a row (delete the gadget). See "Homepage rows" below. |
| `footer` / Footer | HTML3 (Footer — About), LinkList2 (Footer — Quick Links), LinkList3 (Footer — Legal), HTML4 (Developer) | About text, quick links, legal links, developer block — each its own gadget. The copyright line stays in the template. |
| `ads-footer` / Ads — Above Footer | HTML2 (HTML) | Paste AdSense code here after approval. Empty/hidden until then. |

### Homepage rows — gadgets are the display, the feed is the data source

- The six rows used to be server-rendered inside Blog1. They are now six HTML gadgets (HTML10–HTML15) in the `rows` section. Only the Blog widget has access to `data:posts`, so a row **cannot** be a server-rendered gadget — the row grids are empty in the template and are filled by JS (`enrichCards`) from the public JSON feed (`/feeds/posts/default?alt=json&max-results=150`). "New Apps" takes the newest posts; the other rows take posts whose category or sections list matches the row label. A row with no matching posts is hidden.
- **Trade-off to know:** the row cards are no longer in the initial HTML — they appear after the feed loads. The hero slider, label/search pages, app pages and static pages are still server-rendered. Googlebot does execute JavaScript, so the row cards should still be indexed, but the homepage's first paint has no row cards until the feed returns. If a row ever stays empty, check the feed (`/feeds/posts/default?alt=json`) and the browser console.
- **Adding a new row:** Layout → Homepage Rows → "Add a Gadget" → HTML/JavaScript, then paste a row shell with a new `id` (e.g. `row-puzzle`) and add the matching label to the `enrichCards` row list in the template (or the row will stay empty). The row heading is the gadget's title.

### Categories — gadgets are the display, Firestore is the data source

- The old single Label widget is gone — it lumped all categories into one gadget. Each category is now its own LinkList gadget (LinkList4–LinkList13), one link each, linking to `/search/label/<name>`. The section div itself **is** the `#catBar` bar (class `cat-bar`).
- JS (`renderCategories`) no longer replaces the bar. It **merges**: it reads the Firestore `categories` collection (or the `FALLBACK_CATEGORIES` list when Firebase is not configured) and appends a chip **only** for categories that do not already have a gadget chip (matched by link text or by the label in the chip's `/search/label/` URL, so a renamed gadget still counts). Gadget chips keep their Layout order; Firestore-only categories are appended at the end. The same category is never shown twice.
- **Adding a category:** create it in the admin panel (Firestore) and its chip appears in the bar automatically (JS appends it). To also manage it from Layout, add a matching gadget: Layout → Categories → "Add a Gadget" → LinkList, set the link text to the category name and the link to `/search/label/<name>`.
- **Removing a category:** delete it in the admin panel (Firestore `categories`). Deleting only the Layout gadget does **not** remove it — JS re-adds its chip on the next load because the category is still in Firestore.

### Developer block (footer, last thing)

- HTML4 ("Developer") is the **last widget in the footer section**, after About / Quick Links / Legal. It spans the full footer width (`#HTML4 { grid-column: 1 / -1; }`).
- It shows the developer's photo, name (default **Mr Fayyaz**), Gmail and contact info. Three new placeholders (also listed at the top of the template file):
  - `DEVELOPER_PHOTO_URL_TO_REPLACE` — the developer's photo URL (paste your own).
  - `DEVELOPER_GMAIL_TO_REPLACE` — the developer's Gmail.
  - `DEVELOPER_CONTACT_TO_REPLACE` — phone / WhatsApp / website.
- The block's default HTML lives in the widget's `content` setting, so the user can edit the photo, name, Gmail and contact details from Layout (edit the "Developer" gadget's content). The template also keeps the same block as a fallback in the widget's includable, so the block still shows if Blogger ever ignores the `content` setting. **Verify at install:** open Layout, check the Developer gadget shows the photo/name/Gmail/contact, and edit one value to confirm it updates on the live site.

### What could NOT be made Layout-editable (and why)

- **3 ad slots stay as hardcoded empty divs inside Blog1** (they cannot become sections — Blogger forbids `<b:section>` inside a widget's includable): below-hero (`ad-hero`), below-app-header (`ad-appheader`), in-article (`ad-incontent`). Paste AdSense code into those divs via Edit HTML after approval. The other 2 ad slots (leaderboard, above-footer) **are** Layout gadgets (HTML1, HTML2).
- **LinkList fallback:** if the user deletes **all** links inside a LinkList gadget, the template's default links reappear (the includable falls back to them). To remove a menu/section entirely, delete the gadget instead of emptying it.
- **New gadgets added from the "Add a Gadget" picker** use Blogger's built-in markup, not this template's custom shells — a user-added HTML gadget is a blank HTML gadget (paste your own HTML), and a user-added LinkList is a plain link list. Only the pre-built gadgets have the custom row/category/footer rendering.

---

## 12. Blog widget diagnosis + rewrite (2026-12-06) — Blog1 never registered

**Symptom (verified on the live site by a browser task):** the Blog widget never registered in Blogger — Blogger → Layout showed the "main" section as an empty box with no Blog Posts gadget, and the live homepage and all static pages rendered an empty `<main>` (no hero, no rows, no post/page text). This survived a **clean reinstall** of the corrected template (`b:layoutsVersion='3'` on the `<html>` tag, all placeholders re-applied, theme saved cleanly with "Update successful."), and a marker test (plain text at the top of the Blog widget's `main` includable) never appeared — so it was **not** the layoutsVersion fix and **not** an XML save error. Header, category bar, footer and login modal all rendered — only Blog1 was missing.

**Diagnosis (by elimination + comparison with a known-good v2 Blog widget from a real working template, and Blogger's official "Widget Tags for Layouts" docs):** no single line could be proven to be THE cause by inspection alone — every expression the old widget used is individually documented as valid. The old widget differed from every known-good Blog widget in three ways, and the rewrite removes all three at once:

1. **Unguarded lambda `any` on `data:post.labels`** — the old slider and badge used `data:post.labels any (l => l.name == "Featured")` with no guard. Blogger's own community documentation shows the working form with a guard (`data:post.labels and data:post.labels any (...)`) — a post with no labels makes the lambda evaluate against an empty/null set, and Blogger's layout compiler drops the widget definition at install time instead of failing the save.
2. **`!` on string values and the `empty` operator** — the old dispatch used `!data:blog.searchQuery` / `!data:blog.searchLabel` and `data:posts empty`. Both are absent from the operator lists in the modern Layouts-v3 engine references (which list only `not`, `and`, `or`, comparisons and `in`/`contains`).
3. **The standard Blog-widget includable set was missing entirely** — the old widget defined only 5 includables (`main`, `post`, `postCard`, `slideCard`, `staticPage`). Blogger's own default Blog widget ships with ~55 includables (`postBody`, `postCommentsAndAd`, `feedLinks`, `postPagination`, `comments`, `commentForm`, …), and the Blogger community's prescribed fix for this exact symptom is a template that lets Blogger "generate the default code for the Blog Posts widget". The old widget gave the generator nothing standard to work with.
4. **Bonus logic bug (not a registration cause):** the old slider limit `data:i &lt; 5` counted **all** posts, not Featured ones — if the first 5 posts were not Featured, the slider was empty even when Featured posts existed.

**The rewrite (Blog1, lines ~543–808):** follows the standard Blog-widget structure from Blogger's default templates, keeping all custom rendering (hero slider, dispatch, postCard/slideCard/staticPage/post includables, `.morph-app-meta` app-page rendering, auto-SEO JSON-LD in `<head>`):

- Page dispatch uses `data:view` — `isHomepage` / `isSearch` / `isLabel` / `isSingleItem` / `isArchive` / `isPage` — instead of `pageType` + `!searchQuery`/`!searchLabel`.
- Featured slider uses a **guarded** lambda filter: `<b:loop values='data:posts filter (p => p.labels and p.labels any (l => l.name == "Featured"))' …>` with the 5-limit done the official way (`<b:include … cond='data:i &lt; 5'/>`), so the limit now counts Featured posts, not all posts.
- "Editors Choice" badge uses the guarded lambda too. Empty-results note uses `not data:posts` instead of `data:posts empty`.
- The widget now has `visible='true'`, and the **full standard includable set** is present (the 5 custom ones + the ~55 standard ones, mostly empty, copied from a known-good v2 Blog widget — `postBody` and `postCommentsAndAd` carry their standard content).
- CSS: `#main, #Blog1 { display: contents; }` (same as the reference template) so the section/widget wrappers don't add layout layers; the `blog-posts hfeed` wrapper div is back in `main`, as in default templates.
- Rows stay OUT of Blog1 (separate HTML gadgets in the "Homepage Rows" section, filled by JS from the feed). The 3 hardcoded ad-slot divs stay inside Blog1's includables (they cannot be sections).
- JS hooks are unchanged: `#heroSlider`, `.app-card[data-post-id]` (enrichCards fills ratings/icons on server-rendered cards), `.app-description` with `data:post.body` (the `.morph-app-meta` block), slider prev/next buttons.

**Verify at install (do this before anything else):** after installing this template, Blogger → Layout must show a **"Blog Posts"** gadget inside the **Main** section; the live homepage must show the hero heading "Apps for Android. Free APK downloads."; a label page (e.g. `/search/label/Apps`) must show app cards; an app post page must show the app layout; a static page (e.g. `/p/about.html`) must show its body text. **If Blog1 STILL does not register:** install a minimal Blog widget first (a self-closing `<b:widget id='Blog1' locked='true' title='Blog Posts' type='Blog' version='2'/>` with no includables, so Blogger generates its default code and the gadget appears in Layout), confirm posts render, then re-apply the custom includables one at a time to find the one Blogger rejects.

---

## 13. Category carousel (2026-12-06) — all categories + auto-play

**Problem:** the live bar showed only the categories saved in Firestore ("Apps" + "Video editor", added by the user) — the 10 default categories from the LinkList gadgets did not appear (the live site was still running the pre-v3 template, which had no per-category gadgets). The user also wanted the bar to auto-play as a carousel.

**Show-all fix (`renderCategories`):** the merge no longer replaces the fallback list with the Firestore list. It now builds a **union** — Firestore names first (admin order), then any fallback default not already listed — and appends chips for every name that does not already have a gadget chip. Result: the bar always contains the 10 defaults (Apps, Games, Sports, Tools, Music, Video, Education, Communication, Photography, Finance) **plus** every admin-added category, even if a category gadget is missing from Layout. Gadget chips keep their Layout order; Firestore-only categories are appended at the end; a category is never shown twice.

**Carousel (`initCatCarousel`, called at the end of `renderCategories` and on window resize):**

- **3 chips visible at a time** — each chip is `flex: 0 0 calc((100% - 12px) / 3)` in the `#catBar` flex row (2 × 6px gaps), centered text with ellipsis for long names. On wide screens the chips are wide (1/3 of the bar each) — that is the literal 3-at-a-time design.
- **Auto-play** — every 2.5s the bar advances **one chip** to the left (smooth scroll). **Infinite loop** — the chips are cloned once (marked `data-cat-clone`, `aria-hidden`, `tabindex="-1"`) so the wrap is seamless: when the scroll passes one full set, it jumps back by exactly one set, invisibly.
- **Pause / resume** — auto-play pauses while the user hovers over the bar, presses it, or touches it, and resumes ~2s after they leave/lift their finger. It also pauses when the browser tab is hidden.
- **Swipe** — native horizontal touch scrolling works (overflow-x); on touch end the bar snaps to the nearest chip. A tap that follows a swipe does **not** open a category (click suppression for 350ms after a swipe); a plain tap still opens `/search/label/<name>`.
- **Automatic** — the carousel renders from whatever chips exist in the bar (gadget chips + JS-merged Firestore chips), so a category added in the admin panel joins the carousel automatically (renderCategories re-runs the carousel init). If 3 or fewer chips fit (nothing to scroll), the carousel stays off.
- No loading spinner or overlay anywhere (as required).

---

## 14. Categories dropdown in the menu (2026-12-06) — "Categories" opens a list of all categories

**Problem:** the menu had a "Categories" item, but clicking it showed no categories — it was just a link to `#catBar` (scroll to the category bar). The user wants: tap "Categories" in the menu → a dropdown opens listing **all ten** categories (plus any the admin adds).

**How it works:**

- **Markup (LinkList1 includable):** the "Categories" link is rendered inside a `<span class='nav-drop-wrap'>` with an empty `<div class='nav-dropdown' id='catDropdown'>` next to it. The link is matched by its target `#catBar` (`data:link.target == "#catBar"`), so the gadget-managed link text and URL stay editable from Layout — renaming the link in Layout does not break the dropdown. The fallback branch (`data:links empty`) renders the same wrap with the hardcoded "Categories" text. The trigger keeps its `href='#catBar'`, so if JS ever fails the link still scrolls to the category bar (progressive enhancement).
- **Data — same source as the category bar, never a second list:** `renderCategories()` stores its merged list (Firestore names first, then the 10 defaults — the union) in `allCategoryNames`, and `fillCatDropdown()` renders that list into the dropdown. It is filled once at boot with the 10 fallback defaults (works before Firestore responds) and again at the end of `renderCategories()` after Firestore loads. A category added in the admin panel therefore appears in the dropdown automatically — no separate list to keep in sync.
- **JS fallback (`ensureCatDropdown`):** if the dropdown markup is missing (e.g. the "Categories" link was edited in Layout so its target is no longer `#catBar`), the script finds the nav link with `href="#catBar"` (or text "Categories") and builds the same wrap + dropdown around it.
- **Desktop:** hover opens the dropdown (gated to `@media (hover: hover)`, so it never triggers on touch devices); click on the trigger toggles it open/closed; clicking anywhere else or pressing Escape closes it.
- **Mobile:** tap the trigger to open, tap again (or anywhere else) to close. Inside the hamburger menu the dropdown is `position: static` and full-width, so it expands in-line below the trigger instead of overlaying the menu. Tapping a category opens `/search/label/<name>` (same as the bar chips).
- **Styling:** dark navy `#1e1e42` panel, green `#00e676` hover, same font/padding as the other menu links, caret `▾` after the trigger text.
- **Untouched:** Home, Apps, Games links and the Login/Admin/Logout auth controls are exactly as before; all 8 sections, Blog1, carousel and Firebase config are unchanged; no spinner.

**Verify at install:** open the live site on desktop — hover "Categories" (dropdown shows all 10 + "Video editor"), click it (toggles). On a phone — open the hamburger menu, tap "Categories" (dropdown expands in-line), tap a category (opens its label page), tap elsewhere (dropdown closes). Add a category in the admin panel and check it appears in the dropdown too.

---

## 15. v3 installed on the live blog (2026-12-06, 17:29 PKT) — Blog1 REGISTERED, New Flex post live, Safe Browsing review submitted

**Install:** Theme → Restore rejected the original v3 file ("Could not restore theme") because of the `filter` lambda in the hero slider loop — fixed in repo commit 27485c7 (plain loop + per-post label check; the 5-slide limit is gone). The fixed file was then pasted into Theme → Edit HTML in 5 verbatim chunks (lines 1–420 / 421–840 / 841–1260 / 1261–1680 / 1681–2105) and saved ("Update successful"). All placeholders re-applied (GA G-647C5Q1DZJ, Firebase config, Blogger OAuth client ID, admin email, Developer Gmail).

**Two further defects found during install, fixed in the LIVE theme only — now also applied to this local file (sha256 b1242b9c3c0171b6e7a758e120c5e6841f67d2e0fd7fbd618d3a459306f9a669, still 2,105 lines):**
1. Header1 `imagePlacement` 'BEFORE' → 'BEFORE_DESCRIPTION' (Blogger rejected 'BEFORE' as not an acceptable value).
2. LinkList `data:links empty` → `not data:links` in Menu (LinkList1), Quick Links (LinkList2) and Legal (LinkList3) — the invalid condition was silently preventing those widgets from rendering at all.

**NOT fixed (matches the live theme):** the category gadgets (LinkList4–13) still use `data:links empty` and do not render server-side — the category bar works via the JS fallback list in `renderCategories()`, so this is not user-visible. If a future reinstall is done from this file, fix those too (same `not data:links` change) for server-side rendering.

**Verified on the live site (all checks pass):** Layout shows all 8 sections with "Add a Gadget" and a "Blog Posts" gadget inside Main (Blog1 REGISTERED); homepage hero + rows (Trending, New Apps, Games, Sports Apps, Tools, Popular Apps) populated; /search/label/Apps shows app cards; all 5 footer pages open with visible body text; category bar shows all 10 categories + "Video editor", 3 at a time, auto-advancing; menu "Categories" dropdown works; footer Developer block at the very bottom; login works and Admin Panel opens ("Welcome, Mr Fayyaz").

**New Flex post (live):** https://morphmedia1.blogspot.com/2026/12/new-flex.html — label Apps, v1.4, 17.8 MB, Android 7.0+, icon from the New Flex website, download link = GitHub v1.4 release APK, no star rating. Appears in the hero slider and the New Apps row. NOTE: three older "NEW FLEX – Your World of Entertainment" posts (Dec 4 ×2, Dec 6 ×1) already existed on the blog; the new post is the only one with proper app metadata and the GitHub download link.

**Safe Browsing review:** submitted once in Search Console (Security issues → REQUEST REVIEW, "All issues were fixed") — "Request submitted successfully." Review takes a few days to a few weeks; Google emails the owner.

**Open items:** (1) Admin panel "Connect Blogger" still needs the user's phone approval — Google sent a prompt to his Tecno SPARK 20 showing number 79 (tap Yes, then 79). Only enables managing posts through the site's admin panel. (2) Developer photo placeholder is still a broken image in the footer until the user sets his own photo; contact placeholder remains.

---

## 16. Footer 2x2 + sticky footer + hero full-bleed + category-gadget fix + developer photo (2026-12-06) — v3.1

**User feedback (screenshots, 17:43–17:52 PKT):** (1) the footer must be 2 rows x 2 columns (About | Quick Links / Legal | Developer) with the Developer block INSIDE the grid, not a separate full-width section below; the footer must be the very last thing on the page with NO white below it. (2) The white gap between the category bar and the hero must go — the blue must run continuously across the whole screen. (3) The Blogger Layout page should show all gadgets on one page without scrolling — see the Layout note below. (4) The developer photo (Mr Fayyaz, portrait supplied by the user) must be put in the footer.

**What the live-site inspection found (curl of the homepage, 17:51 PKT):**
- The white gap above the hero is the empty leaderboard ad slot: Blogger renders a newline inside `<div class='ad-slot ...'>`, so the CSS `:empty` rule never matches and the slot's `margin: 18px auto` shows as a white band. The same whitespace affects every ad slot (below hero, in-article, above footer) — the above-footer one also added white BELOW the footer.
- The 10 category gadgets (LinkList4–13) FAIL to render server-side: `<!--Failed to render gadget 'LinkList4'. The expression 'data:links empty' is not valid.-->` — the chips only appear via the JS fallback. Same invalid condition that Menu/Quick Links/Legal had (fixed at install).
- The rendered footer still showed the photo placeholder (`DEVELOPER_PHOTO_URL_TO_REPLACE` → broken image) and `Contact: DEVELOPER_CONTACT_TO_REPLACE` as visible text; the Gmail had been replaced correctly.

**Fixes in this file (local template now 2,104 lines, sha256 13e0a8aaa38f71a6eb49f52b7171360ad917e4bad069850e0d73dd2e6e88fac5):**
- Footer grid: `2fr 1fr 1fr` → `1fr 1fr` (2 rows x 2 columns); `#HTML4 { grid-column: 1 / -1; }` removed so the Developer block takes the row-2 right cell; `.developer-block` border-top removed; on mobile (≤768px) the grid stays 2 columns and the developer photo stacks above its text.
- Sticky footer: `html { background: #141432; }` (overscroll area below the footer is dark, never white); `body { display: flex; flex-direction: column; min-height: 100vh; }`; `main { flex: 1 0 auto; }` (pushes the footer to the viewport bottom on short pages; footer stays last on long pages).
- Hero: `margin: 0 -16px` (full-bleed, breaks out of main's side padding so the blue runs edge to edge and connects to the category bar).
- Ad slots: `.ad-slot { margin: 0 auto; font-size: 0; line-height: 0; }` (a whitespace-only slot collapses to zero height); `.ad-slot:has(iframe, ins) { margin: 18px auto; ... }` restores spacing only when a real ad loads, so AdSense still works after approval.
- Category gadgets LinkList4–13: `data:links empty` → `not data:links` (same fix as Menu/Quick Links/Legal) — chips now render server-side; the JS dedupe still prevents doubles.
- Developer block: photo URL filled (repo-hosted `morph-apk-developer.jpg`, 512x512 square crop of the user's portrait, 31 KB); Gmail filled; the Contact line REMOVED (it showed the `DEVELOPER_CONTACT_TO_REPLACE` placeholder to visitors — add it back when the developer gives a phone/WhatsApp number).

**Layout page note (for the user):** the Blogger → Layout editor is Google's own admin page — the template's CSS does not apply there, so the gadget boxes' size, rows and scrolling cannot be changed from the template. The page scrolls because there are 25 gadgets and the phone screen is small. On a computer the Layout page shows much more at once. All gadgets are present and working; nothing in the template was restructured for this (that would risk the live site and the Blog1 registration).

**Install:** re-paste this file on the live blog (Edit HTML) and re-apply the placeholders (same values as the v3 install). Upload `morph-apk-developer.jpg` to the repo first so its raw URL works. Verify live: footer 2x2 with the Developer cell + photo, no contact placeholder, no white below the footer, hero blue connected to the category bar, category chips present, Blog1 still registered, login + admin panel still work.

## 16b. Ad-section fix (2026-12-06, found during the v3.1 live install)
The empty Blogger ad sections (Ads — Leaderboard, Ads — Above Footer) rendered ~85px tall even with the ad slot collapsed, leaving a gap between the category bar and the hero and a light band below the footer. Fixed in the live theme during install with three lines after the .ad-slot rule, now also in the local template file: `.ad-section { display: none; }` + `.ad-section:has(iframe, ins) { display: block; }` — the whole section stays hidden until real AdSense code is pasted (then it contains an iframe/ins). NOTE: the repo file (commit b75f137) does NOT have this fix yet — upload the updated template to the repo so the backup matches the live theme.

## 17. Footer bottom bar — one line (2026-12-07, user request)
The centered copyright paragraph is replaced by a one-line bottom bar: LEFT "© 2026 Morph APK - Developed by Mr Fayyaz", RIGHT links Home | About | Contact Us (hrefs /, /p/about.html, /p/contact.html). CSS: .footer-bottom is now a flex row (space-between, wrap on small screens, top border, same 1200px width as the grid); .footer-bottom-links separators are "|" via a::before. The old disclaimer text ("All app names, trademarks and screenshots belong to their respective developers...") is removed.

## 18. Admin panel — post search (2026-12-07, user request)
Admin Panel → "All posts" tab now has a Search box + Search button + Clear button above the posts table. Type a post name and press Search (or Enter) — it searches ALL posts on the blog via the Blogger API `q` parameter (not just the 50 loaded in the list). Matching posts show in the same table with Edit/Delete. Clicking **Edit** on a result opens the post in the editor, where it can be added to homepage rows via the Sections checkboxes (Trending, New, Games, Sports, Tools, Popular). Clear empties the box and reloads the full list. Same Blogger connection requirement as the list itself ("Connect Blogger" first). CSS: `.admin-search` flex row, input flex:1. JS: `searchAdminPosts()` + `loadAdminPosts(q)` (optional query arg; "No posts found for ..." message when empty).

## 19. Two download buttons — Play Store (green) + APK (red) (2026-12-07, user request)
Every app page now has TWO download buttons side by side (stacked full-width on mobile): GREEN **"Download Play Store"** (`.download-btn-play`, green gradient) and RED **"Download APK"** (`.download-btn-apk`, red gradient). Each button shows only when its link exists; if neither exists the APK button shows "Download link not set" (disabled). Meta: new `playStore` field alongside the existing `download` (APK) field. Admin panel editor: two fields — "APK download link" (red button) and "Google Play Store link (optional)" (green button); save requires at least one of the two (the old hard `required` on the APK field is removed). BACKWARDS COMPATIBLE: old posts (incl. the New Flex post and the 10 top-searched posts created 2026-12-07) have only `download` — renderAppPage detects a Play URL (`play.google.com`) and feeds it to the GREEN button, otherwise the RED one. So Play-only posts show only the green button, direct-APK posts only the red one, until their meta is updated with both links. FOLLOW-UP: add the `playStore` link to the 3 direct-APK posts (WhatsApp, TikTok, Telegram) so they show BOTH buttons. Login-gated download flow: the post-login "ready" button now keeps the label of the button that was clicked (pendingDownloadLabel).

## 20. Link preview image — always Morph logo (2026-12-07, user complaint with screenshot)
PROBLEM: sharing the site link (morphmedia1.blogspot.com) showed the NEW FLEX logo in the link preview card instead of the Morph APK logo. ROOT CAUSE (verified by curling the live homepage 2026-12-07 07:51 PKT): the template sets NO og:image — Blogger's `all-head-content` auto-generates one og:image per post image on the page (12+ tags on the homepage), so the preview showed whatever the newest post's icon was. When the site had only the New Flex post, that was the New Flex logo; after the 10 new posts the first og:image became the Morph fallback icon (verified: downloaded the proxy image, it is the green Morph "M", 1200×630) — correct only by accident, and it would change again with the next newest post. FIX: explicit `<meta property='og:image'>` + `twitter:image` + `twitter:card=summary_large_image` with the Morph logo PNG (https://raw.githubusercontent.com/fayyaz12rajput/morph-apk/main/morph-apk-logo.png), placed in `<head>` BEFORE `<b:include data='blog' name='all-head-content'/>` so it is the FIRST og:image (scrapers use the first), conditional on `data:blog.pageType != "item"` — post pages are excluded, so sharing a single app post still previews that app's own icon. NOTE: chat/WhatsApp apps cache link previews — the old New Flex preview may keep showing until the app re-fetches the link after the fix is installed.

## 23. Hero slider auto-play — featured posts rotate by themselves (2026-12-07, user request 09:56 PKT)
User: featured posts at the top must be ONE line and auto-rotate (khud ba khud round hoti rahe). The slider was manual-only (‹ › buttons scroll by 340px). CHANGE: `initHeroSlider()` (modelled on `initCatCarousel`): auto-advances one slide every 3s, loops round forever via cloned slides (data-hero-clone, aria-hidden, tabindex -1; jump back is invisible); pauses on hover/touch/swipe/‹ › tap and while the tab is hidden, resumes ~3s after; only runs when slides overflow the slider (<2 slides or all fit = no timer); re-inits on resize (250ms debounce). Called at boot (covers server-rendered Featured slides) and at the end of `enrichCards()` after the slider fallback fill (covers the JS-filled newest-5 slides). Prev/next handlers now also pause/resume via `restartHeroSliderSoon()`. CSS: `.slider { flex-wrap: nowrap; }` (single row explicit). XML + JS verified. INSTALL PENDING — joins the batch.
## 22. Mobile overflow fix — page ~1100px wide on a ~384px phone (2026-12-07, user complaint "Ya mobile friendly NHI ha" with screenshot)
DIAGNOSIS (verified live at phone width, browser task b7a417e1, 09:02–09:11 PKT; desktop 1920px shows NO split): the homepage was ~1100 CSS px wide on a ~384px phone (scrollWidth ~1100–1120, overflow ~720px). The widest element was `.app-grid` — cards ~520px wide in a 2-column grid, so only the first column was visible and the page scrolled sideways. The white/dark split was the consequence, not a colour error: `body` (#f4f6fb) is only viewport-wide, while `html` (#141432 dark navy) paints the whole scrollable canvas — everything past ~one viewport width showed as dark navy. The hero heading (~423px, not wrapping) and cut-off slides were the same overflow. MECHANISM (most likely): plain `1fr` = `minmax(auto,1fr)` — an item's min-content can force the tracks wider than the container; the prime suspect is `.app-desc`'s `display:-webkit-box` line-clamp, whose min-content in Chrome is its full single-line width (~510px for the longest description, matching the measured card width). FIX: (a) all four `.app-grid` rules now use `minmax(0,1fr)` (6/4/3/2 cols) so tracks can never exceed the container; (b) `min-width:0` on `#rows, #rows .widget, .section, .app-grid` (flex items of body); (c) `html` background changed #141432 → #f4f6fb so any overflow region matches the content (header/footer/hero keep their own dark backgrounds; the sticky-footer layout — body flex + min-height 100vh + main flex:1 — already keeps the footer at the bottom); (d) `overflow-x:clip` safety net on html/body (unlike hidden, clip does NOT break the sticky header); (e) `overflow-wrap:anywhere` on `.app-name`/`.app-desc`; (f) ≤480px: hero h2 20px + break-word, `.slide` flex 0 0 78%. XML + JS verified. INSTALL PENDING — joins the §18–§21 batch (one install after footer task c5897f68 completes).

## 24. Admin-panel login failure — same overflow, password never tested (2026-12-07, user report 09:57 PKT; diagnosis browser task c62f16b7, 09:58–10:14 PKT)
SYMPTOM: owner says Admin Panel does not open and the Gmail+password he gave do not work. DIAGNOSIS: email/password sign-in could NOT be completed — NOT because Firebase rejected the credentials. The saved password was NEVER submitted: the Password field in the "Login to Morph APK" modal could not be filled (target_blocked) and EVERY pointer click on the modal (password field, green Login button, × close) was refused as "covered", in both ?m=1 and ?m=0, after reloads. Keyboard worked (Tab moved focus, password field showed focus border; Enter on Login gave only the native "Please fill out this field" bubble for the empty password). No Firebase error ever appeared (no wrong-password / user-not-found). VISIBLE CAUSE: the page/modal is wider than the viewport and horizontally offset (modal's × and button ends cut off past the right edge) — the same §22 overflow. MECHANISM: the modal is `position:fixed; inset:0` with a 420px max-width box centred by flex; when the page is ~1100px wide the fixed container resolves wide, so the centred box sits off-screen right and pointer hit-testing lands elsewhere. The modal CSS itself is correct (fixed, inset 0, z-index 200, box max-width 420px). FIX = §22 (page width capped + overflow-x:clip on html/body, so the fixed container resolves to the true viewport and the modal centres correctly). After the batch install, re-test email/password sign-in with the saved admin login: only then will we learn whether the saved password itself is correct. Do NOT reset the password before that test — it was never submitted, so it is not proven wrong.

## 21. Admin panel — posts list + search work without Blogger connection; editor opens only on click (2026-12-07, user request with 3 screenshots)
PROBLEM (screenshots): Admin Panel → All posts shows "Connect Blogger to load posts." — NO posts visible, so the user could not see/edit any post; and the "New / Edit Post" tab shows a blank "New app post" form upfront. ROOT CAUSE: the posts list required the Blogger API token ("Blogger not connected" in his screenshot) — the Connect Blogger phone approval (Yes → 79) was never done. Editing/saving/deleting STILL needs that connection (Blogger API) — one-time phone approval, then it works. FIXES: (1) `loadAdminPosts(q)` now falls back to the PUBLIC Blogger feed (`/feeds/posts/default?alt=json&max-results=50`, no login needed) when there is no token — posts are always visible and searchable; search uses the API `q` when connected, and ALSO filters by title client-side in feed mode (the feed may ignore `q`). `openAdminPanel()` now always calls `loadAdminPosts()`. (2) Editor opens ONLY on click: new `editorOpen` flag + `switchAdminTab('editor')` shows a guide ("To edit a post, first search for it in the Posts tab and click Edit...") + a "Search posts" button (`gotoPostsBtn`) instead of the blank form until a post is chosen via Edit or + New Post (`openPostForm` sets `editorOpen=true`); Cancel resets `editorOpen=false`. If Edit is clicked without a Blogger connection, the placeholder shows "Press Connect Blogger first (owner login) — editing a post needs the Blogger connection." (`editorEmptyMsg`). (3) BONUS found while in the code: `fillCategorySelect()` replaced the 10 fallback defaults with the Firestore list (only "Apps" + "Video editor") — the post-form Category dropdown could not pick Games/Sports/Tools/etc. Now it uses the same UNION as the category bar (Firestore names first, then missing defaults). Static table placeholder changed to "Loading posts...". JS syntax verified with node --check.

## 25. Homepage cards small on phones — main was 1200px wide (2026-12-07, user complaint with 2 screenshots: homepage cards giant vertical slabs, "More apps like this" cards small and 2 per row)
USER WANTS: homepage app cards the same small size as the "More apps like this" cards on app pages — compact, 2 per row, 2 columns. The homepage showed huge vertical cards (TikTok, WhatsApp Messenger), one per row, description and Download button cut at the right edge. ROOT CAUSE (found with a real 384px headless-Chrome render, puppeteer + a minimal repro of the template's own rules): the §22 fix did NOT work — the grids were still 1108px wide with 549px cards, and `main` measured exactly 1200px wide (its max-width). The cause is NOT the grid: `main.container` carries `margin: 0 auto` (from `.container`), and as a flex item of `body` (column flex) auto left/right margins STOP the stretch sizing — main is sized by its CONTENT instead of the viewport. The hero slider's content forces it wide (595px in the repro, 1200px = the max-width cap on the live site). PROOF in the repro: `main { min-width: 0 }` alone did NOT fix it (main stayed 595px); `main { margin: 0 }` fixed it (main 384px, grid 352px, cards 171px, 2 per row); hiding the slider also fixed it (the slider is the content that forces the width). The header/footer/category bar were always fine because they sit OUTSIDE main. FIX (CSS, in the §22 block): `@media (max-width: 1200px) { main.container { margin: 0; min-width: 0; max-width: none; } }` — below the container's own max-width (1200px) main stretches to the viewport; above 1200px the centred 1200px desktop layout is unchanged. After this the homepage grids are ~292px with ~141px cards, 2 per row — the same compact size as the "More apps like this" cards. The row cards keep their description + rating (taller than the related cards, which have no description); if the user wants the description hidden too, that is a one-line follow-up.

## 26. Admin panel — Edit a post WITHOUT "Connect Blogger" (2026-12-07, user complaint: posts show in search with Edit/Delete, but clicking Edit "goes back to the search button")
ROOT CAUSE: `openPostForm()` refused to open a post until the Blogger connection was made — it only ever showed "Press Connect Blogger first" in the editor tab (with the guide + "Search posts" button), so from the user's side Edit did nothing useful. FIX: when there is no Blogger token, the post is now loaded from the PUBLIC Blogger feed (`/feeds/posts/default/<id>?alt=json`, no login needed) and the editor opens with it filled in (title, content/meta, labels from the feed's category terms, published date). The form-filling code is unchanged — the feed path builds the same `p` object (`id/title/content/labels/published`) the Blogger-API path returns. A notice is shown in the form: "Post loaded from the public feed. Press Connect Blogger before saving, or your changes will not save." Only SAVING (and deleting) still needs the connection: `savePost()` already showed a clear message when there is no token; it now ALSO starts the connection (`connectBlogger()`) so the phone-approval flow begins and the user can press Save again after approving. The §21 comment above `loadAdminPosts` is updated to match (Edit works from the feed; only save/delete need the connection). JS syntax verified with node --check.

## 27. App rows are carousels: 4 per line on desktop, 2 on phones (2026-12-07, user request — supersedes the §25/§26 install, which was stopped before saving)
USER WANTS: on the home screen, desktop shows FOUR apps in one line (4 columns) and phones show TWO apps in one line; and every category row must keep moving by itself, one after another, like a carousel ("lines mein honi chahiye categories"). CHANGE: `.app-grid` is no longer a multi-row grid — it is ONE horizontal line (flex row, horizontal scroll + snap). CSS: `.app-grid { display: flex; gap: 14px; overflow-x: auto; scroll-snap-type: x mandatory; ... }` (scrollbar hidden); `.app-card { flex: 0 0 calc((100% - 42px) / 4); scroll-snap-align: start; }` = 4 visible on desktop; at ≤768px `.app-card { flex-basis: calc((100% - 10px) / 2); }` = 2 visible on phones. The old grid-template-columns rules (6/4/3/2) are all removed; the ≤1024 and ≤480 grid rules are gone (base is 4, ≤768 is 2). JS: new `initRowCarousels()` (modelled on `initHeroSlider`/`initCatCarousel`, per-grid state stored on the grid element): clones each card once (data-row-clone, aria-hidden, links tabindex -1), advances one card every 3s, loops forever (jump back by one period is invisible); only runs when cards overflow the grid; pauses on hover/touch/swipe and while the tab is hidden, resumes ~3s after; a swipe never opens a card link by accident (click after a swipe is suppressed, same as the category bar); snaps to the nearest card after a swipe; re-inits on resize (250ms debounce). Wired at boot (after renderAppPage/enrichCards/initHeroSlider — covers server-rendered label/search/archive grids and the related-apps row) and at the end of `enrichCards()` (covers the feed-filled homepage rows). VERIFIED in a headless-Chrome repro with the exact §27 CSS+JS: at 384px, 2 cards visible, auto-advance moved scrollLeft 0 → 197 (one card) in ~4s; at 1280px, 4 cards visible, scrollLeft 0 → 324. The §25 main-width fix is still needed (the hero slider inside main still forces main wide without it). The §22 comment and §25 comment are updated to note the grid is now a flex carousel. The "See all" link still opens the full category page.

## 28. Login is email/password ONLY — Google/GitHub buttons removed (2026-12-07, user request with screenshot)
USER WANTS: login (and signup) only with Gmail + password; remove "Continue with Google" and "Continue with GitHub" from the login panel. The screenshot showed Firebase error "auth/cancelled-popup-request" after tapping Continue with Google — popup sign-in (signInWithPopup) is unreliable on mobile browsers (the popup is blocked/cancelled, and a second popup cancels the first). The admin panel also did not open because login never completed. CHANGE: the auth modal (shared by login AND signup — authMode toggles) now shows only the email form (name field for signup, email, password, Login/Create Account button, Forgot Password?, Create an account/Login toggle). Removed: the two social buttons + "or continue with email" divider (HTML), .social-btn/.auth-divider CSS, doGoogleLogin()/doGithubLogin() (signInWithPopup), GoogleAuthProvider/GithubAuthProvider/signInWithPopup from the Firebase auth import, the googleBtn/githubBtn show/hide lines in the password-reset success handler and handleResetLinkOnLoad(), the addEventListener wiring, the GitHub-login item in the admin setup checklist, and the GitHub OAuth note in the file header comment. NOT removed (separate feature, still needed): Google Identity Services (GIS) for "Connect Blogger" in the admin panel (saving/deleting posts still needs the Blogger connection via GIS) and the Blogger API OAuth client ID. The forgot-password flow is unchanged (email/password accounts only — now ALL accounts). The user's screenshot also showed a different email (mfayyazrajput123@gmail.com) than the admin account (mfayyazrajput1@gmail.com) — admin login must use mfayyazrajput1@gmail.com. XML + JS verified with node --check. INSTALL: full template re-paste (same as §25–27) + placeholders + verify login modal has no Google/GitHub buttons and admin login works.

## 29. Forgot Password never sent the reset email — Firebase Enumeration Protection (2026-12-07, user report: "This account is not registered on this Gmail")
SYMPTOM: Forgot Password always shows "This account is not registered on this Gmail. Please check the email address or create a new account" — even for the admin Gmail (mfayyazrajput1@gmail.com), which DOES have an account (email/password login works with it). So the reset email was never sent. ROOT CAUSE (verified by calling the Firebase Identity Toolkit createAuthUri endpoint for both mfayyazrajput1@gmail.com and mfayyazrajput123@gmail.com): BOTH return only a sessionId with NO signinMethods array. That is the signature of Firebase Email Enumeration Protection being ON (it is on by default for new projects). It makes fetchSignInMethodsForEmail return empty for EVERY email, so the old doForgotPassword() check ("if no methods, show 'not registered' and send nothing") always stopped before sendPasswordResetEmail. The check cannot work while enumeration protection is on. FIX: doForgotPassword() no longer pre-checks whether the account exists — it calls sendPasswordResetEmail directly and shows a generic success message ("If an account exists on X, a password reset link has been sent..."). If the Gmail has no account, Firebase sends nothing and the same generic message still shows (this is the standard secure pattern used by all major sites — it does not reveal whether an account exists). fetchSignInMethodsForEmail removed from the import. NOTE: the old explicit "not registered" message cannot be brought back without turning OFF Email Enumeration Protection in the Firebase console (Authentication > Settings), which would let attackers check which Gmails have accounts — not recommended. The reset-link page itself (enter the new password twice) is unchanged. XML + JS verified with node --check. INSTALL: fold into the §28 install if it has not saved yet; otherwise a surgical edit of doForgotPassword() in the Blogger editor (or a full re-paste) + verify Forgot Password with the admin Gmail shows the generic success message.

## 30. "Recently Posted" section — 20 newest posts in a 2x10 grid above the footer (2026-12-07, user request)
USER WANTS: a "Recently Posted" section at the end of the homepage, just above the footer, showing the latest posts (daily posts). He chose 20 posts in a 2 rows x 10 columns grid (offered 25 posts 5x5 vs 20 posts 2x10; he picked 2x10). CHANGE: new Layout gadget HTML16 "Recently Posted" (7th widget in the Homepage Rows section), rendering `<section id='row-recent'>` with a "See all" link (/search?max-results=20) and an empty `<div class='recent-grid'>`. enrichCards() fills it with items.slice(0, 20) — the 20 newest feed entries. It is a CSS GRID, not a carousel (initRowCarousels only targets .app-grid, so it leaves .recent-grid alone). CSS: .recent-grid is repeat(10, minmax(0,1fr)) on desktop (2 rows of 10), repeat(5, ...) at ≤1024px, repeat(2, ...) at ≤768px (mobile 2 per row, matching the site). CARDS ARE COMPACT by necessity: at 10 columns each card is only ~105px wide, so the recent cards show icon (48px) + name + rating only — description and Download button are hidden in this grid (tap the card to open the app page, where both download buttons are). If the user wants Download buttons in this grid too, the grid needs fewer columns. The section only renders on the homepage index (same b:if as the other rows) and hides itself if there are no posts. XML + JS verified with node --check. INSTALL: full template re-paste/Restore + placeholders (same as §28/§29) + verify the Recently Posted section shows 20 compact cards in 10 columns on desktop / 2 on mobile, above the footer.

## 31. Admin Panel — Setup checklist box removed (2026-12-07, user request with screenshot)
USER WANTS: the yellow "Setup checklist" box in the Admin Panel removed (the text in the middle), so the tabs (Posts / New Edit Post / Categories) sit directly under the admin header, near the logo. CHANGE: removed the entire `<div class='setup-box' id='adminSetupBox'>` block (Firebase config / Admin email / Blogger API checklist items) and the .setup-box CSS rules. No JS referenced adminSetupBox, so nothing else changed. The Admin Panel now opens straight to the tabs. The setup steps themselves are unchanged and still documented here in BUILD_NOTE.md (they were one-time setup, already done). XML + JS verified. INSTALL: fold into the §30 install (one install for §30+§31 after §29 completes) + verify the Admin Panel shows no checklist box and the tabs sit directly under the header.

## 32. Tighter homepage spacing + full-width cards on phones (2026-12-07, user request with 2 screenshots)
USER WANTS: (1) the gap between homepage rows is too big — sections should sit closer together; (2) on mobile the two cards in a row leave too much empty space on their left/right — the cards should fill the full screen width with no side space. CHANGE: (a) .section top padding 24px → 12px and .section-head margin-bottom 12px → 8px, so rows sit closer together. (b) At ≤768px, main.container padding 0 16px → 0, so the grids/cards run edge-to-edge (full screen, no side space); .section-head gets padding 0 12px at ≤768px so the row headings keep a small inset and do not touch the screen edge. The hero, category bar and footer are unaffected (hero was already full-bleed; footer keeps its own padding). The Recently Posted grid (§30) also goes edge-to-edge on mobile (2 columns). XML + JS verified (CSS-only change). INSTALL: fold into the §30+§31 install (one install for §30+§31+§32 after §29 completes) + verify on a real phone: rows visibly closer together, cards touch the left/right screen edges with no leftover side space, headings still readable with a small inset.

## 33. Gaps tighter everywhere — rows, columns, sides (2026-12-07, user request)
USER WANTS: the gap between rows AND between the two columns is still too big, and there is a gap on the sides of the rows/cards too; cards should sit close together, mobile-friendly and desktop-friendly the same way. CHANGE (all gaps tightened, card size unchanged): .app-grid gap 14px → 8px (desktop) and 10px → 6px (mobile); card flex-basis updated to match the new gaps — desktop calc((100% - 24px) / 4) (was 42px), mobile calc((100% - 6px) / 2) (was 10px) — so 4 cards still fit per row on desktop and 2 on mobile. .recent-grid gap 12px → 8px. .section top padding 12px → 8px; .section-head margin-bottom 8px → 6px (rows closer vertically). .container side padding 16px → 12px (desktop/tablet; mobile stays 0 via §32, so cards run edge-to-edge). XML + JS verified (CSS-only change). INSTALL: fold into the §28–§32 combined install if it has not reached the Blogger Restore step yet; otherwise a separate install after it — verify on a real phone that the two cards in a row sit close together with only a small gap between them, rows are close, and no side space remains; desktop still shows 4 cards per row.

## 34. Gaps tighter still — side white space + Recently Posted / New Apps gap (2026-12-07, user request)
USER WANTS: the white area on the left/right sides of the homepage is still too much, and the gap between Recently Posted and New Posts is still too big — reduce further. CHANGE (CSS-only, card size unchanged): .section top padding 8px → 4px; .section-head margin-bottom 6px → 4px (sections sit closer, incl. Recently Posted vs the row above it). .container side padding 12px → 8px (desktop/tablet; mobile stays 0 via §32, cards edge-to-edge). .app-grid gap 8px → 6px desktop and 6px → 4px mobile; card flex-basis updated to match — desktop calc((100% - 18px) / 4) (was 24px), mobile calc((100% - 4px) / 2) (was 6px) — so 4 cards still fit per row on desktop and 2 on mobile. .recent-grid gap 8px → 6px. XML + JS verified. INSTALL: after the §28–§33 install finishes (do NOT edit while it runs) — verify on a real phone that side white space is minimal and the Recently Posted / New Apps gap is small.

## 35. Comments + star rating on app pages (2026-12-07, user request)
USER WANTS: visitors (customers) should be able to comment on any post and give a star rating (high or low, whatever they want), like Blogger's own comments. CHANGE: a "Comments & Ratings" section at the bottom of every app post page (after "More apps like this"). It shows the average user rating (stars + "X/5 from N ratings") and the comment list (newest first: name, stars, text, date), plus a form: 5 clickable stars + comment box + Post Comment button. Only signed-in users can post (a "Please login to comment" link opens the login modal when logged out). Comments are stored in the Firestore 'comments' collection (postId, uid, author, rating 1-5, text, createdAt); rules already allow public read + create-when-signed-in + no edit/delete, so comments are PERMANENT (author cannot edit/delete). The query uses only where('postId') and sorts newest-first in JS, so NO Firestore composite index is needed. If Firebase is not configured, the section shows "Comments are not available right now." Plain (non-app) posts do not show the section (app-chrome class). XML + JS verified. INSTALL: fold into the ONE combined install after the §28–§33 install finishes (user: install ALL work together, never one-by-one) + verify live on an app post: section renders, login prompt shows when logged out, and (signed in) posting a comment + rating saves and appears in the list. NOTE: posting needs the Firestore 'comments' rules to allow create for signed-in users (already set up per earlier work); if posting fails with a permission error, check the rules in Firebase console.

## 36. Hero text centred + shortened (2026-12-08, user request, screenshot)
USER WANTS: hero heading + subtitle centred and short. CHANGE: hero heading is now "Free APK downloads" (was "Apps for Android. Free APK downloads.") and the subtitle is now "Safe and up-to-date apps" (was "Safe and up-to-date apps and games, with old versions and screenshots."). Both are centre-aligned (text-align: center on .hero h2 and .hero .hero-sub); the slider/cards below are unchanged. XML verified. INSTALL: after the §34+§35 install finishes, install §36 (it arrived after that install started, so it needs its own install) + verify live: heading + subtitle centred and short on desktop and phone.

## 35b. Comment form fix — re-render on auth change (2026-12-08, live-test finding)
BUG FOUND live (2026-12-08 01:14 PKT, install check f): on an app post page, the "Comments & Ratings" section rendered and the logged-out state was correct, but a SIGNED-IN user still saw "Please login to write a comment" — the 5 stars + comment box + Post Comment button never appeared (confirmed on WhatsApp + ChatGPT pages, after login + reload + wait). CAUSE: renderCommentForm() ran only once, from initComments() at page render, when currentUser was still null (Firebase restores the session asynchronously); onAuthChanged() updated only the header and never re-rendered the form. FIX: initComments() now stores the post id in currentCommentPostId, and onAuthChanged() re-renders the comment form (renderCommentForm(currentCommentPostId)) whenever auth state changes — sign-in, sign-out, or a restored session. renderCommentForm() already shows the login prompt when logged out, so sign-out is handled too. XML + JS verified. INSTALL: together with §36 in one install (user: install ALL work together) + verify live on an app post: logged-in admin sees the 5 stars + comment box + Post Comment button (after reload, no extra click), logged-out sees the login prompt. Do NOT post a test comment (comments are permanent).

## 37. Homepage post cards centred (2026-12-08, user request)
USER WANTS: on the homepage, each post card's icon and text centred. CHANGE: .app-card-link now has align-items: center + text-align: center, so the app icon, name, description and star rating are centred in every row card (main rows + related apps). The Download button is unchanged (still full-width, its "Download" text was already centred). Recently Posted cards were already centred (§30 pattern) and are untouched. The hero slider uses a separate slideCard, so it is unaffected. CSS-only change; XML verified. INSTALL: install §37 (it arrived after the §36+§35b install started, so it needs its own install) + verify live on the homepage: icon, name, description and rating centred in the row cards on desktop and phone.
