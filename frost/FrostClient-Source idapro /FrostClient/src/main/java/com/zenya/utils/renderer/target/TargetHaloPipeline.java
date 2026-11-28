package com.zenya.utils.renderer.target;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.*;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.*;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.zenya.utils.renderer.ProjectionUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;
import java.awt.Color;
import java.util.OptionalInt;

public final class TargetHaloPipeline {
    private static RenderPipeline pipeline;
    private static GpuBuffer uniform;
    private static final Vector3f center = new Vector3f();
    private TargetHaloPipeline() {}
    public static void draw(MatrixStack matrices, Vec3d position, float radius, float rotation, Color color, float strength) {
        if (pipeline == null) {
            pipeline = RenderPipeline.builder().withLocation(Identifier.of("zenya", "target_halo"))
                    .withVertexShader(Identifier.of("zenya", "target_halo_vertex"))
                    .withFragmentShader(Identifier.of("zenya", "target_halo_fragment"))
                    .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                    .withUniform("HaloData", UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            if (!RenderSystem.getDevice().precompilePipeline(pipeline).isValid()) throw new IllegalStateException("Target halo shader compilation failed");
            uniform = RenderSystem.getDevice().createBuffer(() -> "Target Halo", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 112);
        }
        matrices.peek().getPositionMatrix().transformPosition(center.set((float)position.x, (float)position.y, (float)position.z));
        if (center.z >= -.05f) return;
        var encoder = RenderSystem.getDevice().createCommandEncoder();
        try (MemoryStack stack = MemoryStack.stackPush()) {
            var data = stack.malloc(112);
            ProjectionUtil.projectionMatrix.get(0, data); data.position(64);
            data.putFloat(center.x).putFloat(center.y).putFloat(center.z).putFloat(radius);
            data.putFloat(rotation).putFloat(strength).putFloat(0).putFloat(0);
            data.putFloat(color.getRed()/255f).putFloat(color.getGreen()/255f).putFloat(color.getBlue()/255f).putFloat(color.getAlpha()/255f).flip();
            encoder.writeToBuffer(uniform.slice(), data);
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "Target Glow Ring", MinecraftClient.getInstance().getFramebuffer().getColorAttachmentView(), OptionalInt.empty())) {
            pass.setPipeline(pipeline); pass.setUniform("HaloData", uniform); pass.draw(0, 6);
        }
    }
    public static void shutdown() { if (uniform != null) uniform.close(); uniform = null; pipeline = null; }
}
