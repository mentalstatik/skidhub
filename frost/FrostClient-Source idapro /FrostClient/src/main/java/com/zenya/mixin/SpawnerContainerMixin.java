package com.zenya.mixin;

import com.zenya.module.modules.donut.SpawnerProtect;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Runs on the client thread AFTER vanilla creates and fills the container. */
@Mixin(ClientPlayNetworkHandler.class)
public final class SpawnerContainerMixin {
    @Inject(method = "onOpenScreen", at = @At("TAIL"))
    private void frost$opened(OpenScreenS2CPacket packet, CallbackInfo ci) {
        SpawnerProtect.containerApplied(packet);
    }

    @Inject(method = "onInventory", at = @At("TAIL"))
    private void frost$contents(InventoryS2CPacket packet, CallbackInfo ci) {
        SpawnerProtect.containerApplied(packet);
    }

    @Inject(method = "onScreenHandlerSlotUpdate", at = @At("TAIL"))
    private void frost$slot(ScreenHandlerSlotUpdateS2CPacket packet, CallbackInfo ci) {
        SpawnerProtect.containerApplied(packet);
    }
}
