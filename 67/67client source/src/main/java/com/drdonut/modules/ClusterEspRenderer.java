package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3fc;

public final class ClusterEspRenderer {

    private static final double CHUNK_OVERLAY_Y;

    private static final double CHUNK_OVERLAY_THICKNESS;

    private static final int CLUSTER_COLOR_RGB;

    private static final int MAX_BLOCKS_PER_CHUNK;

    private static final int MAX_TRACERS;

    private ClusterEspRenderer() {
    }

    public static void reset() {
    }

    public static void render(Immediate immediate, MatrixStack matrices, Vec3d cameraPos, ClusterEsp clusterEsp) {
        Map<Long, Set<BlockPos>> detections = clusterEsp.detections();
        if (!detections.isEmpty()) {
            MinecraftClient client = MinecraftClient.getInstance();
            Camera camera = client.gameRenderer.getCamera();
            Vector3fc horizontalPlane = camera.getHorizontalPlane();
            Vec3d lookDirection = new Vec3d(horizontalPlane.x(), horizontalPlane.y(), horizontalPlane.z());
            boolean onlyLooking = clusterEsp.onlyLookingDirection.get();
            boolean renderOverlay = clusterEsp.renderChunkOverlay.get();
            boolean showTracers = clusterEsp.showTracers.get();
            int espColor = withAlpha(clusterEsp.espAlpha.getInt());
            int chunkColor = withAlpha(clusterEsp.chunkAlpha.getInt());
            int tracerColor = withAlpha(clusterEsp.tracerAlpha.getInt());
            int tracerCount = 0;
            for (Entry<Long, Set<BlockPos>> chunkEntry : detections.entrySet()) {
                long chunkKey = chunkEntry.getKey();
                Set<BlockPos> blocks = chunkEntry.getValue();
                if (blocks != null && !blocks.isEmpty()) {
                    ChunkPos chunkPos = new ChunkPos(chunkKey);
                    if (renderOverlay && clusterEsp.isMarked(chunkKey)) {
                        double centerX = chunkPos.getCenterX();
                        double centerZ = chunkPos.getCenterZ();
                        if (!onlyLooking || inFront(lookDirection, centerX - cameraPos.x, 55.0 - cameraPos.y, centerZ - cameraPos.z)) {
                            double minX = chunkPos.getStartX();
                            double minZ = chunkPos.getStartZ();
                            double maxX = chunkPos.getEndX() + 1.0;
                            double maxZ = chunkPos.getEndZ() + 1.0;
                            WorldGeometryRenderer.fill(immediate, matrices, cameraPos, minX, 55.0, minZ, maxX, 55.05, maxZ, chunkColor);
                            WorldGeometryRenderer.outline(immediate, matrices, cameraPos, minX, 55.0, minZ, maxX, 55.05, maxZ, chunkColor, 1.5F);
                        }
                    }
                    int blockCount = 0;
                    for (BlockPos blockPos : blocks) {
                        if (blockCount >= 400) {
                            break;
                        }
                        double blockCenterX = blockPos.getX() + 0.5;
                        double blockCenterY = blockPos.getY() + 0.5;
                        double blockCenterZ = blockPos.getZ() + 0.5;
                        if (!onlyLooking || inFront(lookDirection, blockCenterX - cameraPos.x, blockCenterY - cameraPos.y, blockCenterZ - cameraPos.z)) {
                            blockCount++;
                            WorldGeometryRenderer.outline(immediate, matrices, cameraPos, blockPos.getX() + 0.0625, blockPos.getY(), blockPos.getZ() + 0.0625, blockPos.getX() + 0.9375, blockPos.getY() + 0.875, blockPos.getZ() + 0.9375, espColor, 1.0F);
                            WorldGeometryRenderer.fill(immediate, matrices, cameraPos, blockPos.getX() + 0.0625, blockPos.getY(), blockPos.getZ() + 0.0625, blockPos.getX() + 0.9375, blockPos.getY() + 0.875, blockPos.getZ() + 0.9375, espColor);
                            if (showTracers && tracerCount++ < 80) {
                                TracerRenderer.add(blockCenterX, blockCenterY, blockCenterZ, tracerColor, 1.0F, 0.0F);
                            }
                        }
                    }
                }
            }
            WorldGeometryRenderer.flush(immediate);
        }
    }

    public static void renderHud(NanoVGRenderer renderer, ClusterEsp clusterEsp) {
        String label = "[Cluster ESP] ";
        float x = 10.0F;
        float y = 16.0F;
        float fontSize = 13.0F;
        renderer.text(label, x, y, fontSize, -4954881);
        renderer.text(clusterEsp.geodeCount() + " geodes", x + renderer.textWidth(label, fontSize), y, fontSize, -1);
    }

    private static boolean inFront(Vec3d lookDirection, double dx, double dy, double dz) {
        return lookDirection.x * dx + lookDirection.y * dy + lookDirection.z * dz > 0.0;
    }

    private static int withAlpha(int alpha) {
        return Math.clamp(alpha, 0, 255) << 24 | 11822335;
    }

    static {
        MAX_TRACERS = 80;
        MAX_BLOCKS_PER_CHUNK = 400;
        CLUSTER_COLOR_RGB = 11822335;
        CHUNK_OVERLAY_THICKNESS = 0.05;
        CHUNK_OVERLAY_Y = 55.0;
    }
}
