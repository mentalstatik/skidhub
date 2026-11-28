package com.drdonut.mixin;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class SignScreenGuardMixin {

    private static final boolean DEBUG = Boolean.getBoolean("sixseven.sus.debug");

    private static final Logger LOGGER = LoggerFactory.getLogger("67Client");

    private static final long OPEN_DEBOUNCE_NANOS = 500_000_000L;

    private static final long CLOSE_DEBOUNCE_NANOS = 800_000_000L;

    private static final long SPAWN_WINDOW_NANOS = 8_000_000_000L;

    private static volatile long spawnNanos = Long.MIN_VALUE;

    private static volatile long lastPacketNanos;

    @Inject(method = "method_11130", at = @At("HEAD"))
    private void sixsevenclient$guardSpawn(CallbackInfo ci) {
        spawnNanos = System.nanoTime();
        if (DEBUG) {
            LOGGER.info("[signguard] player respawn at t=0");
        }
    }

    @Inject(method = "method_11120", at = @At("HEAD"))
    private void sixsevenclient$guardJoin(CallbackInfo ci) {
        spawnNanos = System.nanoTime();
        if (DEBUG) {
            LOGGER.info("[signguard] game join at t=0");
        }
    }

    @Inject(method = "method_11108", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$guardSignOpen(CallbackInfo ci) {
        long now = System.nanoTime();
        boolean followup = now - lastPacketNanos <= OPEN_DEBOUNCE_NANOS;
        boolean duringSpawn = now - spawnNanos <= SPAWN_WINDOW_NANOS;
        boolean cancel = followup || duringSpawn;
        if (DEBUG) {
            LOGGER.info("[signguard] SignEditorOpen t={}ms gap={}ms -> {}", (now - spawnNanos) / 1000000L, (now - lastPacketNanos) / 1000000L, cancel ? "CANCEL" : "ADMIT");
        }
        if (cancel) {
            ci.cancel();
        }
        lastPacketNanos = now;
    }

    @Inject(method = "method_11102", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$guardCloseScreen(CallbackInfo ci) {
        long now = System.nanoTime();
        boolean followup = now - lastPacketNanos <= CLOSE_DEBOUNCE_NANOS;
        boolean duringSpawn = now - spawnNanos <= SPAWN_WINDOW_NANOS;
        boolean cancel = followup || duringSpawn;
        if (DEBUG) {
            LOGGER.info("[signguard] CloseScreen t={}ms gap={}ms -> {}", (now - spawnNanos) / 1000000L, (now - lastPacketNanos) / 1000000L, cancel ? "CANCEL" : "ADMIT");
        }
        if (cancel) {
            ci.cancel();
        }
        lastPacketNanos = now;
    }
}
