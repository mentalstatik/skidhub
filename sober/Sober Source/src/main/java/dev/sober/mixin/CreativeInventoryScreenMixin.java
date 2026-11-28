package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.gui.InventoryStyle;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(CreativeInventoryScreen.class)
public class CreativeInventoryScreenMixin {
   @ModifyArg(
      method = "drawForeground",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V"),
      index = 4,
      require = 0
   )
   private int sober$titleColor(int color) {
      return InventoryStyle.titleColor(color);
   }

   @WrapOperation(
      method = "drawBackground",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/ingame/InventoryScreen;drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V"),
      require = 0
   )
   private void sober$deferEntity(
      DrawContext context, int x1, int y1, int x2, int y2, int size, float scale, float mouseX, float mouseY, LivingEntity entity, Operation<Void> original
   ) {
      Runnable draw = () -> original.call(new Object[]{context, x1, y1, x2, y2, size, scale, mouseX, mouseY, entity});
      if (!InventoryStyle.deferEntity(x1, y1, x2, y2, draw)) {
         draw.run();
      }
   }
}
