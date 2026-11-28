package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;

@Environment(EnvType.CLIENT)
public class AlternateInformationHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static double x = 0.0;
  private static double y = 0.0;
  private static double z = 0.0;
  private static long updatedAtMillis = 0L;
  private static float amount = 0.0F;

  private static final long f = 50L;

  public static void getX(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null) {
      water.client.internal.alternate.HudModule.tweenAnimation.matchesState();
      UnicodeFontCompatibility unicodeFontCompatibility = new UnicodeFontCompatibility(instance);
      boolean flag = instance.currentScreen instanceof ChatScreen;
      water.client.internal.alternate.HudModule.tweenAnimation.isDebug(
          flag ? 1.0 : 0.0, 0.8F, TweenEasings.CIRC_OUT, false);
      long updatedAtMillis2 = System.currentTimeMillis();
      if (updatedAtMillis != 0L && updatedAtMillis2 - updatedAtMillis >= f) {
        double doubleValue = instance.player.getX() - x;
        double doubleValue2 = instance.player.getY() - y;
        double doubleValue3 = instance.player.getZ() - z;
        double doubleValue4 =
            Math.sqrt(
                doubleValue * doubleValue
                    + doubleValue2 * doubleValue2
                    + doubleValue3 * doubleValue3);
        double doubleValue5 = (updatedAtMillis2 - updatedAtMillis) / 1000.0;
        if (doubleValue5 > 0.0) {
          amount = ((float) (doubleValue4 / doubleValue5));
        }
        x = instance.player.getX();
        y = instance.player.getY();
        z = instance.player.getZ();
        updatedAtMillis = updatedAtMillis2;
      } else if (updatedAtMillis == 0L) {
        x = instance.player.getX();
        y = instance.player.getY();
        z = instance.player.getZ();
        updatedAtMillis = updatedAtMillis2;
      }
      int intValue = (int) instance.player.getX();
      int intValue2 = (int) instance.player.getY();
      int intValue3 = (int) instance.player.getZ();
      String text = String.valueOf(intValue);
      String text2 = String.valueOf(intValue2);
      String text3 = String.valueOf(intValue3);
      float floatValue =
          renderer2D.computeFontObject(FontRegistry.fontObject, text, 28.0F).amount
              + renderer2D.computeFontObject(FontRegistry.fontObject, "x ", 28.0F).amount
              + renderer2D.computeFontObject(FontRegistry.fontObject, text2, 28.0F).amount
              + renderer2D.computeFontObject(FontRegistry.fontObject, "y ", 28.0F).amount
              + renderer2D.computeFontObject(FontRegistry.fontObject, text3, 28.0F).amount
              + renderer2D.computeFontObject(FontRegistry.fontObject, "z", 28.0F).amount;
      String text4 = String.format("%.1f", amount);
      float floatValue2 =
          renderer2D.computeFontObject(FontRegistry.fontObject, text4, 28.0F).amount
              + renderer2D.computeFontObject(FontRegistry.fontObject, "bps", 28.0F).amount;
      float floatValue3 =
          unicodeFontCompatibility.getHeight() * 2
              - 75.0F
              + (20.0F
                  + -20.0F * water.client.internal.alternate.HudModule.tweenAnimation.getAmount());
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag(
                  "informationHUD",
                  20.0F,
                  floatValue3,
                  (floatValue + floatValue2 + 100.0F),
                  40.64F);
      float amount3 = dragState.getAmount();
      float primaryAmount = dragState.getPrimaryAmount();
      water.client.internal.alternate.HudModule.applyRenderer2D(
          renderer2D,
          amount3,
          primaryAmount,
          (floatValue + floatValue2 + 100.0F),
          40.64F,
          13.0F,
          1.0F);
      float floatValue4 = amount3 + 42.4F;
      float floatValue5 = primaryAmount + 25.0F;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue4,
          floatValue5,
          28.0F,
          text,
          Renderer2D.Drawing.getRGBAndAlternateTheme());
      floatValue4 += renderer2D.computeFontObject(FontRegistry.fontObject, text, 28.0F).amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue4,
          floatValue5,
          28.0F,
          "x ",
          Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
      floatValue4 += renderer2D.computeFontObject(FontRegistry.fontObject, "x ", 28.0F).amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue4,
          floatValue5,
          28.0F,
          text2,
          Renderer2D.Drawing.getRGBAndAlternateTheme());
      floatValue4 += renderer2D.computeFontObject(FontRegistry.fontObject, text2, 28.0F).amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue4,
          floatValue5,
          28.0F,
          "y ",
          Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
      floatValue4 += renderer2D.computeFontObject(FontRegistry.fontObject, "y ", 28.0F).amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue4,
          floatValue5,
          28.0F,
          text3,
          Renderer2D.Drawing.getRGBAndAlternateTheme());
      floatValue4 += renderer2D.computeFontObject(FontRegistry.fontObject, text3, 28.0F).amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue4,
          floatValue5,
          28.0F,
          "z",
          Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
      renderer2D.applyRenderer2D(
          amount3 + floatValue + 48.4F,
          primaryAmount + 15.0F,
          2.34F,
          11.21F,
          4.0F,
          Renderer2D.Drawing.computeCountWithCountCount(
              Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 80));
      float floatValue6 = amount3 + floatValue + 82.4F;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue6,
          primaryAmount + 25.0F,
          28.0F,
          text4,
          Renderer2D.Drawing.getRGBAndAlternateTheme());
      floatValue6 += renderer2D.computeFontObject(FontRegistry.fontObject, text4, 28.0F).amount;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          floatValue6,
          primaryAmount + 25.0F,
          28.0F,
          "bps",
          Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }
}
