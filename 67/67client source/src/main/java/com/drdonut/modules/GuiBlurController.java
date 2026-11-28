package com.drdonut.modules;

public final class GuiBlurController {

    private static volatile float blurRadius = -1.0F;

    private GuiBlurController() {
    }

    public static void set(float radius) {
        blurRadius = radius;
    }

    public static void clear() {
        blurRadius = -1.0F;
    }

    public static int apply(int fallbackRadius) {
        float radius = blurRadius;
        return radius < 0.0F ? fallbackRadius : Math.round(Math.clamp(radius, 0.0F, 10.0F));
    }

    public static boolean isActive() {
        return blurRadius >= 0.0F;
    }
}
