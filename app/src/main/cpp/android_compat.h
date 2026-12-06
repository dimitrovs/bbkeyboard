// Included ahead of every llama.cpp source file when building for Android (see CMakeLists.txt).
// llama.cpp expects posix_madvise, which Android only has from version 6 (API 23); the app still
// runs on Android 5. madvise is the same call with the same values there.
#pragma once

#if defined(__ANDROID__) && __ANDROID_API__ < 23
#include <errno.h>
#include <sys/mman.h>

#ifndef POSIX_MADV_NORMAL
#define POSIX_MADV_NORMAL MADV_NORMAL
#define POSIX_MADV_RANDOM MADV_RANDOM
#define POSIX_MADV_SEQUENTIAL MADV_SEQUENTIAL
#define POSIX_MADV_WILLNEED MADV_WILLNEED
#define POSIX_MADV_DONTNEED MADV_DONTNEED
#endif

static inline int bbllama_posix_madvise(void *address, size_t length, int advice) {
    return madvise(address, length, advice) == 0 ? 0 : errno;
}
#define posix_madvise bbllama_posix_madvise
#endif
