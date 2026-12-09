# Morph APK — Android companion app

Companion app for **https://www.morphapk.online/** (Morph APK Blogger site).

## What it is

The app **IS the live website**. It is a Kotlin WebView app that loads
`https://www.morphapk.online/` — no bundled copy of the site, no separate
app database. That makes the app and the website **one system**:

- Anything published/edited on the website appears in the app automatically
  (the app loads the live site; the homepage renders from the live Blogger
  feed on every load).
- Anything published through the app's Admin Panel goes through the
  website's own backend (Blogger API + Firebase), so it appears on the
  website automatically.
- Future website updates appear in the app automatically, through the
  website — no app update needed.

## Features

- Same listings, categories, app pages, download links, login and Admin
  Panel as the website.
- Internal links stay in the app; Play Store / Microsoft Store / official
  APK links open in the external browser or Play Store app.
- Direct APK download links download via the system DownloadManager.
- Android back button: closes the sign-in popup, then goes back in WebView
  history, and exits only at the homepage.
- Pull-to-refresh + reload on resume (after 60 s in the background) so new
  posts and edits show without reinstalling or clearing data.
- Splash screen with the Morph APK logo; no loading spinner anywhere.
- Admin Panel works fully in the app, including "Connect Blogger"
  (Google sign-in popup runs inside the app so the Blogger token lands in
  the app's session storage) and image upload from the device.
- Tapping a `morphapk.online` link offers to open it in this app.

## Tech

- Kotlin, AndroidX (AppCompat, SplashScreen, SwipeRefreshLayout).
- Package: `com.morphapk.app`
- `minSdk 24`, `targetSdk 36`, `compileSdk 36`, Java/Kotlin 17.
- Signed release build, Play-safe (no APK-only hacks).
- Version: 1.0 (versionCode 1).

## Build

CI builds it on every push to `main` that touches `morph-apk-app/`
(see `.github/workflows/build-morph-apk.yml`) and publishes a signed
release APK + AAB on the `v1.0` GitHub release. It needs these repo
secrets (Settings → Secrets and variables → Actions):

| Secret | Value |
|---|---|
| `MORPH_KEYSTORE_BASE64` | base64 of the release keystore |
| `MORPH_KEYSTORE_PASSWORD` | keystore password |
| `MORPH_KEY_ALIAS` | key alias (`morphapk`) |
| `MORPH_KEY_PASSWORD` | key password |

The release keystore itself is **never** committed (see `.gitignore`).
Local build (needs JDK 17 + Android SDK 36):

```sh
cd morph-apk-app
./gradlew assembleRelease \
  -PRELEASE_STORE_FILE=/path/to/morph-apk-release.keystore \
  -PRELEASE_STORE_PASSWORD=... \
  -PRELEASE_KEY_ALIAS=morphapk \
  -PRELEASE_KEY_PASSWORD=...
```

## Play Store notes (for later)

- The app wraps the owner's own site; the Play listing needs the site's
  privacy policy URL: `https://www.morphapk.online/p/privacy-policy.html`.
- Use the AAB from the GitHub release for Play Console submission.
