package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;

public class KeystrokesHud extends HudComponent {

    private static final float keySize;

    private static final float keySpacing;

    private static final float keyFontSize;

    private final ThemeManager themeManager;

    private final Map<String, EasedFloat> keyPressAnimations = new HashMap<>();

    public KeystrokesHud(ThemeManager themes, BooleanSupplier booleanSupplier) {
        super("keystrokes", 0.03F, 0.72F, booleanSupplier);
        this.themeManager = themes;
    }

    @Override
    public float measureWidth(NanoVGRenderer nanoVGRenderer) {
        return 84.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer nanoVGRenderer) {
        float height = 55.0F;
        height += 29.0F;
        return height + 18.6F;
    }

    private float keyPressProgress(String key, boolean pressed) {
        EasedFloat animation = this.keyPressAnimations.computeIfAbsent(key, ignoredKey -> new EasedFloat(110.0F, 0.0F));
        animation.setTarget(pressed ? 1.0F : 0.0F);
        return animation.value();
    }

    private void renderKey(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, String key, String label, boolean pressed, float x, float y, float width, float height) {
        float pressProgress = this.keyPressProgress(key, pressed);
        int keyColor = ArgbColorMath.lerp(ArgbColorMath.withAlpha(-15462118, 0.78F), ArgbColorMath.withAlpha(clientTheme.accent(), 0.85F), pressProgress);
        nanoVGRenderer.rect(x, y, width, height, 6.0F, keyColor);
        int labelColor = ArgbColorMath.lerp(clientTheme.textMuted(), -1, pressProgress);
        nanoVGRenderer.text(label, x + (width - nanoVGRenderer.textWidth(label, 12.5F)) / 2.0F, y + height / 2.0F, 12.5F, labelColor);
    }

    @Override
    public void render(NanoVGRenderer nanoVGRenderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme theme = this.themeManager.current();
        GameOptions options = MinecraftClient.getInstance().options;
        float keyY = mouseY;
        this.renderKey(nanoVGRenderer, theme, "w", "W", isDown(options.forwardKey), mouseX + 26.0F + 3.0F, keyY, 26.0F, 26.0F);
        keyY += 29.0F;
        this.renderKey(nanoVGRenderer, theme, "a", "A", isDown(options.leftKey), mouseX, keyY, 26.0F, 26.0F);
        this.renderKey(nanoVGRenderer, theme, "s", "S", isDown(options.backKey), mouseX + 26.0F + 3.0F, keyY, 26.0F, 26.0F);
        this.renderKey(nanoVGRenderer, theme, "d", "D", isDown(options.rightKey), mouseX + 58.0F, keyY, 26.0F, 26.0F);
        keyY += 29.0F;
        float scratch = (width - 3.0F) / 2.0F;
        this.renderKey(nanoVGRenderer, theme, "lmb", "LMB " + CpsTracker.get(0), isDown(options.attackKey), mouseX, keyY, scratch, 26.0F);
        this.renderKey(nanoVGRenderer, theme, "rmb", "RMB " + CpsTracker.get(1), isDown(options.useKey), mouseX + scratch + 3.0F, keyY, scratch, 26.0F);
        keyY += 29.0F;
        scratch = this.keyPressProgress("space", isDown(options.jumpKey));
        float spaceHeight = 15.6F;
        int spaceColor = ArgbColorMath.lerp(ArgbColorMath.withAlpha(-15462118, 0.78F), ArgbColorMath.withAlpha(theme.accent(), 0.85F), scratch);
        nanoVGRenderer.rect(mouseX, keyY, width, spaceHeight, 6.0F, spaceColor);
        nanoVGRenderer.rect(mouseX + width * 0.25F, keyY + spaceHeight / 2.0F - 1.25F, width * 0.5F, 2.5F, 1.25F, ArgbColorMath.lerp(theme.textMuted(), -1, scratch));
    }

    private static boolean isDown(KeyBinding keyBinding) {
        return keyBinding.isPressed();
    }

    static {
        keyFontSize = 12.5F;
        keySpacing = 3.0F;
        keySize = 26.0F;
    }
}
