package com.zenya;

/** Build-time switches for features that require external services. */
public final class BuildConfig {
    /**
     * Development builds are offline by default. Set this to true only in an
     * intentionally authenticated production build.
     */
    public static final boolean AUTH_ENABLED = false;

    private BuildConfig() {
    }
}
