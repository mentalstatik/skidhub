package dev.celeste.module.impl.expansion;

import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import dev.celeste.rotation.RotationManager;
import dev.celeste.rotation.RotationTask;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.LivingEntity;

public final class SeeRotationsFeature implements ModuleFeature {
    private static final int PRIORITY = 200;

    @Override
    public String name() {
        return "See Rotations";
    }

    @Override
    public void onEnable(ModuleContext context) {
    }

    @Override
    public void onDisable(ModuleContext context) {
    }

    @Override
    public void onStartTick(ModuleContext context) {
    }

    @Override
    public void onActionTick(ModuleContext context) {
    }

    public static boolean shouldApply(MinecraftClient client) {
        return RotationManager.getInstance().isActive()
                && client.options.getPerspective().ordinal() != 0;
    }

    public static float getRenderYaw(LivingEntity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (shouldApply(client)) {
            return RotationManager.getInstance().serverYawOr(entity.getYaw());
        }
        return entity.getYaw();
    }

    public static float getRenderPitch(LivingEntity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (shouldApply(client)) {
            return RotationManager.getInstance().serverPitchOr(entity.getPitch());
        }
        return entity.getPitch();
    }

    public static boolean shouldQuantizeSensitivity() {
        MinecraftClient client = MinecraftClient.getInstance();
        return !shouldApply(client) || (client.options.getPerspective().ordinal() == 0);
    }
}
