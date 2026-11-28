package su.catlean.mixin.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.render.RenderEntityEvent;
import su.catlean.event.events.render.RenderFireOnEntityEvent;

@Mixin({EntityRenderDispatcher.class})
public class EntityRenderDispatcherMixin {
   public EntityRenderDispatcherMixin() {
   }

   @Inject(
      method = {"submit"},
      at = {@At("HEAD")}
   )
   private <S extends EntityRenderState> void onRenderHead(
      S var1, CameraRenderState var2, double var3, double var5, double var7, PoseStack var9, SubmitNodeCollector var10, CallbackInfo var11
   ) {
      if (RenderFireOnEntityEvent.INSTANCE.call()) {
         var1.displayFireAnimation = false;
      }
   }

   @Inject(
      method = {"shouldRender"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public <E extends Entity, S extends EntityRenderState> void onRenderEntity(
      E var1, Frustum var2, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9
   ) {
      if (RenderEntityEvent.INSTANCE.call(var1)) {
         var9.setReturnValue(false);
      }
   }
}
