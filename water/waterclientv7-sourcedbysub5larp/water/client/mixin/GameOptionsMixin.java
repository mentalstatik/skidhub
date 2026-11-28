package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.injection.At;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(GameOptions.class)
public abstract class GameOptionsMixin {
  @ModifyReturnValue(method = "getClampedViewDistance", at = @At("RETURN"), require = 0)
  private int waterclient_capRenderDistance(int intValue) {
    return OptimizationModule.isEnabled(intValue);
  }
}
