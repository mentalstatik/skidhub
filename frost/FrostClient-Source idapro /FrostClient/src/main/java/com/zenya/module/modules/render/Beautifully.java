package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;

/** Smooth camera presentation ported from the supplied Beautifully module. */
public final class Beautifully extends Module {
    public static Beautifully INSTANCE;
    private final Setting<Boolean> smoothF5 = new Setting<>("Smooth F5", true);
    private final Setting<Boolean> smoothFreelook = new Setting<>("Smooth Freelook", true);
    private final Setting<Float> cameraSpeed = new Setting<>("Camera Speed", 8f, 2f, 20f);
    public Beautifully() { super("Beautifully", Category.VISUAL); INSTANCE = this;
        setDescription("Smoothly blends first-person, third-person and Freelook camera distance.");
        addSetting(smoothF5); addSetting(smoothFreelook); addSetting(cameraSpeed); }
    public static boolean smoothCamera() { return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.smoothF5.getValue(); }
    public static float speed() { return INSTANCE == null ? 8f : INSTANCE.cameraSpeed.getValue(); }
    public static boolean smoothFreelook() { return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.smoothFreelook.getValue(); }
}
