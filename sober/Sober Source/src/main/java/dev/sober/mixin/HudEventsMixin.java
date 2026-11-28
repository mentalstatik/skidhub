package dev.sober.mixin;

import dev.sober.event.impl.Render2DEvent;
import dev.sober.gui.OverlayCanvas;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class HudEventsMixin {
   @Inject(method = "render", at = @At("TAIL"), require = 0)
   private void sober$renderHudEvent(DrawContext context, RenderTickCounter counter, CallbackInfo ci) {
      Render2DEvent.dispatch(context, counter.getTickProgress(false));
      OverlayCanvas.renderProviders(context);
   }
}
