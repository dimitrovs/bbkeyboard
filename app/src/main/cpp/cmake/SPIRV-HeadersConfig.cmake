# Stands in for the package file an installed copy of Khronos' SPIRV-Headers would provide, so
# that llama.cpp's Vulkan back end finds the headers in the submodule without an install step.
if(NOT TARGET SPIRV-Headers::SPIRV-Headers)
    add_library(SPIRV-Headers::SPIRV-Headers INTERFACE IMPORTED)
    set_target_properties(SPIRV-Headers::SPIRV-Headers PROPERTIES
                          INTERFACE_INCLUDE_DIRECTORIES "${BBLLAMA_SPIRV_INCLUDE_DIR}")
endif()
