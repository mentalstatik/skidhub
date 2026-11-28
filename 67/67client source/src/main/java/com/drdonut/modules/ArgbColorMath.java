package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public final class ArgbColorMath {

    private ArgbColorMath() {
    }

    public static int argb(int a, int r, int g, int b) {
        return (a & 0xFF) << 24 | (r & 0xFF) << 16 | (g & 0xFF) << 8 | b & 0xFF;
    }

    public static int rgb(int r, int g, int b) {
        return argb(255, r, g, b);
    }

    public static int withAlpha(int argb, int a) {
        return argb & 16777215 | (a & 0xFF) << 24;
    }

    public static int withAlpha(int argb, float alphaScale) {
        return withAlpha(argb, (int) (Math.clamp(alphaScale, 0.0F, 1.0F) * 255.0F));
    }

    public static int alpha(int argb) {
        return argb >>> 24 & 0xFF;
    }

    public static int red(int argb) {
        return argb >> 16 & 0xFF;
    }

    public static int green(int argb) {
        return argb >> 8 & 0xFF;
    }

    public static int blue(int argb) {
        return argb & 0xFF;
    }

    public static int lerp(int fromArgb, int toArgb, float t) {
        t = Math.clamp(t, 0.0F, 1.0F);
        int a = (int) (alpha(fromArgb) + (alpha(toArgb) - alpha(fromArgb)) * t);
        int r = (int) (red(fromArgb) + (red(toArgb) - red(fromArgb)) * t);
        int g = (int) (green(fromArgb) + (green(toArgb) - green(fromArgb)) * t);
        int b = (int) (blue(fromArgb) + (blue(toArgb) - blue(fromArgb)) * t);
        return argb(a, r, g, b);
    }

    public static int lighten(int argb, float amount) {
        return lerp(argb, withAlpha(-1, alpha(argb)), amount);
    }

    public static int darken(int argb, float amount) {
        return lerp(argb, withAlpha(-16777216, alpha(argb)), amount);
    }

    public static float[] rgbToHsv(int argb) {
        float r = red(argb) / 255.0F;
        float g = green(argb) / 255.0F;
        float b = blue(argb) / 255.0F;
        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float chroma = max - min;
        float hue;
        if (chroma == 0.0F) {
            hue = 0.0F;
        } else if (max == r) {
            hue = 60.0F * ((g - b) / chroma % 6.0F);
        } else if (max == g) {
            hue = 60.0F * ((b - r) / chroma + 2.0F);
        } else {
            hue = 60.0F * ((r - g) / chroma + 4.0F);
        }
        if (hue < 0.0F) {
            hue += 360.0F;
        }
        float saturation = max == 0.0F ? 0.0F : chroma / max;
        return new float[] { hue, saturation, max };
    }

    public static int hsvToRgb(float hue, float saturation, float value) {
        float chroma = value * saturation;
        float second = chroma * (1.0F - Math.abs(hue / 60.0F % 2.0F - 1.0F));
        float match = value - chroma;
        float r;
        float g;
        float b;
        if (hue < 60.0F) {
            r = chroma;
            g = second;
            b = 0.0F;
        } else if (hue < 120.0F) {
            r = second;
            g = chroma;
            b = 0.0F;
        } else if (hue < 180.0F) {
            r = 0.0F;
            g = chroma;
            b = second;
        } else if (hue < 240.0F) {
            r = 0.0F;
            g = second;
            b = chroma;
        } else if (hue < 300.0F) {
            r = second;
            g = 0.0F;
            b = chroma;
        } else {
            r = chroma;
            g = 0.0F;
            b = second;
        }
        return rgb(Math.round((r + match) * 255.0F), Math.round((g + match) * 255.0F), Math.round((b + match) * 255.0F));
    }
}
