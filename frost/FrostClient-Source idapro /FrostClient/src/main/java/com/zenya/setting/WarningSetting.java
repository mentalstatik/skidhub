package com.zenya.setting;

/**
 * Read-only warning row. GUI implementations render this setting in red.
 */
public final class WarningSetting extends Setting<String> {
    public WarningSetting(String message) {
        super(message, message);
    }
}
