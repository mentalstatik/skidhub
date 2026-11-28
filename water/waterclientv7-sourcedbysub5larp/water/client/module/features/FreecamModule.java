package water.client.module.features;

import java.util.Locale;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.text.Text;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;
import org.lwjgl.glfw.GLFW;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public class FreecamModule extends FeatureModule {
  public final Vector3d v = new Vector3d();
  public final Vector3d vector3D = new Vector3d();
  private final Vector3d primaryVector3D = new Vector3d();
  public float yaw;
  public float pitch;
  public float amount;
  public float primaryAmount;
  public final SettingValue<Float> speedSetting = new SettingValue<>("Speed", 1.0F, 0.1F, 10.0F);
  public final SettingValue<Boolean> smoothSetting = new SettingValue<>("Smooth", Boolean.TRUE);
  public final SettingValue<Boolean> keepSneakSetting =
      new SettingValue<>("Keep Sneak", Boolean.FALSE);
  public final SettingValue<Boolean> keepMovementSetting =
      new SettingValue<>("Keep Movement", Boolean.FALSE);
  public final SettingValue<Boolean> stickToEyeSetting =
      new SettingValue<>("Stick to Eye", Boolean.FALSE);
  private float secondaryAmount = 0.5F;
  private float tertiaryAmount;
  private Perspective perspective;
  private boolean enabled;
  private long updatedAtNanos;
  private float yawAmount;
  private float pitchAmount;
  private boolean primaryEnabled;
  public boolean sneaking;
  private boolean pressed;
  private boolean pressedEnabled;
  private boolean primaryPressed;
  private boolean secondaryPressed;
  private boolean tertiaryPressed;
  private boolean sneak;
  private boolean sprint;
  public static FreecamModule INSTANCE;

  public FreecamModule() {
    super("Freecam", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.speedSetting);
    this.addSetting(this.smoothSetting);
    this.addSetting(this.keepSneakSetting);
    this.addSetting(this.keepMovementSetting);
    this.addSetting(this.stickToEyeSetting);
  }

  @Override
  public void onEnable() {
    if (instance.player != null && instance.world != null) {
      this.perspective = instance.options.getPerspective();
      this.enabled = instance.chunkCullingEnabled;
      instance.chunkCullingEnabled = false;
      this.yawAmount = instance.player.getYaw();
      this.pitchAmount = instance.player.getPitch();
      this.sneaking = instance.player.isSneaking();
      this.isPressed();
      this.yaw = instance.player.getYaw();
      this.pitch = instance.player.getPitch();
      Vec3d cameraPosVec = instance.player.getCameraPosVec(1.0F);
      this.v.set(cameraPosVec.x, cameraPosVec.y, cameraPosVec.z);
      this.vector3D.set(cameraPosVec.x, cameraPosVec.y, cameraPosVec.z);
      this.amount = this.yaw;
      this.primaryAmount = this.pitch;
      this.updatedAtNanos = System.nanoTime();
      this.primaryVector3D.set(0.0, 0.0, 0.0);
      this.tertiaryAmount = this.clamp();
      this.primaryEnabled = true;
    } else {
      this.isEnabledForFreecamModule();
    }
  }

  @Override
  public void onDisable() {
    if (!this.primaryEnabled) {
      this.primaryVector3D.set(0.0, 0.0, 0.0);
      this.resetPressed();
    } else {
      if (instance.player != null) {
        instance.player.setYaw(this.yawAmount);
        instance.player.setPitch(this.pitchAmount);
        instance.player.setHeadYaw(this.yawAmount);
        instance.player.setBodyYaw(this.yawAmount);
        instance.player.setSneaking(this.sneaking);
      }
      if (instance.options != null) {
        if (this.perspective != null) {
          instance.options.setPerspective(this.perspective);
        } else {
          instance.options.setPerspective(Perspective.FIRST_PERSON);
        }
      }
      instance.chunkCullingEnabled = this.enabled;
      this.primaryVector3D.set(0.0, 0.0, 0.0);
      this.tertiaryAmount = this.clamp();
      this.resetPressed();
      this.primaryEnabled = false;
    }
  }

  private void isEnabledForFreecamModule() {
    if (this.isEnabled()) {
      this.updateEnabled(false);
    }
  }

  @Override
  public void onTick() {
    if (this.isEnabled()) {
      if (instance.player == null || instance.world == null) {
        this.updateEnabled(false);
      } else if (AutoFlyModule.isEnabledForINSTANCE()) {
        this.yawAmount = instance.player.getYaw();
        this.pitchAmount = instance.player.getPitch();
      } else {
        instance.player.setYaw(this.yawAmount);
        instance.player.setPitch(this.pitchAmount);
        instance.player.setHeadYaw(this.yawAmount);
        instance.player.setBodyYaw(this.yawAmount);
        if (this.keepMovementSetting.getValue()) {
          instance.player.setSneaking(this.sneak);
          instance.player.setSprinting(this.sprint);
        } else if (this.keepSneakSetting.getValue() || this.sneaking) {
          instance.player.setSneaking(this.sneaking || this.keepSneakSetting.getValue());
        }
      }
    }
  }

  private boolean isPressed(KeyBinding keyBinding) {
    if (!AutoFlyModule.isEnabledForINSTANCE()) {
      return keyBinding.isPressed();
    }
    Key key = InputUtil.fromTranslationKey(keyBinding.getBoundKeyTranslationKey());
    boolean flag;
    switch (key.getCategory()) {
      case KEYSYM:
        flag = InputUtil.isKeyPressed(instance.getWindow(), key.getCode());
        break;
      case MOUSE:
        flag = GLFW.glfwGetMouseButton(instance.getWindow().getHandle(), key.getCode()) == 1;
        break;
      default:
        flag = false;
    }
    return flag;
  }

  private void isPressed() {
    if (instance.options == null) {
      this.resetPressed();
    } else {
      this.pressed = instance.options.forwardKey.isPressed();
      this.pressedEnabled = instance.options.backKey.isPressed();
      this.primaryPressed = instance.options.leftKey.isPressed();
      this.secondaryPressed = instance.options.rightKey.isPressed();
      this.tertiaryPressed = instance.options.jumpKey.isPressed();
      this.sneak = instance.options.sneakKey.isPressed() || this.sneaking;
      this.sprint = instance.options.sprintKey.isPressed() || instance.player.isSprinting();
    }
  }

  private void resetPressed() {
    this.pressed = false;
    this.pressedEnabled = false;
    this.primaryPressed = false;
    this.secondaryPressed = false;
    this.tertiaryPressed = false;
    this.sneak = false;
    this.sprint = false;
  }

  public void isPressedAndNanoTime() {
    long updatedAtNanos2 = System.nanoTime();
    float floatValue = (float) ((updatedAtNanos2 - this.updatedAtNanos) / 1.0E9);
    this.updatedAtNanos = updatedAtNanos2;
    this.isPressed(floatValue);
  }

  public void isPressed(float floatValue) {
    if (instance.player != null) {
      if (Float.isFinite(floatValue) && !(floatValue <= 0.0F)) {
        floatValue = Math.min(floatValue, 0.25F);
        this.vector3D.set(this.v);
        this.amount = this.yaw;
        this.primaryAmount = this.pitch;
        float floatValue2 = (float) Math.toRadians(this.yaw);
        double doubleValue = -Math.sin(floatValue2);
        double doubleValue2 = Math.cos(floatValue2);
        double doubleValue3 = -Math.cos(floatValue2);
        double doubleValue4 = -Math.sin(floatValue2);
        double doubleValue5 = 0.0;
        double doubleValue6 = 0.0;
        double doubleValue7 = 0.0;
        double doubleValue8 = this.tertiaryAmount * 2.0;
        if (instance.options != null) {
          KeyBinding sprintKey = instance.options.sprintKey;
          if (this.isPressed(sprintKey)) {
            doubleValue8 *= 2.0;
          }
        }
        KeyBinding forwardKey = instance.options.forwardKey;
        if (this.isPressed(forwardKey)) {
          doubleValue5 = 0.0 + doubleValue * doubleValue8;
          doubleValue7 = 0.0 + doubleValue2 * doubleValue8;
        }
        KeyBinding backKey = instance.options.backKey;
        if (this.isPressed(backKey)) {
          doubleValue5 -= doubleValue * doubleValue8;
          doubleValue7 -= doubleValue2 * doubleValue8;
        }
        KeyBinding rightKey = instance.options.rightKey;
        if (this.isPressed(rightKey)) {
          doubleValue5 += doubleValue3 * doubleValue8;
          doubleValue7 += doubleValue4 * doubleValue8;
        }
        KeyBinding leftKey = instance.options.leftKey;
        if (this.isPressed(leftKey)) {
          doubleValue5 -= doubleValue3 * doubleValue8;
          doubleValue7 -= doubleValue4 * doubleValue8;
        }
        KeyBinding jumpKey = instance.options.jumpKey;
        if (this.isPressed(jumpKey)) {
          doubleValue6 = 0.0 + doubleValue8;
        }
        KeyBinding sneakKey = instance.options.sneakKey;
        if (this.isPressed(sneakKey)) {
          doubleValue6 -= doubleValue8;
        }
        if (this.smoothSetting.getValue()) {
          double delta = 1.0 - Math.pow(0.001, floatValue);
          this.primaryVector3D.x =
              MathHelper.lerp(delta, this.primaryVector3D.x, doubleValue5 * 5.0);
          this.primaryVector3D.y =
              MathHelper.lerp(delta, this.primaryVector3D.y, doubleValue6 * 5.0);
          this.primaryVector3D.z =
              MathHelper.lerp(delta, this.primaryVector3D.z, doubleValue7 * 5.0);
        } else {
          double delta2 = 1.0 - Math.exp(-floatValue / 0.012);
          this.primaryVector3D.x =
              MathHelper.lerp(delta2, this.primaryVector3D.x, doubleValue5 * 5.0);
          this.primaryVector3D.y =
              MathHelper.lerp(delta2, this.primaryVector3D.y, doubleValue6 * 5.0);
          this.primaryVector3D.z =
              MathHelper.lerp(delta2, this.primaryVector3D.z, doubleValue7 * 5.0);
        }
        this.v.x = this.v.x + this.primaryVector3D.x * floatValue;
        this.v.y = this.v.y + this.primaryVector3D.y * floatValue;
        this.v.z = this.v.z + this.primaryVector3D.z * floatValue;
      }
    }
  }

  public void clamp(double doubleValue) {
    this.clampForPlayer(doubleValue);
  }

  public void clamp(double doubleValue, double doubleValue2) {
    this.yaw += (float) doubleValue;
    this.pitch += (float) doubleValue2;
    this.yaw = MathHelper.wrapDegrees(this.yaw);
    this.pitch = MathHelper.clamp(this.pitch, -90.0F, 90.0F);
  }

  public double getX() {
    return this.v.x;
  }

  public double getY() {
    return this.v.y;
  }

  public double getZ() {
    return this.v.z;
  }

  public float getYaw() {
    return this.yaw;
  }

  public float getPitch() {
    return this.pitch;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public float getYawAmount() {
    return this.yawAmount;
  }

  public float getPitchAmount() {
    return this.pitchAmount;
  }

  public void clampForPlayer(double doubleValue) {
    if (this.isEnabled() && Double.isFinite(doubleValue) && doubleValue != 0.0) {
      double doubleValue2 = Math.clamp(doubleValue, -32.0, 32.0);
      this.tertiaryAmount =
          (float) Math.clamp(this.tertiaryAmount * Math.pow(1.25, doubleValue2), 0.1F, 10.0);
      if (instance.player != null) {
        instance.player.sendMessage(
            Text.literal(String.format(Locale.ROOT, "Freecam speed: %.2fx", this.tertiaryAmount)),
            true);
      }
    }
  }

  private float clamp() {
    return MathHelper.clamp(this.speedSetting.getValue(), 0.1F, 10.0F);
  }

  public boolean isKeepMovement() {
    return this.keepMovementSetting.getValue();
  }

  public PlayerInput getPlayerInput() {
    return new PlayerInput(
        this.pressed,
        this.pressedEnabled,
        this.primaryPressed,
        this.secondaryPressed,
        this.tertiaryPressed,
        this.sneak,
        this.sprint);
  }

  public Vec2f getVec2F() {
    float index = 0.0F;
    float index2 = 0.0F;
    if (this.pressed) {
      index2 = 1.0F;
    }
    if (this.pressedEnabled) {
      index2--;
    }
    if (this.primaryPressed) {
      index = 1.0F;
    }
    if (this.secondaryPressed) {
      index--;
    }
    if (index != 0.0F && index2 != 0.0F) {
      float floatValue = (float) (1.0 / Math.sqrt(index * index + index2 * index2));
      index *= floatValue;
      index2 *= floatValue;
    }
    return new Vec2f(index, index2);
  }

  public boolean isSneak() {
    return this.keepMovementSetting.getValue()
        ? this.sneak
        : this.keepSneakSetting.getValue() || this.sneaking;
  }

  public boolean isStickToEye() {
    return this.stickToEyeSetting.getValue();
  }

  public static Vec3d isEnabled(Vec3d vec3d, float tickProgress) {
    return INSTANCE != null
            && INSTANCE.isEnabled()
            && INSTANCE.isStickToEye()
            && instance.player != null
        ? instance.player.getCameraPosVec(tickProgress)
        : vec3d;
  }
}
