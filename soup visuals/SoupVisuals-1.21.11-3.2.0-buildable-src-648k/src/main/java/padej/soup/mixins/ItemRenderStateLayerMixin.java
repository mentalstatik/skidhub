package padej.soup.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.math.ColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import padej.protect.ProtIgnore;
import padej.soup.base.util.render.TotemRenderContext;

@ProtIgnore
@Mixin(LayerRenderState.class)
public abstract class ItemRenderStateLayerMixin {
    @WrapOperation(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitItem(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/render/RenderLayer;Lnet/minecraft/client/render/item/ItemRenderState$Glint;)V"
        )
    )
    private void soup$applyFloatingTotemAlpha(
        OrderedRenderCommandQueue queue,
        MatrixStack matrices,
        ItemDisplayContext displayContext,
        int light,
        int overlay,
        int outlineColor,
        int[] tints,
        List<BakedQuad> quads,
        RenderLayer renderLayer,
        Glint glint,
        Operation<Void> original
    ) {
        float alpha = TotemRenderContext.getAlpha();
        if (alpha >= 0.999F) {
            original.call(new Object[]{queue, matrices, displayContext, light, overlay, outlineColor, tints, quads, renderLayer, glint});
        } else {
            int alphaByte = Math.round(alpha * 255.0F);
            int untintedIndex = tints.length;
            int[] adjustedTints = Arrays.copyOf(tints, tints.length + 1);

            for (int i = 0; i < tints.length; i++) {
                int originalTint = tints[i];
                int originalAlpha = ColorHelper.getAlpha(originalTint);
                int multipliedAlpha = Math.round(originalAlpha * alpha);
                adjustedTints[i] = originalTint & 16777215 | multipliedAlpha << 24;
            }

            adjustedTints[untintedIndex] = alphaByte << 24 | 16777215;
            List<BakedQuad> adjustedQuads = new ArrayList<>(quads.size());

            for (BakedQuad quad : quads) {
                if (quad.hasTint()) {
                    adjustedQuads.add(quad);
                } else {
                    adjustedQuads.add(
                        new BakedQuad(
                            quad.position0(),
                            quad.position1(),
                            quad.position2(),
                            quad.position3(),
                            quad.packedUV0(),
                            quad.packedUV1(),
                            quad.packedUV2(),
                            quad.packedUV3(),
                            untintedIndex,
                            quad.face(),
                            quad.sprite(),
                            quad.shade(),
                            quad.lightEmission()
                        )
                    );
// Sourced by 648k.exe
                }
            }

            original.call(new Object[]{queue, matrices, displayContext, light, overlay, outlineColor, adjustedTints, adjustedQuads, renderLayer, glint});
        }
    }
}

