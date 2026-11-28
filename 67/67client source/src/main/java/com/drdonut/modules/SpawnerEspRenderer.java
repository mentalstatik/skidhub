package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.List;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class SpawnerEspRenderer {

    private static final int spawnerColor;

    private static final double rangeRingRadius;

    private SpawnerEspRenderer() {
    }

    public static void renderSpawners(Immediate immediate, MatrixStack context, Vec3d pos, SpawnerNametags spawnerNametags) {
        List<BlockPos> spawners = spawnerNametags.scan.get();
        if (!spawners.isEmpty()) {
            boolean drawRings = spawnerNametags.rangeRing.get();
            boolean drawBoxes = spawnerNametags.box.get();
            boolean drawTracers = spawnerNametags.tracers.get();
            if (drawRings || drawBoxes || drawTracers) {
                for (BlockPos spawnerPos : spawners) {
                    if (drawBoxes) {
                        WorldGeometryRenderer.outline(immediate, context, pos, spawnerPos.getX(), spawnerPos.getY(), spawnerPos.getZ(), spawnerPos.getX() + 1, spawnerPos.getY() + 1, spawnerPos.getZ() + 1, -24576, 1.0F);
                    }
                    if (drawRings) {
                        WorldGeometryRenderer.ring(immediate, context, pos, spawnerPos.getX() + 0.5, spawnerPos.getY() + 0.5, spawnerPos.getZ() + 0.5, 16.0, 48, ArgbColorMath.withAlpha(-24576, 0.6F), 2.0F);
                    }
                    if (drawTracers) {
                        TracerRenderer.add(spawnerPos.getX() + 0.5, spawnerPos.getY() + 0.5, spawnerPos.getZ() + 0.5, -1258315776, 1.0F, 0.0F);
                    }
                }
                WorldGeometryRenderer.flush(immediate);
            }
        }
    }

    static {
        rangeRingRadius = 16.0;
        spawnerColor = -24576;
    }
}
