package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.explosion.ExplosionImpl;

public class AutoCrystal extends Module {
   private final Setting<Integer> targetRange;
   private final Setting<Integer> minDamage;
   private final Setting<Integer> maxSelfDamage;
   private final Setting<Boolean> antiSuicide;
   private final Setting<Boolean> place;
   private final Setting<Integer> placeRange;
   private final Setting<Integer> placeDelay;
   private final Setting<Boolean> autoSwitch;
   private final Setting<Boolean> breakCrystals;
   private final Setting<Integer> breakRange;
   private final Setting<Integer> breakDelay;
   private final Setting<Boolean> pauseOnEat;
   private int placeTimer;
   private int breakTimer;
   private PlayerEntity target;

   public AutoCrystal() {
      super("Auto Crystal", "Places and breaks end crystals around the closest player.", Category.COMBAT);
      this.group("Targets");
      this.targetRange = this.add(new IntSetting("Target Range", "Players within this many blocks get targeted.", 12, 4, 20));
      this.minDamage = this.add(new IntSetting("Min Damage", "Least damage a crystal has to deal to the target, in half hearts.", 6, 0, 36));
      this.maxSelfDamage = this.add(new IntSetting("Max Self Damage", "Most damage a crystal may deal to you, in half hearts.", 8, 0, 36));
      this.antiSuicide = this.add(new BoolSetting("Anti Suicide", "Never places or breaks a crystal that would kill you.", true));
      this.group("Place");
      this.place = this.add(new BoolSetting("Place", "Places crystals on obsidian and bedrock near the target.", true));
      this.placeRange = this.add(tenths("Place Range", "How far away crystals get placed.", 45));
      this.placeDelay = this.add(new IntSetting("Place Delay", "Ticks between two placements.", 1, 0, 10));
      this.autoSwitch = this.add(new BoolSetting("Auto Switch", "Switches to crystals in your hotbar.", true));
      this.group("Break");
      this.breakCrystals = this.add(new BoolSetting("Break", "Hits crystals near the target.", true));
      this.breakRange = this.add(tenths("Break Range", "How far away crystals get hit.", 45));
      this.breakDelay = this.add(new IntSetting("Break Delay", "Ticks between two hits.", 1, 0, 10));
      this.pauseOnEat = this.add(new BoolSetting("Pause On Eat", "Does nothing while you eat or drink.", true));
   }

   private static IntSetting tenths(String name, String description, int value) {
      return new IntSetting(name, description, value, 20, 60) {
         @Override
         public String display() {
            return this.value / 10 + "." + this.value % 10 + " blocks";
         }
      };
   }

   @Override
   public void onDisable() {
      this.target = null;
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.world != null && mc.interactionManager != null && !mc.player.isSpectator()) {
         if (!this.pauseOnEat.get() || !mc.player.isUsingItem()) {
            this.target = this.findTarget();
            if (this.target != null) {
               if (this.breakTimer > 0) {
                  this.breakTimer--;
               }

               if (this.placeTimer > 0) {
                  this.placeTimer--;
               }

               if (this.breakCrystals.get() && this.breakTimer <= 0 && this.breakCrystal()) {
                  this.breakTimer = this.breakDelay.get();
               } else {
                  if (this.place.get() && this.placeTimer <= 0 && this.placeCrystal()) {
                     this.placeTimer = this.placeDelay.get();
                  }
               }
            }
         }
      }
   }

   private PlayerEntity findTarget() {
      PlayerEntity best = null;
      double bestDistance = this.targetRange.get() * this.targetRange.get();

      for (PlayerEntity player : mc.world.getPlayers()) {
         if (player != mc.player && player.isAlive() && !player.isSpectator() && !player.isCreative()) {
            double distance = player.squaredDistanceTo(mc.player);
            if (distance < bestDistance) {
               bestDistance = distance;
               best = player;
            }
         }
      }

      return best;
   }

   private boolean safe(float self) {
      return self > this.maxSelfDamage.get().intValue()
         ? false
         : !this.antiSuicide.get() || self < mc.player.getHealth() + mc.player.getAbsorptionAmount() - 1.0F;
   }

   private boolean breakCrystal() {
      double range = this.breakRange.get().intValue() / 10.0;
      Vec3d eye = mc.player.getEyePos();
      EndCrystalEntity best = null;
      float bestDamage = 0.0F;

      for (EndCrystalEntity crystal : mc.world.getEntitiesByClass(EndCrystalEntity.class, mc.player.getBoundingBox().expand(range + 1.0), e -> e.isAlive())) {
         if (!(crystal.getEntityPos().squaredDistanceTo(eye) > range * range)) {
            Vec3d pos = crystal.getEntityPos();
            float damage = this.damage(this.target, pos);
            if (!(damage < this.minDamage.get().intValue()) && this.safe(this.damage(mc.player, pos)) && damage > bestDamage) {
               bestDamage = damage;
               best = crystal;
            }
         }
      }

      if (best == null) {
         return false;
      }

      mc.interactionManager.attackEntity(mc.player, best);
      mc.player.swingHand(Hand.MAIN_HAND);
      return true;
   }

   private boolean placeCrystal() {
      Hand hand;
      if (mc.player.getOffHandStack().isOf(Items.END_CRYSTAL)) {
         hand = Hand.OFF_HAND;
      } else if (mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)) {
         hand = Hand.MAIN_HAND;
      } else {
         if (!this.autoSwitch.get()) {
            return false;
         }

         int slot = -1;

         for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.END_CRYSTAL)) {
               slot = i;
               break;
            }
         }

         if (slot < 0) {
            return false;
         }

         mc.player.getInventory().setSelectedSlot(slot);
         hand = Hand.MAIN_HAND;
      }

      double range = this.placeRange.get().intValue() / 10.0;
      int reach = (int)Math.ceil(range);
      Vec3d eye = mc.player.getEyePos();
      BlockPos origin = mc.player.getBlockPos();
      BlockPos best = null;
      float bestScore = -Float.MAX_VALUE;
      Mutable cursor = new Mutable();

      for (int x = -reach; x <= reach; x++) {
         for (int y = -reach; y <= reach; y++) {
            for (int z = -reach; z <= reach; z++) {
               cursor.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
               if (!(Vec3d.ofCenter(cursor).squaredDistanceTo(eye) > range * range)) {
                  BlockState state = mc.world.getBlockState(cursor);
                  if (state.isOf(Blocks.OBSIDIAN) || state.isOf(Blocks.BEDROCK)) {
                     BlockPos above = cursor.up();
                     if (mc.world.isAir(above)) {
                        Box space = new Box(above.getX(), above.getY(), above.getZ(), above.getX() + 1, above.getY() + 2, above.getZ() + 1);
                        if (mc.world.getOtherEntities(null, space).isEmpty()) {
                           Vec3d pos = new Vec3d(cursor.getX() + 0.5, cursor.getY() + 1, cursor.getZ() + 0.5);
                           float damage = this.damage(this.target, pos);
                           if (!(damage < this.minDamage.get().intValue())) {
                              float self = this.damage(mc.player, pos);
                              if (this.safe(self)) {
                                 float score = damage - self * 0.5F;
                                 if (score > bestScore) {
                                    bestScore = score;
                                    best = cursor.toImmutable();
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      if (best == null) {
         return false;
      }

      BlockHitResult hit = new BlockHitResult(new Vec3d(best.getX() + 0.5, best.getY() + 1.0, best.getZ() + 0.5), Direction.UP, best, false);
      mc.interactionManager.interactBlock(mc.player, hand, hit);
      mc.player.swingHand(hand);
      return true;
   }

   private float damage(LivingEntity entity, Vec3d pos) {
      double distance = Math.sqrt(entity.squaredDistanceTo(pos)) / 12.0;
      if (distance > 1.0) {
         return 0.0F;
      }

      double exposure = ExplosionImpl.calculateReceivedDamage(pos, entity);
      double impact = (1.0 - distance) * exposure;
      float damage = (float)((impact * impact + impact) / 2.0 * 7.0 * 12.0 + 1.0);
      if (entity instanceof PlayerEntity) {
         damage = switch (mc.world.getDifficulty()) {
            case PEACEFUL -> 0.0F;
            case EASY -> Math.min(damage / 2.0F + 1.0F, damage);
            case HARD -> damage * 1.5F;
            default -> damage;
         };
      }

      DamageSource source = mc.world.getDamageSources().explosion(null, null);
      damage = DamageUtil.getDamageLeft(entity, damage, source, entity.getArmor(), (float)entity.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS));
      return Math.max(0.0F, damage);
   }

   @Override
   public String getInfoString() {
      return this.target == null ? null : this.target.getGameProfile().name();
   }
}
