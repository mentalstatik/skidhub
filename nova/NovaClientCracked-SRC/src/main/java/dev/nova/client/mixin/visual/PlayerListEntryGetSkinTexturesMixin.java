package dev.nova.client.mixin.visual;

import dev.nova.client.module.media.MinecraftProfileTextures;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListEntry.class)
public abstract class PlayerListEntryGetSkinTexturesMixin {
   @Inject(method = "getSkinTextures", at = @At("HEAD"), cancellable = true)
   private void onGetSkinTextures(CallbackInfoReturnable<SkinTextures> var1) {
      PlayerListEntry var2 = (PlayerListEntry)(Object)this;
      SkinTextures var3 = MinecraftProfileTextures.A(var2.getProfile());
      if (var3 != null) {
         var1.setReturnValue(var3);
      }
   }
}
