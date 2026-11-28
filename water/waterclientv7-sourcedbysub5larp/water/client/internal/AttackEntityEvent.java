package water.client.internal;

import net.minecraft.entity.Entity;

public final class AttackEntityEvent extends CancellableEvent {
  private final Entity entity;

  public AttackEntityEvent(Entity entity2) {
    this.entity = entity2;
  }

  public Entity getEntity() {
    return this.entity;
  }
}
