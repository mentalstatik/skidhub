package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

public final class ParticleFxRenderer implements AutoCloseable {
  private static final RenderPipeline[] RENDER_PIPELINE_ARRAY;
  private final BufferAllocator allocator = new BufferAllocator(131072);
  private BufferBuilder bufferBuilder;
  private GpuBuffer buffer;
  private GpuBuffer bufferGpuBuffer;
  private int count;
  private static final float[][] AMOUNT_ARRAY_ARRAY;
  private final Vector3f vector3F = new Vector3f();
  private final Quaternionf quaternionf = new Quaternionf();
  private Matrix4f matrix4F;
  private float intensity;
  private float intensityAmount;
  private float primaryIntensity;
  private float secondaryIntensity;
  private static final long h = 96L;

  public void begin(MatrixStack matrixStack, Matrix4f mat) {
    this.begin(matrixStack, mat, 0.0F);
  }

  public void begin(MatrixStack matrixStack, Matrix4f mat, float intensity2) {
    this.intensity = intensity2;
    this.intensityAmount = 0.0F;
    this.primaryIntensity = 0.0F;
    this.secondaryIntensity = 0.0F;
    this.matrix4F = new Matrix4f(mat).mul(matrixStack.peek().getPositionMatrix());
    this.bufferBuilder =
        new BufferBuilder(this.allocator, DrawMode.TRIANGLES, VertexFormats.POSITION_TEXTURE_COLOR);
  }

  public void orb(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      Quaternionf quat,
      int argb) {
    Vector3f vector3F2 = this.vector3F;
    Immediate2D.ensureInitialized();
    for (float[] floatValues : AMOUNT_ARRAY_ARRAY) {
      vector3F2
          .set(floatValues[0] * floatValue * 1.4F, floatValues[1] * floatValue * 1.4F, 0.0F)
          .rotate(quat);
      this.bufferBuilder
          .vertex(
              (float) doubleValue + vector3F2.x,
              (float) doubleValue2 + vector3F2.y,
              (float) doubleValue3 + vector3F2.z)
          .texture(floatValues[0] * 1.4F, floatValues[1] * 1.4F)
          .color(argb);
    }
  }

  public void liquidOrbit(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      Quaternionf quat,
      int argb) {
    this.quaternionf.set(quat);
    Immediate2D.ensureInitialized();
    for (int index = 0; index < 3; index++) {
      for (int index2 = 0; index2 < 48; index2++) {
        for (int index3 = 0; index3 < 12; index3++) {
          for (int index4 = 0; index4 < 6; index4++) {
            int intValue = index4 != 1 && index4 != 2 && index4 != 4 ? 0 : 1;
            int intValue2 = index4 != 2 && index4 != 4 && index4 != 5 ? 0 : 1;
            float floatValue3 = (index2 + intValue) / 48.0F;
            double doubleValue4 = index * Math.PI * 2.0 / 3.0 + floatValue3 * 1.79;
            double doubleValue5 = (index3 + intValue2) * Math.PI * 2.0 / 12.0;
            float floatValue4 = (float) Math.pow(Math.sin(Math.PI * floatValue3), 0.55);
            double doubleValue6 =
                floatValue * 0.81
                    + (floatValue * floatValue2 * (0.015F + 0.985F * floatValue4))
                        * Math.cos(doubleValue5);
            this.vector3F
                .set(
                    (float) (Math.cos(doubleValue4) * doubleValue6),
                    (float) (Math.sin(doubleValue4) * doubleValue6),
                    (float)
                        ((floatValue * floatValue2 * (0.015F + 0.985F * floatValue4))
                            * Math.sin(doubleValue5)))
                .rotate(quat);
            this.bufferBuilder
                .vertex(
                    (float) doubleValue + this.vector3F.x,
                    (float) doubleValue2 + this.vector3F.y,
                    (float) doubleValue3 + this.vector3F.z)
                .texture(index + floatValue3 * 0.9999F, (index3 + intValue2) / 12.0F)
                .color(argb);
          }
        }
      }
    }
  }

  public void flushLiquidOrbit(boolean flag) {
    this.flush(4, flag, 22516, 7442981, (byte) 45);
  }

  public void flush(boolean flag, boolean flag2) {
    Immediate2D.ensureInitialized();
    this.flush(flag ? 1 : 0, flag2, 22516, 7442981, (byte) 45);
  }

  public void liquidAppearance(float intensity2, boolean flag, boolean flag2) {
    Immediate2D.ensureInitialized();
    this.intensityAmount = intensity2;
    this.primaryIntensity = flag ? 1.0F : 0.0F;
    this.secondaryIntensity = flag2 ? 1.0F : 0.0F;
  }

  public void liquidOrbitAppearance(float intensity2) {
    this.intensityAmount = intensity2;
    this.primaryIntensity = 1.0F;
    this.secondaryIntensity = -1.0F;
  }

  public void flushLiquidRing() {
    this.flushLiquidRing(false);
  }

  public void flushLiquidRing(boolean flag) {
    this.flush(3, flag, 22516, 7442981, (byte) 45);
  }

  public void flushRing(boolean flag) {
    this.flush(2, flag, 22516, 7442981, (byte) 45);
  }

  private void flush(int intValue, boolean flag, int intValue2, int intValue3, byte byteValue) {
    water.client.internal.ParticleFxRenderer particleFxRenderer;
    String[] stringArray = Immediate2D.getStringArray();
    BuiltBuffer builtBuffer = this.bufferBuilder.endNullable();
    label168:
    {
      try {
        Framebuffer framebuffer;
        CommandEncoder commandEncoder;
        label170:
        {
          if (builtBuffer == null) {
            break label168;
          }
          GpuDevice device = RenderSystem.getDevice();
          framebuffer = MinecraftClient.getInstance().getFramebuffer();
          CommandEncoder commandEncoder2 = device.createCommandEncoder();
          if (this.buffer == null) {
            this.buffer = device.createBuffer(() -> "Particle FX transform", 136, h);
          }
          int length;
          label171:
          {
            length = builtBuffer.getBuffer().remaining();
            GpuBuffer bufferGpuBuffer2 = this.bufferGpuBuffer;
            if (intValue3 > 0) {
              label129:
              {
                if (this.bufferGpuBuffer != null) {
                  particleFxRenderer = this;
                  if (byteValue < 0) {
                    break label129;
                  }
                  if (this.count >= length) {
                    break label171;
                  }
                }
                particleFxRenderer = this;
              }
              bufferGpuBuffer2 = particleFxRenderer.bufferGpuBuffer;
            }
            label123:
            {
              if (intValue2 >= 0) {
                if (bufferGpuBuffer2 == null) {
                  break label123;
                }
                bufferGpuBuffer2 = this.bufferGpuBuffer;
              }
              bufferGpuBuffer2.close();
            }
            this.count = Math.max(4096, Integer.highestOneBit(Math.max(1, length - 1)) << 1);
            this.bufferGpuBuffer =
                device.createBuffer(() -> "Particle FX vertices", 40, this.count);
          }
          MemoryStack memoryStack = MemoryStack.stackPush();
          try {
            commandEncoder2.writeToBuffer(
                this.buffer.slice(),
                this.matrix4F
                    .get(0, memoryStack.calloc(96))
                    .putFloat(64, this.intensity)
                    .putFloat(68, this.intensityAmount)
                    .putFloat(72, this.primaryIntensity)
                    .putFloat(76, this.secondaryIntensity)
                    .putFloat(80, this.quaternionf.x)
                    .putFloat(84, this.quaternionf.y)
                    .putFloat(88, this.quaternionf.z)
                    .putFloat(92, this.quaternionf.w));
            commandEncoder = commandEncoder2;
            if (intValue3 < 0) {
              break label170;
            }
            commandEncoder2.writeToBuffer(
                this.bufferGpuBuffer.slice(0L, length), builtBuffer.getBuffer());
          } catch (Throwable failure) {
            if (byteValue > 0 && memoryStack != null) {
              try {
                memoryStack.close();
              } catch (Throwable failure2) {
                failure.addSuppressed(failure2);
              }
            }
            throw failure;
          }
          label145:
          {
            MemoryStack memoryStack2 = memoryStack;
            if (intValue3 > 0) {
              if (memoryStack == null) {
                break label145;
              }
              memoryStack2 = memoryStack;
            }
            memoryStack2.close();
          }
          commandEncoder = commandEncoder2;
        }
        RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "Water particle FX",
                framebuffer.getColorAttachmentView(),
                OptionalInt.empty(),
                (flag ? 1 : 0) != 0 ? null : framebuffer.getDepthAttachmentView(),
                OptionalDouble.empty());
        try {
          int index;
          label172:
          {
            index = intValue;
            byte byteValue2 = 4;
            if (byteValue >= 0) {
              if (intValue == 4) {
                index = 8 + ((flag ? 1 : 0) != 0 ? 1 : 0);
                break label172;
              }
              index = intValue;
              byteValue2 = (byte) (flag ? 1 : 0);
            }
            index += byteValue2 != 0 ? 4 : 0;
          }
          renderPass.setPipeline(RENDER_PIPELINE_ARRAY[index]);
          renderPass.setUniform("FxMatrices", this.buffer);
          renderPass.setVertexBuffer(0, this.bufferGpuBuffer);
          renderPass.draw(0, builtBuffer.getDrawParameters().vertexCount());
        } catch (Throwable failure3) {
          if (intValue2 >= 0 && renderPass != null) {
            try {
              renderPass.close();
            } catch (Throwable failure4) {
              failure3.addSuppressed(failure4);
            }
          }
          throw failure3;
        }
        if (intValue2 > 0 && renderPass != null) {
          renderPass.close();
        }
      } catch (Throwable failure5) {
        if (byteValue > 0 && builtBuffer != null) {
          try {
            builtBuffer.close();
          } catch (Throwable failure6) {
            failure5.addSuppressed(failure6);
          }
        }
        throw failure5;
      }
      if (intValue3 >= 0 && builtBuffer != null) {
        builtBuffer.close();
      }
      return;
    }
    if (builtBuffer != null) {
      builtBuffer.close();
    }
  }

  @Override
  public void close() {
    Immediate2D.ensureInitialized();
    if (this.buffer != null) {
      this.buffer.close();
      this.buffer = null;
    }
    if (this.bufferGpuBuffer != null) {
      this.bufferGpuBuffer.close();
      this.bufferGpuBuffer = null;
      this.count = 0;
    }
    this.allocator.close();
  }

  static {
    RenderPipeline[] renderPipelineArray;
    RENDER_PIPELINE_ARRAY = renderPipelineArray = new RenderPipeline[10];
    int index = 0;
    RenderPipeline[] renderPipelineArray2 = renderPipelineArray;
    int index2 = 0;
    Snippet[] snippets = new Snippet[0];
    while (true) {
      renderPipelineArray2[index2] =
          RenderPipeline.builder(snippets)
              .withLocation(Identifier.of("water", "particle_fx_" + index))
              .withVertexShader(
                  Identifier.of(
                      "waterclient", index >= 8 && index < 10 ? "liquid_orbit" : "particle_fx"))
              .withFragmentShader(
                  Identifier.of(
                      "waterclient",
                      index >= 8
                          ? "liquid_orbit"
                          : (index % 4 == 0
                              ? "star_halo"
                              : (index % 4 == 1
                                  ? "hit_bubble"
                                  : (index % 4 == 2 ? "bubble_ring" : "liquid_jump")))))
              .withUniform("FxMatrices", UniformType.UNIFORM_BUFFER)
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
              .withBlend(
                  index != 0 && index != 4
                      ? BlendFunction.TRANSLUCENT
                      : new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE))
              .withCull(index >= 8 && index < 10)
              .withDepthWrite(false)
              .withDepthTestFunction(
                  index >= 4 && index != 8
                      ? DepthTestFunction.NO_DEPTH_TEST
                      : DepthTestFunction.LEQUAL_DEPTH_TEST)
              .build();
      if (++index >= 10) {
        AMOUNT_ARRAY_ARRAY =
            new float[][] {
              {-1.0F, -1.0F},
              {1.0F, -1.0F},
              {1.0F, 1.0F},
              {-1.0F, -1.0F},
              {1.0F, 1.0F},
              {-1.0F, 1.0F}
            };
        break;
      }
      renderPipelineArray2 = RENDER_PIPELINE_ARRAY;
      index2 = index;
      snippets = new Snippet[0];
    }
  }
}
