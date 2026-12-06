# bbkeyboard

Gradle project for the BlackBerry Keyboard Android app (`com.blackberry.keyboard`).

## Build

Requires JDK 17 and the Android SDK (platform 28). Point `local.properties` at the SDK (`sdk.dir=...`), then:

```
./gradlew :app:assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk` (arm64-v8a only).
