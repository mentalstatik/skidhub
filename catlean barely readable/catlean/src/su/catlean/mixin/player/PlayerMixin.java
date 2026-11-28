package su.catlean.mixin.player;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.player.EventPlayerTravel;
import su.catlean.event.events.player.EventPostPlayerTravel;
import su.catlean.event.events.player.PostAttackEvent;
import su.catlean.event.events.player.ReachStateEvent;
import su.catlean.event.events.player.ShouldDismountEvent;

@Mixin({Player.class})
public class PlayerMixin {
   public PlayerMixin() {
   }

   @Inject(
      method = {"blockInteractionRange"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getBlockInteractionRangeHook(CallbackInfoReturnable<Double> var1) {
      if (ReachStateEvent.INSTANCE.call()) {
         var1.setReturnValue((double)ReachStateEvent.INSTANCE.getBlockRange());
      }
   }

   @Inject(
      method = {"entityInteractionRange"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getEntityInteractionRangeHook(CallbackInfoReturnable<Double> var1) {
      if (ReachStateEvent.INSTANCE.call()) {
         var1.setReturnValue((double)ReachStateEvent.INSTANCE.getEntityRange());
      }
   }

   @Inject(
      method = {"attack"},
      at = {@At("RETURN")}
   )
   public void attackAHook(CallbackInfo var1) {
      PostAttackEvent.INSTANCE.call();
   }

   @Inject(
      method = {"travel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onTravelhookPre(Vec3 var1, CallbackInfo var2) {
      if (Minecraft.getInstance().player != null && Minecraft.getInstance().level != null && EventPlayerTravel.INSTANCE.call()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"travel"},
      at = {@At("RETURN")}
   )
   private void onTravelhookPost(Vec3 var1, CallbackInfo var2) {
      EventPostPlayerTravel.INSTANCE.call();
   }

   @Inject(
      method = {"wantsToStopRiding"},
      at = {@At("HEAD")},
      cancellable = true
   )
   protected void shouldDismountHook(CallbackInfoReturnable<Boolean> var1) {
      if (ShouldDismountEvent.INSTANCE.call()) {
         var1.setReturnValue(false);
      }
   }
}
