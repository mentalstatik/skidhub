package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record GlassCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    int color,
    float globalAlpha,
    float fresnelPower,
    int fresnelColor,
    float baseAlpha,
    boolean fresnelInvert,
    float fresnelMix,
    float distortStrength,
    float squirt,
    float z,
    float blurRadius,
    int secondColor,
    float colorOffset,
    int splitIndex,
    int paletteSlot) {
  public GlassCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float[] floatValues,
      int intValue,
      float globalAlpha2,
      float fresnelPower2,
      int fresnelColor2,
      float baseAlpha2,
      boolean fresnelInvert2,
      float fresnelMix2,
      float distortStrength2,
      float squirt2,
      float z2) {
    this(
        x2,
        y2,
        width2,
        height2,
        computeAmount(floatValues, 0),
        computeAmount(floatValues, 1),
        computeAmount(floatValues, 2),
        computeAmount(floatValues, 3),
        intValue,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        squirt2,
        z2);
  }

  public GlassCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int color2,
      float globalAlpha2,
      float fresnelPower2,
      int fresnelColor2,
      float baseAlpha2,
      boolean fresnelInvert2,
      float fresnelMix2,
      float distortStrength2,
      float squirt2,
      float z2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        color2,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        squirt2,
        z2,
        30.0F,
        color2,
        0.0F);
  }

  public GlassCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int color2,
      float globalAlpha2,
      float fresnelPower2,
      int fresnelColor2,
      float baseAlpha2,
      boolean fresnelInvert2,
      float fresnelMix2,
      float distortStrength2,
      float squirt2,
      float z2,
      float blurRadius2,
      int secondColor2,
      float colorOffset2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        color2,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        squirt2,
        z2,
        blurRadius2,
        secondColor2,
        colorOffset2,
        0,
        0);
  }

  public GlassCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int color2,
      float globalAlpha2,
      float fresnelPower2,
      int fresnelColor2,
      float baseAlpha2,
      boolean fresnelInvert2,
      float fresnelMix2,
      float distortStrength2,
      float squirt2,
      float z2,
      float blurRadius2,
      int secondColor2,
      float colorOffset2,
      int splitIndex2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        color2,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        squirt2,
        z2,
        blurRadius2,
        secondColor2,
        colorOffset2,
        splitIndex2,
        0);
  }

  public GlassCommand(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int color,
      float globalAlpha,
      float fresnelPower,
      int fresnelColor,
      float baseAlpha,
      boolean fresnelInvert,
      float fresnelMix,
      float distortStrength,
      float squirt,
      float z,
      float blurRadius,
      int secondColor,
      float colorOffset,
      int splitIndex,
      int paletteSlot) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.radiusTopLeft = radiusTopLeft;
    this.radiusTopRight = radiusTopRight;
    this.radiusBottomRight = radiusBottomRight;
    this.radiusBottomLeft = radiusBottomLeft;
    this.color = color;
    this.globalAlpha = globalAlpha;
    this.fresnelPower = fresnelPower;
    this.fresnelColor = fresnelColor;
    this.baseAlpha = baseAlpha;
    this.fresnelInvert = fresnelInvert;
    this.fresnelMix = fresnelMix;
    this.distortStrength = distortStrength;
    this.squirt = squirt;
    this.z = z;
    this.blurRadius = blurRadius;
    this.secondColor = secondColor;
    this.colorOffset = colorOffset;
    this.splitIndex = splitIndex;
    this.paletteSlot = paletteSlot;
    FeatureModule.ensureInitialized();
  }

  public boolean visible() {
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        if (this.globalAlpha > 0.0F) {
          if (this.baseAlpha > 0.0F) {
            return true;
          }
          if (this.fresnelColor >>> 24 != 0) {
            return true;
          }
          if (this.color >>> 24 != 0) {
            return true;
          }
        }
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    GlassRenderer.getGlassRenderer().draw(drawContext, this);
  }

  public GlassCommand withRainbow(float floatValue, float floatValue2) {
    int intValue = Math.max(0, Math.min(255, Math.round(floatValue * 255.0F)));
    int intValue2 = Math.max(0, Math.min(255, Math.round(floatValue2 * 255.0F)));
    return new GlassCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        1.0F,
        this.blurRadius,
        (0xFF000000 | intValue << 16 | intValue2 << 8),
        this.colorOffset,
        this.splitIndex,
        this.paletteSlot);
  }

  private static float computeAmount(float[] floatValues, int index) {
    return floatValues != null && index >= 0 && index < floatValues.length
        ? floatValues[index]
        : 0.0F;
  }

  public GlassCommand withSplitIndex(int splitIndex2) {
    return new GlassCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.z,
        this.blurRadius,
        this.secondColor,
        this.colorOffset,
        splitIndex2,
        this.paletteSlot);
  }

  public GlassCommand withPaletteSlot(int paletteSlot2) {
    return new GlassCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.z,
        this.blurRadius,
        this.secondColor,
        this.colorOffset,
        this.splitIndex,
        paletteSlot2);
  }

  public GlassCommand withSecondColor(int secondColor2, float colorOffset2) {
    return new GlassCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.z,
        this.blurRadius,
        secondColor2,
        colorOffset2,
        this.splitIndex,
        this.paletteSlot);
  }

  public GlassCommand withBlurRadius(float blurRadius2) {
    return new GlassCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.z,
        blurRadius2,
        this.secondColor,
        this.colorOffset,
        this.splitIndex,
        this.paletteSlot);
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float width() {
    return this.width;
  }

  public float height() {
    return this.height;
  }

  public float radiusTopLeft() {
    return this.radiusTopLeft;
  }

  public float radiusTopRight() {
    return this.radiusTopRight;
  }

  public float radiusBottomRight() {
    return this.radiusBottomRight;
  }

  public float radiusBottomLeft() {
    return this.radiusBottomLeft;
  }

  public int color() {
    return this.color;
  }

  public float globalAlpha() {
    return this.globalAlpha;
  }

  public float fresnelPower() {
    return this.fresnelPower;
  }

  public int fresnelColor() {
    return this.fresnelColor;
  }

  public float baseAlpha() {
    return this.baseAlpha;
  }

  public boolean fresnelInvert() {
    return this.fresnelInvert;
  }

  public float fresnelMix() {
    return this.fresnelMix;
  }

  public float distortStrength() {
    return this.distortStrength;
  }

  public float squirt() {
    return this.squirt;
  }

  public float z() {
    return this.z;
  }

  public float blurRadius() {
    return this.blurRadius;
  }

  public int secondColor() {
    return this.secondColor;
  }

  public float colorOffset() {
    return this.colorOffset;
  }

  public int splitIndex() {
    return this.splitIndex;
  }

  public int paletteSlot() {
    return this.paletteSlot;
  }
}
