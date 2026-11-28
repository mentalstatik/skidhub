package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.events.game.OpenScreenEvent;
import meteordevelopment.meteorclient.events.meteor.KeyEvent;
import meteordevelopment.meteorclient.events.meteor.MouseClickEvent;
import meteordevelopment.meteorclient.events.meteor.MouseScrollEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.systems.modules.render.FreeLook;
import meteordevelopment.meteorclient.utils.misc.input.KeyAction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;

public class LarpFreecam extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Double> speed;
   private final Setting<Boolean> smooth;
   private final Setting<Boolean> continueWalking;
   private final Setting<Boolean> keepCullingOff;
   public final Vector3d pos;
   public final Vector3d prevPos;
   public float yaw;
   public float pitch;
   public float prevYaw;
   public float prevPitch;
   private Perspective perspective;
   private double currentSpeed;
   private final Vector3d velocity;
   private static final double ACCEL = 0.35;
   private static final double DRAG = 0.88;
   private boolean movingForward;
   private boolean movingBack;
   private boolean movingRight;
   private boolean movingLeft;
   private boolean movingUp;
   private boolean movingDown;
   private boolean walkForward;
   private boolean walkBack;
   private boolean walkRight;
   private boolean walkLeft;
   private boolean walkJump;
   private boolean walkSneak;
   private boolean cullingHeldOff;

   public LarpFreecam() {
      super(LarpAddon.MISC, "larp-freecam", "lets your camera move freely without actually moving");
      SettingGroup var19 = this.settings.getDefaultGroup();
      this.sgGeneral = var19;
      Setting var22 = this.sgGeneral
         .add(new Builder().name("speed").description("base speed").defaultValue(1.0).min(1.0).max(10.0).sliderRange(1.0, 10.0).onChanged(var1x -> {
            double var4x = var1x;
            this.currentSpeed = var4x;
         }).build());
      this.speed = var22;
      Setting var25 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("smooth")
               .description("dont reset velocity when not holding a key")
               .defaultValue(false)
               .build()
         );
      this.smooth = var25;
      Setting var28 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("continue-walking")
               .description("keeps holding the key(s) you were holding when going into freecam")
               .defaultValue(true)
               .build()
         );
      this.continueWalking = var28;
      Setting var31 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("keep-culling-off")
               .description("dont enable cave culling after disabling freecam")
               .defaultValue(false)
               .build()
         );
      this.keepCullingOff = var31;
      Vector3d var32 = new Vector3d();
      this.pos = var32;
      Vector3d var33 = new Vector3d();
      this.prevPos = var33;
      Vector3d var34 = new Vector3d();
      this.velocity = var34;
   }

   public void rotate(double var1, double var3) {
      float var14 = this.yaw;
      this.prevYaw = var14;
      float var16 = this.pitch;
      this.prevPitch = var16;
      float var23 = (float)(this.yaw + var1);
      this.yaw = var23;
      float var30 = (float)(this.pitch + var3);
      this.pitch = var30;
      float var33 = MathHelper.clamp(this.pitch, -90.0F, 90.0F);
      this.pitch = var33;
   }

   public double getY(float var1) {
      return MathHelper.lerp((double)var1, this.prevPos.y, this.pos.y);
   }

   public static boolean cullingDisabled() {
      if (Modules.get() == null) {
         return false;
      } else {
         LarpFreecam var6 = Modules.get().get(LarpFreecam.class);
         return var6 != null && (var6.isActive() || var6.holdingCullingOff());
      }
   }

   public double getPitch(float var1) {
      float var8 = this.prevPitch;
      float var9 = this.pitch;
      return MathHelper.lerp(var1, var8, var9);
   }

   public double getYaw(float var1) {
      float var8 = this.prevYaw;
      float var9 = this.yaw;
      return MathHelper.lerp(var1, var8, var9);
   }

   public double getX(float var1) {
      return MathHelper.lerp((double)var1, this.prevPos.x, this.pos.x);
   }

   public double getZ(float var1) {
      return MathHelper.lerp((double)var1, this.prevPos.z, this.pos.z);
   }

   @EventHandler
   private void onMouseScroll(MouseScrollEvent var1) {
      if (this.mc.currentScreen == null) {
         double var20 = this.currentSpeed + var1.value * 0.25 * this.currentSpeed;
         this.currentSpeed = var20;
         if (this.currentSpeed < 0.1) {
            this.currentSpeed = 0.1;
         }

         var1.cancel();
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.getCameraEntity() != null) {
         if (this.mc.getCameraEntity().isInsideWall()) {
            this.mc.getCameraEntity().noClip = true;
         }

         if (this.perspective != null && !this.perspective.isFirstPerson()) {
            this.mc.options.setPerspective(Perspective.FIRST_PERSON);
         }

         if (this.continueWalking.get()) {
            if (this.walkForward) {
               this.mc.options.forwardKey.setPressed(true);
            }

            if (this.walkBack) {
               this.mc.options.backKey.setPressed(true);
            }

            if (this.walkRight) {
               this.mc.options.rightKey.setPressed(true);
            }

            if (this.walkLeft) {
               this.mc.options.leftKey.setPressed(true);
            }

            if (this.walkJump) {
               this.mc.options.jumpKey.setPressed(true);
            }

            if (this.walkSneak) {
               this.mc.options.sneakKey.setPressed(true);
            }
         }

         float var238 = this.yaw;
         Vec3d var85 = Vec3d.fromPolar(0.0F, var238);
         float var241 = this.yaw + 90.0F;
         Vec3d var87 = Vec3d.fromPolar(0.0F, var241);
         double var14 = 0.0;
         double var16 = 0.0;
         double var18 = 0.0;
         double var99;
         if (this.mc.options.sprintKey.isPressed()) {
            var99 = 1.0;
         } else {
            var99 = 0.5;
         }

         boolean var22 = false;
         if (this.movingForward) {
            var14 += var85.x * var99 * this.currentSpeed;
            var18 += var85.z * var99 * this.currentSpeed;
            var22 = true;
         }

         if (this.movingBack) {
            var14 -= var85.x * var99 * this.currentSpeed;
            var18 -= var85.z * var99 * this.currentSpeed;
            var22 = true;
         }

         boolean var23 = false;
         if (this.movingRight) {
            var14 += var87.x * var99 * this.currentSpeed;
            var18 += var87.z * var99 * this.currentSpeed;
            var23 = true;
         }

         if (this.movingLeft) {
            var14 -= var87.x * var99 * this.currentSpeed;
            var18 -= var87.z * var99 * this.currentSpeed;
            var23 = true;
         }

         if (var22 && var23) {
            double var324 = Math.sqrt(2.0);
            double var24 = 1.0 / var324;
            var14 *= var24;
            var18 *= var24;
         }

         if (this.movingUp) {
            var16 += var99 * this.currentSpeed;
         }

         if (this.movingDown) {
            var16 -= var99 * this.currentSpeed;
         }

         if (!this.smooth.get()) {
            this.velocity.set(var14, var16, var18);
         } else {
            boolean var190;
            if (!this.movingForward && !this.movingBack && !this.movingRight && !this.movingLeft && !this.movingUp && !this.movingDown) {
               var190 = false;
            } else {
               var190 = true;
            }

            if (var190) {
               Vector3d var193 = this.velocity;
               double var244 = var193.x + (var14 - this.velocity.x) * 0.35;
               var193.x = var244;
               Vector3d var195 = this.velocity;
               double var248 = var195.y + (var16 - this.velocity.y) * 0.35;
               var195.y = var248;
               Vector3d var197 = this.velocity;
               double var252 = var197.z + (var18 - this.velocity.z) * 0.35;
               var197.z = var252;
            } else {
               this.velocity.mul(0.88);
               if (this.velocity.lengthSquared() < 1.0E-6) {
                  this.velocity.zero();
               }
            }

            var14 = this.velocity.x;
            var16 = this.velocity.y;
            var18 = this.velocity.z;
         }

         this.prevPos.set(this.pos);
         this.pos.set(this.pos.x + var14, this.pos.y + var16, this.pos.z + var18);
      }
   }

   @EventHandler
   private void onKey(KeyEvent var1) {
      if (!InputUtil.isKeyPressed(this.mc.getWindow(), 292)) {
         boolean var4 = true;
         boolean var75;
         if (var1.action != KeyAction.Release) {
            var75 = true;
         } else {
            var75 = false;
         }

         if (this.mc.options.forwardKey.matchesKey(var1.input)) {
            this.movingForward = var75;
            this.mc.options.forwardKey.setPressed(false);
         } else if (this.mc.options.backKey.matchesKey(var1.input)) {
            this.movingBack = var75;
            this.mc.options.backKey.setPressed(false);
         } else if (this.mc.options.rightKey.matchesKey(var1.input)) {
            this.movingRight = var75;
            this.mc.options.rightKey.setPressed(false);
         } else if (this.mc.options.leftKey.matchesKey(var1.input)) {
            this.movingLeft = var75;
            this.mc.options.leftKey.setPressed(false);
         } else if (this.mc.options.jumpKey.matchesKey(var1.input)) {
            this.movingUp = var75;
            this.mc.options.jumpKey.setPressed(false);
         } else if (this.mc.options.sneakKey.matchesKey(var1.input)) {
            this.movingDown = var75;
            this.mc.options.sneakKey.setPressed(false);
         } else {
            var4 = false;
         }

         if (var4) {
            var1.cancel();
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      if (this.mc.player == null) {
         this.toggle();
      } else {
         FreeLook var13 = Modules.get().get(FreeLook.class);
         if (var13 != null && var13.isActive()) {
            var13.toggle();
         }

         this.mc.options.getFovEffectScale().setValue(0.0);
         this.mc.options.getBobView().setValue(false);
         float var88 = this.mc.player.getYaw();
         this.yaw = var88;
         float var92 = this.mc.player.getPitch();
         this.pitch = var92;
         Perspective var96 = this.mc.options.getPerspective();
         this.perspective = var96;
         double var101 = this.speed.get();
         this.currentSpeed = var101;
         this.velocity.zero();
         Vec3d var37 = this.mc.gameRenderer.getCamera().getCameraPos();
         this.pos.set(var37.x, var37.y, var37.z);
         this.prevPos.set(var37.x, var37.y, var37.z);
         if (this.mc.options.getPerspective() == Perspective.THIRD_PERSON_FRONT) {
            float var112 = this.yaw + 180.0F;
            this.yaw = var112;
            float var115 = this.pitch * -1.0F;
            this.pitch = var115;
         }

         float var117 = this.yaw;
         this.prevYaw = var117;
         float var119 = this.pitch;
         this.prevPitch = var119;
         if (this.continueWalking.get()) {
            boolean var124 = this.mc.options.forwardKey.isPressed();
            this.walkForward = var124;
            boolean var129 = this.mc.options.backKey.isPressed();
            this.walkBack = var129;
            boolean var134 = this.mc.options.rightKey.isPressed();
            this.walkRight = var134;
            boolean var139 = this.mc.options.leftKey.isPressed();
            this.walkLeft = var139;
            boolean var144 = this.mc.options.jumpKey.isPressed();
            this.walkJump = var144;
            boolean var149 = this.mc.options.sneakKey.isPressed();
            this.walkSneak = var149;
         }

         boolean var154 = this.mc.options.forwardKey.isPressed();
         this.movingForward = var154;
         boolean var159 = this.mc.options.backKey.isPressed();
         this.movingBack = var159;
         boolean var164 = this.mc.options.rightKey.isPressed();
         this.movingRight = var164;
         boolean var169 = this.mc.options.leftKey.isPressed();
         this.movingLeft = var169;
         boolean var174 = this.mc.options.jumpKey.isPressed();
         this.movingUp = var174;
         boolean var179 = this.mc.options.sneakKey.isPressed();
         this.movingDown = var179;
         if (!this.continueWalking.get()) {
            this.releaseKeys();
         }

         if (!this.holdingCullingOff()) {
            this.mc.worldRenderer.reload();
            return;
         }
      }
   }

   @EventHandler
   private void onMouseClick(MouseClickEvent var1) {
      boolean var4 = true;
      boolean var71;
      if (var1.action != KeyAction.Release) {
         var71 = true;
      } else {
         var71 = false;
      }

      if (this.mc.options.forwardKey.matchesMouse(var1.click)) {
         this.movingForward = var71;
         this.mc.options.forwardKey.setPressed(false);
      } else if (this.mc.options.backKey.matchesMouse(var1.click)) {
         this.movingBack = var71;
         this.mc.options.backKey.setPressed(false);
      } else if (this.mc.options.rightKey.matchesMouse(var1.click)) {
         this.movingRight = var71;
         this.mc.options.rightKey.setPressed(false);
      } else if (this.mc.options.leftKey.matchesMouse(var1.click)) {
         this.movingLeft = var71;
         this.mc.options.leftKey.setPressed(false);
      } else if (this.mc.options.jumpKey.matchesMouse(var1.click)) {
         this.movingUp = var71;
         this.mc.options.jumpKey.setPressed(false);
      } else if (this.mc.options.sneakKey.matchesMouse(var1.click)) {
         this.movingDown = var71;
         this.mc.options.sneakKey.setPressed(false);
      } else {
         var4 = false;
      }

      if (var4) {
         var1.cancel();
      }
   }

   @EventHandler
   private void onOpenScreen(OpenScreenEvent var1) {
      this.releaseKeys();
      this.prevPos.set(this.pos);
      float var11 = this.yaw;
      this.prevYaw = var11;
      float var13 = this.pitch;
      this.prevPitch = var13;
   }

   @Override
   public void onDeactivate() {
      if (this.mc.player != null) {
         this.walkSneak = false;
         this.walkJump = false;
         this.walkLeft = false;
         this.walkRight = false;
         this.walkBack = false;
         this.walkForward = false;
         this.releaseKeys();
         this.prevPos.set(this.pos);
         float var26 = this.yaw;
         this.prevYaw = var26;
         float var28 = this.pitch;
         this.prevPitch = var28;
         this.cullingHeldOff = true;
      }
   }

   private boolean holdingCullingOff() {
      return this.cullingHeldOff && this.keepCullingOff.get();
   }

   private void releaseKeys() {
      this.mc.options.forwardKey.setPressed(false);
      this.mc.options.backKey.setPressed(false);
      this.mc.options.rightKey.setPressed(false);
      this.mc.options.leftKey.setPressed(false);
      this.mc.options.jumpKey.setPressed(false);
      this.mc.options.sneakKey.setPressed(false);
   }
}
