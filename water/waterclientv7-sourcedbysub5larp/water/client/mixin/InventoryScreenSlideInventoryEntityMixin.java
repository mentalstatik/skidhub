package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(InventoryScreen.class)
public abstract class InventoryScreenSlideInventoryEntityMixin {
  @Redirect(
      method = "drawBackground",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/screen/ingame/InventoryScreen;drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V"),
      require = 0)
  private void waterclient_slideInventoryEntity(
      DrawContext context,
      int x1,
      int intValue,
      int x2,
      int intValue2,
      int size,
      float scale,
      float mouseX,
      float mouseY,
      LivingEntity entity) {
    int intValue3 = Math.round(BetterMinecraftModule.canINSTANCEAndCurrentTimeMillis());
    InventoryScreen.drawEntity(
        context,
        x1,
        intValue + intValue3,
        x2,
        intValue2 + intValue3,
        size,
        scale,
        mouseX,
        mouseY,
        entity);
  }
}
