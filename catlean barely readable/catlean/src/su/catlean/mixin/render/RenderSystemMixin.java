package su.catlean.mixin.render;

import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.FlipFrameEvent;

@Mixin(
   value = {RenderSystem.class},
   remap = false
)
public abstract class RenderSystemMixin {
   public RenderSystemMixin() {
   }

   @Inject(
      method = {"flipFrame"},
      at = {@At("TAIL")}
   )
   private static void flipFrameHook(CallbackInfo var0) {
      FlipFrameEvent.INSTANCE.call();
   }
}
