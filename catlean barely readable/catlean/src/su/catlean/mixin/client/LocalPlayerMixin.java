package su.catlean.mixin.client;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.network.SlowDownEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PostPlayerUpdateEvent;
import su.catlean.event.events.player.PostSyncEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.player.PushOutOfBlocksEvent;
import su.catlean.event.events.player.ShouldStopSprintingEvent;
import su.catlean.event.events.player.UsingItemEvent;

@Mixin(
   value = {LocalPlayer.class},
   priority = 800
)
public abstract class LocalPlayerMixin extends AbstractClientPlayer {
   public LocalPlayerMixin(ClientLevel var1, GameProfile var2) {
      super(var1, var2);
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void tickHook(CallbackInfo var1) {
      if (PlayerUpdateEvent.INSTANCE.call()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V",
         shift = Shift.AFTER
      )}
   )
   public void postTickHook(CallbackInfo var1) {
      PostPlayerUpdateEvent.INSTANCE.call();
   }

   @Inject(
      method = {"sendPosition"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sendMovementPacketsHook(CallbackInfo var1) {
      if (PreSyncEvent.INSTANCE.call()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"sendPosition"},
      at = {@At("RETURN")}
   )
   private void sendMovementPacketsPostHook(CallbackInfo var1) {
      PostSyncEvent.INSTANCE.call();
   }

   @Inject(
      method = {"move"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V"
      )},
      cancellable = true
   )
   public void onMoveHook(MoverType var1, @NotNull Vec3 var2, CallbackInfo var3) {
      if (MoveEvent.INSTANCE.call(var2.x, var2.y, var2.z)) {
         double d0 = this.getX();
         double d1 = this.getZ();
         super.move(var1, new Vec3(MoveEvent.INSTANCE.getX(), MoveEvent.INSTANCE.getY(), MoveEvent.INSTANCE.getZ()));
         this.moveDist = this.moveDist + Mth.length((float)(this.getX() - d0), (float)(this.getZ() - d1)) * 0.6F;
         var3.cancel();
      }
   }

   @Inject(
      method = {"isMovingSlowly"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void shouldSlowDownHook(CallbackInfoReturnable<Boolean> var1) {
      if (SlowDownEvent.INSTANCE.call()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"isUsingItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void isUsingItemHook(CallbackInfoReturnable<Boolean> var1) {
      if (UsingItemEvent.INSTANCE.call()) {
         var1.setReturnValue(true);
      }
   }

   @Inject(
      method = {"moveTowardsClosestSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onPushOutOfBlocksHook(double var1, double var3, CallbackInfo var5) {
      if (PushOutOfBlocksEvent.INSTANCE.call()) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"shouldStopRunSprinting"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void shouldStopSprintingHook(CallbackInfoReturnable<Boolean> var1) {
      if (ShouldStopSprintingEvent.INSTANCE.call()) {
         var1.setReturnValue(false);
      }
   }
}
