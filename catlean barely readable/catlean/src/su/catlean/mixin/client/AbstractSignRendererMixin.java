package su.catlean.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.SignTextRenderEvent;

@Mixin({AbstractSignRenderer.class})
public class AbstractSignRendererMixin {
   public AbstractSignRendererMixin() {
   }

   @Inject(
      method = {"submitSignText"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public final void renderTextHook(SignRenderState var1, PoseStack var2, SubmitNodeCollector var3, SignText var4, CallbackInfo var5) {
      if (SignTextRenderEvent.INSTANCE.call(var1.blockPos)) {
         var5.cancel();
      }
   }
}
