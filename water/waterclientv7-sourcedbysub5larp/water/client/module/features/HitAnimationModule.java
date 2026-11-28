package water.client.module.features;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class HitAnimationModule extends FeatureModule {
  public static HitAnimationModule INSTANCE;
  private final ModeSetting animationModeSetting =
      new ModeSetting(
          "Animation Mode",
          "Swipe",
          "Swipe",
          "Down",
          "Smooth",
          "Power",
          "Feast",
          "Stab",
          "Overhead",
          "Cross",
          "Slash",
          "Thrust",
          "Lunge",
          "Sigma",
          "Combo",
          "Flux",
          "Off");
  private final SettingValue<Float> swingSpeedSetting =
      new SettingValue<>("Swing Speed", 1.0F, 0.1F, 3.0F);
  private final SettingValue<Float> swingScaleSetting =
      new SettingValue<>("Swing Scale", 3.7F, 1.0F, 10.0F);
  private final SettingValue<Boolean> mainHandOnlySetting =
      new SettingValue<>("Main Hand Only", true);
  private final SettingValue<Boolean> customHandViewSetting =
      new SettingValue<>("Custom Hand View", false);
  private final SettingValue<Boolean> syncBothHandsSetting =
      new SettingValue<>("Sync Both Hands", false)
          .visibleWhen(this.customHandViewSetting::getValue);
  private final SettingValue<Float> settingValue;
  private final SettingValue<Float> primarySettingValue;
  private final SettingValue<Float> secondarySettingValue;
  private final SettingValue<Float> rightXSetting;
  private final SettingValue<Float> rightYSetting;
  private final SettingValue<Float> rightZSetting;
  private final SettingValue<Float> leftXSetting;
  private final SettingValue<Float> leftYSetting;
  private final SettingValue<Float> leftZSetting;
  private static int count = 0;
  private static float waterclient$originalSwingProgress = 0.0F;

  public HitAnimationModule() {
    super("Hit Animation", FeatureCategory.RENDER);
    SettingValue settingValue2 = new SettingValue<>("X", 0.0F, -2.0F, 2.0F);
    this.settingValue =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Y", 0.0F, -2.0F, 2.0F);
    this.primarySettingValue =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Z", 0.0F, -2.0F, 2.0F);
    this.secondarySettingValue =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Right X", 0.0F, -2.0F, 2.0F);
    this.rightXSetting =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && !this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Right Y", 0.0F, -2.0F, 2.0F);
    this.rightYSetting =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && !this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Right Z", 0.0F, -2.0F, 2.0F);
    this.rightZSetting =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && !this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Left X", 0.0F, -2.0F, 2.0F);
    this.leftXSetting =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && !this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Left Y", 0.0F, -2.0F, 2.0F);
    this.leftYSetting =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && !this.syncBothHandsSetting.getValue());
    settingValue2 = new SettingValue<>("Left Z", 0.0F, -2.0F, 2.0F);
    this.leftZSetting =
        settingValue2.visibleWhen(
            () -> this.customHandViewSetting.getValue() && !this.syncBothHandsSetting.getValue());
    this.addSetting(this.animationModeSetting);
    this.addSetting(this.swingSpeedSetting);
    this.addSetting(this.swingScaleSetting);
    this.addSetting(this.mainHandOnlySetting);
    this.addSetting(this.customHandViewSetting);
    this.addSetting(this.syncBothHandsSetting);
    this.addSetting(this.settingValue);
    this.addSetting(this.primarySettingValue);
    this.addSetting(this.secondarySettingValue);
    this.addSetting(this.rightXSetting);
    this.addSetting(this.rightYSetting);
    this.addSetting(this.rightZSetting);
    this.addSetting(this.leftXSetting);
    this.addSetting(this.leftYSetting);
    this.addSetting(this.leftZSetting);
    INSTANCE = this;
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null
        && INSTANCE.isEnabled()
        && !INSTANCE.animationModeSetting.equalsIgnoreCase("Off")
        && canMainHandStack();
  }

  public static float isEnabledForSwingSpeedSetting() {
    return INSTANCE != null && INSTANCE.isEnabled() ? INSTANCE.swingSpeedSetting.getValue() : 1.0F;
  }

  public static void translate(MatrixStack matrixStack, Hand hand, ItemStack itemStack) {
    if (INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.customHandViewSetting.getValue()) {
      if (itemStack != null && !itemStack.isEmpty()) {
        if (INSTANCE.syncBothHandsSetting.getValue()) {
          float x =
              hand == Hand.MAIN_HAND
                  ? INSTANCE.settingValue.getValue()
                  : -INSTANCE.settingValue.getValue();
          matrixStack.translate(
              x,
              INSTANCE.primarySettingValue.getValue(),
              INSTANCE.secondarySettingValue.getValue());
        } else if (hand == Hand.MAIN_HAND) {
          matrixStack.translate(
              INSTANCE.rightXSetting.getValue(),
              INSTANCE.rightYSetting.getValue(),
              INSTANCE.rightZSetting.getValue());
        } else {
          matrixStack.translate(
              INSTANCE.leftXSetting.getValue(),
              INSTANCE.leftYSetting.getValue(),
              INSTANCE.leftZSetting.getValue());
        }
      }
    }
  }

  public static boolean canTranslate(
      MatrixStack matrixStack,
      Hand hand,
      float waterclient$originalSwingProgress2,
      float waterclient$currentEquipProgress) {
    if (!isEnabledForINSTANCE() || INSTANCE == null) {
      return false;
    }
    if (INSTANCE.mainHandOnlySetting.getValue() && hand != Hand.MAIN_HAND) {
      return false;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.player != null) {
      float value = INSTANCE.swingScaleSetting.getValue();
      int intValue = instance.player.getMainArm() == Arm.RIGHT ? 1 : -1;
      float floatValue =
          MathHelper.sin(
              waterclient$originalSwingProgress2 * waterclient$originalSwingProgress2 * 3.1415927F);
      float floatValue2 =
          MathHelper.sin(MathHelper.sqrt(waterclient$originalSwingProgress2) * 3.1415927F);
      float floatValue3 = MathHelper.sin(waterclient$originalSwingProgress2 * 3.1415927F) * 0.5F;
      matrixStack.translate(
          -0.56F * intValue, 0.52F + waterclient$currentEquipProgress * 0.6F, 0.72F);
      switch (INSTANCE.animationModeSetting.getValue()) {
        case "Swipe":
          matrixStack.translate(0.56F * intValue, -0.32F, -0.72F);
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
          matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-60.0F * intValue));
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-60.0F));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * floatValue * -5.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * floatValue * -120.0F * value));
          break;
        case "Down":
          matrixStack.translate(intValue * 0.56F, -0.32F, -0.72F);
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(76.0F * intValue));
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-100.0F));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * -5.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -155.0F * value));
          break;
        case "Smooth":
          matrixStack.translate(intValue * 0.56F, -0.42F, -0.72F);
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(intValue * floatValue * -20.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Z.rotationDegrees(intValue * floatValue2 * -20.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -80.0F * value));
          matrixStack.translate(0.0F, -0.1F * value, 0.0F);
          break;
        case "Power":
          matrixStack.translate(intValue * 0.56F, -0.32F, -0.72F);
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(61.0F * intValue));
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-60.0F));
          matrixStack.translate(
              -floatValue3 * floatValue3 * floatValue * intValue * value, 0.0F, 0.0F);
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * floatValue * -30.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue3 * -60.0F * value));
          break;
        case "Feast":
          matrixStack.translate(intValue * 0.56F, -0.32F, -0.72F);
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(35.0F * intValue));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * 75.0F * intValue * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -45.0F * value));
          break;
        case "Stab":
          matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -60.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * -30.0F * intValue * value));
          break;
        case "Overhead":
          matrixStack.translate(
              intValue * 0.56F, waterclient$currentEquipProgress * -0.2F - 0.5F, -0.7F);
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(45.0F * intValue));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -85.0F * value));
          matrixStack.translate(intValue * -0.1F, 0.28F, 0.2F);
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-85.0F));
          break;
        case "Cross":
          translate(matrixStack, intValue);
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-60.0F * intValue));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Z.rotationDegrees(
                  (110.0F + 20.0F * floatValue2 * value) * intValue));
          break;
        case "Slash":
          translate(matrixStack, intValue);
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(
                  (-30.0F * (1.0F - floatValue2) - 30.0F) * intValue));
          matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(110.0F * intValue));
          break;
        case "Thrust":
          matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
          matrixStack.translate(intValue * 0.1F, -0.2F, -0.3F);
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(
                  -30.0F * MathHelper.sin(waterclient$originalSwingProgress2 * 3.1415927F) * value
                      - 36.0F));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(
                  25.0F
                      * MathHelper.sin(waterclient$originalSwingProgress2 * 3.1415927F)
                      * intValue
                      * value));
          matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(12.0F * intValue));
          break;
        case "Lunge":
          translate(matrixStack, intValue);
          matrixStack.translate(0.0F, -0.2F, -0.4F);
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(-120.0F * floatValue2 * value - 3.0F));
          break;
        case "Sigma":
          float floatValue4 = MathHelper.sqrt(waterclient$originalSwingProgress2);
          float floatValue5 = -0.3F * MathHelper.sin(floatValue4 * 3.1415927F);
          float y = 0.4F * MathHelper.sin(floatValue4 * 3.1415927F * 2.0F);
          float z = -0.4F * MathHelper.sin(waterclient$originalSwingProgress2 * 3.1415927F);
          matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
          matrixStack.translate(intValue * floatValue5, y, z);
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 45.0F));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(intValue * floatValue2 * 70.0F * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(intValue * floatValue * -20.0F * value));
          break;
        case "Combo":
          if (waterclient$originalSwingProgress2 > 0.0F
              && waterclient$originalSwingProgress2 < 0.15F
              && waterclient$originalSwingProgress > 0.5F) {
            count = (count + 1) % 3;
          }
          waterclient$originalSwingProgress = waterclient$originalSwingProgress2;
          if (count == 0) {
            matrixStack.translate(intValue * 0.56F, -0.32F, -0.72F);
            matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-45.0F * intValue));
            matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-50.0F));
            matrixStack.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * 80.0F * intValue * value));
            matrixStack.multiply(
                RotationAxis.POSITIVE_Z.rotationDegrees(floatValue2 * -30.0F * value));
          } else if (count == 1) {
            matrixStack.translate(intValue * 0.56F, -0.32F, -0.72F);
            matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-45.0F * intValue));
            matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-50.0F));
            matrixStack.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * -80.0F * intValue * value));
            matrixStack.multiply(
                RotationAxis.POSITIVE_Z.rotationDegrees(floatValue2 * 30.0F * value));
          } else {
            matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
            matrixStack.translate(intValue * 0.1F, -0.15F, -0.25F);
            matrixStack.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -90.0F * value - 30.0F));
            matrixStack.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * 20.0F * intValue * value));
            matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(15.0F * intValue));
          }
          break;
        case "Flux":
          float floatValue6 = MathHelper.sqrt(waterclient$originalSwingProgress2);
          float floatValue7 = MathHelper.sin(floatValue6 * 3.1415927F);
          double doubleValue =
              waterclient$originalSwingProgress2 < 1.0F
                  ? 1.0
                      + 2.70158 * Math.pow(waterclient$originalSwingProgress2 - 1.0, 3.0)
                      + 1.70158 * Math.pow(waterclient$originalSwingProgress2 - 1.0, 2.0)
                  : 1.0;
          matrixStack.translate(intValue * 0.56F, -0.42F, -0.72F);
          matrixStack.translate(0.0F, (float) (-0.15 * doubleValue), (float) (-0.3 * doubleValue));
          matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(15.0F * intValue));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Z.rotationDegrees(35.0F * intValue * floatValue7 * value));
          matrixStack.multiply(
              RotationAxis.POSITIVE_X.rotationDegrees(-65.0F * floatValue7 * value));
          matrixStack.translate(0.0F, 0.1F * floatValue7 * value, 0.2F * floatValue7 * value);
          break;
        default:
          return false;
      }
      return true;
    } else {
      return false;
    }
  }

  private static boolean canMainHandStack() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null
        && instance.player != null
        && !instance.player.getMainHandStack().isEmpty();
  }

  private static void translate(MatrixStack matrixStack, int intValue) {
    matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
  }
}
