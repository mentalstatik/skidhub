package water.client.internal;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class TargetPoseEvent extends CombatEvent {
  public Entity entity;
  public CallbackInfoReturnable<EntityPose> callbackInfoReturnable;

  public TargetPoseEvent(
      Entity entity2, CallbackInfoReturnable<EntityPose> callbackInfoReturnable2) {
    this.entity = entity2;
    this.callbackInfoReturnable = callbackInfoReturnable2;
  }
}
