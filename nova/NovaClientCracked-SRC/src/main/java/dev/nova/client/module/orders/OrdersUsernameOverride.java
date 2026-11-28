package dev.nova.client.module.orders;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;

@Environment(EnvType.CLIENT)
public final class OrdersUsernameOverride {
   private static final Path A = FabricLoader.getInstance().getConfigDir().resolve("larp-tabs-orders.properties");
   private static final Pattern C = Pattern.compile("^[A-Za-z0-9_]{1,16}$");
   private static boolean enabled;
   private static String username = "";

   private OrdersUsernameOverride() {
   }

   public static void F() {
      Properties var0;
      var0 = new Properties();
      label45:
      if (Files.isRegularFile(A)) {
         Throwable var2;
         try {
            label61: {
               InputStream var1 = Files.newInputStream(A);

               try {
                  var0.load(var1);
               } catch (Throwable var8) {
                  var2 = var8;
                  if (var1 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var6) {
                        var8.addSuppressed(var6);
                     }
                  }
                  break label61;
               }

               if (var1 != null) {
                  var1.close();
               }
               break label45;
            }
         } catch (IOException var9) {
            break label45;
         }

          {
            throw dev.nova.client.util.ReconstructedExceptions.rethrow(var2);
         }
      }

      enabled = Boolean.parseBoolean(var0.getProperty("enabled", "false"));
      String var4;
      if (C(var0.getProperty("username", ""))) {
         var4 = var0.getProperty("username").trim();
      } else {
         var4 = "";
      }

      username = var4;
   }

   private static void A() {
      Properties var0 = new Properties();
      Object var4 = var0.setProperty("enabled", Boolean.toString(enabled));
      Object var5 = var0.setProperty("username", username);

      Throwable var2;
      try {
         label56: {
            OutputStream var1 = Files.newOutputStream(A);

            try {
               var0.store(var1, "Orders username override");
            } catch (Throwable var9) {
               var2 = var9;
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var7) {
                     var9.addSuppressed(var7);
                  }
               }
               break label56;
            }

            if (var1 != null) {
               var1.close();
            }

            return;
         }
      } catch (IOException var10) {
         return;
      }

       {
         throw dev.nova.client.util.ReconstructedExceptions.rethrow(var2);
      }
   }

   public static boolean C() {
      boolean var0;
      if (enabled && C(username)) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static String getUsername() {
      return username;
   }

   public static boolean C(String var0) {
      boolean var1;
      if (var0 != null && C.matcher(var0.trim()).matches()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static String A(String var0) {
      String var1;
      if (var0 == null) {
         var1 = "";
      } else {
         var1 = var0.trim();
      }

      if (!C(var1)) {
         return "Invalid username: use 1-16 letters, numbers, or underscores.";
      }

      username = var1;
      A();
      return "Orders username saved.";
   }

   public static String B() {
      username = "";
      enabled = false;
      A();
      return "Orders override cleared.";
   }

   public static String D() {
      if (!C(username)) {
         enabled = false;
         A();
         return "Set a valid Orders username first.";
      }

      boolean var1;
      if (!enabled) {
         var1 = true;
      } else {
         var1 = false;
      }

      enabled = var1;
      A();
      String var0;
      if (enabled) {
         var0 = "enabled.";
      } else {
         var0 = "disabled.";
      }

      return "Orders override " + var0;
   }

   public static String B(String var0) {
      if (C() && var0 != null) {
         String var1 = var0.trim();
         if (!var1.equals(var0)) {
            return var0;
         }

         boolean var2 = var1.regionMatches(true, 0, "/orders", 0, 7);
         byte var10;
         if (var2) {
            var10 = 7;
         } else {
            var10 = 6;
         }

         String var13;
         if (var2) {
            var13 = "/orders";
         } else {
            var13 = "orders";
         }

         if (!var1.regionMatches(true, 0, var13, 0, var10)) {
            return var0;
         }

         if (var1.length() == var10) {
            String var4;
            if (var2) {
               var4 = "/orders ";
            } else {
               var4 = "orders ";
            }

            return var4 + username;
         } else {
            if (!Character.isWhitespace(var1.charAt(var10))) {
               return var0;
            }

            int var3 = var10 + 1;

            while (true) {
               int var11 = var1.length();
               if (var3 >= var11) {
                  break;
               }

               char var5 = var1.charAt(var3);
               boolean var6 = Character.isWhitespace(var5);
               if (!var6) {
                  break;
               }

               var3++;
            }

            if (var3 >= var1.length()) {
               return var0;
            }

            while (true) {
               int var12 = var1.length();
               if (var3 >= var12) {
                  break;
               }

               char var7 = var1.charAt(var3);
               boolean var8 = Character.isWhitespace(var7);
               if (var8) {
                  break;
               }

               var3++;
            }

            String var9;
            if (var2) {
               var9 = "/orders ";
            } else {
               var9 = "orders ";
            }

            return var9 + username + var1.substring(var3);
         }
      } else {
         return var0;
      }
   }
}
