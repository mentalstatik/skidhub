package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;
import water.client.legacy.module.AmbienceModule;

public final class TerrainWaveRenderer {
  private static RenderPipeline pipelineWaveSolidTerrainRenderPipeline;
  private static RenderPipeline pipelineWaveCutoutTerrainRenderPipeline;
  private static GpuBuffer buffer;
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static long updatedAtNanos;
  private static double distance;

  private TerrainWaveRenderer() {}

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static void init() {
    TerrainWaveBlocks.ensureInitialized();
    if (pipelineWaveSolidTerrainRenderPipeline == null
        || pipelineWaveCutoutTerrainRenderPipeline == null) {
      Builder builder = RenderPipeline.builder(RenderPipelines.TERRAIN_SNIPPET);
      builder = builder.withLocation(of("pipeline/wave_solid_terrain"));
      RenderPipeline pipeline =
          builder
              .withVertexShader(of("core/terrain_wave"))
              .withUniform("WaveParams", UniformType.UNIFORM_BUFFER)
              .build();
      builder = RenderPipeline.builder(RenderPipelines.TERRAIN_SNIPPET);
      builder = builder.withLocation(of("pipeline/wave_cutout_terrain"));
      RenderPipeline pipeline2 =
          builder
              .withVertexShader(of("core/terrain_wave"))
              .withUniform("WaveParams", UniformType.UNIFORM_BUFFER)
              .withShaderDefine("ALPHA_CUTOUT", 0.5F)
              .build();
      if (!RenderSystem.getDevice().precompilePipeline(pipeline).isValid()
          || !RenderSystem.getDevice().precompilePipeline(pipeline2).isValid()) {
        enabled = true;
        ClientLog.logger.warn("WindWave disabled: terrain_wave shader failed to compile");
        return;
      }
      pipelineWaveSolidTerrainRenderPipeline = RenderPipelines.register(pipeline);
      pipelineWaveCutoutTerrainRenderPipeline = RenderPipelines.register(pipeline2);
    }
    if (buffer == null || buffer.isClosed()) {
      buffer = RenderSystem.getDevice().createBuffer(() -> "waterclient_wave_params", 136, 16L);
    }
  }

  public static RenderPipeline isClosed(RenderPipeline renderPipeline) {
    TerrainWaveBlocks.ensureInitialized();
    if (!primaryEnabled || buffer == null || buffer.isClosed()) {
      return renderPipeline;
    } else if (renderPipeline == RenderPipelines.SOLID_TERRAIN
        && pipelineWaveSolidTerrainRenderPipeline != null) {
      return pipelineWaveSolidTerrainRenderPipeline;
    } else {
      return renderPipeline == RenderPipelines.CUTOUT_TERRAIN
              && pipelineWaveCutoutTerrainRenderPipeline != null
          ? pipelineWaveCutoutTerrainRenderPipeline
          : renderPipeline;
    }
  }

  public static void getDevice() {
    TerrainWaveBlocks.ensureInitialized();
    AmbienceModule instance = AmbienceModule.isInstance();
    if (!enabled && instance != null && instance.canFloat()) {
      try {
        init();
        if (enabled) {
          primaryEnabled = false;
          return;
        }
        long updatedAtNanos2 = System.nanoTime();
        float floatValue =
            updatedAtNanos == 0L
                ? 0.016F
                : Math.min((float) (updatedAtNanos2 - updatedAtNanos) * 1.0E-9F, 0.1F);
        updatedAtNanos = updatedAtNanos2;
        double doubleValue = 0.25 + instance.getFloatForWindSpeedSetting() * 1.5;
        distance = ((distance + floatValue * doubleValue) % 3600.0);
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          ByteBuffer source = memoryStack.calloc(16);
          source.putFloat(0, (float) distance);
          source.putFloat(4, instance.getFloatForWindGrassStrengthSetting() * 2.0F);
          source.putFloat(8, instance.getFloatForWindLeavesStrengthSetting() * 2.0F);
          source.putFloat(12, instance.isWindGusts() ? 0.04F : 0.0F);
          RenderSystem.getDevice()
              .createCommandEncoder()
              .writeToBuffer(buffer.slice(0L, 16L), source);
        }
        primaryEnabled = true;
      } catch (Throwable failure) {
        enabled = true;
        primaryEnabled = false;
        isClosed();
        ClientLog.logger.warn("WindWave disabled after error", failure);
      }
    } else {
      primaryEnabled = false;
      updatedAtNanos = 0L;
    }
  }

  public static void isClosed(RenderPass renderPass) {
    TerrainWaveBlocks.ensureInitialized();
    if (buffer != null && !buffer.isClosed()) {
      renderPass.setUniform("WaveParams", buffer);
    }
  }

  private static void isClosed() {
    TerrainWaveBlocks.ensureInitialized();
    if (buffer != null) {
      try {
        if (!buffer.isClosed()) {
          buffer.close();
        }
      } catch (Throwable failure) {
      }
      Object value = null;
      buffer = (GpuBuffer) value;
    }
  }
}
