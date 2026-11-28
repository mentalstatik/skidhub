package water.client.internal;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import water.client.internal.alternate.RegionMapModule;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class AlternateModule extends AlternateSettingContainer {
  public ModuleInfo annotation = this.getClass().getAnnotation(ModuleInfo.class);
  public static MinecraftClient instance = MinecraftClient.getInstance();
  public String memberName;
  public int keyIndex;
  public boolean enabled;
  public boolean primaryEnabled = false;
  public AlternateModuleCategory alternateModuleCategory;
  public String memberNameString;
  public String string;
  public boolean secondaryEnabled;
  public boolean tertiaryEnabled = true;
  public AlternateBooleanSetting favoriteSetting = new AlternateBooleanSetting("Favorite", false);
  public AlternateBindSetting bindSetting;
  public AnimationState animationState = new AnimationState();
  public TweenAnimation tweenAnimation = new TweenAnimation();
  public LegacyAnimation legacyAnimation = new LegacySmoothStepAnimation(300);
  public LegacyAnimation primaryLegacyAnimation = new LegacySmoothStepAnimation(300);
  public final LegacyTweenAnimation legacyTweenAnimation = new LegacyTweenAnimation();
  public LegacyAnimation secondaryLegacyAnimation = new LegacySmoothStepAnimation(300);
  public LegacyAnimation tertiaryLegacyAnimation = new LegacySmoothStepAnimation(300);

  public AlternateModule() {
    this.memberName = this.annotation.name();
    this.alternateModuleCategory = this.annotation.category();
    if (this.annotation.bind() == 0) {
      this.keyIndex = -1;
    } else {
      this.keyIndex = this.annotation.bind();
    }
    this.enabled = false;
    this.string = this.annotation.description();
    this.memberNameString = this.memberName;
    this.bindSetting = new AlternateBindSetting("Bind", this.keyIndex);
    this.addAll(this.bindSetting, this.favoriteSetting);
  }

  protected AlternateModule(
      String memberName2, AlternateModuleCategory alternateModuleCategory2, String string2) {
    this.memberName = memberName2;
    this.alternateModuleCategory = alternateModuleCategory2;
    this.keyIndex = -1;
    this.enabled = false;
    this.string = string2;
    this.memberNameString = memberName2;
    this.bindSetting = new AlternateBindSetting("Bind", this.keyIndex);
    this.addAll(this.bindSetting, this.favoriteSetting);
    FeatureModule.ensureInitialized();
  }

  public void onEnable() {
    System.out.println("[Module] Enabling: " + this.memberName);
    try {
      AlternateEventManager.computeGetClass(this);
    } catch (Exception failure) {
      System.err.println(
          "[Module] Failed to enable " + this.memberName + ": " + failure.getMessage());
      failure.printStackTrace();
      this.enabled = false;
      return;
    }
    if (instance.player != null) {
      ClientBootstrap.INSTANCE
          .manager
          .get(water.client.internal.alternate.HudModule.class)
          .applyHudModule(
              "on", this.memberName + " enabled", 2400L, Renderer2D.Drawing.getRGBAndText2());
      SoundPlayer.playSound_wav("on");
    }
    LegacyEasing EXPO_OUT = LegacyEasings.EXPO_OUT;
    this.legacyTweenAnimation.computeLegacyTweenAnimation(1.0, EXPO_OUT);
  }

  public void onDisable() {
    AlternateEventManager.unregister(this);
    if (instance.player != null) {
      ClientBootstrap.INSTANCE
          .manager
          .get(water.client.internal.alternate.HudModule.class)
          .applyHudModule(
              "off", this.memberName + " disabled", 2400L, Renderer2D.Drawing.getRGBAndText2());
      SoundPlayer.playSound_wav("off");
    }
    LegacyEasing EXPO_OUT = LegacyEasings.EXPO_OUT;
    this.legacyTweenAnimation.computeLegacyTweenAnimation(0.0, EXPO_OUT);
  }

  public String getMemberNameString() {
    return this.memberNameString;
  }

  public void toggle() {
    if (this instanceof RegionMapModule) {
      this.enabled = !this.enabled;
      if (this.enabled) {
        this.onEnable();
      } else {
        this.onDisable();
      }
      if (ClientBootstrap.INSTANCE.configManager != null) {
        ClientBootstrap.INSTANCE.configManager.canPrettyPrinting();
      }
    }
  }

  public JsonObject getAddProperty() {
    JsonObject jsonObject = new JsonObject();
    if (this.enabled) {
      jsonObject.addProperty("enable", this.enabled);
    }
    if (this.keyIndex > 0) {
      jsonObject.addProperty("keyIndex", this.keyIndex);
    }
    JsonObject value2 = new JsonObject();
    for (AlternateSetting alternateSetting : this.getAlternateSettings()) {
      if (alternateSetting instanceof AlternateBooleanSetting) {
        value2.addProperty(
            alternateSetting.name, ((AlternateBooleanSetting) alternateSetting).isEnabled());
      } else if (alternateSetting instanceof AlternateModeSetting) {
        value2.addProperty(
            alternateSetting.name, ((AlternateModeSetting) alternateSetting).settings);
      } else if (alternateSetting instanceof AlternateNumberSetting) {
        value2.addProperty(
            alternateSetting.name, ((AlternateNumberSetting) alternateSetting).settings);
      } else if (alternateSetting instanceof AlternateBindSetting) {
        value2.addProperty(
            alternateSetting.name, ((AlternateBindSetting) alternateSetting).settings);
      } else if (alternateSetting instanceof AlternateTextSetting) {
        value2.addProperty(
            alternateSetting.name, ((AlternateTextSetting) alternateSetting).settings);
      } else if (alternateSetting instanceof AlternateColorSetting alternateColorSetting) {
        JsonObject value3 = new JsonObject();
        value3.addProperty("hue", alternateColorSetting.asFloat);
        value3.addProperty("saturation", alternateColorSetting.saturation);
        value3.addProperty("brightness", alternateColorSetting.brightness);
        value2.add(alternateSetting.name, value3);
      } else if (alternateSetting instanceof AlternateToggleGroupSetting) {
        JsonObject value4 = new JsonObject();
        for (AlternateBooleanSetting alternateBooleanSetting :
            ((AlternateToggleGroupSetting) alternateSetting).alternateBooleanSettings) {
          value4.addProperty(alternateBooleanSetting.name, alternateBooleanSetting.isEnabled());
        }
        value2.add(alternateSetting.name, value4);
      }
    }
    jsonObject.add("Settings", value2);
    return jsonObject;
  }

  public void has(JsonObject jsonObject) {
    if (jsonObject != null) {
      if (jsonObject.has("enable")) {
        this.onEnable(jsonObject.get("enable").getAsBoolean());
      }
      for (AlternateSetting alternateSetting : this.getAlternateSettings()) {
        JsonObject asJsonObject = jsonObject.getAsJsonObject("Settings");
        if (alternateSetting != null
            && asJsonObject != null
            && asJsonObject.has(alternateSetting.name)) {
          if (alternateSetting instanceof AlternateBooleanSetting) {
            ((AlternateBooleanSetting) alternateSetting)
                .setEnabled(asJsonObject.get(alternateSetting.name).getAsBoolean());
          } else if (alternateSetting instanceof AlternateModeSetting) {
            ((AlternateModeSetting) alternateSetting).settings =
                asJsonObject.get(alternateSetting.name).getAsString();
          } else if (alternateSetting instanceof AlternateNumberSetting) {
            ((AlternateNumberSetting) alternateSetting).settings =
                asJsonObject.get(alternateSetting.name).getAsFloat();
          } else if (alternateSetting instanceof AlternateBindSetting) {
            ((AlternateBindSetting) alternateSetting).settings =
                asJsonObject.get(alternateSetting.name).getAsInt();
          } else if (alternateSetting instanceof AlternateTextSetting) {
            ((AlternateTextSetting) alternateSetting).settings =
                asJsonObject.get(alternateSetting.name).getAsString();
          } else if (alternateSetting instanceof AlternateColorSetting alternateColorSetting) {
            if (asJsonObject.get(alternateSetting.name).isJsonObject()) {
              JsonObject asJsonObject2 = asJsonObject.getAsJsonObject(alternateSetting.name);
              if (asJsonObject2.has("hue")) {
                alternateColorSetting.asFloat = asJsonObject2.get("hue").getAsFloat();
              }
              if (asJsonObject2.has("saturation")) {
                alternateColorSetting.saturation = asJsonObject2.get("saturation").getAsFloat();
              }
              if (asJsonObject2.has("brightness")) {
                alternateColorSetting.brightness = asJsonObject2.get("brightness").getAsFloat();
              }
            } else {
              alternateColorSetting.asFloat = asJsonObject.get(alternateSetting.name).getAsFloat();
            }
          } else if (alternateSetting instanceof AlternateToggleGroupSetting) {
            if (asJsonObject.get(alternateSetting.name).isJsonObject()) {
              JsonObject asJsonObject3 = asJsonObject.getAsJsonObject(alternateSetting.name);
              for (AlternateBooleanSetting alternateBooleanSetting :
                  ((AlternateToggleGroupSetting) alternateSetting).alternateBooleanSettings) {
                if (asJsonObject3.has(alternateBooleanSetting.name)) {
                  alternateBooleanSetting.setEnabled(
                      asJsonObject3.get(alternateBooleanSetting.name).getAsBoolean());
                }
              }
            }
          } else if (alternateSetting instanceof AlternateMultiSelectSetting) {
            String[] textArray = asJsonObject.get(alternateSetting.name).getAsString().split(",");
            ((AlternateMultiSelectSetting) alternateSetting).stringsList = new ArrayList<>();
            for (String text : textArray) {
              if (((AlternateMultiSelectSetting) alternateSetting).strings.contains(text)) {
                ((AlternateMultiSelectSetting) alternateSetting).stringsList.add(text);
              }
            }
            if (this.bindSetting != null) {
              this.keyIndex = this.bindSetting.getSettings();
            }
          }
        }
      }
    }
  }

  public int getSettings() {
    return this.bindSetting != null ? this.bindSetting.getSettings() : this.keyIndex;
  }

  public boolean isFavorite() {
    return this.favoriteSetting.isEnabled();
  }

  public void onEnable(boolean enabled2) {
    if (!enabled2 || this instanceof RegionMapModule) {
      this.enabled = enabled2;
      if (enabled2) {
        this.onEnable();
      } else {
        this.onDisable();
      }
    }
  }

  public void onEnableWithEnabled(boolean flag) {
    if (!flag || this instanceof RegionMapModule) {
      this.enabled = !flag;
      if (flag) {
        this.onEnable();
      } else {
        this.onDisable();
      }
    }
  }

  public static void ensureInitialized() {}
}
