package water.client.module.features;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.TreeMap;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import water.client.internal.ArrowTexture;
import water.client.internal.BooleanValueSetting;
import water.client.internal.EnglishGuiLabels;
import water.client.internal.FpsFixModule;
import water.client.internal.GuiKeyNames;
import water.client.internal.GuiRenderer;
import water.client.internal.MarkerHud;
import water.client.internal.ModeSetting;
import water.client.internal.Render2D;
import water.client.internal.SettingValue;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.ClickGuiModule;
import water.client.legacy.module.WaterClientModuleModule;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class HudModule extends FeatureModule {
  private static HudModule INSTANCE;
  private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
  private final ModeSetting hudFontSetting =
      new ModeSetting(
          "HUD Font",
          "Clean",
          "Clean",
          "Normal",
          "Minecraft",
          "Ubuntu",
          "Silkscreen",
          "Jersey M54",
          "One Slice");
  private final SettingValue<Boolean> watermarkSetting;
  private final SettingValue<Boolean> fpsSetting;
  private final SettingValue<Boolean> timeSetting;
  private final SettingValue<Boolean> moduleListSetting;
  private final SettingValue<Boolean> keybindsSetting;
  private final SettingValue<Boolean> armorSetting;
  private final SettingValue<Boolean> coordinatesSetting;
  private final SettingValue<Boolean> potionEffectsSetting;
  private final SettingValue<Boolean> notificationsSetting;
  private final SettingValue<Boolean> spotifyQueueSetting;
  private final SettingValue<Boolean> playerRadarSetting;
  private final SettingValue<Integer> radarRangeSetting;
  private final SettingValue<Boolean> chunkMinimapSetting;
  private final SettingValue<Integer> glassIntensitySetting;
  private final SettingValue<Boolean> glassBlurSetting;
  private final SettingValue<Integer> glassBlurStrengthSetting;
  private final SettingValue<Float> cornerRadiusSetting;
  private final SettingValue<Float> hudScaleSetting;
  private static final EnumMap<HudModule.Element, int[]> ELEMENTS =
      new EnumMap<>(HudModule.Element.class);
  private static final EnumMap<HudModule.Element, Float> FLOAT_VALUES_BY_ELEMENT =
      new EnumMap<>(HudModule.Element.class);

  public HudModule() {
    super("Hud", FeatureCategory.CLIENT);
    WaterModule.ensureInitialized();
    this.watermarkSetting = new SettingValue<>("Watermark", true);
    this.fpsSetting = new SettingValue<>("FPS", true);
    this.timeSetting = new SettingValue<>("Time", true);
    this.moduleListSetting = new SettingValue<>("Module List", true);
    this.keybindsSetting = new SettingValue<>("Keybinds", true);
    this.armorSetting = new SettingValue<>("Armor", true);
    this.coordinatesSetting = new SettingValue<>("Coordinates", false);
    this.potionEffectsSetting = new SettingValue<>("Potion Effects", true);
    this.notificationsSetting = new SettingValue<>("Notifications", true);
    this.spotifyQueueSetting = new SettingValue<>("Spotify Queue", false);
    this.playerRadarSetting = new SettingValue<>("Player Radar", true);
    this.radarRangeSetting = new SettingValue<>("Radar Range", 64, 16, 192);
    this.chunkMinimapSetting = new SettingValue<>("Chunk Minimap", true);
    this.glassIntensitySetting = new SettingValue<>("Glass Intensity", 100, 0, 100);
    this.glassBlurSetting = new SettingValue<>("Glass Blur", true);
    var settingValue = new SettingValue<>("Glass Blur Strength", 40, 0, 40);
    this.glassBlurStrengthSetting =
        settingValue.visibleWhen(
            () -> {
              return this.glassBlurSetting.getValue();
            });
    this.cornerRadiusSetting = new SettingValue<>("Corner Radius", 4.0F, 0.0F, 24.0F);
    this.hudScaleSetting = new SettingValue<>("HUD Scale", 1.0F, 0.5F, 3.0F);
    INSTANCE = this;
    SettingValue[] settingValueArray = new SettingValue[19];
    settingValueArray[0] = this.hudFontSetting;
    settingValueArray[1] = this.watermarkSetting;
    settingValueArray[2] = this.fpsSetting;
    settingValueArray[3] = this.timeSetting;
    settingValueArray[4] = this.moduleListSetting;
    settingValueArray[5] = this.keybindsSetting;
    settingValueArray[6] = this.armorSetting;
    settingValueArray[7] = this.glassIntensitySetting;
    settingValueArray[8] = this.glassBlurSetting;
    settingValueArray[9] = this.glassBlurStrengthSetting;
    settingValueArray[10] = this.cornerRadiusSetting;
    settingValueArray[11] = this.hudScaleSetting;
    settingValueArray[12] = this.coordinatesSetting;
    settingValueArray[13] = this.potionEffectsSetting;
    settingValueArray[14] = this.notificationsSetting;
    settingValueArray[15] = this.spotifyQueueSetting;
    settingValueArray[16] = this.chunkMinimapSetting;
    settingValueArray[17] = this.playerRadarSetting;
    settingValueArray[18] = this.radarRangeSetting;
    for (int index = 0; index < 19; index++) {
      SettingValue settingValue2 = settingValueArray[index];
      this.addSetting(settingValue2);
    }
    this.addSetting(
        new BooleanValueSetting(
            "Reset Layout",
            "Reset HUD positions",
            () -> {
              ELEMENTS.clear();
              FLOAT_VALUES_BY_ELEMENT.clear();
              ModuleManager.INSTANCE.write();
            }));
  }

  public static float clamp() {
    WaterModule.ensureInitialized();
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 0.65F;
    } else {
      HudModule hudModule = INSTANCE;
      floatValue =
          Math.clamp(hudModule.glassIntensitySetting.getValue().intValue() / 100.0F, 0.0F, 1.0F);
    }
    return floatValue;
  }

  public static float getAmount() {
    WaterModule.ensureInitialized();
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 1.0F;
    } else {
      HudModule hudModule = INSTANCE;
      floatValue = hudModule.hudScaleSetting.getValue();
    }
    return floatValue;
  }

  public static void setHudScale(float floatValue) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      HudModule hudModule = INSTANCE;
      hudModule.hudScaleSetting.setValue(Math.clamp(floatValue, 0.5F, 3.0F));
    }
  }

  public static boolean isEnabledForINSTANCE() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      HudModule hudModule = INSTANCE;
      if (hudModule.moduleListSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isEnabledForNotificationsSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      HudModule hudModule = INSTANCE;
      if (hudModule.notificationsSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isEnabledForSpotifyQueueSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      HudModule hudModule = INSTANCE;
      if (hudModule.spotifyQueueSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static float getWindow(HudModule.Element STAFF_LIST2) {
    WaterModule.ensureInitialized();
    return STAFF_LIST2 == HudModule.Element.SPOTIFY_HUD
        ? MusicHUDModule.getWindow()
        : FLOAT_VALUES_BY_ELEMENT.getOrDefault(STAFF_LIST2, 1.0F) * getAmount();
  }

  public static void clamp(HudModule.Element element, float floatValue) {
    WaterModule.ensureInitialized();
    if (element == HudModule.Element.SPOTIFY_HUD) {
      MusicHUDModule.setScale(Math.clamp(floatValue, 0.5F, 3.0F));
    } else {
      FLOAT_VALUES_BY_ELEMENT.put(element, Math.clamp(floatValue / getAmount(), 0.5F, 3.0F));
    }
    ModuleManager.INSTANCE.write();
  }

  public static float getOrDefault(HudModule.Element STAFF_LIST2) {
    return getWindow(STAFF_LIST2);
  }

  public static float getOrDefaultForFLOAT_VALUES_BY_ELEMENT(HudModule.Element element) {
    return FLOAT_VALUES_BY_ELEMENT.getOrDefault(element, 1.0F);
  }

  public static void isFinite(HudModule.Element element, float floatValue) {
    if (Float.isFinite(floatValue)) {
      FLOAT_VALUES_BY_ELEMENT.put(element, Math.clamp(floatValue, 0.5F, 3.0F));
    }
  }

  public static int[] computeIfAbsent(HudModule.Element SPOTIFY_HUD2) {
    return computeIfAbsentForELEMENTS(SPOTIFY_HUD2);
  }

  public static void resetTertiaryEnabled(
      HudModule.Element SPOTIFY_HUD2, int intValue, int intValue2) {
    WaterModule.ensureInitialized();
    int[] intValues = ELEMENTS.get(SPOTIFY_HUD2);
    if (intValues == null || intValues[0] != intValue || intValues[1] != intValue2) {
      ELEMENTS.put(SPOTIFY_HUD2, new int[] {intValue, intValue2});
      ModuleManager.INSTANCE.write();
    }
  }

  public static int[] computeIfAbsentForELEMENTS(HudModule.Element SPOTIFY_HUD2) {
    return ELEMENTS.computeIfAbsent(SPOTIFY_HUD2, HudModule::getWindowForInstance);
  }

  private static int[] getWindowForInstance(HudModule.Element element) {
    int scaledWidth = instance.getWindow().getScaledWidth();
    WaterModule.ensureInitialized();
    int scaledHeight = instance.getWindow().getScaledHeight();
    int[] intValues;
    switch (element) {
      case WATERMARK:
        intValues = new int[] {5, 5};
        break;
      case COORDINATES:
        intValues = new int[] {12, Math.max(12, scaledHeight - 40)};
        break;
      case INFO:
        intValues = new int[] {5, 5};
        break;
      case MODULE_LIST:
        intValues = new int[] {scaledWidth - 12, 12};
        break;
      case POTION_EFFECTS:
        intValues = new int[] {24, 150};
        break;
      case ARMOR:
        intValues = new int[] {Math.max(5, scaledWidth / 2 - 62), Math.max(5, scaledHeight - 80)};
        break;
      case KEYBINDS:
        intValues = new int[] {24, 65};
        break;
      case SPOTIFY_HUD:
        intValues = new int[] {Math.max(12, scaledWidth / 2 - 120), 12};
        break;
      case RADAR:
        intValues = new int[] {12, Math.max(5, scaledHeight - 205)};
        break;
      case STAFF_LIST:
        intValues = new int[] {12, Math.max(12, scaledHeight - 100)};
        break;
      case REGION_MAP:
        intValues = new int[] {Math.max(12, scaledWidth - 180), 160};
        break;
      case CHUNK_MINIMAP:
        intValues = new int[] {Math.max(5, scaledWidth - 116), Math.max(5, scaledHeight - 120)};
        break;
      default:
        throw new MatchException(null, null);
    }
    return intValues;
  }

  public static boolean isEnabled(HudModule.Element element) {
    WaterModule.ensureInitialized();
    if (element == HudModule.Element.STAFF_LIST) {
      return StaffDetectorModule.isEnabledForINSTANCE();
    }
    if (element == HudModule.Element.SPOTIFY_HUD) {
      return MusicHUDModule.isEnabledForINSTANCE();
    }
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      boolean flag;
      switch (element) {
        case WATERMARK:
          HudModule hudModule = INSTANCE;
          flag = hudModule.watermarkSetting.getValue();
          break;
        case COORDINATES:
          HudModule hudModule2 = INSTANCE;
          flag = hudModule2.coordinatesSetting.getValue();
          break;
        case INFO:
          label42:
          {
            HudModule hudModule3 = INSTANCE;
            if (!hudModule3.watermarkSetting.getValue()) {
              HudModule hudModule4 = INSTANCE;
              if (hudModule4.fpsSetting.getValue()) {
                break label42;
              }
              HudModule hudModule5 = INSTANCE;
              if (hudModule5.timeSetting.getValue()) {
                break label42;
              }
            }
            flag = false;
            break;
          }
          flag = true;
          break;
        case MODULE_LIST:
          HudModule hudModule6 = INSTANCE;
          flag = hudModule6.moduleListSetting.getValue();
          break;
        case POTION_EFFECTS:
          HudModule hudModule7 = INSTANCE;
          flag = hudModule7.potionEffectsSetting.getValue();
          break;
        case ARMOR:
          HudModule hudModule8 = INSTANCE;
          flag = hudModule8.armorSetting.getValue();
          break;
        case KEYBINDS:
          HudModule hudModule9 = INSTANCE;
          flag = hudModule9.keybindsSetting.getValue();
          break;
        case SPOTIFY_HUD:
        case STAFF_LIST:
        default:
          flag = false;
          break;
        case RADAR:
          HudModule hudModule10 = INSTANCE;
          flag = hudModule10.playerRadarSetting.getValue();
          break;
        case REGION_MAP:
          FeatureModule string = ModuleManager.INSTANCE.computeString("Region Map");
          flag = string != null && string.isEnabled();
          break;
        case CHUNK_MINIMAP:
          HudModule hudModule11 = INSTANCE;
          flag = hudModule11.chunkMinimapSetting.getValue();
      }
      return flag;
    } else {
      return false;
    }
  }

  private static List getElementCodec(boolean flag) {
    var treeMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    WaterModule.ensureInitialized();
    for (FeatureModule featureModule : ModuleManager.INSTANCE.getFeatureModules()) {
      if (!featureModule.getName().equals("ClickGUI")
          && !featureModule.getName().equals("Water +")
          && !featureModule.getName().equals("Hud")
          && (flag ? featureModule.getKeyBind() != 0 : featureModule.isEnabled())) {
        treeMap.put(
            featureModule.getName(),
            new HudModule.KeybindEntry(
                featureModule.getName(),
                featureModule.getKeyBind() == 0
                    ? ""
                    : GuiKeyNames.isBlank(featureModule.getKeyBind()),
                featureModule.isEnabled()));
      }
    }
    LegacyModuleManager instance2 = LegacyModuleManager.getINSTANCE();
    if (instance2 != null) {
      for (LegacyModule legacyModule : instance2.unmodifiableList()) {
        if ((flag || !(legacyModule instanceof WaterClientModuleModule))
            && !(legacyModule instanceof ClickGuiModule)
            && (flag
                ? legacyModule.getINSTANCE().matchesStateForKeyBind()
                : legacyModule.isEnabled())) {
          String name2 = EnglishGuiLabels.text(legacyModule.getString());
          treeMap.putIfAbsent(
              name2,
              new HudModule.KeybindEntry(
                  name2,
                  legacyModule.getINSTANCE().matchesStateForKeyBind()
                      ? legacyModule.getINSTANCE().computeString()
                      : "",
                  legacyModule.isEnabled()));
        }
      }
    }
    return new ArrayList(treeMap.values());
  }

  public static String computeHashCode() {
    WaterModule.ensureInitialized();
    String text;
    if (INSTANCE == null) {
      text = "Clean";
    } else {
      HudModule hudModule = INSTANCE;
      text = hudModule.hudFontSetting.getValue();
    }
    String text2 = text;
    switch (text2) {
      case "Ubuntu":
        text = "ubuntu";
        break;
      case "Silkscreen":
        text = "startup-silkscreen";
        break;
      case "Jersey M54":
        text = "jersey-m54";
        break;
      case "One Slice":
        text = "one-slice";
        break;
      default:
        text = "clean-inter";
    }
    return text;
  }

  public static GuiRenderer getEnabled(DrawContext drawContext) {
    GuiRenderer guiRenderer = new GuiRenderer(drawContext);
    guiRenderer.setEnabled(false);
    guiRenderer.setString(computeHashCode());
    return guiRenderer;
  }

  public static float isBlank(String text) {
    String id = computeHashCode();
    return Render2D.isBlank(id, text, 9.0F);
  }

  private static float isBlankWithString(String bind2) {
    return isBlank(bind2);
  }

  private static int max(HudModule.Element STAFF_LIST2) {
    return Math.max(
        1,
        Math.min(
            10,
            (int)
                ((instance.getWindow().getScaledHeight() / getWindow(STAFF_LIST2) - 65.0F)
                    / 13.0F)));
  }

  private static int[] isBlank(HudModule.Element STAFF_LIST2) {
    WaterModule.ensureInitialized();
    if (STAFF_LIST2 != HudModule.Element.MODULE_LIST && STAFF_LIST2 != HudModule.Element.KEYBINDS) {
      int[] intValues;
      switch (STAFF_LIST2) {
        case WATERMARK:
          intValues = new int[2];
          String bind2 = join(true);
          intValues[0] = (int) Math.ceil(isBlankWithString(bind2)) + 14;
          intValues[1] = 18;
          break;
        case COORDINATES:
          intValues = new int[2];
          String bind3 = getX();
          intValues[0] = (int) Math.ceil(isBlankWithString(bind3)) + 29;
          intValues[1] = 18;
          break;
        case INFO:
          intValues = new int[2];
          String bind4 = join(false);
          intValues[0] = (int) Math.ceil(isBlankWithString(bind4)) + 29;
          intValues[1] = 18;
          break;
        case MODULE_LIST:
        case KEYBINDS:
        default:
          intValues = new int[] {110, 110};
          break;
        case POTION_EFFECTS:
          intValues =
              new int[] {
                142,
                23
                    + Math.max(
                            1,
                            instance.player == null
                                ? 0
                                : Math.min(6, instance.player.getStatusEffects().size()))
                        * 13
              };
          break;
        case ARMOR:
          intValues = new int[] {124, 47};
          break;
        case SPOTIFY_HUD:
          intValues = new int[] {MusicHUDModule.round(), MusicHUDModule.roundAndMatchesState()};
          break;
        case RADAR:
          intValues = new int[] {146, 146};
          break;
        case STAFF_LIST:
          intValues =
              new int[] {
                148, 23 + Math.max(1, Math.min(6, StaffDetectorModule.getMap().size())) * 13
              };
          break;
        case REGION_MAP:
          intValues = new int[] {168, 200};
      }
      return intValues;
    } else {
      boolean flag = STAFF_LIST2 == HudModule.Element.KEYBINDS;
      List list = getElementCodec(flag);
      int intValue = 132;
      for (HudModule.KeybindEntry keybindEntry :
          (java.lang.Iterable<HudModule.KeybindEntry>) (java.lang.Iterable<?>) list) {
        String name2 = keybindEntry.name;
        float floatValue = isBlankWithString(name2);
        String bind5 = keybindEntry.bind;
        intValue =
            Math.max(intValue, (int) Math.ceil(floatValue + isBlankWithString(bind5) + 24.0F));
      }
      int size = list.size();
      int intValue2 = Math.min(size, max(STAFF_LIST2));
      return new int[] {
        Math.min(intValue, 208),
        23 + (int) (Math.max(1, intValue2) * 13.0F) + (list.size() > intValue2 ? 13 : 0)
      };
    }
  }

  public static int isBlankWithElement(HudModule.Element STAFF_LIST2) {
    return isBlank(STAFF_LIST2)[0];
  }

  public static int[] getWindowWithElement(HudModule.Element STAFF_LIST2) {
    int[] intValues = computeIfAbsentForELEMENTS(STAFF_LIST2);
    WaterModule.ensureInitialized();
    int[] intValues2 = isBlank(STAFF_LIST2);
    if (STAFF_LIST2 == HudModule.Element.SPOTIFY_HUD) {
      return new int[] {intValues[0], intValues[1], intValues2[0], intValues2[1]};
    }
    float floatValue = getWindow(STAFF_LIST2);
    int intValue =
        Math.max(0, (int) (instance.getWindow().getScaledWidth() / floatValue) - intValues2[0] - 4);
    int intValue2 =
        Math.max(
            0, (int) (instance.getWindow().getScaledHeight() / floatValue) - intValues2[1] - 4);
    int intValue3 =
        Math.clamp(
            STAFF_LIST2 == HudModule.Element.MODULE_LIST
                ? intValues[0] - intValues2[0]
                : intValues[0],
            0,
            intValue);
    int intValue4 = Math.clamp(intValues[1], 0, intValue2);
    return new int[] {intValue3, intValue4, intValues2[0], intValues2[1]};
  }

  public static int[] getWindow() {
    return getWindowWithElement(HudModule.Element.MODULE_LIST);
  }

  public static String getString(StatusEffectInstance statusEffectInstance) {
    return statusEffectInstance.getEffectType().value().getName().getString();
  }

  private static int getAlpha() {
    return WaterModule.getAlpha();
  }

  private static String getX() {
    return instance.player == null
        ? "XYZ  0  0  0"
        : String.format(
            Locale.ROOT,
            "XYZ  %.0f  %.0f  %.0f",
            instance.player.getX(),
            instance.player.getY(),
            instance.player.getZ());
  }

  private static String join(boolean flag) {
    WaterModule.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    if (flag) {
      arrayList.add("Water+");
    }
    label40:
    {
      if (INSTANCE != null) {
        HudModule hudModule = INSTANCE;
        if (!hudModule.fpsSetting.getValue()) {
          break label40;
        }
      }
      arrayList.add(FpsFixModule.isEnabled(instance.getCurrentFps()) + " Fps");
    }
    if (flag) {
      PlayerListEntry playerListEntry =
          instance.player != null && instance.getNetworkHandler() != null
              ? instance.getNetworkHandler().getPlayerListEntry(instance.player.getUuid())
              : null;
      arrayList.add((playerListEntry == null ? 0 : playerListEntry.getLatency()) + " Ping");
    }
    if (INSTANCE != null) {
      HudModule hudModule2 = INSTANCE;
      if (!hudModule2.timeSetting.getValue()) {
        return String.join("  ", arrayList);
      }
    }
    arrayList.add(LocalTime.now().format(DATE_TIME_FORMATTER));
    return String.join("  ", arrayList);
  }

  public static void applyHudModule(
      DrawContext drawContext,
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2) {
    clamp(guiRenderer, x, y, floatValue, floatValue2);
  }

  public static void clamp(
      DrawContext drawContext,
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    clamp(guiRenderer, x, y, floatValue, floatValue2, floatValue3);
  }

  private static void clamp(
      GuiRenderer guiRenderer, float x, float y, float floatValue, float floatValue2) {
    WaterModule.ensureInitialized();
    float floatValue3;
    if (INSTANCE == null) {
      floatValue3 = 4.0F;
    } else {
      HudModule hudModule = INSTANCE;
      floatValue3 = hudModule.cornerRadiusSetting.getValue();
    }
    clamp(guiRenderer, x, y, floatValue, floatValue2, floatValue3);
  }

  private static void clamp(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    float floatValue4;
    label12:
    {
      WaterModule.ensureInitialized();
      if (INSTANCE != null) {
        HudModule hudModule = INSTANCE;
        if (hudModule.glassBlurSetting.getValue()) {
          HudModule hudModule2 = INSTANCE;
          floatValue4 = hudModule2.glassBlurStrengthSetting.getValue().intValue();
          break label12;
        }
      }
      floatValue4 = 0.0F;
    }
    guiRenderer.panelGlass(
        x,
        y,
        floatValue,
        floatValue2,
        Math.max(0.0F, floatValue3),
        clamp(),
        floatValue4,
        605164827);
  }

  private static void applyGuiRenderer(
      GuiRenderer guiRenderer,
      String c,
      float floatValue,
      float floatValue2,
      float floatValue3,
      HudModule.Element STAFF_LIST2) {
    applyGuiRenderer(
        guiRenderer, STAFF_LIST2, (floatValue + 10.0F), (floatValue2 + 11.0F), 12.0F, -386533381);
    guiRenderer.text(c, floatValue + 23.0F, floatValue2 + 11.0F, 10.0F, -920069);
    guiRenderer.line(
        floatValue + 7.0F,
        floatValue2 + 21.0F,
        floatValue + floatValue3 - 7.0F,
        floatValue2 + 21.0F,
        0.55F,
        419430399);
  }

  private static void applyGuiRenderer(
      GuiRenderer guiRenderer,
      HudModule.Element element,
      float floatValue,
      float waterclient_chatAnimDisplacement,
      float floatValue2,
      int intValue) {
    float floatValue3 = floatValue2 / 24.0F;
    WaterModule.ensureInitialized();
    float floatValue4 = Math.max(0.75F, 2.0F * floatValue3);
    float floatValue5 = floatValue - 12.0F * floatValue3;
    float floatValue6 = waterclient_chatAnimDisplacement - 12.0F * floatValue3;
    switch (element) {
      case COORDINATES:
        guiRenderer.applyGuiRenderer(
            floatValue,
            waterclient_chatAnimDisplacement,
            10.0F * floatValue3,
            floatValue4,
            intValue);
        float[][] floatValuesArray =
            new float[][] {
              {16.24F, 7.76F}, {14.12F, 14.12F}, {7.76F, 16.24F}, {9.88F, 9.88F}, {16.24F, 7.76F}
            };
        int intValue2 = intValue;
        float[][] floatValuesArray2 = floatValuesArray;
        GuiRenderer guiRenderer2 = guiRenderer;
        floatValuesArray = floatValuesArray2;
        float[][] floatValuesArray3 = floatValuesArray;
        applyHudModule(
            guiRenderer2,
            floatValuesArray3,
            floatValue5,
            floatValue6,
            floatValue3,
            floatValue4,
            intValue2);
        break;
      case INFO:
        guiRenderer.applyGuiRenderer(
            floatValue,
            waterclient_chatAnimDisplacement,
            10.0F * floatValue3,
            floatValue4,
            intValue);
        guiRenderer.line(
            floatValue,
            waterclient_chatAnimDisplacement,
            floatValue,
            waterclient_chatAnimDisplacement - 6.0F * floatValue3,
            floatValue4 * 1.2F,
            intValue);
        guiRenderer.line(
            floatValue,
            waterclient_chatAnimDisplacement,
            floatValue + 4.0F * floatValue3,
            waterclient_chatAnimDisplacement,
            floatValue4 * 1.2F,
            intValue);
        break;
      case MODULE_LIST:
        for (int index = 0; index < 2; index++) {
          for (int index2 = 0; index2 < 2; index2++) {
            guiRenderer.rectOutline(
                floatValue5 + (3 + index2 * 11) * floatValue3,
                floatValue6 + (3 + index * 11) * floatValue3,
                7.0F * floatValue3,
                7.0F * floatValue3,
                1.0F * floatValue3,
                floatValue4,
                intValue);
          }
        }
        break;
      case POTION_EFFECTS:
        guiRenderer.line(
            floatValue5 + 9.0F * floatValue3,
            floatValue6 + 2.0F * floatValue3,
            floatValue5 + 15.0F * floatValue3,
            floatValue6 + 2.0F * floatValue3,
            floatValue4,
            intValue);
        guiRenderer.line(
            floatValue5 + 10.0F * floatValue3,
            floatValue6 + 2.0F * floatValue3,
            floatValue5 + 10.0F * floatValue3,
            floatValue6 + 8.0F * floatValue3,
            floatValue4,
            intValue);
        guiRenderer.line(
            floatValue5 + 14.0F * floatValue3,
            floatValue6 + 2.0F * floatValue3,
            floatValue5 + 14.0F * floatValue3,
            floatValue6 + 8.0F * floatValue3,
            floatValue4,
            intValue);
        float[][] floatValuesArray4 =
            new float[][] {
              {10.0F, 8.0F},
              {5.2F, 16.0F},
              {5.0F, 18.0F},
              {6.2F, 20.5F},
              {8.0F, 22.0F},
              {16.0F, 22.0F},
              {17.8F, 20.5F},
              {19.0F, 18.0F},
              {18.8F, 16.0F},
              {14.0F, 8.0F}
            };
        int intValue3 = intValue;
        GuiRenderer guiRenderer3 = guiRenderer;
        applyHudModule(
            guiRenderer3,
            floatValuesArray4,
            floatValue5,
            floatValue6,
            floatValue3,
            floatValue4,
            intValue3);
        guiRenderer.line(
            floatValue5 + 7.0F * floatValue3,
            floatValue6 + 17.0F * floatValue3,
            floatValue5 + 17.0F * floatValue3,
            floatValue6 + 17.0F * floatValue3,
            floatValue4,
            intValue);
        break;
      case ARMOR:
        float[][] floatValuesArray5 =
            new float[][] {
              {12.0F, 2.0F},
              {20.0F, 5.0F},
              {19.0F, 12.0F},
              {17.5F, 16.0F},
              {15.0F, 19.0F},
              {12.0F, 22.0F},
              {9.0F, 19.0F},
              {6.5F, 16.0F},
              {5.0F, 12.0F},
              {4.0F, 5.0F},
              {12.0F, 2.0F}
            };
        int intValue4 = intValue;
        GuiRenderer guiRenderer4 = guiRenderer;
        applyHudModule(
            guiRenderer4,
            floatValuesArray5,
            floatValue5,
            floatValue6,
            floatValue3,
            floatValue4,
            intValue4);
        break;
      case KEYBINDS:
        guiRenderer.rectOutline(
            floatValue5 + 2.0F * floatValue3,
            floatValue6 + 4.0F * floatValue3,
            20.0F * floatValue3,
            16.0F * floatValue3,
            2.0F * floatValue3,
            floatValue4,
            intValue);
        float[][] floatValuesArray6 =
            new float[][] {
              {6.0F, 8.0F},
              {10.0F, 8.0F},
              {14.0F, 8.0F},
              {18.0F, 8.0F},
              {8.0F, 12.0F},
              {12.0F, 12.0F},
              {16.0F, 12.0F}
            };
        for (float[] floatValues : floatValuesArray6) {
          guiRenderer.applyGuiRenderer(
              floatValue5 + floatValues[0] * floatValue3,
              floatValue6 + floatValues[1] * floatValue3,
              0.8F * floatValue3,
              intValue);
        }
        guiRenderer.line(
            floatValue5 + 7.0F * floatValue3,
            floatValue6 + 16.0F * floatValue3,
            floatValue5 + 17.0F * floatValue3,
            floatValue6 + 16.0F * floatValue3,
            floatValue4,
            intValue);
      case SPOTIFY_HUD:
      case RADAR:
      default:
        break;
      case STAFF_LIST:
        guiRenderer.applyGuiRenderer(
            floatValue5 + 9.0F * floatValue3,
            floatValue6 + 8.0F * floatValue3,
            4.0F * floatValue3,
            floatValue4,
            intValue);
        guiRenderer.applyGuiRenderer(
            floatValue5 + 17.0F * floatValue3,
            floatValue6 + 9.0F * floatValue3,
            3.0F * floatValue3,
            floatValue4,
            intValue);
        float[][] floatValuesArray7 =
            new float[][] {
              {2.0F, 21.0F},
              {2.5F, 18.0F},
              {4.5F, 16.0F},
              {7.0F, 15.0F},
              {11.0F, 15.0F},
              {13.5F, 16.0F},
              {15.5F, 18.0F},
              {16.0F, 21.0F}
            };
        int intValue5 = intValue;
        float[][] floatValuesArray8 = floatValuesArray7;
        GuiRenderer guiRenderer5 = guiRenderer;
        GuiRenderer guiRenderer6 = guiRenderer5;
        floatValuesArray7 = floatValuesArray8;
        float[][] floatValuesArray9 = floatValuesArray7;
        GuiRenderer guiRenderer7 = guiRenderer6;
        applyHudModule(
            guiRenderer7,
            floatValuesArray9,
            floatValue5,
            floatValue6,
            floatValue3,
            floatValue4,
            intValue5);
        floatValuesArray7 =
            new float[][] {{15.0F, 16.0F}, {18.0F, 16.0F}, {20.5F, 17.5F}, {22.0F, 20.5F}};
        int intValue6 = intValue;
        float[][] floatValuesArray10 = floatValuesArray7;
        GuiRenderer guiRenderer8 = guiRenderer;
        guiRenderer6 = guiRenderer8;
        floatValuesArray7 = floatValuesArray10;
        float[][] floatValuesArray11 = floatValuesArray7;
        GuiRenderer guiRenderer9 = guiRenderer6;
        applyHudModule(
            guiRenderer9,
            floatValuesArray11,
            floatValue5,
            floatValue6,
            floatValue3,
            floatValue4,
            intValue6);
    }
  }

  private static void applyHudModule(
      GuiRenderer guiRenderer,
      float[][] floatValuesArray,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    WaterModule.ensureInitialized();
    for (int index = 1; index < floatValuesArray.length; index++) {
      guiRenderer.line(
          floatValue + floatValuesArray[index - 1][0] * floatValue3,
          floatValue2 + floatValuesArray[index - 1][1] * floatValue3,
          floatValue + floatValuesArray[index][0] * floatValue3,
          floatValue2 + floatValuesArray[index][1] * floatValue3,
          floatValue4,
          intValue);
    }
  }

  private static String isInfinite(StatusEffectInstance statusEffectInstance) {
    WaterModule.ensureInitialized();
    if (statusEffectInstance.isInfinite()) {
      return "âˆž";
    }
    int intValue = Math.max(0, statusEffectInstance.getDuration() / 20);
    return String.format(Locale.ROOT, "%d:%02d", intValue / 60, intValue % 60);
  }

  private static String isBlank(String name2, float floatValue) {
    WaterModule.ensureInitialized();
    String bind2 = name2;
    if (isBlankWithString(bind2) <= floatValue) {
      return name2;
    }
    while (!name2.isEmpty()) {
      String bind3 = name2 + "â€¦";
      if (!(isBlankWithString(bind3) > floatValue)) {
        break;
      }
      name2 = name2.substring(0, name2.length() - 1);
    }
    return name2 + "â€¦";
  }

  public static void isEnabled(DrawContext drawContext) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null
        && INSTANCE.isEnabled()
        && instance.player != null
        && !instance.options.hudHidden
        && !instance.getDebugHud().shouldShowDebugHud()) {
      Render2D.getBatchedBlurRenderer(drawContext);
      try {
        for (HudModule.Element STAFF_LIST2 :
            new HudModule.Element[] {
              HudModule.Element.WATERMARK,
              HudModule.Element.INFO,
              HudModule.Element.KEYBINDS,
              HudModule.Element.MODULE_LIST,
              HudModule.Element.ARMOR,
              HudModule.Element.COORDINATES,
              HudModule.Element.POTION_EFFECTS,
              HudModule.Element.CHUNK_MINIMAP,
              HudModule.Element.RADAR
            }) {
          if (isEnabled(STAFF_LIST2)) {
            drawElement(drawContext, STAFF_LIST2);
          }
        }
      } finally {
        Render2D.flush();
      }
    }
  }

  private static void drawElement(DrawContext drawContext, HudModule.Element STAFF_LIST2) {
    int[] intValues = getWindowWithElement(STAFF_LIST2);
    float x = intValues[0];
    float y = intValues[1];
    float floatValue = intValues[2];
    float floatValue2 = intValues[3];
    WaterModule.ensureInitialized();
    drawContext.getMatrices().pushMatrix();
    label237:
    {
      try {
        float x2 = getWindow(STAFF_LIST2);
        drawContext.getMatrices().scale(x2, x2);
        if (STAFF_LIST2 == HudModule.Element.CHUNK_MINIMAP) {
          ArrowTexture.getMatrices(drawContext, getEnabled(drawContext), x, y, floatValue);
          return;
        }
        if (STAFF_LIST2 == HudModule.Element.RADAR) {
          GuiRenderer guiRenderer = getEnabled(drawContext);
          HudModule hudModule = INSTANCE;
          int value = hudModule.radarRangeSetting.getValue();
          getAlpha();
          MarkerHud.draw(drawContext, guiRenderer, x, y, floatValue, floatValue2, value);
          return;
        }
        GuiRenderer guiRenderer2 = getEnabled(drawContext);
        if (STAFF_LIST2 != HudModule.Element.MODULE_LIST) {
          clamp(guiRenderer2, x, y, floatValue, floatValue2);
          switch (STAFF_LIST2) {
            case WATERMARK:
            case INFO:
              if (STAFF_LIST2 == HudModule.Element.INFO) {
                applyGuiRenderer(
                    guiRenderer2, STAFF_LIST2, (x + 10.0F), (y + 9.0F), 14.0F, -657413);
              }
              boolean flag = STAFF_LIST2 == HudModule.Element.WATERMARK;
              guiRenderer2.text(
                  join(flag),
                  x + (STAFF_LIST2 == HudModule.Element.WATERMARK ? 7 : 24),
                  y + 9.0F,
                  9.0F,
                  -920069);
              return;
            case COORDINATES:
              float floatValue3 = x + 10.0F;
              float waterclient_chatAnimDisplacement = y + 9.0F;
              HudModule.Element element = STAFF_LIST2;
              applyGuiRenderer(
                  guiRenderer2,
                  element,
                  floatValue3,
                  waterclient_chatAnimDisplacement,
                  14.0F,
                  -657413);
              guiRenderer2.text(getX(), x + 24.0F, y + 9.0F, 9.0F, -920069);
              return;
            case MODULE_LIST:
            case KEYBINDS:
              boolean flag2 = STAFF_LIST2 == HudModule.Element.KEYBINDS;
              List list = getElementCodec(flag2);
              String c = flag2 ? "KeyBinds" : "Modules";
              HudModule.Element STAFF_LIST3 = STAFF_LIST2;
              applyGuiRenderer(guiRenderer2, c, x, y, floatValue, STAFF_LIST3);
              if (list.isEmpty()) {
                guiRenderer2.text(
                    flag2 ? "No keybinds" : "No active modules",
                    x + 7.0F,
                    y + 25.0F,
                    9.0F,
                    -7170402);
              }
              int size = list.size();
              HudModule.Element STAFF_LIST4 = STAFF_LIST2;
              int intValue = Math.min(size, max(STAFF_LIST4));
              for (int index = 0; index < intValue; index++) {
                HudModule.KeybindEntry keybindEntry = (HudModule.KeybindEntry) list.get(index);
                float floatValue4 = y + 25.0F + index * 13.0F;
                float floatValue5 = floatValue - 16.0F;
                float floatValue6;
                if (flag2) {
                  String bind2 = keybindEntry.bind;
                  floatValue6 = isBlankWithString(bind2) + 12.0F;
                } else {
                  floatValue6 = 0.0F;
                }
                floatValue6 = floatValue5 - floatValue6;
                String name2 = keybindEntry.name;
                String c2 = isBlank(name2, floatValue6);
                floatValue5 = x + 7.0F;
                guiRenderer2.text(
                    c2, floatValue5, floatValue4, 9.0F, keybindEntry.active ? -3946804 : -7170402);
                if (flag2) {
                  floatValue5 = x + floatValue - 7.0F;
                  String bind3 = keybindEntry.bind;
                  guiRenderer2.text(
                      keybindEntry.bind,
                      floatValue5 - isBlankWithString(bind3),
                      floatValue4,
                      9.0F,
                      -920069);
                }
              }
              if (list.size() > intValue) {
                guiRenderer2.text(
                    "+" + (list.size() - intValue) + " more",
                    x + 7.0F,
                    y + floatValue2 - 7.0F,
                    8.0F,
                    -7170402);
              }
              return;
            case POTION_EFFECTS:
              HudModule.Element STAFF_LIST5 = STAFF_LIST2;
              String c3 = "Potions";
              applyGuiRenderer(guiRenderer2, c3, x, y, floatValue, STAFF_LIST5);
              int index2 = 0;
              for (StatusEffectInstance statusEffectInstance : instance.player.getStatusEffects()) {
                if (index2 == 6) {
                  break;
                }
                float floatValue8 = y + 25.0F + index2++ * 13.0F;
                String bind4 = isInfinite(statusEffectInstance);
                String name3 =
                    getString(statusEffectInstance)
                        + (statusEffectInstance.getAmplifier() > 0
                            ? " " + (statusEffectInstance.getAmplifier() + 1)
                            : "");
                Identifier id =
                    Registries.STATUS_EFFECT.getId(statusEffectInstance.getEffectType().value());
                drawContext.drawGuiTexture(
                    RenderPipelines.GUI_TEXTURED,
                    id.withPrefixedPath("mob_effect/"),
                    (int) x + 6,
                    (int) (floatValue8 - 5.0F),
                    10,
                    10);
                float floatValue9 = floatValue - 36.0F;
                float floatValue10 = floatValue9 - isBlankWithString(bind4);
                guiRenderer2.text(
                    isBlank(name3, floatValue10), x + 21.0F, floatValue8, 9.0F, -7170402);
                floatValue9 = x + floatValue - 7.0F;
                guiRenderer2.text(
                    bind4, floatValue9 - isBlankWithString(bind4), floatValue8, 9.0F, -920069);
              }
              if (index2 == 0) {
                guiRenderer2.text("No active effects", x + 7.0F, y + 25.0F, 9.0F, -7170402);
              }
              return;
            case ARMOR:
              HudModule.Element STAFF_LIST6 = STAFF_LIST2;
              String c4 = "Armor";
              applyGuiRenderer(guiRenderer2, c4, x, y, floatValue, STAFF_LIST6);
              EquipmentSlot[] equipmentSlotArray =
                  new EquipmentSlot[] {
                    EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
                  };
              for (int index3 = 0; index3 < equipmentSlotArray.length; index3++) {
                float floatValue11 = x + 5.0F + index3 * 29;
                ItemStack equippedStack =
                    instance.player.getEquippedStack(equipmentSlotArray[index3]);
                if (equippedStack.isEmpty()) {
                  guiRenderer2.text("â€”", floatValue11 + 10.0F, y + 28.0F, 9.0F, -7170402);
                } else {
                  drawContext.drawItem(equippedStack, (int) floatValue11 + 6, (int) y + 17);
                  float floatValue12 =
                      equippedStack.isDamageable()
                          ? Math.clamp(
                              1.0F
                                  - (float) equippedStack.getDamage()
                                      / equippedStack.getMaxDamage(),
                              0.0F,
                              1.0F)
                          : 1.0F;
                  String c5 = Math.round(floatValue12 * 100.0F) + "%";
                  guiRenderer2.text(
                      c5,
                      floatValue11 + (28.0F - guiRenderer2.matchesState(c5, 8.0F)) / 2.0F,
                      y + 39.0F,
                      8.0F,
                      floatValue12 < 0.2F ? -31355 : -920069);
                }
              }
              break label237;
            default:
              return;
          }
        }
        guiRenderer2.setString("inter-medium");
        ArrayList arrayList = new ArrayList(getElementCodec(false));
        arrayList.removeIf(
            value2 -> {
              WaterModule.ensureInitialized();
              HudModule.KeybindEntry keybindEntry2 =
                  (water.client.module.features.HudModule.KeybindEntry) value2;
              return !keybindEntry2.active;
            });
        arrayList.sort(
            (value3, value4) -> {
              float floatValue13 =
                  guiRenderer2.matchesState(
                      ((water.client.module.features.HudModule.KeybindEntry) value4)
                          .name.toLowerCase(Locale.ROOT),
                      6.5F);
              HudModule.KeybindEntry keybindEntry3 =
                  (water.client.module.features.HudModule.KeybindEntry) value3;
              return Float.compare(
                  floatValue13,
                  guiRenderer2.matchesState(keybindEntry3.name.toLowerCase(Locale.ROOT), 6.5F));
            });
        int intValue2 =
            Math.min(
                arrayList.size(),
                (int) ((instance.getWindow().getScaledHeight() / x2 - y - 8.0F) / 8.0F));
        for (int index4 = 0; index4 < intValue2; index4++) {
          HudModule.KeybindEntry keybindEntry4 = (HudModule.KeybindEntry) arrayList.get(index4);
          String c6 = keybindEntry4.name.toLowerCase(Locale.ROOT);
          float y2 = y + index4 * 8.0F;
          guiRenderer2.text(
              c6,
              x + floatValue - 5.0F - guiRenderer2.matchesState(c6, 6.5F),
              y2 + 4.0F,
              6.5F,
              -5905215);
          guiRenderer2.applyGuiRenderer(x + floatValue - 2.0F, y2, 0.65F, 8.0F, 0.0F, -861543231);
        }
      } finally {
        drawContext.getMatrices().popMatrix();
      }
      return;
    }
  }

  public static void getMatrices(DrawContext drawContext) {
    WaterModule.ensureInitialized();
    if (StaffDetectorModule.isEnabledForINSTANCE()
        && instance.player != null
        && !instance.options.hudHidden
        && !instance.getDebugHud().shouldShowDebugHud()) {
      Render2D.getBatchedBlurRenderer(drawContext);
      drawContext.getMatrices().pushMatrix();
      try {
        int[] intValues = getWindowWithElement(HudModule.Element.STAFF_LIST);
        float x = getWindow(HudModule.Element.STAFF_LIST);
        drawContext.getMatrices().scale(x, x);
        GuiRenderer guiRenderer = getEnabled(drawContext);
        float floatValue = intValues[0];
        float floatValue2 = intValues[1];
        float floatValue3 = intValues[2];
        float floatValue4 = intValues[3];
        clamp(guiRenderer, floatValue, floatValue2, floatValue3, floatValue4);
        var map = StaffDetectorModule.getMap();
        float floatValue7 = intValues[0];
        floatValue2 = intValues[1];
        float floatValue8 = intValues[2];
        HudModule.Element STAFF_LIST2 = HudModule.Element.STAFF_LIST;
        applyGuiRenderer(
            guiRenderer, "Staff Detector", floatValue7, floatValue2, floatValue8, STAFF_LIST2);
        if (map.isEmpty()) {
          guiRenderer.text(
              "No staff detected", intValues[0] + 7, intValues[1] + 25, 9.0F, -7170402);
        }
        int index = 0;
        for (Entry entry : (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) map.entrySet()) {
          if (index == 6) {
            break;
          }
          float floatValue10 = intValues[1] + 25 + index++ * 13.0F;
          String name2 = (String) entry.getKey();
          floatValue = intValues[2] - 62;
          guiRenderer.text(
              isBlank(name2, floatValue), intValues[0] + 7, floatValue10, 9.0F, -7170402);
          String name3 = (String) entry.getValue();
          guiRenderer.text(
              isBlank(name3, 48.0F), intValues[0] + intValues[2] - 55, floatValue10, 9.0F, -920069);
        }
      } finally {
        drawContext.getMatrices().popMatrix();
        Render2D.flush();
      }
    }
  }

  public enum Element {
    WATERMARK("Watermark"),
    COORDINATES("Coordinates"),
    INFO("FPS / Time"),
    MODULE_LIST("Active Modules"),
    POTION_EFFECTS("Potion Effects"),
    ARMOR("Armor"),
    KEYBINDS("Keybinds"),
    SPOTIFY_HUD("Music HUD"),
    RADAR("Radar"),
    STAFF_LIST("Staff Detector"),
    REGION_MAP("Region Map"),
    CHUNK_MINIMAP("Chunk Minimap");
    public final String label;

    Element(String label2) {
      this.label = label2;
    }
  }

  private record KeybindEntry(String name, String bind, boolean active) {
    public String name() {
      return this.name;
    }

    public String bind() {
      return this.bind;
    }

    public boolean active() {
      return this.active;
    }
  }
}
