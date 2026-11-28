package com.zenya.utils.renderer.itemglow;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.*;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.*;
import com.mojang.blaze3d.textures.*;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.zenya.module.modules.render.ItemGlow;
import net.minecraft.client.gl.*;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryStack;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.OptionalInt;

public final class ItemGlowPipeline {
    private static RenderPipeline blur, composite, average;
    private static final GpuBuffer[] uniforms = new GpuBuffer[32];
    private static int cursor;
    private static final long ANIMATION_START = System.nanoTime();
    private static SimpleFramebuffer ping, pong;
    private static final SimpleFramebuffer[] averages = new SimpleFramebuffer[2];
    private static final ItemStack[] averageStacks = {ItemStack.EMPTY, ItemStack.EMPTY};
    private static final long[] averageTimes = new long[2];
    private ItemGlowPipeline() {}

    private static RenderPipeline pipeline(String shader, boolean blend) {
        var builder = RenderPipeline.builder().withLocation(Identifier.of("zenya", shader))
                .withVertexShader(Identifier.of("zenya", "item_glow_vertex"))
                .withFragmentShader(Identifier.of("zenya", shader))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("GlowData", UniformType.UNIFORM_BUFFER)
                .withSampler("Sampler0").withSampler("Sampler1").withSampler("Sampler2")
                .withSampler("Sampler3")
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false);
        if (blend) builder.withBlend(BlendFunction.TRANSLUCENT); else builder.withoutBlend();
        RenderPipeline result = builder.build();
        if (!RenderSystem.getDevice().precompilePipeline(result).isValid())
            throw new IllegalStateException("Item Glow shader failed: " + shader + " " + RenderSystem.getDevice().getLastDebugMessages());
        return result;
    }
    private static void init() {
        if (composite != null) return;
        composite = pipeline("item_glow_composite", true);
    }
    private static SimpleFramebuffer sized(SimpleFramebuffer target, String name, int width, int height) {
        if (target == null) return new SimpleFramebuffer(name, width, height, false);
        if (target.textureWidth != width || target.textureHeight != height) target.resize(width, height);
        return target;
    }

    public static void draw(Framebuffer mask, Hand hand, ItemStack stack, GpuTextureView output) {
        init();
        ItemGlow module = ItemGlow.INSTANCE;
        int width = mask.textureWidth, height = mask.textureHeight, scale = module.blurScale();
        int handIndex = hand == Hand.MAIN_HAND ? 0 : 1;
        GpuTextureView source = mask.getColorAttachmentView();
        GpuTextureView averageView = source;
        var encoder = RenderSystem.getDevice().createCommandEncoder();
        Color color = module.colorFor(hand, stack);
        if (module.usesItemColor() && hand != null) {
            if (average == null) average = pipeline("item_glow_average", false);
            averages[handIndex] = sized(averages[handIndex], "Item Glow average " + hand, 1, 1);
            averageView = averages[handIndex].getColorAttachmentView();
            if (!ItemStack.areItemsAndComponentsEqual(stack, averageStacks[handIndex])
                    || System.nanoTime() - averageTimes[handIndex] > 1_000_000_000L) {
                pass(encoder, average, averageView, source, source, source, source,
                    uniform(encoder, module, color, width, height, 0, 0), true);
                averageStacks[handIndex] = stack.copy(); averageTimes[handIndex] = System.nanoTime();
            }
        }
        GpuTextureView blurSource = source;
        {
            if (blur == null) blur = pipeline("item_glow_blur", false);
            ping = sized(ping, "Item Glow horizontal", Math.max(1, width / scale), Math.max(1, height / scale));
            pong = sized(pong, "Item Glow vertical", ping.textureWidth, ping.textureHeight);
            int passes = module.passes();
            // Keep total variance stable when changing pass count or blur resolution.
            float radius = module.glowRadius() / (float)Math.sqrt(passes);
            for (int i = 0; i < passes; i++) {
                pass(encoder, blur, ping.getColorAttachmentView(), blurSource, source, source, source,
                        uniform(encoder, module, color, width, height, radius / width, 0), true);
                pass(encoder, blur, pong.getColorAttachmentView(), ping.getColorAttachmentView(), source, source, source,
                        uniform(encoder, module, color, width, height, 0, radius / height), true);
                blurSource = pong.getColorAttachmentView();
            }
        }
        pass(encoder, composite, output, source, source, blurSource, averageView,
                uniform(encoder, module, color, width, height, 0, 0, hand == null), false);
    }

    private static GpuBuffer uniform(CommandEncoder encoder, ItemGlow m, Color color, int width, int height, float dx, float dy) {
        return uniform(encoder, m, color, width, height, dx, dy, false);
    }
    private static GpuBuffer uniform(CommandEncoder encoder, ItemGlow m, Color color, int width, int height, float dx, float dy, boolean dropped) {
        int index = cursor++ & 31;
        if (uniforms[index] == null) uniforms[index] = RenderSystem.getDevice().createBuffer(
                () -> "Item Glow uniforms " + index, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 144);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            ByteBuffer data = stack.malloc(144);
            data.putFloat(1f / width).putFloat(1f / height).putFloat(m.glowRadius()).putFloat(1);
            data.putFloat(.5f).putFloat(0).putFloat(m.glowStrength()).putFloat(.7f);
            data.putFloat(color.getRed()/255f).putFloat(color.getGreen()/255f).putFloat(color.getBlue()/255f).putFloat(color.getAlpha()/255f);
            data.putFloat(Math.clamp(m.brightness.getValue(), .5f, 3f)).putFloat(m.sampleCount()).putFloat(0)
                    .putFloat(m.usesItemColor() ? (dropped ? 2 : 1) : 0);
            double seconds = (System.nanoTime() - ANIMATION_START) / 1_000_000_000.0;
            float motion = m.movingGlow.getValue()
                    ? (float) ((seconds * m.movingSpeed.getValue()) % (Math.PI * 2)) : -1f;
            data.putFloat(dx).putFloat(dy).putFloat(m.blurScale()).putFloat(motion);
            int animation = switch (m.fillAnimation.getValue()) {
                case "Shimmer" -> 1;
                case "Pulse" -> 2;
                case "Wave" -> 3;
                default -> 0;
            };
            data.putFloat(!dropped && m.glassFill.getValue() ? Math.clamp(m.fillOpacity.getValue(), 0f, 1f) : 0f)
                    .putFloat(Math.clamp(m.glassSheen.getValue(), 0f, 1f)).putFloat(animation)
                    .putFloat((float) ((seconds * m.fillSpeed.getValue()) % (Math.PI * 2)));
            boolean flame = !dropped && m.flameMode();
            data.putFloat(flame ? 1f : 0f).putFloat(m.flameStrength.getValue())
                    .putFloat(m.flameRiseSpeed.getValue()).putFloat(m.flameWobble.getValue());
            data.putFloat(m.flameLength.getValue()).putFloat(m.flameBrightness.getValue())
                    .putFloat(m.flameWidth.getValue()).putFloat(m.flameFire.getValue());
            data.putFloat(m.flameTurbulence.getValue()).putFloat((float) (seconds % 1000.0))
                    .putFloat(0f).putFloat(0f).flip();
            encoder.writeToBuffer(uniforms[index].slice(), data);
        }
        return uniforms[index];
    }
    private static void pass(CommandEncoder encoder, RenderPipeline pipeline, GpuTextureView target,
            GpuTextureView source, GpuTextureView expanded, GpuTextureView blurred, GpuTextureView avg, GpuBuffer uniform, boolean clear) {
        try (RenderPass pass = encoder.createRenderPass(() -> "Item Glow", target, clear ? OptionalInt.of(0) : OptionalInt.empty())) {
            pass.setPipeline(pipeline); pass.setUniform("GlowData", uniform);
            var sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
            pass.bindTexture("Sampler0", source, sampler); pass.bindTexture("Sampler1", expanded, sampler);
            pass.bindTexture("Sampler2", blurred, sampler); pass.bindTexture("Sampler3", avg, sampler);
            pass.draw(0, 3);
        }
    }
    public static void shutdown() {
        for (int i = 0; i < uniforms.length; i++) { if (uniforms[i] != null) uniforms[i].close(); uniforms[i] = null; }
        if (ping != null) ping.delete(); if (pong != null) pong.delete();
        for (int i = 0; i < 2; i++) {
            if (averages[i] != null) averages[i].delete(); averages[i] = null;
            averageStacks[i] = ItemStack.EMPTY; averageTimes[i] = 0;
        }
        ping = pong = null; blur = composite = average = null; cursor = 0;
    }
}
