package com.nexonclient.mixin;

import com.nexonclient.modules.misc.SkinProtectModule;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractClientPlayerEntity.class})
public class AbstractClientPlayerMixin {
   @Inject(
      method = {"getSkin()Lnet/minecraft/entity/player/SkinTextures;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexon$skin(CallbackInfoReturnable<SkinTextures> cir) {
      SkinProtectModule module = SkinProtectModule.getActive();
      if (module != null) {
         AbstractClientPlayerEntity player = (AbstractClientPlayerEntity)(Object)this;
         if (module.shouldReplace(player.getUuid())) {
            SkinTextures skin = module.skinTextures();
            if (skin != null) {
               cir.setReturnValue(skin);
            }
         }
      }
   }
}
