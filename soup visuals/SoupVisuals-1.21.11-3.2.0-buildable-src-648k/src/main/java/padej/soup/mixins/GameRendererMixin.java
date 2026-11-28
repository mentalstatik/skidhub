package padej.soup.mixins;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import org.joml.Matrix4f;
// Sourced by 648k.exe
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import padej.protect.ProtIgnore;
import padej.soup.base.util.render.compat.GLCompat;
import padej.soup.base.util.render.compat.GuiRenderFlusher;
import padej.soup.base.util.render.shader.ShaderHelper;
import padej.soup.implement.features.modules.other.AspectRatio;
import padej.soup.implement.features.modules.visuals.HandsShader;

@ProtIgnore
@Mixin(value = GameRenderer.class, priority = 1001)
public abstract class GameRendererMixin implements GuiRenderFlusher {
    @Shadow
    @Final
    private GuiRenderer guiRenderer;
    @Shadow
    @Final
    private FogRenderer fogRenderer;

    @Shadow
    public abstract float getFarPlaneDistance();

    @Override
    public void soup$flushExtractedGui() {
        this.guiRenderer.render(this.fogRenderer.getFogBuffer(FogType.NONE));
    }

    @Inject(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)V"))
    public void beforeRenderHand(RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!ShaderHelper.isInitialized()) {
            ShaderHelper.initShadersIfNeeded();
        }

        HandsShader hands = HandsShader.getInstance();
        if (hands != null && hands.isEnabled()) {
            if (hands.getMainShader().isSelected("Glass") && hands.getGlassHideHand().isValue()) {
                GLCompat.colorMask(false, false, false, false);
            } else if (hands.getMainShader().isSelected("Invert") && hands.getInvertHideHand().isValue()) {
                GLCompat.colorMask(false, false, false, false);
            }
        }
    }

    @Inject(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)V", shift = Shift.AFTER))
    public void afterRenderHand(RenderTickCounter tickCounter, CallbackInfo ci) {
        HandsShader hands = HandsShader.getInstance();
        if (hands != null && hands.isEnabled()) {
            if (hands.getMainShader().isSelected("Glass") && hands.getGlassHideHand().isValue()
                || hands.getMainShader().isSelected("Invert") && hands.getInvertHideHand().isValue()) {
                GLCompat.colorMask(true, true, true, true);
            }

            ShaderHelper.checkFramebuffers();
            hands.render();
        }
    }

    @Inject(method = "getBasicProjectionMatrix", at = @At("TAIL"), cancellable = true)
    public void getBasicProjectionMatrixHook(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        AspectRatio aspectRatio = AspectRatio.getInstance();
        if (aspectRatio != null && aspectRatio.isEnabled()) {
            float factor = aspectRatio.getRatio();
            cir.setReturnValue(new Matrix4f().perspective((float)(fovDegrees * (Math.PI / 180.0)), factor, 0.05F, this.getFarPlaneDistance()));
        }
    }
}

