package water.client.module.features;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class StaffDetectorModule extends FeatureModule {
  private final SettingValue<Boolean> chatAlertSetting = new SettingValue<>("Chat Alert", true);
  private final SettingValue<Boolean> hudSetting = new SettingValue<>("HUD", true);
  private final SettingValue<Boolean> byNameSetting = new SettingValue<>("By Name", true);
  private final SettingValue<Boolean> byRankTagSetting = new SettingValue<>("By Rank Tag", true);
  private static final List<String> STRINGS =
      Arrays.asList(
          "admin",
          "mod",
          "moderator",
          "staff",
          "owner",
          "helper",
          "dev",
          "developer",
          "manager",
          "support",
          "cm",
          "sr",
          "junior",
          "head",
          "operator",
          "sentinel");
  private static final Set<String> STRINGSSet =
      new HashSet<>(
          Arrays.asList(
              "archivepedro",
              "evify",
              "noah",
              "zababi",
              "nathan",
              "owen1212055",
              "w1zox_",
              "itszdeath",
              "gsmusie",
              "frwost",
              "fluffymaster07",
              "showered",
              "pastagamer",
              "bautiegar",
              "bloodsplulse",
              "munkerlich",
              "chaon",
              "evxn",
              "ryuui_",
              "shyalyy",
              "ogsummer",
              "itsdefrealme",
              "lzouzmp5",
              "dough4",
              "fallerfly",
              "donutsmp",
              "donut",
              "notsobot",
              "pastagamer08"));
  private final Map<String, String> stringsByString = new LinkedHashMap<>();
  private final Set<String> strings = new HashSet<>();
  private final Map<String, Identifier> identifiersByString = new LinkedHashMap<>();
  private int count;
  private static StaffDetectorModule INSTANCE;

  public StaffDetectorModule() {
    super("Staff Detector", FeatureCategory.DONUT);
    this.count = 0;
    this.addSetting(this.chatAlertSetting);
    this.addSetting(this.hudSetting);
    this.addSetting(this.byNameSetting);
    this.addSetting(this.byRankTagSetting);
    INSTANCE = this;
  }

  @Override
  public void onEnable() {
    this.stringsByString.clear();
    this.strings.clear();
    this.identifiersByString.clear();
    this.count = 0;
  }

  @Override
  public void onDisable() {
    this.stringsByString.clear();
    this.strings.clear();
    this.identifiersByString.clear();
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null && instance.player != null) {
      if (++this.count % 20 == 0) {
        if (instance.getNetworkHandler() != null) {
          HashSet hashSet = new HashSet();
          for (PlayerListEntry playerListEntry : instance.getNetworkHandler().getPlayerList()) {
            String text = playerListEntry.getProfile().name();
            if (text != null && !text.isBlank()) {
              String text2 = text.toLowerCase(Locale.ROOT);
              String text3 =
                  playerListEntry.getDisplayName() != null
                      ? playerListEntry.getDisplayName().getString()
                      : text;
              if (playerListEntry.getScoreboardTeam() != null) {
                text3 =
                    playerListEntry.getScoreboardTeam().getPrefix().getString()
                        + text
                        + playerListEntry.getScoreboardTeam().getSuffix().getString();
              }
              String startsWith = this.getStartsWith(text, text3);
              if (startsWith != null) {
                hashSet.add(text2);
                this.stringsByString.put(text2, startsWith);
                if (!this.identifiersByString.containsKey(text2) && instance.world != null) {
                  for (AbstractClientPlayerEntity abstractClientPlayerEntity :
                      instance.world.getPlayers()) {
                    if (abstractClientPlayerEntity.getName().getString().equalsIgnoreCase(text)
                        && abstractClientPlayerEntity
                            instanceof AbstractClientPlayerEntity abstractClientPlayerEntity2) {
                      Identifier identifier = computeGetClass(abstractClientPlayerEntity2);
                      if (identifier != null) {
                        this.identifiersByString.put(text2, identifier);
                      }
                      break;
                    }
                  }
                }
                if (!this.strings.contains(text2)) {
                  this.strings.add(text2);
                  if (this.chatAlertSetting.getValue() && instance.player != null) {
                    instance.player.sendMessage(
                        Text.literal(
                            "§8[§cStaff Detector§8] §c⚠ §f" + text + " §7(" + startsWith + ")"),
                        false);
                  }
                  instance.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 0.5F);
                }
              }
            }
          }
          this.stringsByString.keySet().retainAll(hashSet);
          this.identifiersByString.keySet().retainAll(hashSet);
        }
      }
    }
  }

  private static Identifier computeGetClass(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    SpawnerProtectModule.ensureInitialized();
    try {
      SkinTextures skin = abstractClientPlayerEntity.getSkin();
      for (Method method : skin.getClass().getMethods()) {
        if (method.getParameterCount() == 0) {
          method.setAccessible(true);
          Object value;
          try {
            value = OfflineReflection.invoke(method, skin, new Object[0]);
          } catch (Exception failure) {
            continue;
          }
          if (value != null) {
            if (value instanceof Identifier) {
              return (Identifier) value;
            }
            try {
              for (Method method2 : value.getClass().getMethods()) {
                if (method2.getParameterCount() == 0
                    && method2.getReturnType() == Identifier.class) {
                  method2.setAccessible(true);
                  Identifier identifier =
                      (Identifier) OfflineReflection.invoke(method2, value, new Object[0]);
                  if (identifier != null) {
                    return identifier;
                  }
                }
              }
            } catch (Exception failure2) {
            }
          }
        }
      }
    } catch (Exception failure3) {
    }
    return null;
  }

  public static boolean isEnabledForINSTANCE() {
    SpawnerProtectModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      StaffDetectorModule staffDetectorModule = INSTANCE;
      if (staffDetectorModule.hudSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static Map<String, String> getMap() {
    SpawnerProtectModule.ensureInitialized();
    Map map;
    if (INSTANCE == null) {
      map = Collections.emptyMap();
    } else {
      StaffDetectorModule staffDetectorModule = INSTANCE;
      map = Collections.unmodifiableMap(staffDetectorModule.stringsByString);
    }
    return map;
  }

  public static void getMatrices(DrawContext drawContext) {
    HudModule.getMatrices(drawContext);
  }

  private String getStartsWith(String text, String text2) {
    SpawnerProtectModule.ensureInitialized();
    String text3 = text.toLowerCase(Locale.ROOT);
    String text4 = text2 == null ? text3 : text2.replaceAll("§.", "").toLowerCase(Locale.ROOT);
    if (this.byNameSetting.getValue() && STRINGSSet.contains(text3)) {
      return "STAFF";
    }
    if (this.byRankTagSetting.getValue()) {
      for (String text5 : STRINGS) {
        if (text4.contains("[" + text5 + "]")
            || text4.contains("(" + text5 + ")")
            || text4.startsWith(text5 + " ")
            || text4.contains(" " + text5 + " ")
            || text4.contains("." + text5)
            || text4.endsWith(" " + text5)) {
          String text6 = text5.toUpperCase();
          if (text6.equals("SR")) {
            return "SR.HELPER";
          }
          if (!text6.equals("DEVELOPER") && !text6.equals("DEV")) {
            return text6;
          }
          return "DEV";
        }
      }
    }
    return null;
  }

  public Map<String, String> unmodifiableMap() {
    return Collections.unmodifiableMap(this.stringsByString);
  }

  public boolean matchesState() {
    SpawnerProtectModule.ensureInitialized();
    return !this.stringsByString.isEmpty();
  }
}
