package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class ClientTheme {

    private final String name;

    private int accentColor;

    private final boolean custom;

    public ClientTheme(String text, int y, boolean enabled) {
        this.name = text;
        this.accentColor = y;
        this.custom = enabled;
    }

    public String getName() {
        return this.name;
    }

    public int accent() {
        return this.accentColor;
    }

    public void setAccent(int x) {
        this.accentColor = x;
    }

    public boolean isCustom() {
        return this.custom;
    }

    public int accentBright() {
        return ArgbColorMath.lighten(this.accent(), 0.35F);
    }

    public int accentHover() {
        return ArgbColorMath.withAlpha(this.accent(), 0.35F);
    }

    public int background() {
        return ArgbColorMath.withAlpha(-15593450, 0.9F);
    }

    public int backgroundTo() {
        return ArgbColorMath.withAlpha(-15067872, 0.9F);
    }

    public int headerTop() {
        return ArgbColorMath.withAlpha(-14870490, 0.95F);
    }

    public int headerBottom() {
        return ArgbColorMath.withAlpha(-15396839, 0.95F);
    }

    public int moduleActiveFill() {
        return ArgbColorMath.withAlpha(ArgbColorMath.lerp(-15593450, this.accent(), 0.22F), 0.95F);
    }

    public int textPrimary() {
        return -1185038;
    }

    public int textMuted() {
        return -6646872;
    }

    public int textDisabled() {
        return -9607552;
    }

    public int statusEnabled() {
        return -11671924;
    }

    public int statusDisabled() {
        return -11054753;
    }
}
