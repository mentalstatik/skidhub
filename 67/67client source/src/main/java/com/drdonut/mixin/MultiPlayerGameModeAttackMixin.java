package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class MultiPlayerGameModeAttackMixin {

    @Inject(method = "method_2918", at = @At("HEAD"))
    private void sixsevenclient$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        if (player == MinecraftClient.getInstance().player && target != player) {
            ModuleManager modules = SixSevenClient.modules();
            if (modules != null && modules.hitParticles != null && modules.hitParticles.isEnabled()) {
                modules.hitParticles.onHit(target);
            }
        }
    }
}
