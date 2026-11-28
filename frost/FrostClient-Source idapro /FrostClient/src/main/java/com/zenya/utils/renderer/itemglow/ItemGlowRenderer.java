package com.zenya.utils.renderer.itemglow;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.zenya.ZenyaClient;
import com.zenya.module.modules.render.ItemGlow;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.*;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

/** Shares final held commands and flushes both destinations under the active hand view/projection. */
public final class ItemGlowRenderer {
    private static final Capture[] hands = new Capture[2];
    private static Capture dropped;
    private static int droppedCount;
    private static Hand currentHand;
    private static ItemStack currentStack = ItemStack.EMPTY;
    /** A bad transient hand frame must never permanently disable held-item glow. */
    private static long retryAfterNanos;
    private static long lastFailureNanos;

    private ItemGlowRenderer() {}
    public static void beginHand(Hand hand, ItemStack stack) { currentHand = hand; currentStack = stack; }
    public static void endHand() { currentHand = null; currentStack = ItemStack.EMPTY; }
    public static void clearFrame() {
        endHand();
        for (Capture capture : hands) if (capture != null) { capture.queue.clear(); capture.pending = false; }
        if (dropped != null) { dropped.queue.clear(); dropped.pending = false; }
        droppedCount = 0;
    }

    public static OrderedRenderCommandQueue captureDroppedQueue(OrderedRenderCommandQueue original, double distanceSquared) {
        if (!ItemGlow.active() || !ItemGlow.INSTANCE.droppedItems.getValue()
                || original instanceof ItemGlowQueue || System.nanoTime() < retryAfterNanos
                || distanceSquared > Math.pow(ItemGlow.INSTANCE.droppedRange.getValue(), 2)
                || droppedCount >= (ItemGlow.INSTANCE.performanceMode.getValue() ? 24 : 96)) return original;
        try {
            if (dropped == null) dropped = new Capture(null);
            dropped.pending = true; droppedCount++;
            return dropped.shared.bind(original, dropped.queue, true);
        } catch (RuntimeException error) {
            recordFailure("Unable to initialize dropped Item Glow", error);
            return original;
        }
    }

    /** Called at the end of the world pass, while the world projection is still active. */
    public static void renderDropped() {
        if (dropped == null || !dropped.pending) return;
        MinecraftClient client = MinecraftClient.getInstance();
        GpuTextureView previousColor = RenderSystem.outputColorTextureOverride;
        GpuTextureView previousDepth = RenderSystem.outputDepthTextureOverride;
        try {
            if (!ItemGlow.active() || !ItemGlow.INSTANCE.droppedItems.getValue()) return;
            dropped.ensureSize(client.getFramebuffer().textureWidth, client.getFramebuffer().textureHeight);
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(
                    dropped.mask.getColorAttachment(), 0, dropped.mask.getDepthAttachment(), 1);
            // Copy terrain depth so hidden item geometry never contributes to the bloom mask.
            dropped.mask.copyDepthFrom(client.getFramebuffer());
            RenderSystem.outputColorTextureOverride = dropped.mask.getColorAttachmentView();
            RenderSystem.outputDepthTextureOverride = dropped.mask.getDepthAttachmentView();
            dropped.dispatcher.render(); dropped.consumers.draw(); dropped.effects.draw();
            dropped.dispatcher.endLayeredCustoms();
            RenderSystem.outputColorTextureOverride = previousColor;
            RenderSystem.outputDepthTextureOverride = previousDepth;
            ItemGlowPipeline.draw(dropped.mask, null, ItemStack.EMPTY,
                    previousColor == null ? client.getFramebuffer().getColorAttachmentView() : previousColor);
        } catch (RuntimeException error) {
            recordFailure("Dropped Item Glow frame failed; glow will retry", error);
        } finally {
            RenderSystem.outputColorTextureOverride = previousColor;
            RenderSystem.outputDepthTextureOverride = previousDepth;
            dropped.queue.clear(); dropped.pending = false; droppedCount = 0;
        }
    }

    public static OrderedRenderCommandQueue captureQueue(OrderedRenderCommandQueue original, boolean arm) {
        if (!ItemGlow.active() || currentHand == null || original instanceof ItemGlowQueue
                || System.nanoTime() < retryAfterNanos) return original;
        if (arm ? !ItemGlow.INSTANCE.captureArm() : currentStack.isEmpty()) return original;
        // A shared tint needs one mask and one blur/composite, even with two items.
        // Per-item and separate offhand colors still retain independent captures.
        boolean separate = ItemGlow.INSTANCE.usesItemColor() || ItemGlow.INSTANCE.separateOffhand.getValue();
        int index = separate && currentHand == Hand.OFF_HAND ? 1 : 0;
        if (hands[index] == null) {
            try { hands[index] = new Capture(index == 0 ? Hand.MAIN_HAND : Hand.OFF_HAND); }
            catch (RuntimeException error) {
                recordFailure("Unable to initialize Item Glow capture", error);
                return original;
            }
        }
        Capture capture = hands[index];
        capture.stack = currentStack;
        capture.pending = true;
        return capture.shared.bind(original, capture.queue);
    }

    /** Runs BEFORE renderHand pops its model-view. Never rebuild or guess first-person transforms. */
    public static void renderCaptured() {
        if (!ItemGlow.active()) { clearFrame(); return; }
        boolean pending = false;
        for (Capture capture : hands) if (capture != null && capture.pending) pending = true;
        if (!pending) return;
        MinecraftClient client = MinecraftClient.getInstance();
        GpuTextureView previousColor = RenderSystem.outputColorTextureOverride;
        GpuTextureView previousDepth = RenderSystem.outputDepthTextureOverride;
        boolean visibleRendered = false;
        try {
            // Draw visible geometry first. A glass overlay drawn before this
            // flush would be completely covered by the opaque item/arm.
            client.gameRenderer.getEntityRenderDispatcher().render();
            client.getBufferBuilders().getEntityVertexConsumers().draw();
            visibleRendered = true;
            for (Capture capture : hands) {
                if (capture == null || !capture.pending) continue;
                capture.ensureSize(client.getFramebuffer().textureWidth, client.getFramebuffer().textureHeight);
                RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(
                        capture.mask.getColorAttachment(), 0, capture.mask.getDepthAttachment(), 1);
                RenderSystem.outputColorTextureOverride = capture.mask.getColorAttachmentView();
                RenderSystem.outputDepthTextureOverride = capture.mask.getDepthAttachmentView();
                try {
                    capture.dispatcher.render();
                    capture.consumers.draw();
                    capture.effects.draw();
                    capture.dispatcher.endLayeredCustoms();
                } finally {
                    RenderSystem.outputColorTextureOverride = previousColor;
                    RenderSystem.outputDepthTextureOverride = previousDepth;
                }
                ItemGlowPipeline.draw(capture.mask, capture.hand, capture.stack,
                        previousColor == null ? client.getFramebuffer().getColorAttachmentView() : previousColor);
            }
        } catch (RuntimeException error) {
            recordFailure("Item Glow hand frame failed; vanilla item rendering was kept and glow will retry", error);
        } finally {
            RenderSystem.outputColorTextureOverride = previousColor;
            RenderSystem.outputDepthTextureOverride = previousDepth;
            try {
                if (!visibleRendered) {
                    client.gameRenderer.getEntityRenderDispatcher().render();
                    client.getBufferBuilders().getEntityVertexConsumers().draw();
                }

            } finally { clearFrame(); }
        }
    }

    private static final class Capture {
        final Hand hand;
        final OrderedRenderCommandQueueImpl queue = new OrderedRenderCommandQueueImpl();
        final ItemGlowQueue shared = new ItemGlowQueue();
        final BufferAllocator allocator = new BufferAllocator(256 * 1024);
        final BufferAllocator effectsAllocator = new BufferAllocator(32 * 1024);
        final VertexConsumerProvider.Immediate consumers = VertexConsumerProvider.immediate(allocator);
        final VertexConsumerProvider.Immediate effects = VertexConsumerProvider.immediate(effectsAllocator);
        final RenderDispatcher dispatcher;
        SimpleFramebuffer mask;
        boolean pending;
        ItemStack stack = ItemStack.EMPTY;
        Capture(Hand hand) {
            this.hand = hand;
            var client = MinecraftClient.getInstance();
            dispatcher = new RenderDispatcher(queue, client.getBlockRenderManager(), consumers,
                    client.getAtlasManager(), client.getBufferBuilders().getOutlineVertexConsumers(), effects, client.textRenderer);
        }
        void ensureSize(int width, int height) {
            if (mask == null) mask = new SimpleFramebuffer("Frost item mask " + hand, width, height, true);
            else if (mask.textureWidth != width || mask.textureHeight != height) mask.resize(width, height);
        }
        void close() {
            queue.clear(); dispatcher.close(); allocator.close(); effectsAllocator.close();
            if (mask != null) mask.delete();
        }
    }
    public static void shutdown() {
        clearFrame();
        for (int i = 0; i < hands.length; i++) { if (hands[i] != null) hands[i].close(); hands[i] = null; }
        if (dropped != null) dropped.close(); dropped = null;
        ItemGlowPipeline.shutdown(); retryAfterNanos = 0L; lastFailureNanos = 0L;
    }

    private static void recordFailure(String message, RuntimeException error) {
        long now = System.nanoTime();
        retryAfterNanos = now + 1_000_000_000L;
        if (now - lastFailureNanos > 5_000_000_000L) {
            lastFailureNanos = now;
            ZenyaClient.LOGGER.error(message, error);
        }
    }
}
