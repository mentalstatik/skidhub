package water.client.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(LivingEntity.class)
public interface LivingEntityMixin {
  @Accessor("handSwingTicks")
  void waterclient_setSwingTime(int intValue);

  @Accessor("handSwingProgress")
  void waterclient_setAttackAnim(float floatValue);

  @Accessor("handSwinging")
  void waterclient_setSwinging(boolean flag);

  @Accessor("jumpingCooldown")
  void waterclient_setNoJumpDelay(int intValue);

  @Accessor("preferredHand")
  void waterclient_setSwingingArm(Hand hand);
}
