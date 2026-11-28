package dev.nova.client.mixin.visual;

import dev.nova.client.module.stats.VisualStatsScreenDecorator;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DrawContext.class)
public abstract class DrawContextDrawCenteredTextWithShadowMixin {
   @ModifyVariable(
      method = {"drawCenteredTextWithShadow", "drawTextWithShadow", "drawText", "drawTextWithBackground"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private Text onDrawCenteredTextWithShadow(Text var1) {
      return VisualStatsScreenDecorator.A(var1);
   }

   @ModifyVariable(method = {"drawCenteredTextWithShadow", "drawTextWithShadow", "drawText"}, at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
   private String onDrawCenteredTextWithShadow(String var1) {
      return VisualStatsScreenDecorator.E(var1);
   }

   @ModifyVariable(method = {"drawCenteredTextWithShadow", "drawTextWithShadow", "drawText"}, at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
   private OrderedText onDrawCenteredTextWithShadow(OrderedText var1) {
      return VisualStatsScreenDecorator.A(var1);
   }

   @ModifyVariable(
      method = {"drawItem", "drawItem", "drawItemWithoutEntity", "drawItemWithoutEntity", "drawItem"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private ItemStack onDrawItem(ItemStack var1) {
      return VisualStatsScreenDecorator.A(var1);
   }
}
