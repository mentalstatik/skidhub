package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.sober.sky.GlintManager;
import java.util.List;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemRenderer.class)
public abstract class ItemGlintFitMixin {
   @WrapOperation(
      method = "renderItem",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/ItemRenderer;renderBakedItemQuads(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;Ljava/util/List;[III)V"),
      require = 0
   )
   private static void sober$fitGlint(
      MatrixStack matrices,
      VertexConsumer consumer,
      List<BakedQuad> quads,
      int[] tints,
      int light,
      int overlay,
      Operation<Void> original,
      @Local(argsOnly = true) Glint glint
   ) {
      original.call(new Object[]{matrices, glint == Glint.NONE ? consumer : GlintManager.fit(consumer), quads, tints, light, overlay});
   }
}
