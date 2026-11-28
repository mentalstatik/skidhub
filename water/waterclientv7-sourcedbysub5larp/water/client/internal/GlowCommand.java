package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public record GlowCommand(
    float x,
    float y,
    float width,
    float height,
    float[] radii,
    int color,
    float intensity,
    float radius,
    float alpha,
    int secondColor,
    float colorOffset,
    float[] spans,
    int spanCount,
    boolean leftAligned,
    boolean bottomAnchored,
    int splitIndex) {
  public GlowCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float[] radii2,
      int color2,
      float intensity2,
      float radius2,
      float alpha2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radii2,
        color2,
        intensity2,
        radius2,
        alpha2,
        color2,
        0.0F,
        null,
        0,
        false,
        false,
        0);
  }

  public GlowCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float[] radii2,
      int color2,
      float intensity2,
      float radius2,
      float alpha2,
      int splitIndex2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radii2,
        color2,
        intensity2,
        radius2,
        alpha2,
        color2,
        0.0F,
        null,
        0,
        false,
        false,
        splitIndex2);
  }

  public GlowCommand withSecondColor(int secondColor2, float colorOffset2) {
    return new GlowCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radii,
        this.color,
        this.intensity,
        this.radius,
        this.alpha,
        secondColor2,
        colorOffset2,
        this.spans,
        this.spanCount,
        this.leftAligned,
        this.bottomAnchored,
        this.splitIndex);
  }

  public GlowCommand withSpans(float[] spans2, int spanCount2) {
    return new GlowCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radii,
        this.color,
        this.intensity,
        this.radius,
        this.alpha,
        this.secondColor,
        this.colorOffset,
        spans2,
        spanCount2,
        this.leftAligned,
        this.bottomAnchored,
        this.splitIndex);
  }

  public GlowCommand withAlignment(boolean leftAligned2, boolean bottomAnchored2) {
    return new GlowCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radii,
        this.color,
        this.intensity,
        this.radius,
        this.alpha,
        this.secondColor,
        this.colorOffset,
        this.spans,
        this.spanCount,
        leftAligned2,
        bottomAnchored2,
        this.splitIndex);
  }

  public GlowCommand withSplitIndex(int splitIndex2) {
    return new GlowCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radii,
        this.color,
        this.intensity,
        this.radius,
        this.alpha,
        this.secondColor,
        this.colorOffset,
        this.spans,
        this.spanCount,
        this.leftAligned,
        this.bottomAnchored,
        splitIndex2);
  }

  public GlowCommand withBoxesMode() {
    return this;
  }

  public GlowCommand withPalette(Object value, float floatValue, int intValue, boolean flag) {
    return this;
  }

  public float effectivePad() {
    return this.radius + 4.0F;
  }

  public boolean visible() {
    GlowRenderer.ensureInitialized();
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
    GlowRenderer.getGlowRenderer().draw(drawContext, this);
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

  public float[] radii() {
    return this.radii;
  }

  public int color() {
    return this.color;
  }

  public float intensity() {
    return this.intensity;
  }

  public float radius() {
    return this.radius;
  }

  public float alpha() {
    return this.alpha;
  }

  public int secondColor() {
    return this.secondColor;
  }

  public float colorOffset() {
    return this.colorOffset;
  }

  public float[] spans() {
    return this.spans;
  }

  public int spanCount() {
    return this.spanCount;
  }

  public boolean leftAligned() {
    return this.leftAligned;
  }

  public boolean bottomAnchored() {
    return this.bottomAnchored;
  }

  public int splitIndex() {
    return this.splitIndex;
  }
}
