package su.catlean.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.main.GameConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.client.CloseEvent;
import su.catlean.event.events.client.InitEvent;
import su.catlean.event.events.client.PostTickEvent;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.network.DisconnectEvent;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.player.AttackEvent;
import su.catlean.event.events.player.ItemUseEvent;
import su.catlean.event.events.player.UpdateCrosshairTarget;
import su.catlean.event.events.render.FlipFrameEvent;

@Mixin({Minecraft.class})
public class MinecraftMixin {
   public MinecraftMixin() {
   }

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   void postWindowInit(GameConfig var1, CallbackInfo var2) {
      InitEvent.INSTANCE.call();
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   void preTickHook(CallbackInfo var1) {
      TickEvent.INSTANCE.call();
   }

   @Inject(
      method = {"tick"},
      at = {@At("RETURN")}
   )
   void postTickHook(CallbackInfo var1) {
      PostTickEvent.INSTANCE.call();
   }

   @Inject(
      method = {"renderFrame"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;endFrame()V",
         shift = Shift.AFTER
      )}
   )
   private void afterRenderFrame(boolean var1, CallbackInfo var2) {
      FlipFrameEvent.INSTANCE.call();
   }

   @Inject(
      method = {"startAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void doAttackHook(CallbackInfoReturnable<Boolean> var1) {
      if (AttackEvent.INSTANCE.call()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void closeHook(CallbackInfo var1) {
      if (CloseEvent.INSTANCE.call()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"disconnect(Lnet/minecraft/client/gui/screens/Screen;ZZ)V"},
      at = {@At("HEAD")}
   )
   public void disconnect(Screen var1, boolean var2, boolean var3, CallbackInfo var4) {
      DisconnectEvent.INSTANCE.call();
   }

   @Inject(
      method = {"runTick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;runAllTasks()V",
         shift = Shift.AFTER
      )}
   )
   private void render(boolean var1, CallbackInfo var2, @Local int var3) {
      PostTasksProcessEvent.INSTANCE.call();
   }

   @Inject(
      method = {"startUseItem"},
      at = {@At("HEAD")}
   )
   private void doItemUse(CallbackInfo var1) {
      ItemUseEvent.INSTANCE.call();
   }

   @Inject(
      method = {"pick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;"
      )},
      cancellable = true
   )
   private void onUpdateTargetedEntity(float var1, CallbackInfo var2) {
      if (UpdateCrosshairTarget.INSTANCE.call()) {
         var2.cancel();
      }
   }
}
