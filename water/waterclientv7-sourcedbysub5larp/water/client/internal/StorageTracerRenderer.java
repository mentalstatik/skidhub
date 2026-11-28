package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;
import water.client.module.features.FreecamModule;

public final class StorageTracerRenderer implements AutoCloseable {
  private Vec3d vec3D;
  private static final RenderPipeline storageTracerOverlayRenderPipeline =
      RenderPipeline.builder()
          .withLocation(Identifier.of("water", "storage_tracer_overlay"))
          .withVertexShader(Identifier.of("waterclient", "storage_tracer_overlay"))
          .withFragmentShader(Identifier.of("waterclient", "storage_tracer_overlay"))
          .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
          .withUniform("TracerMatrices", UniformType.UNIFORM_BUFFER)
          .withBlend(BlendFunction.TRANSLUCENT)
          .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
          .withDepthWrite(false)
          .withCull(false)
          .build();
  private final BufferAllocator allocator = new BufferAllocator(1048576);
  private BufferBuilder bufferBuilder;
  private Matrix4f mat;
  private int count;
  private int primaryCount;

  public static boolean matchesRenderPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == storageTracerOverlayRenderPipeline;
  }

  public void begin(MatrixStack matrixStack) {
    Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
    this.count = framebuffer.textureWidth;
    this.primaryCount = framebuffer.textureHeight;
    this.mat = new Matrix4f(WorldToScreen.mat).mul(matrixStack.peek().getPositionMatrix());
    Vector3f transform = ProjectionMath.getTransform(this.mat);
    Immediate2D.ensureInitialized();
    this.vec3D = new Vec3d(transform.x, transform.y, transform.z);
    MinecraftClient instance = MinecraftClient.getInstance();
    Camera camera = StorageRenderer.getCamera();
    if (camera != null
        && FreecamModule.INSTANCE != null
        && FreecamModule.INSTANCE.isEnabled()
        && FreecamModule.INSTANCE.isStickToEye()) {
      Vec3d methods = StorageRenderer.getMethods(camera);
      this.vec3D =
          FreecamModule.isEnabled(methods, instance.getRenderTickCounter().getTickProgress(false))
              .subtract(methods);
    }
    this.bufferBuilder =
        new BufferBuilder(this.allocator, DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR);
  }

  public void addLine(Vec3d vec3d, Vec3d vec3d2, Color color, float floatValue) {
    Immediate2D.ensureInitialized();
    if (!(MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen clickGuiScreen
        && clickGuiScreen.captureActive())) {
      if (this.count > 0 && this.primaryCount > 0) {
        Vector4f other =
            this.mat.transform(
                new Vector4f((float) vec3d.x, (float) vec3d.y, (float) vec3d.z, 1.0F));
        Vector4f other2 =
            this.mat.transform(
                new Vector4f((float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z, 1.0F));
        float floatValue2 = other.z + other.w;
        float floatValue3 = other2.z + other2.w;
        if (!(floatValue2 <= 0.0F) || !(floatValue3 <= 0.0F)) {
          if (floatValue2 < 0.0F) {
            other.lerp(other2, floatValue2 / (floatValue2 - floatValue3));
          } else if (floatValue3 < 0.0F) {
            other2.lerp(other, floatValue3 / (floatValue3 - floatValue2));
          }
          if (!(other.w <= 1.0E-5F) && !(other2.w <= 1.0E-5F)) {
            other.div(other.w);
            other2.div(other2.w);
            float floatValue4 = (other2.x - other.x) * this.count * 0.5F;
            float floatValue5 = (other2.y - other.y) * this.primaryCount * 0.5F;
            float floatValue6 = (float) Math.hypot(floatValue4, floatValue5);
            if (!(floatValue6 < 0.001F)) {
              float floatValue7 = -floatValue5 / floatValue6 * 2.0F / this.count;
              float floatValue8 = floatValue4 / floatValue6 * 2.0F / this.primaryCount;
              float floatValue9 = Math.max(0.05F, floatValue * 0.5F);
              int rgb = color.getRGB();
              this.applyStorageTracerRenderer(
                  other,
                  other2,
                  floatValue7,
                  floatValue8,
                  -(floatValue9 + 0.35F),
                  -floatValue9,
                  (rgb & 16777215),
                  rgb);
              this.applyStorageTracerRenderer(
                  other, other2, floatValue7, floatValue8, -floatValue9, floatValue9, rgb, rgb);
              this.applyStorageTracerRenderer(
                  other,
                  other2,
                  floatValue7,
                  floatValue8,
                  floatValue9,
                  (floatValue9 + 0.35F),
                  rgb,
                  (rgb & 16777215));
            }
          }
        }
      }
    }
  }

  public void addTracer(Vec3d vec3d, Vec3d vec3d2, Color color, float floatValue) {
    this.addTracer(vec3d, vec3d2, vec3d2.y - 0.5, vec3d2.y + 0.5, color, floatValue);
  }

  public void addTracer(
      Vec3d vec3d, Vec3d vec3d2, double y, double y2, Color color, float floatValue) {
    if (!MinecraftClient.getInstance().options.hudHidden) {
      this.addLine(this.vec3D, vec3d2, color, 1.0F);
      this.addLine(
          new Vec3d(vec3d2.x, y, vec3d2.z), new Vec3d(vec3d2.x, y2, vec3d2.z), color, floatValue);
    }
  }

  public void addStorageTracer(Vec3d vec3d, Color color) {
    this.addStorageTracer(vec3d, color, 1.0F);
  }

  public void addStorageTracer(Vec3d vec3d, Color color, float floatValue) {
    if (!MinecraftClient.getInstance().options.hudHidden) {
      this.addLine(this.vec3D, vec3d, color, floatValue);
    }
  }

  private void applyStorageTracerRenderer(
      Vector4f vector4f, float floatValue, float floatValue2, int argb) {
    this.bufferBuilder
        .vertex(vector4f.x + floatValue, vector4f.y + floatValue2, vector4f.z)
        .color(argb);
  }

  private void applyStorageTracerRenderer(
      Vector4f vector4f,
      Vector4f vector4f2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int argb,
      int argb2) {
    this.applyStorageTracerRenderer(
        vector4f, floatValue * floatValue3, floatValue2 * floatValue3, argb);
    this.applyStorageTracerRenderer(
        vector4f2, floatValue * floatValue3, floatValue2 * floatValue3, argb);
    this.applyStorageTracerRenderer(
        vector4f2, floatValue * floatValue4, floatValue2 * floatValue4, argb2);
    this.applyStorageTracerRenderer(
        vector4f, floatValue * floatValue3, floatValue2 * floatValue3, argb);
    this.applyStorageTracerRenderer(
        vector4f2, floatValue * floatValue4, floatValue2 * floatValue4, argb2);
    this.applyStorageTracerRenderer(
        vector4f, floatValue * floatValue4, floatValue2 * floatValue4, argb2);
  }

  public void flush() {
    boolean flag = GL11.glIsEnabled(2848);
    Immediate2D.ensureInitialized();
    float width = GL11.glGetFloat(2849);
    try (BuiltBuffer builtBuffer = this.bufferBuilder.endNullable()) {
      if (builtBuffer == null) {
        return;
      }
      GpuDevice device = RenderSystem.getDevice();
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      try (MemoryStack memoryStack = MemoryStack.stackPush();
          GpuBuffer buffer =
              device.createBuffer(
                  () -> "Tracer matrix", 128, new Matrix4f().get(0, memoryStack.malloc(64)));
          GpuBuffer buffer2 =
              device.createBuffer(() -> "Storage tracer vertices", 32, builtBuffer.getBuffer());
          RenderPass renderPass =
              device
                  .createCommandEncoder()
                  .createRenderPass(
                      () -> "Storage tracer overlay",
                      framebuffer.getColorAttachmentView(),
                      OptionalInt.empty()); ) {
        renderPass.setPipeline(storageTracerOverlayRenderPipeline);
        renderPass.setUniform("TracerMatrices", buffer);
        renderPass.setVertexBuffer(0, buffer2);
        GL11.glEnable(2848);
        GL11.glLineWidth(1.0F);
        renderPass.draw(0, builtBuffer.getDrawParameters().vertexCount());
      }
    } finally {
      if (!flag) {
        GL11.glDisable(2848);
      }
      GL11.glLineWidth(width);
    }
  }

  @Override
  public void close() {
    this.allocator.close();
  }
}
