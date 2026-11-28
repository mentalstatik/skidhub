package water.client.internal;

import water.client.legacy.LegacyCategory;
import water.client.legacy.module.InterfaceModule;

public final class ClickGuiPrimitives {
  private ClickGuiPrimitives() {}

  private static int computeCount(float floatValue) {
    ThemeSettings.ensureInitialized();
    int intValue = Math.max(0, Math.min(255, Math.round(floatValue)));
    return intValue <= 0 ? 0 : intValue << 24 | 0 | 0 | 0;
  }

  public static void applyClickGuiPrimitives(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    computeCount(id, text, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public static void computeCount(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    ThemeSettings.ensureInitialized();
    if (!(floatValue4 <= 0.0F) && text != null && !text.isEmpty()) {
      int count = ThemeSettings.computeCount(0.21F, floatValue4);
      int count2 = ThemeSettings.computeCount(0.64F, floatValue4);
      Render2D.applyRender2D(
          id, text, floatValue, floatValue2, floatValue3, count, count2, count2, count);
    }
  }

  public static void applyClickGuiPrimitives(float x, float y, float floatValue) {
    getRectangleRenderer(x, y, 18.1F, 9.4F, 4.8F, 2, 1.0F, floatValue);
  }

  public static void applyClickGuiPrimitives(
      float x, float y, float width, float height, float floatValue, float floatValue2) {
    getRectangleRenderer(x, y, width, height, floatValue, 1, 1.0F, floatValue2);
  }

  public static void applyClickGuiPrimitivesWithAmountAmountAmount(
      float x, float y, float width, float height, float floatValue, float floatValue2) {
    getRectangleRenderer(x, y, width, height, floatValue, 2, 0.6F, (floatValue2 * 0.3F));
  }

  private static void getRectangleRenderer(
      float x,
      float y,
      float width,
      float height,
      float floatValue,
      int paletteMode,
      float paletteTint,
      float floatValue2) {
    ThemeSettings.ensureInitialized();
    if (!(width <= 0.0F) && !(height <= 0.0F) && !(floatValue2 <= 0.0F)) {
      float paletteAlpha = floatValue2 / 255.0F;
      if (paletteAlpha > 1.0F) {
        paletteAlpha = 1.0F;
      }
      Render2D.getRectangleRenderer(
          new RectangleCommand(x, y, width, height, floatValue, -1)
              .withPaletteGradient(paletteMode, paletteTint, paletteAlpha));
    }
  }

  public static void applyClickGuiPrimitivesAndRectangleRenderer(
      float x, float y, float width, float height, float floatValue, float floatValue2) {
    getRectangleRenderer(x, y, width, height, floatValue, 3, 1.0F, floatValue2);
  }

  public static void computeCount(
      float floatValue,
      float floatValue2,
      float y,
      float height,
      float floatValue3,
      float floatValue4) {
    ThemeSettings.ensureInitialized();
    if (!(height <= 0.0F) && !(floatValue4 <= 0.0F)) {
      if (!((floatValue2 - (floatValue + (floatValue2 - floatValue) * 0.66666F)) <= 0.5F)) {
        int colorTopRight = computeCount((floatValue4 * 0.61F));
        Render2D.applyRender2D(
            (floatValue + (floatValue2 - floatValue) * 0.66666F),
            y,
            (floatValue2 - (floatValue + (floatValue2 - floatValue) * 0.66666F)),
            height,
            floatValue3,
            0,
            colorTopRight,
            colorTopRight,
            0);
      }
    }
  }

  public static float computeAmount(LegacyCategory legacyCategory) {
    ThemeSettings.ensureInitialized();
    return legacyCategory == null
        ? 0.0F
        : (float) legacyCategory.ordinal() / Math.max(1, LegacyCategory.values().length - 1);
  }

  public static void applyClickGuiPrimitivesForClickGuiPrimitives(
      float x, float y, float width, float height, float floatValue, float floatValue2) {
    applyClickGuiPrimitives(x, y, width, height, floatValue, floatValue2);
  }

  public static boolean isSecondColor() {
    ThemeSettings.ensureInitialized();
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    return instanceForINSTANCE != null && !instanceForINSTANCE.isClientColor()
        ? instanceForINSTANCE.secondColorSetting.getValue()
        : ThemeColors.getWATERCLIENT().gradientA() != ThemeColors.getWATERCLIENT().gradientB();
  }
}
