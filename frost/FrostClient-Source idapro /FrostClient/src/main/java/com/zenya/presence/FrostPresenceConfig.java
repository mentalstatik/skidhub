package com.zenya.presence;

/** Public Frost Presence API hosted on Cloudflare Workers. */
public final class FrostPresenceConfig {
    public static final String PRESENCE_API = "https://frost-presence.frostclient-presence-zionb.workers.dev";
    public static final int FROST_PRESENCE_PROTOCOL = 1;

    private FrostPresenceConfig() {}

    public static boolean configured() {
        return PRESENCE_API.startsWith("https://") && !PRESENCE_API.contains("YOUR-WORKER");
    }
}
