package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ItemSlowdownEvent extends AlternateCancellableEvent {
  private float moveForward;
  private float moveStrafe;

  public ItemSlowdownEvent(float moveForward2, float moveStrafe2) {
    this.moveForward = moveForward2;
    this.moveStrafe = moveStrafe2;
  }

  public void initialize() {}

  public float getMoveForward() {
    return this.moveForward;
  }

  public float getMoveStrafe() {
    return this.moveStrafe;
  }

  public void setMoveForward(float moveForward2) {
    this.moveForward = moveForward2;
  }

  public void setMoveStrafe(float moveStrafe2) {
    this.moveStrafe = moveStrafe2;
  }
}
