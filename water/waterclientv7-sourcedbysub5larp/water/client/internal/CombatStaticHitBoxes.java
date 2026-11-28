package water.client.internal;

import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;

public final class CombatStaticHitBoxes extends CombatModule {
  public CombatStaticHitBoxes() {
    String string = CombatText.computeString("Static HitBoxes");
    CombatText.computeString("Expands a Player's Hitbox");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
  }

  @Override
  public void onEnable() {
    super.onEnable();
  }

  @Override
  public void onDisable() {
    super.onDisable();
  }

  @CombatSubscribe
  public void onTargetPose(TargetPoseEvent targetPoseEvent) {
    if (this.isEnabled()
        && targetPoseEvent.entity instanceof PlayerEntity playerEntity
        && !playerEntity.isMainPlayer()) {
      targetPoseEvent.callbackInfoReturnable.setReturnValue(EntityPose.STANDING);
    }
  }
}
