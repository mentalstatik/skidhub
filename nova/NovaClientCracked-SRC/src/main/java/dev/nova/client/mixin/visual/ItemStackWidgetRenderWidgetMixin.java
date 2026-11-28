package dev.nova.client.mixin.visual;

import dev.nova.client.module.media.FakeMediaScreenInspection;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ItemStackWidget;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemStackWidget.class)
public abstract class ItemStackWidgetRenderWidgetMixin {
   @Redirect(
      method = "renderWidget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawItem(Lnet/minecraft/item/ItemStack;III)V")
   )
   private void onRenderWidget(DrawContext var1, ItemStack var2, int var3, int var4, int var5) {
      if (!FakeMediaScreenInspection.A(var1, var2, var3, var4)) {
         var1.drawItem(var2, var3, var4, var5);
      }
   }
}
