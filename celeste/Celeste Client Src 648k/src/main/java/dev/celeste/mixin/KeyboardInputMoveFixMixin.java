package dev.celeste.mixin;

import dev.celeste.rotation.MoveFix;
import dev.celeste.rotation.MoveFixMode;
import dev.celeste.rotation.RotationManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMoveFixMixin extends Input {
    @Inject(method = "tick", at = @At("TAIL"))
    private void celeste$correctSilentMovement(CallbackInfo callbackInfo) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.player.input != (Object) this || client.player.hasVehicle()) {
            return;
        }

        RotationManager rotations = RotationManager.getInstance();
        MoveFixMode mode = rotations.moveFixMode();
        if (!rotations.isActive() || mode == MoveFixMode.OFF) {
            return;
        }

        MoveFix.Correction correction = MoveFix.correct(
            movementVector,
            playerInput,
            client.player.getYaw(),
            rotations.serverRotation().yaw(),
            mode
        );
        movementVector = correction.movement();
        playerInput = correction.keys();
    }
}
