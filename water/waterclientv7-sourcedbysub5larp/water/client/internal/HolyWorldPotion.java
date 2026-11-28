package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;

public enum HolyWorldPotion {
  POTION_HLOPUSHKA(
      "Хлопушка",
      16724530,
      List.of(
          computePotionEffect(StatusEffects.SLOWNESS, 200, 9),
          computePotionEffect(StatusEffects.SPEED, 400, 4),
          computePotionEffect(StatusEffects.BLINDNESS, 100, 9),
          computePotionEffect(StatusEffects.GLOWING, 3600, 0))),
  POTION_RADIATION(
      "Радиация",
      16724530,
      List.of(
          computePotionEffect(StatusEffects.POISON, 1200, 1),
          computePotionEffect(StatusEffects.WITHER, 1200, 1),
          computePotionEffect(StatusEffects.SLOWNESS, 1800, 2),
          computePotionEffect(StatusEffects.HUNGER, 1200, 4),
          computePotionEffect(StatusEffects.GLOWING, 2400, 0))),
  POTION_SLEEP(
      "Снотворное",
      16724530,
      List.of(
          computePotionEffect(StatusEffects.WEAKNESS, 1800, 1),
          computePotionEffect(StatusEffects.MINING_FATIGUE, 200, 1),
          computePotionEffect(StatusEffects.WITHER, 1800, 2),
          computePotionEffect(StatusEffects.BLINDNESS, 200, 0))),
  POTION_HOLY_WATER(
      "Святая вода",
      3329330,
      List.of(
          computePotionEffect(StatusEffects.REGENERATION, 900, 1),
          computePotionEffect(StatusEffects.INVISIBILITY, 12000, 1),
          computePotionEffect(StatusEffects.INSTANT_HEALTH, 0, 1))),
  POTION_RAGE(
      "Гнева",
      3329330,
      List.of(
          computePotionEffect(StatusEffects.STRENGTH, 600, 4),
          computePotionEffect(StatusEffects.SLOWNESS, 600, 3))),
  POTION_PALADIN(
      "Палладина",
      3329330,
      List.of(
          computePotionEffect(StatusEffects.RESISTANCE, 12000, 0),
          computePotionEffect(StatusEffects.FIRE_RESISTANCE, 12000, 0),
          computePotionEffect(StatusEffects.HEALTH_BOOST, 1200, 2),
          computePotionEffect(StatusEffects.INVISIBILITY, 18000, 0))),
  POTION_ASSASSIN(
      "Ассасина",
      3329330,
      List.of(
          computePotionEffect(StatusEffects.STRENGTH, 1200, 3),
          computePotionEffect(StatusEffects.SPEED, 6000, 2),
          computePotionEffect(StatusEffects.HASTE, 1200, 0),
          computePotionEffect(StatusEffects.INSTANT_DAMAGE, 0, 1)));

  private final String displayName;
  private final int defaultColor;
  private final List<HolyWorldPotion.PotionEffect> potionEffects;

  HolyWorldPotion(
      String displayName2, int defaultColor2, List<HolyWorldPotion.PotionEffect> potionEffects2) {
    this.displayName = displayName2;
    this.defaultColor = defaultColor2;
    this.potionEffects = potionEffects2;
  }

  private static HolyWorldPotion.PotionEffect computePotionEffect(
      RegistryEntry<StatusEffect> effect2, int duration2, int amplifier2) {
    return new HolyWorldPotion.PotionEffect(effect2, duration2, amplifier2);
  }

  public static HolyWorldPotion getItem(ItemStack itemStack, HolyWorldPotion.ItemKind POTION2) {
    if (POTION2 == HolyWorldPotion.ItemKind.POTION && itemStack != null && !itemStack.isEmpty()) {
      if (itemStack.getItem() != Items.SPLASH_POTION
          && itemStack.getItem() != Items.LINGERING_POTION) {
        return null;
      }
      if (canString(itemStack)) {
        return null;
      }
      for (HolyWorldPotion holyWorldPotion : values()) {
        if (holyWorldPotion.canEffects(itemStack)) {
          return holyWorldPotion;
        }
      }
      return null;
    } else {
      return null;
    }
  }

  public String getDisplayName() {
    return this.displayName;
  }

  public int getDefaultColor() {
    return this.defaultColor;
  }

  public HolyWorldPotion.ItemKind group() {
    return HolyWorldPotion.ItemKind.POTION;
  }

  private static boolean canString(ItemStack itemStack) {
    LoreComponent loreComponent = itemStack.get(DataComponentTypes.LORE);
    if (loreComponent != null && !loreComponent.lines().isEmpty()) {
      for (Text text : loreComponent.lines()) {
        String string = text.getString();
        if (string.contains("Нажмите, чтобы перейти") || string.contains("Раздел открыт")) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }

  private boolean canEffects(ItemStack itemStack) {
    PotionContentsComponent potionContentsComponent =
        itemStack.get(DataComponentTypes.POTION_CONTENTS);
    if (potionContentsComponent == null) {
      return false;
    }
    ArrayList arrayList = new ArrayList();
    for (StatusEffectInstance statusEffectInstance : potionContentsComponent.getEffects()) {
      arrayList.add(statusEffectInstance);
    }
    int size = arrayList.size();
    if (size != this.potionEffects.size()) {
      return false;
    }
    for (HolyWorldPotion.PotionEffect potionEffect : this.potionEffects) {
      boolean flag = false;
      for (StatusEffectInstance statusEffectInstance2 :
          (java.lang.Iterable<StatusEffectInstance>) (java.lang.Iterable<?>) arrayList) {
        if (potionEffect.matches(statusEffectInstance2)) {
          flag = true;
          break;
        }
      }
      if (!flag) {
        return false;
      }
    }
    return true;
  }

  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)

  public enum ItemKind {
    POTION;
    // Please report this to the Vineflower issue tracker, at
    // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have
    // the rights to distribute it!)
  }

  public record PotionEffect(RegistryEntry<StatusEffect> effect, int duration, int amplifier) {
    public boolean matches(StatusEffectInstance statusEffectInstance) {
      var effectType = statusEffectInstance.getEffectType();
      if (effectType.equals(this.effect)) {
        int duration2 = statusEffectInstance.getDuration();
        if (duration2 == this.duration) {
          int amplifier2 = statusEffectInstance.getAmplifier();
          if (amplifier2 == this.amplifier) {
            return true;
          }
        }
      }
      return false;
    }

    public RegistryEntry<StatusEffect> effect() {
      return this.effect;
    }

    public int duration() {
      return this.duration;
    }

    public int amplifier() {
      return this.amplifier;
    }
  }
}
