package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record ShapeCommand(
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
    int secondColor,
    float colorOffset,
    int splitIndex,
    float[] spans,
    int spanCount,
    float innerRadius,
    float leftAligned,
    float bottomAnchored,
    float blurRadius) {
  public ShapeCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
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
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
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
        color2,
        0.0F,
        0,
        null,
        0,
        0.0F,
        0.0F,
        0.0F,
        0.0F);
  }

  public ShapeCommand(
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
      int secondColor,
      float colorOffset,
      int splitIndex,
      float[] spans,
      int spanCount,
      float innerRadius,
      float leftAligned,
      float bottomAnchored,
      float blurRadius) {
    ShapeRenderer.ensureInitialized();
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
    this.secondColor = secondColor;
    this.colorOffset = colorOffset;
    this.splitIndex = splitIndex;
    this.spans = spans;
    this.spanCount = spanCount;
    this.innerRadius = innerRadius;
    this.leftAligned = leftAligned;
    this.bottomAnchored = bottomAnchored;
    this.blurRadius = blurRadius;
  }

  public static ShapeCommand computeShapeCommand(
      float x2, float y2, float width2, float height2, int fresnelColor2) {
    return new ShapeCommand(
        x2,
        y2,
        width2,
        height2,
        0.0F,
        fresnelColor2,
        1.0F,
        0.0F,
        fresnelColor2,
        1.0F,
        false,
        0.0F,
        0.0F,
        0.0F,
        0.0F);
  }

  public ShapeCommand withSecondColor(int secondColor2, float colorOffset2) {
    return new ShapeCommand(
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
        secondColor2,
        colorOffset2,
        this.splitIndex,
        this.spans,
        this.spanCount,
        this.innerRadius,
        this.leftAligned,
        this.bottomAnchored,
        this.blurRadius);
  }

  public ShapeCommand withSplitIndex(int splitIndex2) {
    return new ShapeCommand(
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
        this.secondColor,
        this.colorOffset,
        splitIndex2,
        this.spans,
        this.spanCount,
        this.innerRadius,
        this.leftAligned,
        this.bottomAnchored,
        this.blurRadius);
  }

  public ShapeCommand withBlurRadius(float blurRadius2) {
    return new ShapeCommand(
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
        this.secondColor,
        this.colorOffset,
        this.splitIndex,
        this.spans,
        this.spanCount,
        this.innerRadius,
        this.leftAligned,
        this.bottomAnchored,
        blurRadius2);
  }

  public ShapeCommand withSpans(float[] spans2, int spanCount2) {
    return new ShapeCommand(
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
        this.secondColor,
        this.colorOffset,
        this.splitIndex,
        spans2,
        spanCount2,
        this.innerRadius,
        this.leftAligned,
        this.bottomAnchored,
        this.blurRadius);
  }

  public ShapeCommand withSpans(float[] spans2, int spanCount2, float innerRadius2) {
    return new ShapeCommand(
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
        this.secondColor,
        this.colorOffset,
        this.splitIndex,
        spans2,
        spanCount2,
        innerRadius2,
        this.leftAligned,
        this.bottomAnchored,
        this.blurRadius);
  }

  public ShapeCommand withAlignment(boolean flag, boolean flag2) {
    ShapeRenderer.ensureInitialized();
    ShapeCommand shapeCommand =
        new ShapeCommand(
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
            this.secondColor,
            this.colorOffset,
            this.splitIndex,
            this.spans,
            this.spanCount,
            this.innerRadius,
            (flag ? 1.0F : 0.0F),
            (flag2 ? 1.0F : 0.0F),
            this.blurRadius);
    FeatureModule.ensureInitialized();
    return shapeCommand;
  }

  public boolean visible() {
    ShapeRenderer.ensureInitialized();
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        if (this.color >>> 24 != 0) {
          return true;
        }
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    ShapeRenderer.getShapeRenderer().submit(drawContext, this);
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

  public int secondColor() {
    return this.secondColor;
  }

  public float colorOffset() {
    return this.colorOffset;
  }

  public int splitIndex() {
    return this.splitIndex;
  }

  public float[] spans() {
    return this.spans;
  }

  public int spanCount() {
    return this.spanCount;
  }

  public float innerRadius() {
    return this.innerRadius;
  }

  public float leftAligned() {
    return this.leftAligned;
  }

  public float bottomAnchored() {
    return this.bottomAnchored;
  }

  public float blurRadius() {
    return this.blurRadius;
  }
}
