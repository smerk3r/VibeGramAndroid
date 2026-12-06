cmake_minimum_required(VERSION 3.22.1)
project(vibegram_native LANGUAGES C CXX)

add_library(vibegram_native SHARED
    native_core.cpp
    native_core.c
)

find_library(log-lib log)
target_link_libraries(vibegram_native ${log-lib})
target_compile_features(vibegram_native PRIVATE cxx_std_17)
