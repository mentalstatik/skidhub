package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;

@Environment(EnvType.CLIENT)
public class AlternateInventoryHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();

  public static void getMatrices(Renderer2D renderer2D, DrawContext drawContext) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null && drawContext != null) {
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("inventoryHUD", 20.0F, 250.0F, 162.0F, 67.0F);
      float amount = dragState.getAmount();
      float primaryAmount = dragState.getPrimaryAmount();
      float floatValue = primaryAmount;
      water.client.internal.alternate.HudModule.applyRenderer2D(
          renderer2D, amount, primaryAmount, 162.0F, 16.0F, 6.0F, 1.0F);
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          amount + 5.0F,
          primaryAmount + 4.0F,
          22.0F,
          "Inventory",
          Renderer2D.Drawing.getRGBAndAlternateTheme());
      floatValue += 17.0F;
      for (int index = 0; index < 3; index++) {
        water.client.internal.alternate.HudModule.getColor(
            renderer2D, amount, floatValue, 162.0F, 16.0F, 4.0F, 0.5F);
        for (int index2 = 1; index2 < 9; index2++) {
          float floatValue4 = amount + index2 * 18.0F;
          renderer2D.applyRenderer2D(
              floatValue4, floatValue + 2.0F, 0.5F, 12.0F, AlternateColorUtils.getColor(-1, 20));
        }
        float scaleFactor = instance.getWindow().getScaleFactor();
        for (int index3 = 0; index3 < 9; index3++) {
          int slot = 9 + index * 9 + index3;
          ItemStack stack = instance.player.getInventory().getStack(slot);
          if (!stack.isEmpty()) {
            float x = (amount + index3 * 18.0F + 9.0F - 4.0F) / scaleFactor;
            float y = (floatValue + 1.0F) / scaleFactor;
            float x2 = dragState.getQuaternaryAmount() / scaleFactor;
            drawContext.getMatrices().pushMatrix();
            drawContext.getMatrices().translate(x, y);
            drawContext.getMatrices().scale(x2, x2);
            drawContext.drawItem(stack, 0, 0);
            drawContext.getMatrices().popMatrix();
            if (stack.getCount() > 1) {
              String text = String.valueOf(stack.getCount());
              float amount2 =
                  renderer2D.computeFontObject(FontRegistry.fontObject, text, 18.0F).amount;
              renderer2D.applyRenderer2D(
                  FontRegistry.fontObject,
                  amount + index3 * 18.0F + 18.0F - amount2 - 1.0F,
                  floatValue + 16.0F - 6.0F,
                  18.0F,
                  text,
                  -1);
            }
          }
        }
        floatValue += 17.0F;
      }
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }
}
