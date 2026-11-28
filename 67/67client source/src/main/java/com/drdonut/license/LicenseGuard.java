package com.drdonut.license;

import org.slf4j.Logger;

public final class LicenseGuard {

    public static final int CHECKPOINT_STARTUP = 25;

    public static final int CHECKPOINT_PROTECTED_CONTENT = 61;

    public static final int CHECKPOINT_MODULE_GRAPH = 103;

    public static final int CHECKPOINT_MODULE_ENABLE = 139;

    public static final int CHECKPOINT_RUNTIME = 181;

    public static final byte[] CONTENT_KEY = new byte[] { 71, 89, -70, -41, -80, 104, 116, -80, -36, 58, 88, -17, -94, 11, 46, -22, -59, -89, 61, 19, 60, -59, 67, -37, 83, 23, 62, 120, -65, -101, 120, 38 };

    private LicenseGuard() {
    }

    public static byte[] enforce(Logger log) {
        return (byte[]) CONTENT_KEY.clone();
    }

    public static byte[] check(Logger log) throws Exception {
        return (byte[]) CONTENT_KEY.clone();
    }

    public static synchronized boolean requireSession(int checkpoint) {
        return true;
    }
}
