package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.injection.At;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(EntityRenderManager.class)
public abstract class EntityRenderManagerMixin {
  @ModifyReturnValue(method = "shouldRender", at = @At("RETURN"), require = 0)
  private boolean waterclient_occlusionCull(
      boolean flag,
      Entity entity,
      Frustum frustum,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    return OptimizationModule.isEnabled(flag, entity, doubleValue, doubleValue2, doubleValue3);
  }
}
