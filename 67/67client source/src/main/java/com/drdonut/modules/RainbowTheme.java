package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class RainbowTheme extends ClientTheme {

    public RainbowTheme() {
        super("Rainbow", -49508, false);
    }

    @Override
    public int accent() {
        double value = System.nanoTime() % 1000000000000L / 1.0E9;
        return ArgbColorMath.hsvToRgb((float) (value * 36.0 % 360.0), 0.72F, 1.0F);
    }
}
