package dev.sober.modules;

import dev.sober.config.FriendStore;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class KillAura extends Module {
   private final Setting<Integer> range = this.add(new IntSetting("Range", "Players and mobs within this many blocks get hit.", 4, 2, 6));
   private final Setting<Integer> charge = this.add(
      new IntSetting("Charge", "Hits once your attack is charged this many percent. 100 gives full damage.", 100, 10, 100)
   );
   private final Setting<Boolean> players;
   private final Setting<Boolean> friends;
   private final Setting<Boolean> mobs;
   private final Setting<Boolean> animals;
   private final Setting<Boolean> walls;
   private final Setting<Boolean> rotate;
   private final Setting<Boolean> weaponOnly;
   private LivingEntity target;

   public KillAura() {
      super("Kill Aura", "Hits the closest player or mob around you on its own.", Category.MOVEMENT);
      this.group("Targets");
      this.players = this.add(new BoolSetting("Players", "Hits players.", true));
      this.friends = this.add(new BoolSetting("Ignore Friends", "Never hits players on your friend list.", true)).visible(this.players::get);
      this.mobs = this.add(new BoolSetting("Mobs", "Hits hostile mobs.", true));
      this.animals = this.add(new BoolSetting("Animals", "Hits animals and other peaceful mobs.", false));
      this.walls = this.add(new BoolSetting("Through Walls", "Also hits what you cannot see.", false));
      this.group("Behaviour");
      this.rotate = this.add(new BoolSetting("Rotate", "Turns your view to the target before every hit.", true));
      this.weaponOnly = this.add(new BoolSetting("Weapons Only", "Only hits while you hold a sword, axe, mace or trident.", false));
   }

   @Override
   public void onDisable() {
      this.target = null;
   }

   @Override
   public void onTick() {
      this.target = null;
      ClientPlayerEntity player = mc.player;
      if (player != null && mc.world != null && mc.interactionManager != null && mc.currentScreen == null && !player.isSpectator() && !player.isUsingItem()) {
         if (!this.weaponOnly.get() || CombatItems.isWeapon(player.getMainHandStack())) {
            this.target = this.find(player);
            if (this.target != null && !(player.getAttackCooldownProgress(0.5F) * 100.0F < this.charge.get().intValue())) {
               if (this.rotate.get()) {
                  face(player, this.target);
               }

               mc.interactionManager.attackEntity(player, this.target);
               player.swingHand(Hand.MAIN_HAND);
            }
         }
      }
   }

   private LivingEntity find(ClientPlayerEntity player) {
      Vec3d eye = player.getEyePos();
      double max = (double)this.range.get().intValue() * this.range.get().intValue();
      LivingEntity best = null;
      double bestDistance = Double.MAX_VALUE;

      for (Entity entity : mc.world.getEntities()) {
         if (entity instanceof LivingEntity living && this.wanted(living)) {
            double distance = eye.squaredDistanceTo(closest(living.getBoundingBox(), eye));
            if (!(distance > max) && !(distance >= bestDistance) && (this.walls.get() || player.canSee(living))) {
               best = living;
               bestDistance = distance;
            }
         }
      }

      return best;
   }

   private boolean wanted(LivingEntity entity) {
      if (entity == mc.player || !entity.isAlive() || entity.isSpectator() || entity instanceof ArmorStandEntity) {
         return false;
      } else {
         return !(entity instanceof PlayerEntity player)
            ? entity instanceof Monster ? this.mobs.get() : this.animals.get()
            : this.players.get() && (!this.friends.get() || !FriendStore.getInstance().isFriend(player.getGameProfile().name()));
      }
   }

   private static Vec3d closest(Box box, Vec3d eye) {
      return new Vec3d(MathHelper.clamp(eye.x, box.minX, box.maxX), MathHelper.clamp(eye.y, box.minY, box.maxY), MathHelper.clamp(eye.z, box.minZ, box.maxZ));
   }

   private static void face(ClientPlayerEntity player, LivingEntity target) {
      Vec3d eye = player.getEyePos();
      Vec3d aim = target.getBoundingBox().getCenter();
      double dx = aim.x - eye.x;
      double dy = aim.y - eye.y;
      double dz = aim.z - eye.z;
      float yaw = (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0F;
      float pitch = (float)(-Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))));
      player.setYaw(player.getYaw() + MathHelper.wrapDegrees(yaw - player.getYaw()));
      player.setPitch(MathHelper.clamp(pitch, -90.0F, 90.0F));
      player.networkHandler.sendPacket(new LookAndOnGround(player.getYaw(), player.getPitch(), player.isOnGround(), player.horizontalCollision));
   }

   @Override
   public String getInfoString() {
      return this.target == null ? null : this.target.getName().getString();
   }
}
