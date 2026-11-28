package com.nexonclient.social;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.nexonclient.ModuleManager;
import com.nexonclient.NexonClient;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.Setting;
import com.nexonclient.modules.StringSetting;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class ConfigShare {
   private static final String SERVER = "https://nexon-server-production.up.railway.app";
   private static final Set<String> NOT_SHARED = Set.of("Friends", "Config Share");
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();

   private ConfigShare() {
   }

   public static String server() {
      try {
         Path f = NexonClient.configDirectory().resolve("share-server.txt");
         if (Files.exists(f)) {
            String s = Files.readString(f).trim();
            if (s.startsWith("http")) {
               return s.replaceAll("/+$", "");
            }
         }
      } catch (Exception var2) {
      }

      return "https://nexon-server-production.up.railway.app";
   }

   public static boolean configured() {
      return !server().contains("REPLACE-ME");
   }

   public static String exportJson() throws Exception {
      ModuleManager mm = NexonClient.moduleManager;
      String tmp = "nexon share tmp";
      if (!mm.saveProfile(tmp)) {
         throw new IllegalStateException("couldn't write your config");
      } else {
         Path file = ModuleManager.profilesDirectory().resolve(tmp + ".json");

         JsonElement root;
         try {
            root = JsonParser.parseString(Files.readString(file));
         } finally {
            Files.deleteIfExists(file);
         }

         JsonArray out = new JsonArray();

         for (JsonElement el : root.getAsJsonArray()) {
            JsonObject m = el.getAsJsonObject();
            String name = m.get("name").getAsString();
            if (!NOT_SHARED.contains(name)) {
               Module module = mm.find(name).orElse(null);
               Set<String> text = new HashSet<>();
               if (module != null) {
                  for (Setting<?> s : module.getSettings()) {
                     if (s instanceof StringSetting) {
                        text.add(s.getName());
                     }
                  }
               }

               JsonObject slim = new JsonObject();
               slim.addProperty("name", name);
               slim.add("enabled", m.get("enabled"));
               JsonArray settings = new JsonArray();
               if (m.has("settings")) {
                  for (JsonElement se : m.getAsJsonArray("settings")) {
                     if (!text.contains(se.getAsJsonObject().get("name").getAsString())) {
                        settings.add(se);
                     }
                  }
               }

               slim.add("settings", settings);
               out.add(slim);
            }
         }

         JsonObject wrap = new JsonObject();
         wrap.addProperty("client", "nexon");
         wrap.addProperty("v", 1);
         wrap.add("modules", out);
         return wrap.toString();
      }
   }

   public static String upload(String json) throws Exception {
      HttpRequest req = HttpRequest.newBuilder(URI.create(server() + "/api/configs"))
         .timeout(Duration.ofSeconds(15L))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(json, StandardCharsets.UTF_8))
         .build();
      HttpResponse<String> res = HTTP.send(req, BodyHandlers.ofString());
      if (res.statusCode() == 429) {
         throw new IllegalStateException("too many shares, try again in a bit");
      } else if (res.statusCode() / 100 != 2) {
         throw new IllegalStateException("server said " + res.statusCode());
      } else {
         String code = JsonParser.parseString(res.body()).getAsJsonObject().get("code").getAsString();
         if (!code.matches("\\d{5}")) {
            throw new IllegalStateException("server sent a bad code");
         } else {
            return code;
         }
      }
   }

   public static JsonArray download(String code) throws Exception {
      if (code != null && code.trim().matches("\\d{5}")) {
         HttpRequest req = HttpRequest.newBuilder(URI.create(server() + "/api/configs/" + code.trim())).timeout(Duration.ofSeconds(15L)).GET().build();
         HttpResponse<String> res = HTTP.send(req, BodyHandlers.ofString());
         if (res.statusCode() == 404) {
            throw new IllegalStateException("no config with that code");
         } else if (res.statusCode() / 100 != 2) {
            throw new IllegalStateException("server said " + res.statusCode());
         } else {
            JsonElement root = JsonParser.parseString(res.body());
            JsonArray modules = root.isJsonArray() ? root.getAsJsonArray() : root.getAsJsonObject().getAsJsonArray("modules");
            if (modules == null) {
               throw new IllegalStateException("that isn't a Nexon config");
            } else {
               return modules;
            }
         }
      } else {
         throw new IllegalArgumentException("codes are 5 digits");
      }
   }

   public static String voterId() {
      try {
         Path f = NexonClient.configDirectory().resolve("voter.txt");
         if (Files.exists(f)) {
            String s = Files.readString(f).trim();
            if (s.matches("[A-Za-z0-9-]{16,64}")) {
               return s;
            }
         }

         String id = UUID.randomUUID().toString();
         Files.createDirectories(f.getParent());
         Files.writeString(f, id);
         return id;
      } catch (Exception var2) {
         return "anonymous-voter-0000";
      }
   }

   public static int[] like(String id) throws Exception {
      JsonObject body = new JsonObject();
      body.addProperty("id", id);
      body.addProperty("voter", voterId());
      HttpRequest req = HttpRequest.newBuilder(URI.create(server() + "/api/community/like"))
         .timeout(Duration.ofSeconds(15L))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(body.toString(), StandardCharsets.UTF_8))
         .build();
      HttpResponse<String> res = HTTP.send(req, BodyHandlers.ofString());
      if (res.statusCode() == 429) {
         throw new IllegalStateException("too many likes, try again in a bit");
      } else if (res.statusCode() / 100 != 2) {
         throw new IllegalStateException("server said " + res.statusCode());
      } else {
         JsonObject o = JsonParser.parseString(res.body()).getAsJsonObject();
         return new int[]{o.get("likes").getAsInt(), o.get("liked").getAsBoolean() ? 1 : 0};
      }
   }

   public static List<ConfigShare.Community> community() throws Exception {
      HttpRequest req = HttpRequest.newBuilder(URI.create(server() + "/api/community")).timeout(Duration.ofSeconds(15L)).GET().build();
      HttpResponse<String> res = HTTP.send(req, BodyHandlers.ofString());
      if (res.statusCode() / 100 != 2) {
         throw new IllegalStateException("server said " + res.statusCode());
      } else {
         List<ConfigShare.Community> out = new ArrayList<>();
         JsonArray arr = JsonParser.parseString(res.body()).getAsJsonObject().getAsJsonArray("configs");
         if (arr != null) {
            for (JsonElement e : arr) {
               JsonObject o = e.getAsJsonObject();
               String code = str(o, "code");
               if (code.matches("\\d{5}")) {
                  out.add(
                     new ConfigShare.Community(
                        str(o, "id"),
                        str(o, "name"),
                        str(o, "description"),
                        code,
                        str(o, "icon"),
                        o.has("likes") ? o.get("likes").getAsInt() : 0,
                        o.has("createdAt") ? o.get("createdAt").getAsLong() : 0L
                     )
                  );
               }
            }
         }

         return out;
      }
   }

   private static String str(JsonObject o, String k) {
      return o.has(k) && !o.get(k).isJsonNull() ? o.get(k).getAsString() : "";
   }

   public static String adminToken() {
      try {
         Path f = NexonClient.configDirectory().resolve("admin-token.txt");
         if (Files.exists(f)) {
            String s = Files.readString(f).trim();
            if (s.length() >= 8) {
               return s;
            }
         }
      } catch (Exception var2) {
      }

      return null;
   }

   public static void postCommunity(String code, String name, String description, String token) throws Exception {
      JsonObject body = new JsonObject();
      body.addProperty("code", code);
      body.addProperty("name", name);
      body.addProperty("description", description);
      HttpRequest req = HttpRequest.newBuilder(URI.create(server() + "/admin/community"))
         .timeout(Duration.ofSeconds(15L))
         .header("Content-Type", "application/json")
         .header("Authorization", "Bearer " + token)
         .POST(BodyPublishers.ofString(body.toString(), StandardCharsets.UTF_8))
         .build();
      HttpResponse<String> res = HTTP.send(req, BodyHandlers.ofString());
      if (res.statusCode() == 401) {
         throw new IllegalStateException("the admin token in admin-token.txt was refused");
      } else if (res.statusCode() / 100 != 2) {
         throw new IllegalStateException("server said " + res.statusCode());
      }
   }

   public static boolean applyAs(String profile, JsonArray modules) throws Exception {
      ModuleManager mm = NexonClient.moduleManager;
      mm.saveProfile("Before " + profile);
      Path dir = ModuleManager.profilesDirectory();
      Files.createDirectories(dir);
      Files.writeString(dir.resolve(profile + ".json"), modules.toString());
      return mm.loadProfile(profile);
   }

   public static boolean apply(String code, JsonArray modules) throws Exception {
      ModuleManager mm = NexonClient.moduleManager;
      mm.saveProfile("Before " + code);
      Path dir = ModuleManager.profilesDirectory();
      Files.createDirectories(dir);
      Files.writeString(dir.resolve("Shared " + code + ".json"), modules.toString());
      return mm.loadProfile("Shared " + code);
   }

   public record Community(String id, String name, String description, String code, String icon, int likes, long createdAt) {
      public ConfigShare.Community withLikes(int n) {
         return new ConfigShare.Community(this.id, this.name, this.description, this.code, this.icon, n, this.createdAt);
      }
   }
}
