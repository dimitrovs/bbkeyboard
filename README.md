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
- **A second prediction engine** (new, experimental): a language model run on the phone by
  [llama.cpp](https://github.com/ggml-org/llama.cpp), as an alternative to Nuance XT9. See
  [Prediction engines](#prediction-engines).
- **Predictions in every text field** (changed). The original app showed no predictions where an
  app asked for none, which some apps do for ordinary text (browser address bars, search fields,
  some chat inputs). They are now shown anyway, in every text field except password fields. Settings
  → Prediction and correction → *Follow app hints for predictions* brings the old behaviour back.
- **Removed: integrations that only work on BlackBerry devices.** BlackBerry Password Keeper (replaced
  by the suggestions above), usage and diagnostics reporting, the personal/work profile bridge
  (BlackBerry Hybrid Agent: shared clipboard, work contacts and work word list), learning from
  BlackBerry Hub messages, the content transfer import and the device reset hook. With them went four
  components that other apps could start, two permissions, and the "Personalized suggestions" and
  "Combine word lists" settings, which did nothing without those apps.
- **Fixed:** with "Type by swiping" on, every second swiped word was capitalized (an error introduced
  by the decompiler).

## Prediction engines

Settings → Prediction and correction → Prediction engine chooses what predicts words:

- **Nuance XT9** (default): the engine of the original app.
- **llama.cpp language model**: predicts from the whole text before the cursor instead of the last
  word or two. It needs a model in GGUF format, which the keyboard downloads when you tap *Language
  model* on the same screen. The default is
  [Qwen3.5 0.8B, Q4_K_M](https://huggingface.co/diodel/Qwen3.5-0.8B-Q4_K_M-GGUF) (530 MB, checked
  against a known SHA-256 after download); *Model address* takes the HTTPS address of another GGUF
  file or of a Hugging Face model page. Until a model is installed XT9 keeps working.

What to expect from the language model engine:

- Next-word and word-completion suggestions that follow the meaning of the text. The model runs
  **once per word**: when a new word begins, one run gives the likelihood of every token in its
  vocabulary, and the tokens that are words starting with the letters typed so far are the
  suggestions. Each further letter only filters that same answer, without running the model again.
  The keyboard shows at most five words on the keys, one per key, so the likeliest word for each key
  is listed first.
- Words of more than one token cost at most one more step. Typing: once the typed letters run past
  one token ("giraf" is "gir" + "af"), the first tokens are added to the text and read once more, so
  giraffe, toothbrush and don't are offered. A token is offered whether or not it is a whole word,
  so pieces of words ("don") sometimes show up.
- It runs on the CPU only.
- It answers the same calls as XT9. **Typing by swiping** works without XT9 and without a word
  list: a small network trained on real swipes ([OpenSwipe's](https://huggingface.co/youcoded/swipe-typing),
  2 MB, a few milliseconds) tells how likely the swipe spells each token the model's one run allows,
  and the best mix of that and the model's likelihood is entered. When the best fit looks like the
  start of a longer word, the likeliest first pieces are tried in one more batched run, once the
  finger lifts, which finds words of two tokens (giraffe, juggling). It does not learn new words, and
  Chinese, Japanese and Korean stay with XT9.
- Each new word runs the model once on four CPU cores: 10–30 ms on an Apple M3, measured; expect
  several times that on a phone. Letters typed within a word cost about 1 ms. The keyboard uses about
  200 MB of memory more, plus the model file, and about 125 MB more once a swipe has needed the
  extra step for longer words.
- Nothing typed leaves the phone. The only network access is the model download, when you start it.

The engine is `app/src/main/cpp` (native) and `com.blackberry.inputmethod.llama` (Java);
`NuanceSDK` hands the prediction calls over to it while it is active, and it asks nothing of XT9.
The plain-text prompt and the saved model state follow the [Lokey keyboard](https://github.com/Ninnix/lokey).

### Nuance XT9 and the language model compared

Measured 2026-12-07/08. Words of one letter are left out (they are tapped).

**Swiping real swipes.** 1,671 recorded swipes from FUTO's public test set
([swipe.futo.org](https://huggingface.co/datasets/futo-org/swipe.futo.org), MIT), each given the
sentence before it, run through the engine on a Mac. These cannot be replayed into XT9.

| Language model engine | First guess right | Right word in the top 3 |
|---|---|---|
| Matching the swipe's shape (r9) | 84.4% | 90.4% |
| With the swipe network (this release) | 91.7% | 94.9% |

**Swiping on the emulator, XT9 against the language model.** 30 sentences swiped by an injected
finger (20 everyday ones and 10 with unexpected words such as giraffe, plumber, juggling), the same
gestures for both engines, XT9's learned words cleared first.

| | XT9 | Language model |
|---|---|---|
| Everyday sentences, 154 words | 152 (99%) | 150 (97%) |
| Sentences of unexpected words, 73 words | 62 (85%) | 69 (95%) |

**Predictions on the keys while typing**, the same 30 sentences tapped letter by letter: how often
the word was on a key before its first letter, after one or two letters, or at any point before it
was finished, and the share of letters that need not be typed. Measured with r9, before longer words
were offered; XT9's learned words had not been cleared and had seen these sentences while being
swiped, which favours it.

| | XT9 | Language model (r9) |
|---|---|---|
| Before the first letter | 55% | 41% |
| After 1 letter | 87% | 68% |
| After 2 letters | 92% | 84% |
| Before the word is finished | 98% | 95% |
| Letters saved | 83% | 71% |

## Disclaimer

This is an unofficial reconstruction, recovered by decompiling the publicly distributed APK
(version 4.1904.3.16701). It is published for educational and research purposes only.

- It is not affiliated with, endorsed by, or supported by BlackBerry Limited or any other rights holder.
- The code is **unlicensed**: no license is granted, and all rights remain with the original owners.
  This includes the bundled text-prediction engine (`libnative-lib.so`, Nuance XT9) and its language
  data under `app/src/main/assets`. The exceptions are the open-source parts named in
  [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md), which keep their own licenses.
- Much of the Java code is decompiler output with machine-generated names, and parts were rebuilt by
  hand from bytecode. It may behave differently from the original app.

If you are a rights holder and want this repository changed or removed, please open an issue.

## Build

Requires JDK 17 and the Android SDK (platform 34, NDK 28.2.13676358, CMake 3.22.1). llama.cpp is a
git submodule, so clone with
`--recurse-submodules` (or run `git submodule update --init` afterwards).
Point `local.properties` at the SDK (`sdk.dir=...`), then:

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
