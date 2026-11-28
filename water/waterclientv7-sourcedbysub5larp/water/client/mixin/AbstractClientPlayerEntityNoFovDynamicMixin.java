package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import org.spongepowered.asm.mixin.injection.At;
import water.client.legacy.module.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityNoFovDynamicMixin {
  @ModifyReturnValue(method = "getFovMultiplier", at = @At("RETURN"), require = 0)
  private float waterclient_noFovDynamic(float floatValue) {
    return NoRenderModule.isElements("Динамика поля зрения") ? 1.0F : floatValue;
  }
}
