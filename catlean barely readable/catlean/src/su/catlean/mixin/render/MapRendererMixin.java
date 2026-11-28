package su.catlean.mixin.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.MapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.MapRenderEvent;

@Mixin({MapRenderer.class})
public class MapRendererMixin {
   public MapRendererMixin() {
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void drawHook(MapRenderState var1, PoseStack var2, SubmitNodeCollector var3, boolean var4, int var5, CallbackInfo var6) {
      if (var4 && MapRenderEvent.INSTANCE.call()) {
         var6.cancel();
      }
   }
}
