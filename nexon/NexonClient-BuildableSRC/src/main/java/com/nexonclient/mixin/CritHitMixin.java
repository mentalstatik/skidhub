package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.CriticalHitFxModule;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayNetworkHandler.class})
public class CritHitMixin {
   @Inject(
      method = {"onEntityAnimation"},
      at = {@At("TAIL")},
      require = 0
   )
   private void nexon$critAnimation(EntityAnimationS2CPacket packet, CallbackInfo ci) {
      CriticalHitFxModule.onAnimation(packet.getEntityId(), packet.getAnimationId());
   }
}
