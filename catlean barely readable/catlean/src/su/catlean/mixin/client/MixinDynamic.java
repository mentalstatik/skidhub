package su.catlean.mixin.client;

import net.minecraft.client.DeltaTracker.Timer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.client.TickFactorEvent;

@Mixin({Timer.class})
public class MixinDynamic {
   @Shadow
   private float deltaTicks;
   @Shadow
   private float deltaTickResidual;
   @Shadow
   private long lastMs;
   @Final
   @Shadow
   private float msPerTick;

   public MixinDynamic() {
   }

   @Inject(
      method = {"advanceGameTime(J)I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void beginRenderTickHook(long var1, CallbackInfoReturnable<Integer> var3) {
      if (TickFactorEvent.INSTANCE.call()) {
         this.deltaTicks = (float)(var1 - this.lastMs) / this.msPerTick * TickFactorEvent.INSTANCE.getFactor();
         this.lastMs = var1;
         this.deltaTickResidual = this.deltaTickResidual + this.deltaTicks;
         int i = (int)this.deltaTickResidual;
         this.deltaTickResidual -= i;
         var3.setReturnValue(i);
      }
   }
}
