package water.client.mixin;

import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import water.client.module.features.BreakAnimationsModule;

@org.spongepowered.asm.mixin.Mixin(WorldRenderer.class)
public final class WorldRendererAnimateBreakStageMixin {
  @ModifyVariable(method = "setBlockBreakingInfo", at = @At("HEAD"), argsOnly = true, ordinal = 0)
  private int water$animateBreakStage(int intValue, int intValue2, BlockPos blockPos) {
    return BreakAnimationsModule.transform(blockPos, intValue);
  }
}
