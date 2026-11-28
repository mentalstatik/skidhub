package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record GlassOutlineCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    float thickness,
    int color,
    float globalAlpha,
    float fresnelPower,
    int fresnelColor,
    float baseAlpha,
    boolean fresnelInvert,
    float fresnelMix,
    float distortStrength,
    float squirt,
    float smoothness,
    float z) {
  public GlassOutlineCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float[] floatValues,
      float thickness2,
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
        computeAmount(floatValues, 0),
        computeAmount(floatValues, 1),
        computeAmount(floatValues, 2),
        computeAmount(floatValues, 3),
        thickness2,
        color2,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        squirt2,
        0.5F,
        z2);
  }

  public GlassOutlineCommand(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      float thickness,
      int color,
      float globalAlpha,
      float fresnelPower,
      int fresnelColor,
      float baseAlpha,
      boolean fresnelInvert,
      float fresnelMix,
      float distortStrength,
      float squirt,
      float smoothness,
      float z) {
    this.x = x;
    this.y = y;
    this.width = width;
    GlassOutlineRenderer.ensureInitialized();
    this.height = height;
    this.radiusTopLeft = radiusTopLeft;
    this.radiusTopRight = radiusTopRight;
    this.radiusBottomRight = radiusBottomRight;
    this.radiusBottomLeft = radiusBottomLeft;
    this.thickness = thickness;
    this.color = color;
    this.globalAlpha = globalAlpha;
    this.fresnelPower = fresnelPower;
    this.fresnelColor = fresnelColor;
    this.baseAlpha = baseAlpha;
    this.fresnelInvert = fresnelInvert;
    this.fresnelMix = fresnelMix;
    this.distortStrength = distortStrength;
    this.squirt = squirt;
    this.smoothness = smoothness;
    this.z = z;
  }

  public boolean visible() {
    GlassOutlineRenderer.ensureInitialized();
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        if (this.thickness > 0.0F) {
          if (this.globalAlpha > 0.0F) {
            if (this.color >>> 24 != 0) {
              return true;
            }
            if (this.baseAlpha > 0.0F) {
              return true;
            }
            if (this.fresnelColor >>> 24 != 0) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    GlassOutlineRenderer.getGlassOutlineRenderer().draw(drawContext, this);
  }

  private static float computeAmount(float[] floatValues, int index) {
    GlassOutlineRenderer.ensureInitialized();
    return floatValues != null && index >= 0 && index < floatValues.length
        ? floatValues[index]
        : 0.0F;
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

  public float thickness() {
    return this.thickness;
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

  public float smoothness() {
    return this.smoothness;
  }

  public float z() {
    return this.z;
  }
}
