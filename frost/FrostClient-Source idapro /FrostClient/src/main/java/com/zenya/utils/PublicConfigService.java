package com.zenya.utils;

import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.HexFormat;
import java.util.concurrent.*;

public final class PublicConfigService {
    public static final String ENDPOINT = "https://frost-public-configs.frost-presence.workers.dev";
    public static final String[] CATEGORIES = {"Base Hunting", "Combat", "Visuals", "Crystal PVP"};
    private static final ExecutorService IO = Executors.newSingleThreadExecutor(r -> { Thread t = new Thread(r, "Frost Public Configs"); t.setDaemon(true); return t; });
    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    private static String installationKey;
    private PublicConfigService() {}
    private static String key() throws Exception {
        if (installationKey != null) return installationKey;
        Path path = FabricLoader.getInstance().getConfigDir().resolve("frost/public-configs-key.txt");
        if (Files.exists(path)) {
            String value = Files.readString(path).trim();
            if (!value.matches("[a-f0-9]{64}")) throw new IllegalStateException("Public Configs key is invalid; restore it from your backup");
            return installationKey = value;
        }
        byte[] bytes = new byte[32]; new SecureRandom().nextBytes(bytes);
        String value = HexFormat.of().formatHex(bytes);
        Files.createDirectories(path.getParent());
        Files.writeString(path, value, StandardOpenOption.CREATE_NEW);
        return installationKey = value;
    }
    public static String encode(String value) { return URLEncoder.encode(value, StandardCharsets.UTF_8); }
    public static CompletableFuture<JsonObject> request(String method, String route, JsonObject body) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                var builder = HttpRequest.newBuilder(URI.create(ENDPOINT + "/v1/configs" + route)).timeout(Duration.ofSeconds(20))
                        .header("User-Agent", "FrostClient-PublicConfigs/1").header("Authorization", "Bearer " + key()).header("Content-Type", "application/json");
                builder.method(method, body == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(body.toString()));
                var response = HTTP.send(builder.build(), HttpResponse.BodyHandlers.ofInputStream());
                byte[] bytes;
                try (var stream = response.body()) { bytes = stream.readNBytes(220_001); }
                if (bytes.length > 220_000) throw new IllegalStateException("Server response too large");
                JsonObject result;
                try { result = JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8)).getAsJsonObject(); }
                catch (RuntimeException invalid) { throw new IllegalStateException("Public Configs is unavailable; try again shortly"); }
                if (response.statusCode() / 100 != 2) throw new IllegalStateException(result.has("error") ? result.get("error").getAsString() : "Public Configs request failed");
                return result;
            } catch (Exception e) { throw new CompletionException(e); }
        }, IO);
    }
    public static String error(Throwable error) {
        while (error.getCause() != null) error = error.getCause();
        return error instanceof IllegalStateException ? error.getMessage() : "Connection failed. Check your internet and try Refresh.";
    }
}
