package water.client.internal;

public record EffectIconCommand(
    float x, float y, float size, float u1, float v1, float u2, float v2, int color) {
  public EffectIconCommand(
      float x, float y, float size, float u1, float v1, float u2, float v2, int color) {
    this.x = x;
    this.y = y;
    EffectIconRenderer.ensureInitialized();
    this.size = size;
    this.u1 = u1;
    this.v1 = v1;
    this.u2 = u2;
    this.v2 = v2;
    this.color = color;
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float size() {
    return this.size;
  }

  public float u1() {
    return this.u1;
  }

  public float v1() {
    return this.v1;
  }

  public float u2() {
    return this.u2;
  }

  public float v2() {
    return this.v2;
  }

  public int color() {
    return this.color;
  }
}
