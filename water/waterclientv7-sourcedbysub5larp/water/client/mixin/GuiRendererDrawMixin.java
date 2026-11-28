package water.client.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(targets = "net/minecraft/client/gui/render/GuiRenderer$Draw")
public interface GuiRendererDrawMixin {
  @Accessor("pipeline")
  RenderPipeline waterclient_getPipeline();
}
