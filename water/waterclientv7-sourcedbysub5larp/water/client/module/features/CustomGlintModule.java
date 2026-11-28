package water.client.module.features;

import java.awt.Color;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import water.client.internal.ModeOption;
import water.client.internal.ModeSetting;
import water.client.internal.MultiSelectionSetting;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class CustomGlintModule extends FeatureModule {
  private static CustomGlintModule INSTANCE;
  private final ModeSetting itemStyleSetting =
      new ModeSetting("Item Style", "Classic", "Classic", "Waves", "Stars");
  private final SettingValue<Boolean> linkArmorStyleSetting =
      new SettingValue<>("Link Armor Style", true);
  private final ModeSetting armorStyleSetting =
      new ModeSetting("Armor Style", "Classic", "Classic", "Waves", "Stars");
  private final ModeSetting colorModeSetting =
      new ModeSetting("Color Mode", "Static", "Static", "Rainbow");
  private final SettingValue<Float> glintScaleSetting =
      new SettingValue<>("Glint Scale", 1.0F, 0.25F, 4.0F);
  private final SettingValue<Float> rainbowSpeedSetting =
      new SettingValue<>("Rainbow Speed", 0.2F, 0.02F, 2.0F);
  private final SettingValue<Float> speedSetting = new SettingValue<>("Speed", 0.75F, 0.05F, 10.0F);
  private final SettingValue<Float> strengthSetting =
      new SettingValue<>("Strength", 1.0F, 0.0F, 1.0F);
  private final SettingValue<Color> itemColorSetting =
      getHSBColor("Item Color", 74.0F, 0.42F, 0.95F);
  private final SettingValue<Color> helmetColorSetting =
      getHSBColor("Helmet Color", 58.0F, 0.36F, 1.0F);
  private final SettingValue<Color> chestplateColorSetting =
      getHSBColor("Chestplate Color", 74.0F, 0.42F, 0.95F);
  private final SettingValue<Color> leggingsColorSetting =
      getHSBColor("Leggings Color", 44.0F, 0.45F, 1.0F);
  private final SettingValue<Color> bootsColorSetting =
      getHSBColor("Boots Color", 88.0F, 0.38F, 0.98F);
  private final SettingValue<Boolean> pulseSetting = new SettingValue<>("Pulse", false);
  private final SettingValue<Boolean> forceGlintSetting = new SettingValue<>("Force Glint", true);
  private final MultiSelectionSetting itemsSetting =
      new MultiSelectionSetting(
          "Items",
          Arrays.stream(
                  new String[] {
                    "All",
                    "Totem",
                    "Swords",
                    "Axes",
                    "Pickaxes",
                    "Shovels",
                    "Hoes",
                    "Bow",
                    "Crossbow",
                    "Trident",
                    "Mace",
                    "Shield",
                    "Armor"
                  })
              .map(value2 -> new ModeOption(value2, value2, ItemStack.EMPTY))
              .toArray(ModeOption[]::new));
  private Double value;

  public CustomGlintModule() {
    super("Custom Glint", FeatureCategory.RENDER);
    INSTANCE = this;
    this.itemsSetting.getValue().add("All");
    this.addSetting(this.itemStyleSetting);
    this.addSetting(this.linkArmorStyleSetting);
    this.addSetting(
        this.armorStyleSetting.visibleWhen(() -> !this.linkArmorStyleSetting.getValue()));
    this.addSetting(this.colorModeSetting);
    this.addSetting(this.glintScaleSetting);
    this.addSetting(
        this.rainbowSpeedSetting.visibleWhen(
            () -> this.colorModeSetting.equalsIgnoreCase("Rainbow")));
    SettingValue[] settingValueArray =
        new SettingValue[] {
          this.speedSetting,
          this.strengthSetting,
          this.itemColorSetting,
          this.helmetColorSetting,
          this.chestplateColorSetting,
          this.leggingsColorSetting,
          this.bootsColorSetting,
          this.itemsSetting,
          this.pulseSetting,
          this.forceGlintSetting
        };
    for (int index = 0; index < 10; index++) {
      SettingValue settingValue = settingValueArray[index];
      this.addSetting(settingValue);
    }
  }

  private static SettingValue<Color> getHSBColor(
      String name, float floatValue, float saturation, float brightness) {
    return new SettingValue<>(name, Color.getHSBColor(floatValue / 360.0F, saturation, brightness));
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static int isEnabledForItemColorSetting() {
    int intValue;
    if (isEnabledForINSTANCE()) {
      Color value2 = INSTANCE.itemColorSetting.getValue();
      intValue = getRGB(value2, 0.0F);
    } else {
      intValue = -1;
    }
    return intValue;
  }

  public static double isEnabledForSpeedSetting() {
    return isEnabledForINSTANCE()
        ? Math.clamp(INSTANCE.speedSetting.getValue(), 0.05F, 10.0F)
        : 1.0;
  }

  public static int isEnabled(ItemStack itemStack) {
    if (isEnabledForINSTANCE() && itemStack != null && !itemStack.isEmpty()) {
      String path = Registries.ITEM.getId(itemStack.getItem()).getPath();
      SettingValue settingValue =
          path.endsWith("_helmet")
              ? INSTANCE.helmetColorSetting
              : (path.endsWith("_chestplate")
                  ? INSTANCE.chestplateColorSetting
                  : (path.endsWith("_leggings")
                      ? INSTANCE.leggingsColorSetting
                      : (path.endsWith("_boots")
                          ? INSTANCE.bootsColorSetting
                          : INSTANCE.itemColorSetting)));
      Color color = (Color) settingValue.getValue();
      float floatValue = path.hashCode() * 1.0E-5F;
      return getRGB(color, floatValue);
    } else {
      return isEnabledForItemColorSetting();
    }
  }

  public static boolean matchesString(ItemStack itemStack) {
    if (isEnabledForINSTANCE() && INSTANCE.forceGlintSetting.getValue() && !itemStack.isEmpty()) {
      MultiSelectionSetting itemsSetting2 = INSTANCE.itemsSetting;
      if (itemsSetting2.matchesString("All")) {
        return true;
      }
      String path = Registries.ITEM.getId(itemStack.getItem()).getPath();
      return itemsSetting2.matchesString("Totem") && path.equals("totem_of_undying")
          || itemsSetting2.matchesString("Swords") && path.endsWith("_sword")
          || itemsSetting2.matchesString("Axes") && path.endsWith("_axe")
          || itemsSetting2.matchesString("Pickaxes") && path.endsWith("_pickaxe")
          || itemsSetting2.matchesString("Shovels") && path.endsWith("_shovel")
          || itemsSetting2.matchesString("Hoes") && path.endsWith("_hoe")
          || itemsSetting2.matchesString("Bow") && path.equals("bow")
          || itemsSetting2.matchesString("Crossbow") && path.equals("crossbow")
          || itemsSetting2.matchesString("Trident") && path.equals("trident")
          || itemsSetting2.matchesString("Mace") && path.equals("mace")
          || itemsSetting2.matchesString("Shield") && path.equals("shield")
          || itemsSetting2.matchesString("Armor")
              && (path.endsWith("_helmet")
                  || path.endsWith("_chestplate")
                  || path.endsWith("_leggings")
                  || path.endsWith("_boots"));
    } else {
      return false;
    }
  }

  private static int getRGB(Color color, float floatValue) {
    if (INSTANCE.colorModeSetting.equalsIgnoreCase("Rainbow")) {
      float floatValue2 =
          (float)
              ((System.nanoTime() / 1.0E9 * INSTANCE.rainbowSpeedSetting.getValue().floatValue()
                      + floatValue)
                  % 1.0);
      return Color.HSBtoRGB(floatValue2, 0.7F, 1.0F);
    } else {
      return color.getRGB();
    }
  }

  public static float isEnabledForGlintScaleSetting() {
    return isEnabledForINSTANCE() ? INSTANCE.glintScaleSetting.getValue() : 1.0F;
  }

  public static Identifier isEnabled(Identifier identifier) {
    if (isEnabledForINSTANCE() && identifier.getNamespace().equals("minecraft")) {
      String path = identifier.getPath();
      boolean flag = path.equals("textures/misc/enchanted_glint_armor.png");
      if (!flag && !path.equals("textures/misc/enchanted_glint_item.png")) {
        return identifier;
      }
      String value2 =
          (flag && !INSTANCE.linkArmorStyleSetting.getValue()
                  ? INSTANCE.armorStyleSetting
                  : INSTANCE.itemStyleSetting)
              .getValue();
      return value2.equals("Classic")
          ? Identifier.of("waterclient", path.replace("textures/misc/", "textures/glint/"))
          : Identifier.of(
              "waterclient", "textures/glint/" + value2.toLowerCase(Locale.ROOT) + ".png");
    } else {
      return identifier;
    }
  }

  @Override
  public void onEnable() {
    this.getGlintStrength();
  }

  @Override
  public void onTick() {
    this.getGlintStrength();
  }

  private void getGlintStrength() {
    if (instance.options != null) {
      if (this.value == null) {
        this.value = instance.options.getGlintStrength().getValue();
      }
      double value2 = Math.clamp(this.strengthSetting.getValue(), 0.0F, 1.0F);
      if (this.pulseSetting.getValue()) {
        value2 *= 0.82 + 0.18 * Math.sin(System.currentTimeMillis() / 260.0);
      }
      instance.options.getGlintStrength().setValue(value2);
    }
  }

  @Override
  public void onDisable() {
    if (this.value != null && instance.options != null) {
      instance.options.getGlintStrength().setValue(this.value);
    }
    this.value = null;
  }
}
