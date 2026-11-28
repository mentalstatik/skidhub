package water.client.internal;

import net.minecraft.entity.Entity;

public final class EntityRenderEvent extends CancellableEvent {
  private final Entity entity;
  private final boolean enabled;

  public EntityRenderEvent(Entity entity2) {
    this(entity2, false);
  }

  public EntityRenderEvent(Entity entity2, boolean enabled2) {
    this.entity = entity2;
    this.enabled = enabled2;
  }

  public boolean isEnabledForEnabled() {
    return this.enabled;
  }

  public Entity getEntity() {
    return this.entity;
  }

  public static void ensureInitialized() {}
}
