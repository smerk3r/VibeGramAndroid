#include <jni.h>
#include "native_core.h"

extern "C"
JNIEXPORT jstring JNICALL
Java_com_vibegram_android_NativeBridge_nativeCoreLabel(JNIEnv* env, jclass) {
    return env->NewStringUTF(vibegram_core_label());
}
