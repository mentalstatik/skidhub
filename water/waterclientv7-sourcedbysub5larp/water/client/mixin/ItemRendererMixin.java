package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumers;
import net.minecraft.client.render.item.ItemRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.internal.ColorVertexConsumer;
import water.client.module.features.CustomGlintModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ItemRenderer.class)
public class ItemRendererMixin {
  @Redirect(
      method = "getItemGlintConsumer",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/VertexConsumers;union(Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/render/VertexConsumer;)Lnet/minecraft/client/render/VertexConsumer;"))
  private static VertexConsumer water$tintItemGlint(VertexConsumer first, VertexConsumer second) {
    return VertexConsumers.union(
        CustomGlintModule.isEnabledForINSTANCE() ? new ColorVertexConsumer(first) : first, second);
  }

  @Redirect(
      method = "getSpecialItemGlintConsumer",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/VertexConsumers;union(Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/render/VertexConsumer;)Lnet/minecraft/client/render/VertexConsumer;"))
  private static VertexConsumer water$tintSpecialItemGlint(
      VertexConsumer first, VertexConsumer second) {
    return VertexConsumers.union(
        CustomGlintModule.isEnabledForINSTANCE() ? new ColorVertexConsumer(first) : first, second);
  }
}
