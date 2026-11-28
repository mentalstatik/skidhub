package padej.soup.mixins;

import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import padej.protect.ProtIgnore;
import padej.soup.base.util.render.TotemRenderContext;
import padej.soup.implement.features.modules.hud.NoFire;
import padej.soup.implement.features.modules.hud.TotemPop;

@ProtIgnore
@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
    private static final String FLOATING_ITEM_RENDER_CALL = "Lnet/minecraft/client/render/item/ItemRenderState;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;III)V";

    @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
    private static void cancelFireOverlay(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite, CallbackInfo ci) {
        NoFire noFire = NoFire.getInstance();
        if (noFire != null && noFire.isEnabled()) {
            if (noFire.hideFire.isValue()) {
                ci.cancel();
            }
        }
    }

    @Inject(method = "renderFireOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V", ordinal = 0, shift = Shift.AFTER))
    private static void injectAfterTranslate(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite, CallbackInfo ci) {
        NoFire noFire = NoFire.getInstance();
        if (noFire != null && noFire.isEnabled()) {
            if (!noFire.hideFire.isValue()) {
                matrices.translate(0.0F, noFire.yOffset.getValue(), 0.0F);
            }
        }
    }

    @Redirect(method = "renderFireOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumer;color(FFFF)Lnet/minecraft/client/render/VertexConsumer;"))
    private static VertexConsumer redirectColor(VertexConsumer instance, float r, float g, float b, float a) {
        NoFire noFire = NoFire.getInstance();
// Sourced by 648k.exe
        if (noFire == null || !noFire.isEnabled()) {
            return instance.color(r, g, b, a);
        }

        if (noFire.hideFire.isValue()) {
            return instance.color(r, g, b, a);
        }

        float alpha = noFire.fireAlpha.getValue();
        return instance.color(r, g, b, alpha);
    }

    @Inject(method = "renderFloatingItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V", ordinal = 0, shift = Shift.AFTER))
    private void scaleFloatingItem(MatrixStack matrices, float tickDelta, OrderedRenderCommandQueue queue, CallbackInfo ci) {
        TotemPop totemPop = TotemPop.getInstance();
        if (totemPop != null && totemPop.isEnabled()) {
            float scale = totemPop.totemSize.getValue();
            matrices.scale(scale, scale, scale);
        }
    }

    @Inject(
        method = "renderFloatingItem",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/ItemRenderState;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;III)V")
    )
    private void beginFloatingItemAlpha(MatrixStack matrices, float tickDelta, OrderedRenderCommandQueue queue, CallbackInfo ci) {
        TotemPop totemPop = TotemPop.getInstance();
        float alpha = totemPop != null && totemPop.isEnabled() ? totemPop.totemAlpha.getValue() : 1.0F;
        TotemRenderContext.begin(alpha);
    }

    @Inject(
        method = "renderFloatingItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/item/ItemRenderState;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;III)V",
            shift = Shift.AFTER
        )
    )
    private void endFloatingItemAlpha(MatrixStack matrices, float tickDelta, OrderedRenderCommandQueue queue, CallbackInfo ci) {
        TotemRenderContext.end();
    }
}

