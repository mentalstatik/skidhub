package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;

@Environment(EnvType.CLIENT)
public class AlternateAttackEntityEvent extends AlternateCancellableEvent {
  private Entity target;

  public Entity getTarget() {
    return this.target;
  }

  public void setTarget(Entity target2) {
    this.target = target2;
  }

  public AlternateAttackEntityEvent(Entity target2) {
    this.target = target2;
  }
}
