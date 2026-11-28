package dev.sober.mixin;

import dev.sober.sky.GlintCover;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderLayers.class)
public abstract class GlintLayersMixin {
   @Inject(method = "glint", at = @At("HEAD"), cancellable = true, require = 0)
   private static void sober$glint(CallbackInfoReturnable<RenderLayer> cir) {
      RenderLayer layer = GlintCover.glint();
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }

   @Inject(method = "glintTranslucent", at = @At("HEAD"), cancellable = true, require = 0)
   private static void sober$glintTranslucent(CallbackInfoReturnable<RenderLayer> cir) {
      RenderLayer layer = GlintCover.translucent();
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }

   @Inject(method = "entityGlint", at = @At("HEAD"), cancellable = true, require = 0)
   private static void sober$entityGlint(CallbackInfoReturnable<RenderLayer> cir) {
      RenderLayer layer = GlintCover.entity();
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }

   @Inject(method = "armorEntityGlint", at = @At("HEAD"), cancellable = true, require = 0)
   private static void sober$armorEntityGlint(CallbackInfoReturnable<RenderLayer> cir) {
      RenderLayer layer = GlintCover.armor();
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }
}
