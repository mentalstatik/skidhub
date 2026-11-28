package com.zenya.utils;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.zenya.mixin.GameRendererAccessor;
import com.zenya.utils.renderer.ProjectionUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.*;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Pair;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.awt.*;

public class RenderUtils {

    private static final Matrix4f POSITION_PROJECTION_MATRIX = new Matrix4f();
    private static final FrustumIntersection FRUSTUM = new FrustumIntersection();
    // Custom no-depth-test pipelines + render layers so ESPs render through walls.
    private static final RenderPipeline NO_DEPTH_FILLED_BOX_PIPELINE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
                    .withLocation("pipeline/zenya_no_depth_filled_box")
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST) // Force always visible
                    .withDepthWrite(false)
                    .withCull(false)
                    // Alpha blending is required or vertex alpha is ignored and
                    // every ESP fill draws fully opaque regardless of the slider.
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .build());
    private static final RenderPipeline NO_DEPTH_LINES_PIPELINE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
                    .withLocation("pipeline/zenya_no_depth_lines")
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST) // Force always visible
                    .withDepthWrite(false)
                    .build());
    /** Additive world passes used when the visible geometry itself is the light source. */
    private static final RenderPipeline NO_DEPTH_EMISSIVE_FILL_PIPELINE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
                    .withLocation("pipeline/zenya_no_depth_emissive_fill")
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false)
                    .withCull(false)
                    .withBlend(BlendFunction.ADDITIVE)
                    .build());
    private static final RenderPipeline NO_DEPTH_EMISSIVE_LINES_PIPELINE = RenderPipelines.register(
            RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
                    .withLocation("pipeline/zenya_no_depth_emissive_lines")
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false)
                    .withBlend(BlendFunction.ADDITIVE)
                    .build());
    // Used by ESPs to draw a rounded "orb" marker instead of a blocky cube.
    private static final float[][] ICOSPHERE_VERTS;
    // Outward-CCW winding so back-face culling renders only the front hemisphere.
    private static final int[][] ICOSPHERE_FACES = {
            {0, 8, 4}, {0, 2, 8}, {0, 10, 2}, {0, 6, 10}, {0, 4, 6},
            {3, 5, 9}, {3, 7, 5}, {3, 11, 7}, {3, 1, 11}, {3, 9, 1},
            {4, 1, 6}, {4, 9, 1}, {4, 8, 9},
            {8, 5, 9}, {8, 2, 5},
            {2, 7, 5}, {2, 10, 7},
            {10, 11, 7}, {10, 6, 11},
            {6, 1, 11}
    };
    private static final RenderLayer NO_DEPTH_FILLED_BOX = RenderLayer.of(
            "zenya_no_depth_filled_box",
            RenderSetup.builder(NO_DEPTH_FILLED_BOX_PIPELINE).translucent().build());
    private static final RenderLayer NO_DEPTH_LINES = RenderLayer.of(
            "zenya_no_depth_lines",
            RenderSetup.builder(NO_DEPTH_LINES_PIPELINE).build());
    private static final RenderLayer NO_DEPTH_EMISSIVE_FILL = RenderLayer.of(
            "zenya_no_depth_emissive_fill",
            RenderSetup.builder(NO_DEPTH_EMISSIVE_FILL_PIPELINE).translucent().build());
    private static final RenderLayer NO_DEPTH_EMISSIVE_LINES = RenderLayer.of(
            "zenya_no_depth_emissive_lines",
            RenderSetup.builder(NO_DEPTH_EMISSIVE_LINES_PIPELINE).build());
    private static final ThreadLocal<ReusableWorldBatch> REUSABLE_BATCH =
            ThreadLocal.withInitial(ReusableWorldBatch::new);
    /**
     * Last fog buffer captured by WorldRendererMixin at WorldRenderer.render entry.
     * drawWithoutFog() restores this after temporarily swapping to NONE so ESP
     * tracer lines aren't tinted by water/atmospheric fog.
     */
    public static GpuBufferSlice lastFogBuffer;
    private static boolean frustumReady;
    private static double frustumX;
    private static double frustumY;
    private static double frustumZ;
    private static java.lang.reflect.Method cameraPosMethod;

    static {
        double phi = (1.0 + Math.sqrt(5.0)) / 2.0;
        double[][] raw = {
                {0, 1, phi}, {0, 1, -phi}, {0, -1, phi}, {0, -1, -phi},
                {1, phi, 0}, {1, -phi, 0}, {-1, phi, 0}, {-1, -phi, 0},
                {phi, 0, 1}, {phi, 0, -1}, {-phi, 0, 1}, {-phi, 0, -1}
        };
        ICOSPHERE_VERTS = new float[raw.length][3];
        double invLen = 1.0 / Math.sqrt(1.0 + phi * phi);
        for (int i = 0; i < raw.length; i++) {
            ICOSPHERE_VERTS[i][0] = (float) (raw[i][0] * invLen);
            ICOSPHERE_VERTS[i][1] = (float) (raw[i][1] * invLen);
            ICOSPHERE_VERTS[i][2] = (float) (raw[i][2] * invLen);
        }
    }

    /**
     * Public accessor so other modules (HoleESP gradient) can render custom geometry through the same no-depth layer.
     */
    public static RenderLayer noDepthFilledBoxLayer() {
        return NO_DEPTH_FILLED_BOX;
    }

    private static void drawWithoutFog(VertexConsumerProvider.Immediate immediate) {
        GpuBufferSlice savedFog = RenderSystem.getShaderFog();
        try {
            // Force disable fog at the RenderSystem level
            RenderSystem.setShaderFog(null);

            // Try to set fog to NONE to clear any water/environmental fog uniforms
            try {
                if (MinecraftClient.getInstance().gameRenderer instanceof GameRendererAccessor gra) {
                    FogRenderer fr = gra.zenya$getFogRenderer();
                    if (fr != null) {
                        GpuBufferSlice noneFog = fr.getFogBuffer(FogRenderer.FogType.NONE);
                        if (noneFog != null) {
                            RenderSystem.setShaderFog(noneFog);
                        }
                    }
                }
            } catch (Throwable ignored) {
            }

            // Draw with fog disabled
            immediate.draw();
        } finally {
            // Restore the exact shader fog state, including a null state.
            RenderSystem.setShaderFog(savedFog);
        }
    }

    public static WorldBatch beginWorldBatch(MatrixStack matrices) {
        return new WorldBatch(matrices);
    }

    /** Smaller initial storage for bounded cosmetic effects; grows automatically if needed. */
    public static WorldBatch beginVisualBatch(MatrixStack matrices) {
        return new WorldBatch(matrices);
    }

    public static void updateFrustum(Matrix4f positionMatrix, Matrix4f projectionMatrix, Vec3d cameraPos) {
        if (positionMatrix == null || projectionMatrix == null || cameraPos == null) {
            frustumReady = false;
            return;
        }

        projectionMatrix.mul(positionMatrix, POSITION_PROJECTION_MATRIX);
        FRUSTUM.set(POSITION_PROJECTION_MATRIX);
        frustumX = cameraPos.x;
        frustumY = cameraPos.y;
        frustumZ = cameraPos.z;
        frustumReady = true;
    }

    public static boolean isWorldBoxVisible(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        if (!frustumReady) {
            return true;
        }

        float relMinX = (float) (minX - frustumX);
        float relMinY = (float) (minY - frustumY);
        float relMinZ = (float) (minZ - frustumZ);
        float relMaxX = (float) (maxX - frustumX);
        float relMaxY = (float) (maxY - frustumY);
        float relMaxZ = (float) (maxZ - frustumZ);
        int result = FRUSTUM.intersectAab(relMinX, relMinY, relMinZ, relMaxX, relMaxY, relMaxZ);
        return result == FrustumIntersection.INTERSECT || result == FrustumIntersection.INSIDE;
    }

    public static Camera getCamera() {
        return MinecraftClient.getInstance().gameRenderer.getCamera();
    }

    public static Vec3d getCameraPos(Camera camera) {
        if (cameraPosMethod == null) {
            for (java.lang.reflect.Method m : Camera.class.getMethods()) {
                if (m.getReturnType() == Vec3d.class && m.getParameterCount() == 0) {
                    cameraPosMethod = m;
                    break;
                }
            }
        }
        try {
            return (Vec3d) cameraPosMethod.invoke(camera);
        } catch (Exception e) {
            return MinecraftClient.getInstance().player.getCameraPosVec(1.0f);
        }
    }

    public static void renderFilledBox(MatrixStack matrices, double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
        ReusableWorldBatch batch = REUSABLE_BATCH.get();
        batch.begin(matrices);
        batch.renderFilledBox(x1, y1, z1, x2, y2, z2, color);
        batch.flush();
    }

    public static void renderOutlineBox(MatrixStack matrices, double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
        ReusableWorldBatch batch = REUSABLE_BATCH.get();
        batch.begin(matrices);
        batch.renderOutlineBox(x1, y1, z1, x2, y2, z2, color);
        batch.flush();
    }

    public static void renderLine(MatrixStack matrices, Color color, Vec3d start, Vec3d end) {
        renderLine(matrices, color, start, end, 2.0f);
    }

    public static void renderLine(MatrixStack matrices, Color color, Vec3d start, Vec3d end, float lineWidth) {
        ReusableWorldBatch batch = REUSABLE_BATCH.get();
        batch.begin(matrices);
        batch.renderLine(color, start, end, lineWidth);
        batch.flush();
    }

    public static Vec3d getCameraForward(Camera camera) {
        return new Vec3d(0.0D, 0.0D, 1.0D)
                .rotateX(-(float) Math.toRadians(camera.getPitch()))
                .rotateY(-(float) Math.toRadians(camera.getYaw()))
                .normalize();
    }

    public static Vec3d getCameraRight(Camera camera) {
        return new Vec3d(1.0D, 0.0D, 0.0D)
                .rotateY(-(float) Math.toRadians(camera.getYaw()))
                .normalize();
    }

    public static Vec3d getCameraUp(Vec3d cameraForward, Vec3d cameraRight) {
        return cameraForward.crossProduct(cameraRight).normalize();
    }

    public static Vec3d getSpreadTracerEnd(
            double targetX,
            double targetY,
            double targetZ,
            Vec3d cameraForward,
            Vec3d cameraRight,
            Vec3d cameraUp,
            double endDistance,
            double behindMinSpread
    ) {
        double rightAmount = (targetX * cameraRight.x) + (targetY * cameraRight.y) + (targetZ * cameraRight.z);
        double upAmount = (targetX * cameraUp.x) + (targetY * cameraUp.y) + (targetZ * cameraUp.z);
        double forwardAmount = (targetX * cameraForward.x) + (targetY * cameraForward.y) + (targetZ * cameraForward.z);
        double safeForward = Math.max(Math.abs(forwardAmount), 0.25D);
        double projectedRight = rightAmount / safeForward;
        double projectedUp = upAmount / safeForward;

        if (forwardAmount <= 0.0D) {
            double projectedLength = Math.hypot(projectedRight, projectedUp);
            if (projectedLength < behindMinSpread) {
                if (projectedLength < 1.0E-4D) {
                    projectedRight = behindMinSpread;
                    projectedUp = 0.0D;
                } else {
                    double scale = behindMinSpread / projectedLength;
                    projectedRight *= scale;
                    projectedUp *= scale;
                }
            }
        }

        return cameraForward
                .add(cameraRight.multiply(projectedRight))
                .add(cameraUp.multiply(projectedUp))
                .normalize()
                .multiply(endDistance);
    }

    public static Vec3d getSpreadTracerEnd(
            Vec3d target,
            Vec3d cameraForward,
            Vec3d cameraRight,
            Vec3d cameraUp,
            double endDistance,
            double behindMinSpread
    ) {
        return getSpreadTracerEnd(target.x, target.y, target.z, cameraForward, cameraRight, cameraUp, endDistance, behindMinSpread);
    }

    public static Vec3d getClampedTracerEnd(
            Vec3d cameraRelativeTarget,
            Vec3d worldTarget,
            Vec3d cameraForward,
            Vec3d cameraRight,
            Vec3d cameraUp,
            double projectionDistance
    ) {
        MinecraftClient client = MinecraftClient.getInstance();
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        Pair<Vec3d, Boolean> projection = ProjectionUtil.project(
                ProjectionUtil.modelViewMatrix,
                ProjectionUtil.projectionMatrix,
                worldTarget
        );
        if (projection != null && projection.getRight()) {
            Vec3d screenPos = projection.getLeft();
            if (screenPos.x >= 0.0D && screenPos.x <= screenWidth && screenPos.y >= 0.0D && screenPos.y <= screenHeight) {
                return cameraRelativeTarget;
            }
        }

        Vector3f edgePoint = ProjectionUtil.projectWithClamp(
                ProjectionUtil.modelViewMatrix,
                ProjectionUtil.projectionMatrix,
                worldTarget
        );
        if (edgePoint == null) {
            return cameraRelativeTarget;
        }

        return getRayToScreenPoint(edgePoint.x, edgePoint.y, screenWidth, screenHeight, cameraForward, cameraRight, cameraUp)
                .multiply(projectionDistance);
    }

    /**
     * Returns a stable tracer endpoint from camera-local coordinates.
     * Off-screen targets are clamped to the matching screen edge. Targets
     * directly behind the camera have no unique edge direction, so they use a
     * stable top-edge fallback rather than disappearing or jumping randomly.
     */
    public static Vec3d getForwardClampedTracerEnd(
            Vec3d cameraRelativeTarget,
            Vec3d cameraForward,
            Vec3d cameraRight,
            Vec3d cameraUp,
            double projectionDistance
    ) {
        double forward = cameraRelativeTarget.dotProduct(cameraForward);
        double right = cameraRelativeTarget.dotProduct(cameraRight);
        double up = cameraRelativeTarget.dotProduct(cameraUp);
        double projectionY = Math.max(1.0E-4D, Math.abs(ProjectionUtil.projectionMatrix.m11()));
        double aspect = Math.abs(ProjectionUtil.projectionMatrix.m11() / ProjectionUtil.projectionMatrix.m00());
        double tanHalfFov = 1.0D / projectionY;

        // A world-space line behind the camera is clipped. Convert it to a
        // screen-edge direction instead, preserving which way the player must
        // turn to face it. The exact 180-degree case is inherently ambiguous.
        if (forward <= 0.05D) {
            double horizontal = right / Math.max(1.0E-4D, aspect * tanHalfFov);
            double vertical = up / Math.max(1.0E-4D, tanHalfFov);
            double edge = Math.max(Math.abs(horizontal), Math.abs(vertical));
            if (edge < 1.0E-4D) {
                horizontal = 0.0D;
                vertical = 0.96D;
            } else {
                horizontal = horizontal / edge * 0.96D;
                vertical = vertical / edge * 0.96D;
            }
            return cameraForward
                    .add(cameraRight.multiply(horizontal * aspect * tanHalfFov))
                    .add(cameraUp.multiply(vertical * tanHalfFov))
                    .normalize()
                    .multiply(projectionDistance);
        }

        double ndcX = right / (forward * tanHalfFov * aspect);
        double ndcY = up / (forward * tanHalfFov);
        double edge = Math.max(Math.abs(ndcX), Math.abs(ndcY));

        // The target is already visible; retain its exact world-space endpoint.
        if (edge <= 1.0D) return cameraRelativeTarget;

        // Preserve the correct camera-local direction and only shorten it to
        // a small inset from the screen edge.
        double scale = 0.96D / edge;
        return cameraForward
                .add(cameraRight.multiply(ndcX * scale * aspect * tanHalfFov))
                .add(cameraUp.multiply(ndcY * scale * tanHalfFov))
                .normalize()
                .multiply(projectionDistance);
    }

    /**
     * Renders one stable, camera-relative tracer using the exact view frame
     * captured by the batch. Keeping the start point and off-screen clamping
     * here prevents Storage ESP, Block ESP and Block Entity Debug from
     * drifting apart or conditionally disappearing when their scans update.
     * The target is expected to be relative to the current camera position.
     */
    public static void renderCameraTracer(WorldBatch batch, Color color, Vec3d cameraRelativeTarget, float width) {
        if (batch == null || color == null || cameraRelativeTarget == null
                || !Double.isFinite(cameraRelativeTarget.x)
                || !Double.isFinite(cameraRelativeTarget.y)
                || !Double.isFinite(cameraRelativeTarget.z)) {
            return;
        }
        Vec3d forward = batch.getViewForward();
        renderTracer(batch, color, forward.multiply(0.1D), cameraRelativeTarget, width);
    }

    /**
     * One origin calculation shared by every ESP tracer. Coordinate mode is
     * anchored in the player's interpolated world position so freecam cannot
     * resize or drag it. A short ray clips the requested forward offset to
     * the first wall, leaving the source just in front of the collision face.
     */
    public static Vec3d getTracerStart(WorldBatch batch, Vec3d cameraPos, float tickDelta,
                                       boolean coordinateBased) {
        return getTracerStart(batch, cameraPos, tickDelta, coordinateBased, 2.0D);
    }

    /** Same as above, except coordinate mode starts {@code forwardDistance}
     * blocks ahead of the player's head instead of the default two. */
    public static Vec3d getTracerStart(WorldBatch batch, Vec3d cameraPos, float tickDelta,
                                       boolean coordinateBased, double forwardDistance) {
        if (batch == null || cameraPos == null) return Vec3d.ZERO;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!coordinateBased || client.player == null || client.world == null) {
            return batch.getViewForward().multiply(0.10D);
        }

        Vec3d head = client.player.getCameraPosVec(tickDelta);
        Vec3d direction = client.player.getRotationVec(tickDelta).normalize();
        Vec3d desired = head.add(direction.multiply(forwardDistance));
        HitResult hit = client.world.raycast(new RaycastContext(
                head, desired, RaycastContext.ShapeType.OUTLINE,
                RaycastContext.FluidHandling.NONE, client.player));
        Vec3d origin = desired;
        if (hit != null && hit.getType() != HitResult.Type.MISS) {
            double clearDistance = Math.max(0.0D, head.distanceTo(hit.getPos()) - 0.08D);
            origin = head.add(direction.multiply(Math.min(forwardDistance, clearDistance)));
        }
        return origin.subtract(cameraPos);
    }

    /** Renders a tracer from a caller-supplied camera-relative origin. */
    public static void renderTracer(WorldBatch batch, Color color, Vec3d cameraRelativeStart,
                                    Vec3d cameraRelativeTarget, float width) {
        if (batch == null || color == null || cameraRelativeStart == null || cameraRelativeTarget == null
                || !isFinite(cameraRelativeStart) || !isFinite(cameraRelativeTarget)) {
            return;
        }
        Vec3d forward = batch.getViewForward();
        Vec3d right = batch.getViewRight();
        Vec3d up = batch.getViewUp();
        // Preserve coordinate mode's actual world anchor even when freecam
        // looks away from it. WorldBatch clips the segment against the near
        // plane, so a behind-camera source enters from the correct viewport
        // boundary rather than being replaced by the crosshair position.
        Vec3d start = cameraRelativeStart;
        Vec3d end = getForwardClampedTracerEnd(cameraRelativeTarget, forward, right, up, 1.0D);
        batch.renderSmoothTracer(color, start, end, width);
    }

    private static boolean isFinite(Vec3d value) {
        return Double.isFinite(value.x) && Double.isFinite(value.y) && Double.isFinite(value.z);
    }

    private static Vec3d getRayToScreenPoint(
            float screenX,
            float screenY,
            int screenWidth,
            int screenHeight,
            Vec3d cameraForward,
            Vec3d cameraRight,
            Vec3d cameraUp
    ) {
        double ndcX = (screenX / screenWidth) * 2.0D - 1.0D;
        double ndcY = 1.0D - (screenY / screenHeight) * 2.0D;

        double aspect = ProjectionUtil.projectionMatrix.m11() / ProjectionUtil.projectionMatrix.m00();
        double tanHalfFov = 1.0D / ProjectionUtil.projectionMatrix.m11();

        return cameraForward
                .add(cameraRight.multiply(ndcX * aspect * tanHalfFov))
                .add(cameraUp.multiply(ndcY * tanHalfFov))
                .normalize();
    }

    /**
     * A pooled allocator plus its immediate provider.
     *
     * <p>Every visual module used to construct a fresh half-megabyte
     * {@link BufferAllocator} on each frame and free it again on flush. With a
     * handful of world-rendering modules enabled that is several megabytes of
     * native allocation churn per frame, which showed up as steady stutter
     * rather than a lower average frame rate. The buffers are now handed back to
     * a small per-thread pool and cleared for reuse instead.
     */
    private static final class PooledBuffer {
        final BufferAllocator allocator = new BufferAllocator(512 * 1024);
        final VertexConsumerProvider.Immediate immediate = VertexConsumerProvider.immediate(this.allocator);
    }

    private static final int BUFFER_POOL_LIMIT = 6;
    private static final ThreadLocal<java.util.ArrayDeque<PooledBuffer>> BUFFER_POOL =
            ThreadLocal.withInitial(java.util.ArrayDeque::new);

    private static PooledBuffer acquireBuffer() {
        PooledBuffer pooled = BUFFER_POOL.get().pollLast();
        return pooled == null ? new PooledBuffer() : pooled;
    }

    private static void releaseBuffer(PooledBuffer pooled) {
        pooled.allocator.clear();
        java.util.ArrayDeque<PooledBuffer> pool = BUFFER_POOL.get();
        // Anything beyond the cap is genuinely surplus, so let it be collected
        // rather than holding megabytes of idle native memory forever.
        if (pool.size() < BUFFER_POOL_LIMIT) pool.addLast(pooled);
        else pooled.allocator.close();
    }

    public static final class WorldBatch {
        private final MatrixStack matrices;
        private final PooledBuffer buffer;
        private final BufferAllocator allocator;
        private final VertexConsumerProvider.Immediate immediate;
        private final Vec3d viewForward;
        private final Vec3d viewRight;
        private final Vec3d viewUp;
        private boolean dirty;
        private boolean closed;

        private WorldBatch(MatrixStack matrices) {
            this.matrices = matrices;
            this.buffer = acquireBuffer();
            this.allocator = this.buffer.allocator;
            this.immediate = this.buffer.immediate;

            // Derive the axes from the exact view matrix used for this frame.
            // Camera yaw/pitch alone omits view bob and pose transforms, which
            // made camera-anchored tracers wobble while jumping or flying.
            Matrix4f inverseView = new Matrix4f(matrices.peek().getPositionMatrix()).invert();
            Vector3f forward = inverseView.transformDirection(new Vector3f(0.0F, 0.0F, -1.0F)).normalize();
            Vector3f right = inverseView.transformDirection(new Vector3f(1.0F, 0.0F, 0.0F)).normalize();
            Vector3f up = inverseView.transformDirection(new Vector3f(0.0F, 1.0F, 0.0F)).normalize();
            this.viewForward = new Vec3d(forward.x, forward.y, forward.z);
            this.viewRight = new Vec3d(right.x, right.y, right.z);
            this.viewUp = new Vec3d(up.x, up.y, up.z);
        }

        public Vec3d getViewForward() {
            return viewForward;
        }

        public Vec3d getViewRight() {
            return viewRight;
        }

        public Vec3d getViewUp() {
            return viewUp;
        }

        public void renderQuad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, Color color) {
            renderQuad(a, b, c, d, color, color, color, color);
        }

        /** Additive quad: overlapping copies brighten from this exact silhouette. */
        public void renderEmissiveQuad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, Color color) {
            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_EMISSIVE_FILL);
            MatrixStack.Entry entry = matrices.peek();
            consumer.vertex(entry, (float)a.x, (float)a.y, (float)a.z).color(color.getRGB());
            consumer.vertex(entry, (float)b.x, (float)b.y, (float)b.z).color(color.getRGB());
            consumer.vertex(entry, (float)c.x, (float)c.y, (float)c.z).color(color.getRGB());
            consumer.vertex(entry, (float)d.x, (float)d.y, (float)d.z).color(color.getRGB());
            dirty = true;
        }

        /** Per-vertex colors interpolate across the surface without overlapping color layers. */
        public void renderQuad(Vec3d a, Vec3d b, Vec3d c, Vec3d d,
                               Color ca, Color cb, Color cc, Color cd) {
            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            MatrixStack.Entry entry = matrices.peek();
            consumer.vertex(entry, (float)a.x, (float)a.y, (float)a.z).color(ca.getRGB());
            consumer.vertex(entry, (float)b.x, (float)b.y, (float)b.z).color(cb.getRGB());
            consumer.vertex(entry, (float)c.x, (float)c.y, (float)c.z).color(cc.getRGB());
            consumer.vertex(entry, (float)d.x, (float)d.y, (float)d.z).color(cd.getRGB());
            dirty = true;
        }

        public void renderBox(double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
            renderFilledBox(x1, y1, z1, x2, y2, z2, color);
        }

        public void renderFilledBox(double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
            VertexConsumer fillConsumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();

            MatrixStack.Entry entry = matrices.peek();
            float fx1 = (float) x1;
            float fy1 = (float) y1;
            float fz1 = (float) z1;
            float fx2 = (float) x2;
            float fy2 = (float) y2;
            float fz2 = (float) z2;

            fillConsumer.vertex(entry, fx1, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy1, fz2).color(argb);

            fillConsumer.vertex(entry, fx1, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz1).color(argb);

            fillConsumer.vertex(entry, fx1, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz1).color(argb);

            fillConsumer.vertex(entry, fx2, fy1, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy1, fz2).color(argb);

            fillConsumer.vertex(entry, fx1, fy1, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx1, fy1, fz1).color(argb);

            fillConsumer.vertex(entry, fx2, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz2).color(argb);
            dirty = true;
        }

        /**
         * Lightweight terrain voxel: always emits the top face and only emits
         * horizontal faces that are exposed. This keeps large cached terrain
         * reconstructions block-accurate without paying for six faces per block.
         */
        public void renderSurfaceBlock(double x, double y, double z, Color color,
                                       boolean north, boolean south, boolean west, boolean east) {
            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            MatrixStack.Entry entry = matrices.peek();
            float x1 = (float) x, y1 = (float) y, z1 = (float) z;
            float x2 = x1 + 1.0F, y2 = y1 + 1.0F, z2 = z1 + 1.0F;

            consumer.vertex(entry, x1, y2, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            consumer.vertex(entry, x1, y2, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            consumer.vertex(entry, x2, y2, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            consumer.vertex(entry, x2, y2, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            if (north) {
                consumer.vertex(entry, x1, y1, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x1, y2, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x2, y2, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x2, y1, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            }
            if (south) {
                consumer.vertex(entry, x2, y1, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x2, y2, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x1, y2, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x1, y1, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            }
            if (west) {
                consumer.vertex(entry, x1, y1, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x1, y2, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x1, y2, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x1, y1, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            }
            if (east) {
                consumer.vertex(entry, x2, y1, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x2, y2, z1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x2, y2, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
                consumer.vertex(entry, x2, y1, z2).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            }
            dirty = true;
        }

        /** Smooth horizontal no-depth disc used for calculated world areas. */
        public void renderHorizontalDisc(double centerX, double y, double centerZ,
                                         double radius, Color color, int segments) {
            if (radius <= 0.0 || color == null) return;
            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
            MatrixStack.Entry entry = matrices.peek();
            int steps = Math.max(24, segments);
            for (int i = 0; i < steps; i++) {
                double first = Math.PI * 2.0 * i / steps;
                double second = Math.PI * 2.0 * (i + 1) / steps;
                float x1 = (float) (centerX + Math.cos(first) * radius);
                float z1 = (float) (centerZ + Math.sin(first) * radius);
                float x2 = (float) (centerX + Math.cos(second) * radius);
                float z2 = (float) (centerZ + Math.sin(second) * radius);
                consumer.vertex(entry, (float) centerX, (float) y, (float) centerZ).color(argb);
                consumer.vertex(entry, x1, (float) y, z1).color(argb);
                consumer.vertex(entry, x2, (float) y, z2).color(argb);
                consumer.vertex(entry, (float) centerX, (float) y, (float) centerZ).color(argb);
            }
            dirty = true;
        }

        /** A lightweight flat ring for world-space pulse effects. */
        public void renderHorizontalRing(double centerX, double y, double centerZ,
                                         double radius, double thickness, Color color, int segments) {
            if (radius <= 0.0 || thickness <= 0.0 || color == null) return;
            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
            MatrixStack.Entry entry = matrices.peek();
            int steps = Math.max(24, segments);
            double inner = Math.max(0.0, radius - thickness);
            for (int i = 0; i < steps; i++) {
                double a = Math.PI * 2.0 * i / steps;
                double b = Math.PI * 2.0 * (i + 1) / steps;
                float ox1 = (float) (centerX + Math.cos(a) * radius);
                float oz1 = (float) (centerZ + Math.sin(a) * radius);
                float ox2 = (float) (centerX + Math.cos(b) * radius);
                float oz2 = (float) (centerZ + Math.sin(b) * radius);
                float ix1 = (float) (centerX + Math.cos(a) * inner);
                float iz1 = (float) (centerZ + Math.sin(a) * inner);
                float ix2 = (float) (centerX + Math.cos(b) * inner);
                float iz2 = (float) (centerZ + Math.sin(b) * inner);
                consumer.vertex(entry, ix1, (float) y, iz1).color(argb);
                consumer.vertex(entry, ox1, (float) y, oz1).color(argb);
                consumer.vertex(entry, ox2, (float) y, oz2).color(argb);
                consumer.vertex(entry, ix2, (float) y, iz2).color(argb);
            }
            dirty = true;
        }

        public void renderOutlineBox(double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
            double dX = x2 - x1;
            double dY = y2 - y1;
            double dZ = z2 - z1;
            double t = Math.min(0.02, Math.min(dX / 8.0, Math.min(dY / 8.0, dZ / 8.0)));
            if (t <= 0.0) return;

            // 4 bottom edges
            renderFilledBox(x1, y1, z1, x2, y1 + t, z1 + t, color);
            renderFilledBox(x1, y1, z2 - t, x2, y1 + t, z2, color);
            renderFilledBox(x1, y1, z1 + t, x1 + t, y1 + t, z2 - t, color);
            renderFilledBox(x2 - t, y1, z1 + t, x2, y1 + t, z2 - t, color);

            // 4 top edges
            renderFilledBox(x1, y2 - t, z1, x2, y2, z1 + t, color);
            renderFilledBox(x1, y2 - t, z2 - t, x2, y2, z2, color);
            renderFilledBox(x1, y2 - t, z1 + t, x1 + t, y2, z2 - t, color);
            renderFilledBox(x2 - t, y2 - t, z1 + t, x2, y2, z2 - t, color);

            // 4 vertical edges
            renderFilledBox(x1, y1 + t, z1, x1 + t, y2 - t, z1 + t, color);
            renderFilledBox(x2 - t, y1 + t, z1, x2, y2 - t, z1 + t, color);
            renderFilledBox(x1, y1 + t, z2 - t, x1 + t, y2 - t, z2 - t, color);
            renderFilledBox(x2 - t, y1 + t, z2 - t, x2, y2 - t, z2 - t, color);
        }

        public void renderSphere(double cx, double cy, double cz, double radius, Color color) {
            VertexConsumer fillConsumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
            MatrixStack.Entry entry = matrices.peek();
            float fcx = (float) cx, fcy = (float) cy, fcz = (float) cz, fr = (float) radius;
            for (int[] face : ICOSPHERE_FACES) {
                float[] a = ICOSPHERE_VERTS[face[0]];
                float[] b = ICOSPHERE_VERTS[face[1]];
                float[] c = ICOSPHERE_VERTS[face[2]];
                fillConsumer.vertex(entry, fcx + a[0] * fr, fcy + a[1] * fr, fcz + a[2] * fr).color(argb);
                fillConsumer.vertex(entry, fcx + b[0] * fr, fcy + b[1] * fr, fcz + b[2] * fr).color(argb);
                fillConsumer.vertex(entry, fcx + c[0] * fr, fcy + c[1] * fr, fcz + c[2] * fr).color(argb);
                fillConsumer.vertex(entry, fcx + c[0] * fr, fcy + c[1] * fr, fcz + c[2] * fr).color(argb);
            }
            dirty = true;
        }

        public void renderLine(Color color, Vec3d start, Vec3d end, float lineWidth) {
            VertexConsumer lineConsumer = immediate.getBuffer(NO_DEPTH_LINES);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();

            MatrixStack.Entry entry = matrices.peek();
            Vector3f normal = new Vector3f(
                    (float) (end.x - start.x),
                    (float) (end.y - start.y),
                    (float) (end.z - start.z)
            ).normalize();

            float width = Math.max(0.1f, lineWidth);
            lineConsumer.vertex(entry, (float) start.x, (float) start.y, (float) start.z).color(argb).normal(entry, normal).lineWidth(width);
            lineConsumer.vertex(entry, (float) end.x, (float) end.y, (float) end.z).color(argb).normal(entry, normal).lineWidth(width);
            dirty = true;
        }

        /**
         * Draws only the three surfaces of a camera-relative box that face the
         * camera at the origin. ESP remains visible through terrain, but the
         * rear half of its own cube can no longer bleed through its front.
         */
        public void renderCameraFacingBox(double x1, double y1, double z1,
                                          double x2, double y2, double z2, Color color) {
            if (color == null || color.getAlpha() == 0) return;
            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            MatrixStack.Entry entry = matrices.peek();
            int argb = color.getRGB();
            float ax=(float)x1, ay=(float)y1, az=(float)z1;
            float bx=(float)x2, by=(float)y2, bz=(float)z2;

            if ((x1 + x2) * 0.5D >= 0.0D) {
                face(consumer,entry, ax,ay,bz, ax,by,bz, ax,by,az, ax,ay,az,argb);
            } else {
                face(consumer,entry, bx,ay,az, bx,by,az, bx,by,bz, bx,ay,bz,argb);
            }
            if ((y1 + y2) * 0.5D >= 0.0D) {
                face(consumer,entry, ax,ay,az, bx,ay,az, bx,ay,bz, ax,ay,bz,argb);
            } else {
                face(consumer,entry, ax,by,bz, bx,by,bz, bx,by,az, ax,by,az,argb);
            }
            if ((z1 + z2) * 0.5D >= 0.0D) {
                face(consumer,entry, bx,ay,az, bx,by,az, ax,by,az, ax,ay,az,argb);
            } else {
                face(consumer,entry, ax,ay,bz, ax,by,bz, bx,by,bz, bx,ay,bz,argb);
            }
            dirty = true;
        }

        private static void face(VertexConsumer consumer, MatrixStack.Entry entry,
                                 float ax,float ay,float az,float bx,float by,float bz,
                                 float cx,float cy,float cz,float dx,float dy,float dz,int argb) {
            consumer.vertex(entry,ax,ay,az).color(argb);
            consumer.vertex(entry,bx,by,bz).color(argb);
            consumer.vertex(entry,cx,cy,cz).color(argb);
            consumer.vertex(entry,dx,dy,dz).color(argb);
        }

        /** Additive line with the same endpoints as the visible source geometry. */
        public void renderEmissiveLine(Color color, Vec3d start, Vec3d end, float lineWidth) {
            VertexConsumer lineConsumer = immediate.getBuffer(NO_DEPTH_EMISSIVE_LINES);
            int argb = color.getRGB();
            MatrixStack.Entry entry = matrices.peek();
            Vector3f normal = new Vector3f((float)(end.x - start.x), (float)(end.y - start.y),
                    (float)(end.z - start.z));
            if (normal.lengthSquared() < 1.0E-8F) normal.set(0, 1, 0); else normal.normalize();
            float width = Math.max(.1f, lineWidth);
            lineConsumer.vertex(entry, (float)start.x, (float)start.y, (float)start.z)
                    .color(argb).normal(entry, normal).lineWidth(width);
            lineConsumer.vertex(entry, (float)end.x, (float)end.y, (float)end.z)
                    .color(argb).normal(entry, normal).lineWidth(width);
            dirty = true;
        }

        /**
         * High-quality fixed-pixel tracer. The line shader produces cleaner
         * diagonal coverage than a hard-edged world quad; two low-opacity
         * feather passes hide the remaining stair steps without turning the
         * tracer into a glow beam.
         */
        public void renderSmoothTracer(Color color, Vec3d start, Vec3d end, float lineWidth) {
            if (color == null || start == null || end == null || start.squaredDistanceTo(end) < 1.0E-8D) return;
            float coreWidth = Math.max(0.75f, lineWidth);
            // Screen-space quads keep the same pixel width at every distance.
            // The former GL line passes changed apparent size near the camera
            // and could update one frame behind the box endpoint.
            renderBeam(scaleAlpha(color, 0.18f), start, end, coreWidth + 1.0f);
            renderBeam(color, start, end, coreWidth);
        }

        private static Color scaleAlpha(Color color, float scale) {
            int alpha = Math.max(1, Math.min(255, Math.round(color.getAlpha() * scale)));
            return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
        }

        /** Fixed-screen-pixel no-depth tracer geometry. */
        public void renderBeam(Color color, Vec3d start, Vec3d end, float width) {
            renderProjectedBeam(color, start, end, width, false);
        }

        /** One fixed-pixel quad with square ends, for adjoining grid edges. */
        public void renderCrispScreenLine(Color color, Vec3d start, Vec3d end, float width) {
            renderProjectedBeam(color, start, end, width, true);
        }

        /** Screen separation of two camera-relative world points. Chunk grids
         * use this to prevent distant parallel outlines merging into a band. */
        public double projectedPixelGap(Vec3d a, Vec3d b) {
            double da=a.dotProduct(viewForward),db=b.dotProduct(viewForward);
            if(da<=0.08D||db<=0.08D)return Double.POSITIVE_INFINITY;
            int width=Math.max(1,MinecraftClient.getInstance().getWindow().getFramebufferWidth());
            int height=Math.max(1,MinecraftClient.getInstance().getWindow().getFramebufferHeight());
            double px=Math.abs(ProjectionUtil.projectionMatrix.m00());
            double py=Math.abs(ProjectionUtil.projectionMatrix.m11());
            double dx=(a.dotProduct(viewRight)/da-b.dotProduct(viewRight)/db)*px*width*0.5D;
            double dy=(a.dotProduct(viewUp)/da-b.dotProduct(viewUp)/db)*py*height*0.5D;
            return Math.hypot(dx,dy);
        }

        private void renderProjectedBeam(Color color, Vec3d start, Vec3d end, float width,
                                         boolean crisp) {
            final double near = 0.08D;
            double startDepthBefore = start.dotProduct(viewForward);
            double endDepthBefore = end.dotProduct(viewForward);
            if (startDepthBefore <= near && endDepthBefore <= near) return;
            if (startDepthBefore <= near) {
                double t = (near - startDepthBefore) / (endDepthBefore - startDepthBefore);
                start = start.lerp(end, Math.max(0.0D, Math.min(1.0D, t)));
            } else if (endDepthBefore <= near) {
                double t = (near - startDepthBefore) / (endDepthBefore - startDepthBefore);
                end = start.lerp(end, Math.max(0.0D, Math.min(1.0D, t)));
            }
            Vec3d delta = end.subtract(start);
            if (delta.lengthSquared() < 1.0E-8D) return;

            int framebufferWidth = Math.max(1, MinecraftClient.getInstance().getWindow().getFramebufferWidth());
            int framebufferHeight = Math.max(1, MinecraftClient.getInstance().getWindow().getFramebufferHeight());
            double projectionX = Math.max(1.0E-4D, Math.abs(ProjectionUtil.projectionMatrix.m00()));
            double projectionY = Math.max(1.0E-4D, Math.abs(ProjectionUtil.projectionMatrix.m11()));
            double pixelWidth = Math.max(0.35D, width);

            // Project the line into framebuffer space, calculate its true
            // two-dimensional perpendicular, then unproject that offset at
            // each endpoint. This keeps thickness invariant under distance,
            // pitch, yaw, FOV, GUI scale, and diagonal viewing angles.
            double rawStartDepth = start.dotProduct(viewForward);
            double rawEndDepth = end.dotProduct(viewForward);
            double startDepth = Math.max(near, rawStartDepth);
            double endDepth = Math.max(near, rawEndDepth);
            double startNdcX = start.dotProduct(viewRight) * projectionX / startDepth;
            double startNdcY = start.dotProduct(viewUp) * projectionY / startDepth;
            double endNdcX = end.dotProduct(viewRight) * projectionX / endDepth;
            double endNdcY = end.dotProduct(viewUp) * projectionY / endDepth;
            double screenDx = (endNdcX - startNdcX) * framebufferWidth * 0.5D;
            double screenDy = (endNdcY - startNdcY) * framebufferHeight * 0.5D;
            double screenLength = Math.hypot(screenDx, screenDy);
            double normalX = screenLength < 1.0E-5D ? 1.0D : -screenDy / screenLength;
            double normalY = screenLength < 1.0E-5D ? 0.0D : screenDx / screenLength;
            double tangentX = screenLength < 1.0E-5D ? 0.0D : screenDx / screenLength;
            double tangentY = screenLength < 1.0E-5D ? 1.0D : screenDy / screenLength;

            VertexConsumer consumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
            MatrixStack.Entry entry = matrices.peek();
            if (!crisp) {
                int fringeAlpha = Math.max(1, Math.round(color.getAlpha() * 0.08F));
                int fringeArgb = (fringeAlpha << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
                double fringeHalfWidth = (pixelWidth + 0.60D) * 0.5D;
                Vec3d fringeStartCap = screenPixelOffset(viewRight, viewUp, tangentX, tangentY, fringeHalfWidth,
                        startDepth, projectionX, projectionY, framebufferWidth, framebufferHeight);
                Vec3d fringeEndCap = screenPixelOffset(viewRight, viewUp, tangentX, tangentY, fringeHalfWidth,
                        endDepth, projectionX, projectionY, framebufferWidth, framebufferHeight);
                renderBeamQuad(consumer, entry, start.subtract(fringeStartCap), end.add(fringeEndCap),
                        screenPixelOffset(viewRight, viewUp, normalX, normalY, fringeHalfWidth,
                                startDepth, projectionX, projectionY, framebufferWidth, framebufferHeight),
                        screenPixelOffset(viewRight, viewUp, normalX, normalY, fringeHalfWidth,
                                endDepth, projectionX, projectionY, framebufferWidth, framebufferHeight), fringeArgb);
            }

            double coreHalfWidth = pixelWidth * 0.5D;
            if(crisp){
                // One coverage fringe on either side, with no extended caps or overlapping core passes.
                // Width stays in framebuffer pixels rather than expanding with camera distance.
                Vec3d innerA=screenPixelOffset(viewRight,viewUp,normalX,normalY,coreHalfWidth,
                        startDepth,projectionX,projectionY,framebufferWidth,framebufferHeight);
                Vec3d innerB=screenPixelOffset(viewRight,viewUp,normalX,normalY,coreHalfWidth,
                        endDepth,projectionX,projectionY,framebufferWidth,framebufferHeight);
                Vec3d outerA=screenPixelOffset(viewRight,viewUp,normalX,normalY,coreHalfWidth+.65,
                        startDepth,projectionX,projectionY,framebufferWidth,framebufferHeight);
                Vec3d outerB=screenPixelOffset(viewRight,viewUp,normalX,normalY,coreHalfWidth+.65,
                        endDepth,projectionX,projectionY,framebufferWidth,framebufferHeight);
                int transparent=argb&0x00ffffff;
                for(int side:new int[]{-1,1}){
                    Vec3d a=start.add(innerA.multiply(side)),b=end.add(innerB.multiply(side));
                    Vec3d c=end.add(outerB.multiply(side)),d=start.add(outerA.multiply(side));
                    consumer.vertex(entry,(float)a.x,(float)a.y,(float)a.z).color(argb);
                    consumer.vertex(entry,(float)b.x,(float)b.y,(float)b.z).color(argb);
                    consumer.vertex(entry,(float)c.x,(float)c.y,(float)c.z).color(transparent);
                    consumer.vertex(entry,(float)d.x,(float)d.y,(float)d.z).color(transparent);
                }
            }
            Vec3d coreStartCap = crisp ? Vec3d.ZERO : screenPixelOffset(viewRight, viewUp, tangentX, tangentY, coreHalfWidth,
                    startDepth, projectionX, projectionY, framebufferWidth, framebufferHeight);
            Vec3d coreEndCap = crisp ? Vec3d.ZERO : screenPixelOffset(viewRight, viewUp, tangentX, tangentY, coreHalfWidth,
                    endDepth, projectionX, projectionY, framebufferWidth, framebufferHeight);
            renderBeamQuad(consumer, entry, start.subtract(coreStartCap), end.add(coreEndCap),
                    screenPixelOffset(viewRight, viewUp, normalX, normalY, coreHalfWidth,
                            startDepth, projectionX, projectionY, framebufferWidth, framebufferHeight),
                    screenPixelOffset(viewRight, viewUp, normalX, normalY, coreHalfWidth,
                            endDepth, projectionX, projectionY, framebufferWidth, framebufferHeight), argb);
            dirty = true;
        }

        private static Vec3d screenPixelOffset(Vec3d cameraRight, Vec3d cameraUp,
                                               double normalX, double normalY, double halfWidthPixels,
                                               double depth, double projectionX, double projectionY,
                                               int framebufferWidth, int framebufferHeight) {
            double rightUnits = normalX * halfWidthPixels * 2.0D * depth
                    / (framebufferWidth * projectionX);
            double upUnits = normalY * halfWidthPixels * 2.0D * depth
                    / (framebufferHeight * projectionY);
            return cameraRight.multiply(rightUnits).add(cameraUp.multiply(upUnits));
        }

        private static void renderBeamQuad(VertexConsumer consumer, MatrixStack.Entry entry,
                                           Vec3d start, Vec3d end, Vec3d startOffset,
                                           Vec3d endOffset, int argb) {
            Vec3d a = start.add(startOffset);
            Vec3d b = start.subtract(startOffset);
            Vec3d c = end.subtract(endOffset);
            Vec3d d = end.add(endOffset);
            consumer.vertex(entry, (float) a.x, (float) a.y, (float) a.z).color(argb);
            consumer.vertex(entry, (float) b.x, (float) b.y, (float) b.z).color(argb);
            consumer.vertex(entry, (float) c.x, (float) c.y, (float) c.z).color(argb);
            consumer.vertex(entry, (float) d.x, (float) d.y, (float) d.z).color(argb);
        }

        public void flush() {
            if (closed) return;
            try {
                if (dirty) {
                    // Each ESP pipeline already declares NO_DEPTH_TEST and
                    // depthWrite(false). Mutating raw GL state here desynchronised
                    // Minecraft's RenderSystem cache: after one ESP batch the next
                    // module could inherit a stale depth/write state and its final
                    // chunk overlay vanished. Let the render pipelines own all
                    // state transitions so every module is a self-contained pass.
                    drawWithoutFog(immediate);
                    dirty = false;
                }
            } finally {
                releaseBuffer(buffer);
                closed = true;
            }
        }
    }

    private static final class ReusableWorldBatch {
        private final BufferAllocator allocator = new BufferAllocator(512 * 1024); // 512 KiB
        private final VertexConsumerProvider.Immediate immediate = VertexConsumerProvider.immediate(this.allocator);
        private MatrixStack matrices;
        private boolean dirty;

        void begin(MatrixStack matrices) {
            this.matrices = matrices;
            this.dirty = false;
        }

        void renderBox(double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
            renderFilledBox(x1, y1, z1, x2, y2, z2, color);
        }

        void renderFilledBox(double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
            VertexConsumer fillConsumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();

            MatrixStack.Entry entry = matrices.peek();
            float fx1 = (float) x1;
            float fy1 = (float) y1;
            float fz1 = (float) z1;
            float fx2 = (float) x2;
            float fy2 = (float) y2;
            float fz2 = (float) z2;

            fillConsumer.vertex(entry, fx1, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy1, fz2).color(argb);

            fillConsumer.vertex(entry, fx1, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz1).color(argb);

            fillConsumer.vertex(entry, fx1, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz1).color(argb);

            fillConsumer.vertex(entry, fx2, fy1, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy1, fz2).color(argb);

            fillConsumer.vertex(entry, fx1, fy1, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx1, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx1, fy1, fz1).color(argb);

            fillConsumer.vertex(entry, fx2, fy1, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz1).color(argb);
            fillConsumer.vertex(entry, fx2, fy2, fz2).color(argb);
            fillConsumer.vertex(entry, fx2, fy1, fz2).color(argb);
            dirty = true;
        }

        void renderOutlineBox(double x1, double y1, double z1, double x2, double y2, double z2, Color color) {
            double dX = x2 - x1;
            double dY = y2 - y1;
            double dZ = z2 - z1;
            double t = Math.min(0.02, Math.min(dX / 8.0, Math.min(dY / 8.0, dZ / 8.0)));
            if (t <= 0.0) return;

            // 4 bottom edges
            renderFilledBox(x1, y1, z1, x2, y1 + t, z1 + t, color);
            renderFilledBox(x1, y1, z2 - t, x2, y1 + t, z2, color);
            renderFilledBox(x1, y1, z1 + t, x1 + t, y1 + t, z2 - t, color);
            renderFilledBox(x2 - t, y1, z1 + t, x2, y1 + t, z2 - t, color);

            // 4 top edges
            renderFilledBox(x1, y2 - t, z1, x2, y2, z1 + t, color);
            renderFilledBox(x1, y2 - t, z2 - t, x2, y2, z2, color);
            renderFilledBox(x1, y2 - t, z1 + t, x1 + t, y2, z2 - t, color);
            renderFilledBox(x2 - t, y2 - t, z1 + t, x2, y2, z2 - t, color);

            // 4 vertical edges
            renderFilledBox(x1, y1 + t, z1, x1 + t, y2 - t, z1 + t, color);
            renderFilledBox(x2 - t, y1 + t, z1, x2, y2 - t, z1 + t, color);
            renderFilledBox(x1, y1 + t, z2 - t, x1 + t, y2 - t, z2 - t, color);
            renderFilledBox(x2 - t, y1 + t, z2 - t, x2, y2 - t, z2 - t, color);
        }

        void renderSphere(double cx, double cy, double cz, double radius, Color color) {
            VertexConsumer fillConsumer = immediate.getBuffer(NO_DEPTH_FILLED_BOX);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();
            MatrixStack.Entry entry = matrices.peek();
            float fcx = (float) cx, fcy = (float) cy, fcz = (float) cz, fr = (float) radius;
            for (int[] face : ICOSPHERE_FACES) {
                float[] a = ICOSPHERE_VERTS[face[0]];
                float[] b = ICOSPHERE_VERTS[face[1]];
                float[] c = ICOSPHERE_VERTS[face[2]];
                fillConsumer.vertex(entry, fcx + a[0] * fr, fcy + a[1] * fr, fcz + a[2] * fr).color(argb);
                fillConsumer.vertex(entry, fcx + b[0] * fr, fcy + b[1] * fr, fcz + b[2] * fr).color(argb);
                fillConsumer.vertex(entry, fcx + c[0] * fr, fcy + c[1] * fr, fcz + c[2] * fr).color(argb);
                fillConsumer.vertex(entry, fcx + c[0] * fr, fcy + c[1] * fr, fcz + c[2] * fr).color(argb);
            }
            dirty = true;
        }

        void renderLine(Color color, Vec3d start, Vec3d end, float lineWidth) {
            VertexConsumer lineConsumer = immediate.getBuffer(NO_DEPTH_LINES);
            int argb = (color.getAlpha() << 24) | (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue();

            MatrixStack.Entry entry = matrices.peek();
            Vector3f normal = new Vector3f(
                    (float) (end.x - start.x),
                    (float) (end.y - start.y),
                    (float) (end.z - start.z)
            ).normalize();

            float width = Math.max(1.0f, lineWidth);
            lineConsumer.vertex(entry, (float) start.x, (float) start.y, (float) start.z).color(argb).normal(entry, normal).lineWidth(width);
            lineConsumer.vertex(entry, (float) end.x, (float) end.y, (float) end.z).color(argb).normal(entry, normal).lineWidth(width);
            dirty = true;
        }

        void flush() {
            if (!dirty) return;
            drawWithoutFog(immediate);
            dirty = false;
        }
    }
}
