package dev.nova.client.mixin.visual;

import dev.nova.client.module.stats.VisualStatsScreenDecorator;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextRenderer.class)
public abstract class TextRendererDrawMixin {
   @ModifyVariable(method = {"draw", "prepare"}, at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
   private String onDraw(String var1) {
      return VisualStatsScreenDecorator.E(var1);
   }

   @ModifyVariable(method = {"draw", "drawWithOutline", "prepare"}, at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
   private OrderedText onDraw(OrderedText var1) {
      return VisualStatsScreenDecorator.A(var1);
   }
}
