package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record LineCommand(
    float x1,
    float y1,
    float x2,
    float y2,
    float thickness,
    int color,
    float feather,
    float smoothness,
    float fadeStart,
    float fadeEnd) {
  public LineCommand(
      float x12,
      float y12,
      float x22,
      float y22,
      float thickness2,
      int color2,
      float feather2,
      float smoothness2) {
    this(x12, y12, x22, y22, thickness2, color2, feather2, smoothness2, 0.0F, 0.0F);
  }

  public LineCommand(float x12, float y12, float x22, float y22, float thickness2, int color2) {
    this(x12, y12, x22, y22, thickness2, color2, 0.5F, 0.5F, 0.0F, 0.0F);
  }

  public LineCommand(
      float x1,
      float y1,
      float x2,
      float y2,
      float thickness,
      int color,
      float feather,
      float smoothness,
      float fadeStart,
      float fadeEnd) {
    this.x1 = x1;
    this.y1 = y1;
    this.x2 = x2;
    this.y2 = y2;
    this.thickness = thickness;
    this.color = color;
    this.feather = feather;
    this.smoothness = smoothness;
    LineRenderer.ensureInitialized();
    this.fadeStart = fadeStart;
    this.fadeEnd = fadeEnd;
    FeatureModule.ensureInitialized();
  }

  public float length() {
    float floatValue = this.x2 - this.x1;
    float floatValue2 = this.y2 - this.y1;
    return (float) Math.sqrt(floatValue * floatValue + floatValue2 * floatValue2);
  }

  public boolean visible() {
    LineRenderer.ensureInitialized();
    if (this.thickness > 0.0F) {
      if (this.color >>> 24 != 0) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    LineRenderer.getLineRenderer().submit(drawContext, this);
  }

  public float x1() {
    return this.x1;
  }

  public float y1() {
    return this.y1;
  }

  public float x2() {
    return this.x2;
  }

  public float y2() {
    return this.y2;
  }

  public float thickness() {
    return this.thickness;
  }

  public int color() {
    return this.color;
  }

  public float feather() {
    return this.feather;
  }

  public float smoothness() {
    return this.smoothness;
  }

  public float fadeStart() {
    return this.fadeStart;
  }

  public float fadeEnd() {
    return this.fadeEnd;
  }
}
