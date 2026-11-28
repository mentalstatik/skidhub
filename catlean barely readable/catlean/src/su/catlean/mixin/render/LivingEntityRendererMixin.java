package su.catlean.mixin.render;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.event.events.render.EntityAlphaEvent;
import su.catlean.event.events.render.LookRenderEvent;

@Mixin({LivingEntityRenderer.class})
public class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
   @Unique
   private S prevState;

   public LivingEntityRendererMixin() {
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void renderHook(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      this.prevState = (S)var1;
      if (var1 instanceof AvatarRenderState avatarrenderstate
         && Minecraft.getInstance().player != null
         && Objects.equals(avatarrenderstate.id, Minecraft.getInstance().player.getId())) {
         LookRenderEvent.INSTANCE.call(var1.yRot, var1.xRot, var1.bodyRot);
         var1.yRot = LookRenderEvent.INSTANCE.getYaw();
         var1.xRot = LookRenderEvent.INSTANCE.getPitch();
         var1.bodyRot = LookRenderEvent.INSTANCE.getBodyYaw();
      }
   }

   @ModifyArgs(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"
      )
   )
   private void renderHook(Args var1) {
      if (this.prevState != null
         && this.prevState instanceof AvatarRenderState avatarrenderstate
         && Minecraft.getInstance().player != null
         && !Objects.equals(avatarrenderstate.id, Minecraft.getInstance().player.getId())
         && EntityAlphaEvent.INSTANCE.call(new Vec3(avatarrenderstate.x, avatarrenderstate.y, avatarrenderstate.z))) {
         var1.set(6, this.withAlpha(new Color(654311423), EntityAlphaEvent.INSTANCE.getAlpha()).getRGB());
      }
   }

   @Unique
   private Color withAlpha(Color var1, float var2) {
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), (int)(255.0F * var2));
   }
}
