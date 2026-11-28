package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.sober.gui.ScreenStyle;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ScrollableWidget;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ScrollableWidget.class)
public abstract class ScrollableWidgetMixin {
   @WrapOperation(
      method = "drawScrollbar",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"),
      require = 0
   )
   private void sober$scrollbar(DrawContext context, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original) {
      if (!ScreenStyle.widgets()) {
         original.call(new Object[]{context, pipeline, sprite, x, y, width, height});
      } else {
         if (sprite.getPath().contains("background")) {
            ScreenStyle.scrollTrack(context, x, y, width, height);
         } else {
            ScreenStyle.scrollThumb(context, x, y, width, height);
         }
      }
   }
}
