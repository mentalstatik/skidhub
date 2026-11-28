package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.config.FriendStore;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Render3D;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AimAssist extends Module {
   private final Setting<Integer> range = this.add(new IntSetting("Range", "Targets within this many blocks are aimed at.", 5, 2, 8));
   private final Setting<Integer> fov = this.add(new IntSetting("FOV", "Only targets inside this angle around your crosshair, in degrees.", 60, 10, 180));
   private final Setting<Integer> speed = this.add(
      new IntSetting("Speed", "How fast your view is pulled to the target. Low feels like a soft nudge.", 30, 1, 100)
   );
   private final Setting<AimAssist.Targets> targets = this.add(new EnumSetting<>("Targets", "Aims at players, at mobs or at both.", AimAssist.Targets.Players));
   private final Setting<AimAssist.AimAt> aimAt = this.add(
      new EnumSetting<>("Aim At", "Closest aims at the nearest point of the hitbox, Head at the head, Body at the middle.", AimAssist.AimAt.Closest)
   );
   private final Setting<Boolean> clicking = this.add(new BoolSetting("Only While Clicking", "Only aims while you hold the attack key.", true));
   private final Setting<Boolean> vertical = this.add(new BoolSetting("Vertical", "Also moves your view up and down, not only sideways.", true));
   private final Setting<Boolean> walls = this.add(new BoolSetting("Through Walls", "Also aims at targets you cannot see.", false));
   private final Setting<Boolean> friends = this.add(new BoolSetting("Ignore Friends", "Never aims at players on your friend list.", true));
   private final Setting<Boolean> weaponOnly = this.add(new BoolSetting("Weapons Only", "Only aims while you hold a sword, axe, mace or trident.", false));
   private long lastFrame;
   private LivingEntity target;

   public AimAssist() {
      super("Aim Assist", "Smoothly pulls your view onto the closest player or mob in front of you.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.target = null;
      this.lastFrame = 0L;
   }

   @Override
   public void onRender(Render3D renderer) {
      long now = System.nanoTime();
      float dt = this.lastFrame == 0L ? 0.0F : Math.min(0.05F, (float)(now - this.lastFrame) / 1.0E9F);
      this.lastFrame = now;
      this.target = null;
      if (mc.player != null && mc.world != null && mc.currentScreen == null && !mc.player.isSpectator()) {
         if (!SoberClient.MODULES.get(Freecam.class).isActive() && !SoberClient.MODULES.get(Freelook.class).isActive()) {
            if (!this.clicking.get() || mc.options.attackKey.isPressed()) {
               if (!this.weaponOnly.get() || CombatItems.isWeapon(mc.player.getMainHandStack())) {
                  this.target = this.findTarget();
                  if (this.target != null && !(dt <= 0.0F)) {
                     Vec3d eye = mc.player.getEyePos();
                     Vec3d aim = this.aimPoint(this.target.getBoundingBox(), eye);
                     double dx = aim.x - eye.x;
                     double dy = aim.y - eye.y;
                     double dz = aim.z - eye.z;
                     float wantYaw = (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0F;
                     float wantPitch = (float)(-Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz))));
                     float pull = 1.0F - (float)Math.exp(-this.speed.get() * 0.25F * dt);
                     float yawStep = MathHelper.wrapDegrees(wantYaw - mc.player.getYaw()) * pull;
                     float pitchStep = this.vertical.get() ? (wantPitch - mc.player.getPitch()) * pull : 0.0F;
                     mc.player.changeLookDirection(yawStep / 0.15, pitchStep / 0.15);
                  }
               }
            }
         }
      }
   }

   private LivingEntity findTarget() {
      LivingEntity best = null;
      double bestAngle = this.fov.get().intValue() / 2.0;
      double max = this.range.get() * this.range.get();
      Vec3d eye = mc.player.getEyePos();

      for (Entity entity : mc.world.getEntities()) {
         if (entity instanceof LivingEntity living
            && this.wanted(living)
            && !(living.squaredDistanceTo(mc.player) > max)
            && (this.walls.get() || mc.player.canSee(living))) {
            Vec3d aim = this.aimPoint(living.getBoundingBox(), eye);
            float yaw = (float)Math.toDegrees(Math.atan2(aim.z - eye.z, aim.x - eye.x)) - 90.0F;
            double angle = Math.abs(MathHelper.wrapDegrees(yaw - mc.player.getYaw()));
            if (angle < bestAngle) {
               bestAngle = angle;
               best = living;
            }
         }
      }

      return best;
   }

   private boolean wanted(LivingEntity entity) {
      if (entity == mc.player || !entity.isAlive() || entity.isSpectator() || entity.isInvisible() || entity instanceof ArmorStandEntity) {
         return false;
      } else if (entity instanceof PlayerEntity player) {
         return this.targets.get() == AimAssist.Targets.Mobs
            ? false
            : !this.friends.get() || !FriendStore.getInstance().isFriend(player.getGameProfile().name());
      } else {
         return this.targets.get() != AimAssist.Targets.Players;
      }
   }

   private Vec3d aimPoint(Box box, Vec3d eye) {
      Vec3d center = box.getCenter();

      return switch ((AimAssist.AimAt)this.aimAt.get()) {
         case Closest -> {
            Box inner = box.contract(box.getLengthX() * 0.2, box.getLengthY() * 0.15, box.getLengthZ() * 0.2);
            yield new Vec3d(
               MathHelper.clamp(eye.x, inner.minX, inner.maxX),
               MathHelper.clamp(eye.y, inner.minY, inner.maxY),
               MathHelper.clamp(eye.z, inner.minZ, inner.maxZ)
            );
         }
         case Head -> new Vec3d(center.x, box.maxY - box.getLengthY() * 0.12, center.z);
         case Body -> center;
      };
   }

   @Override
   public String getInfoString() {
      return this.target == null ? null : this.target.getName().getString();
   }

   public enum AimAt {
      Closest,
      Head,
      Body;
   }

   public enum Targets {
      Players,
      Mobs,
      All;
   }
}
