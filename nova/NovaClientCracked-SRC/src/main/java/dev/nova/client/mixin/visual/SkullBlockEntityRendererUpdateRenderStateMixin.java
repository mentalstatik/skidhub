package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.SkullBlock.SkullType;
import net.minecraft.block.entity.SkullBlockEntity;
import net.minecraft.client.render.block.entity.SkullBlockEntityRenderer;
import net.minecraft.client.render.block.entity.state.SkullBlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(SkullBlockEntityRenderer.class)
public abstract class SkullBlockEntityRendererUpdateRenderStateMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/block/entity/SkullBlockEntity;Lnet/minecraft/client/render/block/entity/state/SkullBlockEntityRenderState;FLnet/minecraft/util/math/Vec3d;Lnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V",
      at = @At("TAIL")
   )
   private void onUpdateRenderState(
      SkullBlockEntity var1, SkullBlockEntityRenderState var2, float var3, Vec3d var4, CrumblingOverlayCommand var5, CallbackInfo var6
   ) {
      SkullType var7 = NovaSettings.E(var1.getCachedState());
      if (var7 != null) {
         var2.skullType = var7;
         var2.renderLayer = SkullBlockEntityRenderer.getCutoutRenderLayer(var7, null);
      }
   }
}
