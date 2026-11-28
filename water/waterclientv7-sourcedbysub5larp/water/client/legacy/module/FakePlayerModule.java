package water.client.legacy.module;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import water.client.internal.BooleanSetting;
import water.client.internal.EntityRenderEvent;
import water.client.internal.EventBus;
import water.client.internal.LivingEntityRenderEvent;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public class FakePlayerModule extends LegacyModule {
  private static final String[] STRING_ARRAY =
      new String[] {
        "Steve",
        "Alex",
        "Herobrine",
        "Nagibator",
        "Vitalik",
        "Sanya",
        "Dimon",
        "Leha",
        "KolyaPRO",
        "Artem",
        "Nikita",
        "Timoha",
        "Zhenya",
        "MaksFX",
        "Vladik"
      };
  private final BooleanSetting walkSetting =
      this.getRunnable(
          new BooleanSetting("Ходьба", "Фейк-игрок ходит из стороны в сторону.", true));
  private final BooleanSetting rotateSetting =
      this.getRunnable(new BooleanSetting("Поворот к игроку", "Фейк-игрок смотрит на тебя.", true));
  private final BooleanSetting totemSetting =
      this.getRunnable(
          new BooleanSetting(
              "Тотем", "Фейк-игрок держит тотем и ломает его каждые 3 удара.", false));
  private OtherClientPlayerEntity entity;
  private Vec3d entityPos;
  private Vec3d vec3D;
  private float yaw;
  private float amount;
  private int count;

  public FakePlayerModule() {
    super("FakePlayer", "Спавнит клиентского фейк-игрока для битья/теста.", LegacyCategory.VISUALS);
    this.entityPos = Vec3d.ZERO;
    this.vec3D = Vec3d.ZERO;
  }

  private void getX() {
    Vec3d entityPos2 = this.entityPos;
    float yaw2 = this.yaw;
    float pitch = 0.0F;
    if (this.walkSetting.getValue()) {
      this.amount = (this.amount + 0.1F);
      entityPos2 = this.entityPos.add(this.vec3D.multiply(MathHelper.sin(this.amount) * 2.0F));
      double value = MathHelper.cos(this.amount) >= 0.0F ? 1.0 : -1.0;
      Vec3d vec3d = this.vec3D.multiply(value);
      yaw2 = (float) Math.toDegrees(MathHelper.atan2(-vec3d.x, vec3d.z));
    }
    if (this.rotateSetting.getValue()) {
      double x = this.instance.player.getX();
      double x2 = x - this.entity.getX();
      x = this.instance.player.getEyeY();
      double y = x - this.entity.getEyeY();
      x = this.instance.player.getZ();
      double y2 = x - this.entity.getZ();
      yaw2 = (float) Math.toDegrees(MathHelper.atan2(y2, x2)) - 90.0F;
      pitch = (float) (-Math.toDegrees(MathHelper.atan2(y, Math.hypot(x2, y2))));
    }
    this.entity.getInterpolator().refreshPositionAndAngles(entityPos2, yaw2, pitch);
    this.entity.updateTrackedHeadRotation(yaw2, 3);
  }

  @Override
  protected void onDisable() {
    this.getEntityWorld();
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      if (this.instance.player != null && this.instance.world != null) {
        if (this.entity == null
            || this.entity.isRemoved()
            || this.entity.getEntityWorld() != this.instance.world) {
          this.setId();
        }
        this.getMaxHealth();
        this.getX();
      } else {
        this.entity = null;
      }
    }
  }

  private void setId() {
    ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
    String name =
        STRING_ARRAY[threadLocalRandom.nextInt(STRING_ARRAY.length)]
            + threadLocalRandom.nextInt(10, 100);
    FakePlayerModule.SimulatedPlayer entity2 =
        new FakePlayerModule.SimulatedPlayer(
            this.instance.world, new GameProfile(UUID.randomUUID(), name));
    entity2.setId(-threadLocalRandom.nextInt(1000000, 2000000));
    this.entityPos = this.instance.player.getEntityPos();
    this.yaw = this.instance.player.getYaw();
    float value = this.yaw * 0.017453292F;
    this.vec3D = new Vec3d(-MathHelper.cos(value), 0.0, -MathHelper.sin(value));
    this.amount = 0.0F;
    entity2.refreshPositionAndAngles(
        this.entityPos.x, this.entityPos.y, this.entityPos.z, this.yaw, 0.0F);
    entity2.setHeadYaw(this.yaw);
    entity2.setBodyYaw(this.yaw);
    this.instance.world.addEntity(entity2);
    this.entity = entity2;
    this.count = 0;
    this.getMaxHealth();
  }

  private void addEmitter() {
    ItemStack stack = new ItemStack(Items.TOTEM_OF_UNDYING);
    this.entity.equipStack(EquipmentSlot.OFFHAND, stack);
    this.instance.particleManager.addEmitter(this.entity, ParticleTypes.TOTEM_OF_UNDYING, 30);
    ClientWorld world = this.instance.world;
    double x = this.entity.getX();
    double y = this.entity.getY();
    double z = this.entity.getZ();
    world.playSoundClient(
        x, y, z, SoundEvents.ITEM_TOTEM_USE, this.entity.getSoundCategory(), 1.0F, 1.0F, false);
    EventBus instance = EventBus.getINSTANCE();
    instance.isEnabled(new LivingEntityRenderEvent(this.entity, false));
  }

  private void getMaxHealth() {
    if (this.entity != null) {
      this.entity.equipStack(
          EquipmentSlot.OFFHAND,
          this.totemSetting.getValue() ? new ItemStack(Items.TOTEM_OF_UNDYING) : ItemStack.EMPTY);
      if (!this.totemSetting.getValue()) {
        this.count = 0;
        this.entity.setHealth(this.entity.getMaxHealth());
      }
    }
  }

  private void getEntityWorld() {
    if (this.entity != null) {
      if (this.entity.getEntityWorld() instanceof ClientWorld clientWorld) {
        clientWorld.removeEntity(this.entity.getId(), RemovalReason.DISCARDED);
      }
      Object value = null;
      this.entity = (OtherClientPlayerEntity) value;
    }
  }

  public static boolean matchesEntity(Entity entity2) {
    return entity2 instanceof FakePlayerModule.SimulatedPlayer;
  }

  private void setHealth() {
    this.count = 0;
    this.entity.setHealth(1.0F);
    this.addEmitter();
    this.entity.setHealth(this.entity.getMaxHealth());
  }

  @Subscribe
  private void onAttackEntity(EntityRenderEvent entityRenderEvent) {
    if (this.entity != null) {
      Entity entity2 = entityRenderEvent.getEntity();
      if (entity2 == this.entity) {
        entityRenderEvent.resetEnabled();
        if (this.instance.player != null) {
          this.instance.player.attack(this.entity);
          this.getAttributeValue();
          if (this.totemSetting.getValue()) {
            int count2;
            int intValue = count2 = this.count + 1;
            this.count = count2;
            if (intValue >= 3) {
              this.setHealth();
            } else {
              float maxHealth = this.entity.getMaxHealth();
              float floatValue = maxHealth * (3 - this.count) / 3.0F;
              this.entity.setHealth(Math.max(1.0F, floatValue));
            }
          }
        }
        return;
      }
    }
  }

  private void getAttributeValue() {
    double attributeValue = this.instance.player.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
    int intValue = Math.max(1, (int) (attributeValue * 0.5));
    for (int index = 0; index < intValue; index++) {
      ClientWorld world = this.instance.world;
      SimpleParticleType DAMAGE_INDICATOR = ParticleTypes.DAMAGE_INDICATOR;
      double x = this.entity.getX();
      double bodyY = this.entity.getBodyY(0.5);
      world.addParticleClient(
          DAMAGE_INDICATOR,
          x,
          bodyY,
          this.entity.getZ(),
          this.instance.world.random.nextGaussian() * 0.1,
          0.0,
          this.instance.world.random.nextGaussian() * 0.1);
    }
  }

  public static final class SimulatedPlayer extends OtherClientPlayerEntity {
    public SimulatedPlayer(ClientWorld clientWorld, GameProfile gameProfile) {
      super(clientWorld, gameProfile);
    }
  }
}
