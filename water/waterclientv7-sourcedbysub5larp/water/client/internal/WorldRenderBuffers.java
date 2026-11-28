package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class WorldRenderBuffers implements AutoCloseable {
  private final Camera camera;
  private final MatrixStack matrixStack;
  private final Matrix4f mat;
  private final Matrix4f matMatrix4F;
  private final Matrix4f primaryMat;
  private final BufferAllocator bufferAllocator;
  private final Immediate bufferSource;
  private final float tickDelta;
  private boolean enabled;

  private WorldRenderBuffers(
      Camera camera2,
      MatrixStack matrixStack2,
      Matrix4f mat2,
      Matrix4f mat3,
      Matrix4f mat4,
      BufferAllocator bufferAllocator2,
      Immediate bufferSource2,
      float tickDelta2) {
    this.camera = camera2;
    this.matrixStack = matrixStack2;
    this.mat = mat2;
    this.matMatrix4F = mat3;
    this.primaryMat = mat4;
    this.bufferAllocator = bufferAllocator2;
    this.bufferSource = bufferSource2;
    this.tickDelta = tickDelta2;
  }

  public static WorldRenderBuffers getTickProgress(
      MinecraftClient minecraftClient,
      RenderTickCounter renderTickCounter,
      Camera camera2,
      Matrix4f mat2,
      Matrix4f mat3) {
    Objects.requireNonNull(minecraftClient, "client");
    Objects.requireNonNull(renderTickCounter, "tickCounter");
    Objects.requireNonNull(camera2, "camera");
    Objects.requireNonNull(mat2, "positionMatrix");
    Objects.requireNonNull(mat3, "projectionMatrix");
    MatrixStack matrixStack2 = new MatrixStack();
    Matrix4f mat4 = new Matrix4f(mat2);
    Matrix4f mat5 = new Matrix4f(mat4);
    matrixStack2.multiplyPositionMatrix(new Matrix4f(mat4));
    BufferAllocator buffer = new BufferAllocator(262144);
    Immediate bufferSource2 = VertexConsumerProvider.immediate(buffer);
    float tickProgress = renderTickCounter.getTickProgress(false);
    WorldRenderBuffers worldRenderBuffers =
        new WorldRenderBuffers(
            camera2,
            matrixStack2,
            mat4,
            mat5,
            new Matrix4f(mat3),
            buffer,
            bufferSource2,
            tickProgress);
    FeatureModule.ensureInitialized();
    return worldRenderBuffers;
  }

  public Camera camera() {
    return this.camera;
  }

  public MatrixStack matrixStack() {
    return this.matrixStack;
  }

  public Matrix4f positionMatrix() {
    return new Matrix4f(this.mat);
  }

  public Matrix4f worldMatrix() {
    return new Matrix4f(this.matMatrix4F);
  }

  public Matrix4f projectionMatrix() {
    return new Matrix4f(this.primaryMat);
  }

  public float tickDelta() {
    return this.tickDelta;
  }

  public Immediate bufferSource() {
    if (this.enabled) {
      throw new IllegalStateException(
          "Cannot access buffers after the world renderer has been closed.");
    } else {
      return this.bufferSource;
    }
  }

  public VertexConsumer getBuffer(RenderLayer layer) {
    Objects.requireNonNull(layer, "layer");
    if (this.enabled) {
      throw new IllegalStateException(
          "Cannot request buffers after the world renderer has been closed.");
    } else {
      return this.bufferSource.getBuffer(layer);
    }
  }

  public void drawQuad(
      Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, Vec3d vec3d4, int intValue, boolean flag) {
    Objects.requireNonNull(vec3d, "v0");
    Objects.requireNonNull(vec3d2, "v1");
    Objects.requireNonNull(vec3d3, "v2");
    Objects.requireNonNull(vec3d4, "v3");
    RenderLayer layer =
        flag ? WorldPipelines.getRENDER_LAYER() : WorldPipelines.getRENDER_LAYERRenderLayer();
    WorldGeometry worldGeometry =
        new WorldGeometry(this, this.matrixStack.peek(), this.getBuffer(layer));
    worldGeometry.applyWorldGeometry(vec3d, vec3d2, vec3d3, vec3d4, intValue);
  }

  public void drawCube(Vec3d vec3d, Vec3d vec3d2, int intValue, boolean flag) {
    Objects.requireNonNull(vec3d, "min");
    Objects.requireNonNull(vec3d2, "max");
    RenderLayer layer =
        flag ? WorldPipelines.getRENDER_LAYER() : WorldPipelines.getPrimaryRENDER_LAYER();
    WorldGeometry worldGeometry =
        new WorldGeometry(this, this.matrixStack.peek(), this.getBuffer(layer));
    worldGeometry.applyWorldGeometry(vec3d, vec3d2, intValue);
  }

  public void drawLine(Vec3d vec, Vec3d vec3d, double doubleValue, int intValue, boolean flag) {
    Objects.requireNonNull(vec, "start");
    Objects.requireNonNull(vec3d, "end");
    if (!Double.isFinite(doubleValue)) {
      throw new IllegalArgumentException("Line width must be finite.");
    }
    if (doubleValue < 0.0) {
      throw new IllegalArgumentException("Line width cannot be negative.");
    }
    RenderLayer layer =
        flag ? WorldPipelines.LINES(doubleValue) : WorldPipelines.LINES_NO_DEPTH(doubleValue);
    WorldGeometry worldGeometry =
        new WorldGeometry(this, this.matrixStack.peek(), this.getBuffer(layer));
    worldGeometry.applyWorldGeometryWithVec3DVec3DCount(vec, vec3d, intValue);
  }

  public void drawTexturedQuad(
      Vec3d vec3d,
      Vec3d vec3d2,
      Vec3d vec3d3,
      Vec3d vec3d4,
      float u,
      float v,
      float u2,
      float v2,
      float u3,
      float v3,
      float u4,
      float v4,
      int intValue) {
    Objects.requireNonNull(vec3d, "v0");
    Objects.requireNonNull(vec3d2, "v1");
    Objects.requireNonNull(vec3d3, "v2");
    Objects.requireNonNull(vec3d4, "v3");
    RenderLayer secondaryRENDER_LAYER = WorldPipelines.getSecondaryRENDER_LAYER();
    WorldGeometry worldGeometry =
        new WorldGeometry(this, this.matrixStack.peek(), this.getBuffer(secondaryRENDER_LAYER));
    worldGeometry.applyWorldGeometry(
        vec3d, vec3d2, vec3d3, vec3d4, u, v, u2, v2, u3, v3, u4, v4, intValue);
  }

  public void flush() {
    if (!this.enabled) {
      this.bufferSource.draw();
    }
  }

  @Override
  public void close() {
    if (!this.enabled) {
      this.enabled = true;
      try {
        this.bufferAllocator.close();
      } catch (Exception failure) {
        throw new IllegalStateException("Failed to release world renderer buffers.", failure);
      }
    }
  }
}
