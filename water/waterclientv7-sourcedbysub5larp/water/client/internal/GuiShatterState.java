package water.client.internal;

public record GuiShatterState(
    boolean active,
    float openness,
    float shatterProgress,
    float screenScale,
    long seed,
    float rectX,
    float rectY,
    float rectW,
    float rectH,
    float rectPad,
    float screenW,
    float screenH) {
  public static final GuiShatterState INSTANCE =
      new GuiShatterState(false, 0.0F, 0.0F, 1.0F, 0L, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);

  public boolean active() {
    return this.active;
  }

  public float openness() {
    return this.openness;
  }

  public float shatterProgress() {
    return this.shatterProgress;
  }

  public float screenScale() {
    return this.screenScale;
  }

  public long seed() {
    return this.seed;
  }

  public float rectX() {
    return this.rectX;
  }

  public float rectY() {
    return this.rectY;
  }

  public float rectW() {
    return this.rectW;
  }

  public float rectH() {
    return this.rectH;
  }

  public float rectPad() {
    return this.rectPad;
  }

  public float screenW() {
    return this.screenW;
  }

  public float screenH() {
    return this.screenH;
  }
}
