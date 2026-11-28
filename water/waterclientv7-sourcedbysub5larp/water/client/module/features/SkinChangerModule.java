package water.client.module.features;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.wateroffline.OfflineSupport;
import java.io.IOException;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.texture.PlayerSkinTextureDownloader;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SkinChangerModule extends FeatureModule {
  private static final Duration DURATION = Duration.ofSeconds(10L);
  private static final HttpClient HTTP_CLIENT =
      HttpClient.newBuilder().connectTimeout(DURATION).followRedirects(Redirect.NORMAL).build();
  private static volatile SkinTextures skinTextures;
  private static volatile TextureAsset body;
  private final SettingValue<String> playerNameSetting = new SettingValue<>("Player Name", "");
  private final AtomicInteger atomicInteger = new AtomicInteger();
  private PlayerSkinTextureDownloader playerSkinTextureDownloader;
  private String string;
  private String primaryString;
  private long updatedAtMillis;

  public SkinChangerModule() {
    super("SkinChanger", FeatureCategory.MISC);
    this.string = "";
    this.primaryString = "";
    this.addSetting(this.playerNameSetting);
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  @Override
  public void onDisable() {
    super.onDisable();
    this.atomicInteger.incrementAndGet();
    this.primaryString = "";
    getTextureManager();
  }

  @Override
  public void onTick() {
    Object value = this.playerNameSetting.getValue();
    String text = (String) value;
    String string2 = computeString(text);
    if (!Objects.equals(string2, this.string)) {
      this.string = string2;
      this.updatedAtMillis = System.currentTimeMillis();
    } else if (!string2.isEmpty()) {
      if (!Objects.equals(string2, this.primaryString)
          && System.currentTimeMillis() - this.updatedAtMillis >= 600L) {
        this.requestSkin(string2);
      }
    } else {
      if (skinTextures != null || body != null) {
        this.primaryString = "";
        getTextureManager();
      }
    }
  }

  public static SkinTextures getSession(UUID uuid2) {
    if (skinTextures != null && uuid2 != null) {
      UUID uuid3 = getSession();
      return uuid3 != null && uuid3.equals(uuid2) ? skinTextures : null;
    } else {
      return null;
    }
  }

  private void requestSkin(String primaryString2) {
    this.primaryString = primaryString2;
    int intValue = this.atomicInteger.incrementAndGet();
    String text = primaryString2;
    CompletableFuture completableFuture =
        CompletableFuture.supplyAsync(
            () -> {
              return this.getMessage(text);
            },
            Util.getIoWorkerExecutor().named("skinchanger-lookup"));
    completableFuture =
        completableFuture.thenCompose(
            value -> {
              PlayerSkinTextureDownloader networkProxy = this.getNetworkProxy();
              SkinChangerModule.SkinLookup skinLookup =
                  (water.client.module.features.SkinChangerModule.SkinLookup) value;
              Identifier id = this.of(skinLookup);
              UUID uuid2 =
                  ((water.client.module.features.SkinChangerModule.SkinLookup) value).uuid();
              return networkProxy
                  .downloadAndRegisterTexture(
                      id,
                      this.resolve(uuid2),
                      ((water.client.module.features.SkinChangerModule.SkinLookup) value)
                          .textureUrl(),
                      true)
                  .thenApply(
                      var1xx ->
                          new SkinChangerModule.ResolvedSkin(
                              (water.client.module.features.SkinChangerModule.SkinLookup) value,
                              var1xx));
            });
    String text3 = primaryString2;
    completableFuture.whenComplete(
        (value2, value3) -> {
          Throwable throwable = (java.lang.Throwable) value3;
          SkinChangerModule.ResolvedSkin resolvedSkin =
              (water.client.module.features.SkinChangerModule.ResolvedSkin) value2;
          int intValue2 = intValue;
          instance.execute(
              () -> {
                if (intValue2 == this.atomicInteger.get() && this.isEnabled()) {
                  if (throwable != null) {
                    String text4 = "Failed to apply skin for " + text3 + ": " + getCause(throwable);
                    this.getChatHud(text4);
                  } else {
                    PlayerSkinType model = resolvedSkin.lookup().skinType();
                    TextureAsset body2 = resolvedSkin.textureAsset();
                    create(body2, model);
                    String text5 = "Applied skin from " + resolvedSkin.lookup().playerName() + ".";
                    this.getChatHud(text5);
                  }
                } else {
                  if (resolvedSkin != null) {
                    TextureAsset textureAsset2 = resolvedSkin.textureAsset();
                    getTextureManager(textureAsset2);
                  }
                }
              });
        });
  }

  private PlayerSkinTextureDownloader getNetworkProxy() {
    if (this.playerSkinTextureDownloader == null) {
      this.playerSkinTextureDownloader =
          new PlayerSkinTextureDownloader(
              instance.getNetworkProxy(), instance.getTextureManager(), instance::execute);
    }
    return this.playerSkinTextureDownloader;
  }

  private SkinChangerModule.SkinLookup getMessage(String playerName2) {
    try {
      SkinChangerModule skinChangerModule = this;
      UUID uuid2 = this.fromString(playerName2);
      skinChangerModule = this;
      SkinChangerModule.SkinTexture asJsonObject = this.getAsJsonObject(uuid2);
      return new SkinChangerModule.SkinLookup(
          playerName2, uuid2, asJsonObject.textureUrl(), asJsonObject.skinType());
    } catch (InterruptedException failure) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("Request interrupted", failure);
    } catch (IOException failure2) {
      throw new IllegalStateException(failure2.getMessage(), failure2);
    }
  }

  private UUID fromString(String text) throws IOException, InterruptedException {
    var unusedResult1 = "https://api.mojang.com/users/profiles/minecraft/" + this.encode(text);
    JsonObject jsonObject = this.getJsonObject();
    if (!jsonObject.has("id")) {
      throw new IOException("Player not found");
    }
    String asString = jsonObject.get("id").getAsString();
    return fromStringWithString(asString);
  }

  private SkinChangerModule.SkinTexture getAsJsonObject(UUID uuid2)
      throws IOException, InterruptedException {
    var unusedResult2 =
        "https://sessionserver.mojang.com/session/minecraft/profile/"
            + uuid2.toString().replace("-", "");
    JsonObject jsonObject = this.getJsonObject();
    if (!jsonObject.has("properties")) {
      throw new IOException("Skin profile not found");
    }
    for (JsonElement jsonElement : jsonObject.getAsJsonArray("properties")) {
      if (jsonElement.isJsonObject()) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if ("textures".equalsIgnoreCase(has(asJsonObject, "name")) && asJsonObject.has("value")) {
          String json =
              new String(
                  Base64.getDecoder().decode(asJsonObject.get("value").getAsString()),
                  StandardCharsets.UTF_8);
          JsonObject asJsonObject2 = JsonParser.parseString(json).getAsJsonObject();
          JsonObject asJsonObject3 = asJsonObject2.getAsJsonObject("textures");
          JsonObject jsonObject2 =
              asJsonObject3 != null ? asJsonObject3.getAsJsonObject("SKIN") : null;
          if (jsonObject2 != null && jsonObject2.has("url")) {
            String text = null;
            JsonObject asJsonObject4 = jsonObject2.getAsJsonObject("metadata");
            if (asJsonObject4 != null && asJsonObject4.has("model")) {
              text = asJsonObject4.get("model").getAsString();
            }
            PlayerSkinType skinType2 =
                "slim".equalsIgnoreCase(text) ? PlayerSkinType.SLIM : PlayerSkinType.WIDE;
            return new SkinChangerModule.SkinTexture(
                jsonObject2.get("url").getAsString(), skinType2);
          }
          break;
        }
      }
    }
    throw new IOException("No usable skin texture found");
  }

  private JsonObject getJsonObject() throws IOException, InterruptedException {
    return new JsonObject();
  }

  private static synchronized void create(TextureAsset body2, PlayerSkinType model) {
    TextureAsset textureAsset2 = body;
    getTextureManager(textureAsset2);
    body = body2;
    skinTextures = SkinTextures.create(body2, null, null, model);
  }

  private static synchronized void getTextureManager() {
    TextureAsset textureAsset2 = body;
    getTextureManager(textureAsset2);
    Object value = null;
    body = (TextureAsset) value;
    Object value2 = null;
    skinTextures = (SkinTextures) value2;
  }

  private static void getTextureManager(TextureAsset textureAsset2) {
    if (textureAsset2 != null && instance != null) {
      try {
        instance.getTextureManager().destroyTexture(textureAsset2.texturePath());
      } catch (Throwable failure) {
      }
      try {
        if (!textureAsset2.id().equals(textureAsset2.texturePath())) {
          instance.getTextureManager().destroyTexture(textureAsset2.id());
        }
      } catch (Throwable failure2) {
      }
    }
  }

  private void getChatHud(String text) {
    if (instance != null && instance.inGameHud != null) {
      try {
        instance.inGameHud.getChatHud().addMessage(Text.literal("[SkinChanger] " + text));
      } catch (Throwable failure) {
      }
    }
  }

  private Identifier of(SkinChangerModule.SkinLookup skinLookup) {
    String text = skinLookup.playerName().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_]", "");
    if (text.isEmpty()) {
      text = "player";
    }
    return Identifier.of(
        "water", "skins/" + text + "_" + skinLookup.uuid().toString().replace("-", ""));
  }

  private Path resolve(UUID uuid2) {
    return instance
        .runDirectory
        .toPath()
        .resolve("water-cache")
        .resolve("skins")
        .resolve(uuid2.toString().replace("-", "") + ".png");
  }

  private String encode(String text) {
    return URLEncoder.encode(text, StandardCharsets.UTF_8);
  }

  private static UUID fromStringWithString(String text) {
    String text2 = text.replace("-", "");
    return UUID.fromString(
        text2.replaceFirst(
            "(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)",
            "$1-$2-$3-$4-$5"));
  }

  private static String computeString(String text) {
    return text == null ? "" : text.trim();
  }

  private static String has(JsonObject jsonObject, String memberName) {
    return jsonObject.has(memberName) ? jsonObject.get(memberName).getAsString() : "";
  }

  private static String getCause(Throwable throwable) {
    Throwable throwable2 = throwable;
    while (throwable2.getCause() != null) {
      throwable2 = throwable2.getCause();
    }
    String message = throwable2.getMessage();
    return message != null && !message.isBlank() ? message : throwable2.getClass().getSimpleName();
  }

  private static UUID getSession() {
    if (instance == null) {
      return null;
    } else if (instance.player != null) {
      return instance.player.getUuid();
    } else {
      return instance.getSession() != null ? instance.getSession().getUuidOrNull() : null;
    }
  }

  private record ResolvedSkin(SkinChangerModule.SkinLookup lookup, TextureAsset textureAsset) {
    public SkinChangerModule.SkinLookup lookup() {
      return this.lookup;
    }

    public TextureAsset textureAsset() {
      return this.textureAsset;
    }
  }

  private record SkinLookup(
      String playerName, UUID uuid, String textureUrl, PlayerSkinType skinType) {
    public String playerName() {
      return this.playerName;
    }

    public UUID uuid() {
      return this.uuid;
    }

    public String textureUrl() {
      return this.textureUrl;
    }

    public PlayerSkinType skinType() {
      return this.skinType;
    }
  }

  private record SkinTexture(String textureUrl, PlayerSkinType skinType) {
    public String textureUrl() {
      return this.textureUrl;
    }

    public PlayerSkinType skinType() {
      return this.skinType;
    }
  }
}
