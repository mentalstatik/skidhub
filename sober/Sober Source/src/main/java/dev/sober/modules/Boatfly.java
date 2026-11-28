package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.KeySetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.util.math.Vec3d;

public class Boatfly extends Module {
   private final Setting<Integer> speed = this.add(new IntSetting("Speed", "Horizontal flying speed, in blocks per second.", 20, 1, 100));
   private final Setting<Integer> verticalSpeed = this.add(
      new IntSetting("Vertical Speed", "How fast you rise or sink with the height key, the up key or the down key, in blocks per second.", 10, 1, 60)
   );
   private final Setting<Boolean> phase = this.add(
      new BoolSetting(
         "Phase", "Flies through blocks with the boat. Only works on servers that do not check vehicle movement, otherwise the boat gets pulled back.", false
      )
   );
   private final Setting<Boolean> turn = this.add(new BoolSetting("Face Look Direction", "Turns the boat to where you are looking.", true));
   private final Setting<Boolean> allVehicles = this.add(
      new BoolSetting("All Vehicles", "Also flies with horses, pigs, striders and other rideable mobs, not only boats.", false)
   );
   private final KeySetting forwardKey;
   private final KeySetting backKey;
   private final KeySetting leftKey;
   private final KeySetting rightKey;
   private final KeySetting heightKey;
   private final KeySetting upKey;
   private final KeySetting downKey;
   private final KeySetting exitKey;
   private static boolean moving;
   private static Entity phased;

   public Boatfly() {
      super(
         "Boatfly",
         "Fly with a boat. WASD moves, hold the sprint key (Ctrl) and look up or down to change height, jump (Space) gets you out. All keys can be changed in the settings. Servers that do not allow flying can kick you after a few seconds in the air.",
         Category.MOVEMENT
      );
      this.group("Keys");
      this.forwardKey = (KeySetting)this.<Integer>add(
         new KeySetting("Forward Key", "Flies forward. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.forwardKey)
      );
      this.backKey = (KeySetting)this.<Integer>add(
         new KeySetting("Back Key", "Flies backwards. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.backKey)
      );
      this.leftKey = (KeySetting)this.<Integer>add(
         new KeySetting("Left Key", "Flies to the left. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.leftKey)
      );
      this.rightKey = (KeySetting)this.<Integer>add(
         new KeySetting("Right Key", "Flies to the right. Click and press a key. Right click resets it to your Minecraft key.", () -> mc.options.rightKey)
      );
      this.heightKey = (KeySetting)this.<Integer>add(
         new KeySetting("Height Key", "Hold it and look up to rise or look down to sink. Default is your sprint key (Ctrl).", () -> mc.options.sprintKey)
      );
      this.upKey = (KeySetting)this.<Integer>add(new KeySetting("Up Key", "Optional key that always rises while held. Right click removes it.", () -> null));
      this.downKey = (KeySetting)this.<Integer>add(new KeySetting("Down Key", "Optional key that always sinks while held. Right click removes it.", () -> null));
      this.exitKey = (KeySetting)this.<Integer>add(
         new KeySetting("Exit Key", "Gets you out of the boat. Default is your jump key (Space).", () -> mc.options.jumpKey)
      );
   }

   private static Boatfly instance() {
      return SoberClient.MODULES.get(Boatfly.class);
   }

   public static boolean controlling() {
      if (mc.player != null && mc.player.getVehicle() != null) {
         Boatfly fly = instance();
         return fly != null && fly.isActive() ? mc.player.getVehicle() instanceof AbstractBoatEntity || fly.allVehicles.get() : false;
      } else {
         return false;
      }
   }

   public static boolean exitPressed() {
      Boatfly fly = instance();
      return fly != null && fly.exitKey.isPressed();
   }

   public static boolean move(Entity entity, MovementType type) {
      if (!moving && type == MovementType.SELF && mc.player != null && entity == mc.player.getVehicle()) {
         Boatfly fly = instance();
         if (fly == null || !fly.isActive()) {
            return false;
         }

         if (!(entity instanceof AbstractBoatEntity) && !fly.allVehicles.get()) {
            return false;
         }

         double vertical = 0.0;
         if (fly.heightKey.isPressed()) {
            double pitch = Math.sin(Math.toRadians(mc.player.getPitch()));
            if (Math.abs(pitch) > 0.15) {
               vertical = -pitch;
            }
         }

         boolean up = fly.upKey.isPressed();
         boolean down = fly.downKey.isPressed();
         if (up != down) {
            vertical = up ? 1.0 : -1.0;
         }

         Vec3d velocity = fly.horizontal(mc.player.getYaw(), fly.speed.get().intValue() / 20.0)
            .add(0.0, vertical * fly.verticalSpeed.get().intValue() / 20.0, 0.0);
         if (fly.turn.get()) {
            entity.setYaw(mc.player.getYaw());
         }

         entity.setVelocity(velocity);
         if (fly.phase.get()) {
            entity.noClip = true;
            phased = entity;
            entity.setPosition(entity.getX() + velocity.x, entity.getY() + velocity.y, entity.getZ() + velocity.z);
            return true;
         }

         moving = true;

         try {
            entity.move(type, velocity);
         } finally {
            moving = false;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean phasing() {
      return phased != null && mc.player != null && phased == mc.player.getVehicle();
   }

   private void release(boolean always) {
      if (phased != null) {
         if (always || !this.phase.get() || !phasing()) {
            phased.noClip = false;
            phased = null;
         }
      }
   }

   @Override
   public void onTick() {
      this.release(false);
   }

   @Override
   public void onDisable() {
      this.release(true);
   }

   @Override
   public void onGameLeft() {
      phased = null;
   }

   private Vec3d horizontal(float yaw, double speed) {
      double forward = 0.0;
      double side = 0.0;
      if (this.forwardKey.isPressed()) {
         forward++;
      }

      if (this.backKey.isPressed()) {
         forward--;
      }

      if (this.leftKey.isPressed()) {
         side++;
      }

      if (this.rightKey.isPressed()) {
         side--;
      }

      if (forward == 0.0 && side == 0.0) {
         return Vec3d.ZERO;
      }

      double length = Math.sqrt(forward * forward + side * side);
      forward /= length;
      side /= length;
      double radians = Math.toRadians(yaw);
      double sin = Math.sin(radians);
      double cos = Math.cos(radians);
      return new Vec3d((-sin * forward + cos * side) * speed, 0.0, (cos * forward + sin * side) * speed);
   }

   @Override
   public String getInfoString() {
      return this.phase.get() ? this.speed.get() + " bps, Phase" : this.speed.get() + " bps";
   }
}
