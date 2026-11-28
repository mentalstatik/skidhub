package water.client.internal;

import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class TargetMarginEvent extends CombatEvent {
  public Entity entity;
  public CallbackInfoReturnable<Float> callbackInfoReturnable;

  public TargetMarginEvent(Entity entity2, CallbackInfoReturnable<Float> callbackInfoReturnable2) {
    this.entity = entity2;
    this.callbackInfoReturnable = callbackInfoReturnable2;
  }
}
