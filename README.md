# ChessNow for Android

The Android app for ChessNow: free chess analysis that stays on your device.

The product name is always **ChessNow**. The application ID `com.abhisheknagaraja.chesslens` is permanent and must never change.

## Build

Needs JDK 21, Node 24 and the Android SDK (platform 36, build-tools 36.0.0). Android Studio includes the JDK and SDK.

```bash
git clone --recurse-submodules https://github.com/nagarajaabhishek/chessnow-android.git
cd chessnow-android
npm install
npm run sync        # after every change to web/ or to a package
cd android && ./gradlew installDebug
```

`npm test` checks the names shared with the web pages.

## Emulator and app notes

**Board drawn in misplaced strips in the emulator?** That is the emulator's graphics driver, not the app (seen with emulator 37.3 on Apple silicon). Turn off GPU rasterization in the emulator's WebView, then restart the app:

```bash
adb shell "echo '_ --disable-gpu-rasterization' > /data/local/tmp/webview-command-line"
```

How Android differs from iPhone:

- **Application ID:** `com.abhisheknagaraja.chesslens`, permanent after the first Play Store upload. The visible name is ChessNow.
- **Saved games** are in the app's private storage (`files/games/*.pgn`), so no storage permission is needed. They are not visible in a file manager and are **deleted on uninstall**. When Google backup is on, they are part of the phone's backup and come back on a new phone or a reinstall. Nothing else in the app is backed up (`res/xml/backup_rules.xml` and `data_extraction_rules.xml`).
- **Back button and gesture:** `web/client/static/js/android-back.js` closes open sheets, then goes up one screen; only the home screen leaves the app. A new screen or sheet that needs its own Back behaviour goes there.
- **Launcher icon and splash** are the split pawn from `web/client/static/logo.svg`, redrawn in `android/app/src/main/res/drawable/ic_launcher_*.xml`. The PNGs in `mipmap-*` are only for Android 7.

## How the screens get here

The app shows the web pages in `web/client/static`. `web/` is a link (git submodule) to one exact version of [chess-analyzer](https://github.com/nagarajaabhishek/chess-analyzer.git).

- **To change a screen,** change it in chess-analyzer, not here.
- Dependabot then opens a pull request here that moves `web/` to the new version and builds the app. Merge it to take the change.
- To move `web/` by hand: `git submodule update --remote web`, then `npm run sync`, test and commit.
- **A feature that needs both screens and native code:** merge the web part first, written so it does nothing when the native part is missing.

## Releases

1. Raise the version number and commit.
2. Push a tag, for example `v1.1`. A draft release appears with the full source attached: this repository, the website version and the Stockfish source.
3. Publish the draft when that version goes to the store. The GPL requires the source to be available with the app.

## License

Copyright (C) 2026 Abhishek Nagaraja. ChessNow is free software under the [GNU General Public License v3.0](LICENSE). It includes [Stockfish.js](https://github.com/nmrugg/stockfish.js), also under GPLv3.
