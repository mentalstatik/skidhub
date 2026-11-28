package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class AlternateArmorHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static final String elementCodec = "armorHUD";

  public static void getWindow(Renderer2D renderer2D, DrawContext drawContext) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null && drawContext != null) {
      EquipmentSlot[] equipmentSlotArray =
          new EquipmentSlot[] {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
          };
      int index = 0;
      for (EquipmentSlot slot : equipmentSlotArray) {
        if (!instance.player.getEquippedStack(slot).isEmpty()) {
          index++;
        }
      }
      if (index != 0) {
        float floatValue = instance.getWindow().getScaledWidth() / 2.0F + 91.0F;
        float floatValue2 = instance.getWindow().getScaledHeight() - 22.0F - 24.0F - 5.0F;
        AlternateDragManager.DragState dragState =
            AlternateDragManager.getINSTANCE()
                .beginDrag(elementCodec, floatValue, floatValue2, 88.0F, 24.0F);
        float amount = dragState.getAmount();
        float primaryAmount = dragState.getPrimaryAmount();
        water.client.internal.alternate.HudModule.applyRenderer2D(
            renderer2D, amount, primaryAmount, 88.0F, 24.0F, 8.0F, 1.0F);
        for (int index2 = 0; index2 < 4; index2++) {
          ItemStack equippedStack = instance.player.getEquippedStack(equipmentSlotArray[index2]);
          float floatValue3 = amount + index2 * 22.0F;
          if (!equippedStack.isEmpty()) {
            drawContext.getMatrices().pushMatrix();
            drawContext
                .getMatrices()
                .translate(
                    (floatValue3 + 11.0F - 8.0F) / instance.getWindow().getScaleFactor(),
                    (primaryAmount + 2.0F) / instance.getWindow().getScaleFactor());
            float x = dragState.getQuaternaryAmount() / instance.getWindow().getScaleFactor();
            drawContext.getMatrices().scale(x, x);
            drawContext.drawItem(equippedStack, 0, 0);
            drawContext.getMatrices().popMatrix();
            if (equippedStack.isDamageable()) {
              float damage = equippedStack.getDamage();
              float maxDamage = equippedStack.getMaxDamage();
              float floatValue4 = MathHelper.clamp(1.0F - damage / maxDamage, 0.0F, 1.0F);
              int intValue;
              if (floatValue4 > 0.6F) {
                intValue = -10158236;
              } else if (floatValue4 > 0.25F) {
                intValue = -2293936;
              } else {
                intValue = -44976;
              }
              renderer2D.applyRenderer2D(
                  (floatValue3 + 3.0F),
                  (primaryAmount + 24.0F - 5.0F),
                  16.0F,
                  2.0F,
                  1.0F,
                  AlternateColorUtils.getColor(0, 100));
              renderer2D.applyRenderer2D(
                  (floatValue3 + 3.0F),
                  (primaryAmount + 24.0F - 5.0F),
                  16.0F * floatValue4,
                  2.0F,
                  1.0F,
                  AlternateColorUtils.getColor(intValue, 200));
            }
          }
          if (index2 < 3) {
            renderer2D.applyRenderer2D(
                floatValue3 + 22.0F,
                primaryAmount + 4.0F,
                0.5F,
                16.0F,
                AlternateColorUtils.getColor(-1, 25));
          }
        }
        AlternateDragManager.getINSTANCE().remove(dragState);
      }
    }
  }
}
