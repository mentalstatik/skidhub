package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;
import com.zenya.utils.renderer.itemglow.ItemGlowRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import java.awt.Color;

public final class ItemGlow extends Module {
    public static ItemGlow INSTANCE;
    public final ModeSetting effectMode = new ModeSetting("Effect", "Glow", "Glow", "Hands Flame");
    public final Setting<Integer> level = new Setting<>("Glow Level", 1, 1, 4);
    public final Setting<Float> bloomBoost = new Setting<>("Bloom Boost", 1f, .25f, 3f);
    public final Setting<Float> brightness = new Setting<>("Glow Brightness", 1.7f, .5f, 3f);
    public final Setting<Boolean> matchItemColor = new Setting<>("Match Item Color", false);
    public final Setting<Boolean> performanceMode = new Setting<>("Performance Mode", true);
    public final Setting<Boolean> droppedItems = new Setting<>("Dropped Items", false);
    public final Setting<Boolean> movingGlow = new Setting<>("Moving Glow", false);
    public final Setting<Float> movingSpeed = new Setting<>("Moving Speed", 1f, .2f, 3f).visibleWhen(movingGlow::getValue);
    public final Setting<Integer> droppedRange = new Setting<>("Dropped Range", 24, 4, 64);
    public final Setting<Color> glowColor = new Setting<>("Glow Color", new Color(161, 123, 255));
    public final Setting<Boolean> separateOffhand = new Setting<>("Separate Offhand Color", false);
    public final Setting<Color> offhandColor = new Setting<>("Offhand Color", new Color(255, 192, 112));
    public final Setting<Boolean> glassFill = new Setting<>("Glass Fill", false);
    public final Setting<Boolean> wholeHand = new Setting<>("Whole Hand", true).visibleWhen(glassFill::getValue);
    public final Setting<Float> fillOpacity = new Setting<>("Fill Opacity", .28f, 0f, 1f).visibleWhen(glassFill::getValue);
    public final Setting<Float> glassSheen = new Setting<>("Glass Sheen", .45f, 0f, 1f).visibleWhen(glassFill::getValue);
    public final ModeSetting fillAnimation = new ModeSetting("Fill Animation", "Shimmer", "Still", "Shimmer", "Pulse", "Wave");
    public final Setting<Float> fillSpeed = new Setting<>("Fill Speed", 1f, .1f, 3f)
            .visibleWhen(() -> glassFill.getValue() && !fillAnimation.is("Still"));
    public final Setting<Boolean> flameOnlyItems = new Setting<>("Only Items", false);
    public final ModeSetting flameColorMode = new ModeSetting("Flame Color Mode", "Item",
            "Item", "Custom", "Theme", "Rainbow");
    public final Setting<Color> flameColor = new Setting<>("Flame Color", new Color(255, 255, 255, 230));
    public final Setting<Float> flameStrength = new Setting<>("Flame Strength", .85f, 0f, 2f);
    public final Setting<Float> flameRiseSpeed = new Setting<>("Rise Speed", 0f, 0f, 2f);
    public final Setting<Float> flameWobble = new Setting<>("Wobble", .65f, 0f, 2f);
    public final Setting<Float> flameLength = new Setting<>("Flame Length", .95f, .1f, 2.5f);
    public final Setting<Float> flameBrightness = new Setting<>("Flame Brightness", .9f, 0f, 2f);
    public final Setting<Float> flameWidth = new Setting<>("Flame Width", 1f, .1f, 3f);
    public final Setting<Float> flameFire = new Setting<>("Fire Spread", 1f, 0f, 3f);
    public final Setting<Float> flameTurbulence = new Setting<>("Turbulence", 1f, 0f, 3f);

    public ItemGlow() {
        super("Item Glow", Category.VISUAL);
        INSTANCE = this;
        setDescription("Soft held-item bloom, translucent glass, or animated first-person hand flames.");
        addSetting(effectMode);
        addSetting(level); addSetting(bloomBoost); addSetting(brightness); addSetting(matchItemColor); addSetting(performanceMode);
        glowColor.visibleWhen(() -> !matchItemColor.getValue());
        separateOffhand.visibleWhen(() -> !matchItemColor.getValue());
        offhandColor.visibleWhen(() -> !matchItemColor.getValue() && separateOffhand.getValue());
        addSetting(glowColor); addSetting(separateOffhand); addSetting(offhandColor);
        addSetting(movingGlow); addSetting(movingSpeed);
        fillAnimation.visibleWhen(glassFill::getValue);
        addSetting(glassFill); addSetting(wholeHand); addSetting(fillOpacity); addSetting(glassSheen);
        addSetting(fillAnimation); addSetting(fillSpeed);
        java.util.function.Supplier<Boolean> flame = () -> effectMode.is("Hands Flame");
        flameOnlyItems.visibleWhen(flame); flameColorMode.visibleWhen(flame);
        flameColor.visibleWhen(() -> flame.get() && flameColorMode.is("Custom"));
        flameStrength.visibleWhen(flame); flameRiseSpeed.visibleWhen(flame); flameWobble.visibleWhen(flame);
        flameLength.visibleWhen(flame); flameBrightness.visibleWhen(flame); flameWidth.visibleWhen(flame);
        flameFire.visibleWhen(flame); flameTurbulence.visibleWhen(flame);
        addSetting(flameOnlyItems); addSetting(flameColorMode); addSetting(flameColor);
        addSetting(flameStrength); addSetting(flameRiseSpeed); addSetting(flameWobble); addSetting(flameLength);
        addSetting(flameBrightness); addSetting(flameWidth); addSetting(flameFire); addSetting(flameTurbulence);
        addSetting(droppedItems); addSetting(droppedRange);
        droppedRange.visibleWhen(droppedItems::getValue);
    }
    // Fixed preset cannot be replaced by old quality/debug settings in imported configs.
    public float glowRadius() { return 6.5f + (Math.clamp(level.getValue(), 1, 4) - 1) * 2f; }
    public float glowStrength() { return (1f + (Math.clamp(level.getValue(), 1, 4) - 1) * .2f) * Math.clamp(bloomBoost.getValue(), .25f, 3f); }
    public int sampleCount() { return performanceMode.getValue() ? 6 : 20; }
    public int passes() { return 1; }
    /** A lower-resolution bloom mask retains the soft edge while substantially reducing GPU work. */
    public int blurScale() { return performanceMode.getValue() ? 4 : 1; }
    public boolean flameMode() { return effectMode.is("Hands Flame"); }
    public boolean usesItemColor() { return matchItemColor.getValue() || flameMode() && flameColorMode.is("Item"); }
    public boolean captureArm() {
        return glassFill.getValue() && wholeHand.getValue() || flameMode() && !flameOnlyItems.getValue();
    }
    public Color colorFor(Hand hand, ItemStack stack) {
        if (hand != null && flameMode()) {
            if (flameColorMode.is("Custom")) return flameColor.getValue();
            if (flameColorMode.is("Theme")) return com.zenya.module.modules.client.Themes.getAccent();
            if (flameColorMode.is("Rainbow")) {
                float hue = (System.currentTimeMillis() % 4000L) / 4000f;
                return new Color((Color.HSBtoRGB(hue, .72f, 1f) & 0xFFFFFF) | 0xE6000000, true);
            }
        }
        return hand == Hand.OFF_HAND && separateOffhand.getValue() ? offhandColor.getValue() : glowColor.getValue();
    }
    @Override public void onDisable() { ItemGlowRenderer.shutdown(); }
    @Override public void onWorldChange() { ItemGlowRenderer.clearFrame(); }
    public static boolean active() { return !PerformanceMode.active() && INSTANCE != null && INSTANCE.isEnabled() && mc.player != null && mc.world != null; }
}
