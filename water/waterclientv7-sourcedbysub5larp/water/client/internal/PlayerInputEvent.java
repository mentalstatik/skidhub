package water.client.internal;

import net.minecraft.util.PlayerInput;

public final class PlayerInputEvent extends Event {
  private PlayerInput playerInput;

  public PlayerInputEvent(PlayerInput playerInput2) {
    this.playerInput = playerInput2;
  }

  public PlayerInput getPlayerInput() {
    return this.playerInput;
  }
}
