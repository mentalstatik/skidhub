package water.client.legacy.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import water.client.internal.BooleanSetting;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.mixin.LivingEntityMixin;

public class SwingAnimationModule extends LegacyModule {
  private static SwingAnimationModule INSTANCE;
  private final SeparatorSetting animationSetting =
      this.getRunnable(new SeparatorSetting("Анимация"));
  private final BooleanSetting autoSwingSetting =
      this.getRunnable(
          new BooleanSetting(
              "Авто взмах",
              "Показывать локальный предпросмотр взмаха в настройках каждые две секунды.",
              false));
  private final ModeValue swingTypeSetting =
      this.getRunnable(
          new ModeValue(
              "Тип",
              "Пресет анимации взмаха.",
              "Взмах",
              "Взмах",
              "Взмах 2",
              "Сдвиг",
              "Слом",
              "Выпад",
              "Копьё",
              "Вниз",
              "Желе",
              "Шлепок",
              "Бонк",
              "Круг",
              "Реализм",
              "Стандарт"));
  private final NumberValue strengthSetting =
      this.getRunnable(new NumberValue("Сила", "Сила анимации взмаха.", 1.0, 0.5, 3.0, 0.05));
  private final NumberValue durationSetting =
      this.getRunnable(
          new NumberValue(
              "Длительность", "Множитель длительности анимации взмаха.", 1.0, 0.5, 4.0, 0.05));
  private final BooleanSetting onlyOnTargetSetting =
      this.getRunnable(
          new BooleanSetting(
              "Только при наводке",
              "Проигрывать анимацию только когда прицел наведён на существо.",
              false));
  private int count;
  private boolean enabled;
  private boolean primaryEnabled;
  private long timestamp;
  private long primaryTimestamp;

  public SwingAnimationModule() {
    super("Swing Animation", "Кастомные анимации взмаха от первого лица.", LegacyCategory.VISUALS);
    this.count = -1;
    this.enabled = true;
    INSTANCE = this;
  }

  public static SwingAnimationModule getINSTANCEForINSTANCE() {
    SwingAnimationModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(SwingAnimationModule.class);
    return instance != null ? instance : INSTANCE;
  }

  @Override
  protected void onDisable() {
    this.primaryEnabled = false;
    this.timestamp = 0L;
    this.primaryTimestamp = 0L;
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesState() && this.instance.player != null) {
      if (this.autoSwingSetting.getValue()) {
        this.getString();
        LegacyClickGuiScreen.matchesStateForLegacyClickGuiScreen();
      }
      this.primaryEnabled = false;
      this.timestamp = 0L;
    }
  }

  private float computeAmount(float floatValue) {
    return 1.0F
        + 2.70158F * (float) Math.pow(floatValue - 1.0F, 3.0)
        + 1.70158F * (float) Math.pow(floatValue - 1.0F, 2.0);
  }

  public static boolean canTranslate(MatrixStack matrixStack, Hand hand, float start) {
    if (!(start <= 0.0F) && !(start >= 1.0F)) {
      MinecraftClient instance = MinecraftClient.getInstance();
      SwingAnimationModule swingAnimationModule = getINSTANCEForINSTANCE();
      if (swingAnimationModule != null
          && swingAnimationModule.isEnabled()
          && instance.player != null
          && matrixStack != null) {
        if (swingAnimationModule.swingTypeSetting.is("Стандарт")) {
          return false;
        }
        ItemStack stackInHand = instance.player.getStackInHand(hand);
        if (!(stackInHand.getItem() instanceof TridentItem)
            && !(stackInHand.getItem() instanceof CrossbowItem)) {
          if (instance.player.isUsingItem() && instance.player.getActiveHand() == hand) {
            return false;
          }
          if (hand != Hand.MAIN_HAND) {
            return false;
          }
          if (swingAnimationModule.onlyOnTargetSetting.getValue()) {
            long longValue = System.currentTimeMillis();
            if (longValue >= swingAnimationModule.primaryTimestamp
                && (!(instance.crosshairTarget instanceof EntityHitResult entityHitResult)
                    || !(entityHitResult.getEntity() instanceof LivingEntity))) {
              return false;
            }
          }
          Arm arm =
              instance.player != null
                  ? instance.player.getMainArm()
                  : instance.options.getMainArm().getValue();
          int intValue = arm == Arm.RIGHT ? 1 : -1;
          float floatValue = MathHelper.sin(start * start * 3.1415927F);
          float floatValue2 = MathHelper.sin(MathHelper.sqrt(start) * 3.1415927F);
          float floatValue3 = (float) Math.sin(start * Math.PI);
          float value = swingAnimationModule.strengthSetting.getFloat();
          matrixStack.translate(intValue * 0.56F, -0.52F, -0.72F);
          switch (swingAnimationModule.swingTypeSetting.getSelected()) {
            case "Взмах 2":
              matrixStack.scale(1.0F, 1.0F, floatValue3 + 1.0F);
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(-90.0F * floatValue3 * (value * 0.3F)));
              break;
            case "Сдвиг":
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 90.0F));
              matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue * -60.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(-90.0F - 20.0F * floatValue3 * value));
              break;
            case "Слом":
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 90.0F));
              matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(intValue * -30.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(-90.0F - 20.0F * floatValue3 * value));
              break;
            case "Выпад":
              matrixStack.translate(0.0F, 0.0F, -floatValue3 * 0.2F);
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 45.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_Y.rotationDegrees(intValue * floatValue * -20.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_Z.rotationDegrees(intValue * floatValue2 * -20.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(
                      floatValue2 * -Math.clamp(value * 55.0F, 55.0F, 80.0F)));
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 10.0F));
              matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-80.0F));
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 60.0F));
              break;
            case "Копьё":
              matrixStack.translate(0.0F, 0.0F, -floatValue3 * 0.2F);
              matrixStack.scale(1.0F, 1.0F, floatValue3 * (value * 0.35F) + 1.0F);
              matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
              break;
            case "Вниз":
              matrixStack.translate(-floatValue3 * 0.5F, floatValue3 * 0.25F, 0.0F);
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 65.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(-110.0F - 80.0F * floatValue3));
              break;
            case "Желе":
              matrixStack.translate(0.0F, 0.0F, -floatValue3 * 0.2F);
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * 35.0F));
              matrixStack.scale(1.0F, 1.0F, floatValue3 * (start * 0.65F * value * 0.2F) + 1.0F);
              matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
              break;
            case "Шлепок":
              matrixStack.multiply(RotationAxis.NEGATIVE_X.rotationDegrees(floatValue2 * 55.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(
                      floatValue2 * floatValue * -120.0F * value));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_Y.rotationDegrees(intValue * (floatValue2 * 60.0F)));
              matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * 55.0F));
              break;
            case "Бонк":
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(15.0F * intValue));
              float floatValue4 = start * start;
              float amountWithAmount = swingAnimationModule.computeAmountWithAmount(floatValue4);
              matrixStack.multiply(
                  RotationAxis.NEGATIVE_X.rotationDegrees(95.0F * amountWithAmount));
              break;
            case "Круг":
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(15.0F * intValue));
              float floatValue5 = MathHelper.lerp(1.0F - start, start, start * 0.5F);
              float amount = swingAnimationModule.computeAmount(floatValue5);
              matrixStack.multiply(
                  RotationAxis.NEGATIVE_X.rotationDegrees(360.0F * amount + 45.0F));
              break;
            case "Реализм":
              float floatValue6 = start;
              MatrixStack matrixStack2 = matrixStack;
              swingAnimationModule.clamp(matrixStack2, intValue, floatValue6, floatValue3, value);
              break;
            case "Взмах":
              matrixStack.multiply(
                  RotationAxis.POSITIVE_Y.rotationDegrees(
                      intValue * (45.0F + floatValue * -20.0F)));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_Z.rotationDegrees(intValue * floatValue2 * -20.0F));
              matrixStack.multiply(
                  RotationAxis.POSITIVE_X.rotationDegrees(floatValue2 * -value * 22.0F));
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(intValue * -45.0F));
              break;
            default:
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(45.0F * intValue));
              matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-45.0F * intValue));
          }
          return true;
        } else {
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private void getINSTANCE(long longValue) {
    LivingEntityMixin livingEntityMixin = (LivingEntityMixin) this.instance.player;
    livingEntityMixin.waterclient_setSwingTime(-1);
    livingEntityMixin.waterclient_setSwinging(true);
    livingEntityMixin.waterclient_setSwingingArm(Hand.MAIN_HAND);
    Integer intValue = getINSTANCEForSwingTypeSetting();
    this.primaryTimestamp =
        (longValue + (intValue == null ? 400L : intValue.intValue() * 50L + 100L));
  }

  private float computeAmountWithAmount(float floatValue) {
    if (floatValue == 0.0F) {
      return 0.0F;
    } else {
      return floatValue == 1.0F
          ? 1.0F
          : (float)
              (Math.pow(2.0, -10.0F * floatValue)
                      * Math.sin((floatValue * 10.0F - 0.75) * 2.0943951023931953)
                  + 1.0);
    }
  }

  private void clamp(
      MatrixStack matrixStack, int intValue, float floatValue, float floatValue2, float value) {
    label14:
    {
      if (floatValue < 0.12F) {
        if (this.enabled) {
          this.count = (this.count * -1);
          this.enabled = false;
          break label14;
        }
      }
      if (floatValue > 0.78F) {
        this.enabled = true;
      }
    }
    int count3 = this.count;
    float deg = intValue * count3 * 22.0F * floatValue2 * MathHelper.clamp(value, 0.5F, 2.0F);
    float deg2 = 45.0F * this.computeAmountWithAmount((floatValue * floatValue)) * floatValue2;
    matrixStack.scale(1.0F, 1.0F, floatValue2 + 1.0F);
    matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(deg));
    matrixStack.multiply(
        RotationAxis.POSITIVE_X.rotationDegrees((-90.0F * floatValue2 * (value * 0.3F))));
    matrixStack.multiply(RotationAxis.NEGATIVE_X.rotationDegrees(deg2));
  }

  public static Integer getINSTANCEForSwingTypeSetting() {
    MinecraftClient instance = MinecraftClient.getInstance();
    SwingAnimationModule swingAnimationModule = getINSTANCEForINSTANCE();
    if (swingAnimationModule != null
        && swingAnimationModule.isEnabled()
        && instance.player != null) {
      if (!swingAnimationModule.swingTypeSetting.is("Стандарт")) {
        float value = swingAnimationModule.durationSetting.getFloat();
        value =
            StatusEffectUtil.hasHaste(instance.player)
                ? value * (6 - (1 + StatusEffectUtil.getHasteAmplifier(instance.player)))
                : value
                    * (instance.player.hasStatusEffect(StatusEffects.MINING_FATIGUE)
                        ? 6
                            + (1
                                    + instance
                                        .player
                                        .getStatusEffect(StatusEffects.MINING_FATIGUE)
                                        .getAmplifier())
                                * 2
                        : 6.0F);
        return Math.max(1, (int) value);
      }
    }
    return null;
  }
}
