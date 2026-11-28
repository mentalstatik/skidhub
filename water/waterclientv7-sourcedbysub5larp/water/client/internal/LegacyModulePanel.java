package water.client.internal;

import java.awt.Color;
import water.client.legacy.module.InterfaceModule;

public final class LegacyModulePanel {
  private LegacyModulePanel() {}

  public static float min(float floatValue, float floatValue2) {
    float floatValue3 = Math.min(floatValue, floatValue2) * 0.5F;
    return Math.min(floatValue3, 12.0F * getFloat());
  }

  public static void getRGB(
      float x,
      float y,
      float width,
      float height,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    int intValue = Math.max(0, Math.min(255, Math.round(40.0F * floatValue5)));
    if (intValue > 0) {
      float floatValue6 = getFloat();
      float floatValue7 = Math.min(width, height) * 0.5F;
      float radiusTopLeft = Math.min(floatValue7, floatValue * floatValue6);
      float radiusTopRight = Math.min(floatValue7, floatValue2 * floatValue6);
      float radiusBottomRight = Math.min(floatValue7, floatValue3 * floatValue6);
      float radiusBottomLeft = Math.min(floatValue7, floatValue4 * floatValue6);
      Render2D.applyRender2DWithAmountAmountAmount(
          x,
          y,
          width,
          height,
          radiusTopLeft,
          radiusTopRight,
          radiusBottomRight,
          radiusBottomLeft,
          new Color(0, 0, 0, intValue).getRGB());
    }
  }

  public static void getRGB(float x, float y, float width, float floatValue) {
    getRGB(x, y, width, 12.0F, 3.0F, 3.0F, 3.0F, 3.0F, floatValue);
  }

  public static float computeAmount(float floatValue) {
    if (floatValue <= 1.0F) {
      return 0.0F;
    }
    return floatValue
        - (float)
            Math.sqrt(
                Math.max(
                    0.0F, floatValue * floatValue - (floatValue - 1.0F) * (floatValue - 1.0F)));
  }

  public static void applyHudDrawing(
      float x, float y, float width, float height, float floatValue) {
    HudDrawing.getFloat(x, y, width, height, floatValue);
  }

  private static float getFloat() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    return instanceForINSTANCE == null
        ? 1.0F
        : instanceForINSTANCE.rectCornerRadiusSetting.getFloat() / 7.0F;
  }

  public static void getRGB(
      String elementCodec,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    int rgb = new Color(255, 255, 255, (int) (200.0F * floatValue4)).getRGB();
    computeAmount(elementCodec, (floatValue + 6.0F), (floatValue2 + 5.0F), floatValue3, rgb);
  }

  private static float computeAmountWithAmount(float floatValue) {
    if (floatValue < 0.5F) {
      float floatValue2 = 2.0F * floatValue;
      return floatValue2 * floatValue2 * (3.5949094F * floatValue2 - 2.5949094F) * 0.5F;
    } else {
      float floatValue3 = 2.0F * floatValue - 2.0F;
      return (floatValue3 * floatValue3 * (3.5949094F * floatValue3 + 2.5949094F) + 2.0F) * 0.5F;
    }
  }

  public static void computeAmount(
      String elementCodec, float fadeLeftX, float floatValue, float floatValue2, int intValue) {
    float floatValue3 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.5F);
    float floatValue4 = floatValue3 - floatValue2;
    if (floatValue4 <= 1.0F) {
      FontFamily.MONTSERRAT_MEDIUM.draw(elementCodec, fadeLeftX, floatValue, 6.5F, intValue);
    } else {
      float floatValue5 = Math.max(0.35F, floatValue4 / 11.0F);
      double doubleValue = System.nanoTime() / 1.0E9 % ((1.2F + floatValue5) * 2.0);
      float floatValue6;
      if (doubleValue < 1.2F) {
        floatValue6 = 0.0F;
      } else if (doubleValue < 1.2F + floatValue5) {
        float floatValue7 = (float) ((doubleValue - 1.2F) / floatValue5);
        floatValue6 = floatValue4 * computeAmountWithAmount(floatValue7);
      } else if (doubleValue < 2.4F + floatValue5) {
        floatValue6 = floatValue4;
      } else {
        float floatValue8 = (float) ((doubleValue - 2.4F - floatValue5) / floatValue5);
        floatValue6 = floatValue4 * (1.0F - computeAmountWithAmount(floatValue8));
      }
      float floatValue10 = Math.max(0.0F, Math.min(1.0F, floatValue6 / 4.0F));
      float floatValue11 = Math.max(0.0F, Math.min(1.0F, (floatValue4 - floatValue6) / 4.0F));
      FontFamily.MONTSERRAT_MEDIUM.msdfFade(
          elementCodec,
          fadeLeftX - floatValue6,
          floatValue,
          6.5F,
          intValue,
          fadeLeftX,
          fadeLeftX + floatValue2,
          5.0F,
          floatValue10,
          floatValue11);
    }
  }

  public static void getRGB(float x, float y, float width, String elementCodec, float floatValue) {
    getRGBForMONTSERRAT_MEDIUM(x, y, width, elementCodec, floatValue);
  }

  public static void getRGBForMONTSERRAT_MEDIUM(
      float x, float y, float width, String elementCodec, float floatValue) {
    getRGB(x, y, width, floatValue);
    float floatValue2 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.0F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        x + (width - floatValue2) * 0.5F + 0.0F,
        y + 2.5F,
        6.0F,
        ThemeSettings.primaryComputeCount(220.0F * floatValue));
  }
}
