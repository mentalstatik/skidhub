package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record OutlineCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    float thickness,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft,
    float smoothness,
    float scissorX,
    float scissorY,
    float scissorWidth,
    float scissorHeight,
    float scissorRadiusTopLeft,
    float scissorRadiusTopRight,
    float scissorRadiusBottomRight,
    float scissorRadiusBottomLeft,
    float scissorCos,
    float scissorSin) {
  public OutlineCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      float thickness2,
      int colorTopLeft2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        thickness2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.5F);
  }

  public OutlineCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float thickness2,
      int colorTopLeft2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        thickness2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.5F);
  }

  public OutlineCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      float thickness2,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2,
      float smoothness2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        thickness2,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        smoothness2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        1.0F,
        0.0F);
  }

  public OutlineCommand(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      float thickness,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      float smoothness,
      float scissorX,
      float scissorY,
      float scissorWidth,
      float scissorHeight,
      float scissorRadiusTopLeft,
      float scissorRadiusTopRight,
      float scissorRadiusBottomRight,
      float scissorRadiusBottomLeft,
      float scissorCos,
      float scissorSin) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.radiusTopLeft = radiusTopLeft;
    this.radiusTopRight = radiusTopRight;
    this.radiusBottomRight = radiusBottomRight;
    this.radiusBottomLeft = radiusBottomLeft;
    this.thickness = thickness;
    this.colorTopLeft = colorTopLeft;
    this.colorTopRight = colorTopRight;
    this.colorBottomRight = colorBottomRight;
    this.colorBottomLeft = colorBottomLeft;
    this.smoothness = smoothness;
    this.scissorX = scissorX;
    OutlineRenderer.ensureInitialized();
    this.scissorY = scissorY;
    this.scissorWidth = scissorWidth;
    this.scissorHeight = scissorHeight;
    this.scissorRadiusTopLeft = scissorRadiusTopLeft;
    this.scissorRadiusTopRight = scissorRadiusTopRight;
    this.scissorRadiusBottomRight = scissorRadiusBottomRight;
    this.scissorRadiusBottomLeft = scissorRadiusBottomLeft;
    this.scissorCos = scissorCos;
    this.scissorSin = scissorSin;
  }

  public boolean visible() {
    OutlineRenderer.ensureInitialized();
    int intValue = this.colorTopLeft | this.colorTopRight;
    intValue |= this.colorBottomRight;
    int intValue2 = intValue | this.colorBottomLeft;
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        if (this.thickness > 0.0F && intValue2 >>> 24 != 0) {
          return true;
        }
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    OutlineRenderer.getOutlineRenderer().draw(drawContext, this);
  }

  public OutlineCommand withSmoothness(float smoothness2) {
    return new OutlineCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.thickness,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        smoothness2);
  }

  public OutlineCommand withColor(int colorTopLeft2) {
    return new OutlineCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.thickness,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        this.smoothness);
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

  public float scissorX() {
    return this.scissorX;
  }

  public float scissorY() {
    return this.scissorY;
  }

  public float scissorWidth() {
    return this.scissorWidth;
  }

  public float scissorHeight() {
    return this.scissorHeight;
  }

  public float scissorRadiusTopLeft() {
    return this.scissorRadiusTopLeft;
  }

  public float scissorRadiusTopRight() {
    return this.scissorRadiusTopRight;
  }

  public float scissorRadiusBottomRight() {
    return this.scissorRadiusBottomRight;
  }

  public float scissorRadiusBottomLeft() {
    return this.scissorRadiusBottomLeft;
  }

  public float scissorCos() {
    return this.scissorCos;
  }

  public float scissorSin() {
    return this.scissorSin;
  }
}
