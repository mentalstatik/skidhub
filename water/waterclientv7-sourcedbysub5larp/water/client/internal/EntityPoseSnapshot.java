package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

public final class EntityPoseSnapshot {
  private final long timestamp;
  private final Consumer<LivingEntity> livingEntitys;
  private final List<EntityPoseSnapshot.EntityState> entityStates = new ArrayList<>();

  public EntityPoseSnapshot(Consumer<LivingEntity> livingEntitys2) {
    EntityPoseStack.ensureInitialized();
    this.timestamp = 2500L;
    this.livingEntitys = livingEntitys2;
  }

  public void clear() {
    this.entityStates.clear();
  }

  public void forget(int intValue) {
    int intValue2 = intValue;
    this.entityStates.removeIf(
        entityState -> {
          EntityPoseStack.ensureInitialized();
          return entityState.livingEntity.getId() == intValue2;
        });
  }

  public void remove(LivingEntity livingEntity2) {
    EntityPoseStack.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (livingEntity2 != instance.player && livingEntity2.age >= 2) {
      for (EntityPoseSnapshot.EntityState entityState : this.entityStates) {
        if (entityState.canId(livingEntity2)) {
          long timestamp2 = this.timestamp;
          entityState.updateTimestamp(timestamp2);
          return;
        }
      }
      if (this.entityStates.size() >= 12) {
        this.entityStates.remove(0);
      }
      this.entityStates.add(new EntityPoseSnapshot.EntityState(livingEntity2, this.timestamp));
    }
  }

  public void remove() {
    MinecraftClient.getInstance();
    EntityPoseStack.ensureInitialized();
    var iterator = this.entityStates.iterator();
    while (iterator.hasNext()) {
      EntityPoseSnapshot.EntityState entityState = iterator.next();
      if (!entityState.matchesStateAndCurrentTimeMillis()) {
        iterator.remove();
      } else {
        entityState.initialize();
        if (!entityState.enabled && entityState.isAlive()) {
          this.livingEntitys.accept(entityState.livingEntity);
          entityState.resetEnabled();
        }
        if (entityState.matchesState()) {
          iterator.remove();
        }
      }
    }
  }

  public static class EntityState {
    public final LivingEntity livingEntity;
    public boolean enabled;
    private long timestamp;

    public EntityState(LivingEntity livingEntity2, long longValue) {
      this.livingEntity = livingEntity2;
      this.timestamp = (System.currentTimeMillis() + longValue);
    }

    public boolean canId(LivingEntity livingEntity2) {
      EntityPoseStack.ensureInitialized();
      return this.livingEntity == livingEntity2
          || this.livingEntity.getId() == livingEntity2.getId();
    }

    public void updateTimestamp(long longValue) {
      this.timestamp = (System.currentTimeMillis() + longValue);
    }

    public boolean matchesStateAndCurrentTimeMillis() {
      EntityPoseStack.ensureInitialized();
      long longValue = System.currentTimeMillis();
      return longValue < this.timestamp;
    }

    public void initialize() {}

    public boolean isAlive() {
      EntityPoseStack.ensureInitialized();
      return !this.livingEntity.isAlive() || this.livingEntity.getHealth() <= 0.0F;
    }

    public void resetEnabled() {
      this.enabled = true;
    }

    public boolean matchesState() {
      EntityPoseStack.ensureInitialized();
      return this.enabled || !this.matchesStateAndCurrentTimeMillis();
    }
  }
}
