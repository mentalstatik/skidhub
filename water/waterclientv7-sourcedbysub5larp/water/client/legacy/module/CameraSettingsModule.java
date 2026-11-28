package water.client.legacy.module;

import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import water.client.internal.AnimationValue;
import water.client.internal.BindSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.EasingDirection;
import water.client.internal.MouseScrollEvent;
import water.client.internal.NumberValue;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class CameraSettingsModule extends LegacyModule {
  private static CameraSettingsModule INSTANCE;
  private final SeparatorSetting zoomEffectSetting =
      this.getRunnable(new SeparatorSetting("Приближение"));
  private final BooleanSetting zoomEffectSettingBooleanSetting =
      this.getRunnable(
          new BooleanSetting(
              "Приближение",
              "Плавный зум камеры по клавише. Внутри зума крутите колесо, чтобы"
                  + " приближать/отдалять.",
              true));
  private final BindSetting zoomKeySetting;
  private final NumberValue startZoomSetting;
  private final SeparatorSetting smoothF5Setting;
  private final BooleanSetting smoothF5SettingBooleanSetting;
  private final AnimationValue animationValue;
  private float start;
  private float end;
  private float amount;
  private boolean enabled;
  private final AnimationValue primaryAnimationValue;
  private float startAmount;
  private float endAmount;
  private Perspective perspective;

  public CameraSettingsModule() {
    super("Camera Settings", "Плавный зум камеры и плавное переключение F5.", LegacyCategory.UTILS);
    BindSetting bindSetting =
        new BindSetting("Клавиша приближения", "Зажмите, чтобы приблизить камеру.")
            .computeBindSetting(BindSetting.BindMode.HOLD);
    this.zoomKeySetting =
        this.getRunnable(
            bindSetting.computeBindSetting(this.zoomEffectSettingBooleanSetting::getValue));
    NumberValue numberValue =
        new NumberValue(
            "Стартовый зум",
            "Насколько приближает при нажатии (меньше — сильнее).",
            0.55,
            0.2,
            0.9,
            0.01);
    this.startZoomSetting =
        this.getRunnable(
            numberValue.computeNumberValue(this.zoomEffectSettingBooleanSetting::getValue));
    this.smoothF5Setting = this.getRunnable(new SeparatorSetting("Плавный F5"));
    this.smoothF5SettingBooleanSetting =
        this.getRunnable(
            new BooleanSetting(
                "Плавный F5", "Плавно переключает камеры (F5) через зум дистанции.", false));
    this.animationValue = new AnimationValue();
    this.start = 1.0F;
    this.end = 1.0F;
    this.amount = 1.0F;
    this.enabled = false;
    this.primaryAnimationValue = new AnimationValue();
    this.startAmount = 1.0F;
    this.endAmount = 1.0F;
    this.perspective = Perspective.FIRST_PERSON;
    INSTANCE = this;
    try {
      this.animationValue.setTimestamp(180L);
      this.animationValue.resetDistance();
      this.primaryAnimationValue.setTimestamp(500L);
      this.primaryAnimationValue.resetDistance();
    } catch (Throwable failure) {
    }
  }

  private float lerp() {
    AnimationValue animationValue2 = this.animationValue;
    float delta = getDistance(animationValue2);
    return MathHelper.lerp(delta, this.start, this.end);
  }

  private void lerpForZoomEffectSettingBooleanSetting() {
    OptimizationModule.ensureInitialized();
    if (this.instance.player != null
        && this.instance.world != null
        && this.instance.currentScreen == null) {
      if (this.zoomEffectSettingBooleanSetting.getValue()) {
        boolean flag;
        label33:
        {
          if (this.zoomKeySetting.isBound()) {
            if (this.zoomKeySetting
                .getValue()
                .canBindDevice(this.instance.getWindow().getHandle())) {
              flag = true;
              break label33;
            }
          }
          flag = false;
        }
        boolean flag2;
        label28:
        {
          flag2 = flag;
          if (flag2) {
            if (!this.enabled) {
              this.amount = MathHelper.clamp(this.startZoomSetting.getFloat(), 0.2F, 1.0F);
              float start2 = this.lerp();
              float amount3 = this.amount;
              this.setIN(start2, amount3);
              break label28;
            }
          }
          if (!flag2) {
            if (this.enabled) {
              float start3 = this.lerp();
              this.setIN(start3, 1.0F);
            }
          }
        }
        this.enabled = flag2;
        return;
      }
    }
    label42:
    {
      if (!this.enabled) {
        if (this.end == 1.0F) {
          break label42;
        }
      }
      float start4 = this.lerp();
      this.setIN(start4, 1.0F);
    }
    this.enabled = false;
  }

  @Override
  protected void onDisable() {
    this.amount = 1.0F;
    this.end = 1.0F;
    this.start = 1.0F;
    this.endAmount = 1.0F;
    this.startAmount = 1.0F;
    this.enabled = false;
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      this.lerpForZoomEffectSettingBooleanSetting();
      this.getPerspective();
    }
  }

  @Subscribe
  public void onScroll(MouseScrollEvent mouseScrollEvent) {
    OptimizationModule.ensureInitialized();
    if (this.isEnabled()) {
      if (this.zoomEffectSettingBooleanSetting.getValue()) {
        if (this.enabled) {
          this.amount =
              MathHelper.clamp(
                  (float) (this.amount - mouseScrollEvent.getDistance() * 0.08), 0.2F, 1.0F);
          float start2 = this.lerp();
          float amount3 = this.amount;
          this.setIN(start2, amount3);
          mouseScrollEvent.resetEnabledForCancellableEvent();
          return;
        }
      }
    }
  }

  private void getPerspective() {
    OptimizationModule.ensureInitialized();
    if (this.instance.options != null) {
      if (this.smoothF5SettingBooleanSetting.getValue()) {
        Perspective perspective2 = this.instance.options.getPerspective();
        if (perspective2 != this.perspective) {
          if (perspective2 == Perspective.FIRST_PERSON) {
            this.endAmount = 1.0F;
            this.startAmount = 1.0F;
          } else {
            this.setIN();
          }
          this.perspective = perspective2;
        }
        return;
      }
    }
    this.endAmount = 1.0F;
    this.startAmount = 1.0F;
    if (this.instance.options != null) {
      this.perspective = this.instance.options.getPerspective();
    }
  }

  public static float isEnabledForINSTANCE() {
    OptimizationModule.ensureInitialized();
    CameraSettingsModule cameraSettingsModule = INSTANCE;
    if (cameraSettingsModule != null && cameraSettingsModule.isEnabled()) {
      if (cameraSettingsModule.zoomEffectSettingBooleanSetting.getValue()) {
        return cameraSettingsModule.lerp();
      }
    }
    return 1.0F;
  }

  public static float isEnabledForSmoothF5SettingBooleanSetting() {
    OptimizationModule.ensureInitialized();
    CameraSettingsModule cameraSettingsModule = INSTANCE;
    if (cameraSettingsModule != null && cameraSettingsModule.isEnabled()) {
      if (cameraSettingsModule.smoothF5SettingBooleanSetting.getValue()) {
        return cameraSettingsModule.lerpAndDistance();
      }
    }
    return 1.0F;
  }

  private static float getDistance(AnimationValue animationValue2) {
    try {
      return (float) Math.min(Math.max(animationValue2.getTimestamp(), 0.0), 1.0);
    } catch (Throwable failure) {
      return 1.0F;
    }
  }

  private void setIN(float start2, float end2) {
    this.start = start2;
    this.end = end2;
    try {
      this.animationValue.setIN(EasingDirection.IN);
      this.animationValue.resetDistance();
      this.animationValue.timeline.resetUpdatedAtMillis();
    } catch (Throwable failure) {
      this.start = end2;
    }
  }

  private void setIN() {
    this.startAmount = 0.2F;
    this.endAmount = 1.0F;
    try {
      this.primaryAnimationValue.setIN(EasingDirection.IN);
      this.primaryAnimationValue.resetDistance();
      this.primaryAnimationValue.timeline.resetUpdatedAtMillis();
    } catch (Throwable failure) {
      this.startAmount = 1.0F;
    }
  }

  private float lerpAndDistance() {
    AnimationValue primaryAnimationValue2 = this.primaryAnimationValue;
    float delta = getDistance(primaryAnimationValue2);
    return MathHelper.lerp(delta, this.startAmount, this.endAmount);
  }
}
