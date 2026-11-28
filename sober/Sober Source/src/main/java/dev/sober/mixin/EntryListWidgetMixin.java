package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.gui.ScreenStyle;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.EntryListWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntryListWidget.class)
public abstract class EntryListWidgetMixin {
   private ClickableWidget sober$self() {
      return ((ClickableWidget)(Object)this);
   }

   @Inject(method = "drawMenuListBackground", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$background(DrawContext context, CallbackInfo ci) {
      if (ScreenStyle.screens()) {
         ClickableWidget self = this.sober$self();
         ScreenStyle.listBackground(context, self.getX(), self.getY(), self.getWidth(), self.getHeight());
         ci.cancel();
      }
   }

   @Inject(method = "drawHeaderAndFooterSeparators", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$separators(DrawContext context, CallbackInfo ci) {
      if (ScreenStyle.screens()) {
         ClickableWidget self = this.sober$self();
         ScreenStyle.separators(context, self.getX(), self.getY(), self.getBottom(), self.getWidth());
         ci.cancel();
      }
   }

   @WrapOperation(method = "drawSelectionHighlight", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 0), require = 0)
   private void sober$selection(DrawContext context, int x1, int y1, int x2, int y2, int color, Operation<Void> original) {
      if (!ScreenStyle.widgets()) {
         original.call(new Object[]{context, x1, y1, x2, y2, color});
      } else {
         ScreenStyle.selection(context, x1, y1, x2 - x1, y2 - y1, color == -1);
      }
   }

   @WrapOperation(method = "drawSelectionHighlight", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 1), require = 0)
   private void sober$selectionInner(DrawContext context, int x1, int y1, int x2, int y2, int color, Operation<Void> original) {
      if (!ScreenStyle.widgets()) {
         original.call(new Object[]{context, x1, y1, x2, y2, color});
      }
   }
}
