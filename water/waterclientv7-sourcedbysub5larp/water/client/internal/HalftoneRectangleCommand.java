package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record HalftoneRectangleCommand(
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
    int dotColor,
    float dotSize,
    float dotSpacing) {
  public HalftoneRectangleCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int colorTopLeft2,
      int dotColor2,
      float dotSize2,
      float dotSpacing2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.0F,
        dotColor2,
        dotSize2,
        dotSpacing2);
  }

  public HalftoneRectangleCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      int colorTopLeft2,
      int dotColor2,
      float dotSize2,
      float dotSpacing2) {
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
        0.0F,
        dotColor2,
        dotSize2,
        dotSpacing2);
  }

  public HalftoneRectangleCommand(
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
      int dotColor,
      float dotSize,
      float dotSpacing) {
    HalftoneRectangleRenderer.ensureInitialized();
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
    this.dotColor = dotColor;
    this.dotSize = dotSize;
    this.dotSpacing = dotSpacing;
  }

  public boolean visible() {
    HalftoneRectangleRenderer.ensureInitialized();
    int intValue = this.colorTopLeft | this.colorTopRight;
    intValue |= this.colorBottomRight;
    intValue |= this.colorBottomLeft;
    int intValue2 = intValue | this.dotColor;
    if (this.width > 0.0F) {
      if (this.height > 0.0F && intValue2 >>> 24 != 0) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    HalftoneRectangleRenderer.getHalftoneRectangleRenderer().draw(drawContext, this);
  }

  public HalftoneRectangleCommand withSmoothness(float smoothness2) {
    HalftoneRectangleRenderer.ensureInitialized();
    HalftoneRectangleCommand halftoneRectangleCommand =
        new HalftoneRectangleCommand(
            this.x,
            this.y,
            this.width,
            this.height,
            this.radiusTopLeft,
            this.radiusTopRight,
            this.radiusBottomRight,
            this.radiusBottomLeft,
            this.colorTopLeft,
            this.colorTopRight,
            this.colorBottomRight,
            this.colorBottomLeft,
            smoothness2,
            this.dotColor,
            this.dotSize,
            this.dotSpacing);
    FeatureModule.ensureInitialized();
    return halftoneRectangleCommand;
  }

  public HalftoneRectangleCommand withColor(int colorTopLeft2) {
    return new HalftoneRectangleCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        this.smoothness,
        this.dotColor,
        this.dotSize,
        this.dotSpacing);
  }

  public HalftoneRectangleCommand withDots(int dotColor2, float dotSize2, float dotSpacing2) {
    return new HalftoneRectangleCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        this.smoothness,
        dotColor2,
        dotSize2,
        dotSpacing2);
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

  public int dotColor() {
    return this.dotColor;
  }

  public float dotSize() {
    return this.dotSize;
  }

  public float dotSpacing() {
    return this.dotSpacing;
  }
}
