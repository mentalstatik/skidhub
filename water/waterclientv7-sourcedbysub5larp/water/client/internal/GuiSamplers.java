package water.client.internal;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.OptionalDouble;
import net.minecraft.client.gl.GpuSampler;

public final class GuiSamplers {
  private static GpuSampler gpuSampler;
  private static GpuSampler primaryGpuSampler;
  private static GpuSampler secondaryGpuSampler;

  private GuiSamplers() {}

  public static GpuSampler getDevice() {
    if (primaryGpuSampler == null) {
      primaryGpuSampler =
          RenderSystem.getDevice()
              .createSampler(
                  AddressMode.CLAMP_TO_EDGE,
                  AddressMode.CLAMP_TO_EDGE,
                  FilterMode.NEAREST,
                  FilterMode.NEAREST,
                  1,
                  OptionalDouble.empty());
    }
    return primaryGpuSampler;
  }

  public static GpuSampler getDeviceForGpuSampler() {
    if (gpuSampler == null) {
      gpuSampler =
          RenderSystem.getDevice()
              .createSampler(
                  AddressMode.CLAMP_TO_EDGE,
                  AddressMode.CLAMP_TO_EDGE,
                  FilterMode.LINEAR,
                  FilterMode.LINEAR,
                  1,
                  OptionalDouble.empty());
    }
    return gpuSampler;
  }

  public static GpuSampler getDeviceForSecondaryGpuSampler() {
    if (secondaryGpuSampler == null) {
      secondaryGpuSampler =
          RenderSystem.getDevice()
              .createSampler(
                  AddressMode.REPEAT,
                  AddressMode.REPEAT,
                  FilterMode.LINEAR,
                  FilterMode.LINEAR,
                  1,
                  OptionalDouble.empty());
    }
    return secondaryGpuSampler;
  }

  public static void ensureInitialized() {}
}
