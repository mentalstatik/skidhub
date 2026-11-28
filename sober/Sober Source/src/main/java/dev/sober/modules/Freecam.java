package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Freecam extends Module {
   private static final PlayerInput SNEAKING = new PlayerInput(false, false, false, false, false, true, false);
   private final Setting<Integer> speed = this.add(
      new IntSetting("Speed", "Flying speed in blocks per second. Use the mouse wheel to change it while active.", 20, 1, 200)
   );
   private final Setting<Boolean> scrollSpeed = this.add(new BoolSetting("Scroll Speed", "Change the speed with the mouse wheel while flying.", true));
   private final Setting<Boolean> lookDirection = this.add(new BoolSetting("Fly Where You Look", "Moving forward also goes up or down with your view.", false));
   private final Setting<Integer> smoothness = this.add(new IntSetting("Smoothness", "0 stops instantly, higher values glide a little.", 0, 0, 10));
   private final Setting<Boolean> showAll = this.add(
      new BoolSetting("Show All Chunks", "Renders every loaded chunk, also behind walls, so nothing pops in while flying.", true)
   );
   private final Setting<Boolean> sneak = this.add(new BoolSetting("Sneak", "Your player sneaks while the camera flies around.", true));
   private final Setting<Boolean> hands = this.add(
      new BoolSetting("Show Hands", "Keeps your hands and what you hold, like totems, on screen while the camera flies.", true)
   );
   private Vec3d pos = Vec3d.ZERO;
   private Vec3d velocity = Vec3d.ZERO;
   private float yaw;
   private float pitch;
   private long lastFrame;
   private long enabledAt;
   private Perspective previous;
   private boolean previousCulling = true;

   public Freecam() {
      super("Freecam", "Fly the camera freely while your player stays where it is.", Category.VISUALS);
   }

   @Override
   public void onEnable() {
      if (mc.player == null) {
         this.setEnabledSilently(false);
      } else {
         this.pos = mc.player.getEyePos();
         this.velocity = Vec3d.ZERO;
         this.lastFrame = 0L;
         this.enabledAt = System.nanoTime();
         this.yaw = mc.player.getYaw();
         this.pitch = mc.player.getPitch();
         this.previous = mc.options.getPerspective();
         mc.options.setPerspective(Perspective.THIRD_PERSON_BACK);
         if (this.showAll.get()) {
            this.previousCulling = mc.chunkCullingEnabled;
            mc.chunkCullingEnabled = false;
         }

         if (mc.worldRenderer != null) {
            mc.worldRenderer.scheduleTerrainUpdate();
         }
      }
   }

   @Override
   public void onDisable() {
      if (this.previous != null) {
         mc.options.setPerspective(this.previous);
      }

      this.previous = null;
      if (this.showAll.get()) {
         mc.chunkCullingEnabled = this.previousCulling;
      }

      if (mc.worldRenderer != null) {
         mc.worldRenderer.scheduleTerrainUpdate();
      }
   }

   @Override
   public void onGameLeft() {
      this.setEnabled(false);
   }

   public Vec3d update() {
      long now = System.nanoTime();
      double dt = this.lastFrame == 0L ? 0.0 : Math.min(0.1, (now - this.lastFrame) / 1.0E9);
      this.lastFrame = now;
      Vec3d target = Vec3d.ZERO;
      if (mc.currentScreen == null) {
         double forward = axis(mc.options.forwardKey.isPressed(), mc.options.backKey.isPressed());
         double strafe = axis(mc.options.leftKey.isPressed(), mc.options.rightKey.isPressed());
         double vertical = axis(mc.options.jumpKey.isPressed(), mc.options.sneakKey.isPressed());
         double yawRad = Math.toRadians(this.yaw);
         double sin = Math.sin(yawRad);
         double cos = Math.cos(yawRad);
         Vec3d wish;
         if (this.lookDirection.get()) {
            double pitchRad = Math.toRadians(this.pitch);
            double flat = Math.cos(pitchRad);
            wish = new Vec3d(-sin * flat * forward + cos * strafe, -Math.sin(pitchRad) * forward + vertical, cos * flat * forward + sin * strafe);
         } else {
            wish = new Vec3d(-sin * forward + cos * strafe, vertical, cos * forward + sin * strafe);
         }

         if (wish.lengthSquared() > 1.0) {
            wish = wish.normalize();
         }

         double blocksPerSecond = this.speed.get().intValue();
         if (mc.options.sprintKey.isPressed()) {
            blocksPerSecond *= 2.0;
         }

         target = wish.multiply(blocksPerSecond);
      }

      if (this.smoothness.get() == 0) {
         this.velocity = target;
      } else {
         double rate = 30.0 / this.smoothness.get().intValue();
         this.velocity = this.velocity.add(target.subtract(this.velocity).multiply(1.0 - Math.exp(-rate * dt)));
         if (target.lengthSquared() == 0.0 && this.velocity.lengthSquared() < 1.0E-4) {
            this.velocity = Vec3d.ZERO;
         }
      }

      this.pos = this.pos.add(this.velocity.multiply(dt));
      return this.pos;
   }

   private static double axis(boolean positive, boolean negative) {
      return positive == negative ? 0.0 : (positive ? 1.0 : -1.0);
   }

   public void turn(double dx, double dy) {
      this.yaw += (float)dx * 0.15F;
      this.pitch = MathHelper.clamp(this.pitch + (float)dy * 0.15F, -90.0F, 90.0F);
   }

   public boolean scroll(double amount) {
      if (!this.scrollSpeed.get()) {
         return false;
      }

      int step = this.speed.get() >= 40 ? 5 : (this.speed.get() >= 10 ? 2 : 1);
      this.speed.set(this.speed.get() + (int)Math.signum(amount) * step);
      return true;
   }

   public float hint() {
      if (!this.isActive()) {
         return 0.0F;
      }

      float t = Math.min(1.0F, (float)(System.nanoTime() - this.enabledAt) / 1.0E9F / 0.2F);
      float f = 1.0F - t;
      return 1.0F - f * f * f;
   }

   public PlayerInput frozenInput() {
      return this.sneak.get() ? SNEAKING : PlayerInput.DEFAULT;
   }

   public boolean showsHands() {
      return this.isActive() && this.hands.get();
   }

   public float yaw() {
      return this.yaw;
   }

   public float pitch() {
      return this.pitch;
   }

   @Override
   public String getInfoString() {
      return this.speed.get() + " b/s";
   }
}
