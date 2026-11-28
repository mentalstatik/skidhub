package water.client.internal;

import net.minecraft.entity.LivingEntity;

public final class LivingEntityRenderEvent extends Event {
  private final LivingEntity livingEntity;
  private final boolean enabled;

  public LivingEntityRenderEvent(LivingEntity livingEntity2, boolean enabled2) {
    this.livingEntity = livingEntity2;
    this.enabled = enabled2;
  }

  public LivingEntity getLivingEntity() {
    return this.livingEntity;
  }

  public boolean isEnabled() {
    return this.enabled;
  }
}
