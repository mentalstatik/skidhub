package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.injection.At;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public abstract class MinecraftClientForceFastTransparencyMixin {
  @ModifyReturnValue(method = "usesImprovedTransparency", at = @At("RETURN"), require = 0)
  private static boolean waterclient_forceFastTransparency(boolean flag) {
    return OptimizationModule.isEnabled(flag);
  }
}
