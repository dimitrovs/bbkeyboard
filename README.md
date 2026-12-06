# bbkeyboard

Gradle project for the BlackBerry Keyboard Android app (`com.blackberry.keyboard`).

## Disclaimer

This is an unofficial reconstruction, recovered by decompiling the publicly distributed APK
(version 4.1904.3.16701). It is published for educational and research purposes only.

- It is not affiliated with, endorsed by, or supported by BlackBerry Limited or any other rights holder.
- The code is **unlicensed**: no license is granted, and all rights remain with the original owners.
  This includes the bundled text-prediction engine (`libnative-lib.so`, Nuance XT9) and its language
  data under `app/src/main/assets`.
- Much of the Java code is decompiler output with machine-generated names, and parts were rebuilt by
  hand from bytecode. It may behave differently from the original app.

If you are a rights holder and want this repository changed or removed, please open an issue.

## Build

Requires JDK 17 and the Android SDK (platform 28). Point `local.properties` at the SDK (`sdk.dir=...`), then:

```
./gradlew :app:assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk` (arm64-v8a only).

## Releases

Publishing a GitHub release runs `.github/workflows/release.yml`, which builds a signed APK and
attaches it (plus a SHA-256 file) to that release. The version name is the release tag without a
leading `v`; the version code increases with every run, so each release installs over the previous one.

All releases are signed with the same key, held in the repository's Actions secrets
(`SIGNING_KEYSTORE_BASE64`, `SIGNING_STORE_PASSWORD`, `SIGNING_KEY_ALIAS`, `SIGNING_KEY_PASSWORD`).
The key is not BlackBerry's: an installed original BlackBerry Keyboard has to be uninstalled before
the first install of a build from this repository.

To build a signed release locally, export `SIGNING_STORE_FILE` (path to the keystore) and the other
three `SIGNING_*` variables, then run `./gradlew :app:assembleRelease`.
