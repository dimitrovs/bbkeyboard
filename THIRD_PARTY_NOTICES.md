# Third-party notices

Open-source software and models used by the llama.cpp prediction engine. Everything else in this repository is
covered by the disclaimer in [README.md](README.md).

## llama.cpp and ggml

Source: https://github.com/ggml-org/llama.cpp (git submodule `third_party/llama.cpp`, release
v1.1.1), compiled into `libbbllama.so`. Its license is `third_party/llama.cpp/LICENSE`; the licenses
of the libraries it bundles are in `third_party/llama.cpp/licenses`.

```
MIT License

Copyright (c) 2023-2026 The ggml authors

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## Lokey

Source: https://github.com/Ninnix/lokey. No code of it is included, but the plain-text prompt and the
saved model state in `app/src/main/cpp/llama_engine.cpp` follow its approach.

```
MIT License

Copyright (c) 2026 Nicolo' D'Evangelista
```

(Same terms as above.)

## OpenSwipe swipe network

Source: https://github.com/itsdestin/swipe-keyboard (`engine/src/swipe_net.cpp`,
`engine/include/swipekb/swipe_net.hpp`), adapted in `app/src/main/cpp/swipe_net.cpp` and
`swipe_net.h`. The trained model `app/src/main/assets/swipe/swipe-model.bin` is
https://huggingface.co/youcoded/swipe-typing (SHA-256
`941272a7017229a73e07d1c0bd766757e739174db3a42fb622c26256b8c46110`), also MIT.

```
MIT License

SPDX-FileCopyrightText: 2026 Destin Moss <https://youcoded.ai>
```

(Same terms as above.) The model was trained on FUTO's swipe recordings,
https://huggingface.co/datasets/futo-org/swipe.futo.org, whose licence asks to be kept with it:

```
MIT License

Copyright (c) 2025 FUTO
```

(Same terms as above.)

## Language model

The model itself is not part of this repository or of the APK. The default one, downloaded on
request, is https://huggingface.co/diodel/Qwen3.5-0.8B-Q4_K_M-GGUF, a conversion of
Qwen/Qwen3.5-0.8B, published under the Apache License 2.0.
