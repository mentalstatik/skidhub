package water.client.internal;

import net.minecraft.client.render.VertexConsumer;
import water.client.module.features.CustomGlintModule;

public final class ColorVertexConsumer implements VertexConsumer {
  private final VertexConsumer vertexConsumer;

  public ColorVertexConsumer(VertexConsumer vertexConsumer2) {
    this.vertexConsumer = vertexConsumer2;
  }

  @Override
  public VertexConsumer vertex(float x, float y, float z) {
    this.vertexConsumer.vertex(x, y, z);
    return this;
  }

  @Override
  public VertexConsumer color(int intValue, int intValue2, int intValue3, int alpha) {
    int enabledForItemColorSetting = CustomGlintModule.isEnabledForItemColorSetting();
    this.vertexConsumer.color(
        enabledForItemColorSetting >> 16 & 0xFF,
        enabledForItemColorSetting >> 8 & 0xFF,
        enabledForItemColorSetting & 0xFF,
        alpha);
    return this;
  }

  @Override
  public VertexConsumer color(int intValue) {
    int enabledForItemColorSetting = CustomGlintModule.isEnabledForItemColorSetting();
    this.vertexConsumer.color(intValue & 0xFF000000 | enabledForItemColorSetting & 16777215);
    return this;
  }

  @Override
  public VertexConsumer texture(float u, float v) {
    this.vertexConsumer.texture(u, v);
    return this;
  }

  @Override
  public VertexConsumer overlay(int u, int v) {
    this.vertexConsumer.overlay(u, v);
    return this;
  }

  @Override
  public VertexConsumer light(int u, int v) {
    this.vertexConsumer.light(u, v);
    return this;
  }

  @Override
  public VertexConsumer normal(float x, float y, float z) {
    this.vertexConsumer.normal(x, y, z);
    return this;
  }

  @Override
  public VertexConsumer lineWidth(float width) {
    this.vertexConsumer.lineWidth(width);
    return this;
  }

  @Override
  public void vertex(
      float x,
      float y,
      float z,
      int intValue,
      float u,
      float v,
      int overlay2,
      int light2,
      float normalX,
      float normalY,
      float normalZ) {
    int enabledForItemColorSetting = CustomGlintModule.isEnabledForItemColorSetting();
    this.vertexConsumer.vertex(
        x,
        y,
        z,
        intValue & 0xFF000000 | enabledForItemColorSetting & 16777215,
        u,
        v,
        overlay2,
        light2,
        normalX,
        normalY,
        normalZ);
  }
}
