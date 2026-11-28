package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.FakeElytraModule;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayerEntity.class})
public class FakeElytraHoldMixin {
   @Inject(
      method = {"sendMovementPackets"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$holdPosition(CallbackInfo ci) {
      FakeElytraModule elytra = FakeElytraModule.active();
      if (elytra != null && elytra.frozen()) {
         ci.cancel();
      }
   }
}
