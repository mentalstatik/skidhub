package water.client.legacy.module;

import water.client.internal.BooleanSetting;
import water.client.internal.ClientSounds;
import water.client.internal.ConfigManager;
import water.client.internal.LegacyModuleToggleEvent;
import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.module.FeatureModule;

public final class ClientSoundsModule extends LegacyModule {
  private static ClientSoundsModule INSTANCE;
  private final SeparatorSetting soundSetting = this.getRunnable(new SeparatorSetting("Звук"));
  private final ModeValue soundTypeSetting =
      this.getRunnable(new ModeValue("Тип звука", "Тип звука клиента.", "Основной", "Основной"));
  private final NumberValue volumeSetting =
      this.getRunnable(
          new NumberValue("Громкость", "Громкость звуков вкл/выкл модулей.", 1.0, 0.0, 1.0, 0.05));
  private final NumberValue pitchSetting =
      this.getRunnable(
          new NumberValue(
              "Высота тона", "Высота тона звука вкл/выкл модулей.", 1.0, 0.5, 2.0, 0.05));
  private final BooleanSetting moduleToggleSoundSetting;
  private final SeparatorSetting interfaceValueSetting;
  private final NumberValue interfaceVolumeSetting;
  private final BooleanSetting guiSoundSetting;
  private final BooleanSetting categorySoundSetting;
  private final BooleanSetting moduleSettingsSetting;
  private final BooleanSetting dropdownSoundSetting;
  private final BooleanSetting sliderSoundSetting;
  private final BooleanSetting searchTypingSoundSetting;
  private final SeparatorSetting chatSetting;
  private final NumberValue chatVolumeSetting;
  private final BooleanSetting commandErrorSoundSetting;

  public ClientSoundsModule() {
    super("Client Sounds", "Звуки клиента для действий модулей и меню.", LegacyCategory.UTILS);
    OptimizationModule.ensureInitialized();
    this.moduleToggleSoundSetting =
        this.getRunnable(
            new BooleanSetting("Вкл/выкл модулей", "Звук включения и выключения модулей.", true));
    this.interfaceValueSetting = this.getRunnable(new SeparatorSetting("Звуки интерфейса"));
    this.interfaceVolumeSetting =
        this.getRunnable(
            new NumberValue(
                "Громкость интерфейса", "Громкость звуков меню и UI.", 1.0, 0.0, 1.0, 0.05));
    this.guiSoundSetting =
        this.getRunnable(
            new BooleanSetting("Открытие/закрытие меню", "Звук открытия и закрытия меню.", true));
    this.categorySoundSetting =
        this.getRunnable(
            new BooleanSetting("Смена категории", "Звук переключения категории.", true));
    this.moduleSettingsSetting =
        this.getRunnable(
            new BooleanSetting(
                "Настройки модуля", "Звук открытия и закрытия настроек модуля.", true));
    this.dropdownSoundSetting =
        this.getRunnable(
            new BooleanSetting(
                "Выпадающие списки", "Звук открытия и закрытия выпадающих списков.", true));
    this.sliderSoundSetting =
        this.getRunnable(new BooleanSetting("Ползунок", "Звук перемещения ползунка.", true));
    this.searchTypingSoundSetting =
        this.getRunnable(new BooleanSetting("Ввод в поиске", "Звук ввода текста в поиске.", true));
    this.chatSetting = this.getRunnable(new SeparatorSetting("Звуки чата"));
    this.chatVolumeSetting =
        this.getRunnable(
            new NumberValue(
                "Громкость чата", "Громкость звуков чата и команд.", 1.0, 0.0, 1.0, 0.05));
    this.commandErrorSoundSetting =
        this.getRunnable(
            new BooleanSetting("Ошибки команд", "Звук ошибки или неизвестной команды.", true));
    INSTANCE = this;
    FeatureModule.ensureInitialized();
  }

  public static ClientSoundsModule getINSTANCEForINSTANCE() {
    return INSTANCE;
  }

  @Override
  public boolean defaultEnabled() {
    return true;
  }

  @Subscribe
  private void onModuleToggle(LegacyModuleToggleEvent legacyModuleToggleEvent) {
    OptimizationModule.ensureInitialized();
    if (!ConfigManager.isPrimaryEnabled()) {
      if (this.instance.player != null
          && this.instance.world != null
          && legacyModuleToggleEvent.getLegacyModule() != this) {
        boolean enabled = legacyModuleToggleEvent.isEnabled();
        this.getFloat(enabled);
      }
    }
  }

  public float computeHashCode(String text) {
    OptimizationModule.ensureInitialized();
    float floatValue;
    switch (text) {
      case "gui_open":
      case "gui_close":
      case "select_category":
      case "module_settings_open":
      case "module_settings_close":
      case "settings_open":
      case "settings_close":
      case "slider":
      case "search_typing":
        floatValue = this.getInterfaceVolume();
        break;
      case "command_error":
        floatValue = this.getChatVolume();
        break;
      default:
        floatValue = this.getVolume();
    }
    return floatValue;
  }

  public float getInterfaceVolume() {
    return this.interfaceVolumeSetting.getFloat();
  }

  private void getFloat(boolean flag) {
    OptimizationModule.ensureInitialized();
    if (this.isEnabled()) {
      if (this.moduleToggleSoundSetting.getValue()) {
        float value = this.volumeSetting.getFloat();
        float value2 = this.pitchSetting.getFloat();
        ClientSounds.getSoundManagerWithSoundEventAmountAmount(
            flag ? ClientSounds.toggle1OnSoundEvent : ClientSounds.toggle1OffSoundEvent,
            value,
            value2);
        return;
      }
    }
  }

  public float getChatVolume() {
    return this.chatVolumeSetting.getFloat();
  }

  public static boolean isEnabled(String text) {
    OptimizationModule.ensureInitialized();
    ClientSoundsModule clientSoundsModule = INSTANCE;
    if (clientSoundsModule != null) {
      if (!clientSoundsModule.isEnabled()) {
        return false;
      }
      boolean flag;
      switch (text) {
        case "gui_open":
        case "gui_close":
          flag = clientSoundsModule.guiSoundSetting.getValue();
          break;
        case "select_category":
          flag = clientSoundsModule.categorySoundSetting.getValue();
          break;
        case "module_settings_open":
        case "module_settings_close":
          flag = clientSoundsModule.moduleSettingsSetting.getValue();
          break;
        case "settings_open":
        case "settings_close":
          flag = clientSoundsModule.dropdownSoundSetting.getValue();
          break;
        case "slider":
          flag = clientSoundsModule.sliderSoundSetting.getValue();
          break;
        case "search_typing":
          flag = clientSoundsModule.searchTypingSoundSetting.getValue();
          break;
        case "command_error":
          flag = clientSoundsModule.commandErrorSoundSetting.getValue();
          break;
        default:
          flag = true;
      }
      return flag;
    } else {
      return true;
    }
  }

  public float getPitch() {
    return this.pitchSetting.getFloat();
  }

  public float getVolume() {
    return this.volumeSetting.getFloat();
  }
}
