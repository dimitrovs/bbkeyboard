cmake_minimum_required(VERSION 3.22.1)
project(bbllama C CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# llama.cpp is built as static libraries and linked into one shared library of ours. The app's
# own build of this file makes libbbllama.so, CPU only: it has to run on any arm64 phone, so no
# GPU back end and no CPU features beyond the arm64 baseline.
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

add_subdirectory(${CMAKE_CURRENT_SOURCE_DIR}/../../../../third_party/llama.cpp llama.cpp EXCLUDE_FROM_ALL)

if(ANDROID)
    # See android_compat.h. Set here, not in the submodule, so llama.cpp stays unmodified.
    target_compile_options(llama PRIVATE -include ${CMAKE_CURRENT_SOURCE_DIR}/android_compat.h)
    add_library(bbllama SHARED llama_engine.cpp swipe_net.cpp llama_jni.cpp)
    target_link_libraries(bbllama PRIVATE llama log)
    # Devices with 16 KB memory pages (Android 15 and later) refuse libraries aligned to 4 KB.
    target_link_options(bbllama PRIVATE -Wl,-z,max-page-size=16384)
else()
    # Command-line harness for trying the engine on a development machine.
    add_executable(bbllama_host_test llama_engine.cpp swipe_net.cpp host_test.cpp)
    target_link_libraries(bbllama_host_test PRIVATE llama)
endif()
