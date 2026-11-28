package water.client.mixin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.SpecialGuiElementRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.RenderDispatcher;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EmotionPreviewRenderer;
import water.client.internal.EmotionPreviewState;

@org.spongepowered.asm.mixin.Mixin(GuiRenderer.class)
public abstract class GuiRendererRegisterEmotionPreviewMixin {
  @Shadow @Final @Mutable
  private Map<Class<? extends SpecialGuiElementRenderState>, SpecialGuiElementRenderer<?>>
      specialElementRenderers;

  @Inject(method = "<init>", at = @At("RETURN"), require = 0)
  private void waterclient_registerEmotionPreview(
      GuiRenderState guiRenderState,
      Immediate vertexConsumers,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      RenderDispatcher renderDispatcher,
      List<SpecialGuiElementRenderer<?>> list,
      CallbackInfo callbackInfo) {
    var specialElementRenderers2 = new HashMap<>(this.specialElementRenderers);
    specialElementRenderers2.put(
        EmotionPreviewState.class, new EmotionPreviewRenderer(vertexConsumers));
    this.specialElementRenderers = specialElementRenderers2;
  }
}
