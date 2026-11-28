package water.client.internal;

import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public final class WorldRenderEvent extends Event {
  private final MatrixStack matrixStack;
  private final float amount;
  private final Camera camera;
  private final Matrix4f matrix4F;
  private final Matrix4f primaryMatrix4F;

  public WorldRenderEvent(
      MatrixStack matrixStack2,
      float amount2,
      Camera camera2,
      Matrix4f matrix4F2,
      Matrix4f primaryMatrix4F2) {
    this.matrixStack = matrixStack2;
    this.amount = amount2;
    this.camera = camera2;
    this.matrix4F = matrix4F2;
    this.primaryMatrix4F = primaryMatrix4F2;
  }

  public MatrixStack getMatrixStack() {
    return this.matrixStack;
  }

  public Camera getCamera() {
    return this.camera;
  }

  public Matrix4f getPrimaryMatrix4F() {
    return this.primaryMatrix4F;
  }

  public float getAmount() {
    return this.amount;
  }

  public Matrix4f getMatrix4F() {
    return this.matrix4F;
  }
}
