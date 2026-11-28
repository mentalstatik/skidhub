package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record ColorPickerCommand(
    float x,
    float y,
    float w,
    float h,
    int mode,
    float radius,
    float smoothness,
    float alpha,
    int solidColor,
    float checkerPx) {
  public ColorPickerCommand(
      float x,
      float y,
      float w,
      float h,
      int mode,
      float radius,
      float smoothness,
      float alpha,
      int solidColor,
      float checkerPx) {
    this.x = x;
    this.y = y;
    this.w = w;
    this.h = h;
    this.mode = mode;
    this.radius = radius;
    this.smoothness = smoothness;
    ColorPickerRenderer.ensureInitialized();
    this.alpha = alpha;
    this.solidColor = solidColor;
    this.checkerPx = checkerPx;
    FeatureModule.ensureInitialized();
  }

  public boolean visible() {
    ColorPickerRenderer.ensureInitialized();
    if (this.w > 0.0F) {
      if (this.h > 0.0F) {
        if (this.alpha > 0.0F) {
          return true;
        }
      }
    }
    return false;
  }

  public static ColorPickerCommand alpha(
      float x2, float y2, float w2, float h2, int solidColor2, float alpha2) {
    return new ColorPickerCommand(
        x2, y2, w2, h2, 1, h2 * 0.25F, 0.75F, alpha2, solidColor2, h2 * 0.5F);
  }

  public void render(DrawContext drawContext) {
    ColorPickerRenderer.getColorPickerRenderer().draw(drawContext, this);
  }

  public static ColorPickerCommand computeColorPickerCommand(
      float x2, float y2, float w2, float h2, float alpha2) {
    return new ColorPickerCommand(x2, y2, w2, h2, 0, h2 * 0.25F, 0.75F, alpha2, 0, h2);
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float w() {
    return this.w;
  }

  public float h() {
    return this.h;
  }

  public int mode() {
    return this.mode;
  }

  public float radius() {
    return this.radius;
  }

  public float smoothness() {
    return this.smoothness;
  }

  public float alpha() {
    return this.alpha;
  }

  public int solidColor() {
    return this.solidColor;
  }

  public float checkerPx() {
    return this.checkerPx;
  }
}
