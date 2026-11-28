package com.nexonclient.modules.misc;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.SkinTextures;

public class SkinProtectModule extends Module {
   public final StringSetting ign;
   public final ModeSetting applyTo;
   private static SkinProtectModule instance;
   private GameProfile replacement;
   private SkinTextures skinTextures;
   private boolean fetching;
   private final HttpClient http = HttpClient.newHttpClient();

   public SkinProtectModule() {
      super("Skin Protect", "MISC", "Uses another player's skin.");
      this.ign = this.addSetting(new StringSetting("IGN", ""));
      this.applyTo = this.addSetting(new ModeSetting("Apply To", new String[]{"Everyone", "Others", "Self"}, "Everyone"));
      instance = this;
   }

   public static SkinProtectModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public boolean shouldReplace(UUID uuid) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null || this.skinTextures == null) {
         return false;
      } else if (this.applyTo.is("Self")) {
         return uuid.equals(mc.player.getUuid());
      } else {
         return this.applyTo.is("Others") ? !uuid.equals(mc.player.getUuid()) : true;
      }
   }

   public SkinTextures skinTextures() {
      return this.skinTextures;
   }

   @Override
   protected void onEnable() {
      this.ensureFetched();
   }

   @Override
   protected void onDisable() {
      this.skinTextures = null;
      this.replacement = null;
   }

   @Override
   public void onTick() {
      this.ensureFetched();
   }

   private void ensureFetched() {
      if (!this.fetching && this.replacement == null && !this.ign.get().isBlank()) {
         this.fetching = true;
         String name = this.ign.get().trim();
         Thread thread = new Thread(() -> {
            try {
               GameProfile profile = this.fetch(name);
               if (profile != null) {
                  MinecraftClient mc = MinecraftClient.getInstance();
                  this.replacement = profile;
                  mc.getSkinProvider().fetchSkinTextures(profile).thenAccept(optional -> {
                     optional.ifPresent(s -> this.skinTextures = s);
                     this.fetching = false;
                  }).exceptionally(e -> {
                     this.fetching = false;
                     return null;
                  });
               } else {
                  this.fetching = false;
               }
            } catch (Exception var4) {
               this.fetching = false;
            }
         }, "SkinProtect-Fetch");
         thread.setDaemon(true);
         thread.start();
      }
   }

   private GameProfile fetch(String name) throws Exception {
      HttpRequest profileReq = HttpRequest.newBuilder().uri(URI.create("https://api.mojang.com/users/profiles/minecraft/" + name)).GET().build();
      HttpResponse<String> profileResp = this.http.send(profileReq, BodyHandlers.ofString());
      if (profileResp.statusCode() != 200) {
         return null;
      } else {
         JsonObject profile = JsonParser.parseString(profileResp.body()).getAsJsonObject();
         String id = profile.get("id").getAsString();
         String uuid = id.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
         HttpRequest skinReq = HttpRequest.newBuilder()
            .uri(URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid + "?unsigned=false"))
            .GET()
            .build();
         HttpResponse<String> skinResp = this.http.send(skinReq, BodyHandlers.ofString());
         if (skinResp.statusCode() != 200) {
            return null;
         } else {
            JsonObject root = JsonParser.parseString(skinResp.body()).getAsJsonObject();
            String profileName = root.get("name").getAsString();
            Multimap<String, Property> textures = ArrayListMultimap.create();

            for (JsonElement prop : root.getAsJsonArray("properties")) {
               JsonObject p = prop.getAsJsonObject();
               if ("textures".equals(p.get("name").getAsString())) {
                  textures.put("textures", new Property("textures", p.get("value").getAsString(), p.has("signature") ? p.get("signature").getAsString() : null));
               }
            }

            return new GameProfile(UUID.fromString(uuid), profileName, new PropertyMap(textures));
         }
      }
   }
}
