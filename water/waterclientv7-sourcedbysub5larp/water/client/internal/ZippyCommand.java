package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record ZippyCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    int color,
    float smoothness,
    float timeOffset) {
  public ZippyCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int color2) {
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
        0.0F,
        0.0F);
  }

  public ZippyCommand(
      float x2, float y2, float width2, float height2, float radiusTopLeft2, int color2) {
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
        0.0F,
        0.0F);
  }

  public ZippyCommand(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int color,
      float smoothness,
      float timeOffset) {
    ZippyRenderer.ensureInitialized();
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.radiusTopLeft = radiusTopLeft;
    this.radiusTopRight = radiusTopRight;
    this.radiusBottomRight = radiusBottomRight;
    this.radiusBottomLeft = radiusBottomLeft;
    this.color = color;
    this.smoothness = smoothness;
    this.timeOffset = timeOffset;
  }

  public boolean visible() {
    ZippyRenderer.ensureInitialized();
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        if (this.color >>> 24 != 0) {
          return true;
        }
      }
    }
    return false;
  }

  public ZippyCommand withTimeOffset(float timeOffset2) {
    return new ZippyCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        this.smoothness,
        timeOffset2);
  }

  public void render(DrawContext drawContext) {
    ZippyRenderer.getZippyRenderer().draw(drawContext, this);
  }

  public ZippyCommand withSmoothness(float smoothness2) {
    return new ZippyCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.color,
        smoothness2,
        this.timeOffset);
  }

  public ZippyCommand withColor(int color2) {
    return new ZippyCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        color2,
        this.smoothness,
        this.timeOffset);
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

  public float smoothness() {
    return this.smoothness;
  }

  public float timeOffset() {
    return this.timeOffset;
  }
}
