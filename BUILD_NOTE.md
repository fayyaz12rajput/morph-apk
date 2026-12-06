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

- [morph-apk-template.xml](sandbox://workspace/morph-apk/morph-apk-template.xml) — the Blogger template (1,397 lines, verified well-formed XML).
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
