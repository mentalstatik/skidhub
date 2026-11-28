package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record ArcDividerCommand(
    float x, float y, float halfWidth, float lift, float thickness, float feather, int color) {
  public ArcDividerCommand(
      float x, float y, float halfWidth, float lift, float thickness, float feather, int color) {
    this.x = x;
    this.y = y;
    this.halfWidth = halfWidth;
    ArcDividerRenderer.ensureInitialized();
    this.lift = lift;
    this.thickness = thickness;
    this.feather = feather;
    this.color = color;
    FeatureModule.ensureInitialized();
  }

  public boolean visible() {
    ArcDividerRenderer.ensureInitialized();
    if (this.halfWidth > 0.0F) {
      if (this.color >>> 24 != 0) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    ArcDividerRenderer.getArcDividerRenderer().submit(drawContext, this);
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float halfWidth() {
    return this.halfWidth;
  }

  public float lift() {
    return this.lift;
  }

  public float thickness() {
    return this.thickness;
  }

  public float feather() {
    return this.feather;
  }

  public int color() {
    return this.color;
  }
}
