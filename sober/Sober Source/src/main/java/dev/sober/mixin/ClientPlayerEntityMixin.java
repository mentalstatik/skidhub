package dev.sober.mixin;

import dev.sober.modules.Boatfly;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {
   @Inject(method = "tickMovement", at = @At("HEAD"))
   private void sober$phase(CallbackInfo ci) {
      if (Boatfly.phasing()) {
         ((ClientPlayerEntity)(Object)this).noClip = true;
      }
   }
}
