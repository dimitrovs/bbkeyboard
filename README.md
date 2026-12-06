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
