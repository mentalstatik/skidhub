package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.sober.gui.ScreenStyle;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SliderWidget.class)
public abstract class SliderWidgetMixin {
   @WrapOperation(
      method = "renderWidget",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIII)V"
      ),
      require = 0
   )
   private void sober$slider(
      DrawContext context, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, int color, Operation<Void> original
   ) {
      if (!ScreenStyle.widgets()) {
         original.call(new Object[]{context, pipeline, sprite, x, y, width, height, color});
      } else {
         float opacity = (color >>> 24) / 255.0F;
         String path = sprite.getPath();
         if (path.contains("handle")) {
            ScreenStyle.sliderHandle(context, x, y, width, height, path.contains("highlighted"), opacity);
         } else {
            ScreenStyle.sliderTrack(context, x, y, width, height, opacity);
         }
      }
   }
}
