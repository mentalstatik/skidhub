package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;
import com.zenya.utils.renderer.sky.NebulaSkyPipeline;
import net.minecraft.client.util.math.MatrixStack;

import java.awt.Color;

/** Animated, camera-locked procedural nebula rendered only into untouched sky pixels. */
public final class SkyShaders extends Module {
    public static SkyShaders INSTANCE;
    private final ModeSetting quality = new ModeSetting("Quality", "Medium", "High", "Medium", "Optimized");
    private final ModeSetting skyStyle = new ModeSetting("Sky Style", "Nebula", "Nebula", "Juice", "Flow", "Liquid Glass", "Cyan Grid", "Violet Plasma", "Aurora", "Rose Dust", "Ice Cloud", "Solar Dusk", "Midnight Bloom", "Ember Veil", "Ocean Mist", "Void Prism");
    private final Setting<Float> speed = new Setting<>("Speed", 1.0f, 0.0f, 3.0f);
    private final Setting<Float> intensity = new Setting<>("Intensity", 1.0f, 0.1f, 2.5f);
    private final Setting<Float> opacity = new Setting<>("Opacity", 0.85f, 0.05f, 1.0f);
    private final Setting<Boolean> followGameFov = new Setting<>("Follow Game FOV", true);
    private final Setting<Float> fieldOfView = new Setting<>("Field Of View", 70.0f, 30.0f, 120.0f);
    private final Setting<Color> zenithColor = new Setting<>("Zenith Color", new Color(12, 10, 35));
    private final Setting<Color> horizonColor = new Setting<>("Horizon Color", new Color(53, 29, 78));
    private final Setting<Color> nebulaColorOne = new Setting<>("Nebula Color 1", new Color(118, 54, 255));
    private final Setting<Color> nebulaColorTwo = new Setting<>("Nebula Color 2", new Color(255, 74, 183));
    private final Setting<Color> starColor = new Setting<>("Star Color", new Color(220, 239, 255));

    public SkyShaders() {
        super("Sky Shaders", Category.VISUAL);
        INSTANCE = this;
        setDescription("Smooth camera-aware nebula and flowing shader skies.");
        addSetting(quality); addSetting(skyStyle);
        addSetting(speed);
        addSetting(intensity);
        addSetting(opacity);
        addSetting(followGameFov);
        fieldOfView.visibleWhen(() -> !followGameFov.getValue());
        addSetting(fieldOfView);
        addSetting(zenithColor);
        addSetting(horizonColor);
        addSetting(nebulaColorOne);
        addSetting(nebulaColorTwo);
        addSetting(starColor);
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || mc.gameRenderer == null) return;

        float fov = followGameFov.getValue()
                ? CustomFov.baseFov(mc.options.getFov().getValue().floatValue())
                : fieldOfView.getValue();
        Color zenith = zenithColor.getValue(), horizon = horizonColor.getValue();
        Color one = nebulaColorOne.getValue(), two = nebulaColorTwo.getValue(), stars = starColor.getValue();
        switch (skyStyle.getValue()) {
            case "Juice" -> { zenith = new Color(26, 8, 33); horizon = new Color(86, 22, 51); one = new Color(255, 112, 42); two = new Color(255, 35, 147); stars = new Color(255, 218, 117); }
            case "Liquid Glass" -> { zenith = new Color(1, 9, 14); horizon = new Color(3, 22, 29); one = new Color(28, 199, 224); two = new Color(225, 252, 255); stars = new Color(235, 255, 255); }
            case "Cyan Grid" -> { zenith = new Color(0, 8, 12); horizon = new Color(0, 25, 32); one = new Color(14, 171, 202); two = new Color(211, 251, 255); stars = new Color(244, 255, 255); }
            case "Violet Plasma" -> { zenith = new Color(5, 0, 20); horizon = new Color(21, 0, 48); one = new Color(89, 10, 221); two = new Color(255, 22, 231); stars = new Color(230, 186, 255); }
            case "Aurora" -> { zenith = new Color(7, 28, 42); horizon = new Color(12, 69, 79); one = new Color(35, 220, 157); two = new Color(84, 101, 247); }
            case "Rose Dust" -> { zenith = new Color(45, 10, 35); horizon = new Color(104, 35, 73); one = new Color(219, 80, 159); two = new Color(255, 176, 187); }
            case "Ice Cloud" -> { zenith = new Color(7, 24, 49); horizon = new Color(29, 74, 118); one = new Color(72, 157, 232); two = new Color(155, 238, 255); }
            case "Solar Dusk" -> { zenith = new Color(41, 13, 37); horizon = new Color(107, 34, 58); one = new Color(255, 122, 68); two = new Color(173, 63, 211); }
            case "Midnight Bloom" -> { zenith = new Color(4, 7, 23); horizon = new Color(23, 22, 71); one = new Color(77, 72, 228); two = new Color(226, 111, 255); }
            case "Ember Veil" -> { zenith = new Color(27, 8, 8); horizon = new Color(87, 20, 17); one = new Color(255, 82, 49); two = new Color(255, 194, 80); }
            case "Ocean Mist" -> { zenith = new Color(4, 26, 38); horizon = new Color(18, 77, 98); one = new Color(37, 196, 205); two = new Color(129, 237, 207); }
            case "Void Prism" -> { zenith = new Color(16, 6, 37); horizon = new Color(45, 15, 76); one = new Color(119, 42, 255); two = new Color(63, 217, 255); stars = new Color(255, 235, 255); }
        }
        int divisor = quality.is("High") ? 1 : quality.is("Medium") ? 2 : 3;
        int shape = switch (skyStyle.getValue()) {
            case "Juice" -> 5;
            case "Flow" -> 1;
            case "Liquid Glass" -> 2;
            case "Cyan Grid" -> 3;
            case "Violet Plasma" -> 4;
            default -> 0;
        };
        NebulaSkyPipeline.draw(
                mc.gameRenderer.getCamera().getRotation(),
                speed.getValue(), intensity.getValue(), opacity.getValue(), fov,
                zenith, horizon, one, two, stars, divisor, shape,
                1f, .7f, mc.gameRenderer.getCamera().getCameraPos());
    }
    @Override public void onDisable() { NebulaSkyPipeline.shutdown(); }
    @Override public void onWorldChange() { NebulaSkyPipeline.shutdown(); }
    public static void selectStyle(String style) {
        if (INSTANCE != null && style != null && !INSTANCE.skyStyle.is(style)) INSTANCE.skyStyle.setValue(style);
    }
}
