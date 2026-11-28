package com.drdonut.modules;

import com.drdonut.mixin.RenderPipelinesAccessor;
import com.drdonut.mixin.RenderTypeInvoker;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class FlatWorldRenderUtil {

    private static final RenderPipeline FLAT_FILL_PIPELINE;

    public static final RenderLayer FLAT_FILL_RENDER_TYPE;

    private static final RenderPipeline FLAT_LINES_PIPELINE;

    public static final RenderLayer FLAT_LINES_RENDER_TYPE;

    private FlatWorldRenderUtil() {
    }

    public static void fillQuad(Immediate immediate, MatrixStack context, Vec3d pos, double minX, double minZ, double maxX, double maxZ, double y, int color) {
        VertexConsumer vertexConsumer = immediate.getBuffer(FLAT_FILL_RENDER_TYPE);
        Entry entry = context.peek();
        float localMinX = (float) (minX - pos.x);
        float localMinZ = (float) (minZ - pos.z);
        float localMaxX = (float) (maxX - pos.x);
        float localMaxZ = (float) (maxZ - pos.z);
        float localY = (float) (y - pos.y);
        vertexConsumer.vertex(entry, localMinX, localY, localMinZ).color(color);
        vertexConsumer.vertex(entry, localMinX, localY, localMaxZ).color(color);
        vertexConsumer.vertex(entry, localMaxX, localY, localMaxZ).color(color);
        vertexConsumer.vertex(entry, localMaxX, localY, localMinZ).color(color);
    }

    public static void edge(Immediate immediate, MatrixStack context, Vec3d pos, double fromX, double fromZ, double toX, double toZ, double y, int color, float lineWidth) {
        VertexConsumer consumer = immediate.getBuffer(FLAT_LINES_RENDER_TYPE);
        Entry entry = context.peek();
        Vector3f direction = new Vector3f((float) (toX - fromX), 0.0F, (float) (toZ - fromZ)).normalize();
        consumer.vertex(entry, (float) (fromX - pos.x), (float) (y - pos.y), (float) (fromZ - pos.z)).color(color).normal(entry, direction).lineWidth(lineWidth);
        consumer.vertex(entry, (float) (toX - pos.x), (float) (y - pos.y), (float) (toZ - pos.z)).color(color).normal(entry, direction).lineWidth(lineWidth);
    }

    public static void marker(Immediate immediate, MatrixStack context, Vec3d pos, double centerX, double centerZ, double y, double radius, int color) {
        fillQuadRot(immediate, context, pos, centerX, centerZ, y, radius, color);
        int edgeColor = ArgbColorMath.withAlpha(color, 1.0F);
        edge(immediate, context, pos, centerX - radius, centerZ, centerX, centerZ - radius, y, edgeColor, 2.0F);
        edge(immediate, context, pos, centerX, centerZ - radius, centerX + radius, centerZ, y, edgeColor, 2.0F);
        edge(immediate, context, pos, centerX + radius, centerZ, centerX, centerZ + radius, y, edgeColor, 2.0F);
        edge(immediate, context, pos, centerX, centerZ + radius, centerX - radius, centerZ, y, edgeColor, 2.0F);
    }

    private static void fillQuadRot(Immediate immediate, MatrixStack context, Vec3d pos, double centerX, double centerZ, double y, double radius, int color) {
        VertexConsumer consumer = immediate.getBuffer(FLAT_FILL_RENDER_TYPE);
        Entry entry = context.peek();
        float localY = (float) (y - pos.y);
        consumer.vertex(entry, (float) (centerX - radius - pos.x), localY, (float) (centerZ - pos.z)).color(color);
        consumer.vertex(entry, (float) (centerX - pos.x), localY, (float) (centerZ - radius - pos.z)).color(color);
        consumer.vertex(entry, (float) (centerX + radius - pos.x), localY, (float) (centerZ - pos.z)).color(color);
        consumer.vertex(entry, (float) (centerX - pos.x), localY, (float) (centerZ + radius - pos.z)).color(color);
    }

    public static void flush(Immediate immediate) {
        immediate.draw(FLAT_FILL_RENDER_TYPE);
        immediate.draw(FLAT_LINES_RENDER_TYPE);
    }

    static {
        FLAT_FILL_PIPELINE = RenderPipeline.builder(new Snippet[] { RenderPipelinesAccessor.sixsevenclient$getSnippet56860() }).withLocation("sixsevenclient/pipeline/flat_fill").withCull(false).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).build();
        FLAT_FILL_RENDER_TYPE = RenderTypeInvoker.sixsevenclient$create("sixsevenclient:flat_fill", RenderSetup.builder(FLAT_FILL_PIPELINE).translucent().build());
        FLAT_LINES_PIPELINE = RenderPipeline.builder(new Snippet[] { RenderPipelinesAccessor.sixsevenclient$getSnippet56859() }).withLocation("sixsevenclient/pipeline/flat_lines").withDepthWrite(false).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).build();
        FLAT_LINES_RENDER_TYPE = RenderTypeInvoker.sixsevenclient$create("sixsevenclient:flat_lines", RenderSetup.builder(FLAT_LINES_PIPELINE).build());
    }
}
