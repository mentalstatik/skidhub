package water.client.internal;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Environment(EnvType.CLIENT)
public final class EntityCaptureRenderer {
  private static final Logger logger = LogManager.getLogger("EntityFramebufferCapture");
  private static final EntityCaptureRenderer INSTANCE = new EntityCaptureRenderer();
  private volatile SimpleFramebuffer simpleFramebuffer;
  private volatile boolean enabled;
  private volatile boolean primaryEnabled;
  private volatile boolean secondaryEnabled;
  private volatile boolean tertiaryEnabled;
  private volatile int width = -1;
  private volatile int height = -1;
  private EntityCaptureRenderer.CaptureContext captureContext;

  private EntityCaptureRenderer() {}

  public static EntityCaptureRenderer getINSTANCE() {
    return INSTANCE;
  }

  public void resetCaptureContext(boolean enabled2) {
    if (this.enabled != enabled2) {
      this.enabled = enabled2;
      if (!enabled2) {
        this.primaryEnabled = false;
        this.secondaryEnabled = false;
        this.tertiaryEnabled = false;
        this.width = -1;
        this.height = -1;
        this.drawForCaptureContext();
        this.resetSimpleFramebuffer();
      }
    }
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public boolean canClass() {
    if (this.enabled && this.primaryEnabled) {
      SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
      if (computeGetClass(simpleFramebuffer2) > 0) {
        return true;
      }
    }
    return false;
  }

  public boolean isSecondaryEnabled() {
    return this.secondaryEnabled;
  }

  public void isClosed(
      WorldRenderer worldRenderer, RenderTickCounter renderTickCounter, Camera camera) {
    if (!this.enabled) {
      this.resetCaptureContext();
    } else {
      Objects.requireNonNull(worldRenderer, "worldRenderer");
      Objects.requireNonNull(renderTickCounter, "tickCounter");
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance == null || instance.world == null || instance.gameRenderer == null) {
        this.resetCaptureContext();
      } else if (!instance.gameRenderer.isRenderingPanorama() && camera != null) {
        Framebuffer framebuffer = instance.getFramebuffer();
        if (framebuffer == null) {
          this.resetCaptureContext();
        } else {
          Window window = instance.getWindow();
          int width2 = window != null ? window.getFramebufferWidth() : framebuffer.textureWidth;
          int height2 = window != null ? window.getFramebufferHeight() : framebuffer.textureHeight;
          if (width2 > 0 && height2 > 0) {
            if (!this.canResetSimpleFramebuffer(width2, height2)) {
              this.resetCaptureContext();
            } else {
              SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
              if (simpleFramebuffer2 == null) {
                this.resetCaptureContext();
              } else {
                GpuTextureView colorAttachmentView = simpleFramebuffer2.getColorAttachmentView();
                if (colorAttachmentView != null && !colorAttachmentView.isClosed()) {
                  GpuTextureView depthAttachmentView = simpleFramebuffer2.getDepthAttachmentView();
                  CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
                  GpuTexture colorAttachment = colorAttachmentView.texture();
                  if (depthAttachmentView != null && !depthAttachmentView.isClosed()) {
                    commandEncoder.clearColorAndDepthTextures(
                        colorAttachment, 0, depthAttachmentView.texture(), 1.0);
                  } else {
                    commandEncoder.clearColorTexture(colorAttachment, 0);
                  }
                  this.drawForCaptureContext();
                  try {
                    BufferAllocator buffer2 = new BufferAllocator(1048576);
                    this.captureContext = new EntityCaptureRenderer.CaptureContext(buffer2);
                  } catch (RuntimeException failure) {
                    logger.warn("Failed to allocate capture resources", failure);
                    this.resetCaptureContext();
                    return;
                  }
                  this.primaryEnabled = false;
                  this.tertiaryEnabled = true;
                } else {
                  this.resetCaptureContext();
                }
              }
            }
          } else {
            this.resetCaptureContext();
          }
        }
      } else {
        this.resetCaptureContext();
      }
    }
  }

  public void draw() {
    EntityCaptureRenderer.CaptureContext captureContext2 = this.captureContext;
    try {
      if (captureContext2 != null) {
        try {
          captureContext2.draw();
        } finally {
          captureContext2.close();
        }
      }
    } catch (RuntimeException failure) {
      logger.warn("Failed to finalize capture frame", failure);
      this.primaryEnabled = false;
    } finally {
      this.captureContext = null;
      this.tertiaryEnabled = false;
    }
    boolean primaryEnabled2;
    label71:
    {
      if (this.primaryEnabled) {
        SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
        if (computeGetClass(simpleFramebuffer2) > 0) {
          primaryEnabled2 = true;
          break label71;
        }
      }
      primaryEnabled2 = false;
    }
    this.primaryEnabled = primaryEnabled2;
  }

  public void getLightLevel(
      Entity entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float deltaTicks,
      MatrixStack matrixStack) {
    if (this.enabled && this.tertiaryEnabled && !this.secondaryEnabled) {
      Objects.requireNonNull(entity, "entity");
      Objects.requireNonNull(matrixStack, "matrices");
      EntityCaptureRenderer.CaptureContext captureContext2 = this.captureContext;
      SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
      if (captureContext2 != null && simpleFramebuffer2 != null) {
        GpuTextureView colorAttachmentView = simpleFramebuffer2.getColorAttachmentView();
        if (colorAttachmentView != null && !colorAttachmentView.isClosed()) {
          GpuTextureView depthAttachmentView = simpleFramebuffer2.getDepthAttachmentView();
          MinecraftClient instance = MinecraftClient.getInstance();
          if (instance != null && instance.world != null) {
            EntityRenderManager entityRenderDispatcher = instance.getEntityRenderDispatcher();
            if (entityRenderDispatcher != null) {
              MatrixStack positionMatrix = captureContext2.getPositionMatrix(matrixStack);
              if (positionMatrix != null) {
                Vec3d lerpedPos = entity.getLerpedPos(deltaTicks);
                BlockPos pos = BlockPos.ofFloored(lerpedPos);
                int lightLevel = instance.world.getLightLevel(LightType.BLOCK, pos);
                int lightLevel2 = instance.world.getLightLevel(LightType.SKY, pos);
                LightmapTextureManager.pack(lightLevel2, lightLevel);
                GpuTextureView outputColorTextureOverride = RenderSystem.outputColorTextureOverride;
                GpuTextureView outputDepthTextureOverride = RenderSystem.outputDepthTextureOverride;
                RenderSystem.outputColorTextureOverride = colorAttachmentView;
                RenderSystem.outputDepthTextureOverride = depthAttachmentView;
                this.secondaryEnabled = true;
                try {
                  try {
                    captureContext2.resetEnabled();
                    this.primaryEnabled = true;
                  } finally {
                    captureContext2.draw();
                  }
                } catch (RuntimeException failure) {
                  logger.warn(
                      "Failed to visuals entity {} into capture framebuffer",
                      entity.getName().getString(),
                      failure);
                  this.primaryEnabled = false;
                } finally {
                  this.secondaryEnabled = false;
                  RenderSystem.outputColorTextureOverride = outputColorTextureOverride;
                  RenderSystem.outputDepthTextureOverride = outputDepthTextureOverride;
                }
              }
            }
          }
        }
      }
    }
  }

  public boolean matchesState() {
    return this.enabled && this.tertiaryEnabled && this.simpleFramebuffer != null;
  }

  public void matchesState(Renderer2D renderer2D, int intValue, int intValue2) {
    if (renderer2D != null && intValue > 0 && intValue2 > 0 && this.canClass()) {
      SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
      int intValue3 = computeGetClass(simpleFramebuffer2);
      if (intValue3 > 0) {
        float floatValue = intValue;
        float floatValue2 = intValue2;
        renderer2D.applyRenderer2D(intValue3, floatValue, floatValue2);
      }
    }
  }

  private boolean canResetSimpleFramebuffer(int width2, int height2) {
    SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
    if (simpleFramebuffer2 == null) {
      try {
        simpleFramebuffer2 =
            new SimpleFramebuffer("waterclient_entity_capture", width2, height2, true);
        this.simpleFramebuffer = simpleFramebuffer2;
        this.width = width2;
        this.height = height2;
      } catch (RuntimeException failure) {
        logger.warn("Failed to create capture framebuffer {}x{}", width2, height2, failure);
        this.simpleFramebuffer = null;
        this.width = -1;
        this.height = -1;
        return false;
      }
    }
    if (this.width != width2 || this.height != height2) {
      try {
        simpleFramebuffer2.resize(width2, height2);
        this.width = width2;
        this.height = height2;
      } catch (RuntimeException failure2) {
        logger.warn("Failed to resize capture framebuffer to {}x{}", width2, height2, failure2);
        this.resetSimpleFramebuffer();
        this.width = -1;
        this.height = -1;
        return false;
      }
    }
    return canClass(simpleFramebuffer2);
  }

  private void resetSimpleFramebuffer() {
    SimpleFramebuffer simpleFramebuffer2 = this.simpleFramebuffer;
    if (simpleFramebuffer2 != null) {
      try {
        simpleFramebuffer2.delete();
      } catch (RuntimeException failure) {
        logger.warn("Failed to delete capture framebuffer", failure);
      }
      this.simpleFramebuffer = null;
    }
  }

  private void resetCaptureContext() {
    this.primaryEnabled = false;
    this.tertiaryEnabled = false;
    this.drawForCaptureContext();
  }

  private void drawForCaptureContext() {
    EntityCaptureRenderer.CaptureContext captureContext2 = this.captureContext;
    if (captureContext2 != null) {
      try {
        try {
          captureContext2.draw();
        } catch (RuntimeException failure) {
          logger.warn("Failed to flush capture resources during reset", failure);
        }
        captureContext2.close();
      } catch (RuntimeException failure2) {
        logger.warn("Failed to release capture resources", failure2);
      }
      this.captureContext = null;
    }
  }

  private static boolean canClass(Framebuffer framebuffer) {
    return framebuffer == null ? false : GlAttachmentIds.computeGetClass(framebuffer) > 0;
  }

  private static int computeGetClass(Framebuffer framebuffer) {
    return framebuffer == null ? 0 : GlAttachmentIds.computeGetClass(framebuffer);
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  private static final class CaptureContext implements AutoCloseable {
    private final BufferAllocator buffer;
    private final Immediate immediate;
    private boolean enabled;

    private CaptureContext(BufferAllocator buffer2) {
      this.buffer = buffer2;
      this.immediate = VertexConsumerProvider.immediate(buffer2);
    }

    private MatrixStack getPositionMatrix(MatrixStack matrixStack) {
      EntityCaptureRenderer.ensureInitialized();
      if (matrixStack == null) {
        return null;
      }
      MatrixStack matrixStack2 = new MatrixStack();
      Entry entry = matrixStack.peek();
      Entry entry2 = matrixStack2.peek();
      entry2.getPositionMatrix().set(entry.getPositionMatrix());
      entry2.getNormalMatrix().set(entry.getNormalMatrix());
      return matrixStack2;
    }

    private void resetEnabled() {
      this.enabled = false;
    }

    private void draw() {
      EntityCaptureRenderer.ensureInitialized();
      if (!this.enabled) {
        this.immediate.draw();
        this.enabled = true;
      }
    }

    @Override
    public void close() {
      this.buffer.close();
    }
  }
}
