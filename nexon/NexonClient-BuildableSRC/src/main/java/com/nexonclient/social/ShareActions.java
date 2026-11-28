package com.nexonclient.social;

import com.google.gson.JsonArray;
import com.nexonclient.ModuleManager;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import java.net.ConnectException;
import java.net.http.HttpTimeoutException;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public final class ShareActions {
   private static volatile boolean busy;

   private ShareActions() {
   }

   public static boolean busy() {
      return busy;
   }

   public static void share(ShareActions.Result result) {
      if (ready(result)) {
         MinecraftClient mc = MinecraftClient.getInstance();

         String json;
         try {
            json = ConfigShare.exportJson();
         } catch (Exception var4) {
            result.done("Couldn't share: " + why(var4), true);
            return;
         }

         busy = true;
         Thread t = new Thread(() -> {
            try {
               String code = ConfigShare.upload(json);
               mc.execute(() -> {
                  mc.keyboard.setClipboard(code);
                  Notifications.push("Your config code: " + code, "Copied to clipboard. Anyone can load it with this code.", Icons.Type.SAVE, -9648385, 7000L);
                  chat("Your config code is §f" + code + "§7 (copied to clipboard).");
                  result.done("Code " + code + " copied to clipboard", false);
               });
            } catch (Exception var7) {
               mc.execute(() -> result.done("Couldn't share: " + why(var7), true));
            } finally {
               busy = false;
            }
         }, "nexon-config-share");
         t.setDaemon(true);
         t.start();
      }
   }

   public static void load(String raw, ShareActions.Result result) {
      String code = raw == null ? "" : raw.trim();
      if (!code.matches("\\d{5}")) {
         result.done("Type a 5-digit code first", true);
      } else if (ready(result)) {
         MinecraftClient mc = MinecraftClient.getInstance();
         busy = true;
         Thread t = new Thread(
            () -> {
               try {
                  JsonArray modules = ConfigShare.download(code);
                  mc.execute(
                     () -> {
                        try {
                           if (ConfigShare.apply(code, modules)) {
                              Notifications.push(
                                 "Loaded config " + code,
                                 "Saved as profile \"Shared " + code + "\". Yours is in \"Before " + code + "\".",
                                 Icons.Type.SAVE,
                                 -9648385,
                                 7000L
                              );
                              chat("Loaded config §f" + code + "§7. Your old settings were saved as profile §f\"Before " + code + "\"§7.");
                              result.done("Loaded config " + code, false);
                           } else {
                              result.done("Couldn't apply config " + code, true);
                           }
                        } catch (Exception var4x) {
                           result.done("Couldn't load " + code + ": " + why(var4x), true);
                        }
                     }
                  );
               } catch (Exception var7) {
                  mc.execute(() -> result.done("Couldn't load " + code + ": " + why(var7), true));
               } finally {
                  busy = false;
               }
            },
            "nexon-config-load"
         );
         t.setDaemon(true);
         t.start();
      }
   }

   public static void fetchCommunity(Consumer<List<ConfigShare.Community>> got) {
      MinecraftClient mc = MinecraftClient.getInstance();
      Thread t = new Thread(() -> {
         List<ConfigShare.Community> list;
         try {
            list = ConfigShare.community();
         } catch (Exception var4) {
            list = List.of();
         }

         List<ConfigShare.Community> done = list;
         mc.execute(() -> got.accept(done));
      }, "nexon-community");
      t.setDaemon(true);
      t.start();
   }

   public static void loadCommunity(ConfigShare.Community c, ShareActions.Result result) {
      if (ready(result)) {
         MinecraftClient mc = MinecraftClient.getInstance();
         String clean = ModuleManager.cleanProfileName("Community " + c.name());
         String profile = clean != null ? clean : "Community " + c.code();
         busy = true;
         Thread t = new Thread(() -> {
            try {
               JsonArray modules = ConfigShare.download(c.code());
               mc.execute(() -> {
                  try {
                     if (ConfigShare.applyAs(profile, modules)) {
                        chat("Applied the §f" + c.name() + "§7 community config. Your old settings were saved as §f\"Before " + profile + "\"§7.");
                        result.done("Applied \"" + c.name() + "\"", false);
                     } else {
                        result.done("Couldn't apply \"" + c.name() + "\"", true);
                     }
                  } catch (Exception var5x) {
                     result.done("Couldn't apply \"" + c.name() + "\": " + why(var5x), true);
                  }
               });
            } catch (Exception var8) {
               mc.execute(() -> result.done("Couldn't get \"" + c.name() + "\": " + why(var8), true));
            } finally {
               busy = false;
            }
         }, "nexon-community-load");
         t.setDaemon(true);
         t.start();
      }
   }

   public static void like(ConfigShare.Community c, Consumer<int[]> got, ShareActions.Result result) {
      MinecraftClient mc = MinecraftClient.getInstance();
      Thread t = new Thread(() -> {
         try {
            int[] r = ConfigShare.like(c.id());
            mc.execute(() -> got.accept(r));
         } catch (Exception var5) {
            mc.execute(() -> result.done("Couldn't like it: " + why(var5), true));
         }
      }, "nexon-community-like");
      t.setDaemon(true);
      t.start();
   }

   public static void postCommunity(String name, ShareActions.Result result) {
      String token = ConfigShare.adminToken();
      if (token == null) {
         result.done("Only the owner can post community configs", true);
      } else if (name == null || name.isBlank()) {
         result.done("Type a name for it in the name box first", true);
      } else if (ready(result)) {
         MinecraftClient mc = MinecraftClient.getInstance();

         String json;
         try {
            json = ConfigShare.exportJson();
         } catch (Exception var7) {
            result.done("Couldn't post: " + why(var7), true);
            return;
         }

         busy = true;
         String clean = name.trim();
         Thread t = new Thread(() -> {
            try {
               String code = ConfigShare.upload(json);
               ConfigShare.postCommunity(code, clean, "", token);
               mc.execute(() -> result.done("Posted \"" + clean + "\" for everyone", false));
            } catch (Exception var9) {
               mc.execute(() -> result.done("Couldn't post: " + why(var9), true));
            } finally {
               busy = false;
            }
         }, "nexon-community-post");
         t.setDaemon(true);
         t.start();
      }
   }

   private static boolean ready(ShareActions.Result result) {
      if (busy) {
         result.done("Hang on, still working on the last one", true);
         return false;
      } else if (!ConfigShare.configured()) {
         result.done("The config server address isn't set up", true);
         return false;
      } else {
         return true;
      }
   }

   private static String why(Exception e) {
      if (!(e instanceof ConnectException) && !(e instanceof HttpTimeoutException)) {
         String m = e.getMessage();
         return m == null ? e.getClass().getSimpleName() : m;
      } else {
         return "couldn't reach the config server";
      }
   }

   private static void chat(String text) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7" + text), false);
      }
   }

   public interface Result {
      void done(String var1, boolean var2);
   }
}
