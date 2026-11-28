package water.client.internal;

import water.client.module.FeatureModule;

public final class PanelDrawing {
  private PanelDrawing() {}

  public static float clamp(float floatValue, boolean flag) {
    float floatValue2 = Math.clamp(floatValue, 0.0F, 2.0F);
    FeatureModule.ensureInitialized();
    return (flag ? 0.72F - floatValue2 * 0.3F : 0.76F - floatValue2 * 0.2F);
  }

  public static void clamp(
      float x,
      float y,
      float width,
      float height,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float floatValue4) {
    float globalAlpha = Math.clamp(floatValue4, 0.0F, 1.0F);
    if (!(width <= 0.0F) && !(height <= 0.0F) && !(globalAlpha <= 0.0F)) {
      float radiusTopLeft = Math.clamp(floatValue, 0.0F, Math.min(width, height) / 2.0F);
      float floatValue5 = Math.clamp(floatValue2, 0.0F, 2.0F);
      float blurRadius =
          (floatValue3 > 0.1F) ? Math.clamp(floatValue3 * floatValue5, 0.0F, 48.0F) : 0.0F;
      int intValue2 = intValue >>> 24 & 0xFF;
      if (floatValue5 <= 0.001F || blurRadius <= 0.001F) {
        int colorTopLeft =
            Math.round(globalAlpha * Math.max(intValue2, 80)) << 24 | intValue & 16777215;
        Render2D.getRectangleRenderer(
            new RectangleCommand(
                x,
                y,
                width,
                height,
                radiusTopLeft,
                radiusTopLeft,
                radiusTopLeft,
                radiusTopLeft,
                colorTopLeft,
                colorTopLeft,
                colorTopLeft,
                colorTopLeft,
                1.0F));
      } else if (intValue2 >= 255) {
        int colorTopLeft2 = Math.round(globalAlpha * 255.0F) << 24 | intValue & 16777215;
        Render2D.getRectangleRenderer(
            new RectangleCommand(
                x,
                y,
                width,
                height,
                radiusTopLeft,
                radiusTopLeft,
                radiusTopLeft,
                radiusTopLeft,
                colorTopLeft2,
                colorTopLeft2,
                colorTopLeft2,
                colorTopLeft2,
                1.0F));
      } else {
        float baseAlpha = (float) Math.pow(intValue2 / 255.0F, 2.2);
        GlassCommand glassCommand =
            new GlassCommand(
                    x,
                    y,
                    width,
                    height,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    (intValue2 << 24 | intValue & 16777215),
                    globalAlpha,
                    3.4F,
                    1660944383,
                    baseAlpha,
                    true,
                    Math.min(1.0F, floatValue5),
                    0.0105F * floatValue5,
                    1.0F,
                    0.0F)
                .withBlurRadius(blurRadius)
                .withSecondColor((intValue2 << 24 | 1053206), 0.18F);
        Render2D.applyRender2D(glassCommand);
      }
    }
  }
}
