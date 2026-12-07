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
  Auto-correction still follows the app: a field that does not ask for it is not corrected.
- **Removed: integrations that only work on BlackBerry devices.** BlackBerry Password Keeper (replaced
  by the suggestions above), usage and diagnostics reporting, the personal/work profile bridge
  (BlackBerry Hybrid Agent: shared clipboard, work contacts and work word list), learning from
  BlackBerry Hub messages, the content transfer import and the device reset hook. With them went four
  components that other apps could start, two permissions, and the "Personalized suggestions" and
  "Combine word lists" settings, which did nothing without those apps.
- **Fixed:** with "Type by swiping" on, every second swiped word was capitalized (an error introduced
  by the decompiler).

## Prediction engines

Settings → Prediction and correction → Prediction engine chooses what predicts and corrects words:

- **Nuance XT9** (default): the engine of the original app.
- **llama.cpp language model**: predicts from the whole text before the cursor instead of the last
  word or two. It needs a model in GGUF format, which the keyboard downloads when you tap *Language
  model* on the same screen. The default is
  [Qwen3.5 0.8B, Q4_K_M](https://huggingface.co/diodel/Qwen3.5-0.8B-Q4_K_M-GGUF) (530 MB, checked
  against a known SHA-256 after download); *Model address* takes the HTTPS address of another GGUF
  file or of a Hugging Face model page. Until a model is installed XT9 keeps working.

What to expect from the language model engine:

- Better next-word and word-completion suggestions. The keyboard shows at most five words on the
  keys, one per key, so the likeliest word for each key is listed first, and time left over after
  the likeliest words are found goes into finding words for other keys. Where the model is all but
  sure what follows a word, the two are offered together ("results of", "want to").
- Whole phrases: slide the keyboard aside (the quick phrases panel) and the model offers up to four
  ways the text could go on, a few words each, above your own quick phrases. They continue the text
  before the cursor, a half-typed word included. In an empty field only your own phrases are shown.
  The default model is small, so expect plain phrases.
- Typing errors are corrected with the context in mind. The model cannot tell an unusual word or a
  name ("stork", "Anja") from a common misspelling ("goign", "adress"), so *Correction strength* on
  the same screen lets you choose: cautious (only clear typing errors), balanced (the default:
  unusual words are kept, some misspellings too) or eager (more misspellings are corrected, unusual
  words may be changed). The engine does not know where on a key the finger landed.
- It runs on the CPU. *Run the model on* can move it to the **graphics processor** (llama.cpp's
  Vulkan back end, Android 9 and later; this is also the only way to anything but the CPU on Google
  Tensor chips, whose neural processor llama.cpp has no back end for). Experimental: it was tested
  on an emulator only, and for a model this small it is not necessarily faster, so the settings show
  how long a list of predictions takes for comparison. Before the graphics processor is used, the
  CPU and the graphics processor answer the same four questions; if the answers differ (a Pixel 10's
  driver computed nonsense), the driver fails or the keyboard stops while trying it, the engine goes
  back to the CPU by itself.
- The **neural processor of Snapdragon chips** (llama.cpp's Hexagon back end, Snapdragon 8 Gen 2 and
  later) is not in the release builds: it needs Qualcomm's Hexagon SDK to build. Run
  `llamanpu/build.sh` (Docker, Qualcomm's toolchain container, about 10 GB) before the Gradle build
  and the APK includes it; the same setting then offers it on Qualcomm devices. It builds and the
  library loads on Android, but it has never been run on a Snapdragon phone.
- It answers the same calls as XT9 for typing by tapping. **Typing by swiping is not available** with
  it (the setting is switched off while it is chosen), it does not learn new words, and Chinese,
  Japanese and Korean stay with XT9.
- Each key press runs the model for up to a quarter of a second on four CPU cores, and the keyboard
  uses about 200 MB of memory more, plus the model file. Expect it to be slow on old phones.
- Nothing typed leaves the phone. The only network access is the model download, when you start it.

The engine is `app/src/main/cpp` (native; built once more with Vulkan by the `llamagpu` module)
and `com.blackberry.inputmethod.llama` (Java);
`NuanceSDK` hands the prediction calls over to it while it is active, and it asks nothing of XT9.
The word search follows the approach of the [Lokey keyboard](https://github.com/Ninnix/lokey).

### Nuance XT9 and the language model compared

Measured on 2026-12-06 on the Android 17 emulator (arm64, CPU), same build, same text field, the
keys tapped at their centres; the default model (Qwen3.5 0.8B). Twenty short sentences, each with
one or two typing errors or one unusual word, were typed with each engine:

| Sentence typed | Nuance XT9 | llama.cpp, balanced (4) | llama.cpp, eager (8) |
|---|---|---|---|
| i dont know waht to do | ✓ | ✓ | ✓ |
| teh meeting is tomorow afternoon | ✓ | ✓ | ✓ |
| can you recieve the pacakge for me | ✓ | ✗ recieve | ✗ recieve |
| we went to the beach becuase it was sunny | ✓ | ✓ | ✓ |
| i am goign to the store | ✓ | ✓ | ✓ |
| please send me the adress | ✓ | ✗ adress | ✓ |
| that is realy wierd | ✓ | ✗ realy wierd | ✓ |
| i beleive she is right | ✓ | ✓ | ✓ |
| thank you for your hlep | ✓ | ✓ | ✓ |
| the weather is nice todya | ✓ | ✓ | ✓ |
| lets meet at the restaurnat at seven | ✓ | ✓ | ✓ |
| i would like a cuo of tes | ✓ | ✗ copy of tes | ✗ copy of tes |
| she plays the piani every day | ✗ pianist | ✗ piani | ✗ piani |
| my phone battery is almost deas | ✓ | ✓ | ✓ |
| he scored a goal in the lasr minute | ✓ | ✓ | ✓ |
| can you pick up some milk on yoir way home | ✓ | ✓ | ✓ |
| i left my keys in the cat | ✗ cat | ✗ cat | ✓ car |
| the train was delayed by twenty minites | ✓ | ✓ | ✓ |
| we will meet anja at the pub | ✗ Anna | ✓ anja | ✗ Anna |
| i saw a stork near the lake | ✗ store | ✓ stork | ✗ story |
| **Sentences right** | **16** | **14** | **15** |

What this shows, plainly:

- **Ordinary misspellings: XT9 is better.** Its dictionary fixes "recieve", "adress", "realy",
  "wierd" and "cuo of tes" every time; the small model leaves some of them or, once, makes them worse
  ("cuo" → "copy").
- **Words and names XT9 does not know: the language model is better.** XT9 turns "stork" into
  "store" and "Anja" into "Anna" because they are not in its dictionary. At the default strength the
  model keeps them. Eager strength trades that back for more corrections ("cat" → "car", which only
  the context can tell).
- **Next words: the model reads the whole sentence, XT9 the last word or two.** Words on the keys
  after typing a sentence start and a space:

  | Text before the cursor | Nuance XT9 | llama.cpp |
  |---|---|---|
  | I will be there in | the, about, five, like, my | the, person, September, July, my |
  | Thank you very | well, important, very, much, little | well, first, highly, very, much |
  | Can you send me the | info, link, address, cat, most, little | exact, text, source, following, latest |
  | Happy birthday to | you, do, be, my, put | you, John, Brother, me |
  | The meeting has been moved to | the, another, do, be, make | the, Friday, June, one, be |

  ![Words on the keys, Nuance XT9](docs/comparison/next-xt9.png)
  ![Words on the keys, llama.cpp](docs/comparison/next-llama.png)

  Where the sentence says what kind of word comes next, the model follows it (a day or a month after
  "moved to", a person after "birthday to"); XT9 offers the same common words. Neither is clearly
  ahead after "send me the".
- **Whole phrases: only the model has them.** With XT9 the quick phrases panel shows your five
  fixed phrases whatever you are writing. With the model the first rows continue your text. Most
  are usable, some are not ("very very very very", "text of the following"):

  ![Quick phrases panel, Nuance XT9](docs/comparison/panel-xt9.png)
  ![Quick phrases panel, llama.cpp](docs/comparison/panel-llama.png)
- **Cost: XT9 is far cheaper.** XT9 answers at once; the model needs a 530 MB
  download, about 200 MB more memory and about 120 ms of four CPU cores per key press (emulator on an
  Apple M3), and it offers no typing by swiping.

In short: choose the language model for suggestions that follow the meaning of the text and for
whole phrases; keep XT9 if fixing ordinary misspellings quickly matters more. Twenty sentences are a
small sample, and a bigger model would likely correct better, but has not been measured.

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

Requires JDK 17, the Android SDK (platform 34, NDK 28.2.13676358, CMake 3.22.1) and a C++ compiler
for the build machine itself (llama.cpp compiles its GPU shaders with a small program it builds
first). llama.cpp and the Khronos Vulkan and SPIR-V headers are git submodules, so clone with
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
