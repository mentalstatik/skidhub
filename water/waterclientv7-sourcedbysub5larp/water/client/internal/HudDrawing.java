package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.legacy.module.InterfaceModule;
import water.client.module.FeatureModule;

public final class HudDrawing {
  private static final EasingFunction EASING_FUNCTION =
      doubleValue -> doubleValue * doubleValue * (3.0 - 2.0 * doubleValue);
  private static final Timer TIMER = new Timer();
  private static final Timer primaryTIMER = new Timer();
  private static final Timer secondaryTIMER = new Timer();
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;
  private static float amount;
  private static long updatedAtMillis;
  private static int rGB = -857872385;
  private static boolean tertiaryEnabled;
  private static float x;
  private static float y;
  private static float width;
  private static float height;
  private static float primaryAmount;
  private static int splitIndex;
  private static float xAmount;
  private static float yAmount;
  private static float widthAmount;
  private static float heightAmount;
  private static float secondaryAmount;

  private HudDrawing() {}

  private static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  public static void updateTertiaryEnabled(
      float x2,
      float y2,
      float width2,
      float height2,
      float primaryAmount2,
      int splitIndex2,
      float x3,
      float y3,
      float width3,
      float height3,
      float secondaryAmount2) {
    GuiSamplers.ensureInitialized();
    tertiaryEnabled = (splitIndex2 > 0);
    x = x2;
    y = y2;
    width = width2;
    height = height2;
    primaryAmount = primaryAmount2;
    splitIndex = splitIndex2;
    xAmount = x3;
    yAmount = y3;
    widthAmount = width3;
    heightAmount = height3;
    secondaryAmount = secondaryAmount2;
    FeatureModule.ensureInitialized();
  }

  public static void resetTertiaryEnabled() {
    tertiaryEnabled = false;
    splitIndex = 0;
  }

  public static void getFloat(
      float x2,
      float y2,
      float[] floatValues,
      float[] floatValues2,
      int spanCount,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean leftAligned,
      boolean bottomAnchored) {
    GuiSamplers.ensureInitialized();
    if (spanCount > 0 && !(floatValue4 <= 0.0F)) {
      boolean flag = false;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      float floatValue7 = 0.0F;
      float floatValue8 = 0.0F;
      int intValue = 0;
      float floatValue9 = 0.0F;
      float floatValue10 = 0.0F;
      float floatValue11 = 0.0F;
      float floatValue12 = 0.0F;
      float floatValue13 = 0.0F;
      if (tertiaryEnabled) {
        tertiaryEnabled = false;
        flag = true;
        floatValue5 = x;
        floatValue6 = y;
        floatValue7 = width;
        floatValue8 = height;
        intValue = splitIndex;
        floatValue9 = xAmount;
        floatValue10 = yAmount;
        floatValue11 = widthAmount;
        floatValue12 = heightAmount;
        floatValue13 = secondaryAmount;
      }
      float floatValue14 = 0.0F;
      float floatValue15 = 0.0F;
      for (int index = 0; index < spanCount; index++) {
        floatValue14 = Math.max(floatValue14, floatValues[index]);
        floatValue15 += floatValues2[index];
      }
      float height2 = floatValue15 + floatValue + floatValue2;
      if (!(floatValue14 <= 0.0F) && !(height2 <= 0.0F)) {
        InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
        float floatValue16 = max(floatValue4);
        float floatValue17 =
            instanceForINSTANCE == null
                ? floatValue3
                : instanceForINSTANCE.rectCornerRadiusSetting.getFloat();
        float floatValue18 =
            Math.max(0.0F, Math.min(floatValue17, Math.min(floatValue14, height2) * 0.5F));
        float blurRadius =
            instanceForINSTANCE == null
                ? 18.0F
                : instanceForINSTANCE.rectBackdropBlurSetting.getFloat();
        int fresnelColor =
            instanceForINSTANCE == null ? -857872385 : instanceForINSTANCE.computeCount();
        boolean flag2 =
            instanceForINSTANCE != null && instanceForINSTANCE.isClientColorForSecondColorSetting();
        if (flag2) {
          rGB = instanceForINSTANCE.computeCountAndComputeCountAndComputeAmount();
        }
        float floatValue19 = maxForPrimaryTIMER(flag2);
        int count = GlStateSnapshot.computeCount(fresnelColor, rGB, floatValue19);
        boolean flag3 = instanceForINSTANCE != null && instanceForINSTANCE.matchesState();
        float colorOffset = computeTimer(flag3);
        float fresnelMix =
            instanceForINSTANCE == null
                ? 0.18F
                : instanceForINSTANCE.rectEdgeStrengthSetting.getFloat();
        float fresnelPower =
            instanceForINSTANCE == null
                ? 55.0F
                : instanceForINSTANCE.rectEdgeSharpnessSetting.getFloat();
        float distortStrength =
            instanceForINSTANCE == null
                ? 0.3F
                : instanceForINSTANCE.rectRefractionStrengthSetting.getFloat();
        float[] floatValues3 = new float[spanCount];
        float[] floatValues4 = new float[spanCount];
        float floatValue20 = floatValue;
        for (int index2 = 0; index2 < spanCount; index2++) {
          floatValues3[index2] = index2 == 0 ? 0.0F : floatValue20;
          floatValues4[index2] =
              index2 == spanCount - 1 ? height2 : (floatValue20 += floatValues2[index2]);
        }
        float[] floatValues5 = new float[spanCount];
        float[] floatValues6 = new float[spanCount];
        float[] floatValues7 = new float[spanCount];
        float[] floatValues8 = new float[spanCount];
        int index3 = 0;
        int index4 = 0;
        while (index4 < spanCount) {
          int index5 = index4;
          while (index5 + 1 < spanCount
              && Math.abs(floatValues[index5 + 1] - floatValues[index4]) < 0.01F) {
            index5++;
          }
          float floatValue21 = leftAligned ? 0.0F : floatValue14 - floatValues[index4];
          float floatValue22 = leftAligned ? floatValues[index4] : floatValue14;
          floatValues5[index3] = floatValue21;
          floatValues6[index3] = floatValue22;
          floatValues7[index3] = floatValues3[index4];
          floatValues8[index3] = floatValues4[index5];
          index3++;
          index4 = index5 + 1;
        }
        float innerRadius = Math.min(floatValue18, floatValue15 / Math.max(index3, 1) * 0.5F);
        float floatValue23 = floatValues7[0] + innerRadius;
        float floatValue24 = floatValues8[index3 - 1] - innerRadius;
        float[] spans = new float[index3 * 4];
        for (int index6 = 0; index6 < index3; index6++) {
          float floatValue25 = floatValues7[index6];
          float floatValue26 = floatValues8[index6];
          float floatValue27 = floatValues6[index6] - floatValues5[index6];
          if (index6 > 0) {
            float floatValue28 = floatValues6[index6 - 1] - floatValues5[index6 - 1];
            floatValue25 -=
                floatValue28 >= floatValue27 - 0.01F
                    ? Math.max(floatValues8[index6 - 1] - floatValues7[index6 - 1], 0.75F)
                    : 0.75F;
            floatValue25 = Math.max(floatValue25, Math.min(floatValue23, floatValues8[index6 - 1]));
          }
          if (index6 < index3 - 1) {
            float floatValue29 = floatValues6[index6 + 1] - floatValues5[index6 + 1];
            floatValue26 +=
                floatValue29 >= floatValue27 - 0.01F
                    ? Math.max(floatValues8[index6 + 1] - floatValues7[index6 + 1], 0.75F)
                    : 0.75F;
            floatValue26 = Math.min(floatValue26, Math.max(floatValue24, floatValues7[index6 + 1]));
          }
          spans[index6 * 4] = floatValues5[index6];
          spans[index6 * 4 + 1] = floatValues6[index6];
          spans[index6 * 4 + 2] = floatValue25;
          spans[index6 * 4 + 3] = floatValue26;
        }
        spanCount = index3;
        getFloat(
            instanceForINSTANCE,
            x2,
            y2,
            floatValue14,
            height2,
            innerRadius,
            floatValue16,
            fresnelColor,
            count,
            colorOffset,
            spans,
            index3,
            leftAligned,
            bottomAnchored);
        if (flag && floatValue11 > 1.0F && floatValue12 > 1.0F) {
          getFloat(
              instanceForINSTANCE,
              floatValue9,
              floatValue10,
              floatValue11,
              floatValue12,
              floatValue13,
              floatValue16,
              fresnelColor,
              count,
              colorOffset);
        }
        float x4 = x2;
        float y4 = y2;
        float width4 = floatValue14;
        float height4 = height2;
        if (flag) {
          x4 = floatValue5;
          y4 = floatValue6;
          width4 = floatValue7;
          height4 = floatValue8;
          float floatValue31 = x2 - floatValue5;
          float floatValue32 = y2 - floatValue6;
          float[] floatValues9 = new float[spans.length];
          for (int index7 = 0; index7 < spanCount; index7++) {
            floatValues9[index7 * 4] = spans[index7 * 4] + floatValue31;
            floatValues9[index7 * 4 + 1] = spans[index7 * 4 + 1] + floatValue31;
            floatValues9[index7 * 4 + 2] = spans[index7 * 4 + 2] + floatValue32;
            floatValues9[index7 * 4 + 3] = spans[index7 * 4 + 3] + floatValue32;
          }
          spans = floatValues9;
        }
        ShapeCommand shapeCommand =
            new ShapeCommand(
                    x4,
                    y4,
                    width4,
                    height4,
                    floatValue18,
                    fresnelColor,
                    floatValue16 * 1.0F,
                    fresnelPower,
                    fresnelColor,
                    1.0F,
                    true,
                    fresnelMix,
                    distortStrength,
                    0.5F,
                    0.0F)
                .withSpans(spans, spanCount, innerRadius)
                .withBlurRadius(blurRadius)
                .withSecondColor(count, colorOffset)
                .withAlignment(leftAligned, bottomAnchored)
                .withSplitIndex(flag ? intValue : 0);
        Render2D.applyRender2D(shapeCommand);
      }
    }
  }

  public static void getFloat(
      float x2, float y2, float width2, float height2, float floatValue, float floatValue2) {
    getFloat(x2, y2, width2, height2, floatValue, floatValue2, false, false);
  }

  public static void applyHudDrawing(
      DrawContext drawContext, float x2, float y2, float width2, float height2) {
    applyHudDrawingWithDrawContextAmountAmount(drawContext, x2, y2, width2, height2, 1.0F);
  }

  public static void getFloatWithAmountAmountAmount(
      float x2, float y2, float width2, float height2, float floatValue, float floatValue2) {
    getFloat(x2, y2, width2, height2, floatValue, floatValue2, true, false);
  }

  public static void applyHudDrawing(
      DrawContext drawContext, float x2, float y2, float width2, float height2, float floatValue) {
    applyHudDrawingWithDrawContextAmountAmount(drawContext, x2, y2, width2, height2, floatValue);
  }

  public static void applyHudDrawing(float x2, float y2, float width2, float height2) {
    applyHudDrawing(x2, y2, width2, height2, 7.0F, 1.0F);
  }

  public static void applyHudDrawing(
      float x2, float y2, float width2, float height2, float floatValue) {
    applyHudDrawing(x2, y2, width2, height2, 7.0F, floatValue);
  }

  public static void applyHudDrawing(
      float x2, float y2, float width2, float height2, float floatValue, float floatValue2) {
    getFloatWithAmountAmountAmount(x2, y2, width2, height2, floatValue, floatValue2);
  }

  public static void applyHudDrawingWithDrawContextAmountAmount(
      DrawContext drawContext, float x2, float y2, float width2, float height2, float floatValue) {
    Render2D.getBatchedBlurRenderer(drawContext);
    applyHudDrawing(x2, y2, width2, height2, 7.0F, floatValue);
    Render2D.flush();
  }

  public static void getFloat(
      float x2,
      float y2,
      float width2,
      float height2,
      float floatValue,
      float[] spans,
      int spanCount) {
    GuiSamplers.ensureInitialized();
    if (spanCount > 0 && !(floatValue <= 0.0F)) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        boolean value = instanceForINSTANCE.glowSettingBooleanSetting.getValue();
        float floatValue2 = max(value);
        if (!(floatValue2 <= 0.001F)) {
          float value2 = instanceForINSTANCE.glowBrightnessSetting.getFloat();
          float value3 = instanceForINSTANCE.glowRadiusSetting.getFloat();
          if (!(value2 <= 0.0F) && !(value3 <= 0.0F)) {
            int count = instanceForINSTANCE.computeCount();
            boolean clientColorForSecondColorSetting =
                instanceForINSTANCE.isClientColorForSecondColorSetting();
            if (clientColorForSecondColorSetting) {
              rGB = instanceForINSTANCE.computeCountAndComputeCountAndComputeAmount();
            }
            float floatValue3 = maxForPrimaryTIMER(clientColorForSecondColorSetting);
            int count2 = GlStateSnapshot.computeCount(count, rGB, floatValue3);
            value = instanceForINSTANCE.matchesState();
            float colorOffset = computeTimer(value);
            float value4 = instanceForINSTANCE.rectCornerRadiusSetting.getFloat();
            float[] radii = new float[] {value4, value4, value4, value4};
            GlowCommand glow =
                new GlowCommand(
                        x2,
                        y2,
                        width2,
                        height2,
                        radii,
                        count,
                        value2,
                        value3,
                        max(floatValue) * floatValue2)
                    .withSecondColor(count2, colorOffset)
                    .withSpans(spans, spanCount)
                    .withBoxesMode();
            Render2D.getGlowRenderer(glow);
          }
        }
      }
    }
  }

  public static void getFloat(float x2, float y2, float width2, float height2, float floatValue) {
    getFloat(x2, y2, width2, height2, 2.0F, floatValue, true, true);
  }

  public static void getFloat(
      float centerX,
      float centerY,
      float innerRadius,
      float outerRadius,
      float floatValue,
      float floatValue2,
      float corner,
      float floatValue3) {
    getFloatForRectBackdropBlurSetting(
        centerX, centerY, innerRadius, outerRadius, floatValue, floatValue2, corner, floatValue3);
  }

  public static void getFloatForRectBackdropBlurSetting(
      float centerX,
      float centerY,
      float innerRadius,
      float outerRadius,
      float floatValue,
      float floatValue2,
      float corner,
      float floatValue3) {
    GuiSamplers.ensureInitialized();
    if (!(outerRadius <= innerRadius) && !(floatValue2 <= 0.0F) && !(floatValue3 <= 0.0F)) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      float floatValue4 = max(floatValue3);
      float blurRadius =
          instanceForINSTANCE == null
              ? 18.0F
              : instanceForINSTANCE.rectBackdropBlurSetting.getFloat();
      int color = instanceForINSTANCE == null ? -857872385 : instanceForINSTANCE.computeCount();
      boolean flag =
          instanceForINSTANCE != null && instanceForINSTANCE.isClientColorForSecondColorSetting();
      if (flag) {
        rGB = instanceForINSTANCE.computeCountAndComputeCountAndComputeAmount();
      }
      float floatValue5 = maxForPrimaryTIMER(flag);
      int count = GlStateSnapshot.computeCount(color, rGB, floatValue5);
      boolean flag2 = instanceForINSTANCE != null && instanceForINSTANCE.matchesState();
      float colorOffset = computeTimer(flag2);
      float fresnelMix =
          instanceForINSTANCE == null
              ? 0.18F
              : instanceForINSTANCE.rectEdgeStrengthSetting.getFloat();
      float fresnelPower =
          instanceForINSTANCE == null
              ? 55.0F
              : instanceForINSTANCE.rectEdgeSharpnessSetting.getFloat();
      float distortStrength =
          instanceForINSTANCE == null
              ? 0.3F
              : instanceForINSTANCE.rectRefractionStrengthSetting.getFloat();
      Render2D.enqueue(
          new RadialGlassCommand(
              centerX,
              centerY,
              innerRadius,
              outerRadius,
              (float) Math.toRadians(floatValue),
              (float) Math.toRadians(floatValue2) * 0.5F,
              corner,
              1.0F,
              color,
              count,
              colorOffset,
              floatValue4 * 1.0F,
              fresnelPower,
              color,
              1.0F,
              true,
              fresnelMix,
              distortStrength,
              blurRadius,
              0,
              0.0F,
              0.0F));
    }
  }

  private static float max(boolean secondaryEnabled2) {
    GuiSamplers.ensureInitialized();
    if (secondaryEnabled2 != secondaryEnabled) {
      secondaryTIMER.matchesState(
          secondaryEnabled2 ? 1.0 : 0.0, secondaryEnabled2 ? 0.5 : 0.5, EASING_FUNCTION, false);
      secondaryEnabled = secondaryEnabled2;
    }
    secondaryTIMER.matchesState();
    float amount2 = secondaryTIMER.getAmount();
    return max(amount2);
  }

  public static void computeCount(
      float x2, float y2, float width2, float height2, float floatValue, float floatValue2) {
    GuiSamplers.ensureInitialized();
    if (!(width2 <= 0.0F) && !(height2 <= 0.0F) && !(floatValue2 <= 0.0F)) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        float floatValue3 = max(floatValue2);
        int count = instanceForINSTANCE.computeCount();
        boolean clientColorForSecondColorSetting =
            instanceForINSTANCE.isClientColorForSecondColorSetting();
        if (clientColorForSecondColorSetting) {
          rGB = instanceForINSTANCE.computeCountAndComputeCountAndComputeAmount();
        }
        float floatValue4 = maxForPrimaryTIMER(clientColorForSecondColorSetting);
        int count2 = GlStateSnapshot.computeCount(count, rGB, floatValue4);
        boolean flag = instanceForINSTANCE.matchesState();
        float colorOffset = computeTimer(flag);
        getFloat(
            instanceForINSTANCE,
            x2,
            y2,
            width2,
            height2,
            floatValue,
            floatValue3,
            count,
            count2,
            colorOffset);
      }
    }
  }

  private static float maxForPrimaryTIMER(boolean primaryEnabled2) {
    GuiSamplers.ensureInitialized();
    if (primaryEnabled2 != primaryEnabled) {
      primaryTIMER.matchesState(
          primaryEnabled2 ? 1.0 : 0.0, primaryEnabled2 ? 0.3 : 0.42, EASING_FUNCTION, false);
      primaryEnabled = primaryEnabled2;
    }
    primaryTIMER.matchesState();
    float amount2 = primaryTIMER.getAmount();
    return max(amount2);
  }

  private static void getFloat(
      InterfaceModule interfaceModule,
      float x2,
      float y2,
      float width2,
      float height2,
      float floatValue,
      float floatValue2,
      int intValue,
      int secondColor,
      float colorOffset,
      float[] spans,
      int spanCount,
      boolean leftAligned,
      boolean bottomAnchored) {
    GuiSamplers.ensureInitialized();
    if (interfaceModule != null) {
      boolean value = interfaceModule.glowSettingBooleanSetting.getValue();
      float floatValue3 = max(value);
      if (!(floatValue3 <= 0.001F)) {
        float value2 = interfaceModule.glowBrightnessSetting.getFloat();
        float value3 = interfaceModule.glowRadiusSetting.getFloat();
        if (!(value2 <= 0.0F) && !(value3 <= 0.0F)) {
          float[] radii = new float[] {floatValue, floatValue, floatValue, floatValue};
          GlowCommand glow =
              new GlowCommand(
                      x2,
                      y2,
                      width2,
                      height2,
                      radii,
                      intValue,
                      value2,
                      value3,
                      floatValue2 * floatValue3)
                  .withSecondColor(secondColor, colorOffset);
          if (spans != null && spanCount > 0) {
            glow = glow.withSpans(spans, spanCount).withAlignment(leftAligned, bottomAnchored);
          }
          Render2D.getGlowRenderer(glow);
        }
      }
    }
  }

  private static float computeTimer(boolean enabled2) {
    GuiSamplers.ensureInitialized();
    long updatedAtMillis2 = System.currentTimeMillis();
    if (enabled2 != enabled) {
      TIMER.matchesState(enabled2 ? 1.0 : 0.0, enabled2 ? 0.45 : 0.7, EASING_FUNCTION, false);
      enabled = enabled2;
    }
    TIMER.matchesState();
    if (updatedAtMillis == 0L) {
      updatedAtMillis = updatedAtMillis2;
      return amount;
    } else {
      long longValue = Math.min(Math.max(0L, updatedAtMillis2 - updatedAtMillis), 100L);
      updatedAtMillis = updatedAtMillis2;
      float amount2 = TIMER.getAmount();
      float floatValue = max(amount2);
      float floatValue2 = amount + (float) longValue * floatValue / 2400.0F;
      amount = isFinite(floatValue2);
      return amount;
    }
  }

  private static float isFinite(float floatValue) {
    GuiSamplers.ensureInitialized();
    return !Float.isFinite(floatValue) ? 0.0F : floatValue - (float) Math.floor(floatValue);
  }

  private static boolean canFloat(
      float x2, float y2, float width2, float height2, float floatValue) {
    GuiSamplers.ensureInitialized();
    if (!tertiaryEnabled) {
      return false;
    }
    tertiaryEnabled = false;
    int splitIndex2 = splitIndex;
    float floatValue2 = primaryAmount;
    float height3 = height;
    float width3 = width;
    float y3 = y;
    float x3 = x;
    getFloat(
        x3, y3, width3, height3, floatValue2, floatValue, splitIndex2, x2, y2, width2, height2);
    return true;
  }

  public static void getFloat(
      float x2,
      float y2,
      float width2,
      float height2,
      float floatValue,
      float floatValue2,
      int splitIndex2,
      float x3,
      float y3,
      float width3,
      float height3) {
    GuiSamplers.ensureInitialized();
    if (!(width2 <= 0.0F) && !(height2 <= 0.0F) && !(floatValue2 <= 0.0F) && splitIndex2 > 0) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      float floatValue3 = max(floatValue2);
      float radiusTopLeft = Math.max(0.0F, floatValue);
      float blurRadius =
          instanceForINSTANCE == null
              ? 18.0F
              : instanceForINSTANCE.rectBackdropBlurSetting.getFloat();
      int fresnelColor =
          instanceForINSTANCE == null ? -857872385 : instanceForINSTANCE.computeCount();
      boolean flag =
          instanceForINSTANCE != null && instanceForINSTANCE.isClientColorForSecondColorSetting();
      if (flag) {
        rGB = instanceForINSTANCE.computeCountAndComputeCountAndComputeAmount();
      }
      float floatValue4 = maxForPrimaryTIMER(flag);
      int count = GlStateSnapshot.computeCount(fresnelColor, rGB, floatValue4);
      boolean flag2 = instanceForINSTANCE != null && instanceForINSTANCE.matchesState();
      float colorOffset = computeTimer(flag2);
      float fresnelMix =
          instanceForINSTANCE == null
              ? 0.18F
              : instanceForINSTANCE.rectEdgeStrengthSetting.getFloat();
      float fresnelPower =
          instanceForINSTANCE == null
              ? 55.0F
              : instanceForINSTANCE.rectEdgeSharpnessSetting.getFloat();
      float distortStrength =
          instanceForINSTANCE == null
              ? 0.3F
              : instanceForINSTANCE.rectRefractionStrengthSetting.getFloat();
      getFloat(
          instanceForINSTANCE,
          x3,
          y3,
          width3,
          height3,
          radiusTopLeft,
          floatValue3,
          fresnelColor,
          count,
          colorOffset);
      if (widthAmount > 1.0F && heightAmount > 1.0F) {
        float floatValue5 = secondaryAmount;
        float height4 = heightAmount;
        float width4 = widthAmount;
        float y4 = yAmount;
        float x4 = xAmount;
        getFloat(
            instanceForINSTANCE,
            x4,
            y4,
            width4,
            height4,
            floatValue5,
            floatValue3,
            fresnelColor,
            count,
            colorOffset);
      }
      GlassCommand glassCommand =
          new GlassCommand(
                  x2,
                  y2,
                  width2,
                  height2,
                  radiusTopLeft,
                  radiusTopLeft,
                  radiusTopLeft,
                  radiusTopLeft,
                  fresnelColor,
                  floatValue3 * 1.0F,
                  fresnelPower,
                  fresnelColor,
                  1.0F,
                  true,
                  fresnelMix,
                  distortStrength,
                  0.5F,
                  0.0F)
              .withBlurRadius(blurRadius)
              .withSecondColor(count, colorOffset)
              .withSplitIndex(splitIndex2);
      Render2D.applyRender2D(glassCommand);
    }
  }

  private static void getFloat(
      float x2,
      float y2,
      float width2,
      float height2,
      float floatValue,
      float floatValue2,
      boolean flag,
      boolean flag2) {
    GuiSamplers.ensureInitialized();
    if (!(width2 <= 0.0F) && !(height2 <= 0.0F) && !(floatValue2 <= 0.0F)) {
      float floatValue3 = max(floatValue2);
      if (!canFloat(x2, y2, width2, height2, floatValue3)) {
        InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
        float floatValue4 = max(floatValue2);
        float floatValue5 =
            (!flag2 && instanceForINSTANCE != null
                    ? instanceForINSTANCE.rectCornerRadiusSetting.getFloat()
                    : floatValue)
                + 0.0F;
        float radiusTopLeft =
            Math.max(0.0F, Math.min(floatValue5, Math.min(width2, height2) * 0.5F));
        float blurRadius =
            instanceForINSTANCE == null
                ? 18.0F
                : instanceForINSTANCE.rectBackdropBlurSetting.getFloat();
        int fresnelColor =
            instanceForINSTANCE == null ? -857872385 : instanceForINSTANCE.computeCount();
        boolean flag3 =
            instanceForINSTANCE != null && instanceForINSTANCE.isClientColorForSecondColorSetting();
        if (flag3) {
          rGB = instanceForINSTANCE.computeCountAndComputeCountAndComputeAmount();
        }
        float floatValue6 = maxForPrimaryTIMER(flag3);
        int count = GlStateSnapshot.computeCount(fresnelColor, rGB, floatValue6);
        boolean flag4 = instanceForINSTANCE != null && instanceForINSTANCE.matchesState();
        float colorOffset = computeTimer(flag4);
        float fresnelMix =
            instanceForINSTANCE == null
                ? 0.18F
                : instanceForINSTANCE.rectEdgeStrengthSetting.getFloat();
        float fresnelPower =
            instanceForINSTANCE == null
                ? 55.0F
                : instanceForINSTANCE.rectEdgeSharpnessSetting.getFloat();
        float distortStrength =
            instanceForINSTANCE == null
                ? 0.3F
                : instanceForINSTANCE.rectRefractionStrengthSetting.getFloat();
        if (flag) {
          getFloat(
              instanceForINSTANCE,
              x2,
              y2,
              width2,
              height2,
              radiusTopLeft,
              floatValue4,
              fresnelColor,
              count,
              colorOffset);
        }
        GlassCommand glassCommand =
            new GlassCommand(
                    x2,
                    y2,
                    width2,
                    height2,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    fresnelColor,
                    floatValue4 * 1.0F,
                    fresnelPower,
                    fresnelColor,
                    1.0F,
                    true,
                    fresnelMix,
                    distortStrength,
                    0.5F,
                    0.0F)
                .withBlurRadius(blurRadius)
                .withSecondColor(count, colorOffset);
        Render2D.applyRender2D(glassCommand);
      }
    }
  }

  private static void getFloat(
      InterfaceModule interfaceModule,
      float x2,
      float y2,
      float width2,
      float height2,
      float floatValue,
      float floatValue2,
      int intValue,
      int secondColor,
      float colorOffset) {
    Object value = null;
    float[] spans = (float[]) value;
    getFloat(
        interfaceModule,
        x2,
        y2,
        width2,
        height2,
        floatValue,
        floatValue2,
        intValue,
        secondColor,
        colorOffset,
        spans,
        0,
        true,
        false);
  }
}
