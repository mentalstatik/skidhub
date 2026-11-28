package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.TotemParticlesModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayNetworkHandler.class})
public abstract class TotemPopMixin {
   @Inject(
      method = {"onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V"},
      at = {@At("HEAD")},
      require = 0
   )
   private void nexon$totemPop(EntityStatusS2CPacket packet, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (packet.getStatus() == 35 && mc.isOnThread() && mc.world != null) {
         Entity entity = packet.getEntity(mc.world);
         if (entity != null) {
            TotemParticlesModule.onTotemPop(entity);
         }
      }
   }
}
