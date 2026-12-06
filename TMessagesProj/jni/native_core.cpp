#include <jni.h>
#include "native_core.h"
extern "C" JNIEXPORT jstring JNICALL Java_org_vibegram_messenger_core_NativeBridge_nativeCoreLabel(JNIEnv* env,jclass){return env->NewStringUTF(vibegram_core_label());}
