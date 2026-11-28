package com.zenya.setting;

/**
 * Non-interactive name/value row for client information.
 */
public final class InfoSetting extends Setting<String> {
    public InfoSetting(String name, String value) {
        super(name, value);
    }

    @Override public void setValue(String value) {
        setTransientValue(value == null ? "" : value);
    }
}
