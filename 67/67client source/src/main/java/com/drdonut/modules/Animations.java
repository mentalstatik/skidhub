package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class Animations extends Module {

    public final NumberSetting speed = this.addSetting(new NumberSetting("Swing Speed", "Swing tempo (<1 = slower/smoother)", 0.3, 0.1, 3.0, 0.1, "x"));

    public final ModeSetting swingStyle = this.addSetting(new ModeSetting("Swing Style", "Timing curve used during a swing", "Vanilla", "Vanilla", "Smooth", "Snappy", "Heavy"));

    public final NumberSetting swingForce = this.addSetting(new NumberSetting("Swing Force", "Strength of the visible swing", 1.0, 0.0, 3.0, 0.1, "x"));

    public final ModeSetting swingMotion = this.addSetting(new ModeSetting("Swing Motion", "Shape of the first-person swing", "Vanilla", "Vanilla", "Compact", "Rotate", "Static"));

    public final NumberSetting swingArc = this.addSetting(new NumberSetting("Swing Arc", "How much of the selected swing arc is used", 100.0, 0.0, 100.0, 5.0, "%"));

    public final NumberSetting pitchMovement = this.addSetting(new NumberSetting("Pitch Movement", "Peak pitch movement used by Rotate", 35.0, -90.0, 90.0, 5.0, "deg"));

    public final BoolSetting noReequip = this.addSetting(new BoolSetting("No Re-equip", "Keep the held item raised after attacks and item updates", true));

    public final NumberSetting centerPull = this.addSetting(new NumberSetting("Center Pull", "Pull the hand horizontally toward the screen center", 0.0, -0.15, 0.38, 0.01));

    public final NumberSetting liftY = this.addSetting(new NumberSetting("Lift", "Extra vertical hand position", 0.0, -0.15, 0.25, 0.01));

    public final NumberSetting liftZ = this.addSetting(new NumberSetting("Depth", "Extra hand depth", 0.0, -0.25, 0.15, 0.01));

    public final NumberSetting handPitch = this.addSetting(new NumberSetting("Hand Pitch", "Base first-person hand pitch", 0.0, -180.0, 180.0, 5.0, "deg"));

    public final NumberSetting handYaw = this.addSetting(new NumberSetting("Hand Yaw", "Base first-person hand yaw", 0.0, -180.0, 180.0, 5.0, "deg"));

    public final NumberSetting handRoll = this.addSetting(new NumberSetting("Hand Roll", "Base first-person hand roll", 0.0, -180.0, 180.0, 5.0, "deg"));

    public Animations() {
        super("Animations", "Smooth, consistent first-person hand and item motion", Category.CLIENT);
        this.pitchMovement.visibleWhen(this::isRotateMotion);
    }

    public float multiplier() {
        return this.speed.getFloat();
    }

    public float remapSwingProgress(float progress) {
        float curve = styleCurve(this.swingStyle.get(), Math.clamp(progress, 0.0F, 1.0F));
        return Math.min(1.0F, curve * this.swingForce.getFloat());
    }

    public float pitchSwingOffset(float progress) {
        float curve = styleCurve(this.swingStyle.get(), Math.clamp(progress, 0.0F, 1.0F));
        float sine = (float) Math.sin(Math.PI * curve);
        return this.pitchMovement.getFloat() * this.swingArcScale() * this.swingForce.getFloat() * sine;
    }

    public boolean isRotateMotion() {
        return this.swingMotion.is("Rotate");
    }

    public float swingArcScale() {
        return this.swingArc.getFloat() / 100.0F;
    }

    public boolean keepsItemRaised() {
        return this.isRotateMotion() || this.noReequip.get();
    }

    private static float styleCurve(String style, float progress) {
        return switch(style) {
            case "Smooth" ->
                0.5F - 0.5F * (float) Math.cos(Math.PI * progress);
            case "Snappy" ->
                1.0F - (1.0F - progress) * (1.0F - progress) * (1.0F - progress);
            case "Heavy" ->
                progress * progress;
            default ->
                progress;
        };
    }
}
