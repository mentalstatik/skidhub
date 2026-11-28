package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public class AlternateTpsHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static double distance = 20.0;
  private static long updatedAtMillis;
  private static int count = 0;
  private static final long e = 1000L;

  public static void getWindow(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null && instance.world != null) {
      long updatedAtMillis2 = System.currentTimeMillis();
      long longValue = updatedAtMillis2 - updatedAtMillis;
      if (longValue >= e) {
        distance = Math.min(20.0, count * 1000.0 / longValue);
        count = 0;
        updatedAtMillis = updatedAtMillis2;
      }
      count = (count + 1);
      String text = String.format("%.1f", distance);
      float amount = renderer2D.computeFontObject(FontRegistry.fontObject, text, 28.0F).amount;
      float amount2 = renderer2D.computeFontObject(FontRegistry.fontObject, "tps", 28.0F).amount;
      float floatValue = amount + amount2 + 60.0F;
      float floatValue2 = instance.getWindow().getScaledWidth() - floatValue - 20.0F;
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("tpsElement", floatValue2, 20.0F, floatValue, 40.64F);
      float amount3 = dragState.getAmount();
      float primaryAmount = dragState.getPrimaryAmount();
      water.client.internal.alternate.HudModule.applyRenderer2D(
          renderer2D, amount3, primaryAmount, floatValue, 40.64F, 13.0F, 1.0F);
      float floatValue3 = amount3 + 40.0F;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue3,
          primaryAmount + 25.0F,
          28.0F,
          text,
          Renderer2D.Drawing.getRGBAndAlternateTheme());
      floatValue3 += amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue3,
          primaryAmount + 25.0F,
          28.0F,
          "tps",
          Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }

  static {
    updatedAtMillis = System.currentTimeMillis();
  }
}
