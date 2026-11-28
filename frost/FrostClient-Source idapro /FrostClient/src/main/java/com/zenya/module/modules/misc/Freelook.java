package com.zenya.module.modules.misc;

import com.zenya.module.ActivatableModule;
import com.zenya.module.Category;
import com.zenya.setting.Setting;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;

public final class Freelook extends ActivatableModule {
    private static final float MIN_DISTANCE = 1.0f;
    private static final float MAX_DISTANCE = 15.0f;
    private static final float MIN_SENSITIVITY = 0.1f;
    private static final float MAX_SENSITIVITY = 3.0f;

    public static Freelook instance;

    private final Setting<Float> distance = new Setting<>("Distance", 4.0f, MIN_DISTANCE, MAX_DISTANCE);
    private final Setting<Float> sensitivity = new Setting<>("Sensitivity", 1.0f, MIN_SENSITIVITY, MAX_SENSITIVITY);

    private boolean active;
    private Perspective savedPerspective;
    private boolean savedChunkCullingEnabled;
    private float cameraYaw;
    private float cameraPitch;


    public Freelook() {
        super("FreeLook", Category.RENDER);
        setDescription("Lets you swing the third-person camera around independently of your character so you can look behind without turning.");
        instance = this;
        addSetting(distance);
        addSetting(sensitivity);
    }

    @Override
    public void onEnable() {
        active = false;
        savedPerspective = null;
        activateCamera();
    }

    @Override
    public void onDisable() {
        deactivateCamera();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.options == null || mc.getWindow() == null) {
            deactivateCamera();
            return;
        }

        if (active) {
            ensureCameraState();
        }
    }

    @Override
    public void onActivationKeyPressed() {
        if (!isEnabled()) {
            return;
        }

        if (active) {
            deactivateCamera();
        } else {
            activateCamera();
        }
    }

    public boolean isCameraActive() {
        return isEnabled() && active && mc.player != null;
    }

    public void consumeMouseDelta(double deltaX, double deltaY) {
        if (!isCameraActive()) {
            return;
        }
        double multiplier = 0.15D * getSensitivity();
        cameraYaw = MathHelper.wrapDegrees(cameraYaw + (float) (deltaX * multiplier));
        cameraPitch = MathHelper.clamp(cameraPitch + (float) (deltaY * multiplier), -90.0f, 90.0f);
    }

    public float getCameraYaw() {
        return cameraYaw;
    }

    public float getCameraPitch() {
        return cameraPitch;
    }

    public float getDistance() {
        return MathHelper.clamp(distance.getValue(), MIN_DISTANCE, MAX_DISTANCE);
    }

    public boolean shouldWallClip() {
        return true;
    }

    public float getSensitivity() {
        return MathHelper.clamp(sensitivity.getValue(), MIN_SENSITIVITY, MAX_SENSITIVITY);
    }


    private void activateCamera() {
        if (active || mc.player == null || mc.options == null) {
            ensureCameraState();
            return;
        }

        savedPerspective = mc.options.getPerspective();
        savedChunkCullingEnabled = mc.chunkCullingEnabled;
        mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        mc.chunkCullingEnabled = false;
        cameraYaw = mc.player.getYaw();
        cameraPitch = mc.player.getPitch();
        active = true;
    }

    private void ensureCameraState() {
        if (!active || mc.options == null) {
            return;
        }

        if (!mc.options.getPerspective().isFrontView() && !mc.options.getPerspective().isFirstPerson()) {
            return;
        }

        mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        mc.chunkCullingEnabled = false;
    }

    private void deactivateCamera() {
        if (!active) {
            return;
        }

        active = false;
        if (mc.options != null) {
            mc.options.setPerspective(savedPerspective == null ? Perspective.FIRST_PERSON : savedPerspective);
        }
        mc.chunkCullingEnabled = savedChunkCullingEnabled;
    }
}
