package water.client.internal;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.ShapeContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.World;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class ExplosionDamage {
  private static final EquipmentSlot[] EQUIPMENT_SLOT_ARRAY;

  private ExplosionDamage() {}

  public static float computeAmount(Vec3d vec2, LivingEntity entity2) {
    return new ExplosionDamage.DamageContext(entity2, Vec3d.ZERO).computeAmount(vec2);
  }

  public static float getInflictedDamage(
      Vec3d vec2, LivingEntity entity2, float floatValue, BlockPos ignored2) {
    return new ExplosionDamage.DamageContext(entity2, Vec3d.ZERO)
        .getInflictedDamage(vec2, floatValue, ignored2);
  }

  public static float getHealth(LivingEntity livingEntity) {
    return livingEntity.getHealth() + livingEntity.getAbsorptionAmount();
  }

  public static boolean isCreative(PlayerEntity playerEntity, float floatValue) {
    return !playerEntity.isCreative() && floatValue * 1.15F + 2.0F >= getHealth(playerEntity);
  }

  private static float computeAmount(double doubleValue) {
    return computeAmount(doubleValue, 12.0);
  }

  private static float computeAmount(double doubleValue, double doubleValue2) {
    return (float) ((doubleValue * doubleValue + doubleValue) / 2.0 * 7.0 * doubleValue2 + 1.0);
  }

  private static float getRegistryManager(LivingEntity livingEntity) {
    var orThrow = livingEntity.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
    int intValue = 0;
    for (EquipmentSlot slot : EQUIPMENT_SLOT_ARRAY) {
      ItemStack equippedStack = livingEntity.getEquippedStack(slot);
      if (!equippedStack.isEmpty()) {
        var PROTECTION = Enchantments.PROTECTION;
        int intValue2 = level(orThrow, PROTECTION, equippedStack);
        var BLAST_PROTECTION = Enchantments.BLAST_PROTECTION;
        intValue += intValue2 + 2 * level(orThrow, BLAST_PROTECTION, equippedStack);
      }
    }
    return intValue;
  }

  private static int level(
      Registry<Enchantment> registry, RegistryKey<Enchantment> key, ItemStack stack) {
    return registry
        .getOptional(key)
        .map(enchantment -> EnchantmentHelper.getLevel(enchantment, stack))
        .orElse(0);
  }

  static {
    EquipmentSlot[] equipmentSlotArray;
    EquipmentSlot[] EQUIPMENT_SLOT_ARRAY2 = equipmentSlotArray = new EquipmentSlot[4];
    equipmentSlotArray[0] = EquipmentSlot.HEAD;
    EQUIPMENT_SLOT_ARRAY2[1] = EquipmentSlot.CHEST;
    EQUIPMENT_SLOT_ARRAY2[2] = EquipmentSlot.LEGS;
    EQUIPMENT_SLOT_ARRAY2[3] = EquipmentSlot.FEET;
    EQUIPMENT_SLOT_ARRAY = EQUIPMENT_SLOT_ARRAY2;
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public static final class DamageContext {
    private final LivingEntity entity;
    private final Vec3d vec;
    private final Box box;
    private final DamageSource damageSource;
    private final float armor;
    private final float armorToughness;
    private final float protection;
    private final float amount;
    private final BlocksAttacksComponent blocksAttacksComponent;
    private final Map<Vec3d, Float> floatValuesByVec3d = new HashMap<>();
    private final Map<ExplosionDamage.RaycastFilter, Float> floatValuesByRaycastFilter =
        new HashMap<>();

    public DamageContext(LivingEntity entity2, Vec3d vec2) {
      this.entity = entity2;
      ExplosionDamage.ensureInitialized();
      this.vec = entity2.getEntityPos().add(vec2);
      this.box = entity2.getBoundingBox().offset(vec2);
      this.damageSource = entity2.getDamageSources().explosion(null, null);
      this.armor = entity2.getArmor();
      this.armorToughness = (float) entity2.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
      this.protection = ExplosionDamage.getRegistryManager(entity2);
      StatusEffectInstance statusEffect = entity2.getStatusEffect(StatusEffects.RESISTANCE);
      this.amount =
          statusEffect == null
              ? 1.0F
              : Math.max(25 - (statusEffect.getAmplifier() + 1) * 5, 0) / 25.0F;
      ItemStack blockingItem = entity2.getBlockingItem();
      this.blocksAttacksComponent =
          blockingItem == null ? null : blockingItem.get(DataComponentTypes.BLOCKS_ATTACKS);
    }

    public LivingEntity getEntity() {
      return this.entity;
    }

    public float computeAmount(Vec3d vec2) {
      return this.getInflictedDamage(vec2);
    }

    public float getInflictedDamage(Vec3d vec2) {
      return this.getInflictedDamage(this.computeAmountForVec(vec2));
    }

    public float computeAmountForVec(Vec3d vec2) {
      double doubleValue = Math.sqrt(this.vec.squaredDistanceTo(vec2)) / 12.0;
      if (doubleValue > 1.0) {
        return 0.0F;
      }
      double doubleValue2 = (1.0 - doubleValue) * this.canEntityWorld(vec2);
      float amount2 = ExplosionDamage.computeAmount(doubleValue2);
      float entityWorld = this.getEntityWorld(amount2);
      return entityWorld - this.getHeadYaw(vec2, entityWorld);
    }

    public float getInflictedDamage(float damageAmount) {
      float damageLeft =
          DamageUtil.getDamageLeft(
              this.entity, damageAmount, this.damageSource, this.armor, this.armorToughness);
      float damageDealt = damageLeft * this.amount;
      return DamageUtil.getInflictedDamage(damageDealt, this.protection);
    }

    public float getInflictedDamage(Vec3d vec2, float floatValue, BlockPos ignored2) {
      return this.getInflictedDamage(this.computeAmount(vec2, floatValue, ignored2));
    }

    public float computeAmount(Vec3d vec2, float floatValue, BlockPos ignored2) {
      double doubleValue = Math.sqrt(this.vec.squaredDistanceTo(vec2)) / (floatValue * 2.0);
      if (doubleValue > 1.0) {
        return 0.0F;
      }
      double doubleValue2 = 1.0 - doubleValue;
      doubleValue2 *= this.canEntityWorld(vec2, ignored2);
      float amount2 = ExplosionDamage.computeAmount(doubleValue2, (floatValue * 2.0));
      float entityWorld = this.getEntityWorld(amount2);
      return entityWorld - this.getHeadYaw(vec2, entityWorld);
    }

    public float computeAmount(Vec3d vec2, float floatValue, BlockPos blockPos, BlockPos pos) {
      double doubleValue = Math.sqrt(this.vec.squaredDistanceTo(vec2)) / (floatValue * 2.0);
      if (doubleValue > 1.0) {
        return 0.0F;
      }
      Box box2 = new Box(pos);
      ExplosionDamage.DamageContext damageContext = this;
      float floatValue2 = this.lerp(vec2, box2, blockPos);
      float amount2 =
          ExplosionDamage.computeAmount(((1.0 - doubleValue) * floatValue2), (floatValue * 2.0));
      damageContext = this;
      float entityWorld = this.getEntityWorld(amount2);
      return this.getInflictedDamage(entityWorld - this.getHeadYaw(vec2, entityWorld));
    }

    private float getHeadYaw(Vec3d vec3d, float damage) {
      ExplosionDamage.ensureInitialized();
      if (this.blocksAttacksComponent != null && !(damage <= 0.0F)) {
        Vec3d rotationVector = this.entity.getRotationVector(0.0F, this.entity.getHeadYaw());
        Vec3d vec3d2 = vec3d.subtract(this.vec);
        Vec3d vec3d3 = new Vec3d(vec3d2.x, 0.0, vec3d2.z).normalize();
        double angle = Math.acos(MathHelper.clamp(vec3d3.dotProduct(rotationVector), -1.0, 1.0));
        return this.blocksAttacksComponent.getDamageReductionAmount(
            this.damageSource, damage, angle);
      } else {
        return 0.0F;
      }
    }

    public float computeAmountWithVec3D(Vec3d vec2) {
      double doubleValue = Math.sqrt(this.vec.squaredDistanceTo(vec2)) / 12.0;
      float floatValue;
      if (doubleValue > 1.0) {
        floatValue = 0.0F;
      } else {
        float amount2 = ExplosionDamage.computeAmount((1.0 - doubleValue));
        floatValue = this.getInflictedDamage(this.getEntityWorld(amount2));
      }
      return floatValue;
    }

    public float computeAmount(Vec3d vec2, float floatValue) {
      ExplosionDamage.ensureInitialized();
      double doubleValue = Math.sqrt(this.vec.squaredDistanceTo(vec2)) / (floatValue * 2.0);
      float floatValue2;
      if (doubleValue > 1.0) {
        floatValue2 = 0.0F;
      } else {
        float amount2 = ExplosionDamage.computeAmount((1.0 - doubleValue), (floatValue * 2.0));
        floatValue2 = this.getInflictedDamage(this.getEntityWorld(amount2));
      }
      FeatureModule.ensureInitialized();
      return floatValue2;
    }

    private float canEntityWorld(Vec3d end) {
      ExplosionDamage.ensureInitialized();
      Float floatValue = this.floatValuesByVec3d.get(end);
      if (floatValue != null) {
        return floatValue;
      }
      Object value2 = null;
      Object value3 = null;
      ExplosionDamage.DamageContext damageContext = this;
      BlockPos blockPos = (BlockPos) value3;
      float floatValue2;
      if (damageContext.canEntityWorldForEntity(end, blockPos)) {
        floatValue2 = 1.0F;
      } else {
        Object value4 = null;
        damageContext = this;
        Box box2 = (Box) value2;
        BlockPos blockPos2 = (BlockPos) value4;
        floatValue2 = this.lerp(end, box2, blockPos2);
      }
      this.floatValuesByVec3d.put(end, floatValue2);
      return floatValue2;
    }

    private float canEntityWorld(Vec3d center2, BlockPos ignored2) {
      ExplosionDamage.RaycastFilter raycastFilter =
          new ExplosionDamage.RaycastFilter(center2, ignored2);
      ExplosionDamage.ensureInitialized();
      Float floatValue = this.floatValuesByRaycastFilter.get(raycastFilter);
      if (floatValue != null) {
        return floatValue;
      }
      ExplosionDamage.DamageContext damageContext = this;
      float floatValue2;
      if (damageContext.canEntityWorldForEntity(center2, ignored2)) {
        floatValue2 = 1.0F;
      } else {
        Object value2 = null;
        damageContext = this;
        Box box2 = (Box) value2;
        floatValue2 = this.lerp(center2, box2, ignored2);
      }
      this.floatValuesByRaycastFilter.put(raycastFilter, floatValue2);
      return floatValue2;
    }

    private Box union(Vec3d pos1) {
      return this.box.union(new Box(pos1, pos1));
    }

    private boolean canEntityWorldForEntity(Vec3d vec3d, BlockPos blockPos) {
      World entityWorld = this.entity.getEntityWorld();
      ShapeContext context = ShapeContext.of(this.entity);
      ExplosionDamage.ensureInitialized();
      int intValue = MathHelper.floor(Math.min(this.box.minX, vec3d.x));
      int intValue2 = MathHelper.floor(Math.min(this.box.minY, vec3d.y));
      int intValue3 = MathHelper.floor(Math.min(this.box.minZ, vec3d.z));
      int intValue4 = MathHelper.floor(Math.max(this.box.maxX, vec3d.x));
      int intValue5 = MathHelper.floor(Math.max(this.box.maxY, vec3d.y));
      int intValue6 = MathHelper.floor(Math.max(this.box.maxZ, vec3d.z));
      Mutable pos = new Mutable();
      for (int index = intValue; index <= intValue4; index++) {
        for (int index2 = intValue2; index2 <= intValue5; index2++) {
          for (int index3 = intValue3; index3 <= intValue6; index3++) {
            pos.set(index, index2, index3);
            if (!pos.equals(blockPos)
                && !entityWorld
                    .getBlockState(pos)
                    .getCollisionShape(entityWorld, pos, context)
                    .isEmpty()) {
              return false;
            }
          }
        }
      }
      return true;
    }

    private float lerp(Vec3d end, Box box2, BlockPos blockPos) {
      double doubleValue = 1.0 / ((this.box.maxX - this.box.minX) * 2.0 + 1.0);
      ExplosionDamage.ensureInitialized();
      double doubleValue2 = 1.0 / ((this.box.maxY - this.box.minY) * 2.0 + 1.0);
      double doubleValue3 = 1.0 / ((this.box.maxZ - this.box.minZ) * 2.0 + 1.0);
      double doubleValue4 = (1.0 - Math.floor(1.0 / doubleValue) * doubleValue) / 2.0;
      double doubleValue5 = (1.0 - Math.floor(1.0 / doubleValue3) * doubleValue3) / 2.0;
      if (!(doubleValue < 0.0) && !(doubleValue2 < 0.0) && !(doubleValue3 < 0.0)) {
        World entityWorld = this.entity.getEntityWorld();
        int index = 0;
        int index2 = 0;
        for (double delta = 0.0; delta <= 1.0; delta += doubleValue) {
          for (double delta2 = 0.0; delta2 <= 1.0; delta2 += doubleValue2) {
            for (double delta3 = 0.0; delta3 <= 1.0; delta3 += doubleValue3) {
              double x = MathHelper.lerp(delta, this.box.minX, this.box.maxX) + doubleValue4;
              double y = MathHelper.lerp(delta2, this.box.minY, this.box.maxY);
              Vec3d start =
                  new Vec3d(
                      x, y, MathHelper.lerp(delta3, this.box.minZ, this.box.maxZ) + doubleValue5);
              BlockHitResult blockHitResult =
                  entityWorld.raycast(
                      new RaycastContext(
                          start, end, ShapeType.COLLIDER, FluidHandling.NONE, this.entity));
              label37:
              if (blockHitResult.getType() == Type.MISS
                  || blockHitResult.getBlockPos().equals(blockPos)) {
                if (box2 != null) {
                  if (canLerp(box2, start, end)) {
                    break label37;
                  }
                }
                index++;
              }
              index2++;
            }
          }
        }
        return (float) index / index2;
      } else {
        return 0.0F;
      }
    }

    private static boolean canLerp(Box box2, Vec3d pos, Vec3d vec3d) {
      ExplosionDamage.ensureInitialized();
      Vec3d to =
          new Vec3d(
              MathHelper.lerp(1.0E-7, vec3d.x, pos.x),
              MathHelper.lerp(1.0E-7, vec3d.y, pos.y),
              MathHelper.lerp(1.0E-7, vec3d.z, pos.z));
      return box2.contains(pos) || box2.raycast(pos, to).isPresent();
    }

    private float getEntityWorld(float floatValue) {
      ExplosionDamage.ensureInitialized();
      if (!(this.entity instanceof PlayerEntity)) {
        return floatValue;
      }
      float floatValue2;
      switch (this.entity.getEntityWorld().getDifficulty()) {
        case PEACEFUL:
          floatValue2 = 0.0F;
          break;
        case EASY:
          floatValue2 = Math.min(floatValue / 2.0F + 1.0F, floatValue);
          break;
        case NORMAL:
          floatValue2 = floatValue;
          break;
        case HARD:
          floatValue2 = floatValue * 1.5F;
          break;
        default:
          throw new MatchException(null, null);
      }
      return floatValue2;
    }
  }

  @Environment(EnvType.CLIENT)
  private record RaycastFilter(Vec3d center, BlockPos ignored) {
    public Vec3d center() {
      return this.center;
    }

    public BlockPos ignored() {
      return this.ignored;
    }
  }
}
