package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record HalfIconRectangleCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft,
    float smoothness,
    String fontName,
    String icon,
    float iconSize,
    int iconColor,
    float spacingX,
    float spacingY,
    float paddingX,
    float paddingY,
    float jitterX,
    float jitterY,
    float rotationMaxDegrees,
    long seed) {
  public HalfIconRectangleCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      int colorTopLeft2,
      String fontName2,
      String icon2,
      float iconSize2,
      int iconColor2,
      float floatValue,
      float floatValue2,
      float rotationMaxDegrees2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.5F,
        fontName2,
        icon2,
        iconSize2,
        iconColor2,
        iconSize2,
        iconSize2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        rotationMaxDegrees2,
        0L);
  }

  public HalfIconRectangleCommand(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      float smoothness,
      String fontName,
      String icon,
      float iconSize,
      int iconColor,
      float spacingX,
      float spacingY,
      float paddingX,
      float paddingY,
      float jitterX,
      float jitterY,
      float rotationMaxDegrees,
      long seed) {
    HalfIconRectangleRenderer.ensureInitialized();
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.radiusTopLeft = radiusTopLeft;
    this.radiusTopRight = radiusTopRight;
    this.radiusBottomRight = radiusBottomRight;
    this.radiusBottomLeft = radiusBottomLeft;
    this.colorTopLeft = colorTopLeft;
    this.colorTopRight = colorTopRight;
    this.colorBottomRight = colorBottomRight;
    this.colorBottomLeft = colorBottomLeft;
    this.smoothness = smoothness;
    this.fontName = fontName;
    this.icon = icon;
    this.iconSize = iconSize;
    this.iconColor = iconColor;
    this.spacingX = spacingX;
    this.spacingY = spacingY;
    this.paddingX = paddingX;
    this.paddingY = paddingY;
    this.jitterX = jitterX;
    this.jitterY = jitterY;
    this.rotationMaxDegrees = rotationMaxDegrees;
    this.seed = seed;
  }

  public boolean backgroundVisible() {
    HalfIconRectangleRenderer.ensureInitialized();
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        return true;
      }
    }
    return false;
  }

  public boolean iconsVisible() {
    HalfIconRectangleRenderer.ensureInitialized();
    if (this.icon != null) {
      if (!this.icon.isEmpty()) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    HalfIconRectangleRenderer.getHalfIconRectangleRenderer().draw(drawContext, this);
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

  public int colorTopLeft() {
    return this.colorTopLeft;
  }

  public int colorTopRight() {
    return this.colorTopRight;
  }

  public int colorBottomRight() {
    return this.colorBottomRight;
  }

  public int colorBottomLeft() {
    return this.colorBottomLeft;
  }

  public float smoothness() {
    return this.smoothness;
  }

  public String fontName() {
    return this.fontName;
  }

  public String icon() {
    return this.icon;
  }

  public float iconSize() {
    return this.iconSize;
  }

  public int iconColor() {
    return this.iconColor;
  }

  public float spacingX() {
    return this.spacingX;
  }

  public float spacingY() {
    return this.spacingY;
  }

  public float paddingX() {
    return this.paddingX;
  }

  public float paddingY() {
    return this.paddingY;
  }

  public float jitterX() {
    return this.jitterX;
  }

  public float jitterY() {
    return this.jitterY;
  }

  public float rotationMaxDegrees() {
    return this.rotationMaxDegrees;
  }

  public long seed() {
    return this.seed;
  }
}
