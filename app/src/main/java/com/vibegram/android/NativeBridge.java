package com.vibegram.android;

/** Small JNI bridge for the VibeGram native core. */
public final class NativeBridge {
    static {
        System.loadLibrary("vibegram_native");
    }

    private NativeBridge() {}

    public static native String nativeCoreLabel();
}
