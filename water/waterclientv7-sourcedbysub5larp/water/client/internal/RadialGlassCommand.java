package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record RadialGlassCommand(
    float centerX,
    float centerY,
    float outerRadius,
    float innerRadius,
    float midAngle,
    float halfAngle,
    float extent,
    float corner,
    float feather,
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
    float z,
    int secondColor,
    float colorOffset,
    int splitIndex,
    float blurRadius,
    float highlight,
    int highlightColor) {
  public RadialGlassCommand(
      float centerX2,
      float centerY2,
      float outerRadius2,
      float innerRadius2,
      int color2,
      float globalAlpha2,
      float fresnelPower2,
      int fresnelColor2,
      float baseAlpha2,
      boolean fresnelInvert2,
      float fresnelMix2,
      float distortStrength2,
      float squirt2,
      float smoothness2,
      float z2) {
    this(
        centerX2,
        centerY2,
        outerRadius2,
        innerRadius2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        color2,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        squirt2,
        smoothness2,
        z2,
        color2,
        0.0F,
        0,
        0.0F,
        0.0F,
        0);
  }

  public RadialGlassCommand(
      float centerX2,
      float centerY2,
      float innerRadius2,
      float outerRadius2,
      float midAngle2,
      float halfAngle2,
      float corner2,
      float feather2,
      int color2,
      int secondColor2,
      float colorOffset2,
      float globalAlpha2,
      float fresnelPower2,
      int fresnelColor2,
      float baseAlpha2,
      boolean fresnelInvert2,
      float fresnelMix2,
      float distortStrength2,
      float blurRadius2,
      int highlightColor2,
      float highlight2,
      float z2) {
    this(
        centerX2,
        centerY2,
        outerRadius2,
        innerRadius2,
        midAngle2,
        halfAngle2,
        0.0F,
        corner2,
        feather2,
        color2,
        globalAlpha2,
        fresnelPower2,
        fresnelColor2,
        baseAlpha2,
        fresnelInvert2,
        fresnelMix2,
        distortStrength2,
        0.0F,
        0.0F,
        z2,
        secondColor2,
        colorOffset2,
        0,
        blurRadius2,
        highlight2,
        highlightColor2);
  }

  public RadialGlassCommand(
      float centerX,
      float centerY,
      float outerRadius,
      float innerRadius,
      float midAngle,
      float halfAngle,
      float extent,
      float corner,
      float feather,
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
      float z,
      int secondColor,
      float colorOffset,
      int splitIndex,
      float blurRadius,
      float highlight,
      int highlightColor) {
    this.centerX = centerX;
    this.centerY = centerY;
    this.outerRadius = outerRadius;
    this.innerRadius = innerRadius;
    this.midAngle = midAngle;
    this.halfAngle = halfAngle;
    this.extent = extent;
    this.corner = corner;
    this.feather = feather;
    RadialGlassRenderer.ensureInitialized();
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
    this.secondColor = secondColor;
    this.colorOffset = colorOffset;
    this.splitIndex = splitIndex;
    this.blurRadius = blurRadius;
    this.highlight = highlight;
    this.highlightColor = highlightColor;
  }

  public RadialGlassCommand withSecondColor(int secondColor2, float colorOffset2) {
    return new RadialGlassCommand(
        this.centerX,
        this.centerY,
        this.outerRadius,
        this.innerRadius,
        this.midAngle,
        this.halfAngle,
        this.extent,
        this.corner,
        this.feather,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.smoothness,
        this.z,
        secondColor2,
        colorOffset2,
        this.splitIndex,
        this.blurRadius,
        this.highlight,
        this.highlightColor);
  }

  public RadialGlassCommand withSplitIndex(int splitIndex2) {
    return new RadialGlassCommand(
        this.centerX,
        this.centerY,
        this.outerRadius,
        this.innerRadius,
        this.midAngle,
        this.halfAngle,
        this.extent,
        this.corner,
        this.feather,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.smoothness,
        this.z,
        this.secondColor,
        this.colorOffset,
        splitIndex2,
        this.blurRadius,
        this.highlight,
        this.highlightColor);
  }

  public RadialGlassCommand withBlurRadius(float blurRadius2) {
    return new RadialGlassCommand(
        this.centerX,
        this.centerY,
        this.outerRadius,
        this.innerRadius,
        this.midAngle,
        this.halfAngle,
        this.extent,
        this.corner,
        this.feather,
        this.color,
        this.globalAlpha,
        this.fresnelPower,
        this.fresnelColor,
        this.baseAlpha,
        this.fresnelInvert,
        this.fresnelMix,
        this.distortStrength,
        this.squirt,
        this.smoothness,
        this.z,
        this.secondColor,
        this.colorOffset,
        this.splitIndex,
        blurRadius2,
        this.highlight,
        this.highlightColor);
  }

  public boolean visible() {
    RadialGlassRenderer.ensureInitialized();
    if (this.outerRadius > 0.0F) {
      if (this.color >>> 24 != 0) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    RadialGlassRenderer.getRadialGlassRenderer().submit(drawContext, this);
  }

  public float centerX() {
    return this.centerX;
  }

  public float centerY() {
    return this.centerY;
  }

  public float outerRadius() {
    return this.outerRadius;
  }

  public float innerRadius() {
    return this.innerRadius;
  }

  public float midAngle() {
    return this.midAngle;
  }

  public float halfAngle() {
    return this.halfAngle;
  }

  public float extent() {
    return this.extent;
  }

  public float corner() {
    return this.corner;
  }

  public float feather() {
    return this.feather;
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

  public int secondColor() {
    return this.secondColor;
  }

  public float colorOffset() {
    return this.colorOffset;
  }

  public int splitIndex() {
    return this.splitIndex;
  }

  public float blurRadius() {
    return this.blurRadius;
  }

  public float highlight() {
    return this.highlight;
  }

  public int highlightColor() {
    return this.highlightColor;
  }
}
