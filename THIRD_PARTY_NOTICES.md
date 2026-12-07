# Third-party notices

Open-source software used by the llama.cpp prediction engine. Everything else in this repository is
covered by the disclaimer in [README.md](README.md).

## llama.cpp and ggml

Source: https://github.com/ggml-org/llama.cpp (git submodule `third_party/llama.cpp`, release
v1.1.1), compiled into `libbbllama.so` and `libbbllama_gpu.so`. Its license is `third_party/llama.cpp/LICENSE`; the licenses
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

## Vulkan-Headers and SPIRV-Headers

Sources: https://github.com/KhronosGroup/Vulkan-Headers and
https://github.com/KhronosGroup/SPIRV-Headers (git submodules under `third_party`, both at the
`vulkan-sdk-1.4.363.0` release), header files used to compile llama.cpp's Vulkan back end into
`libbbllama_gpu.so`. Copyright The Khronos Group Inc.; Apache License 2.0 or MIT. The license texts
are `third_party/Vulkan-Headers/LICENSE.md` and `third_party/SPIRV-Headers/LICENSE`.

## Lokey

Source: https://github.com/Ninnix/lokey. No code of it is included, but the word search in
`app/src/main/cpp/llama_engine.cpp` follows its approach closely.

```
MIT License

Copyright (c) 2026 Nicolo' D'Evangelista
```

(Same terms as above.)

## Language model

The model itself is not part of this repository or of the APK. The default one, downloaded on
request, is https://huggingface.co/diodel/Qwen3.5-0.8B-Q4_K_M-GGUF, a conversion of
Qwen/Qwen3.5-0.8B, published under the Apache License 2.0.
