package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.BlockEntityEsp;
import com.drdonut.modules.ClusterEsp;
import com.drdonut.modules.ServerTpsTracker;
import com.drdonut.modules.SpawnerProtect;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPacketListenerMixin {

    @Inject(method = "method_11079", at = @At("HEAD"))
    private void sixsevenclient$trackTps(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) {
        ServerTpsTracker.onTimePacket();
    }

    @Inject(method = "method_45730", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$fakeCommands(String command, CallbackInfo ci) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules != null) {
            try {
                if (modules.fakePay != null && modules.fakePay.tryIntercept(command)) {
                    ci.cancel();
                    return;
                }
                if (modules.fakeStats != null && modules.fakeStats.tryInterceptBalance(command)) {
                    ci.cancel();
                }
            } catch (Exception exception) {
            }
        }
    }

    @Inject(method = "method_11128", at = @At("TAIL"))
    private void sixsevenclient$blockEntityChunk(ChunkDataS2CPacket packet, CallbackInfo ci) {
        ClusterEsp cluster = clusterEsp();
        if (cluster != null && cluster.isEnabled()) {
            cluster.onChunkData(packet.getChunkX(), packet.getChunkZ());
        }
        BlockEntityEsp module = module();
        if (module != null && module.isEnabled() && module.chunkPacketsEnabled()) {
            try {
                packet.getChunkData().getBlockEntities(packet.getChunkX(), packet.getChunkZ()).accept((pos, type, tag) -> module.record(pos, type));
            } catch (Exception exception2) {
            }
        }
    }

    @Inject(method = "method_11094", at = @At("TAIL"))
    private void sixsevenclient$blockEntityUpdate(BlockEntityUpdateS2CPacket packet, CallbackInfo ci) {
        BlockEntityEsp module = module();
        if (module != null && module.isEnabled() && module.beUpdatePacketsEnabled()) {
            try {
                module.record(packet.getPos(), packet.getBlockEntityType());
            } catch (Exception exception3) {
            }
        }
    }

    private static BlockEntityEsp module() {
        ModuleManager modules = SixSevenClient.modules();
        return modules != null ? modules.blockEntityEsp : null;
    }

    private static SpawnerProtect spawnerProtect() {
        ModuleManager modules = SixSevenClient.modules();
        return modules != null ? modules.spawnerProtect : null;
    }

    private static ClusterEsp clusterEsp() {
        ModuleManager modules = SixSevenClient.modules();
        return modules != null ? modules.clusterEsp : null;
    }

    @Inject(method = "method_11107", at = @At("TAIL"))
    private void sixsevenclient$clusterEspChunkUnload(UnloadChunkS2CPacket packet, CallbackInfo ci) {
        ClusterEsp cluster = clusterEsp();
        if (cluster != null) {
            cluster.onChunkUnload(packet.comp_1726().x, packet.comp_1726().z);
        }
    }

    @Inject(method = "method_11116", at = @At("HEAD"))
    private void sixsevenclient$spawnerProtectDestruction(BlockBreakingProgressS2CPacket packet, CallbackInfo ci) {
        SpawnerProtect sp = spawnerProtect();
        if (sp != null && sp.isEnabled() && MinecraftClient.getInstance().isOnThread()) {
            try {
                sp.onBlockDestructionPacket(packet.getEntityId(), packet.getPos());
            } catch (Exception exception4) {
            }
        }
    }

    @Inject(method = "method_11136", at = @At("HEAD"))
    private void sixsevenclient$spawnerProtectBlockUpdate(BlockUpdateS2CPacket packet, CallbackInfo ci) {
        if (MinecraftClient.getInstance().isOnThread()) {
            ClusterEsp cluster = clusterEsp();
            if (cluster != null && cluster.isEnabled()) {
                cluster.onBlockUpdate(packet.getPos());
            }
            SpawnerProtect sp = spawnerProtect();
            if (sp != null && sp.isEnabled() && sp.detectBlockUpdatesEnabled()) {
                try {
                    sp.onServerBlockUpdate(packet.getPos(), packet.getState(), false);
                } catch (Exception exception5) {
                }
            }
        }
    }

    @Inject(method = "method_11100", at = @At("HEAD"))
    private void sixsevenclient$spawnerProtectSectionUpdate(ChunkDeltaUpdateS2CPacket packet, CallbackInfo ci) {
        if (MinecraftClient.getInstance().isOnThread()) {
            ClusterEsp cluster = clusterEsp();
            SpawnerProtect sp = spawnerProtect();
            boolean clusterEnabled = cluster != null && cluster.isEnabled();
            boolean spawnerEnabled = sp != null && sp.isEnabled() && sp.detectBlockUpdatesEnabled();
            if (clusterEnabled || spawnerEnabled) {
                try {
                    boolean[] clusterQueued = new boolean[] { false };
                    packet.visitUpdates((pos, state) -> {
                        if (clusterEnabled && !clusterQueued[0]) {
                            cluster.onBlockUpdate(pos);
                            clusterQueued[0] = true;
                        }
                        if (spawnerEnabled) {
                            sp.onServerBlockUpdate(pos, state, true);
                        }
                    });
                } catch (Exception exception6) {
                }
            }
        }
    }
}
