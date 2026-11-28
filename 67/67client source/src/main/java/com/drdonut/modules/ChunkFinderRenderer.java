package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public final class ChunkFinderRenderer {

    private static final float OVERLAY_Y;

    private static final int FILL_ALPHA;

    private ChunkFinderRenderer() {
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d cameraPos, ChunkFinder chunkFinder) {
        if (!chunkFinder.flaggedChunks().isEmpty()) {
            int accentColor = SixSevenClient.themes().current().accent();
            int fillColor = ArgbColorMath.withAlpha(ArgbColorMath.darken(accentColor, 0.58F), 190);
            int edgeColor = ArgbColorMath.withAlpha(accentColor, 255);
            for (long chunkKey : chunkFinder.flaggedChunks()) {
                double minX = ChunkPos.getPackedX(chunkKey) * 16.0;
                double minZ = ChunkPos.getPackedZ(chunkKey) * 16.0;
                double maxX = minX + 16.0;
                double maxZ = minZ + 16.0;
                FlatWorldRenderUtil.fillQuad(immediate, context, cameraPos, minX, minZ, maxX, maxZ, 55.0, fillColor);
                FlatWorldRenderUtil.edge(immediate, context, cameraPos, minX, minZ, maxX, minZ, 55.0, edgeColor, 2.0F);
                FlatWorldRenderUtil.edge(immediate, context, cameraPos, maxX, minZ, maxX, maxZ, 55.0, edgeColor, 2.0F);
                FlatWorldRenderUtil.edge(immediate, context, cameraPos, maxX, maxZ, minX, maxZ, 55.0, edgeColor, 2.0F);
                FlatWorldRenderUtil.edge(immediate, context, cameraPos, minX, maxZ, minX, minZ, 55.0, edgeColor, 2.0F);
            }
            FlatWorldRenderUtil.flush(immediate);
        }
    }

    static {
        FILL_ALPHA = 190;
        OVERLAY_Y = 55.0F;
    }
}
