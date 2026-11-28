package padej.soup.mixins;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import padej.protect.ProtIgnore;
import padej.soup.base.util.math.ProjectionUtil;
import padej.soup.core.Main;
import padej.soup.implement.features.modules.visuals.BlockHighLight;

@ProtIgnore
@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private boolean soup$disableVanillaBlockOutline(boolean renderBlockOutline) {
        BlockHighLight blockHighLight = BlockHighLight.getInstance();
        return blockHighLight != null && blockHighLight.isState() ? false : renderBlockOutline;
    }
// Sourced by 648k.exe

    @Inject(method = "render", at = @At("HEAD"))
    private void soup$onRenderHead(
        ObjectAllocator allocator,
        RenderTickCounter tickCounter,
        boolean renderBlockOutline,
        Camera camera,
        Matrix4f positionMatrix,
        Matrix4f projectionMatrix,
        Matrix4f frustumMatrix,
        GpuBufferSlice fogBuffer,
        Vector4f fogColor,
        boolean renderEntityOutlines,
        CallbackInfo ci
    ) {
        Frustum frustum = new Frustum(positionMatrix, frustumMatrix);
        frustum.setPosition(camera.getCameraPos().x, camera.getCameraPos().y, camera.getCameraPos().z);
        ProjectionUtil.setCurrentFrustum(frustum);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void soup$onRenderReturn(
        ObjectAllocator allocator,
        RenderTickCounter tickCounter,
        boolean renderBlockOutline,
        Camera camera,
        Matrix4f positionMatrix,
        Matrix4f projectionMatrix,
        Matrix4f frustumMatrix,
        GpuBufferSlice fogBuffer,
        Vector4f fogColor,
        boolean renderEntityOutlines,
        CallbackInfo ci
    ) {
        Main.dispatchWorldRender(camera, positionMatrix, projectionMatrix, tickCounter);
    }
}

