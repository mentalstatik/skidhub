package water.client.internal;

import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import water.client.module.FeatureModule;

public final class CapeVertices {
  public static void applyCapeVertices(
      VertexConsumer vertexConsumer,
      Matrix4f matrix,
      float x,
      float y,
      float z,
      float u,
      float v,
      int uv,
      int uv2,
      float x2,
      float y2,
      float z2,
      float floatValue) {
    CapeMath.ensureInitialized();
    vertexConsumer
        .vertex(matrix, x, y, z)
        .color(255, 255, 255, (int) (floatValue * 255.0F))
        .texture(u, v)
        .overlay(uv)
        .light(uv2)
        .normal(x2, y2, z2);
    FeatureModule.ensureInitialized();
  }
}
