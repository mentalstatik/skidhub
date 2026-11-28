package water.client.internal;

import com.mojang.authlib.GameProfile;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.SkinTextures;

public class PlayerSkinCache {
  private volatile SkinTextures skinTextures;
  private volatile UUID uuid;
  private volatile String headAccessory;

  public PlayerSkinCache() {
    this.headAccessory = "";
  }

  public SkinTextures getSkinTextures() {
    return this.skinTextures;
  }

  public UUID getUuid() {
    return this.uuid;
  }

  public void resetSkinTextures() {
    Object value = null;
    this.skinTextures = (SkinTextures) value;
    Object value2 = null;
    this.uuid = (UUID) value2;
    this.headAccessory = "";
  }

  public void request(String text) {
    String headAccessory2 = text == null ? "" : text.trim();
    if (!headAccessory2.isEmpty()) {
      if (this.skinTextures != null) {
        if (headAccessory2.equalsIgnoreCase(this.headAccessory)) {
          return;
        }
      }
      Object value = null;
      this.skinTextures = (SkinTextures) value;
      this.headAccessory = headAccessory2;
      var completableFuture =
          CompletableFuture.supplyAsync(
              () -> {
                return this.empty();
              });
      completableFuture
          .thenAccept(
              optional -> {
                ((java.util.Optional<GameProfile>) optional).ifPresent(this::fetchSkinTextures);
              })
          .exceptionally(throwable -> null);
    }
  }

  private void fetchSkinTextures(GameProfile profile) {
    MinecraftClient instance = MinecraftClient.getInstance();
    this.uuid = profile.id();
    var completableFuture = instance.getSkinProvider().fetchSkinTextures(profile);
    GameProfile gameProfile = profile;
    completableFuture.thenAccept(
        optional -> {
          String text = gameProfile.name();
          if (text.equalsIgnoreCase(this.headAccessory)) {
            ((java.util.Optional) optional)
                .ifPresent(
                    value -> {
                      SkinTextures skinTextures2 = (net.minecraft.entity.player.SkinTextures) value;
                      instance.execute(
                          () -> {
                            this.uuid = gameProfile.id();
                            this.skinTextures = skinTextures2;
                          });
                    });
          }
        });
  }

  private Optional empty() {
    return Optional.empty();
  }
}
