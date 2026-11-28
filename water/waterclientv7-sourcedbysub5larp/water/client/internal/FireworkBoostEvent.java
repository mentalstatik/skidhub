package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;

@Environment(EnvType.CLIENT)
public class FireworkBoostEvent extends AlternateCancellableEvent {
  private final Entity shooter;
  private float amount;

  public FireworkBoostEvent(Entity shooter2, float amount2) {
    this.shooter = shooter2;
    this.amount = amount2;
  }

  public Entity getShooter() {
    return this.shooter;
  }

  public float getAmount() {
    return this.amount;
  }

  public void setAmount(float amount2) {
    this.amount = amount2;
  }
}
