package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.BlockOutlineRenderer;
import com.drdonut.modules.WorldScreenProjection;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.OutlineRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class LevelRendererMixin {

    @Inject(method = "method_22710", at = @At("HEAD"))
    private void sixsevenclient$captureMatrices(ObjectAllocator allocator, RenderTickCounter deltaTracker, boolean renderBlockOutline, Camera camera, Matrix4f positionMatrix, Matrix4f basicProjectionMatrix, Matrix4f projectionMatrix, GpuBufferSlice fogBuffer, Vector4f fogColor, boolean renderSky, CallbackInfo ci) {
        WorldScreenProjection.capture(positionMatrix, projectionMatrix, deltaTracker.getTickProgress(false));
    }

    @Inject(method = "method_62210(Lnet/minecraft/class_4597$class_4598;Lnet/minecraft/class_4587;ZLnet/minecraft/class_11658;)V", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$customBlockOutline(Immediate bufferSource, MatrixStack poseStack, boolean translucentPass, WorldRenderState levelRenderState, CallbackInfo ci) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules != null) {
            if (modules.freecam != null && modules.freecam.isActive()) {
                ci.cancel();
            } else if (modules.blockOutline.isEnabled()) {
                ci.cancel();
                OutlineRenderState state = levelRenderState.outlineRenderState;
                if (state != null && state.comp_4933() == translucentPass) {
                    BlockOutlineRenderer.render(bufferSource, poseStack, state, levelRenderState.cameraRenderState.pos, modules.blockOutline);
                }
            }
        }
    }
}
