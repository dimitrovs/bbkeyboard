# bbkeyboard

Gradle project for the BlackBerry Keyboard Android app (`com.blackberry.keyboard`).

| Predictions on the keys | Type by swiping | Incognito mode |
| :---: | :---: | :---: |
| <img src="docs/screenshots/on-key-predictions.png" width="240" alt="Predicted words shown above the keys"> | <img src="docs/screenshots/swipe-typing.png" width="240" alt="A word being typed by swiping across the keys"> | <img src="docs/screenshots/incognito.png" width="240" alt="Hat-and-glasses mark behind the keys in incognito mode"> |
| Predicted words appear over the key of their next letter; flick up on that key to accept one. | Optional (Settings → Type by swiping). Predictions then move to the bar above the keys. | Nothing typed is learned while the mark is shown. |

## Changes from the original app

- **Incognito mode** (new). The keyboard stops learning new words and shows a faint hat-and-glasses
  mark behind the keys when the text field asks keyboards not to learn from it (as browsers' private
  tabs do), or after a long press on the voice icon in the bar above the keys (the small hat and
  glasses in its corner is the reminder). Long-press the icon
  again to turn it off; the manual switch stays on until then, and works even when the voice icon is
  disabled. Words learned earlier are still suggested.
- **Password manager suggestions** (new, Android 11 and later). Logins offered by the autofill
  service chosen in the system settings (KeePassDX, Bitwarden, Google and others) appear as chips in a
  bar above the keys; tap one to fill the form. The system draws the chips, so the keyboard never sees
  what they contain.
- **Removed: integrations that only work on BlackBerry devices.** BlackBerry Password Keeper (replaced
  by the suggestions above), usage and diagnostics reporting, the personal/work profile bridge
  (BlackBerry Hybrid Agent: shared clipboard, work contacts and work word list), learning from
  BlackBerry Hub messages, the content transfer import and the device reset hook. With them went four
  components that other apps could start, two permissions, and the "Personalized suggestions" and
  "Combine word lists" settings, which did nothing without those apps.
- **Fixed:** with "Type by swiping" on, every second swiped word was capitalized (an error introduced
  by the decompiler).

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

Requires JDK 17 and the Android SDK (platform 34). Point `local.properties` at the SDK (`sdk.dir=...`), then:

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
