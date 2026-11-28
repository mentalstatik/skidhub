package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import net.minecraft.util.math.MathHelper;

public final class CustomFov extends Module {
    private static CustomFov instance;
    public final Setting<Float> fov = new Setting<>("FOV", 120f, 30f, 170f);
    public final Setting<Boolean> forwardHands = new Setting<>("Hands Follow FOV", false);

    public CustomFov() {
        super("Custom FOV", Category.VISUAL);
        setDescription("Set your world field of view beyond the vanilla limit, up to 170 degrees");
        addSetting(fov);
        addSetting(forwardHands);
        instance = this;
    }

    public static float baseFov(float vanilla) {
        if (instance == null || !instance.isEnabled()) return vanilla;
        float value = instance.fov.getValue();
        return Float.isFinite(value) ? MathHelper.clamp(value, 30f, 170f) : vanilla;
    }

    public static float worldFov(float rendered, float vanillaBase) {
        if (instance == null || !instance.isEnabled() || vanillaBase <= 0f) return rendered;
        // Preserve sprinting, underwater and death effects, keeping projection below 180 degrees.
        return MathHelper.clamp(rendered * baseFov(vanillaBase) / vanillaBase, 1f, 179f);
    }

    public static float handFov(float rendered) {
        if (instance == null || !instance.isEnabled() || !instance.forwardHands.getValue()) return rendered;
        return MathHelper.clamp(rendered * Math.max(1f, baseFov(70f) / 70f), 1f, 170f);
    }
}
