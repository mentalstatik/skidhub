package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class BlockEntityEspRenderer {

    private static final double boxExpansion;

    private BlockEntityEspRenderer() {
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, BlockEntityEsp blockEntityEsp) {
        Collection<TrackedBlockEntity> entries = blockEntityEsp.entries();
        if (!entries.isEmpty()) {
            MinecraftClient client = MinecraftClient.getInstance();
            ClientWorld world = client.world;
            ClientPlayerEntity entity = client.player;
            if (world != null && entity != null) {
                boolean fullMode = blockEntityEsp.mode.is("Full");
                int maxAlpha = Math.clamp(blockEntityEsp.highlightAlpha.getInt(), 0, 255);
                boolean showGhosts = blockEntityEsp.showGhosts.get();
                int ghostTint = blockEntityEsp.ghostTint.get();
                double range = blockEntityEsp.range.get();
                double rangeSquared = range * range;
                boolean tracers = blockEntityEsp.tracers.get();
                for (TrackedBlockEntity trackedBlockEntity : entries) {
                    String typeKey = trackedBlockEntity.typeKey();
                    if (blockEntityEsp.blockEntities.isEnabled(typeKey)) {
                        BlockPos blockPos = trackedBlockEntity.pos();
                        if (!(entity.squaredDistanceTo(blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5) > rangeSquared)) {
                            boolean chunkLoaded = world.getChunkManager().isChunkLoaded(blockPos.getX() >> 4, blockPos.getZ() >> 4);
                            boolean missing = !chunkLoaded || world.getBlockEntity(blockPos) == null;
                            if (!missing || showGhosts) {
                                int baseColor = displayColor(blockEntityEsp.blockEntities.color(typeKey), missing, ghostTint);
                                int rgb = baseColor & 16777215;
                                int fillColor = rgb | Math.min(maxAlpha, baseColor >>> 24) << 24;
                                if (fullMode) {
                                    WorldGeometryRenderer.fill(immediate, context, pos, blockPos.getX() - 0.002, blockPos.getY() - 0.002, blockPos.getZ() - 0.002, blockPos.getX() + 1 + 0.002, blockPos.getY() + 1 + 0.002, blockPos.getZ() + 1 + 0.002, fillColor);
                                } else {
                                    WorldGeometryRenderer.outline(immediate, context, pos, blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockPos.getX() + 1, blockPos.getY() + 1, blockPos.getZ() + 1, fillColor, 1.0F);
                                }
                                if (tracers) {
                                    TracerRenderer.add(blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5, -1275068416 | rgb, 1.0F, (float) range);
                                }
                            }
                        }
                    }
                }
                WorldGeometryRenderer.flush(immediate);
            }
        }
    }

    private static int displayColor(int baseColor, boolean present, int tint) {
        int rgb = baseColor & 16777215;
        int baseAlpha = baseColor >>> 24;
        if (baseAlpha == 0) {
            baseAlpha = 200;
        }
        if (!present) {
            return baseAlpha << 24 | rgb;
        }
        int baseRed = rgb >> 16 & 0xFF;
        int baseGreen = rgb >> 8 & 0xFF;
        int baseBlue = rgb & 0xFF;
        int tintRed = tint >> 16 & 0xFF;
        int tintGreen = tint >> 8 & 0xFF;
        int tintBlue = tint & 0xFF;
        int tintAlpha = tint >>> 24;
        if (tintAlpha == 0) {
            tintAlpha = 160;
        }
        return Math.min(baseAlpha, tintAlpha) << 24 | (baseRed + tintRed) / 2 << 16 | (baseGreen + tintGreen) / 2 << 8 | (baseBlue + tintBlue) / 2;
    }

    static {
        boxExpansion = 0.002;
    }
}
