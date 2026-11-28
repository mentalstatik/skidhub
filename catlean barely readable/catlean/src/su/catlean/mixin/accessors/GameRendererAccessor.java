package su.catlean.mixin.accessors;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({GameRenderer.class})
public interface GameRendererAccessor {
   @Invoker("bobHurt")
   void itiltViewWhenHurt(CameraRenderState var1, PoseStack var2);

   @Invoker("bobView")
   void ibobView(CameraRenderState var1, PoseStack var2);

   @Accessor("gameRenderState")
   GameRenderState catlean$getGameRenderState();

   @Accessor("hudProjection")
   Projection catlean$getHudProjection();

   @Accessor("hud3dProjectionMatrixBuffer")
   ProjectionMatrixBuffer catlean$getHud3dProjectionMatrixBuffer();
}
