package water.client.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@org.spongepowered.asm.mixin.Mixin(
    targets = "water/client/internal/SmoothCapeRenderer",
    remap = false)
public class ThinCapeDepthMixin {
  @Unique private static final float WATERCLIENT_THIN_CAPE_DEPTH = -0.015625F;

  @ModifyConstant(
      method = "renderSmoothCape",
      constant = @Constant(floatValue = -0.0625F),
      remap = false,
      require = 0)
  private float waterclient_thinWaveyCapeDepth(float floatValue2) {
    return -0.015625F;
  }
}
