package org.vibegram.messenger.core;
import java.security.SecureRandom;
public final class VibeGramRuntime { private static final SecureRandom R=new SecureRandom(); private VibeGramRuntime(){} /** Internal VibeGram ID, not a phone number. */ public static String createVirtualId(){return "VG-"+(10_000_000+R.nextInt(90_000_000));} }
