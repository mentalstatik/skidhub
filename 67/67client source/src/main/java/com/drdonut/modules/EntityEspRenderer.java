package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class EntityEspRenderer {

    private EntityEspRenderer() {
    }

    public static void renderPlayers(Immediate immediate, MatrixStack context, Vec3d pos, PlayerEsp playerEsp) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        if (world != null && client.player != null) {
            int color = playerEsp.color.get();
            boolean glowMode = playerEsp.style.is("Glow");
            boolean boxMode = playerEsp.style.is("Box");
            float tickProgress = client.getRenderTickCounter().getTickProgress(false);
            boolean tracers = playerEsp.tracers.get();
            for (AbstractClientPlayerEntity abstractClientPlayerEntity : world.getPlayers()) {
                if (abstractClientPlayerEntity != client.player && abstractClientPlayerEntity.isAlive() && !abstractClientPlayerEntity.isSpectator()) {
                    Box bounds = interpolatedBounds(abstractClientPlayerEntity, tickProgress);
                    box(immediate, context, pos, bounds, color, boxMode, glowMode);
                    if (tracers) {
                        addTracer(bounds, color);
                    }
                }
            }
            WorldGeometryRenderer.flush(immediate);
        }
    }

    public static void renderMobs(Immediate immediate, MatrixStack context, Vec3d pos, MobEsp mobEsp) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        if (world != null) {
            int hostileColor = mobEsp.hostile.get();
            int passiveColor = mobEsp.passive.get();
            boolean includePassive = mobEsp.passiveToo.get();
            float tickProgress = client.getRenderTickCounter().getTickProgress(false);
            boolean tracers = mobEsp.tracers.get();
            for (Entity entity : world.getEntities()) {
                if (entity instanceof MobEntity && entity.isAlive()) {
                    boolean hostile = entity instanceof Monster;
                    if (hostile || includePassive) {
                        int color = hostile ? hostileColor : passiveColor;
                        Box bounds = interpolatedBounds(entity, tickProgress);
                        box(immediate, context, pos, bounds, color, false, false);
                        if (tracers) {
                            addTracer(bounds, color);
                        }
                    }
                }
            }
            WorldGeometryRenderer.flush(immediate);
        }
    }

    private static Box interpolatedBounds(Entity entity, float tickProgress) {
        Vec3d lerped = entity.getLerpedPos(tickProgress);
        return entity.getBoundingBox().offset(lerped.x - entity.getX(), lerped.y - entity.getY(), lerped.z - entity.getZ());
    }

    private static void box(Immediate immediate, MatrixStack context, Vec3d pos, Box bounds, int color, boolean boxMode, boolean glowMode) {
        if (boxMode || glowMode) {
            WorldGeometryRenderer.fill(immediate, context, pos, bounds.minX, bounds.minY, bounds.minZ, bounds.maxX, bounds.maxY, bounds.maxZ, ArgbColorMath.withAlpha(color, glowMode ? 0.18F : 0.3F));
        }
        int passCount = glowMode ? 3 : (boxMode ? 2 : 1);
        for (int index = 0; index < passCount; index++) {
            double expand = index * 0.0025;
            WorldGeometryRenderer.outline(immediate, context, pos, bounds.minX - expand, bounds.minY - expand, bounds.minZ - expand, bounds.maxX + expand, bounds.maxY + expand, bounds.maxZ + expand, color, 1.0F);
        }
    }

    private static void addTracer(Box bounds, int color) {
        int alpha = color >>> 24;
        if (alpha == 0) {
            color |= -16777216;
        }
        TracerRenderer.add((bounds.minX + bounds.maxX) * 0.5, (bounds.minY + bounds.maxY) * 0.5, (bounds.minZ + bounds.maxZ) * 0.5, color, 1.0F, 0.0F);
    }
}
