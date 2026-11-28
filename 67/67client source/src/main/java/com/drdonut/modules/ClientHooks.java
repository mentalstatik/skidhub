package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public final class ClientHooks {

    private static boolean initialized;

    private ClientHooks() {
    }

    public static void init() {
        if (!initialized) {
            initialized = true;
            WorldRenderEvents.END_MAIN.register(ClientHooks::render);
        }
    }

    private static void render(WorldRenderContext worldRenderContext) {
        TracerRenderer.newFrame();
        ModuleManager moduleManager = SixSevenClient.modules();
        MatrixStack context = worldRenderContext.matrices();
        if (moduleManager != null && context != null && worldRenderContext.consumers() instanceof Immediate immediate) {
            Vec3d pos = worldRenderContext.worldState().cameraRenderState.pos;
            if (moduleManager.clusterEsp != null && moduleManager.clusterEsp.isEnabled()) {
                ClusterEspRenderer.render(immediate, context, pos, moduleManager.clusterEsp);
            }
            if (moduleManager.susChunkFinder != null && moduleManager.susChunkFinder.isEnabled()) {
                SusChunkRenderer.render(immediate, context, pos, moduleManager.susChunkFinder);
            }
            if (moduleManager.chunkFinder != null && moduleManager.chunkFinder.isEnabled()) {
                ChunkFinderRenderer.render(immediate, context, pos, moduleManager.chunkFinder);
            }
            if (moduleManager.storageEsp != null && moduleManager.storageEsp.isEnabled()) {
                StorageEspScanner.render(immediate, context, pos, moduleManager.storageEsp);
            }
            if (moduleManager.blockEsp != null && moduleManager.blockEsp.isEnabled()) {
                BlockEspScanner.render(immediate, context, pos, moduleManager.blockEsp);
            }
            if (moduleManager.blockEntityEsp != null && moduleManager.blockEntityEsp.isEnabled()) {
                BlockEntityEspRenderer.render(immediate, context, pos, moduleManager.blockEntityEsp);
            }
            if (moduleManager.spawnerNametags != null && moduleManager.spawnerNametags.isEnabled()) {
                SpawnerEspRenderer.renderSpawners(immediate, context, pos, moduleManager.spawnerNametags);
            }
            if (moduleManager.debugHoleEsp != null && moduleManager.debugHoleEsp.isEnabled()) {
                HoleEspScanner.render(immediate, context, pos, moduleManager.debugHoleEsp);
            }
            if (moduleManager.playerEsp != null && moduleManager.playerEsp.isEnabled()) {
                EntityEspRenderer.renderPlayers(immediate, context, pos, moduleManager.playerEsp);
            }
            if (moduleManager.mobEsp != null && moduleManager.mobEsp.isEnabled()) {
                EntityEspRenderer.renderMobs(immediate, context, pos, moduleManager.mobEsp);
            }
            if (moduleManager.jumpCircles != null && moduleManager.jumpCircles.isEnabled()) {
                JumpCirclesRenderer.render(immediate, context, pos, moduleManager.jumpCircles);
            }
            if (moduleManager.hitParticles != null && moduleManager.hitParticles.isEnabled()) {
                HitParticlesRenderer.render(immediate, context, pos, moduleManager.hitParticles);
            }
            if (moduleManager.customAccessories != null && moduleManager.customAccessories.isEnabled()) {
                CustomAccessoriesRenderer.render(immediate, context, pos, moduleManager.customAccessories);
            }
        }
    }
}
