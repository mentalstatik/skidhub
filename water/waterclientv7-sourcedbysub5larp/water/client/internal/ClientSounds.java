package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class ClientSounds {
  public static final SoundEvent SOUND_EVENT;
  public static final SoundEvent SOUND_EVENTSoundEvent;
  public static final SoundEvent primarySOUND_EVENT;
  public static final SoundEvent secondarySOUND_EVENT;
  public static final SoundEvent crimeSoundEvent;
  public static final SoundEvent metallicSoundEvent;
  public static final SoundEvent moduleEnableSoundEvent;
  public static final SoundEvent moduleDisableSoundEvent;
  public static final SoundEvent onSoundEvent;
  public static final SoundEvent offSoundEvent;
  public static final SoundEvent moduleEnableType2SoundEvent;
  public static final SoundEvent moduleDisableType2SoundEvent;
  public static final SoundEvent searchtypingSoundEvent;
  public static final SoundEvent sliderSoundEvent;
  public static final SoundEvent settingsSliderSoundEvent;
  public static final SoundEvent switchcategorySoundEvent;
  public static final SoundEvent noSettingsSoundEvent;
  public static final SoundEvent buttonclickSoundEvent;
  public static final SoundEvent unknowncommandSoundEvent;
  public static final SoundEvent commandErrorSoundEvent;
  public static final SoundEvent openGuiSoundEvent;
  public static final SoundEvent closeGuiSoundEvent;
  public static final SoundEvent selectCategorySoundEvent;
  public static final SoundEvent welcomeSoundEvent;
  public static final SoundEvent notificationLowSoundEvent;
  public static final SoundEvent playerPingSoundEvent;
  public static final SoundEvent mineSoundEvent;
  public static final SoundEvent accountswitchSoundEvent;
  public static final SoundEvent switchLeftSoundEvent;
  public static final SoundEvent switchRightSoundEvent;
  public static final SoundEvent settingsOpenSoundEvent;
  public static final SoundEvent settingsCloseSoundEvent;
  public static final SoundEvent guiCategorySelectSoundEvent;
  public static final SoundEvent entityRibbitAmbientSoundEvent;
  public static final SoundEvent entityRibbitStepSoundEvent;
  public static final SoundEvent entityRibbitHurtSoundEvent;
  public static final SoundEvent entityRibbitDeathSoundEvent;
  public static final SoundEvent notifSoundEvent;
  public static final SoundEvent lowSoundEvent;
  public static final SoundEvent playerpingSoundEvent;
  public static final SoundEvent on1SoundEvent;
  public static final SoundEvent tertiarySOUND_EVENT;
  public static final SoundEvent fragEffectEchoMainSoundEvent;
  public static final SoundEvent fragEffectKnockMainSoundEvent;
  public static final SoundEvent fragEffectPulseSoundEvent;
  public static final SoundEvent fragEffectSparksCollisionSoundEvent;
  public static final SoundEvent guicategorySelectSoundEvent;
  public static final SoundEvent primarySwitchLeftSoundEvent;
  public static final SoundEvent primarySwitchRightSoundEvent;
  public static final SoundEvent primarySettingsOpenSoundEvent;
  public static final SoundEvent primarySettingsCloseSoundEvent;
  public static final SoundEvent moduleSettingsOpenSoundEvent;
  public static final SoundEvent moduleSettingsCloseSoundEvent;
  public static final SoundEvent toggle1OnSoundEvent;
  public static final SoundEvent toggle1OffSoundEvent;
  public static final SoundEvent ribbitAmbient1SoundEvent;
  public static final SoundEvent ribbitAmbient2SoundEvent;
  public static final SoundEvent ribbitAmbient3SoundEvent;
  public static final SoundEvent ribbitAmbient4SoundEvent;
  public static final SoundEvent ribbitAmbient5SoundEvent;
  public static final SoundEvent ribbitStep1SoundEvent;
  public static final SoundEvent ribbitStep2SoundEvent;
  public static final SoundEvent ribbitHurt1SoundEvent;
  public static final SoundEvent ribbitHurt2SoundEvent;
  public static final SoundEvent ribbitHurt3SoundEvent;
  public static final SoundEvent ribbitDeath1SoundEvent;
  public static final SoundEvent ribbitDeath2SoundEvent;
  private static final SoundEvent[] SOUND_EVENT_ARRAY;
  private static boolean enabled;

  private ClientSounds() {}

  private static void register(SoundEvent entry) {
    Registry.register(Registries.SOUND_EVENT, entry.id(), entry);
  }

  public static void register() {
    GuiSounds.ensureInitialized();
    if (!enabled) {
      enabled = true;
      for (SoundEvent entry : SOUND_EVENT_ARRAY) {
        register(entry);
      }
    }
  }

  public static void getSoundManager(SoundEvent soundEvent, float volume, float pitch) {
    getSoundManagerWithSoundEventAmountAmount(soundEvent, volume, pitch);
  }

  public static void getSoundManagerWithSoundEventAmountAmount(
      SoundEvent sound, float volume, float pitch) {
    GuiSounds.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.getSoundManager() != null) {
      instance.getSoundManager().play(PositionedSoundInstance.ui(sound, pitch, volume));
    }
  }

  private static SoundEvent of(String path) {
    return SoundEvent.of(Identifier.of("waterclient", path));
  }

  static {
    SOUND_EVENT = of("moan1");
    SOUND_EVENTSoundEvent = of("moan2");
    primarySOUND_EVENT = of("moan3");
    secondarySOUND_EVENT = of("moan4");
    crimeSoundEvent = of("crime");
    metallicSoundEvent = of("metallic");
    moduleEnableSoundEvent = of("module_enable");
    moduleDisableSoundEvent = of("module_disable");
    onSoundEvent = of("on");
    offSoundEvent = of("off");
    moduleEnableType2SoundEvent = of("module_enable_type2");
    moduleDisableType2SoundEvent = of("module_disable_type2");
    searchtypingSoundEvent = of("searchtyping");
    sliderSoundEvent = of("slider");
    settingsSliderSoundEvent = of("settings_slider");
    switchcategorySoundEvent = of("switchcategory");
    noSettingsSoundEvent = of("no-settings");
    buttonclickSoundEvent = of("buttonclick");
    unknowncommandSoundEvent = of("unknowncommand");
    commandErrorSoundEvent = of("command_error");
    openGuiSoundEvent = of("open_gui");
    closeGuiSoundEvent = of("close_gui");
    selectCategorySoundEvent = of("select_category");
    welcomeSoundEvent = of("welcome");
    notificationLowSoundEvent = of("notification_low");
    playerPingSoundEvent = of("player_ping");
    mineSoundEvent = of("mine");
    accountswitchSoundEvent = of("accountswitch");
    switchLeftSoundEvent = of("switch_left");
    switchRightSoundEvent = of("switch_right");
    settingsOpenSoundEvent = of("settings_open");
    settingsCloseSoundEvent = of("settings_close");
    guiCategorySelectSoundEvent = of("gui_category_select");
    entityRibbitAmbientSoundEvent = of("entity.ribbit.ambient");
    entityRibbitStepSoundEvent = of("entity.ribbit.step");
    entityRibbitHurtSoundEvent = of("entity.ribbit.hurt");
    entityRibbitDeathSoundEvent = of("entity.ribbit.death");
    notifSoundEvent = of("notif");
    lowSoundEvent = of("low");
    playerpingSoundEvent = of("playerping");
    on1SoundEvent = of("on1");
    tertiarySOUND_EVENT = of("off1");
    fragEffectEchoMainSoundEvent = of("frag_effect_echo_main");
    fragEffectKnockMainSoundEvent = of("frag_effect_knock_main");
    fragEffectPulseSoundEvent = of("frag_effect_pulse");
    fragEffectSparksCollisionSoundEvent = of("frag_effect_sparks_collision");
    guicategorySelectSoundEvent = of("guicategory_select");
    primarySwitchLeftSoundEvent = of("switch-left");
    primarySwitchRightSoundEvent = of("switch-right");
    primarySettingsOpenSoundEvent = of("settings-open");
    primarySettingsCloseSoundEvent = of("settings-close");
    moduleSettingsOpenSoundEvent = of("module_settings_open");
    moduleSettingsCloseSoundEvent = of("module_settings_close");
    toggle1OnSoundEvent = of("toggle1_on");
    toggle1OffSoundEvent = of("toggle1_off");
    ribbitAmbient1SoundEvent = of("ribbit_ambient1");
    ribbitAmbient2SoundEvent = of("ribbit_ambient2");
    ribbitAmbient3SoundEvent = of("ribbit_ambient3");
    ribbitAmbient4SoundEvent = of("ribbit_ambient4");
    ribbitAmbient5SoundEvent = of("ribbit_ambient5");
    ribbitStep1SoundEvent = of("ribbit_step1");
    ribbitStep2SoundEvent = of("ribbit_step2");
    ribbitHurt1SoundEvent = of("ribbit_hurt1");
    ribbitHurt2SoundEvent = of("ribbit_hurt2");
    ribbitHurt3SoundEvent = of("ribbit_hurt3");
    ribbitDeath1SoundEvent = of("ribbit_death1");
    ribbitDeath2SoundEvent = of("ribbit_death2");
    SOUND_EVENT_ARRAY =
        new SoundEvent[] {
          SOUND_EVENT,
          SOUND_EVENTSoundEvent,
          primarySOUND_EVENT,
          secondarySOUND_EVENT,
          crimeSoundEvent,
          metallicSoundEvent,
          moduleEnableSoundEvent,
          moduleDisableSoundEvent,
          onSoundEvent,
          offSoundEvent,
          moduleEnableType2SoundEvent,
          moduleDisableType2SoundEvent,
          searchtypingSoundEvent,
          sliderSoundEvent,
          settingsSliderSoundEvent,
          switchcategorySoundEvent,
          noSettingsSoundEvent,
          buttonclickSoundEvent,
          unknowncommandSoundEvent,
          commandErrorSoundEvent,
          openGuiSoundEvent,
          closeGuiSoundEvent,
          selectCategorySoundEvent,
          welcomeSoundEvent,
          notificationLowSoundEvent,
          playerPingSoundEvent,
          mineSoundEvent,
          accountswitchSoundEvent,
          switchLeftSoundEvent,
          switchRightSoundEvent,
          settingsOpenSoundEvent,
          settingsCloseSoundEvent,
          guiCategorySelectSoundEvent,
          entityRibbitAmbientSoundEvent,
          entityRibbitStepSoundEvent,
          entityRibbitHurtSoundEvent,
          entityRibbitDeathSoundEvent,
          notifSoundEvent,
          lowSoundEvent,
          playerpingSoundEvent,
          on1SoundEvent,
          tertiarySOUND_EVENT,
          fragEffectEchoMainSoundEvent,
          fragEffectKnockMainSoundEvent,
          fragEffectPulseSoundEvent,
          fragEffectSparksCollisionSoundEvent,
          guicategorySelectSoundEvent,
          primarySwitchLeftSoundEvent,
          primarySwitchRightSoundEvent,
          primarySettingsOpenSoundEvent,
          primarySettingsCloseSoundEvent,
          moduleSettingsOpenSoundEvent,
          moduleSettingsCloseSoundEvent,
          toggle1OnSoundEvent,
          toggle1OffSoundEvent,
          ribbitAmbient1SoundEvent,
          ribbitAmbient2SoundEvent,
          ribbitAmbient3SoundEvent,
          ribbitAmbient4SoundEvent,
          ribbitAmbient5SoundEvent,
          ribbitStep1SoundEvent,
          ribbitStep2SoundEvent,
          ribbitHurt1SoundEvent,
          ribbitHurt2SoundEvent,
          ribbitHurt3SoundEvent,
          ribbitDeath1SoundEvent,
          ribbitDeath2SoundEvent
        };
  }
}
