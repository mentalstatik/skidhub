package water.client.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.CombatAssistModule;
import water.client.internal.TargetMarginEvent;
import water.client.internal.TargetPoseEvent;

@org.spongepowered.asm.mixin.Mixin(Entity.class)
public abstract class EntityWaterLiquidMarginMixin {
  @Inject(method = "getTargetingMargin", at = @At("RETURN"), cancellable = true)
  private void waterLiquidMargin(CallbackInfoReturnable<Float> callbackInfoReturnable) {
    CombatAssistModule.applyCombatAssistModule(
        new TargetMarginEvent(
            ((net.minecraft.entity.Entity)
                (net.minecraft.entity.Entity)
                    (net.minecraft.entity.Entity) (net.minecraft.entity.Entity) (Object) this),
            callbackInfoReturnable));
  }

  @Inject(method = "getPose", at = @At("RETURN"), cancellable = true)
  private void waterLiquidPose(CallbackInfoReturnable<EntityPose> callbackInfoReturnable) {
    CombatAssistModule.applyCombatAssistModule(
        new TargetPoseEvent(
            ((net.minecraft.entity.Entity)
                (net.minecraft.entity.Entity)
                    (net.minecraft.entity.Entity) (net.minecraft.entity.Entity) (Object) this),
            callbackInfoReturnable));
  }
}
