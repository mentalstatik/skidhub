package water.client.module.features;

import java.util.ArrayList;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.EntityType;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AntiTrapModule extends FeatureModule {
  private final SettingValue<Boolean> armorStandsSetting = new SettingValue<>("Armor Stands", true);
  private final SettingValue<Boolean> minecartsSetting = new SettingValue<>("Minecarts", true);
  private final SettingValue<Boolean> chestMinecartsSetting =
      new SettingValue<>("Chest Minecarts", true);
  private final SettingValue<Boolean> hopperMinecartsSetting =
      new SettingValue<>("Hopper Minecarts", true);

  public AntiTrapModule() {
    super("AntiTrap", FeatureCategory.DONUT);
    this.addSetting(this.armorStandsSetting);
    this.addSetting(this.minecartsSetting);
    this.addSetting(this.chestMinecartsSetting);
    this.addSetting(this.hopperMinecartsSetting);
  }

  @Override
  public void onEnable() {
    this.removeTrapEntities();
  }

  @Override
  public void onTick() {
    this.removeTrapEntities();
  }

  private void removeTrapEntities() {
    if (instance.world != null) {
      ArrayList arrayList = new ArrayList();
      var entities = instance.world.getEntities();
      entities.forEach(
          entity -> {
            SpawnerProtectModule.ensureInitialized();
            if (entity != null) {
              EntityType type = entity.getType();
              if (this.matchesEntityType(type)) {
                arrayList.add(entity);
              }
            }
          });
      arrayList.forEach(
          value -> {
            SpawnerProtectModule.ensureInitialized();
            if (!((net.minecraft.entity.Entity) value).isRemoved()) {
              ((net.minecraft.entity.Entity) value).remove(RemovalReason.DISCARDED);
            }
          });
    }
  }

  private boolean matchesEntityType(EntityType entityType) {
    SpawnerProtectModule.ensureInitialized();
    if (entityType == null) {
      return false;
    }
    if (this.armorStandsSetting.getValue() && entityType.equals(EntityType.ARMOR_STAND)) {
      return true;
    }
    if (this.minecartsSetting.getValue() && entityType.equals(EntityType.MINECART)) {
      return true;
    }
    if (this.chestMinecartsSetting.getValue() && entityType.equals(EntityType.CHEST_MINECART)) {
      return true;
    }
    return this.hopperMinecartsSetting.getValue() && entityType.equals(EntityType.HOPPER_MINECART);
  }
}
