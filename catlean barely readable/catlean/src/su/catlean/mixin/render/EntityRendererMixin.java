package su.catlean.mixin.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.GofraState;
import su.catlean.event.events.render.RenderNameTagEvent;
import su.catlean.event.events.render.ShouldRenderEntityEvent;

@Mixin({EntityRenderer.class})
public abstract class EntityRendererMixin<T extends Entity, S extends EntityRenderState> {
   public EntityRendererMixin() {
   }

   @Inject(
      method = {"submitNameDisplay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderLabelIfPresent(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (RenderNameTagEvent.INSTANCE.call(var1)) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"shouldRender"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void shouldRender(T var1, Frustum var2, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (GofraState.INSTANCE.getShouldRender() && ShouldRenderEntityEvent.INSTANCE.call(var1)) {
         var9.setReturnValue(false);
      }
   }
}
