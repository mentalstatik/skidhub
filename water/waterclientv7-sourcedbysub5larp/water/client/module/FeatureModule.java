package water.client.module;

import dev.wateroffline.OfflineSupport;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import water.client.internal.ModSounds;
import water.client.internal.ModuleSettings;
import water.client.internal.NotificationManager;
import water.client.internal.SettingValue;
import water.client.module.features.WaterModule;

public abstract class FeatureModule {
  private final String name;
  private final FeatureCategory category;
  private final ModuleSettings activationState;
  private int keyBind;
  private boolean enabled;
  public boolean primaryEnabled;
  private final List<SettingValue<?>> settings;
  protected static final MinecraftClient instance = MinecraftClient.getInstance();

  public FeatureModule(String name, FeatureCategory category) {
    FeatureCategory.ensureInitialized();
    this.activationState = new ModuleSettings();
    this.keyBind = 0;
    this.enabled = false;
    this.primaryEnabled = false;
    this.settings = new ArrayList<>();
    this.name = name;
    this.category = category;
  }

  public void addSetting(SettingValue<?> settingValue) {
    this.settings.add(settingValue);
  }

  public List<SettingValue<?>> getSettings() {
    return this.settings;
  }

  public String getName() {
    return this.name;
  }

  public FeatureCategory getCategory() {
    return this.category;
  }

  public void updateEnabled(boolean flag) {
    if (OfflineSupport.allowEnable(this, this.name, flag)) {
      FeatureCategory.ensureInitialized();
      if (flag) {}
      ModuleManager.INSTANCE.remove(this);
      this.activationState.setEnabled(flag);
      try {
        if (flag) {
          ModSounds.primaryPlaySound();
          this.onEnable();
        } else {
          this.onDisable();
        }
      } finally {
        ModuleManager.INSTANCE.writeForFeatureModules();
      }
      try {
        if (WaterModule.isNotifications()) {
          NotificationManager INSTANCE = NotificationManager.INSTANCE;
          this.getModuleIcon();
          INSTANCE.initialize();
        }
      } catch (Exception failure) {
      }
    }
  }

  public ItemStack getModuleIcon() {
    FeatureCategory.ensureInitialized();
    String name = this.name;
    Item item = findModuleIcon(name);
    if (item != null && item != Items.AIR) {
      return new ItemStack(item);
    }
    return new ItemStack(this.getCategoryIcon());
  }

  private static Item findModuleIcon(String text) {
    String text2 = text.toLowerCase().replace(" ", "_");
    FeatureCategory.ensureInitialized();
    Item item;
    switch (text2) {
      case "fullbright":
        item = Items.GLOWSTONE;
        break;
      case "storage_esp":
        item = Items.CHEST;
        break;
      case "sky_shaders":
        item = Items.END_CRYSTAL;
        break;
      case "extra_esp":
        item = Items.GLASS;
        break;
      case "nametags":
        item = Items.NAME_TAG;
        break;
      case "sprint":
        item = Items.FEATHER;
        break;
      case "freecam":
        item = Items.ENDER_EYE;
        break;
      case "killaura":
        item = Items.DIAMOND_SWORD;
        break;
      case "auto_crystal":
        item = Items.END_CRYSTAL;
        break;
      case "triggerbot":
        item = Items.BOW;
        break;
      case "hitbox":
        item = Items.BARRIER;
        break;
      case "auto_totem":
        item = Items.TOTEM_OF_UNDYING;
        break;
      case "hover_totem":
        item = Items.TOTEM_OF_UNDYING;
        break;
      case "auto_inv_totem":
        item = Items.TOTEM_OF_UNDYING;
        break;
      case "elytra_swap":
        item = Items.ELYTRA;
        break;
      case "shield_breaker":
        item = Items.SHIELD;
        break;
      case "anchor_macro":
        item = Items.RESPAWN_ANCHOR;
        break;
      case "mace_swap":
        item = Items.MACE;
        break;
      case "double_anchor":
        item = Items.RESPAWN_ANCHOR;
        break;
      case "auto_double_hand":
        item = Items.SHIELD;
        break;
      case "speraswap":
        item = Items.MACE;
        break;
      case "freelook":
        item = Items.SPYGLASS;
        break;
      case "skinscraper":
        item = Items.LEATHER_CHESTPLATE;
        break;
      case "skin_changer":
        item = Items.LEATHER_CHESTPLATE;
        break;
      case "auto_tool":
        item = Items.DIAMOND_PICKAXE;
        break;
      case "fast_place":
        item = Items.PISTON;
        break;
      case "coordsnapper":
        item = Items.COMPASS;
        break;
      case "nameprotect":
        item = Items.BOOK;
        break;
      case "autolog":
        item = Items.PAPER;
        break;
      case "autotpa":
        item = Items.ENDER_PEARL;
        break;
      case "tunnel_base_finder":
        item = Items.DIAMOND_PICKAXE;
        break;
      case "tab_detector":
        item = Items.PLAYER_HEAD;
        break;
      case "chat_macro":
        item = Items.WRITABLE_BOOK;
        break;
      case "weather_notifier":
        item = Items.LIGHTNING_ROD;
        break;
      case "spawner_notifier":
        item = Items.SPAWNER;
        break;
      case "dev_spawner_visuals":
        item = Items.SPAWNER;
        break;
      case "block_esp":
        item = Items.GLASS;
        break;
      case "spawner_protect":
        item = Items.SPAWNER;
        break;
      case "homesetter":
        item = Items.RED_BED;
        break;
      case "swing_speed":
        item = Items.CLOCK;
        break;
      case "hud":
        item = Items.MAP;
        break;
      case "water_+":
        item = Items.WATER_BUCKET;
        break;
      case "friends":
        item = Items.PLAYER_HEAD;
        break;
      case "fakeroles":
        item = Items.PAPER;
        break;
      case "fakestats":
        item = Items.PAPER;
        break;
      case "fake_tier":
        item = Items.NAME_TAG;
        break;
      case "antitrap":
        item = Items.TRIPWIRE_HOOK;
        break;
      case "activitydebug":
        item = Items.DEBUG_STICK;
        break;
      case "bonedropper":
        item = Items.BONE;
        break;
      case "auto_chunk_loader":
        item = Items.ENDER_CHEST;
        break;
      case "sus_chunk_finder":
        item = Items.SUSPICIOUS_SAND;
        break;
      case "radiusdebug":
        item = Items.STICK;
        break;
      case "spotify_hud":
        item = Items.JUKEBOX;
        break;
      default:
        item = null;
    }
    return item;
  }

  private Item getCategoryIcon() {
    Item item;
    switch (this.category) {
      case COMBAT:
        item = Items.DIAMOND_SWORD;
        break;
      case RENDER:
        item = Items.ENDER_EYE;
        break;
      case MISC:
        item = Items.COMPASS;
        break;
      case CLIENT:
        item = Items.WATER_BUCKET;
        break;
      default:
        item = Items.PAPER;
    }
    return item;
  }

  public boolean isEnabled() {
    if (OfflineSupport.blocked(this)) {
      return false;
    }
    return this.activationState.isActive();
  }

  public void toggle() {
    FeatureCategory.ensureInitialized();
    this.updateEnabled(!this.isEnabled());
  }

  public void onBindPressed() {
    this.toggle();
  }

  public int getKeyBind() {
    return this.keyBind;
  }

  public void clearKeyBind() {
    this.keyBind = 0;
    ModuleManager.INSTANCE.writeForFeatureModules();
  }

  void setKeyBind(int count2) {
    this.keyBind = count2;
  }

  void updateEnabledForModuleSettings(boolean flag) {
    this.activationState.setEnabled(flag);
  }

  public boolean isConfiguredEnabled() {
    return this.activationState.isConfiguredEnabled();
  }

  void resetPrimaryEnabled() {
    this.activationState.deactivate();
  }

  public boolean isEnabledForEnabled() {
    return this.enabled;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public void onEnable() {}

  public void onDisable() {}

  public void onTick() {}

  public void onRender(MatrixStack matrixStack, float floatValue) {}

  public void onPacketReceive(Packet<?> packet) {}

  public boolean onPacketSend(Packet<?> packet) {
    return false;
  }

  public static void ensureInitialized() {}
}
