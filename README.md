# Morph APK — Blogger Website

Blogger website for **Morph APK** — an APK download site (https://morphmedia1.blogspot.com).

This repo holds the website's template and docs. It is separate from the New Flex app
(repo `newflex-app`) — the website's code and data are kept completely separate from
the app's, so changes to the app never affect the website.

## Files

- `morph-apk-template.xml` — the full Blogger template (Uptodown-style layout,
  responsive, Firebase login, admin panel, AdSense-ready, auto-SEO).
- `BUILD_NOTE.md` — install steps, placeholders to fill, Firebase/Blogger-API/AdSense
  setup, admin-panel docs, policy compliance checklist.
- Logo/icon images are hosted on the blog itself (Settings → Favicon and header logo).

## Install

See `BUILD_NOTE.md` §1 — Blogger dashboard → Theme → Restore (or Edit HTML), then
fill the placeholders in §2 (logo URLs, Firebase web config, Blogger OAuth Client ID,
admin email).
