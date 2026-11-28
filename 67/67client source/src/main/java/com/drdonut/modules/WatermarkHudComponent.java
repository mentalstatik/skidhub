package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.function.BooleanSupplier;

public class WatermarkHudComponent extends HudComponent {

    private static final float HEIGHT;

    private static final float HORIZONTAL_PADDING;

    private static final float LOGO_FONT_SIZE;

    private static final float LABEL_FONT_SIZE;

    private final ThemeManager themes;

    public WatermarkHudComponent(ThemeManager themeManager, BooleanSupplier booleanSupplier) {
        super("watermark", 0.006F, 0.01F, booleanSupplier);
        this.themes = themeManager;
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        return 13.0F + renderer.textWidth("67", 18.0F) + 7.0F + renderer.textWidth("client", 14.0F) + 13.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        return 30.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme clientTheme = this.themes.current();
        float centerY = mouseY + height / 2.0F;
        float pulse = (float) (0.5 + 0.5 * Math.sin(System.nanoTime() / 8.0E8));
        float slide = (float) (0.5 + 0.5 * Math.sin(System.nanoTime() / 4.8E8));
        int colorStart = ArgbColorMath.lerp(clientTheme.accentBright(), clientTheme.accent(), slide);
        int colorEnd = ArgbColorMath.lerp(clientTheme.accent(), clientTheme.accentBright(), slide);
        renderer.glow(mouseX, mouseY, width, height, height / 2.0F, 8.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.1F + 0.1F * pulse));
        renderer.rectGradient(mouseX, mouseY, width, height, height / 2.0F, ArgbColorMath.withAlpha(-15264995, 0.88F), ArgbColorMath.withAlpha(-15856878, 0.88F), true);
        renderer.rectOutline(mouseX, mouseY, width, height, height / 2.0F, 1.0F, ArgbColorMath.withAlpha(ArgbColorMath.lerp(clientTheme.accent(), clientTheme.accentBright(), pulse), 0.55F));
        float textX = mouseX + 13.0F;
        renderer.textGlow("67", textX, centerY, 18.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.45F + 0.3F * pulse));
        renderer.textGradient("67", textX, centerY, 18.0F, colorStart, colorEnd);
        textX += renderer.textWidth("67", 18.0F) + 7.0F;
        renderer.circle(textX - 4.5F, centerY, 1.4F, ArgbColorMath.withAlpha(clientTheme.textMuted(), 0.8F));
        renderer.text("client", textX, centerY, 14.0F, ArgbColorMath.withAlpha(-856073, 0.92F));
    }

    static {
        LABEL_FONT_SIZE = 14.0F;
        LOGO_FONT_SIZE = 18.0F;
        HORIZONTAL_PADDING = 13.0F;
        HEIGHT = 30.0F;
    }
}
