package water.client.internal;

import water.client.module.FeatureModule;

public record ShimmerCommand(
    float x,
    float y,
    float width,
    float height,
    float progress,
    float halfWidth,
    float intensity,
    int color) {
  public ShimmerCommand(
      float x,
      float y,
      float width,
      float height,
      float progress,
      float halfWidth,
      float intensity,
      int color) {
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.progress = progress;
    ShimmerRenderer.ensureInitialized();
    this.halfWidth = halfWidth;
    this.intensity = intensity;
    this.color = color;
    FeatureModule.ensureInitialized();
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

  public float progress() {
    return this.progress;
  }

  public float halfWidth() {
    return this.halfWidth;
  }

  public float intensity() {
    return this.intensity;
  }

  public int color() {
    return this.color;
  }
}
