#!/bin/sh
# Builds libbbllama_npu.so, the variant of the prediction engine that can run the model on the
# neural processor of a Snapdragon chip (llama.cpp's Hexagon back end), and the libggml-htp-*.so
# files that back end loads onto the processor. They need Qualcomm's Hexagon SDK, which is not
# freely redistributable; the build therefore runs in the container Qualcomm publishes for
# llama.cpp (see third_party/llama.cpp/docs/backend/snapdragon). Needs Docker and about 10 GB.
#
# The libraries land in llamanpu/src/main/jniLibs/arm64-v8a, from where Gradle packs them into
# the app. Without them the app builds all the same and does not offer the neural processor.
set -eu

IMAGE=${BBLLAMA_NPU_IMAGE:-ghcr.io/snapdragon-toolchain/arm64-android:v0.8}
here=$(cd "$(dirname "$0")" && pwd)
root=$(dirname "$here")
out=$here/src/main/jniLibs/arm64-v8a
mkdir -p "$here/build" "$out"

# The sources are mounted read-only; only the two output folders can be written to.
docker run --rm -u "$(id -u):$(id -g)" --platform linux/amd64 \
    -v "$root":/workspace:ro -v "$here/build":/build -v "$out":/out \
    "$IMAGE" sh -euc '
        cmake -S /workspace/app/src/main/cpp -B /build -G Ninja \
            -DCMAKE_TOOLCHAIN_FILE="$ANDROID_NDK_ROOT/build/cmake/android.toolchain.cmake" \
            -DANDROID_ABI=arm64-v8a -DANDROID_PLATFORM=android-33 -DANDROID_STL=c++_static \
            -DCMAKE_BUILD_TYPE=Release -DBBLLAMA_NPU=ON \
            -DHEXAGON_SDK_ROOT="$HEXAGON_SDK_ROOT" -DHEXAGON_TOOLS_ROOT="$HEXAGON_TOOLS_ROOT" \
            -DPREBUILT_LIB_DIR=android_aarch64
        cmake --build /build --target bbllama_npu
        strip=$(ls "$ANDROID_NDK_ROOT"/toolchains/llvm/prebuilt/*/bin/llvm-strip)
        "$strip" -o /out/libbbllama_npu.so /build/libbbllama_npu.so
        cp /build/llama.cpp/ggml/src/ggml-hexagon/libggml-htp-v*.so /out/
    '
ls -l "$out"
