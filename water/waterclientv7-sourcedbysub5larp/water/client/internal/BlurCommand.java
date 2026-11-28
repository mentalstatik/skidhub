package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record BlurCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    float smoothness,
    float blurRadius,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft) {
  public BlurCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      float smoothness2,
      float blurRadius2,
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
        smoothness2,
        blurRadius2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2);
  }

  public BlurCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float smoothness2,
      float blurRadius2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        smoothness2,
        blurRadius2,
        -1);
  }

  public int color() {
    return this.colorTopLeft;
  }

  public boolean visible() {
    BatchedBlurRenderer.ensureInitialized();
    int intValue = this.colorTopLeft | this.colorTopRight;
    intValue |= this.colorBottomRight;
    int intValue2 = intValue | this.colorBottomLeft;
    if (this.width > 0.0F) {
      if (this.height > 0.0F && intValue2 >>> 24 != 0) {
        if (this.blurRadius > 0.0F) {
          return true;
        }
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    BatchedBlurRenderer.getBatchedBlurRenderer().draw(drawContext, this);
  }

  public BlurCommand withColor(int colorTopLeft2) {
    return this.withColors(colorTopLeft2, colorTopLeft2, colorTopLeft2, colorTopLeft2);
  }

  public BlurCommand withColors(
      int colorTopLeft2, int colorTopRight2, int colorBottomRight2, int colorBottomLeft2) {
    return new BlurCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.smoothness,
        this.blurRadius,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2);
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

  public float smoothness() {
    return this.smoothness;
  }

  public float blurRadius() {
    return this.blurRadius;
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
}
