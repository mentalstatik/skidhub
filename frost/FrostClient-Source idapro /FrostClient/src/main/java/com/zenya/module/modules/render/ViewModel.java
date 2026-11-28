package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;

/** Configurable first-person hand and held-item pose. */
public final class ViewModel extends Module {
    private static ViewModel instance;

    private final Setting<Double> rightX = new Setting<>("Right X", 0.0, -2.0, 2.0);
    private final Setting<Double> rightY = new Setting<>("Right Y", 0.0, -2.0, 2.0);
    private final Setting<Double> rightZ = new Setting<>("Right Z", 0.0, -2.0, 2.0);
    private final Setting<Double> rightScale = new Setting<>("Right Size", 1.0, 0.1, 1.5);
    private final Setting<Double> rightPitch = new Setting<>("Right Pitch", 0.0, -180.0, 180.0);
    private final Setting<Double> rightYaw = new Setting<>("Right Yaw", 0.0, -180.0, 180.0);
    private final Setting<Double> rightRoll = new Setting<>("Right Roll", 0.0, -180.0, 180.0);

    private final Setting<Double> leftX = new Setting<>("Left X", 0.0, -2.0, 2.0);
    private final Setting<Double> leftY = new Setting<>("Left Y", 0.0, -2.0, 2.0);
    private final Setting<Double> leftZ = new Setting<>("Left Z", 0.0, -2.0, 2.0);
    private final Setting<Double> leftScale = new Setting<>("Left Size", 1.0, 0.1, 1.5);
    private final Setting<Double> leftPitch = new Setting<>("Left Pitch", 0.0, -180.0, 180.0);
    private final Setting<Double> leftYaw = new Setting<>("Left Yaw", 0.0, -180.0, 180.0);
    private final Setting<Double> leftRoll = new Setting<>("Left Roll", 0.0, -180.0, 180.0);

    public ViewModel() {
        super("View Model", Category.RENDER);
        instance = this;
        setDescription("Moves, scales, and rotates each first-person hand and held item independently.");
        addSetting(rightX); addSetting(rightY); addSetting(rightZ); addSetting(rightScale);
        addSetting(rightPitch); addSetting(rightYaw); addSetting(rightRoll);
        addSetting(leftX); addSetting(leftY); addSetting(leftZ); addSetting(leftScale);
        addSetting(leftPitch); addSetting(leftYaw); addSetting(leftRoll);
        addSetting(new com.zenya.setting.ActionSetting("Reset View Hand", "Reset", this::resetPose));
    }

    /** Puts both hands back to the vanilla pose. */
    public void resetPose() {
        rightX.setValue(0.0); rightY.setValue(0.0); rightZ.setValue(0.0);
        rightScale.setValue(1.0); rightPitch.setValue(0.0); rightYaw.setValue(0.0); rightRoll.setValue(0.0);
        leftX.setValue(0.0); leftY.setValue(0.0); leftZ.setValue(0.0);
        leftScale.setValue(1.0); leftPitch.setValue(0.0); leftYaw.setValue(0.0); leftRoll.setValue(0.0);
        if (mc.player != null) mc.player.sendMessage(net.minecraft.text.Text.literal("[View Model] Hand pose reset."), true);
    }

    public static void apply(MatrixStack matrices, Arm arm) {
        ViewModel viewModel = instance;
        if (viewModel == null || !viewModel.isEnabled()) return;
        boolean right = arm == Arm.RIGHT;
        double x = right ? viewModel.rightX.getValue() : viewModel.leftX.getValue();
        double y = right ? viewModel.rightY.getValue() : viewModel.leftY.getValue();
        double z = right ? viewModel.rightZ.getValue() : viewModel.leftZ.getValue();
        float scale = (right ? viewModel.rightScale.getValue() : viewModel.leftScale.getValue()).floatValue();
        float pitch = (right ? viewModel.rightPitch.getValue() : viewModel.leftPitch.getValue()).floatValue();
        float yaw = (right ? viewModel.rightYaw.getValue() : viewModel.leftYaw.getValue()).floatValue();
        float roll = (right ? viewModel.rightRoll.getValue() : viewModel.leftRoll.getValue()).floatValue();

        matrices.translate(x, -y, z);
        if (yaw != 0.0f) matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
        if (pitch != 0.0f) matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
        if (roll != 0.0f) matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(roll));
        matrices.scale(scale, scale, scale);
    }
}
