package com.zenya.utils;

/** Shared, allocation-free position gradient used by every Frost HUD component. */
public final class HudColorAnimator {
    private static final int[] STOPS = new int[9];
    private static long frameNanos;
    private static float timePhase, breathAmount;
    private static int flowAxis = 2;
    private static int paleTint;
    private static int cachedBase = Integer.MIN_VALUE;
    private static float cachedDark = -1f, cachedHighlight = -1f;
    private static boolean enabled = true, breathing = true;
    private static float speed = .65f, spread = 1.15f, darkStrength = .24f;
    private static float highlightStrength = .58f, highlightWidth = .42f;
    private static float breathingStrength = .025f, breathingSpeed = .38f;

    private HudColorAnimator() {}

    public static void beginFrame(long nanos, boolean animate, float shadingSpeed, float gradientSpread,
                                  float darkAmount, float highlightAmount, float width,
                                  boolean breathe, float breatheAmount, float breatheSpeed,
                                  String flowDirection) {
        frameNanos = nanos;
        enabled = animate;
        speed = clamp(shadingSpeed, .1f, 3f);
        spread = clamp(gradientSpread, .25f, 3f);
        darkStrength = clamp(darkAmount, 0f, .75f);
        highlightStrength = clamp(highlightAmount, 0f, 1f);
        highlightWidth = clamp(width, .12f, 1f);
        breathing = breathe;
        breathingStrength = clamp(breatheAmount, 0f, .15f);
        breathingSpeed = clamp(breatheSpeed, .1f, 3f);
        String direction = flowDirection == null ? "Diagonal" : flowDirection;
        double seconds = (frameNanos % 120_000_000_000L) * 1.0E-9;
        timePhase = (float)(seconds * speed * .115);
        breathAmount = breathing
                ? (float)Math.sin(seconds * breathingSpeed * Math.PI * 2.0) * breathingStrength
                : 0f;
        flowAxis = switch (direction) {
            case "Horizontal" -> 0;
            case "Vertical" -> 1;
            case "Reverse Horizontal" -> 3;
            case "Reverse Vertical" -> 4;
            default -> 2;
        };
    }

    public static int colorAt(int baseArgb, float x, float y) {
        if (!enabled) return baseArgb;
        rebuildStops(baseArgb);
        float coordinate = switch (flowAxis) {
            case 0 -> x;
            case 1 -> y;
            case 3 -> -x;
            case 4 -> -y;
            default -> x * .78f + y * .52f;
        };
        float phase = fract(timePhase - coordinate * (.0048f / spread));
        // Width expands the pale section around the center without making a hard edge.
        float centered = phase - .5f;
        float distance = Math.abs(centered) * 2f;
        float squared = distance * distance;
        float widthMix = (highlightWidth - .12f) / .88f;
        float shaped = squared + (squared * distance - squared) * widthMix;
        float warped = .5f + Math.copySign(.5f * shaped, centered);
        float stopPosition = clamp(warped, 0f, 1f) * 8f;
        int first = Math.min(7, (int)stopPosition);
        float local = stopPosition - first;
        local = local * local * (3f - 2f * local);
        int color = mix(STOPS[first], STOPS[first + 1], local);
        if (breathAmount != 0f) {
            color = breathAmount >= 0f ? mix(color, paleTint, breathAmount)
                    : shade(color, 1f + breathAmount);
        }
        return (baseArgb & 0xFF000000) | (color & 0xFFFFFF);
    }

    private static void rebuildStops(int baseArgb) {
        int rgb = baseArgb & 0xFFFFFF;
        if (rgb == cachedBase && darkStrength == cachedDark && highlightStrength == cachedHighlight) return;
        cachedBase = rgb;
        cachedDark = darkStrength;
        cachedHighlight = highlightStrength;
        int base = 0xFF000000 | rgb;
        int deep = shade(base, 1f - darkStrength);
        int rich = shade(base, 1f - darkStrength * .42f);
        int pale = tintedWhite(base);
        paleTint = pale;
        int bright = mix(base, pale, .24f + highlightStrength * .18f);
        int highlight = mix(base, pale, .48f + highlightStrength * .42f);
        STOPS[0] = deep;
        STOPS[1] = rich;
        STOPS[2] = base;
        STOPS[3] = bright;
        STOPS[4] = highlight;
        STOPS[5] = bright;
        STOPS[6] = base;
        STOPS[7] = rich;
        STOPS[8] = deep;
    }

    /** Pale tint rather than pure white: at least 12.5% of the selected hue remains. */
    private static int tintedWhite(int base) {
        int r = (base >>> 16) & 255, g = (base >>> 8) & 255, b = base & 255;
        return 0xFF000000 | ((223 + (r >> 3)) << 16) | ((223 + (g >> 3)) << 8) | (223 + (b >> 3));
    }

    private static int shade(int color, float factor) {
        int r = Math.round(((color >>> 16) & 255) * factor);
        int g = Math.round(((color >>> 8) & 255) * factor);
        int b = Math.round((color & 255) * factor);
        return (color & 0xFF000000) | clamp255(r) << 16 | clamp255(g) << 8 | clamp255(b);
    }

    private static int mix(int from, int to, float amount) {
        float t = clamp(amount, 0f, 1f);
        int r = Math.round(((from >>> 16) & 255) + (((to >>> 16) & 255) - ((from >>> 16) & 255)) * t);
        int g = Math.round(((from >>> 8) & 255) + (((to >>> 8) & 255) - ((from >>> 8) & 255)) * t);
        int b = Math.round((from & 255) + ((to & 255) - (from & 255)) * t);
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static float fract(float value) { return value - (float)Math.floor(value); }
    private static float clamp(float value, float min, float max) { return Math.max(min, Math.min(max, value)); }
    private static int clamp255(int value) { return Math.max(0, Math.min(255, value)); }
}
