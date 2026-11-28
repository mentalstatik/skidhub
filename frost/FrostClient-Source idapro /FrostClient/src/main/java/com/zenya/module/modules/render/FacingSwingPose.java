package com.zenya.module.modules.render;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** Stateless, frame-interpolated poses. Mining retraces the tool's facing axis. */
public final class FacingSwingPose {
    private FacingSwingPose() {}

    public static boolean supports(String mode) {
        return switch (mode) {
            case "Facing Slice", "Velvet Slice", "Arc Slice", "Recoil Slice", "Float Slice" -> true;
            default -> false;
        };
    }

    public static void apply(MatrixStack m, String mode, int side, boolean offhand,
                             boolean flatItem, boolean totem, boolean mining, float progress, float strength) {
        float p = Math.clamp(progress, 0f, 1f);
        float attack = switch (mode) {
            case "Velvet Slice" -> .30f;
            case "Recoil Slice" -> .18f;
            case "Float Slice" -> .36f;
            default -> .23f;
        };
        // Zero velocity at rest, contact, and return: no seam during repeated mining.
        float t = p < attack ? p / attack : (1f - p) / (1f - attack);
        float arc = t * t * (3f - 2f * t);
        float amount = arc * Math.clamp(strength, .1f, 3f) * .9f;
        float tilt = offhand ? 35f : switch (mode) {
            case "Velvet Slice" -> 15f;
            case "Arc Slice" -> -8f;
            case "Recoil Slice" -> 4f;
            case "Float Slice" -> 20f;
            default -> 8f;
        };
        // Keep a smaller, higher offhand and an upright main-hand tool.
        m.translate(side * (offhand ? -.035f : -.07f), offhand ? .055f : -.025f,
                offhand ? -.08f : -.045f);
        if (offhand) {
            m.translate(side * .025f * amount, .025f * amount, -.065f * amount);
            m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-9f * amount));
        } else if (mining) {
            double angle = Math.toRadians(side * tilt);
            // A compact forward/downward bite along the displayed handle, then
            // the exact same path home; no sideways sweep through the block.
            m.translate(Math.sin(angle) * .12f * amount, -Math.cos(angle) * .12f * amount, -.23f * amount);
            m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * tilt));
            m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-32f * amount));
            m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-side * tilt));
        } else {
            switch (mode) {
                case "Velvet Slice" -> {
                    m.translate(-side * .07f * amount, -.04f * amount, -.17f * amount);
                    rotate(m, -24f * amount, -side * 9f * amount);
                }
                case "Arc Slice" -> {
                    float loop = (float) Math.sin(2 * Math.PI * p) * arc * strength;
                    m.translate(-side * .14f * amount, .055f * loop, -.16f * amount);
                    rotate(m, -29f * amount, -side * 22f * amount);
                }
                case "Recoil Slice" -> {
                    m.translate(-side * .025f * amount, -.055f * amount, -.30f * amount);
                    rotate(m, -38f * amount, -side * 5f * amount);
                }
                case "Float Slice" -> {
                    m.translate(-side * .08f * amount, .075f * amount, -.19f * amount);
                    rotate(m, -22f * amount, side * 13f * amount);
                }
                default -> {
                    m.translate(-side * .115f * amount, -.085f * amount, -.16f * amount);
                    rotate(m, -36f * amount, -side * 18f * amount);
                }
            }
        }
        if (flatItem) {
            // Compensate vanilla's -90 yaw / 25 roll item display transform.
            // Leave a slight yaw so the thickness remains visible.
            m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * (tilt - 25f)));
            m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * (totem ? 88f : 80f)));
        }
        float scale = offhand ? .86f : .94f;
        m.scale(scale, scale, scale);
    }

    private static void rotate(MatrixStack m, float pitch, float roll) {
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(roll));
    }
}
