package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.Identifier;

public class PotionEffectsHudComponent extends HudComponent {

    private static final float ROW_HEIGHT;

    private static final float ICON_SIZE;

    private static final float ROW_PADDING;

    private static final float FONT_SIZE;

    private final ThemeManager themes;

    public PotionEffectsHudComponent(ThemeManager themeManager, BooleanSupplier booleanSupplier) {
        super("potions", 0.995F, 0.6F, booleanSupplier);
        this.themes = themeManager;
    }

    private List<StatusEffectInstance> effects() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return List.of();
        }
        ArrayList<StatusEffectInstance> sorted = new ArrayList<>(player.getStatusEffects());
        sorted.sort(Comparator.comparingInt(StatusEffectInstance::getDuration).reversed());
        return sorted;
    }

    private static String label(StatusEffectInstance effect) {
        String effectName = ((StatusEffect) effect.getEffectType().comp_349()).getName().getString();
        int amplifier = effect.getAmplifier();
        return amplifier > 0 ? effectName + " " + (amplifier + 1) : effectName;
    }

    private static String timer(StatusEffectInstance effect) {
        if (effect.isInfinite()) {
            return "∞";
        }
        int totalSeconds = effect.getDuration() / 20;
        return String.format("%d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

    @Override
    public float measureWidth(NanoVGRenderer nanoVGRenderer) {
        float widest = 110.0F;
        for (StatusEffectInstance effect : this.effects()) {
            widest = Math.max(widest, 31.0F + nanoVGRenderer.textWidth(label(effect), 12.5F) + 10.0F + nanoVGRenderer.textWidth(timer(effect), 12.5F) + 7.0F);
        }
        return widest;
    }

    @Override
    public float measureHeight(NanoVGRenderer nanoVGRenderer) {
        return Math.max(24.0F, this.effects().size() * 24.0F);
    }

    @Override
    public void render(NanoVGRenderer nanoVGRenderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme theme = this.themes.current();
        List<StatusEffectInstance> effects = this.effects();
        if (!effects.isEmpty()) {
            boolean rightAnchored = this.rightAnchored();
            float rowY = mouseY;
            for (StatusEffectInstance effect : effects) {
                float labelWidth = nanoVGRenderer.textWidth(label(effect), 12.5F);
                float timerWidth = nanoVGRenderer.textWidth(timer(effect), 12.5F);
                float rowWidth = 31.0F + labelWidth + 10.0F + timerWidth + 7.0F;
                float rowX = rightAnchored ? mouseX + width - rowWidth : mouseX;
                float rowTextY = rowY + 12.0F;
                nanoVGRenderer.rect(rowX, rowY + 1.0F, rowWidth, 22.0F, 7.0F, ArgbColorMath.withAlpha(-15462118, 0.78F));
                Identifier iconId = effect.getEffectType().getKey().map(identifier -> identifier.getValue()).orElse(null);
                if (iconId != null) {
                    int iconImage = NanoVGImageManager.fromResource(Identifier.of(iconId.getNamespace(), "textures/mob_effect/" + iconId.getPath() + ".png"));
                    if (iconImage > 0) {
                        nanoVGRenderer.imagePattern(iconImage, rowX + 7.0F, rowTextY - 9.0F, 18.0F, 18.0F, rowX + 7.0F, rowTextY - 9.0F, 18.0F, 18.0F, 1.0F);
                    }
                }
                nanoVGRenderer.text(label(effect), rowX + 7.0F + 18.0F + 6.0F, rowTextY, 12.5F, theme.textPrimary());
                nanoVGRenderer.textGradient(timer(effect), rowX + rowWidth - 7.0F - timerWidth, rowTextY, 12.5F, theme.accentBright(), theme.accent());
                rowY += 24.0F;
            }
        }
    }

    static {
        FONT_SIZE = 12.5F;
        ROW_PADDING = 7.0F;
        ICON_SIZE = 18.0F;
        ROW_HEIGHT = 24.0F;
    }
}
