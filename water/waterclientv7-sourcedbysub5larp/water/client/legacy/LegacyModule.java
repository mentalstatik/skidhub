package water.client.legacy;

import dev.wateroffline.OfflineSupport;
import net.minecraft.client.MinecraftClient;
import water.client.internal.ConfigManager;
import water.client.internal.EventBus;
import water.client.internal.GuiLanguage;
import water.client.internal.KeyBind;
import water.client.internal.LegacyModuleToggleEvent;
import water.client.internal.LegacySetting;
import water.client.internal.ServerModulePolicy;
import water.client.internal.SettingGroup;
import water.client.module.FeatureModule;

public abstract class LegacyModule {
  protected final MinecraftClient instance = MinecraftClient.getInstance();
  private final String string;
  private final String primaryString;
  private final LegacyCategory legacyCategory;
  private final SettingGroup settingGroup = new SettingGroup();
  private boolean enabled;
  private KeyBind INSTANCE;
  private LegacyModule.BindMode bindMode;

  protected LegacyModule(String text, String text2, LegacyCategory VISUALS) {
    this.enabled = false;
    this.INSTANCE = KeyBind.INSTANCE;
    this.bindMode = LegacyModule.BindMode.TOGGLE;
    this.string = GuiLanguage.computeString(text);
    this.primaryString = GuiLanguage.computeString(text2);
    this.legacyCategory = VISUALS;
    FeatureModule.ensureInitialized();
  }

  @Override
  public String toString() {
    String string2 = this.string;
    String text = String.valueOf(this.legacyCategory);
    return string2 + " [" + text + "] " + (this.enabled ? "ON" : "OFF");
  }

  public String getString() {
    return this.string;
  }

  protected final <T extends LegacySetting> T getRunnable(T value) {
    value.setRunnable(ConfigManager::createDirectories);
    this.settingGroup.addAll(value);
    return value;
  }

  protected final void setRunnable(LegacySetting... legacySettingArray) {
    for (LegacySetting legacySetting : legacySettingArray) {
      legacySetting.setRunnable(ConfigManager::createDirectories);
    }
    this.settingGroup.addAll(legacySettingArray);
  }

  public boolean isEnabled() {
    if (OfflineSupport.blocked(this)) {
      return false;
    }
    return this.enabled;
  }

  protected final void updateEnabled(boolean enabled2) {
    if (OfflineSupport.allowEnable(this, this.string, enabled2)) {
      this.enabled = enabled2;
    }
  }

  public final void getINSTANCEAndAllowEnable() {
    if (OfflineSupport.allowEnable(this, this.string, true)) {
      if (!this.enabled) {
        String getClass =
            ServerModulePolicy.computeGetClass(this, ServerModulePolicy.getCurrentServerEntry());
        if (getClass != null) {
          ServerModulePolicy.isPrimaryEnabled(getClass);
        } else {
          this.enabled = true;
          EventBus.getINSTANCE().subscribe(this);
          try {
            this.onEnable();
            EventBus.getINSTANCE().isEnabled(new LegacyModuleToggleEvent(this, true));
          } finally {
            ConfigManager.createDirectories();
          }
        }
      }
    }
  }

  public String isUpperCase() {
    StringBuilder builder = new StringBuilder(this.string.length() + 4);
    char[] chars = this.string.toCharArray();
    for (int index = 0; index < chars.length; index++) {
      char character = chars[index];
      if (index > 0 && Character.isUpperCase(character)) {
        char character2 = chars[index - 1];
        char character3 = index + 1 < chars.length ? chars[index + 1] : '\u0000';
        boolean flag = Character.isLowerCase(character2) || Character.isDigit(character2);
        boolean flag2 = Character.isUpperCase(character2) && Character.isLowerCase(character3);
        if (character2 != ' ' && (flag || flag2)) {
          builder.append(' ');
        }
      }
      builder.append(character);
    }
    return builder.toString();
  }

  public String getPrimaryString() {
    return this.primaryString;
  }

  public final void isEnabledAndINSTANCE() {
    if (this.isEnabled()) {
      if (!this.enabled) {
        this.enabled = true;
      }
      this.getINSTANCEAndOnDisable();
    } else {
      if (this.enabled) {
        this.enabled = false;
      }
      this.getINSTANCEAndAllowEnable();
    }
  }

  public KeyBind getINSTANCE() {
    return this.INSTANCE;
  }

  protected void onDisable() {}

  public void resetTertiaryEnabled(KeyBind INSTANCE2) {
    KeyBind INSTANCE3 = INSTANCE2 == null ? KeyBind.INSTANCE : INSTANCE2;
    if (this.INSTANCE.getKey() != INSTANCE3.getKey()) {
      this.INSTANCE = INSTANCE3;
      ConfigManager.createDirectories();
    } else {
      this.INSTANCE = INSTANCE3;
    }
  }

  protected void onEnable() {}

  public SettingGroup getSettingGroup() {
    return this.settingGroup;
  }

  public LegacyModule.BindMode getBindMode() {
    return this.bindMode;
  }

  public LegacyModule.BindMode getBindModeForBindMode() {
    return this.bindMode;
  }

  public boolean defaultEnabled() {
    return false;
  }

  public void resetTertiaryEnabled(LegacyModule.BindMode bindMode2) {
    LegacyModule.BindMode bindMode3 = bindMode2 == null ? LegacyModule.BindMode.TOGGLE : bindMode2;
    if (this.bindMode != bindMode3) {
      this.bindMode = bindMode3;
      ConfigManager.createDirectories();
    }
  }

  public final void getINSTANCEAndOnDisable() {
    if (this.enabled) {
      this.enabled = false;
      try {
        this.onDisable();
        EventBus.getINSTANCE().isEnabled(new LegacyModuleToggleEvent(this, false));
      } finally {
        EventBus.getINSTANCE().unsubscribe(this);
        ConfigManager.createDirectories();
      }
    }
  }

  public LegacyCategory getLegacyCategory() {
    return this.legacyCategory;
  }

  public final void getINSTANCE(boolean flag) {
    if (OfflineSupport.allowEnable(this, this.string, flag)) {
      if (flag) {
        this.getINSTANCEAndAllowEnable();
      } else {
        this.getINSTANCEAndOnDisable();
      }
    }
  }

  public enum BindMode {
    TOGGLE,
    HOLD;
  }
}
