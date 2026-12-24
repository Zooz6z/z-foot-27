# Z-Foot 27 — eFootball 2026/2027 Liquid Glass Companion

Android Native app built with **Kotlin 2.2.20**, **Jetpack Compose BOM 2026.08.00**, **Haze 2.3.0 (`haze-glass`)**, and **Coil 3.5.0**, connected directly to your live API at `Zooz6z/efootball-live-api`.

## Features
- **Live API + Offline SQLite Sync:** Syncs `meta.json` and `efootball.db.gz` (600+ real eFootball 2027 v6.2.1 players & 28+ packs).
- **Players Database:** Instant search, position filters, real card PNGs, and Manager/Double-Booster rating simulator.
- **Packs & How-To-Get Guide:** Tap any live pack to see exact required events, cost, and F2P coin strategy.
- **Arabic Guide Tab (الدليل):** Explains every pack unlock path, new 2027 features (Double Booster, Link-Up, Blitz Curler, Smart Assist), and game inbox messages.
- **Compare & 4-3-3 Squad Builder:** Side-by-side stat comparison and interactive pitch with Auto Best XI.

## Upload & Auto-Build APK on GitHub Actions (`Zooz6z`)
```bash
unzip Z-Foot-27-Complete.zip -d ~/z-foot-27
cd ~/z-foot-27
git init -b main
git config user.name "Zooz6z"
git config user.email "Zooz6z@users.noreply.github.com"
git add .
git commit -m "feat: Z-Foot 27 complete Liquid Glass app"
gh repo create Zooz6z/z-foot-27 --public --source=. --remote=origin --push
```
Then open `https://github.com/Zooz6z/z-foot-27/actions` and download **Z-Foot-27-debug-apk**.
