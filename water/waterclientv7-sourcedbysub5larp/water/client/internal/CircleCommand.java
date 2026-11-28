package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record CircleCommand(
    float x, float y, float radius, float thickness, float smoothness, int color) {
  public CircleCommand(float x2, float y2, float radius2, int color2) {
    this(x2, y2, radius2, 0.0F, 0.5F, color2);
  }

  public CircleCommand(
      float x, float y, float radius, float thickness, float smoothness, int color) {
    CircleRenderer.ensureInitialized();
    this.x = x;
    this.y = y;
    this.radius = radius;
    this.thickness = thickness;
    this.smoothness = smoothness;
    this.color = color;
    FeatureModule.ensureInitialized();
  }

  public boolean visible() {
    CircleRenderer.ensureInitialized();
    if (this.radius > 0.0F) {
      if (this.color >>> 24 != 0) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    CircleRenderer.getCircleRenderer().draw(drawContext, this);
  }

  public CircleCommand withThickness(float thickness2) {
    return new CircleCommand(this.x, this.y, this.radius, thickness2, this.smoothness, this.color);
  }

  public CircleCommand withSmoothness(float smoothness2) {
    return new CircleCommand(this.x, this.y, this.radius, this.thickness, smoothness2, this.color);
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float radius() {
    return this.radius;
  }

  public float thickness() {
    return this.thickness;
  }

  public float smoothness() {
    return this.smoothness;
  }

  public int color() {
    return this.color;
  }
}
