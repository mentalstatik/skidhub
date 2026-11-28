package dev.sober.mixin;

import dev.sober.gui.ScreenStyle;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PressableWidget.class)
public abstract class PressableWidgetMixin extends ClickableWidget {
   public PressableWidgetMixin(int x, int y, int width, int height, Text message) {
      super(x, y, width, height, message);
   }

   @Inject(method = "drawButton", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$button(DrawContext context, CallbackInfo ci) {
      if (ScreenStyle.widgets()) {
         ScreenStyle.button(context, this, this.getX(), this.getY(), this.getWidth(), this.getHeight(), this.active, this.isSelected(), this.alpha);

         try {
            ScreenStyle.label(context, this, this.getMessage(), this.getX(), this.getY(), this.getWidth(), this.getHeight(), this.active, this.alpha);
         } catch (RuntimeException ignored) {
            ScreenStyle.consumeLabel();
         }

         ci.cancel();
      }
   }

   @Inject(method = "drawLabel", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$label(DrawnTextConsumer consumer, CallbackInfo ci) {
      if (ScreenStyle.consumeLabel()) {
         ci.cancel();
      }
   }
}
