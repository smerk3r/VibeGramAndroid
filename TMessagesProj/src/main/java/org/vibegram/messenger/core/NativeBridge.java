package org.vibegram.messenger.core;
public final class NativeBridge { static {System.loadLibrary("vibegram_native");} private NativeBridge(){} public static native String nativeCoreLabel(); }
