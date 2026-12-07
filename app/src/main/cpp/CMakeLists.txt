cmake_minimum_required(VERSION 3.22.1)
project(bbllama C CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# llama.cpp is built as static libraries and linked into one shared library of ours. The app's
# own build of this file makes libbbllama.so, CPU only: it has to run on any arm64 phone, so no
# GPU back end and no CPU features beyond the arm64 baseline. Two more builds of this file make
# the same engine with one more llama.cpp back end each, in libraries that are loaded only when
# the user asks for that processor in the settings:
#   BBLLAMA_GPU=ON  libbbllama_gpu.so, Vulkan: graphics processors. Built by the llamagpu module.
#   BBLLAMA_NPU=ON  libbbllama_npu.so, Hexagon: the neural processor of Snapdragon chips. Needs
#                   Qualcomm's Hexagon SDK, so it is built in a container: llamanpu/build.sh.
option(BBLLAMA_GPU "Build the variant of the library that can run the model on the GPU (Vulkan)" OFF)
option(BBLLAMA_NPU "Build the variant of the library that can run the model on a Snapdragon NPU (Hexagon)" OFF)
if(BBLLAMA_NPU)
    set(GGML_HEXAGON ON CACHE BOOL "" FORCE)
endif()
set(BUILD_SHARED_LIBS OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_IS_DEV OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_COMMON OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_TESTS OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_TOOLS OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_SERVER OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_APP OFF CACHE BOOL "" FORCE)
set(LLAMA_OPENSSL OFF CACHE BOOL "" FORCE)
set(GGML_OPENMP OFF CACHE BOOL "" FORCE)
if(ANDROID)
    set(GGML_NATIVE OFF CACHE BOOL "" FORCE)
endif()

if(BBLLAMA_GPU)
    # The NDK has the Vulkan loader and glslc but only old C headers; llama.cpp wants the C++
    # ones (vulkan.hpp) and the SPIR-V headers. Both come from Khronos, as submodules.
    set(BBLLAMA_THIRD_PARTY ${CMAKE_CURRENT_SOURCE_DIR}/../../../../third_party)
    set(GGML_VULKAN ON CACHE BOOL "" FORCE)
    set(Vulkan_INCLUDE_DIR ${BBLLAMA_THIRD_PARTY}/Vulkan-Headers/include CACHE PATH "" FORCE)
    set(Vulkan_GLSLC_EXECUTABLE ${ANDROID_NDK}/shader-tools/${ANDROID_HOST_TAG}/glslc CACHE FILEPATH "" FORCE)
    set(BBLLAMA_SPIRV_INCLUDE_DIR ${BBLLAMA_THIRD_PARTY}/SPIRV-Headers/include)
    set(SPIRV-Headers_DIR ${CMAKE_CURRENT_SOURCE_DIR}/cmake)
    # llama.cpp compiles its shaders with a small program built for the build machine, in a
    # CMake run of its own. That run has to be told where ninja is: Gradle passes the path to
    # this run only, ninja is not on the PATH.
    find_program(BBLLAMA_HOST_CC NAMES cc gcc clang NO_CMAKE_FIND_ROOT_PATH REQUIRED)
    find_program(BBLLAMA_HOST_CXX NAMES c++ g++ clang++ NO_CMAKE_FIND_ROOT_PATH REQUIRED)
    file(WRITE ${CMAKE_BINARY_DIR}/bbllama-host-toolchain.cmake
         "set(CMAKE_C_COMPILER \"${BBLLAMA_HOST_CC}\")\n"
         "set(CMAKE_CXX_COMPILER \"${BBLLAMA_HOST_CXX}\")\n"
         "set(CMAKE_MAKE_PROGRAM \"${CMAKE_MAKE_PROGRAM}\" CACHE FILEPATH \"\" FORCE)\n")
    set(GGML_VULKAN_SHADERS_GEN_TOOLCHAIN ${CMAKE_BINARY_DIR}/bbllama-host-toolchain.cmake CACHE FILEPATH "" FORCE)
endif()

add_subdirectory(${CMAKE_CURRENT_SOURCE_DIR}/../../../../third_party/llama.cpp llama.cpp EXCLUDE_FROM_ALL)

if(ANDROID)
    # See android_compat.h. Set here, not in the submodule, so llama.cpp stays unmodified.
    target_compile_options(llama PRIVATE -include ${CMAKE_CURRENT_SOURCE_DIR}/android_compat.h)
    if(BBLLAMA_GPU)
        set(BBLLAMA_LIBRARY bbllama_gpu)
        set(BBLLAMA_JNI_CLASS LlamaNativeGpu)
    elseif(BBLLAMA_NPU)
        set(BBLLAMA_LIBRARY bbllama_npu)
        set(BBLLAMA_JNI_CLASS LlamaNativeNpu)
    else()
        set(BBLLAMA_LIBRARY bbllama)
        set(BBLLAMA_JNI_CLASS LlamaNative)
    endif()
    add_library(${BBLLAMA_LIBRARY} SHARED llama_engine.cpp llama_jni.cpp)
    target_link_libraries(${BBLLAMA_LIBRARY} PRIVATE llama log)
    # Devices with 16 KB memory pages (Android 15 and later) refuse libraries aligned to 4 KB.
    target_link_options(${BBLLAMA_LIBRARY} PRIVATE -Wl,-z,max-page-size=16384)
    # Each library has its own Java class and its own copy of llama.cpp, so that more than one
    # of them can be in the keyboard's process.
    target_compile_definitions(${BBLLAMA_LIBRARY} PRIVATE BBLLAMA_JNI_CLASS=${BBLLAMA_JNI_CLASS})
    if(BBLLAMA_GPU OR BBLLAMA_NPU)
        target_link_options(${BBLLAMA_LIBRARY} PRIVATE -Wl,-Bsymbolic -Wl,--exclude-libs,ALL)
    endif()
    if(BBLLAMA_NPU)
        # The code that runs on the neural processor itself (libggml-htp-*.so, one per processor
        # generation). llama.cpp builds each in a CMake run of its own that nothing depends on.
        foreach(BBLLAMA_HTP v73 v75 v79 v81 v85)
            add_dependencies(${BBLLAMA_LIBRARY} htp-${BBLLAMA_HTP})
        endforeach()
    endif()
else()
    # Command-line harness for trying the engine on a development machine.
    add_executable(bbllama_host_test llama_engine.cpp host_test.cpp)
    target_link_libraries(bbllama_host_test PRIVATE llama)
endif()
