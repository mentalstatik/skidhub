package dev.nova.client.autobuild.price;

import dev.nova.client.network.NetworkGuard;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DonutAuctionPrices {
   private static final String B = "https://donut.auction/__data.json";
   private static final String A = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/disabled-host Safari/537.36";
   private static final Pattern I = Pattern.compile(
      "\"([a-z][a-z0-9_]*)\",\\[\\],(?:null,)?\\{\"value\":\\d+,\"volume24Hours\":\\d+,\"saleCount24Hours\":\\d+\\},([0-9]+(?:\\.[0-9]+)?)", 2
   );
   private static final Pattern E = Pattern.compile("\"itemName\"\\s*:\\s*\"([a-z0-9_]+)\"[\\s\\S]{0,240}?\"value\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?)", 2);
   private static final Map<String, Double> D;
   private static final Map<String, Double> C;
   private static volatile long J = 0L;
   private static volatile String G;
   private static final AtomicBoolean F;
   private static final ScheduledExecutorService H = Executors.newSingleThreadScheduledExecutor(var0x -> {
      Thread var1x = new Thread(var0x, "AutoBuild-DonutPrices");
      var1x.setDaemon(true);
      return var1x;
   });

   static {
      ConcurrentHashMap var0 = new ConcurrentHashMap();
      D = var0;
      ConcurrentHashMap var1 = new ConcurrentHashMap();
      C = var1;
      AtomicBoolean var2 = new AtomicBoolean(false);
      F = var2;
   }

   private DonutAuctionPrices() {
   }

   public static void A() {
      CompletableFuture var1 = CompletableFuture.runAsync(DonutAuctionPrices::F);
      if (F.compareAndSet(false, true)) {
         TimeUnit var0 = TimeUnit.SECONDS;
         ScheduledFuture var2 = H.scheduleAtFixedRate(DonutAuctionPrices::F, 90L, 120L, var0);
      }
   }

   private static void F() {
      try {
         if (G()) {
            J = System.currentTimeMillis();
            G = null;
         }
      } catch (Throwable var1) {
      }
   }

   public static boolean G() {
      try {
         Redirect var2 = Redirect.NORMAL;
         HttpResponse var0 = NetworkGuard.send(
            HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(12L)).followRedirects(var2).build(),
            HttpRequest.newBuilder(URI.create("https://donut.auction/__data.json"))
               .timeout(Duration.ofSeconds(20L))
               .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/disabled-host Safari/537.36")
               .header("Accept", "application/json")
               .GET()
               .build(),
            BodyHandlers.ofString(StandardCharsets.UTF_8)
         );
         return var0.statusCode() != 200 ? false : A((String)var0.body()) > 0;
      } catch (Exception var3) {
         return false;
      }
   }

   private static int A(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = 0;
         Matcher var2 = I.matcher(var0);

         while (true) {
            boolean var7 = var2.find();
            if (!var7) {
               if (var1 == 0) {
                  Matcher var3 = E.matcher(var0);

                  while (true) {
                     boolean var8 = var3.find();
                     if (!var8) {
                        break;
                     }

                     String var9 = var3.group(1);
                     String var4 = B(var9);
                     String var10 = var3.group(2);
                     double var5 = Double.parseDouble(var10);
                     if (var4 != null && var5 > 0.0) {
                        Map var11 = D;
                        Double var17 = var5;
                        Object var12 = var11.put(var4, var17);
                        var1++;
                     }
                  }
               }

               return var1;
            }

            String var13 = var2.group(1);
            String var19 = B(var13);
            String var14 = var2.group(2);
            double var20 = Double.parseDouble(var14);
            if (var19 != null && var20 > 0.0) {
               Map var15 = D;
               Double var18 = var20;
               Object var16 = var15.put(var19, var18);
               var1++;
            }
         }
      } else {
         return 0;
      }
   }

   private static String B(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.toLowerCase(Locale.ROOT).trim();
      if (var1.startsWith("minecraft:")) {
         var1 = var1.substring("minecraft:".length());
      }

      return var1.length() >= 2 && !var1.equals("id") && !var1.equals("name") && !var1.equals("value") && !var1.equals("items") ? var1 : null;
   }

   public static Double C(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = B(var0);
      if (var1 == null) {
         return null;
      }

      Object var3 = C.get(var1);
      Double var2 = (Double)var3;
      if ((Double)var3 == null) {
         var2 = D.get(var1);
      }

      if (var2 != null) {
         return var2;
      }

      if (var1.equals("redstone_dust")) {
         Double var4;
         if (C.containsKey("redstone")) {
            var4 = C.get("redstone");
         } else {
            var4 = D.get("redstone");
         }

         return var4;
      } else if (var1.equals("grass")) {
         Double var5;
         if (C.containsKey("grass_block")) {
            var5 = C.get("grass_block");
         } else {
            var5 = D.get("grass_block");
         }

         return var5;
      } else {
         return null;
      }
   }

   public static void A(String var0, double var1) {
      String var3 = B(var0);
      if (var3 != null && var1 > 0.0) {
         Object var4 = C.put(var3, var1);
      }
   }

   public static boolean E() {
      return !D.isEmpty() || !C.isEmpty();
   }

   public static String D() {
      return G;
   }

   public static int C() {
      return D.size() + C.size();
   }

   public static long B() {
      return J;
   }
}
