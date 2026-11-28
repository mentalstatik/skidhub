package water.client.internal;

import net.minecraft.entity.player.PlayerEntity;

public final class PlayerAttackEvent extends CancellableEvent {
  private final PlayerEntity playerEntity;

  public PlayerAttackEvent(PlayerEntity playerEntity2) {
    this.playerEntity = playerEntity2;
  }

  public PlayerEntity getPlayerEntity() {
    return this.playerEntity;
  }
}
