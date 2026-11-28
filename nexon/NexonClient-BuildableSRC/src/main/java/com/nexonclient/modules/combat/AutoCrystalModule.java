package com.nexonclient.modules.combat;

import com.nexonclient.combat.LegitAim;
import com.nexonclient.combat.Rotations;
import com.nexonclient.combat.Targets;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoCrystalModule extends Module {
   public final SliderSetting targetRange = this.addSetting(new SliderSetting("Target range", 4.0F, 14.0F, 8.0F, 0.5F, " blocks"));
   public final SliderSetting placeRange = this.addSetting(new SliderSetting("Place range", 2.0F, 6.0F, 4.5F, 0.1F, " blocks"));
   public final SliderSetting breakRange = this.addSetting(new SliderSetting("Break range", 2.0F, 6.0F, 4.0F, 0.1F, " blocks"));
   public final SliderSetting minDamage = this.addSetting(new SliderSetting("Min damage", 1.0F, 20.0F, 5.0F, 0.5F));
   public final SliderSetting maxSelfDamage = this.addSetting(new SliderSetting("Max self damage", 0.0F, 20.0F, 6.0F, 0.5F));
   public final SliderSetting placeDelay = this.addSetting(new SliderSetting("Place delay", 1.0F, 10.0F, 3.0F, 1.0F, " ticks"));
   public final SliderSetting breakDelay = this.addSetting(new SliderSetting("Break delay", 1.0F, 10.0F, 2.0F, 1.0F, " ticks"));
   public final SliderSetting fov = this.addSetting(new SliderSetting("FOV", 30.0F, 180.0F, 90.0F, 5.0F, "°"));
   public final SliderSetting turnSpeed = this.addSetting(new SliderSetting("Turn speed", 90.0F, 720.0F, 360.0F, 10.0F, "°/s"));
   public final SliderSetting reaction = this.addSetting(new SliderSetting("Reaction", 0.0F, 300.0F, 100.0F, 10.0F, " ms"));
   public final BooleanSetting autoSwitch = this.addSetting(new BooleanSetting("Switch to crystals", true));
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch back", true));
   public final BooleanSetting mobs = this.addSetting(new BooleanSetting("Target mobs too", false));
   private final Random rng = new Random();
   private final Map<BlockPos, Long> failedUntil = new HashMap<>();
   private int placeWait;
   private int breakWait;
   private int switchWait;
   private int reactionLeft;
   private int idleTicks;
   private int prevSlot = -1;
   private Object goalKey;
   private BlockPos spot;
   private BlockPos lastPlaced;
   private long lastPlacedMs;

   public AutoCrystalModule() {
      super(
         "Auto Crystal",
         "COMBAT",
         "Places and breaks end crystals on enemies, only where you're looking: it turns your camera onto the spot and clicks with your crosshair."
      );
   }

   @Override
   protected void onEnable() {
      this.placeWait = this.breakWait = this.switchWait = this.reactionLeft = this.idleTicks = 0;
      this.prevSlot = -1;
      this.goalKey = null;
      this.spot = null;
      this.failedUntil.clear();
   }

   @Override
   protected void onDisable() {
      Rotations.release(this);
      this.restoreSlot();
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.world != null && mc.interactionManager != null) {
         if (this.placeWait > 0) {
            this.placeWait--;
         }

         if (this.breakWait > 0) {
            this.breakWait--;
         }

         if (this.switchWait > 0) {
            this.switchWait--;
         }

         if (!LegitAim.busy(mc, p) && !p.isUsingItem() && !mc.interactionManager.isBreakingBlock() && !Rotations.userOverride()) {
            float fovDeg = this.fov.getFloat();
            List<LivingEntity> targets = Targets.find(
               new Targets.Filter(this.targetRange.getFloat(), true, this.mobs.get(), this.mobs.get(), false, fovDeg, false), "Angle"
            );
            if (targets.isEmpty()) {
               this.idle(mc);
            } else {
               this.idleTicks = 0;
               LivingEntity target = targets.get(0);
               long now = System.currentTimeMillis();
               this.failedUntil.values().removeIf(t -> t < now);
               EndCrystalEntity crystal = this.bestCrystal(mc, p, target, fovDeg);
               if (crystal != null) {
                  Vec3d aim = LegitAim.nearestOnBox(p, crystal.getBoundingBox());
                  if (this.aimAt(crystal, aim)) {
                     if (this.breakWait <= 0 && mc.crosshairTarget instanceof EntityHitResult eh && eh.getEntity() == crystal && LegitAim.serverSees(p)) {
                        mc.interactionManager.attackEntity(p, crystal);
                        p.swingHand(Hand.MAIN_HAND);
                        this.breakWait = this.breakDelay.getInt() + this.rng.nextInt(2);
                     }
                  }
               } else {
                  BlockPos base = this.bestSpot(mc, p, target, fovDeg);
                  if (base == null) {
                     Rotations.release(this);
                     this.goalKey = null;
                  } else {
                     Hand hand = p.getOffHandStack().isOf(Items.END_CRYSTAL)
                        ? Hand.OFF_HAND
                        : (p.getMainHandStack().isOf(Items.END_CRYSTAL) ? Hand.MAIN_HAND : null);
                     if (hand != null) {
                        Vec3d aim = LegitAim.visibleFacePoint(mc, p, base, Math.min((double)this.placeRange.getFloat(), p.getBlockInteractionRange()), fovDeg);
                        if (aim != null && this.aimAt(base, aim)) {
                           BlockHitResult hit = LegitAim.crosshairOn(mc, base);
                           if (hit != null && this.placeWait <= 0 && this.switchWait <= 0 && LegitAim.serverSees(p)) {
                              if (mc.interactionManager.interactBlock(p, hand, hit).isAccepted()) {
                                 p.swingHand(hand);
                                 this.lastPlaced = base;
                                 this.lastPlacedMs = now;
                              } else {
                                 this.failedUntil.put(base, now + 1000L);
                              }

                              this.placeWait = this.placeDelay.getInt() + this.rng.nextInt(2);
                           }
                        }
                     } else if (this.autoSwitch.get()) {
                        int slot = -1;

                        for (int i = 0; i < 9 && slot < 0; i++) {
                           if (p.getInventory().getStack(i).isOf(Items.END_CRYSTAL)) {
                              slot = i;
                           }
                        }

                        if (slot >= 0) {
                           if (this.prevSlot < 0) {
                              this.prevSlot = p.getInventory().getSelectedSlot();
                           }

                           p.getInventory().setSelectedSlot(slot);
                           this.switchWait = 2 + this.rng.nextInt(2);
                        }
                     }
                  }
               }
            }
         } else {
            this.idle(mc);
         }
      }
   }

   private boolean aimAt(Object key, Vec3d point) {
      if (!key.equals(this.goalKey)) {
         this.goalKey = key;
         float ms = this.reaction.getFloat() * (0.7F + 0.6F * this.rng.nextFloat());
         this.reactionLeft = Rotations.lookAngle(point) > 3.0F ? Math.round(ms / 50.0F) : 0;
      }

      if (this.reactionLeft > 0) {
         this.reactionLeft--;
         return false;
      } else {
         Rotations.aim(this, 10, point, this.turnSpeed.getFloat(), 0.06F);
         return true;
      }
   }

   private void idle(MinecraftClient mc) {
      Rotations.release(this);
      this.goalKey = null;
      this.spot = null;
      if (++this.idleTicks > 20) {
         this.restoreSlot();
      }
   }

   private void restoreSlot() {
      ClientPlayerEntity p = MinecraftClient.getInstance().player;
      if (this.switchBack.get() && this.prevSlot >= 0 && p != null) {
         p.getInventory().setSelectedSlot(this.prevSlot);
      }

      this.prevSlot = -1;
   }

   private EndCrystalEntity bestCrystal(MinecraftClient mc, ClientPlayerEntity p, LivingEntity target, float fovDeg) {
      Vec3d eye = p.getEyePos();
      double reach = Math.min((double)this.breakRange.getFloat(), p.getEntityInteractionRange() + 0.5);
      float hp = p.getHealth() + p.getAbsorptionAmount();
      boolean recent = System.currentTimeMillis() - this.lastPlacedMs < 3000L;
      EndCrystalEntity best = null;
      float bestAngle = Float.MAX_VALUE;

      for (EndCrystalEntity c : mc.world.getEntitiesByClass(EndCrystalEntity.class, p.getBoundingBox().expand(reach + 2.0), e -> e.isAlive())) {
         Box box = c.getBoundingBox();
         if (!(Math.sqrt(box.squaredMagnitude(eye)) > reach)) {
            Vec3d aim = LegitAim.nearestOnBox(p, box);
            float angle = Rotations.lookAngle(aim);
            if (!(angle > fovDeg / 2.0F) && !(angle >= bestAngle) && Targets.canSee(eye, aim)) {
               Vec3d pos = new Vec3d(c.getX(), c.getY(), c.getZ());
               float self = damage(mc, pos, p) * 1.1F;
               if (!(self > this.maxSelfDamage.getFloat()) && !(self >= hp - 1.0F)) {
                  boolean ours = recent && this.lastPlaced != null && c.getBlockPos().down().equals(this.lastPlaced);
                  if (ours || !(damage(mc, pos, target) < this.minDamage.getFloat() * 0.5F)) {
                     best = c;
                     bestAngle = angle;
                  }
               }
            }
         }
      }

      return best;
   }

   private BlockPos bestSpot(MinecraftClient mc, ClientPlayerEntity p, LivingEntity target, float fovDeg) {
      Vec3d eye = p.getEyePos();
      double reach = Math.min((double)this.placeRange.getFloat(), p.getBlockInteractionRange());
      float hp = p.getHealth() + p.getAbsorptionAmount();
      int r = (int)Math.ceil(reach);
      BlockPos feet = p.getBlockPos();
      BlockPos best = null;
      float bestScore = -Float.MAX_VALUE;
      float keepScore = -Float.MAX_VALUE;

      for (int x = -r; x <= r; x++) {
         for (int y = -r; y <= r; y++) {
            for (int z = -r; z <= r; z++) {
               BlockPos base = feet.add(x, y, z);
               BlockState state = mc.world.getBlockState(base);
               if (state.isOf(Blocks.OBSIDIAN) || state.isOf(Blocks.BEDROCK)) {
                  Vec3d centre = Vec3d.ofCenter(base);
                  if (!(eye.distanceTo(centre) > reach + 0.5) && !(Rotations.lookAngle(centre) > fovDeg / 2.0F + 10.0F) && !this.failedUntil.containsKey(base)) {
                     BlockPos up = base.up();
                     if (mc.world.isAir(up)) {
                        Box room = new Box(up.getX(), up.getY(), up.getZ(), up.getX() + 1, up.getY() + 2, up.getZ() + 1);
                        if (mc.world.getOtherEntities(null, room).isEmpty()) {
                           Vec3d boom = new Vec3d(base.getX() + 0.5, base.getY() + 1.0, base.getZ() + 0.5);
                           float dmg = damage(mc, boom, target);
                           if (!(dmg < this.minDamage.getFloat())) {
                              float self = damage(mc, boom, p) * 1.1F;
                              if (!(self > this.maxSelfDamage.getFloat())
                                 && !(self >= hp - 1.0F)
                                 && LegitAim.visibleFacePoint(mc, p, base, reach, fovDeg) != null) {
                                 float score = dmg - 0.5F * self - 0.04F * Rotations.lookAngle(centre);
                                 if (base.equals(this.spot)) {
                                    keepScore = score;
                                 }

                                 if (score > bestScore) {
                                    bestScore = score;
                                    best = base;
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

      if (this.spot != null && keepScore > -Float.MAX_VALUE && keepScore >= bestScore - 1.5F) {
         best = this.spot;
      }

      this.spot = best;
      return best;
   }

   private static float damage(MinecraftClient mc, Vec3d pos, LivingEntity e) {
      double dist = Math.sqrt(e.squaredDistanceTo(pos)) / 12.0;
      if (dist > 1.0) {
         return 0.0F;
      } else {
         double impact = (1.0 - dist) * exposure(mc, pos, e);
         float dmg = (float)((impact * impact + impact) / 2.0 * 7.0 * 12.0 + 1.0);
         if (e instanceof PlayerEntity) {
            Difficulty diff = mc.world.getDifficulty();
            if (diff == Difficulty.PEACEFUL) {
               return 0.0F;
            }

            if (diff == Difficulty.EASY) {
               dmg = Math.min(dmg / 2.0F + 1.0F, dmg);
            } else if (diff == Difficulty.HARD) {
               dmg *= 1.5F;
            }
         }

         float armor = e.getArmor();
         float toughness = (float)e.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
         float reduce = MathHelper.clamp(armor - dmg / (2.0F + toughness / 4.0F), armor * 0.2F, 20.0F);
         return dmg * (1.0F - reduce / 25.0F);
      }
   }

   private static double exposure(MinecraftClient mc, Vec3d source, Entity e) {
      Box b = e.getBoundingBox();
      int seen = 0;
      int total = 0;

      for (double fx = 0.0; fx <= 1.0; fx += 0.5) {
         for (double fy = 0.0; fy <= 1.0; fy += 0.5) {
            for (double fz = 0.0; fz <= 1.0; fz += 0.5) {
               Vec3d q = new Vec3d(MathHelper.lerp(fx, b.minX, b.maxX), MathHelper.lerp(fy, b.minY, b.maxY), MathHelper.lerp(fz, b.minZ, b.maxZ));
               BlockHitResult hit = mc.world.raycast(new RaycastContext(q, source, ShapeType.COLLIDER, FluidHandling.NONE, e));
               if (hit.getType() == Type.MISS) {
                  seen++;
               }

               total++;
            }
         }
      }

      return total == 0 ? 0.0 : (double)seen / total;
   }
}
