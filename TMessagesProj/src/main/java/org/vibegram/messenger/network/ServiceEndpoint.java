package org.vibegram.messenger.network;
/** Backend contract placeholder; no production server is configured. */ public final class ServiceEndpoint { private ServiceEndpoint(){} public static final String BASE_URL=""; public static boolean isConfigured(){return !BASE_URL.isEmpty();} }
