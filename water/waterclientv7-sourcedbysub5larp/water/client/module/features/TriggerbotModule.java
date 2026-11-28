package water.client.module.features;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class TriggerbotModule extends FeatureModule {
  private final SettingValue<Boolean> onlyCritSetting = new SettingValue<>("Only Crit", false);
  private final SettingValue<Boolean> checkShieldSetting =
      new SettingValue<>("Check Shield", false);
  private int count;

  public TriggerbotModule() {
    super("Triggerbot", FeatureCategory.COMBAT);
    this.count = 0;
    this.addSetting(this.onlyCritSetting);
    this.addSetting(this.checkShieldSetting);
  }

  @Override
  public void onEnable() {
    this.count = 0;
  }

  @Override
  public void onDisable() {
    this.count = 0;
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.world != null) {
      if (instance.currentScreen == null) {
        if (this.count > 0) {
          this.count--;
        } else if (instance.crosshairTarget != null
            && instance.crosshairTarget.getType() == Type.ENTITY) {
          if (instance.crosshairTarget instanceof EntityHitResult entityHitResult) {
            Entity entity = entityHitResult.getEntity();
            if (entity instanceof LivingEntity) {
              if (entity != instance.player) {
                if (!(entity instanceof PlayerEntity playerEntity
                    && FriendsModule.matchesState()
                    && FriendsModule.isEnabledForINSTANCE(playerEntity.getName().getString()))) {
                  if (!instance.options.attackKey.isPressed()) {
                    LivingEntity livingEntity = (LivingEntity) entity;
                    if (this.isOnGround(livingEntity)) {
                      this.attackEntity(entity);
                      this.count = 9;
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private boolean isOnGround(LivingEntity livingEntity) {
    if (this.onlyCritSetting.getValue()) {
      ClientPlayerEntity player = instance.player;
      PlayerEntity playerEntity = player;
      if (!this.isOnGround(playerEntity)) {
        return false;
      }
    }
    if (this.checkShieldSetting.getValue()) {
      if (this.canItem(livingEntity)) {
        return false;
      }
    }
    return true;
  }

  private boolean canItem(LivingEntity livingEntity) {
    ItemStack mainHandStack = livingEntity.getMainHandStack();
    ItemStack offHandStack = livingEntity.getOffHandStack();
    return mainHandStack.getItem() == Items.SHIELD || offHandStack.getItem() == Items.SHIELD;
  }

  private boolean isOnGround(PlayerEntity playerEntity) {
    if (playerEntity.fallDistance <= 0.05F) {
      return false;
    } else if (playerEntity.isOnGround()) {
      return false;
    } else {
      return !playerEntity.isTouchingWater()
              && !playerEntity.isInLava()
              && !playerEntity.isClimbing()
              && !playerEntity.hasVehicle()
          ? !playerEntity.isSprinting()
          : false;
    }
  }

  private void attackEntity(Entity target) {
    instance.interactionManager.attackEntity(instance.player, target);
    instance.player.swingHand(Hand.MAIN_HAND);
  }
}
