package com.zenya.utils.renderer.itemglow;

import net.minecraft.block.BlockState;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.MovingBlockRenderState;
import net.minecraft.client.render.command.*;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.*;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.text.*;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import java.util.List;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

/** Shares the final submitted pose/model with both queues. No second model evaluation or animation. */
public final class ItemGlowQueue implements OrderedRenderCommandQueue {
    private RenderCommandQueue visible;
    private RenderCommandQueue mask;
    private boolean itemsOnly;
    private final Int2ObjectOpenHashMap<ItemGlowQueue> layers = new Int2ObjectOpenHashMap<>();

    public ItemGlowQueue bind(RenderCommandQueue visible, RenderCommandQueue mask) {
        return bind(visible, mask, false);
    }

    public ItemGlowQueue bind(RenderCommandQueue visible, RenderCommandQueue mask, boolean itemsOnly) {
        this.visible = visible; this.mask = mask; this.itemsOnly = itemsOnly;
        return this;
    }

    @Override public RenderCommandQueue getBatchingQueue(int layer) {
        ItemGlowQueue child = layers.get(layer);
        if (child == null) { child = new ItemGlowQueue(); layers.put(layer, child); }
        return child.bind(((OrderedRenderCommandQueue)visible).getBatchingQueue(layer),
                ((OrderedRenderCommandQueue)mask).getBatchingQueue(layer), itemsOnly);
    }

    @Override public void submitShadowPieces(MatrixStack m, float opacity, List<EntityRenderState.ShadowPiece> pieces) {
        visible.submitShadowPieces(m, opacity, pieces);
        if (!itemsOnly) mask.submitShadowPieces(m, opacity, pieces);
    }

    @Override public void submitLabel(MatrixStack m, Vec3d offset, int y, Text text, boolean notSneaking, int light, double distance, CameraRenderState camera) {
        visible.submitLabel(m, offset, y, text, notSneaking, light, distance, camera);
        if (!itemsOnly) mask.submitLabel(m, offset, y, text, notSneaking, light, distance, camera);
    }

    @Override public void submitText(MatrixStack m, float x, float y, OrderedText text, boolean shadow, TextRenderer.TextLayerType type, int light, int color, int background, int outline) {
        visible.submitText(m, x, y, text, shadow, type, light, color, background, outline);
        if (!itemsOnly) mask.submitText(m, x, y, text, shadow, type, light, color, background, outline);
    }

    @Override public void submitFire(MatrixStack m, EntityRenderState state, Quaternionf rotation) {
        visible.submitFire(m, state, rotation);
        if (!itemsOnly) mask.submitFire(m, state, rotation);
    }

    @Override public void submitLeash(MatrixStack m, EntityRenderState.LeashData data) {
        visible.submitLeash(m, data);
        if (!itemsOnly) mask.submitLeash(m, data);
    }

    @Override public <S> void submitModel(Model<? super S> model, S state, MatrixStack m, RenderLayer layer, int light, int overlay, int color, Sprite sprite, int outline, ModelCommandRenderer.CrumblingOverlayCommand crumbling) {
        visible.submitModel(model, state, m, layer, light, overlay, color, sprite, outline, crumbling);
        mask.submitModel(model, state, m, layer, light, overlay, color, sprite, outline, crumbling);
    }

    @Override public void submitModelPart(ModelPart part, MatrixStack m, RenderLayer layer, int light, int overlay, Sprite sprite, boolean sheeted, boolean glint, int color, ModelCommandRenderer.CrumblingOverlayCommand crumbling, int outline) {
        visible.submitModelPart(part, m, layer, light, overlay, sprite, sheeted, glint, color, crumbling, outline);
        mask.submitModelPart(part, m, layer, light, overlay, sprite, sheeted, glint, color, crumbling, outline);
    }

    @Override public void submitBlock(MatrixStack m, BlockState state, int light, int overlay, int outline) {
        visible.submitBlock(m, state, light, overlay, outline);
        mask.submitBlock(m, state, light, overlay, outline);
    }

    @Override public void submitMovingBlock(MatrixStack m, MovingBlockRenderState state) {
        visible.submitMovingBlock(m, state);
        mask.submitMovingBlock(m, state);
    }

    @Override public void submitBlockStateModel(MatrixStack m, RenderLayer layer, BlockStateModel model, float r, float g, float b, int light, int overlay, int outline) {
        visible.submitBlockStateModel(m, layer, model, r, g, b, light, overlay, outline);
        mask.submitBlockStateModel(m, layer, model, r, g, b, light, overlay, outline);
    }

    @Override public void submitItem(MatrixStack m, ItemDisplayContext context, int light, int overlay, int outline, int[] tints, List<BakedQuad> quads, RenderLayer layer, ItemRenderState.Glint glint) {
        visible.submitItem(m, context, light, overlay, outline, tints, quads, layer, glint);
        mask.submitItem(m, context, light, overlay, outline, tints, quads, layer, glint);
    }

    @Override public void submitCustom(MatrixStack m, RenderLayer layer, OrderedRenderCommandQueue.Custom custom) {
        visible.submitCustom(m, layer, custom);
        mask.submitCustom(m, layer, custom);
    }

    @Override public void submitCustom(OrderedRenderCommandQueue.LayeredCustom custom) {
        visible.submitCustom(custom);
        mask.submitCustom(custom);
    }

    @Override public void submitBlock(MatrixStack m, BlockState state, int light, int overlay, int outline, net.minecraft.world.BlockRenderView world, net.minecraft.util.math.BlockPos pos) {
        visible.submitBlock(m, state, light, overlay, outline, world, pos);
        mask.submitBlock(m, state, light, overlay, outline, world, pos);
    }

    @Override public void submitBlockStateModel(MatrixStack m, java.util.function.Function<net.minecraft.client.render.BlockRenderLayer, RenderLayer> layers, BlockStateModel model, float r, float g, float b, int light, int overlay, int outline, net.minecraft.world.BlockRenderView world, net.minecraft.util.math.BlockPos pos, BlockState state) {
        visible.submitBlockStateModel(m, layers, model, r, g, b, light, overlay, outline, world, pos, state);
        mask.submitBlockStateModel(m, layers, model, r, g, b, light, overlay, outline, world, pos, state);
    }
}
