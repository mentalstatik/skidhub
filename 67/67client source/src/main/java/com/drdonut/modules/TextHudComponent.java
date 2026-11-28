package com.drdonut.modules;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class TextHudComponent extends HudComponent {

    private static final float HEIGHT = 22.0F;

    private static final float FONT_SIZE = 13.0F;

    private static final float HORIZONTAL_PADDING = 9.0F;

    private final ThemeManager themes;

    private final String label;

    private final Supplier<String> valueSupplier;

    public TextHudComponent(String id, ThemeManager themeManager, String label, Supplier<String> supplier, float anchorX, float anchorY, BooleanSupplier booleanSupplier) {
        super(id, anchorX, anchorY, booleanSupplier);
        this.themes = themeManager;
        this.label = label;
        this.valueSupplier = supplier;
    }

    private String currentValue() {
        try {
            return this.valueSupplier.get();
        } catch (Exception exception) {
            return "?";
        }
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        return 9.0F + renderer.textWidth(this.label, 13.0F) + 5.0F + renderer.textWidth(this.currentValue(), 13.0F) + 9.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        return 22.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme clientTheme = this.themes.current();
        float centerY = mouseY + height / 2.0F;
        renderer.rectGradient(mouseX, mouseY, width, height, height / 2.0F, clientTheme.background(), clientTheme.backgroundTo(), true);
        float textX = mouseX + 9.0F;
        textX += renderer.textGradient(this.label, textX, centerY, 13.0F, clientTheme.accentBright(), clientTheme.accent());
        renderer.text(this.currentValue(), textX + 5.0F, centerY, 13.0F, clientTheme.textPrimary());
    }
}
