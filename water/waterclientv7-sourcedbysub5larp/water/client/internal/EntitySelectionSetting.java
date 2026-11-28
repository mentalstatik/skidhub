package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class EntitySelectionSetting extends SettingValue<Set<EntityType<?>>> {
  private final List<EntityType<?>> entityTypes;
  private long value;

  public EntitySelectionSetting(String name, EntityType<?>... entityTypeArray) {
    EntityType[] entityTypeArray2 = entityTypeArray;
    super(name, getAddAll(entityTypeArray2));
    this.entityTypes =
        Registries.ENTITY_TYPE.stream()
            .filter(EntitySelectionSetting::canSpawnGroup)
            .sorted(Comparator.comparing(this::getString, String.CASE_INSENSITIVE_ORDER))
            .toList();
  }

  private static boolean canSpawnGroup(EntityType entityType) {
    SpawnGroup spawnGroup = entityType.getSpawnGroup();
    return spawnGroup == SpawnGroup.MONSTER
        || spawnGroup == SpawnGroup.CREATURE
        || spawnGroup == SpawnGroup.AMBIENT
        || spawnGroup == SpawnGroup.AXOLOTLS
        || spawnGroup == SpawnGroup.UNDERGROUND_WATER_CREATURE
        || spawnGroup == SpawnGroup.WATER_CREATURE
        || spawnGroup == SpawnGroup.WATER_AMBIENT;
  }

  public void setValue(Set<EntityType<?>> value2) {
    LinkedHashSet value3 = new LinkedHashSet();
    if (value2 != null) {
      for (EntityType entityType : value2) {
        if (entityType != null) {
          value3.add(entityType);
        }
      }
    }
    super.setValue(value3);
    this.value = (this.value + 1L);
  }

  public boolean matchesEntityType(EntityType<?> entityType) {
    return entityType != null && this.getValue().contains(entityType);
  }

  public void remove(EntityType<?> entityType) {
    if (entityType != null) {
      var value2 = new LinkedHashSet<>(this.getValue());
      if (!value2.add(entityType)) {
        value2.remove(entityType);
      }
      this.setValue(value2);
    }
  }

  public void setValue() {
    if (!this.getValue().isEmpty()) {
      this.setValue(Collections.emptySet());
    }
  }

  public int getCount() {
    return this.getValue().size();
  }

  public long getValueForValue() {
    return this.value;
  }

  public Set<EntityType<?>> unmodifiableSet() {
    return Collections.unmodifiableSet(this.getValue());
  }

  public List<EntityType<?>> getEntityTypes() {
    return this.entityTypes;
  }

  public List<EntityType<?>> getId(String text) {
    String text2 = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    if (text2.isEmpty()) {
      return this.entityTypes;
    }
    ArrayList arrayList = new ArrayList();
    for (EntityType value2 : this.entityTypes) {
      String text3 = this.getString(value2).toLowerCase(Locale.ROOT);
      Identifier id = Registries.ENTITY_TYPE.getId(value2);
      String text4 = id == null ? "" : id.toString().toLowerCase(Locale.ROOT);
      if (text3.contains(text2) || text4.contains(text2)) {
        arrayList.add(value2);
      }
    }
    return arrayList;
  }

  public String getString(EntityType<?> entityType) {
    try {
      return entityType.getName().getString();
    } catch (Exception failure) {
      Identifier id = Registries.ENTITY_TYPE.getId((EntityType<?>) entityType);
      return id == null ? "Mob" : id.getPath();
    }
  }

  public String getString() {
    if (this.getValue().isEmpty()) {
      return "None";
    }
    EntityType entityType = this.getValue().iterator().next();
    String string = this.getString(entityType);
    int intValue = this.getValue().size() - 1;
    return intValue > 0 ? string + " +" + intValue : string;
  }

  private static Set getAddAll(EntityType... entityTypeArray) {
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    if (entityTypeArray != null) {
      Collections.addAll(linkedHashSet, entityTypeArray);
      linkedHashSet.remove(null);
    }
    return linkedHashSet;
  }
}
