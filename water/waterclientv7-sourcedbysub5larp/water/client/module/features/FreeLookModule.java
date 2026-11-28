package water.client.module.features;

import java.util.function.BooleanSupplier;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClickGuiScreen;
import water.client.internal.ModeSetting;
import water.client.internal.NotificationManager;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FreeLookModule extends FeatureModule {
  public static FreeLookModule INSTANCE;
  private final ModeSetting modeSetting =
      new ModeSetting("Mode", "Toggle", new String[] {"Activation Mode"}, "Hold", "Toggle");
  private final SettingValue<Float> distanceSetting =
      new SettingValue<>("Distance", 4.0F, 1.0F, 15.0F);
  private final SettingValue<Boolean> smoothZoomSetting = new SettingValue<>("Smooth Zoom", true);
  private final SettingValue<Integer> zoomTimeSetting =
      new SettingValue<>("Zoom Time", 280, 80, 800);
  private final SettingValue<Boolean> wallClipSetting = new SettingValue<>("Wall Clip", true);
  private final SettingValue<Float> sensitivitySetting =
      new SettingValue<>("Sensitivity", 1.0F, 0.1F, 3.0F);
  private final SettingValue<Boolean> invertYSetting = new SettingValue<>("Invert Y", false);
  private boolean enabled;
  private Perspective perspective;
  private boolean primaryEnabled;
  private float yaw;
  private float pitch;
  private long updatedAtMillis;
  private BooleanSupplier booleanSupplier;

  public void setBooleanSupplier(BooleanSupplier booleanSupplier2) {
    this.booleanSupplier = booleanSupplier2;
  }

  public FreeLookModule() {
    super("FreeLook", FeatureCategory.MISC);
    this.primaryEnabled = true;
    INSTANCE = this;
    this.addSetting(this.modeSetting);
    this.addSetting(this.distanceSetting);
    this.addSetting(this.smoothZoomSetting);
    this.addSetting(this.zoomTimeSetting);
    this.addSetting(this.wallClipSetting);
    this.addSetting(this.sensitivitySetting);
    this.addSetting(this.invertYSetting);
  }

  @Override
  public void onEnable() {
    this.enabled = false;
    Object value = null;
    this.perspective = (Perspective) value;
    this.primaryEnabled = true;
  }

  @Override
  public void onDisable() {
    this.setPerspective();
  }

  @Override
  public void onTick() {
    if (instance.player != null
        && instance.world != null
        && instance.options != null
        && instance.getWindow() != null
        && !ClickGuiInput.canCapturesOverlayInput()
        && (instance.currentScreen == null
            || ClickGuiInput.isWindowFocused()
            || instance.currentScreen instanceof ClickGuiScreen clickGuiScreen
                && clickGuiScreen.allowsGameInput())) {
      if (this.isMode()) {
        int countForCount = this.getKeyBind();
        boolean flag =
            this.booleanSupplier != null
                ? this.booleanSupplier.getAsBoolean()
                : countForCount > 0
                    && GLFW.glfwGetKey(instance.getWindow().getHandle(), countForCount) == 1;
        if (flag) {
          this.getPerspective();
        } else {
          this.setPerspective();
        }
      } else {
        this.getPerspective();
      }
    } else {
      this.setPerspective();
    }
  }

  @Override
  public void onBindPressed() {
    if (!this.isMode()) {
      this.toggle();
    }
  }

  public boolean isEnabledForFreeLookModule() {
    if (this.isEnabled()) {
      if (this.enabled && instance.player != null) {
        return true;
      }
    }
    return false;
  }

  public void isEnabled(double doubleValue, double doubleValue2) {
    if (this.isEnabledForFreeLookModule()) {
      double doubleValue3 = this.invertYSetting.getValue() ? -1.0 : 1.0;
      double doubleValue4 = 0.15 * this.clamp();
      this.yaw = MathHelper.wrapDegrees(this.yaw + (float) (doubleValue * doubleValue4));
      this.pitch =
          MathHelper.clamp(
              this.pitch + (float) (doubleValue2 * doubleValue4 * doubleValue3), -90.0F, 90.0F);
    }
  }

  public float getYaw() {
    return this.yaw;
  }

  public float getPitch() {
    return this.pitch;
  }

  public float clampForDistanceSetting() {
    float end = MathHelper.clamp(this.distanceSetting.getValue(), 1.0F, 15.0F);
    if (this.smoothZoomSetting.getValue()) {
      if (this.updatedAtMillis > 0L) {
        float floatValue = Math.max(80, this.zoomTimeSetting.getValue());
        long longValue = System.currentTimeMillis();
        float floatValue2 =
            MathHelper.clamp((float) (longValue - this.updatedAtMillis) / floatValue, 0.0F, 1.0F);
        float delta = 1.0F - (float) Math.pow(1.0F - floatValue2, 3.0);
        return MathHelper.lerp(delta, 1.0F, end);
      }
    }
    return end;
  }

  public boolean isWallClip() {
    return this.wallClipSetting.getValue();
  }

  public float clamp() {
    return MathHelper.clamp(this.sensitivitySetting.getValue(), 0.1F, 3.0F);
  }

  public boolean isMode() {
    return this.modeSetting.equalsIgnoreCase("Hold");
  }

  private void getPerspective() {
    if (!this.enabled && instance.player != null && instance.options != null) {
      this.perspective = instance.options.getPerspective();
      this.primaryEnabled = instance.chunkCullingEnabled;
      instance.options.setPerspective(Perspective.THIRD_PERSON_BACK);
      instance.chunkCullingEnabled = false;
      this.yaw = instance.player.getYaw();
      this.pitch = instance.player.getPitch();
      this.updatedAtMillis = System.currentTimeMillis();
      this.enabled = true;
      this.getModuleIconForINSTANCE();
    } else {
      this.getPerspectiveForOptions();
    }
  }

  private void getPerspectiveForOptions() {
    if (this.enabled && instance.options != null) {
      if (instance.options.getPerspective().isFirstPerson()
          || instance.options.getPerspective().isFrontView()) {
        instance.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        instance.chunkCullingEnabled = false;
      }
    }
  }

  private void setPerspective() {
    if (this.enabled) {
      this.enabled = false;
      this.updatedAtMillis = 0L;
      if (instance.options != null) {
        Perspective perspective2;
        if (this.perspective == null) {
          perspective2 = Perspective.FIRST_PERSON;
        } else {
          perspective2 = this.perspective;
        }
        instance.options.setPerspective(perspective2);
      }
      instance.chunkCullingEnabled = this.primaryEnabled;
      this.getModuleIconForINSTANCE();
    }
  }

  private void getModuleIconForINSTANCE() {
    try {
      if (WaterModule.isNotifications()) {
        NotificationManager INSTANCE2 = NotificationManager.INSTANCE;
        this.getName();
        this.getModuleIcon();
        INSTANCE2.initialize();
      }
    } catch (Exception failure) {
    }
  }
}
