package su.catlean.mixin.world;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.FallFlyingEvent;
import su.catlean.event.events.player.HealthEvent;
import su.catlean.event.events.player.JumpEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.SprintEvent;
import su.catlean.event.events.render.SwingDurationEvent;

@Mixin({LivingEntity.class})
public abstract class EntityLivingMixin {
   public EntityLivingMixin() {
   }

   @Shadow
   protected abstract float getJumpPower();

   @Inject(
      method = {"travel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void travelHook(Vec3 var1, CallbackInfo var2) {
      if ((LivingEntity)this == Minecraft.getInstance().player) {
         if (PreElytraEvent.INSTANCE.call(Minecraft.getInstance().player.getDeltaMovement())) {
            Minecraft.getInstance().player.move(MoverType.SELF, PreElytraEvent.INSTANCE.getVec());
            var2.cancel();
         }
      }
   }

   @Inject(
      method = {"travel"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void travelPostHook(Vec3 var1, CallbackInfo var2) {
      if ((LivingEntity)this == Minecraft.getInstance().player) {
         if (AfterElytraEvent.INSTANCE.call(Minecraft.getInstance().player.getDeltaMovement())) {
            Minecraft.getInstance().player.move(MoverType.SELF, AfterElytraEvent.INSTANCE.getVec());
            var2.cancel();
         }
      }
   }

   @Inject(
      method = {"isFallFlying"},
      at = {@At("TAIL")},
      cancellable = true
   )
   public void isGlidingHook(CallbackInfoReturnable<Boolean> var1) {
      if ((LivingEntity)this == Minecraft.getInstance().player) {
         if (FallFlyingEvent.INSTANCE.call((Boolean)var1.getReturnValue())) {
            var1.setReturnValue(FallFlyingEvent.INSTANCE.getValue());
         }
      }
   }

   @Inject(
      method = {"jumpFromGround"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void jumpHook(CallbackInfo var1) {
      if ((LivingEntity)this == Minecraft.getInstance().player) {
         LivingEntity livingentity = (LivingEntity)this;
         if (JumpEvent.INSTANCE.call(livingentity.getYRot(), this.getJumpPower(), 0.2F)) {
            var1.cancel();
            if (JumpEvent.INSTANCE.getY() > 1.0E-5F) {
               Vec3 vec3 = livingentity.getDeltaMovement();
               livingentity.setDeltaMovement(vec3.x, Math.max((double)JumpEvent.INSTANCE.getY(), vec3.y), vec3.z);
               if (livingentity.isSprinting()) {
                  float f = JumpEvent.INSTANCE.getYaw() * (float) (Math.PI / 180.0);
                  livingentity.addDeltaMovement(new Vec3(-Math.sin(f) * JumpEvent.INSTANCE.getXz(), 0.0, Math.cos(f) * JumpEvent.INSTANCE.getXz()));
               }

               livingentity.needsSync = true;
            }
         }
      }
   }

   @ModifyVariable(
      method = {"setSprinting"},
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true
   )
   private boolean setSprintingHook(boolean var1) {
      SprintEvent.INSTANCE.setSprinting(var1);
      SprintEvent.INSTANCE.call();
      return SprintEvent.INSTANCE.getSprinting();
   }

   @Inject(
      method = {"setHealth"},
      at = {@At("HEAD")}
   )
   private void setHealth(float var1, CallbackInfo var2) {
      if (this == Minecraft.getInstance().player) {
         HealthEvent.INSTANCE.call(var1);
      }
   }

   @Inject(
      method = {"getCurrentSwingDuration"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getArmSwingAnimationEnd(CallbackInfoReturnable<Integer> var1) {
      if (SwingDurationEvent.INSTANCE.call()) {
         var1.setReturnValue(SwingDurationEvent.INSTANCE.getValue());
      }
   }
}
