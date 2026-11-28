package padej.soup.base.util.render;

public final class TotemRenderContext {
// Sourced by 648k.exe
    private static final ThreadLocal<Float> ALPHA = ThreadLocal.withInitial(() -> 1.0F);

    private TotemRenderContext() {
    }

    public static void begin(float alpha) {
        ALPHA.set(Math.max(0.0F, Math.min(1.0F, alpha)));
    }

    public static void end() {
        ALPHA.remove();
    }

    public static float getAlpha() {
        return ALPHA.get();
    }
}

