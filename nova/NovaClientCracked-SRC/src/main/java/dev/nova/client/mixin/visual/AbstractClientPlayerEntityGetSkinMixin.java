package dev.nova.client.mixin.visual;

import dev.nova.client.module.media.MinecraftProfileTextures;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityGetSkinMixin {
   @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
   private void onGetSkin(CallbackInfoReturnable<SkinTextures> var1) {
      SkinTextures var2 = MinecraftProfileTextures.A(this);
      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }
}
