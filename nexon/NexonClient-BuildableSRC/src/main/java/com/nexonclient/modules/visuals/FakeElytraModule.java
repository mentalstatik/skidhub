package com.nexonclient.modules.visuals;

import com.nexonclient.modules.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class FakeElytraModule extends Module {
   private static final long DOUBLE_TAP_MS = 350L;
   private static final float FOLDED_X = (float) (Math.PI / 12);
   private static final float FOLDED_Z = (float) (-Math.PI / 12);
   private static final float GLIDE_X = (float) (Math.PI / 9);
   private static final float GLIDE_Z = (float) (-Math.PI / 2);
   private static final float CROUCH_X = (float) (Math.PI * 2.0 / 9.0);
   private static final float CROUCH_Z = (float) (-Math.PI / 4);
   private static final float CROUCH_Y = 0.08726646F;
   private static final float EASE = 0.3F;
   private static final int BOOST_TICKS = 30;
   private static final ItemStack ELYTRA = new ItemStack(Items.ELYTRA);
   private static FakeElytraModule instance;
   private boolean gliding;
   private boolean wasJumpDown;
   private long lastJumpPress;
   private int fallFlyingTicks;
   private float rotX = (float) (Math.PI / 12);
   private float rotY;
   private float rotZ = (float) (-Math.PI / 12);
   private float rotXOld = (float) (Math.PI / 12);
   private float rotYOld;
   private float rotZOld = (float) (-Math.PI / 12);
   private Vec3d anchor;
   private float anchorYaw;
   private float anchorPitch;
   private int boost;

   public FakeElytraModule() {
      super(
         "Fake Elytra",
         "VISUALS",
         "Shows an elytra on your chest; double-tap jump in the air to glide. Only you see it, and you go back where you started when it's off."
      );
      instance = this;
   }

   public static FakeElytraModule active() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public static boolean appliesTo(PlayerLikeEntity avatar) {
      return active() != null && avatar == MinecraftClient.getInstance().player;
   }

   public boolean isGliding() {
      return this.gliding;
   }

   public boolean frozen() {
      return this.isEnabled() && this.anchor != null;
   }

   public float fallFlyingTicks(float partialTick) {
      return this.fallFlyingTicks + partialTick;
   }

   public float rotX(float partialTick) {
      return MathHelper.lerp(partialTick, this.rotXOld, this.rotX);
   }

   public float rotY(float partialTick) {
      return MathHelper.lerp(partialTick, this.rotYOld, this.rotY);
   }

   public float rotZ(float partialTick) {
      return MathHelper.lerp(partialTick, this.rotZOld, this.rotZ);
   }

   public ItemStack chestOverride() {
      return ELYTRA;
   }

   @Override
   protected void onEnable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         this.anchor = mc.player.getEntityPos();
         this.anchorYaw = mc.player.getYaw();
         this.anchorPitch = mc.player.getPitch();
      }

      this.gliding = false;
      this.wasJumpDown = false;
      this.fallFlyingTicks = 0;
      this.boost = 0;
   }

   @Override
   protected void onDisable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && this.anchor != null) {
         mc.player.refreshPositionAndAngles(this.anchor.x, this.anchor.y, this.anchor.z, this.anchorYaw, this.anchorPitch);
         mc.player.setVelocity(Vec3d.ZERO);
         mc.player.onLanding();
      }

      this.anchor = null;
      this.gliding = false;
      this.wasJumpDown = false;
      this.fallFlyingTicks = 0;
      this.boost = 0;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      PlayerEntity player = mc.player;
      if (player != null && mc.options != null) {
         boolean jumpDown = mc.options.jumpKey.isPressed();
         if (jumpDown && !this.wasJumpDown) {
            long now = System.currentTimeMillis();
            boolean realElytra = player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
            if (this.gliding) {
               this.gliding = false;
               this.fallFlyingTicks = 0;
            } else if (!realElytra && !player.isOnGround() && now - this.lastJumpPress <= 350L) {
               this.gliding = true;
               this.fallFlyingTicks = 0;
            }

            this.lastJumpPress = now;
         }

         this.wasJumpDown = jumpDown;
         if (this.gliding && this.boost > 0) {
            this.boost--;
            Vec3d look = player.getRotationVector();
            Vec3d d = player.getVelocity();
            player.setVelocity(
               d.x + look.x * 0.1 + (look.x * 1.5 - d.x) * 0.5,
               d.y + look.y * 0.1 + (look.y * 1.5 - d.y) * 0.5,
               d.z + look.z * 0.1 + (look.z * 1.5 - d.z) * 0.5
            );
         }

         if (this.gliding) {
            this.fallFlyingTicks++;
            if (player.isOnGround() || player.isTouchingWater()) {
               this.gliding = false;
               this.fallFlyingTicks = 0;
               this.boost = 0;
            }
         }

         this.tickWings(player);
      }
   }

   private void tickWings(PlayerEntity player) {
      this.rotXOld = this.rotX;
      this.rotYOld = this.rotY;
      this.rotZOld = this.rotZ;
      float targetX;
      float targetY;
      float targetZ;
      if (this.gliding) {
         float steepness = 1.0F;
         Vec3d delta = player.getVelocity();
         if (delta.y < 0.0) {
            Vec3d dir = delta.normalize();
            steepness = 1.0F - (float)Math.pow(-dir.y, 1.5);
         }

         targetX = MathHelper.lerp(steepness, (float) (Math.PI / 12), (float) (Math.PI / 9));
         targetZ = MathHelper.lerp(steepness, (float) (-Math.PI / 12), (float) (-Math.PI / 2));
         targetY = 0.0F;
      } else if (player.isInSneakingPose()) {
         targetX = (float) (Math.PI * 2.0 / 9.0);
         targetY = 0.08726646F;
         targetZ = (float) (-Math.PI / 4);
      } else {
         targetX = (float) (Math.PI / 12);
         targetY = 0.0F;
         targetZ = (float) (-Math.PI / 12);
      }

      this.rotX = this.rotX + (targetX - this.rotX) * 0.3F;
      this.rotY = this.rotY + (targetY - this.rotY) * 0.3F;
      this.rotZ = this.rotZ + (targetZ - this.rotZ) * 0.3F;
   }

   public void fakeBoost(PlayerEntity player) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null) {
         this.boost = 30;
         player.playSound(SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH, 3.0F, 1.0F);
         double vy = player.getVelocity().y;

         for (int i = 0; i < 12; i++) {
            mc.world
               .addParticleClient(
                  ParticleTypes.FIREWORK,
                  player.getX(),
                  player.getY() + player.getHeight() * 0.5,
                  player.getZ(),
                  mc.world.random.nextGaussian() * 0.08,
                  -vy * 0.5 + mc.world.random.nextGaussian() * 0.02,
                  mc.world.random.nextGaussian() * 0.08
               );
         }
      }
   }
}
