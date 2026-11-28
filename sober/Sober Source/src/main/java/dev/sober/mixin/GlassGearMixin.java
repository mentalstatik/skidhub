package dev.sober.mixin;

import dev.sober.render.GlassGear;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderLayers.class)
public abstract class GlassGearMixin {
   @Inject(
      method = {
            "armorCutoutNoCull(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;",
            "armorTranslucent(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;",
            "entitySolid(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;",
            "entityCutout(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;",
            "entityCutoutNoCull(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;",
            "entityTranslucent(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;"
      },
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void sober$glassGear(Identifier texture, CallbackInfoReturnable<RenderLayer> cir) {
      RenderLayer layer = GlassGear.layer(texture);
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }

   @Inject(
      method = {"entityCutoutNoCull(Lnet/minecraft/util/Identifier;Z)Lnet/minecraft/client/render/RenderLayer;", "entityTranslucent(Lnet/minecraft/util/Identifier;Z)Lnet/minecraft/client/render/RenderLayer;"},
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void sober$glassGearOutline(Identifier texture, boolean affectsOutline, CallbackInfoReturnable<RenderLayer> cir) {
      RenderLayer layer = GlassGear.layer(texture);
      if (layer != null) {
         cir.setReturnValue(layer);
      }
   }
}
