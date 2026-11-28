package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.renderer.RenderUtil;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.hit.EntityHitResult;

public final class CustomCrosshair extends Module {
    private static CustomCrosshair INSTANCE;
    private final ModeSetting mode = new ModeSetting("Look", "Open Cross", "Cross", "Circle", "Dot", "FS",
            "Open Cross", "T Cross", "Ring Dot", "Brackets", "Chevron", "Diamond", "Star",
            "Dot Cross", "Hexagon", "Dynamic Bloom", "Pulse Ring", "Double Chevron");
    private final Setting<Color> color = new Setting<>("Color", Color.WHITE);
    private final Setting<Integer> size = new Setting<>("Size", 5, 1, 16);
    private final Setting<Integer> thickness = new Setting<>("Thickness", 1, 1, 5);
    private final Setting<Float> gap = new Setting<>("Gap", 3f, 0f, 12f);
    private final Setting<Boolean> outline = new Setting<>("Outline", true);
    private final Setting<Boolean> centerDot = new Setting<>("Center Dot", false);
    private final Setting<Boolean> dynamic = new Setting<>("Cooldown Motion", false);
    private final Setting<Boolean> targetTint = new Setting<>("Target Color", false);
    private final Setting<Color> targetColor = new Setting<>("On Target", new Color(126, 245, 196));
    private float animatedGap;
    private long lastFrame;

    public CustomCrosshair() {
        super("Custom Crosshair", Category.VISUAL);
        setDescription("Sixteen crisp reticles with adjustable spacing, outlines and smooth cooldown motion");
        addSetting(mode); addSetting(color); addSetting(size); addSetting(thickness); addSetting(gap);
        addSetting(outline); addSetting(centerDot); addSetting(dynamic); addSetting(targetTint); addSetting(targetColor);
        targetColor.visibleWhen(targetTint::getValue);
        INSTANCE = this;
    }
    public static CustomCrosshair getInstance() { return INSTANCE; }
    public static boolean customCrosshairActive() { return INSTANCE != null && INSTANCE.isEnabled(); }
    @Override public void onEnable() { animatedGap = gap.getValue(); lastFrame = 0; }

    public void renderCrosshair(DrawContext context) {
        if (mc.currentScreen != null || mc.player == null || mc.options.hudHidden) return;
        float cx = mc.getWindow().getScaledWidth() * .5f, cy = mc.getWindow().getScaledHeight() * .5f;
        long now = System.nanoTime();
        double dt = lastFrame == 0 ? 1.0 / 60 : Math.min(.1, (now - lastFrame) / 1e9);
        lastFrame = now;
        float wantedGap = gap.getValue() + (dynamic.getValue() ? (1 - mc.player.getAttackCooldownProgress(.5f)) * 4 : 0);
        animatedGap += (wantedGap - animatedGap) * (float) (1 - Math.exp(-dt * 16));
        int c = targetTint.getValue() && mc.crosshairTarget instanceof EntityHitResult ? targetColor.getValue().getRGB() : color.getValue().getRGB();
        float s = size.getValue(), t = thickness.getValue(), g = animatedGap;
        switch (mode.getValue()) {
            case "FS" -> context.drawText(mc.textRenderer, "FS", Math.round(cx - mc.textRenderer.getWidth("FS") * .5f), Math.round(cy - 4), c, outline.getValue());
            case "Dot" -> dot(context, cx, cy, Math.max(1, t), c);
            case "Circle", "Ring Dot", "Pulse Ring" -> {
                float extraRing = mode.is("Pulse Ring") ? (float) Math.sin(now / 2e8) * 1.2f : 0f;
                ring(context, cx, cy, s + (dynamic.getValue() ? g - gap.getValue() : 0) + extraRing, t, c);
                if (mode.is("Ring Dot") || mode.is("Pulse Ring")) dot(context, cx, cy, Math.max(.8f, t * .6f), c);
            }
            case "Cross" -> {
                line(context, cx - s, cy, cx + s, cy, t, c);
                line(context, cx, cy - s, cx, cy + s, t, c);
            }
            case "Open Cross", "T Cross", "Dot Cross", "Dynamic Bloom" -> {
                float bloomG = mode.is("Dynamic Bloom") ? g * 1.5f : g;
                line(context, cx - bloomG - s, cy, cx - bloomG, cy, t, c);
                line(context, cx + bloomG, cy, cx + bloomG + s, cy, t, c);
                line(context, cx, cy + bloomG, cx, cy + bloomG + s, t, c);
                if (!mode.is("T Cross")) line(context, cx, cy - bloomG - s, cx, cy - bloomG, t, c);
                if (mode.is("Dot Cross")) dot(context, cx, cy, Math.max(.8f, t * .6f), c);
            }
            case "Brackets" -> {
                float r = g + s * .5f;
                for (int sign : new int[]{-1, 1}) {
                    line(context, cx + sign * r, cy - s, cx + sign * r, cy + s, t, c);
                    line(context, cx + sign * r, cy - s, cx + sign * (r - s * .45f), cy - s, t, c);
                    line(context, cx + sign * r, cy + s, cx + sign * (r - s * .45f), cy + s, t, c);
                }
            }
            case "Chevron", "Double Chevron" -> {
                line(context, cx - s, cy + s * .55f, cx, cy - s * .4f, t, c);
                line(context, cx, cy - s * .4f, cx + s, cy + s * .55f, t, c);
                if (mode.is("Double Chevron")) {
                    line(context, cx - s, cy - s * .55f, cx, cy + s * .4f, t, c);
                    line(context, cx, cy + s * .4f, cx + s, cy - s * .55f, t, c);
                }
            }
            case "Diamond", "Hexagon" -> {
                if (mode.is("Hexagon")) {
                    for (int i = 0; i < 6; i++) {
                        double a1 = i * Math.PI / 3, a2 = (i + 1) * Math.PI / 3;
                        line(context, (float)(cx + Math.cos(a1) * s), (float)(cy + Math.sin(a1) * s),
                                      (float)(cx + Math.cos(a2) * s), (float)(cy + Math.sin(a2) * s), t, c);
                    }
                } else {
                    line(context, cx, cy - s, cx + s, cy, t, c);
                    line(context, cx + s, cy, cx, cy + s, t, c);
                    line(context, cx, cy + s, cx - s, cy, t, c);
                    line(context, cx - s, cy, cx, cy - s, t, c);
                }
            }
            case "Star" -> {
                for (int i = 0; i < 8; i++) {
                    double a = i * Math.PI / 4;
                    float dx = (float) Math.cos(a), dy = (float) Math.sin(a);
                    float reach = g + s * ((i & 1) == 0 ? 1 : .55f);
                    line(context, cx + dx * g, cy + dy * g, cx + dx * reach, cy + dy * reach, t, c);
                }
                dot(context, cx, cy, Math.max(.8f, t * .6f), c);
            }
        }
        if (centerDot.getValue() && !mode.is("Dot") && !mode.is("Ring Dot") && !mode.is("Star") && !mode.is("Dot Cross") && !mode.is("Pulse Ring")) dot(context, cx, cy, Math.max(.8f, t * .6f), c);
    }

    private void line(DrawContext context, float x1, float y1, float x2, float y2, float width, int color) {
        float length = (float) Math.hypot(x2 - x1, y2 - y1);
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x1, y1);
        context.getMatrices().rotate((float) Math.atan2(y2 - y1, x2 - x1));
        if (outline.getValue()) RenderUtil.drawRoundedRect(context, -1, -width * .5f - 1, length + 2, width + 2, (width + 2) * .5f, 0xBC080C12, false);
        RenderUtil.drawRoundedRect(context, 0, -width * .5f, length, width, width * .5f, color, false);
        context.getMatrices().popMatrix();
    }
    private void dot(DrawContext context, float cx, float cy, float radius, int color) {
        if (outline.getValue()) RenderUtil.drawRoundedRect(context, cx - radius - 1, cy - radius - 1, radius * 2 + 2, radius * 2 + 2, radius + 1, 0xBC080C12, false);
        RenderUtil.drawRoundedRect(context, cx - radius, cy - radius, radius * 2, radius * 2, radius, color, false);
    }
    private void ring(DrawContext context, float cx, float cy, float radius, float width, int color) {
        if (outline.getValue()) RenderUtil.drawOutline(context, cx - radius - 1, cy - radius - 1, radius * 2 + 2, radius * 2 + 2, radius + 1, width + 2, 0xBC080C12, false);
        RenderUtil.drawOutline(context, cx - radius, cy - radius, radius * 2, radius * 2, radius, width, color, false);
    }
}
