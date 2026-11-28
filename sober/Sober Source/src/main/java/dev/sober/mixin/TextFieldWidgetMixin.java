package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.sober.gui.ScreenStyle;
import dev.sober.modules.AnimatedTyping;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TextFieldWidget.class)
public abstract class TextFieldWidgetMixin {
   @Shadow
   private String text;
   @Shadow
   private int firstCharacterIndex;
   @Shadow
   private int selectionStart;
   @Unique
   private String sober$lastText;
   @Unique
   private long[] sober$times;
   @Unique
   private float sober$caret = Float.NaN;
   @Unique
   private long sober$caretFrame;

   @WrapOperation(
      method = "renderWidget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"),
      require = 0
   )
   private void sober$field(DrawContext context, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original) {
      if (!ScreenStyle.widgets()) {
         original.call(new Object[]{context, pipeline, sprite, x, y, width, height});
      } else {
         ScreenStyle.textField(context, this, x, y, width, height, ((TextFieldWidget)(Object)this).isFocused());
      }
   }

   @Inject(method = "renderWidget", at = @At("HEAD"), require = 0)
   private void sober$trackTyping(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
      this.sober$times = AnimatedTyping.track(this.sober$lastText, this.text, this.sober$times, AnimatedTyping.applies((TextFieldWidget)(Object)this));
      this.sober$lastText = this.text;
   }

   @WrapOperation(
      method = "renderWidget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;IIIZ)V", ordinal = 0),
      require = 0
   )
   private void sober$typedBefore(
      DrawContext context, TextRenderer renderer, OrderedText value, int x, int y, int color, boolean shadow, Operation<Void> original
   ) {
      if (this.sober$times != null && AnimatedTyping.applies((TextFieldWidget)(Object)this)) {
         AnimatedTyping.draw(context, renderer, value, x, y, color, shadow, this.sober$times, this.firstCharacterIndex);
      } else {
         original.call(new Object[]{context, renderer, value, x, y, color, shadow});
      }
   }

   @WrapOperation(
      method = "renderWidget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;IIIZ)V", ordinal = 1),
      require = 0
   )
   private void sober$typedAfter(
      DrawContext context, TextRenderer renderer, OrderedText value, int x, int y, int color, boolean shadow, Operation<Void> original
   ) {
      if (this.sober$times != null && AnimatedTyping.applies((TextFieldWidget)(Object)this)) {
         AnimatedTyping.draw(context, renderer, value, x, y, color, shadow, this.sober$times, this.selectionStart);
      } else {
         original.call(new Object[]{context, renderer, value, x, y, color, shadow});
      }
   }

   @WrapOperation(method = "renderWidget", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"), require = 0)
   private void sober$cursorBar(DrawContext context, int x1, int y1, int x2, int y2, int color, Operation<Void> original) {
      float offset = this.sober$glide(x1);
      if (offset == 0.0F) {
         original.call(new Object[]{context, x1, y1, x2, y2, color});
      } else {
         context.getMatrices().pushMatrix();
         context.getMatrices().translate(offset, 0.0F);
         original.call(new Object[]{context, x1, y1, x2, y2, color});
         context.getMatrices().popMatrix();
      }
   }

   @WrapOperation(
      method = "renderWidget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Ljava/lang/String;IIIZ)V", ordinal = 1),
      require = 0
   )
   private void sober$cursorEnd(DrawContext context, TextRenderer renderer, String value, int x, int y, int color, boolean shadow, Operation<Void> original) {
      float offset = this.sober$glide(x);
      if (offset == 0.0F) {
         original.call(new Object[]{context, renderer, value, x, y, color, shadow});
      } else {
         context.getMatrices().pushMatrix();
         context.getMatrices().translate(offset, 0.0F);
         original.call(new Object[]{context, renderer, value, x, y, color, shadow});
         context.getMatrices().popMatrix();
      }
   }

   @Unique
   private float sober$glide(int target) {
      if (AnimatedTyping.applies((TextFieldWidget)(Object)this) && AnimatedTyping.smoothCursor()) {
         long now = Util.getMeasuringTimeMs();
         this.sober$caret = AnimatedTyping.glide(this.sober$caret, target, this.sober$caretFrame, now);
         this.sober$caretFrame = now;
         return this.sober$caret - target;
      } else {
         this.sober$caret = Float.NaN;
         return 0.0F;
      }
   }
}
