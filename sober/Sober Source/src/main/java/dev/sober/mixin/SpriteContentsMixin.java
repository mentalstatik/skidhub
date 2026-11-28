package dev.sober.mixin;

import dev.sober.fx.LowFire;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.SpriteContents;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpriteContents.class)
public abstract class SpriteContentsMixin {
   @Shadow
   @Final
   Identifier id;
   @Shadow
   @Final
   private NativeImage image;

   @Inject(
      method = "<init>(Lnet/minecraft/util/Identifier;Lnet/minecraft/client/texture/SpriteDimensions;Lnet/minecraft/client/texture/NativeImage;Ljava/util/Optional;Ljava/util/List;Ljava/util/Optional;)V",
      at = @At("TAIL"),
      require = 0
   )
   private void sober$violetFire(CallbackInfo ci) {
      LowFire.recolor(this.id, this.image);
   }
}
