package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.util.math.Vec3d;

public class FlySpeed extends Module {
   private static final float DEFAULT_FLY_SPEED = 0.05F;
   private final Setting<Boolean> elytra;
   private final Setting<Integer> elytraSpeed;
   private final Setting<Integer> acceleration;
   private final Setting<Boolean> holdForward;
   private final Setting<Boolean> creative;
   private final Setting<Integer> creativeSpeed;
   private boolean changedFlySpeed;

   public FlySpeed() {
      super("Fly Speed", "Fly faster with an elytra and in creative mode.", Category.MOVEMENT);
      this.group("Elytra");
      this.elytra = this.add(new BoolSetting("Elytra Boost", "Pushes you forward while gliding with an elytra.", true));
      this.elytraSpeed = this.add(new IntSetting("Elytra Speed", "Top speed while gliding, in blocks per second.", 45, 15, 150)).visible(this.elytra::get);
      this.acceleration = this.add(new IntSetting("Acceleration", "How fast you reach the top speed.", 6, 1, 30)).visible(this.elytra::get);
      this.holdForward = this.add(new BoolSetting("Hold Forward", "Only boosts while you hold the forward key.", true)).visible(this.elytra::get);
      this.group("Creative");
      this.creative = this.add(new BoolSetting("Creative Flight", "Faster flying in creative and spectator mode.", true));
      this.creativeSpeed = this.add(new IntSetting("Creative Speed", "Creative flying speed in percent.", 250, 100, 1000)).visible(this.creative::get);
   }

   @Override
   public void onDisable() {
      this.restoreFlySpeed();
   }

   @Override
   public void onGameLeft() {
      this.changedFlySpeed = false;
   }

   private void restoreFlySpeed() {
      if (this.changedFlySpeed && mc.player != null) {
         mc.player.getAbilities().setFlySpeed(0.05F);
         this.changedFlySpeed = false;
      }
   }

   @Override
   public void onTick() {
      if (mc.player != null) {
         PlayerAbilities abilities = mc.player.getAbilities();
         if (this.creative.get() && abilities.allowFlying) {
            abilities.setFlySpeed(0.05F * this.creativeSpeed.get().intValue() / 100.0F);
            this.changedFlySpeed = true;
         } else {
            this.restoreFlySpeed();
         }

         if (this.elytra.get() && mc.player.isGliding()) {
            if (!this.holdForward.get() || mc.options.forwardKey.isPressed()) {
               Vec3d velocity = mc.player.getVelocity();
               double max = this.elytraSpeed.get().intValue() / 20.0;
               double speed = velocity.length();
               if (!(speed >= max)) {
                  Vec3d boosted = velocity.add(mc.player.getRotationVector().multiply(this.acceleration.get().intValue() / 100.0));
                  if (boosted.length() > max) {
                     boosted = boosted.normalize().multiply(max);
                  }

                  mc.player.setVelocity(boosted);
               }
            }
         }
      }
   }

   @Override
   public String getInfoString() {
      return mc.player != null && mc.player.isGliding() && this.elytra.get() ? this.elytraSpeed.get() + " bps" : null;
   }
}
