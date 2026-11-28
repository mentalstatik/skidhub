package water.client.module.features;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import water.client.internal.SettingValue;
import water.client.mixin.KeyBindingMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SwordBotModule extends FeatureModule {
  public static SwordBotModule INSTANCE;
  private final SettingValue<Boolean> aimSetting = new SettingValue<>("Aim", true);
  private final SettingValue<Boolean> attackSetting = new SettingValue<>("Attack", true);
  private final SettingValue<Boolean> movementSetting = new SettingValue<>("Movement", true);
  private final SettingValue<Boolean> criticalHitsSetting =
      new SettingValue<>("Critical Hits", true);
  private final SettingValue<Double> scanRangeSetting =
      new SettingValue<>("Scan Range", 8.0, 1.0, 16.0);
  private final SettingValue<Double> aimSpeedSetting =
      new SettingValue<>("Aim Speed", 0.42, 0.1, 0.9);
  private final SettingValue<Double> attackAngleSetting =
      new SettingValue<>("Attack Angle", 32.0, 1.0, 90.0);
  private final SettingValue<Double> idealMinDistanceSetting =
      new SettingValue<>("Ideal Min Distance", 2.2, 0.5, 5.0);
  private final SettingValue<Double> idealMaxDistanceSetting =
      new SettingValue<>("Ideal Max Distance", 3.0, 0.5, 6.0);
  private PlayerEntity get;
  private float yaw;
  private float pitch;
  private float amount;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int tertiaryCount;
  private int quaternaryCount;
  private boolean enabled;
  private UUID uuid;
  private int quinaryCount;
  private int senaryCount;
  private int septenaryCount;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;

  public SwordBotModule() {
    super("SwordBot", FeatureCategory.COMBAT);
    this.amount = 1.0F;
    this.primaryCount = 20;
    INSTANCE = this;
    this.addSetting(this.aimSetting);
    this.addSetting(this.attackSetting);
    this.addSetting(this.movementSetting);
    this.addSetting(this.criticalHitsSetting);
    this.addSetting(this.scanRangeSetting);
    this.addSetting(this.aimSpeedSetting);
    this.addSetting(this.attackAngleSetting);
    this.addSetting(this.idealMinDistanceSetting);
    this.addSetting(this.idealMaxDistanceSetting);
  }

  @Override
  public void onEnable() {
    if (instance.player != null) {
      this.yaw = instance.player.getYaw();
      this.pitch = instance.player.getPitch();
    }
    this.resetSecondaryEnabled();
  }

  @Override
  public void onDisable() {
    this.resetSecondaryEnabled();
  }

  @Override
  public void onTick() {
    ClientPlayerEntity player = instance.player;
    if (player != null && instance.world != null) {
      if (player.hurtTime > 0) {
        this.tertiaryCount = 0;
        this.quaternaryCount = 0;
        this.enabled = true;
        this.secondaryCount = 0;
        this.getCodeForSwordBotModule();
      }
      PlayerEntity players = this.getPlayers(player);
      if (players != null) {
        UUID uuid2 = players.getUuid();
        if (this.uuid == null || !this.uuid.equals(uuid2)) {
          this.resetSecondaryEnabledAndCode();
          this.uuid = uuid2;
        }
        this.quinaryCount = 0;
        this.senaryCount++;
      } else if (this.uuid != null && ++this.quinaryCount > 40) {
        this.resetSecondaryEnabledAndCode();
        this.uuid = null;
        this.quinaryCount = 0;
        this.senaryCount = 0;
      } else {
        this.senaryCount = 0;
      }
      this.get = players;
      if (this.get == null) {
        this.getCode();
        this.yaw = player.getYaw();
        this.pitch = player.getPitch();
      } else {
        float[] floatValues = getX(getX(this.get), player);
        if (this.aimSetting.getValue()) {
          float floatValue = this.aimSpeedSetting.getValue().floatValue();
          float floatValue2 = floatValues[0];
          float yaw2 = this.yaw;
          this.yaw = clamp(yaw2, floatValue2, floatValue);
          floatValue2 = floatValues[1];
          float pitch2 = this.pitch;
          this.pitch =
              MathHelper.clamp(
                  clampWithAmountAmountAmount(pitch2, floatValue2, (floatValue * 0.82F)),
                  -90.0F,
                  90.0F);
          player.setYaw(this.yaw);
          player.setPitch(this.pitch);
        } else {
          this.yaw = player.getYaw();
          this.pitch = player.getPitch();
        }
        this.getX(player);
      }
    } else {
      this.resetSecondaryEnabled();
    }
  }

  private PlayerEntity getPlayers(ClientPlayerEntity clientPlayerEntity) {
    PlayerEntity get2 = this.get;
    double doubleValue = this.scanRangeSetting.getValue() + 1.25;
    ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
    PlayerEntity get3 = get2;
    ClientPlayerEntity clientPlayerEntity3 = clientPlayerEntity;
    if (isAliveWithClientPlayerEntityPlayerEntityDistance(clientPlayerEntity3, get3, doubleValue)) {
      return this.get;
    }
    if (clientPlayerEntity.hurtTime > 0) {
      get2 = this.get;
      double doubleValue2 = this.scanRangeSetting.getValue() + 4.0;
      clientPlayerEntity2 = clientPlayerEntity;
      PlayerEntity get4 = get2;
      ClientPlayerEntity clientPlayerEntity4 = clientPlayerEntity;
      if (isAlive(clientPlayerEntity4, get4, doubleValue2)) {
        return this.get;
      }
    }
    PlayerEntity playerEntity3 = null;
    double MAX_VALUE = Double.MAX_VALUE;
    for (PlayerEntity entity : instance.world.getPlayers()) {
      double value = this.scanRangeSetting.getValue();
      clientPlayerEntity2 = clientPlayerEntity;
      get2 = entity;
      PlayerEntity get5 = entity;
      ClientPlayerEntity clientPlayerEntity5 = clientPlayerEntity;
      if (isAliveWithClientPlayerEntityPlayerEntityDistance(clientPlayerEntity5, get5, value)) {
        double doubleValue3 = clientPlayerEntity.distanceTo(entity);
        if (doubleValue3 < MAX_VALUE) {
          playerEntity3 = entity;
          MAX_VALUE = doubleValue3;
        }
      }
    }
    return playerEntity3;
  }

  private static boolean isAlive(
      ClientPlayerEntity clientPlayerEntity, PlayerEntity get2, double doubleValue) {
    return get2 != null
        && get2 != clientPlayerEntity
        && get2.isAlive()
        && !get2.isInvisible()
        && !get2.isSpectator()
        && (!FriendsModule.matchesStateForAntiAttackSetting()
            || !FriendsModule.isEnabledForINSTANCE(get2.getName().getString()))
        && clientPlayerEntity.distanceTo(get2) <= doubleValue;
  }

  private static boolean isAliveWithClientPlayerEntityPlayerEntityDistance(
      ClientPlayerEntity clientPlayerEntity, PlayerEntity get2, double doubleValue) {
    return get2 != null
        && get2 != clientPlayerEntity
        && get2.isAlive()
        && !get2.isInvisible()
        && !get2.isSpectator()
        && clientPlayerEntity.canSee(get2)
        && (!FriendsModule.matchesStateForAntiAttackSetting()
            || !FriendsModule.isEnabledForINSTANCE(get2.getName().getString()))
        && clientPlayerEntity.distanceTo(get2) <= doubleValue;
  }

  private void getX(ClientPlayerEntity clientPlayerEntity) {
    if (!this.movementSetting.getValue()) {
      this.getCode();
    } else {
      this.primaryEnabled = true;
      if (this.tertiaryCount != 0) {
        this.setPressed(false, false, false, false, false);
        this.setPressed(false);
      } else {
        if (this.secondaryCount > 0) {
          this.secondaryCount = (this.secondaryCount - 1);
          this.setPressed(false, false, false, false, false);
        } else {
          int count2;
          int intValue = count2 = this.count + 1;
          this.count = count2;
          if (intValue >= this.primaryCount) {
            this.amount = (ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F);
            this.primaryCount = ThreadLocalRandom.current().nextInt(8, 17);
            this.count = 0;
          }
          double x = this.get.getX() - clientPlayerEntity.getX();
          Vec3d vec3d = new Vec3d(x, 0.0, this.get.getZ() - clientPlayerEntity.getZ());
          if (vec3d.lengthSquared() < 1.0E-6) {
            this.setPressed(false, false, false, false, false);
          } else {
            double doubleValue = clientPlayerEntity.distanceTo(this.get);
            double value = this.idealMinDistanceSetting.getValue();
            double doubleValue2 = Math.min(value, this.idealMaxDistanceSetting.getValue());
            double value2 = this.idealMinDistanceSetting.getValue();
            double doubleValue3 = Math.max(value2, this.idealMaxDistanceSetting.getValue());
            boolean flag;
            boolean flag2;
            if (doubleValue < doubleValue2) {
              flag = false;
              flag2 = true;
            } else if (doubleValue > doubleValue3) {
              flag = true;
              flag2 = false;
            } else {
              flag = true;
              flag2 = false;
            }
            boolean pressed = this.amount > 0.0F;
            boolean pressed2 = flag && doubleValue > doubleValue2 + 0.15;
            this.setPressed(flag, flag2, pressed, (!pressed), pressed2);
          }
        }
      }
    }
  }

  public void getEntity() {
    if (this.isEnabled()) {
      ClientPlayerEntity player = instance.player;
      if (player != null && instance.world != null) {
        if (this.get != null) {
          PlayerEntity get2 = this.get;
          double doubleValue = this.scanRangeSetting.getValue() + 1.25;
          ClientPlayerEntity clientPlayerEntity = player;
          PlayerEntity get3 = get2;
          ClientPlayerEntity clientPlayerEntity2 = player;
          if (isAliveWithClientPlayerEntityPlayerEntityDistance(
              clientPlayerEntity2, get3, doubleValue)) {
            if (this.attackSetting.getValue()
                && instance.currentScreen == null
                && instance.interactionManager != null) {
              if (player.getAttackCooldownProgress(0.0F) < 1.0F) {
                return;
              }
              if (this.get.hurtTime > 1) {
                return;
              }
              PlayerEntity get4 = this.get;
              Vec3d vec3d = getX(get4);
              float[] floatValues = getX(vec3d, player);
              float floatValue = floatValues[0];
              float yaw2 = this.yaw;
              double doubleValue2 = abs(yaw2, floatValue);
              if (doubleValue2 >= this.attackAngleSetting.getValue()) {
                return;
              }
              boolean flag = this.canAttributeValue(player);
              if (this.criticalHitsSetting.getValue()) {
                if (!this.enabled || flag) {
                  if (this.tertiaryCount != 0) {
                    this.quaternaryCount = (this.quaternaryCount + 1);
                    boolean onGround = player.isOnGround();
                    this.setPressed(onGround);
                    if (isOnGround(player)) {
                      if (instance.crosshairTarget instanceof EntityHitResult entityHitResult) {
                        clientPlayerEntity =
                            (net.minecraft.client.network.ClientPlayerEntity)
                                entityHitResult.getEntity();
                        if (clientPlayerEntity == this.get) {
                          player.setSprinting(false);
                          this.applySwordBotModule();
                          this.enabled = true;
                          this.septenaryCount = 0;
                          this.tertiaryCount = 0;
                          this.secondaryCount = 1;
                          this.getCodeForSwordBotModule();
                          return;
                        }
                      }
                      if (this.quaternaryCount <= 14) {
                        return;
                      }
                      this.tertiaryCount = 0;
                      this.enabled = true;
                      flag = false;
                      this.septenaryCount = 0;
                      this.getCodeForSwordBotModule();
                    } else {
                      if (this.quaternaryCount <= 14) {
                        if (!player.isOnGround()) {
                          return;
                        }
                        if (this.quaternaryCount <= 4) {
                          return;
                        }
                      }
                      this.tertiaryCount = 0;
                      this.enabled = true;
                      flag = false;
                      this.septenaryCount = 0;
                      this.getCodeForSwordBotModule();
                    }
                  }
                  label79:
                  if (!this.enabled || flag) {
                    if (instance.crosshairTarget instanceof EntityHitResult entityHitResult2) {
                      clientPlayerEntity =
                          (net.minecraft.client.network.ClientPlayerEntity)
                              entityHitResult2.getEntity();
                      if (clientPlayerEntity == this.get) {
                        int senaryCount2 = this.senaryCount;
                        PlayerEntity get5 = this.get;
                        clientPlayerEntity = player;
                        get2 = get5;
                        PlayerEntity get6 = get5;
                        ClientPlayerEntity clientPlayerEntity3 = player;
                        if (isOnGround(clientPlayerEntity3, get6, senaryCount2)) {
                          this.tertiaryCount = 1;
                          this.quaternaryCount = 0;
                          this.primaryEnabled = true;
                          this.setPressed(false, false, false, false, false);
                          this.setPressed(true);
                          return;
                        }
                        if (isOnGround(player)) {
                          player.setSprinting(false);
                          this.applySwordBotModule();
                          this.enabled = true;
                          this.septenaryCount = 0;
                          this.secondaryCount = 1;
                          return;
                        }
                        break label79;
                      }
                    }
                    return;
                  }
                }
              }
              if (instance.crosshairTarget instanceof EntityHitResult entityHitResult3) {
                clientPlayerEntity =
                    (net.minecraft.client.network.ClientPlayerEntity) entityHitResult3.getEntity();
                if (clientPlayerEntity == this.get) {
                  this.applySwordBotModule();
                  this.enabled = true;
                  this.septenaryCount = (this.septenaryCount + 1);
                  this.secondaryCount = 1;
                  return;
                }
              }
              return;
            }
            return;
          }
        }
      }
    }
  }

  private void applySwordBotModule() {
    KeyBindingMixin keyBindingMixin = (KeyBindingMixin) instance.options.attackKey;
    if (keyBindingMixin.water$getPressCount() == 0) {
      keyBindingMixin.water$setPressCount(1);
    }
  }

  private static boolean isOnGround(ClientPlayerEntity entity, PlayerEntity get2, int intValue) {
    return entity.isOnGround()
        && intValue >= 4
        && entity.distanceTo(get2) <= 2.85
        && !entity.isClimbing()
        && !entity.isTouchingWater()
        && !entity.isInLava()
        && !entity.hasVehicle()
        && entity
            .getEntityWorld()
            .isSpaceEmpty(entity, entity.getBoundingBox().offset(0.0, 1.0, 0.0));
  }

  private boolean canAttributeValue(ClientPlayerEntity clientPlayerEntity) {
    if (this.enabled) {
      if (this.septenaryCount >= 3 && clientPlayerEntity.hurtTime <= 0) {
        if (this.get != null) {
          if (this.get.hurtTime <= 1) {
            if (this.senaryCount >= 8) {
              double doubleValue = clientPlayerEntity.distanceTo(this.get);
              if (!(doubleValue < 1.85) && !(doubleValue > 2.75)) {
                double attributeValue =
                    clientPlayerEntity.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
                float health = this.get.getHealth();
                double doubleValue2 = health + this.get.getAbsorptionAmount();
                return doubleValue2 > attributeValue;
              }
              return false;
            }
          }
        }
        return false;
      }
    }
    return false;
  }

  private static boolean isOnGround(ClientPlayerEntity clientPlayerEntity) {
    return clientPlayerEntity.fallDistance >= 0.1F
        && !clientPlayerEntity.isOnGround()
        && clientPlayerEntity.getVelocity().y < 0.0
        && !clientPlayerEntity.isClimbing()
        && !clientPlayerEntity.isTouchingWater()
        && !clientPlayerEntity.isInLava()
        && !clientPlayerEntity.hasVehicle();
  }

  private static Vec3d getX(PlayerEntity playerEntity) {
    return new Vec3d(
        playerEntity.getX(),
        playerEntity.getY() + playerEntity.getStandingEyeHeight() * 0.85,
        playerEntity.getZ());
  }

  private static float[] getX(Vec3d vec3d, ClientPlayerEntity clientPlayerEntity) {
    double doubleValue = vec3d.x - clientPlayerEntity.getX();
    double doubleValue2 =
        vec3d.y - (clientPlayerEntity.getY() + clientPlayerEntity.getStandingEyeHeight());
    double doubleValue3 = vec3d.z - clientPlayerEntity.getZ();
    double doubleValue4 = Math.sqrt(doubleValue * doubleValue + doubleValue3 * doubleValue3);
    return new float[] {
      (float) Math.toDegrees(Math.atan2(doubleValue3, doubleValue)) - 90.0F,
      MathHelper.clamp(
          (float) (-Math.toDegrees(Math.atan2(doubleValue2, doubleValue4))), -90.0F, 90.0F)
    };
  }

  private static float clamp(float yaw2, float floatValue, float floatValue2) {
    float floatValue3 = MathHelper.wrapDegrees(floatValue - yaw2);
    if (Math.abs(floatValue3) < 0.06F) {
      return floatValue;
    }
    float value = floatValue3 * clamp(floatValue2);
    return yaw2
        + MathHelper.clamp(value, -(8.0F + floatValue2 * 42.0F), (8.0F + floatValue2 * 42.0F));
  }

  private static float clampWithAmountAmountAmount(
      float pitch2, float floatValue, float floatValue2) {
    if (Math.abs((floatValue - pitch2)) < 0.04F) {
      return floatValue;
    }
    float value = (floatValue - pitch2) * clamp(floatValue2);
    return pitch2
        + MathHelper.clamp(value, -(6.0F + floatValue2 * 30.0F), (6.0F + floatValue2 * 30.0F));
  }

  private static float clamp(float value) {
    float floatValue = MathHelper.clamp(value, 0.05F, 0.95F);
    return floatValue * floatValue * (3.0F - 2.0F * floatValue);
  }

  private static float abs(float yaw2, float floatValue) {
    return Math.abs(MathHelper.wrapDegrees(yaw2 - floatValue));
  }

  private void resetSecondaryEnabled() {
    Object value = null;
    this.get = (PlayerEntity) value;
    this.count = 0;
    this.secondaryCount = 0;
    this.tertiaryCount = 0;
    this.quaternaryCount = 0;
    this.enabled = false;
    Object value2 = null;
    this.uuid = (UUID) value2;
    this.quinaryCount = 0;
    this.senaryCount = 0;
    this.septenaryCount = 0;
    this.getCodeForSwordBotModule();
    this.getCode();
  }

  private void resetSecondaryEnabledAndCode() {
    this.tertiaryCount = 0;
    this.quaternaryCount = 0;
    this.enabled = false;
    this.secondaryCount = 0;
    this.senaryCount = 0;
    this.septenaryCount = 0;
    this.getCodeForSwordBotModule();
  }

  private void setPressed(
      boolean pressed, boolean pressed2, boolean pressed3, boolean pressed4, boolean pressed5) {
    instance.options.forwardKey.setPressed(pressed);
    instance.options.backKey.setPressed(pressed2);
    instance.options.leftKey.setPressed(pressed3);
    instance.options.rightKey.setPressed(pressed4);
    instance.options.sprintKey.setPressed(pressed5);
  }

  private void getCode() {
    if (this.primaryEnabled) {
      KeyBinding forwardKey = instance.options.forwardKey;
      getCode(forwardKey);
      KeyBinding backKey = instance.options.backKey;
      getCode(backKey);
      KeyBinding leftKey = instance.options.leftKey;
      getCode(leftKey);
      KeyBinding rightKey = instance.options.rightKey;
      getCode(rightKey);
      KeyBinding sprintKey = instance.options.sprintKey;
      getCode(sprintKey);
      this.primaryEnabled = false;
    }
  }

  private void setPressed(boolean pressed) {
    this.secondaryEnabled = true;
    instance.options.jumpKey.setPressed(pressed);
  }

  private void getCodeForSwordBotModule() {
    if (this.secondaryEnabled) {
      KeyBinding jumpKey = instance.options.jumpKey;
      getCode(jumpKey);
      this.secondaryEnabled = false;
    }
  }

  private static void getCode(KeyBinding keyBinding) {
    Key key = ((KeyBindingMixin) keyBinding).key();
    long handle = instance.getWindow().getHandle();
    boolean pressed =
        key.getCategory() == Type.MOUSE
            ? GLFW.glfwGetMouseButton(handle, key.getCode()) == 1
            : key.getCode() >= 0 && GLFW.glfwGetKey(handle, key.getCode()) == 1;
    keyBinding.setPressed(pressed);
  }
}
