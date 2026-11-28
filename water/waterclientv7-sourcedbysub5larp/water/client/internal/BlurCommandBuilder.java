package water.client.internal;

public class BlurCommandBuilder {
  private float x;
  private float y;
  private float width;
  private float height;
  private float radiusTopLeft;
  private float radiusTopRight;
  private float radiusBottomRight;
  private float radiusBottomLeft;
  private float smoothness;
  private float blurRadius;
  private int colorTopLeft;
  private int colorTopRight;
  private int colorBottomRight;
  private int colorBottomLeft;

  public BlurCommandBuilder() {
    this.smoothness = 0.5F;
    this.blurRadius = 10.0F;
    this.colorTopLeft = -1;
    this.colorTopRight = -1;
    this.colorBottomRight = -1;
    this.colorBottomLeft = -1;
  }

  public BlurCommandBuilder computeBlurCommandBuilder(float x2, float y2) {
    this.x = x2;
    this.y = y2;
    return this;
  }

  public BlurCommandBuilder computeBlurCommandBuilderWithAmountAmount(float width2, float height2) {
    this.width = width2;
    this.height = height2;
    return this;
  }

  public BlurCommandBuilder computeBlurCommandBuilder(float radiusTopLeft2) {
    this.radiusTopLeft = radiusTopLeft2;
    this.radiusTopRight = radiusTopLeft2;
    this.radiusBottomRight = radiusTopLeft2;
    this.radiusBottomLeft = radiusTopLeft2;
    return this;
  }

  public BlurCommandBuilder computeBlurCommandBuilder(
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2) {
    this.radiusTopLeft = radiusTopLeft2;
    this.radiusTopRight = radiusTopRight2;
    this.radiusBottomRight = radiusBottomRight2;
    this.radiusBottomLeft = radiusBottomLeft2;
    return this;
  }

  public BlurCommandBuilder setSmoothness(float smoothness2) {
    this.smoothness = smoothness2;
    return this;
  }

  public BlurCommandBuilder setBlurRadius(float blurRadius2) {
    this.blurRadius = blurRadius2;
    return this;
  }

  public BlurCommandBuilder computeBlurCommandBuilder(int colorTopLeft2) {
    this.colorTopLeft = colorTopLeft2;
    this.colorTopRight = colorTopLeft2;
    this.colorBottomRight = colorTopLeft2;
    this.colorBottomLeft = colorTopLeft2;
    return this;
  }

  public BlurCommand getBlurCommand() {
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
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft);
  }
}
