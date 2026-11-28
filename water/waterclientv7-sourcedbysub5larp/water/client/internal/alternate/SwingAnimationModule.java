package water.client.internal.alternate;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSubscribe;
import water.client.internal.ClientBootstrap;
import water.client.internal.FirstPersonItemEvent;
import water.client.internal.HandSwingRenderEvent;
import water.client.internal.ModuleInfo;

@ModuleInfo(
    name = "Swing Animation",
    description = "Customizes item swinging animations and weapon positioning",
    category = AlternateModuleCategory.Render,
    bind = -1)
@Environment(EnvType.CLIENT)
public class SwingAnimationModule extends AlternateModule {
  public static AlternateModeSetting animationModeSetting =
      new AlternateModeSetting(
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
  private static int count = 0;
  private static float swingProgress = 0.0F;
  public static AlternateNumberSetting swingSpeedSetting =
      new AlternateNumberSetting("Swing Speed", 1.0F, 0.1F, 3.0F, 0.1F, false);
  public static AlternateNumberSetting swingScaleSetting =
      new AlternateNumberSetting("Swing Scale", 3.7F, 1.0F, 10.0F, 0.1F, false);
  public static AlternateBooleanSetting auraOnlySetting =
      new AlternateBooleanSetting("Aura Only", false);
  public static AlternateBooleanSetting customHandViewSetting =
      new AlternateBooleanSetting("Custom Hand View", false);
  public static AlternateBooleanSetting syncBothHandsSetting =
      new AlternateBooleanSetting("Sync Both Hands", false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled();
              });
  public static AlternateNumberSetting alternateNumberSetting =
      new AlternateNumberSetting("X", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || !syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting primaryAlternateNumberSetting =
      new AlternateNumberSetting("Y", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || !syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting secondaryAlternateNumberSetting =
      new AlternateNumberSetting("Z", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || !syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting rightXSetting =
      new AlternateNumberSetting("Right X", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting rightYSetting =
      new AlternateNumberSetting("Right Y", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting rightZSetting =
      new AlternateNumberSetting("Right Z", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting leftXSetting =
      new AlternateNumberSetting("Left X", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting leftYSetting =
      new AlternateNumberSetting("Left Y", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || syncBothHandsSetting.isEnabled();
              });
  public static AlternateNumberSetting leftZSetting =
      new AlternateNumberSetting("Left Z", 0.0F, -2.0F, 2.0F, 0.01F, false)
          .setBooleanValues(
              () -> {
                AspectRatioModule.ensureInitialized();
                return !customHandViewSetting.isEnabled() || syncBothHandsSetting.isEnabled();
              });

  public SwingAnimationModule() {
    this.addAll(
        animationModeSetting,
        swingSpeedSetting,
        swingScaleSetting,
        auraOnlySetting,
        customHandViewSetting,
        syncBothHandsSetting,
        alternateNumberSetting,
        primaryAlternateNumberSetting,
        secondaryAlternateNumberSetting,
        rightXSetting,
        rightYSetting,
        rightZSetting,
        leftXSetting,
        leftYSetting,
        leftZSetting);
  }

  @AlternateSubscribe
  public void onEvent(HandSwingRenderEvent handSwingRenderEvent) {
    AspectRatioModule.ensureInitialized();
    if (this.enabled) {
      if (canMainHandStack() && handSwingRenderEvent.getHand() == Hand.MAIN_HAND) {
        MatrixStack matrices = handSwingRenderEvent.getMatrices();
        float swingProgress2 = handSwingRenderEvent.getSwingProgress();
        float equipProgress = handSwingRenderEvent.getEquipProgress();
        float settings = swingScaleSetting.getSettings();
        int intValue = instance.player.getMainArm() == Arm.RIGHT ? 1 : -1;
        float floatValue = MathHelper.sin(swingProgress2 * swingProgress2 * 3.1415927F);
        float floatValue2 = MathHelper.sin(MathHelper.sqrt(swingProgress2) * 3.1415927F);
        float floatValue3 = MathHelper.sin(swingProgress2 * 3.1415927F) * 0.5F;
        matrices.translate(-0.56F * intValue, 0.52F + equipProgress * 0.6F, 0.72F);
        label76:
        switch (animationModeSetting.getSettings()) {
          case "Swipe":
            matrices.translate(0.56F * intValue, -0.32F, -0.72F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-60.0F * intValue));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-60.0F));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(
                    floatValue2 * floatValue * -5.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(
                    floatValue2 * floatValue * -120.0F * settings));
            break;
          case "Down":
            matrices.translate(intValue * 0.56F, -0.32F, -0.72F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(76.0F * intValue));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-100.0F));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * -5.0F * settings));
            matrices.multiply(
                RotationAxis.NEGATIVE_X.rotationDegrees(floatValue2 * -100.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -155.0F * settings));
            break;
          case "Smooth":
            matrices.translate(intValue * 0.56F, -0.42F, -0.72F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 45.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * -45.0F));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(intValue * floatValue * -20.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_Z.rotationDegrees(
                    intValue * floatValue2 * -20.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -80.0F * settings));
            matrices.translate(0.0F, -0.1F * settings, 0.0F);
            break;
          case "Power":
            matrices.translate(intValue * 0.56F, -0.32F, -0.72F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(61.0F * intValue));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-60.0F));
            matrices.translate(
                -floatValue3 * floatValue3 * floatValue * intValue * settings, 0.0F, 0.0F);
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(floatValue2 * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(
                    floatValue2 * floatValue * -5.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(
                    floatValue2 * floatValue * -30.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue3 * -60.0F * settings));
            break;
          case "Feast":
            matrices.translate(intValue * 0.56F, -0.32F, -0.72F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(30.0F * intValue));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(30.0F * intValue));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(35.0F * intValue));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(floatValue2 * 75.0F * intValue * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -45.0F * settings));
            break;
          case "Stab":
            matrices.translate(intValue * 0.56F, -0.52F, -0.72F);
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -60.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(
                    floatValue2 * -30.0F * intValue * settings));
            break;
          case "Overhead":
            matrices.translate(intValue * 0.56F, equipProgress * -0.2F - 0.5F, -0.7F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(45.0F * intValue));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -85.0F * settings));
            matrices.translate(intValue * -0.1F, 0.28F, 0.2F);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-85.0F));
            break;
          case "Cross":
            translate(matrices, intValue);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-60.0F * intValue));
            matrices.multiply(
                RotationAxis.POSITIVE_Z.rotationDegrees(
                    (110.0F + 20.0F * floatValue2 * settings) * intValue));
            break;
          case "Slash":
            translate(matrices, intValue);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(
                    (-30.0F * (1.0F - floatValue2) - 30.0F) * intValue));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(110.0F * intValue));
            break;
          case "Thrust":
            matrices.translate(intValue * 0.56F, -0.52F, -0.72F);
            matrices.translate(intValue * 0.1F, -0.2F, -0.3F);
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(
                    -30.0F * MathHelper.sin(swingProgress2 * 3.1415927F) * settings - 36.0F));
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(
                    25.0F * MathHelper.sin(swingProgress2 * 3.1415927F) * intValue * settings));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(12.0F * intValue));
            break;
          case "Lunge":
            translate(matrices, intValue);
            matrices.translate(0.0F, -0.2F, -0.4F);
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(-120.0F * floatValue2 * settings - 3.0F));
            break;
          case "Sigma":
            float floatValue4 = MathHelper.sqrt(swingProgress2);
            float floatValue5 = -0.3F * MathHelper.sin(floatValue4 * 3.1415927F);
            float y = 0.4F * MathHelper.sin(floatValue4 * 3.1415927F * 2.0F);
            float z = -0.4F * MathHelper.sin(swingProgress2 * 3.1415927F);
            matrices.translate(intValue * 0.56F, -0.52F, -0.72F);
            matrices.translate(intValue * floatValue5, y, z);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 45.0F));
            float floatValue6 = MathHelper.sin(swingProgress2 * swingProgress2 * 3.1415927F);
            float floatValue7 = MathHelper.sin(floatValue4 * 3.1415927F);
            matrices.multiply(
                RotationAxis.POSITIVE_Y.rotationDegrees(intValue * floatValue7 * 70.0F * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(
                    intValue * floatValue6 * -20.0F * settings));
            break;
          case "Combo":
            if (swingProgress2 > 0.0F && swingProgress2 < 0.15F && swingProgress > 0.5F) {
              count = ((count + 1) % 3);
            }
            swingProgress = swingProgress2;
            switch (count) {
              case 0:
                matrices.translate(intValue * 0.56F, -0.32F, -0.72F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-45.0F * intValue));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-50.0F));
                matrices.multiply(
                    RotationAxis.POSITIVE_Y.rotationDegrees(
                        floatValue2 * 80.0F * intValue * settings));
                matrices.multiply(
                    RotationAxis.POSITIVE_Z.rotationDegrees(floatValue2 * -30.0F * settings));
                break label76;
              case 1:
                matrices.translate(intValue * 0.56F, -0.32F, -0.72F);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(60.0F * intValue));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-45.0F * intValue));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-50.0F));
                matrices.multiply(
                    RotationAxis.POSITIVE_Y.rotationDegrees(
                        floatValue2 * -80.0F * intValue * settings));
                matrices.multiply(
                    RotationAxis.POSITIVE_Z.rotationDegrees(floatValue2 * 30.0F * settings));
                break label76;
              case 2:
                matrices.translate(intValue * 0.56F, -0.52F, -0.72F);
                matrices.translate(intValue * 0.1F, -0.15F, -0.25F);
                matrices.multiply(
                    RotationAxis.POSITIVE_X.rotationDegrees(
                        floatValue2 * -90.0F * settings - 30.0F));
                matrices.multiply(
                    RotationAxis.POSITIVE_Y.rotationDegrees(
                        floatValue2 * 20.0F * intValue * settings));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(15.0F * intValue));
              default:
                break label76;
            }
          case "Flux":
            float floatValue8 = MathHelper.sqrt(swingProgress2);
            float floatValue9 = MathHelper.sin(floatValue8 * 3.1415927F);
            double doubleValue =
                swingProgress2 < 1.0F
                    ? 1.0
                        + 2.70158 * Math.pow(swingProgress2 - 1.0, 3.0)
                        + 1.70158 * Math.pow(swingProgress2 - 1.0, 2.0)
                    : 1.0;
            matrices.translate(intValue * 0.56F, -0.42F, -0.72F);
            matrices.translate(0.0F, (float) (-0.15 * doubleValue), (float) (-0.3 * doubleValue));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(15.0F * intValue));
            matrices.multiply(
                RotationAxis.POSITIVE_Z.rotationDegrees(35.0F * intValue * floatValue9 * settings));
            matrices.multiply(
                RotationAxis.POSITIVE_X.rotationDegrees(-65.0F * floatValue9 * settings));
            matrices.translate(0.0F, 0.1F * floatValue9 * settings, 0.2F * floatValue9 * settings);
        }
        handSwingRenderEvent.cancel();
      }
    }
  }

  @AlternateSubscribe
  public void onEvent(FirstPersonItemEvent firstPersonItemEvent) {
    AspectRatioModule.ensureInitialized();
    if (this.enabled && customHandViewSetting.isEnabled()) {
      MatrixStack matrixStack = firstPersonItemEvent.getMatrixStack();
      Hand hand = firstPersonItemEvent.getHand();
      ItemStack icon = firstPersonItemEvent.getIcon();
      if (hand != Hand.MAIN_HAND || icon == null || !(icon.getItem() instanceof CrossbowItem)) {
        if (syncBothHandsSetting.isEnabled()) {
          if (hand == Hand.MAIN_HAND) {
            matrixStack.translate(
                alternateNumberSetting.getSettings(),
                primaryAlternateNumberSetting.getSettings(),
                secondaryAlternateNumberSetting.getSettings());
          } else {
            matrixStack.translate(
                -alternateNumberSetting.getSettings(),
                primaryAlternateNumberSetting.getSettings(),
                secondaryAlternateNumberSetting.getSettings());
          }
        } else if (hand == Hand.MAIN_HAND) {
          matrixStack.translate(
              rightXSetting.getSettings(),
              rightYSetting.getSettings(),
              rightZSetting.getSettings());
        } else {
          matrixStack.translate(
              leftXSetting.getSettings(), leftYSetting.getSettings(), leftZSetting.getSettings());
        }
      }
    }
  }

  public static boolean canMainHandStack() {
    AspectRatioModule.ensureInitialized();
    return MinecraftClient.getInstance().player != null
            && MinecraftClient.getInstance().player.getMainHandStack().isEmpty()
        ? false
        : !animationModeSetting.equalsIgnoreCase("Off") && isEnabled();
  }

  public static boolean isEnabled() {
    AspectRatioModule.ensureInitialized();
    if (!auraOnlySetting.isEnabled()) {
      return true;
    }
    AuraModule auraModule =
        (AuraModule) ClientBootstrap.INSTANCE.manager.computeGetClass(AuraModule.class);
    return auraModule != null && auraModule.enabled && AuraModule.get != null;
  }

  private static void translate(MatrixStack matrixStack, int intValue) {
    matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
  }
}
