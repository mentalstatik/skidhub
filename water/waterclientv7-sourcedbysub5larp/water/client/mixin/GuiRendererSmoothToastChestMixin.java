package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChunkFinderHud;

@org.spongepowered.asm.mixin.Mixin(GuiRenderer.class)
public class GuiRendererSmoothToastChestMixin {
  @ModifyArg(
      method = "prepareItem",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/texture/TextureSetup;of(Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/client/gl/GpuSampler;)Lnet/minecraft/client/texture/TextureSetup;"),
      index = 1)
  private GpuSampler water$smoothToastChest(
      GpuSampler gpuSampler,
      @Local(argsOnly = true) ItemGuiElementRenderState itemGuiElementRenderState) {
    return ChunkFinderHud.matchesItemGuiElementRenderState(itemGuiElementRenderState)
        ? RenderSystem.getSamplerCache().getRepeated(FilterMode.LINEAR)
        : gpuSampler;
  }
}
