package com.zenya.presence;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.zenya.BuildConfig;
import com.zenya.ZenyaClient;
import com.zenya.module.modules.client.ZenyaPlus;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;

/** Authenticated publication and independent read-only discovery, scoped to one server session. */
public final class FrostPresenceService {
    public static final FrostPresenceService INSTANCE = new FrostPresenceService();
    private final ExecutorService executor;
    private final HttpClient http;
    private final ScheduledExecutorService scheduler;
    private volatile String serverHash, sessionToken;
    private volatile UUID localUuid;
    private volatile long generation, nextRetryMillis, lastUsersSuccess;
    private volatile String status = "Join a multiplayer server";
    private volatile boolean usersAvailable;
    private volatile String verificationStatus = "Local verification pending";
    private final java.util.concurrent.atomic.AtomicLong lookupSequence = new java.util.concurrent.atomic.AtomicLong();
    private ScheduledFuture<?> syncTask;
    private int failures;

    private FrostPresenceService() {
        if (BuildConfig.AUTH_ENABLED) {
            executor = Executors.newFixedThreadPool(2, daemonFactory("Frost Presence HTTP"));
            http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).executor(executor).build();
            scheduler = Executors.newSingleThreadScheduledExecutor(daemonFactory("Frost Presence timer"));
        } else {
            executor = null;
            http = null;
            scheduler = null;
            status = "Offline development mode";
        }
    }
    public String status() { return status; }
    public boolean usersAvailable() { return usersAvailable; }
    /** Number of Frost+ clients currently visible on this Minecraft server. */
    public int onlineCount() { return FrostUserManager.snapshot().size(); }

    public void tick(MinecraftClient mc) {
        if (!BuildConfig.AUTH_ENABLED) {
            stop(false);
            status = "Offline development mode";
            return;
        }
        if (mc == null || mc.player == null || mc.world == null || mc.isInSingleplayer()
                || !ZenyaPlus.frostPresenceEnabled() || !FrostPresenceConfig.configured()) {
            if (serverHash != null) stop(true);
            status = !ZenyaPlus.frostPresenceEnabled() ? "Frost Presence is disabled"
                    : !FrostPresenceConfig.configured() ? "Presence service is not configured" : "Join a multiplayer server";
            return;
        }
        var entry = mc.getCurrentServerEntry();
        if (entry == null || entry.address == null || entry.address.isBlank()) return;
        String hash = hashServer(entry.address);
        UUID uuid = mc.player.getUuid();
        if (!hash.equals(serverHash) || !uuid.equals(localUuid)) {
            stop(true);
            serverHash = hash;
            localUuid = uuid;
            long epoch = generation;
            status = "Connecting to Frost Presence...";
            // Viewing other users must not depend on our own Mojang proof succeeding.
            syncUsers(epoch, hash);
            synchronized (this) {
                if (scheduler != null) {
                    syncTask = scheduler.scheduleWithFixedDelay(() -> syncCycle(epoch, hash), 5, 10, TimeUnit.SECONDS);
                }
            }
            startJoin(mc);
        } else if (sessionToken == null && System.currentTimeMillis() >= nextRetryMillis) startJoin(mc);
        // Our own running client is known locally, even while remote verification is pending.
        FrostUserManager.addUser(uuid);
        if (lastUsersSuccess != 0 && System.currentTimeMillis() - lastUsersSuccess > 75_000) {
            FrostUserManager.updateUsers(Set.of(uuid));
            usersAvailable = false;
        }
    }

    public void settingDisabled() { stop(BuildConfig.AUTH_ENABLED); }
    public void shutdown() {
        stop(BuildConfig.AUTH_ENABLED);
        if (scheduler != null) scheduler.shutdownNow();
        if (executor != null) executor.shutdown();
    }

    private synchronized void startJoin(MinecraftClient mc) {
        if (!BuildConfig.AUTH_ENABLED || serverHash == null || sessionToken != null || System.currentTimeMillis() < nextRetryMillis) return;
        nextRetryMillis = Long.MAX_VALUE;
        long epoch = generation;
        String hash = serverHash;
        UUID uuid = localUuid;
        String username = mc.player.getGameProfile().name();
        // Capture on the client thread; never print credentials or send them to the Worker.
        String accessToken = mc.getSession().getAccessToken();
        post("/api/presence/challenge", json("uuid", uuid.toString(), "username", username, "serverHash", hash))
                .thenCompose(response -> {
                    if (!current(epoch, hash)) return CompletableFuture.failedFuture(new IllegalStateException("stale session"));
                    String challenge = field(response, "challenge");
                    if (challenge == null || challenge.isBlank()) return CompletableFuture.failedFuture(new IllegalStateException("missing challenge"));
                    return authenticate(uuid, accessToken, challenge).thenCompose(ignored -> {
                        if (!current(epoch, hash)) return CompletableFuture.failedFuture(new IllegalStateException("stale session"));
                        String version = FabricLoader.getInstance().getModContainer("frost")
                                .map(c -> c.getMetadata().getVersion().getFriendlyString()).orElse("unknown");
                        JsonObject body = json("uuid", uuid.toString(), "username", username, "serverHash", hash,
                                "challenge", challenge, "clientVersion", version);
                        body.addProperty("protocol", FrostPresenceConfig.FROST_PRESENCE_PROTOCOL);
                        return post("/api/presence/join", body);
                    });
                }).whenComplete((response, error) -> {
                    synchronized (this) {
                        if (!current(epoch, hash)) return;
                        if (error != null) { failedJoin(error); return; }
                        String token = field(response, "sessionToken");
                        if (token == null || token.length() < 24) { failedJoin(new IllegalStateException("Missing session token")); return; }
                        sessionToken = token;
                        failures = 0;
                        nextRetryMillis = 0;
                        verificationStatus = "Frost+ presence verified";
                        status = "Connected - " + verificationStatus;
                    }
                    syncUsers(epoch, hash);
                });
    }

    private CompletableFuture<String> authenticate(UUID uuid, String token, String challenge) {
        if (!BuildConfig.AUTH_ENABLED) return CompletableFuture.failedFuture(new IllegalStateException("offline development mode"));
        var body = json("accessToken", token, "selectedProfile", uuid.toString().replace("-", ""), "serverId", challenge);
        var request = HttpRequest.newBuilder(URI.create("https://sessionserver.mojang.com/session/minecraft/join"))
                .timeout(Duration.ofSeconds(8)).header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString())).build();
        return send(request);
    }

    private void syncCycle(long epoch, String hash) {
        if (!BuildConfig.AUTH_ENABLED) return;
        if (!current(epoch, hash)) return;
        syncUsers(epoch, hash);
        String token = sessionToken;
        UUID uuid = localUuid;
        if (token == null || uuid == null) return;
        post("/api/presence/heartbeat", json("uuid", uuid.toString(), "serverHash", hash, "sessionToken", token))
                .whenComplete((response, error) -> {
                    synchronized (this) {
                        if (!current(epoch, hash) || !Objects.equals(token, sessionToken)) return;
                        if (error != null) {
                            sessionToken = null;
                            failedJoin(error);
                        }
                    }
                });
    }

    private void syncUsers(long epoch, String hash) {
        if (!BuildConfig.AUTH_ENABLED) return;
        if (!current(epoch, hash)) return;
        long sequence = lookupSequence.incrementAndGet();
        send(HttpRequest.newBuilder(uri("/api/presence/users/" + hash)).timeout(Duration.ofSeconds(8)).GET().build())
                .thenApply(FrostPresenceService::parseUsers)
                .whenComplete((returned, error) -> MinecraftClient.getInstance().execute(() -> {
                    if (!current(epoch, hash) || sequence != lookupSequence.get()) return;
                    if (error != null) {
                        status = "Presence lookup unavailable - retrying";
                        if (System.currentTimeMillis() - lastUsersSuccess > 75_000) {
                            usersAvailable = false;
                            FrostUserManager.updateUsers(localUuid == null ? Set.of() : Set.of(localUuid));
                        }
                        return;
                    }
                    // Keep the authenticated snapshot: tab packets may arrive after this response.
                    Set<UUID> snapshot = new HashSet<>(returned);
                    if (localUuid != null) snapshot.add(localUuid);
                    FrostUserManager.updateUsers(snapshot);
                    lastUsersSuccess = System.currentTimeMillis();
                    usersAvailable = true;
                    status = sessionToken == null ? "Lookup connected - " + verificationStatus : "Connected - Frost+ presence verified";
                }));
    }

    public static Set<UUID> parseUsers(String response) {
        var array = JsonParser.parseString(response).getAsJsonObject().getAsJsonArray("users");
        if (array == null) throw new IllegalArgumentException("Missing users array");
        Set<UUID> users = new HashSet<>();
        for (var entry : array) {
            if (users.size() >= 256) break;
            try { users.add(UUID.fromString(entry.getAsString())); } catch (RuntimeException ignored) {}
        }
        return users;
    }

    private boolean current(long epoch, String hash) { return generation == epoch && Objects.equals(hash, serverHash); }
    private synchronized void failedJoin(Throwable error) {
        failures = Math.min(8, failures + 1);
        nextRetryMillis = System.currentTimeMillis() + Math.min(120_000L, 5_000L << Math.min(5, failures - 1));
        Throwable cause = error;
        while (cause.getCause() != null) cause = cause.getCause();
        verificationStatus = cause instanceof PresenceHttpException failure
                ? failure.stage + " failed (HTTP " + failure.code + ") - retrying"
                : "Local verification unavailable - retrying";
        status = verificationStatus;
    }
    private synchronized void stop(boolean leave) {
        String hash = serverHash, token = sessionToken;
        UUID uuid = localUuid;
        generation++;
        serverHash = sessionToken = null;
        localUuid = null;
        nextRetryMillis = lastUsersSuccess = 0;
        usersAvailable = false;
        lookupSequence.incrementAndGet();
        verificationStatus = "Local verification pending";
        failures = 0;
        if (syncTask != null) { syncTask.cancel(false); syncTask = null; }
        FrostUserManager.clear();
        if (leave && BuildConfig.AUTH_ENABLED && hash != null && token != null && uuid != null) {
            post("/api/presence/leave", json("uuid", uuid.toString(), "serverHash", hash, "sessionToken", token)).exceptionally(ignored -> null);
        }
    }
    private CompletableFuture<String> post(String path, JsonObject body) {
        if (!BuildConfig.AUTH_ENABLED) return CompletableFuture.failedFuture(new IllegalStateException("offline development mode"));
        return send(HttpRequest.newBuilder(uri(path)).timeout(Duration.ofSeconds(8)).header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString())).build());
    }
    private CompletableFuture<String> send(HttpRequest request) {
        if (!BuildConfig.AUTH_ENABLED || http == null) return CompletableFuture.failedFuture(new IllegalStateException("offline development mode"));
        return http.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenApply(response -> {
            if (response.statusCode() < 200 || response.statusCode() >= 300) throw new CompletionException(new PresenceHttpException(request.uri().getHost().equals("sessionserver.mojang.com") ? "Minecraft login verification" : "Frost " + request.uri().getPath().substring(request.uri().getPath().lastIndexOf('/') + 1), response.statusCode()));
            if (response.body().length() > 1_000_000) throw new CompletionException(new IllegalStateException("oversized response"));
            return response.body();
        });
    }
    private static final class PresenceHttpException extends RuntimeException {
        final String stage;
        final int code;
        PresenceHttpException(String stage, int code) { super(stage + " HTTP " + code); this.stage = stage; this.code = code; }
    }
    private URI uri(String path) { return URI.create(FrostPresenceConfig.PRESENCE_API + path); }
    private static JsonObject json(String... pairs) {
        JsonObject result = new JsonObject();
        for (int i = 0; i + 1 < pairs.length; i += 2) result.addProperty(pairs[i], pairs[i + 1]);
        return result;
    }
    private static String field(String response, String name) {
        try { var value = JsonParser.parseString(response).getAsJsonObject().get(name); return value == null ? null : value.getAsString(); }
        catch (RuntimeException ignored) { return null; }
    }
    public static String normalizeServerAddress(String address) {
        String value = address == null ? "" : address.trim().toLowerCase(Locale.ROOT);
        if (value.isEmpty()) return "";
        if (value.startsWith("[")) return value.endsWith("]") ? value + ":25565" : value;
        long colons = value.chars().filter(c -> c == ':').count();
        if (colons > 1) return "[" + value + "]:25565";
        int split = value.lastIndexOf(':');
        String host = split < 0 ? value : value.substring(0, split);
        while (host.endsWith(".")) host = host.substring(0, host.length() - 1);
        return host + (split < 0 ? ":25565" : value.substring(split));
    }
    public static String hashServer(String address) {
        try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                .digest(normalizeServerAddress(address).getBytes(StandardCharsets.UTF_8))); }
        catch (Exception impossible) { throw new IllegalStateException(impossible); }
    }
    private static ThreadFactory daemonFactory(String name) {
        return task -> { Thread thread = new Thread(task, name); thread.setDaemon(true); return thread; };
    }
}
