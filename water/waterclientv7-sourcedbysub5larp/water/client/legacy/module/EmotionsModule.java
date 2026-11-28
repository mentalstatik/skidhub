package water.client.legacy.module;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.player.PlayerEntity;
import water.client.internal.AccountProfile;
import water.client.internal.BindSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.Emotion;
import water.client.internal.EmotionAnimator;
import water.client.internal.EmotionManager;
import water.client.internal.EmotionOverlay;
import water.client.internal.EmotionScreen;
import water.client.internal.EmotionState;
import water.client.internal.MultiSelectSetting;
import water.client.internal.NumberValue;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class EmotionsModule extends LegacyModule {
  private static EmotionsModule INSTANCE;
  private final SeparatorSetting menuSetting = this.getRunnable(new SeparatorSetting("Меню"));
  private final BindSetting menuKeySetting =
      this.getRunnable(
          new BindSetting("Клавиша меню", "Зажмите, чтобы открыть колесо эмоций.")
              .computeBindSetting(BindSetting.BindMode.HOLD)
              .setKey(66));
  private final MultiSelectSetting wheelEmotionsSetting =
      this.getRunnable(
          new MultiSelectSetting("Эмоции", "Какие эмоции показывать в круговом меню.")
              .computeMultiSelectSetting(Emotion.getStringArray())
              .computeMultiSelectSettingForAliasesList(Emotion.getStringArray())
              .getMultiSelectSetting());
  private final SeparatorSetting playbackSetting =
      this.getRunnable(new SeparatorSetting("Проигрывание"));
  private final NumberValue speedSetting =
      this.getRunnable(
          new NumberValue("Скорость", "Множитель скорости анимации.", 1.0, 0.25, 2.5, 0.05));
  private final BooleanSetting loopingSetting =
      this.getRunnable(
          new BooleanSetting(
              "Зациклить", "Проигрывать эмоцию по кругу, пока её не остановят.", false));
  private final BooleanSetting thirdPersonSetting =
      this.getRunnable(
          new BooleanSetting(
              "Вид от третьего лица", "Переключать камеру, пока проигрывается эмоция.", true));
  private final BooleanSetting stopOnMoveSetting =
      this.getRunnable(
          new BooleanSetting(
              "Прерывать при движении",
              "Останавливать эмоцию при ходьбе, прыжке или атаке.",
              true));
  private Perspective perspective;
  private final EmotionManager emotionManager = new EmotionManager();
  private long timestamp;
  private long primaryTimestamp;
  private long updatedAtMillis;

  public EmotionsModule() {
    super("Emotions", "Круговое меню эмоций с анимацией модели игрока.", LegacyCategory.VISUALS);
    INSTANCE = this;
  }

  public static EmotionsModule getINSTANCEForINSTANCE() {
    EmotionsModule instance = LegacyModuleManager.getINSTANCE().isInstance(EmotionsModule.class);
    return instance != null ? instance : INSTANCE;
  }

  @Override
  protected void onDisable() {
    EmotionAnimator.resetEnabled();
    EmotionAnimator.initialize();
    this.emotionManager.primaryInitialize();
    EmotionOverlay.resetEnabled();
    this.setPerspective();
    if (this.instance.currentScreen instanceof EmotionScreen) {
      this.instance.setScreen(null);
    }
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      if (this.instance.player != null && this.instance.world != null) {
        EmotionAnimator.setAmount(this.speedSetting.getFloat());
        EmotionAnimator.setPrimaryEnabled(this.loopingSetting.getValue());
        EmotionAnimator.primaryInitialize();
        this.getRegistryKey();
        List list;
        if (this.instance.currentScreen == null
            && this.isBound()
            && !(list = this.matchesString()).isEmpty()) {
          this.instance.setScreen(new EmotionScreen(this, list));
        }
        if (EmotionAnimator.isEnabled()) {
          if (this.stopOnMoveSetting.getValue() && this.isPressed()) {
            EmotionAnimator.resetEnabledForEmotionAnimator();
          } else {
            this.getPerspective();
          }
        }
        if (EmotionAnimator.getEmotion() == null) {
          this.setPerspective();
        }
      } else {
        EmotionAnimator.resetEnabled();
        EmotionAnimator.initialize();
        this.emotionManager.primaryInitialize();
        this.setPerspective();
      }
    }
  }

  private void getRegistryKey() {
    String text = this.instance.player.getGameProfile().name();
    if (text != null && !text.isBlank()) {
      int intValue = AccountProfile.max();
      String text2 = intValue > 0 ? "uid:" + intValue : "name:" + text;
      EmotionManager emotionManager2 = this.emotionManager;
      String text3 = this.instance.world.getRegistryKey().getValue().toString();
      Emotion emotion = EmotionAnimator.getEmotion();
      long updatedAtMillis2 = this.updatedAtMillis;
      float value = this.speedSetting.getFloat();
      emotionManager2.computeString(
          text2, text, text3, emotion, updatedAtMillis2, value, this.loopingSetting.getValue());
      long longValue = System.currentTimeMillis();
      if (!this.emotionManager.matchesState()) {
        if (!this.emotionManager.isEnabled()) {
          if (longValue >= this.timestamp) {
            this.emotionManager.initializeForEmotionManager();
            this.timestamp = (longValue + 5000L);
          }
        }
      }
      if (longValue >= this.primaryTimestamp) {
        this.emotionManager.initialize();
        this.primaryTimestamp = (longValue + 150L);
      }
      EmotionAnimator.initialize();
      String text4 = this.instance.world.getRegistryKey().getValue().toString();
      for (EmotionState emotionState : this.emotionManager.getMap().values()) {
        if (text4.equals(emotionState.world())
            && !emotionState.minecraftUsername().equalsIgnoreCase(text)) {
          String headAccessory = emotionState.minecraftUsername();
          PlayerEntity playerEntity;
          if ((playerEntity = this.getPlayers(headAccessory)) != null) {
            playerEntity.getUuid();
            emotionState.emotion();
            emotionState.startedAt();
            emotionState.speed();
            emotionState.looping();
            EmotionAnimator.initializeForEmotionAnimator();
          }
        }
      }
    }
  }

  public void getFloat(Emotion emotion) {
    EmotionAnimator.setAmount(this.speedSetting.getFloat());
    EmotionAnimator.setPrimaryEnabled(this.loopingSetting.getValue());
    EmotionAnimator.updateEmotion(emotion);
    this.updatedAtMillis = System.currentTimeMillis();
    this.getPerspective();
  }

  private void getPerspective() {
    if (this.thirdPersonSetting.getValue()) {
      if (this.perspective == null) {
        this.perspective = this.instance.options.getPerspective();
        if (this.perspective == Perspective.FIRST_PERSON) {
          this.instance.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        }
        return;
      }
    }
  }

  public boolean isBound() {
    if (this.menuKeySetting.isBound()) {
      if (this.menuKeySetting.getValue().canBindDevice(this.instance.getWindow().getHandle())) {
        return true;
      }
    }
    return false;
  }

  private void setPerspective() {
    if (this.perspective != null) {
      this.instance.options.setPerspective(this.perspective);
      Object value = null;
      this.perspective = (Perspective) value;
    }
  }

  private boolean isPressed() {
    if (this.instance.player == null) {
      return false;
    } else if (this.instance.player.sidewaysSpeed != 0.0F
        || this.instance.player.forwardSpeed != 0.0F) {
      return true;
    } else {
      return this.instance.options.jumpKey.isPressed()
          ? true
          : this.instance.player.handSwinging
              || this.instance.player.isUsingItem()
              || this.instance.player.isGliding()
              || this.instance.player.isSwimming();
    }
  }

  public List<Emotion> matchesString() {
    ArrayList arrayList = new ArrayList();
    for (Emotion emotion : Emotion.values()) {
      if (this.wheelEmotionsSetting.matchesString(emotion.displayName())) {
        arrayList.add(emotion);
      }
    }
    return arrayList;
  }

  private PlayerEntity getPlayers(String headAccessory) {
    for (PlayerEntity playerEntity : this.instance.world.getPlayers()) {
      if (playerEntity.getGameProfile().name().equalsIgnoreCase(headAccessory)) {
        return playerEntity;
      }
    }
    return null;
  }
}
