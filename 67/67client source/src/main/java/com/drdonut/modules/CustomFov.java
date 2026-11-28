package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class CustomFov extends Module {

    private static final double EASE_SPEED;

    private static final double SPRINT_SPEED;

    public final NumberSetting fov = this.addSetting(new NumberSetting("FOV", "Target field of view", 95.0, 30.0, 140.0, 1.0, "°").withLabel(degrees -> (int) degrees + "° · " + tag((int) degrees)));

    public final BoolSetting smooth = this.addSetting(new BoolSetting("Smooth", "Ease FOV changes in and out", true));

    public final BoolSetting noSprintZoom = this.addSetting(new BoolSetting("No Sprint Zoom", "Cancel the vanilla sprint / speed FOV punch", true));

    public final BoolSetting speedFov = this.addSetting(new BoolSetting("Speed FOV", "Widen the view with your movement speed", false));

    public final NumberSetting speedStrength = this.addSetting(new NumberSetting("Speed Strength", "Extra degrees at full sprint", 12.0, 0.0, 30.0, 1.0, "°"));

    private double current = -1.0;

    private long lastNanos = 0L;

    public CustomFov() {
        super("CustomFOV", "Overrides the field of view", Category.MISC);
        this.speedStrength.visibleWhen(this.speedFov::get);
    }

    public float fovMultiplier(float vanillaMultiplier) {
        MinecraftClient client = MinecraftClient.getInstance();
        int configuredFov = (Integer) client.options.getFov().getValue();
        if (configuredFov <= 0) {
            return vanillaMultiplier;
        }
        double targetFov = this.isEnabled() ? this.fov.get() + this.speedBonus(client) : configuredFov;
        long timestamp = System.nanoTime();
        double elapsedSeconds = this.lastNanos == 0L ? 0.0 : (timestamp - this.lastNanos) / 1.0E9;
        this.lastNanos = timestamp;
        if (this.current < 0.0) {
            this.current = configuredFov;
        }
        if (!this.smooth.get()) {
            this.current = targetFov;
        } else {
            double blend = 1.0 - Math.exp(-12.0 * Math.max(0.0, elapsedSeconds));
            this.current = this.current + (targetFov - this.current) * blend;
            if (Math.abs(this.current - targetFov) < 0.05) {
                this.current = targetFov;
            }
        }
        if (!this.isEnabled() && this.current == configuredFov) {
            return vanillaMultiplier;
        }
        float sprintMultiplier = this.isEnabled() && this.noSprintZoom.get() ? 1.0F : vanillaMultiplier;
        return (float) (this.current / configuredFov) * sprintMultiplier;
    }

    public double currentFov() {
        return this.current;
    }

    private double speedBonus(MinecraftClient client) {
        if (!this.speedFov.get()) {
            return 0.0;
        }
        ClientPlayerEntity entity = client.player;
        if (entity == null) {
            return 0.0;
        }
        Vec3d velocity = entity.getVelocity();
        double horizontalSpeed = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        double speedRatio = Math.min(1.0, horizontalSpeed / 0.2825);
        return this.speedStrength.getFloat() * speedRatio;
    }

    private static String tag(int fovDegrees) {
        if (fovDegrees <= 45) {
            return "Tunnel";
        } else if (fovDegrees <= 65) {
            return "Focused";
        } else if (fovDegrees <= 80) {
            return "Normal";
        } else if (fovDegrees <= 100) {
            return "Wide";
        } else {
            return fovDegrees <= 118 ? "Ultra" : "Fisheye";
        }
    }

    static {
        SPRINT_SPEED = 0.2825;
        EASE_SPEED = 12.0;
    }
}
