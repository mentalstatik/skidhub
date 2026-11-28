package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CombatAssistModule;
import water.client.internal.TpaHereBotModule;

@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public abstract class GameRendererWaterLiquidCleanupMixin {
  @Inject(method = "updateCrosshairTarget", at = @At("TAIL"))
  private void waterLiquidCleanup(float floatValue, CallbackInfo callbackInfo) {
    TpaHereBotModule enabledForCombatModule = CombatAssistModule.isEnabledForCombatModule();
    if (enabledForCombatModule != null) {
      BlockPos blockInteractionRange = enabledForCombatModule.getBlockInteractionRange();
      if (blockInteractionRange != null) {
        MinecraftClient instance = MinecraftClient.getInstance();
        instance.crosshairTarget =
            new BlockHitResult(
                Vec3d.ofCenter(blockInteractionRange), Direction.UP, blockInteractionRange, false);
        instance.targetedEntity = null;
      }
    }
  }
}
