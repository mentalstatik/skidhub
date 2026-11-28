package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import com.google.common.collect.LinkedHashMultimap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.SkinTextures;

public class SkinProtect extends Module {

    private static final HttpClient HTTP_CLIENT;

    public final TextSetting skinIgn = this.addSetting(new TextSetting("Skin IGN", "Username whose skin is applied", "Steve", 16, "Type a username…"));

    public final ModeSetting applyTo = this.addSetting(new ModeSetting("Apply To", "Whose skin gets replaced", "Everyone", "Everyone", "Others", "Self"));

    private volatile SkinTextures replacementSkin;

    private volatile String lastRequestedName = "";

    private volatile boolean fetchInFlight;

    public SkinProtect() {
        super("SkinProtect", "Replaces skins so clips can't dox skins", Category.MISC);
    }

    @Override
    protected void onEnable() {
        if (this.replacementSkin == null) {
            this.lastRequestedName = "";
        }
        this.ensureFetched();
    }

    @Override
    public void onTick() {
        this.ensureFetched();
    }

    public SkinTextures replacementSkin() {
        return this.replacementSkin;
    }

    public boolean shouldReplace(UUID playerId) {
        if (playerId == null) {
            return false;
        } else {
            MinecraftClient minecraft = MinecraftClient.getInstance();
            UUID localPlayerId = minecraft.player == null ? null : minecraft.player.getUuid();
            if (this.applyTo.is("Everyone")) {
                return true;
            } else {
                return this.applyTo.is("Self") ? localPlayerId != null && localPlayerId.equals(playerId) : localPlayerId == null || !localPlayerId.equals(playerId);
            }
        }
    }

    private void ensureFetched() {
        String requestedName = this.skinIgn.get().trim();
        if (!requestedName.isEmpty() && !this.fetchInFlight && !requestedName.equalsIgnoreCase(this.lastRequestedName)) {
            this.fetchInFlight = true;
            this.lastRequestedName = requestedName;
            CompletableFuture.runAsync(() -> this.resolve(requestedName)).whenComplete((result, failure) -> this.fetchInFlight = false);
        }
    }

    private void resolve(String username) {
        try {
            JsonObject profileJson = getJson("https://api.mojang.com/users/profiles/minecraft/" + username);
            if (profileJson == null || !profileJson.has("id")) {
                SixSevenClient.LOGGER.warn("[SkinProtect] Unknown username: {}", username);
                return;
            }
            UUID profileId = dashify(profileJson.get("id").getAsString());
            String resolvedName = profileJson.has("name") ? profileJson.get("name").getAsString() : username;
            JsonObject sessionJson = getJson("https://sessionserver.mojang.com/session/minecraft/profile/" + profileId.toString().replace("-", "") + "?unsigned=false");
            if (sessionJson == null || !sessionJson.has("properties")) {
                SixSevenClient.LOGGER.warn("[SkinProtect] No profile textures for {}", username);
                return;
            }
            LinkedHashMultimap properties = LinkedHashMultimap.create();
            for (JsonElement propertyElement : sessionJson.getAsJsonArray("properties")) {
                JsonObject propertyJson = propertyElement.getAsJsonObject();
                if ("textures".equals(propertyJson.get("name").getAsString())) {
                    String signedValue = propertyJson.get("value").getAsString();
                    String signature = propertyJson.has("signature") ? propertyJson.get("signature").getAsString() : null;
                    properties.put("textures", signature == null ? new Property("textures", signedValue) : new Property("textures", signedValue, signature));
                }
            }
            GameProfile gameProfile = new GameProfile(profileId, resolvedName, new PropertyMap(properties));
            MinecraftClient.getInstance().getSkinProvider().fetchSkinTextures(gameProfile).thenAccept(skinTextures -> {
                if (skinTextures.isPresent()) {
                    this.replacementSkin = (SkinTextures) skinTextures.get();
                    SixSevenClient.LOGGER.info("[SkinProtect] Loaded skin for {}", resolvedName);
                } else {
                    SixSevenClient.LOGGER.warn("[SkinProtect] Could not load skin texture for {}", resolvedName);
                }
            });
        } catch (Exception exception) {
            SixSevenClient.LOGGER.warn("[SkinProtect] Failed to fetch skin for {}: {}", username, exception.toString());
        }
    }

    private static JsonObject getJson(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(8L)).header("Accept", "application/json").GET().build();
        HttpResponse response = HTTP_CLIENT.send(request, BodyHandlers.ofString());
        return response.statusCode() == 200 && response.body() != null && !((String) response.body()).isBlank() ? JsonParser.parseString((String) response.body()).getAsJsonObject() : null;
    }

    private static UUID dashify(String rawId) {
        return UUID.fromString(rawId.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
    }

    static {
        HTTP_CLIENT = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
    }
}
