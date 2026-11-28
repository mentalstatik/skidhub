package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.wateroffline.OfflineReflection;
import java.awt.Color;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import water.client.module.FeatureModule;

public class StorageRenderer {
  private static final Matrix4f dest = new Matrix4f();
  private static final FrustumIntersection FRUSTUM_INTERSECTION = new FrustumIntersection();
  private static boolean enabled;
  private static double distance;
  private static double primaryDistance;
  private static double secondaryDistance;
  private static final RenderLayer RENDER_LAYER;
  private static final RenderLayer RENDER_LAYERRenderLayer;
  private static final RenderLayer primaryRENDER_LAYER;
  private static Method method;

  public static StorageRenderer.Batch getBatch() {
    return new StorageRenderer.Batch();
  }

  public static StorageRenderer.Batch getBatchForStorageRenderer() {
    return new StorageRenderer.Batch();
  }

  public static StorageRenderer.Batch primaryGetBatch() {
    return new StorageRenderer.Batch();
  }

  public static StorageRenderer.RenderContext computeRenderContext(MatrixStack matrixStack2) {
    return new StorageRenderer.RenderContext(matrixStack2);
  }

  public static void set(Matrix4f right, Matrix4f matrix4f, Vec3d vec3d) {
    if (right != null && matrix4f != null && vec3d != null) {
      matrix4f.mul(right, dest);
      FRUSTUM_INTERSECTION.set(dest);
      distance = vec3d.x;
      primaryDistance = vec3d.y;
      secondaryDistance = vec3d.z;
      enabled = true;
    } else {
      enabled = false;
    }
  }

  public static boolean matchesDistance(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    if (!enabled) {
      return true;
    }
    int intValue =
        FRUSTUM_INTERSECTION.intersectAab(
            (float) (doubleValue - distance),
            (float) (doubleValue2 - primaryDistance),
            (float) (doubleValue3 - secondaryDistance),
            (float) (doubleValue4 - distance),
            (float) (doubleValue5 - primaryDistance),
            (float) (doubleValue6 - secondaryDistance));
    return intValue == -1 || intValue == -2;
  }

  public static Camera getCamera() {
    return MinecraftClient.getInstance().gameRenderer.getCamera();
  }

  public static Vec3d getMethods(Camera camera) {
    if (method == null) {
      for (Method method2 : Camera.class.getMethods()) {
        if (method2.getReturnType() == Vec3d.class && method2.getParameterCount() == 0) {
          method = method2;
          break;
        }
      }
    }
    try {
      return (Vec3d) OfflineReflection.invoke(method, camera, new Object[0]);
    } catch (Exception failure) {
      return MinecraftClient.getInstance().player.getCameraPosVec(1.0F);
    }
  }

  public static void computeRenderContext(
      MatrixStack matrixStack2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      Color color) {
    StorageRenderer.RenderContext renderContext = computeRenderContext(matrixStack2);
    renderContext.addFilledBox(
        doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, color);
    renderContext.getPositionMatrix();
  }

  public static void computeRenderContextWithMatrixStackDistanceDistance(
      MatrixStack matrixStack2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      Color color) {
    StorageRenderer.RenderContext renderContext = computeRenderContext(matrixStack2);
    renderContext.addOutlineBox(
        doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, color);
    renderContext.getPositionMatrix();
  }

  public static void computeRenderContext(
      MatrixStack matrixStack2, Color color, Vec3d vec3d, Vec3d vec3d2) {
    computeRenderContextWithMatrixStackColorVec3D(matrixStack2, color, vec3d, vec3d2);
  }

  public static void computeRenderContextWithMatrixStackColorVec3D(
      MatrixStack matrixStack2, Color color, Vec3d vec3d, Vec3d vec3d2) {
    StorageRenderer.RenderContext renderContext = computeRenderContext(matrixStack2);
    renderContext.addLine(color, vec3d, vec3d2);
    renderContext.getPositionMatrix();
  }

  public static Vec3d normalize(Camera camera) {
    Vec3d vec3d =
        new Vec3d(0.0, 0.0, 1.0)
            .rotateX(-((float) Math.toRadians(camera.getPitch())))
            .rotateY(-((float) Math.toRadians(camera.getYaw())))
            .normalize();
    FeatureModule.ensureInitialized();
    return vec3d;
  }

  public static Vec3d normalizeWithCamera(Camera camera) {
    return new Vec3d(1.0, 0.0, 0.0).rotateY(-((float) Math.toRadians(camera.getYaw()))).normalize();
  }

  public static Vec3d normalize(Vec3d vec3d, Vec3d vec) {
    return vec3d.crossProduct(vec).normalize();
  }

  public static Vec3d computeVec3D(double x, double y, double z) {
    return new Vec3d(x, y, z);
  }

  public static Vec3d computeVec3D(Vec3d vec3d) {
    double z = vec3d.z;
    double y = vec3d.y;
    double x = vec3d.x;
    return computeVec3D(x, y, z);
  }

  public static Vec3d getWindow(
      Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, Vec3d vec3d4, Vec3d vec3d5, double value) {
    MinecraftClient instance = MinecraftClient.getInstance();
    int scaledWidth = instance.getWindow().getScaledWidth();
    int scaledHeight = instance.getWindow().getScaledHeight();
    var cameraEntity =
        WorldToScreen.getCameraEntity(WorldToScreen.matMatrix4F, WorldToScreen.mat, vec3d2);
    if (cameraEntity != null && cameraEntity.getRight()) {
      Vec3d vec3d6 = cameraEntity.getLeft();
      if (vec3d6.x >= 0.0
          && vec3d6.x <= scaledWidth
          && vec3d6.y >= 0.0
          && vec3d6.y <= scaledHeight) {
        return vec3d;
      }
    }
    Vector3f window = WorldToScreen.getWindow(WorldToScreen.matMatrix4F, WorldToScreen.mat, vec3d2);
    if (window == null) {
      return vec3d;
    }
    float y = window.y;
    float x = window.x;
    return normalize(x, y, scaledWidth, scaledHeight, vec3d3, vec3d4, vec3d5).multiply(value);
  }

  private static Vec3d normalize(
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      Vec3d vec3d,
      Vec3d vec3d2,
      Vec3d vec3d3) {
    double doubleValue = floatValue / intValue * 2.0F - 1.0F;
    double doubleValue2 = 1.0F - floatValue2 / intValue2 * 2.0F;
    double doubleValue3 = WorldToScreen.mat.m11() / WorldToScreen.mat.m00();
    double doubleValue4 = 1.0 / WorldToScreen.mat.m11();
    return vec3d
        .add(vec3d2.multiply(doubleValue * doubleValue3 * doubleValue4))
        .add(vec3d3.multiply(doubleValue2 * doubleValue4))
        .normalize();
  }

  static {
    RenderPipeline pipeline =
        RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
            .withLocation(Identifier.of("water", "pipeline/tracers"))
            .withVertexShader(Identifier.of("waterclient", "storage_tracer"))
            .withFragmentShader(Identifier.of("waterclient", "storage_tracer"))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .build();
    RENDER_LAYER =
        RenderLayer.of(
            "water/tracers",
            RenderSetup.builder(RenderPipelines.register(pipeline))
                .expectedBufferSize(1048576)
                .build());
    RenderPipeline pipeline2 =
        RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
            .withLocation(Identifier.of("water", "pipeline/storage_fill"))
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
    RENDER_LAYERRenderLayer =
        RenderLayer.of(
            "water/storage_fill",
            RenderSetup.builder(RenderPipelines.register(pipeline2))
                .expectedBufferSize(1048576)
                .build());
    RenderPipeline pipeline3 =
        RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
            .withLocation(Identifier.of("water", "pipeline/storage_outline"))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .build();
    primaryRENDER_LAYER =
        RenderLayer.of(
            "water/storage_outline",
            RenderSetup.builder(RenderPipelines.register(pipeline3))
                .expectedBufferSize(1048576)
                .build());
  }

  public static void ensureInitialized() {}

  public static final class Batch implements AutoCloseable {
    private final ColoredWorldMesh coloredWorldMesh = new ColoredWorldMesh(false);
    private final ColoredWorldMesh primaryColoredWorldMesh = new ColoredWorldMesh(true);
    private final StorageTracerRenderer storageTracerRenderer = new StorageTracerRenderer();
    private boolean enabled;
    private boolean primaryEnabled;

    public void begin(MatrixStack matrixStack2) {
      StorageRenderer.ensureInitialized();
      if (!this.primaryEnabled) {
        if (this.enabled) {
          this.flush();
        }
        this.coloredWorldMesh.begin(matrixStack2);
        this.primaryColoredWorldMesh.begin(matrixStack2);
        this.storageTracerRenderer.begin(matrixStack2);
        this.enabled = true;
      }
    }

    public void addFilledBox(
        double doubleValue,
        double doubleValue2,
        double doubleValue3,
        double doubleValue4,
        double doubleValue5,
        double doubleValue6,
        Color color) {
      StorageRenderer.ensureInitialized();
      if (this.enabled) {
        this.coloredWorldMesh.box(
            doubleValue,
            doubleValue2,
            doubleValue3,
            doubleValue4,
            doubleValue5,
            doubleValue6,
            color);
      }
    }

    public void addOutlineBox(
        double doubleValue,
        double doubleValue2,
        double doubleValue3,
        double doubleValue4,
        double doubleValue5,
        double doubleValue6,
        Color color) {
      StorageRenderer.ensureInitialized();
      if (this.enabled) {
        this.primaryColoredWorldMesh.box(
            doubleValue,
            doubleValue2,
            doubleValue3,
            doubleValue4,
            doubleValue5,
            doubleValue6,
            color);
      }
    }

    public void addLine(Vec3d vec3d, Vec3d vec3d2, Color color, float floatValue) {
      StorageRenderer.ensureInitialized();
      if (this.enabled) {
        this.primaryColoredWorldMesh.vertex(vec3d.x, vec3d.y, vec3d.z, color);
        this.primaryColoredWorldMesh.vertex(vec3d2.x, vec3d2.y, vec3d2.z, color);
      }
    }

    public void addTracer(
        Vec3d vec3d, Vec3d vec3d2, double y, double y2, Color color, float floatValue) {
      StorageRenderer.ensureInitialized();
      if (this.enabled) {
        this.storageTracerRenderer.addTracer(vec3d, vec3d2, y, y2, color, floatValue);
      }
    }

    public void flush() {
      this.flush(false);
    }

    public void flushWithDepth() {
      this.flush(true);
    }

    public void flushFill() {
      this.flush(false);
    }

    private void flush(boolean flag) {
      StorageRenderer.ensureInitialized();
      if (this.enabled) {
        if (!this.primaryEnabled) {
          try {
            this.coloredWorldMesh.flush(flag);
            this.primaryColoredWorldMesh.flush(flag);
            this.storageTracerRenderer.flush();
          } finally {
            this.enabled = false;
          }
          return;
        }
      }
    }

    @Override
    public void close() {
      StorageRenderer.ensureInitialized();
      if (!this.primaryEnabled) {
        try {
          if (this.enabled) {
            this.flush();
          }
        } finally {
          this.primaryEnabled = true;
          this.coloredWorldMesh.close();
          this.primaryColoredWorldMesh.close();
          this.storageTracerRenderer.close();
        }
      }
    }
  }

  public static final class RenderContext {
    private final StorageRenderer.Batch batch = new StorageRenderer.Batch();
    private final MatrixStack matrixStack;
    private final List<ChunkGlassRenderer.GlassPlane> glassPlanes = new ArrayList<>();
    private boolean enabled;

    private RenderContext(MatrixStack matrixStack2) {
      this.matrixStack = matrixStack2;
      this.batch.begin(matrixStack2);
    }

    public void addFilledBox(
        double doubleValue,
        double doubleValue2,
        double doubleValue3,
        double doubleValue4,
        double doubleValue5,
        double doubleValue6,
        Color color) {
      this.batch.addFilledBox(
          doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, color);
    }

    public void addOutlineBox(
        double doubleValue,
        double doubleValue2,
        double doubleValue3,
        double doubleValue4,
        double doubleValue5,
        double doubleValue6,
        Color color) {
      this.batch.addOutlineBox(
          doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6, color);
    }

    public void addLine(Color color, Vec3d vec3d, Vec3d vec3d2) {
      this.batch.addLine(vec3d, vec3d2, color, 1.0F);
    }

    public void addTracer(Color color, Vec3d vec3d, Vec3d vec3d2, float floatValue) {
      this.addTracer(color, vec3d, vec3d2, vec3d2.y - 0.5, vec3d2.y + 0.5, floatValue);
    }

    public void addTracer(
        Color color, Vec3d vec3d, Vec3d vec3d2, double y, double y2, float floatValue) {
      this.batch.addTracer(vec3d, vec3d2, y, y2, color, floatValue);
    }

    public void getAlpha(
        double x1,
        double y,
        double z1,
        double x2,
        double z2,
        Color tint,
        float intensity,
        double doubleValue) {
      StorageRenderer.ensureInitialized();
      if (tint.getAlpha() > 0 && intensity > 0.0F && x2 > x1 && z2 > z1) {
        this.glassPlanes.add(new ChunkGlassRenderer.GlassPlane(x1, y, z1, x2, z2, tint, intensity));
      }
    }

    public void getPositionMatrix() {
      this.getPositionMatrix(false);
    }

    public void getPositionMatrixForRenderContext() {
      this.getPositionMatrix(true);
    }

    private void getPositionMatrix(boolean flag) {
      StorageRenderer.ensureInitialized();
      if (!this.enabled) {
        try {
          if (!this.glassPlanes.isEmpty()) {
            Matrix4f matrix4f = new Matrix4f(WorldToScreen.mat);
            matrix4f = matrix4f.mul(this.matrixStack.peek().getPositionMatrix());
            ChunkGlassRenderer.draw(matrix4f, this.glassPlanes);
          }
          if (flag) {
            this.batch.flushWithDepth();
          } else {
            this.batch.flush();
          }
        } finally {
          this.enabled = true;
          this.batch.close();
        }
      }
    }
  }
}
