#!/usr/bin/env bash
set -euo pipefail

required_files=(
  "app/src/main/java/com/vibegram/android/MainActivity.kt"
  "app/src/main/java/com/vibegram/android/NativeBridge.java"
  "app/src/main/cpp/native_core.cpp"
  "app/src/main/cpp/native_core.c"
  "app/src/main/cpp/CMakeLists.txt"
  ".github/workflows/android.yml"
)

for file in "${required_files[@]}"; do
  test -s "$file" || { echo "Missing required source: $file"; exit 1; }
done

echo "VibeGram language sources are present: Kotlin, Java, C++, C, CMake, Shell and Other (XML/YAML/Markdown)."
