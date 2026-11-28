package su.catlean.mixin.world;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.event.events.player.BoxContractEvent;
import su.catlean.event.events.player.EntityPushEvent;
import su.catlean.event.events.player.FixVelocityEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.interfaces.IEntity;

@Mixin({Entity.class})
public abstract class EntityMixin implements IEntity {
   @Shadow
   private Vec3 position;

   public EntityMixin() {
   }

   @Shadow
   public abstract AABB getBoundingBox();

   @Override
   public Vec3 catLean$getPosition() {
      return this.position;
   }

   @Inject(
      method = {"getPose"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void setPoseHook(CallbackInfoReturnable<Pose> var1) {
      if (this == Minecraft.getInstance().player && SetPoseEvent.INSTANCE.call()) {
         var1.cancel();
         var1.setReturnValue(SetPoseEvent.INSTANCE.getPose());
      }
   }

   @Inject(
      method = {"moveRelative"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void updateVelocityHook(float var1, Vec3 var2, CallbackInfo var3) {
      if (this == Minecraft.getInstance().player && FixVelocityEvent.INSTANCE.call(var2, var1, Minecraft.getInstance().player.getYRot())) {
         var3.cancel();
         Minecraft.getInstance().player.setDeltaMovement(Minecraft.getInstance().player.getDeltaMovement().add(FixVelocityEvent.INSTANCE.getVelocity()));
      }
   }

   @ModifyArgs(
      method = {"push"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;push(DDD)V"
      )
   )
   public void pushAwayFromHook(Args var1) {
      if ((Entity)this == Minecraft.getInstance().player && EntityPushEvent.INSTANCE.call()) {
         var1.set(0, 0.0);
         var1.set(1, 0.0);
         var1.set(2, 0.0);
      }
   }

   @Inject(
      method = {"getBoundingBox"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getBoundingBoxHook(CallbackInfoReturnable<AABB> var1) {
      if ((Entity)this == Minecraft.getInstance().player && BoxContractEvent.INSTANCE.call()) {
         var1.setReturnValue(BoxContractEvent.INSTANCE.getValue());
         var1.cancel();
      }
   }
}
