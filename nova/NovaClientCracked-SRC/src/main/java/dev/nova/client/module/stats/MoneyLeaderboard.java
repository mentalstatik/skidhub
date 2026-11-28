package dev.nova.client.module.stats;

import com.mojang.authlib.GameProfile;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.media.MinecraftProfileTextures;
import dev.nova.client.module.media.ProfileTextureState;
import dev.nova.client.network.NetworkGuard;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;

public final class MoneyLeaderboard {
   private static final int P = 45;
   private static final long a = 200L;
   private static final int Y = 1000;
   private static final int Q = 25;
   private static final int b = 23;
   private static final long K = 300000L;
   private static final long N = 30000L;
   private static final long F = 225L;
   private static final int X = 16777215;
   private static final int D = 11184810;
   private static final int U = 63878;
   private static final int C = 0;
   private static final int S = 1;
   private static final int R = 2;
   private static final Pattern J = Pattern.compile("(?i)\\$\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([KMBTQ]?)");
   private static final Pattern V = Pattern.compile("#\\d+");
   private static final Pattern G = Pattern.compile("\"value\"\\s*:\\s*\"?([0-9]+(?:\\.[0-9]+)?)\"?", 2);
   private static final Pattern B = Pattern.compile(
      "(?is)<tr[^>]*>\\s*<td[^>]*>\\s*(\\d+)\\s*</td>.*?<td[^>]*>\\s*(?:\\$\\s*)?([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([KMBTQ]?)\\s*</td>\\s*</tr>"
   );
   private static final HttpClient A = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NORMAL).build();
   private static ScreenHandler M;
   private static String E = "";
   private static long recoveredState;
   private static List<ItemStack> W = List.of();
   private static int I = 1;
   private static volatile String L = "";
   private static volatile int O = -1;
   private static volatile long Z;
   private static volatile boolean T;
   private static String H = "";

   private MoneyLeaderboard() {
   }

   public static void F() {
      if (NovaSettings.ê()) {
         String var0 = H();
         BigDecimal var1 = C(var0);
         if (var1 != null) {
            A(var0, var1);
         }
      }
   }

   public static ItemStack A(Slot var0) {
      ItemStack var1 = B(var0);
      if (var1 != null) {
         return var1;
      }

      ItemStack var2 = C(var0);
      if (var2 != null) {
         return var2;
      }

      if (var0 != null && NovaSettings.ê() && B()) {
         ItemStack var3 = var0.getStack();
         MinecraftClient var4 = MinecraftClient.getInstance();
         if (var3 != null && !var3.isEmpty() && var4 != null && var4.player != null) {
            if (!(var0.inventory instanceof PlayerInventory) && var0.getIndex() >= 45 && A(var3) && C(var3) != null) {
               int var10;
               if (I > 0) {
                  var10 = I;
               } else {
                  var10 = 1;
               }

               return A(var3, var4, var10);
            } else {
               if (var0.inventory instanceof PlayerInventory) {
                  return null;
               }

               ScreenHandler var5 = A(var4);
               if (var5 == null) {
                  return null;
               }

               A(var5, var4);
               int var6 = var0.getIndex();
               if (var6 >= 0 && var6 < W.size()) {
                  Object var7 = W.get(var6);
                  ItemStack var8;
                  if ((ItemStack)var7 != null && !((ItemStack)var7).isEmpty()) {
                     var8 = (ItemStack)var7;
                  } else {
                     var8 = null;
                  }

                  return var8;
               } else {
                  ItemStack var9;
                  if (A(var3, var4)) {
                     var9 = A(var3, var4, I);
                  } else {
                     var9 = null;
                  }

                  return var9;
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static ItemStack C(Slot var0) {
      return var0 != null && !(var0.inventory instanceof PlayerInventory) && NovaSettings.ê() && G() && I() ? B(var0.getStack()) : null;
   }

   public static ItemStack B(ItemStack var0) {
      if (NovaSettings.ê() && G() && I() && var0 != null && !var0.isEmpty() && A(var0)) {
         ItemStack var1 = var0.copy();
         Object var2 = var1.set(DataComponentTypes.PROFILE, C());
         return var1;
      } else {
         return var0;
      }
   }

   private static ItemStack B(Slot var0) {
      if (var0 != null && !(var0.inventory instanceof PlayerInventory) && NovaSettings.ø() && NovaSettings.isFakeMediaMasterEnabled() && E()) {
         if (!A(var0.getStack(), "Locked")) {
            return null;
         }

         ScreenHandler var1 = A(MinecraftClient.getInstance());
         if (var1 == null) {
            return null;
         }

         Iterator var2 = var1.slots.iterator();

         while (true) {
            boolean var5 = var2.hasNext();
            if (!var5) {
               return null;
            }

            Object var6 = var2.next();
            if ((Slot)var6 != null) {
               Inventory var7 = ((Slot)var6).inventory;
               if (!(var7 instanceof PlayerInventory)) {
                  ItemStack var3 = ((Slot)var6).getStack();
                  boolean var8 = A(var3, "New Home");
                  if (var8) {
                     ItemStack var4 = var3.copy();
                     var4.setCount(1);
                     return var4;
                  }
               }
            }
         }
      } else {
         return null;
      }
   }

   private static boolean A(ItemStack var0, String var1) {
      if (var0 != null && !var0.isEmpty() && var1 != null) {
         Text var2 = var0.getName();
         if (var2 != null && var2.getString() != null) {
            Locale var3 = Locale.ROOT;
            return var2.getString()
               .replace((char)160, (char)32)
               .replace("\u200b", "")
               .replace("\u200c", "")
               .replace("\u200d", "")
               .replace("\ufeff", "")
               .toLowerCase(var3)
               .contains(var1.trim().toLowerCase(Locale.ROOT));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean E() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.currentScreen != null && var0.currentScreen.getTitle() != null) {
         String var1 = var0.currentScreen.getTitle().getString();
         boolean var2;
         if (var1 != null && var1.toLowerCase(Locale.ROOT).contains("homes")) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   private static ScreenHandler A(MinecraftClient var0) {
      return var0 != null && var0.currentScreen instanceof HandledScreen ? ((HandledScreen)var0.currentScreen).getScreenHandler() : null;
   }

   private static void A(ScreenHandler var0, MinecraftClient var1) {
      String var2 = H();
      ProfileTextureState var3 = MinecraftProfileTextures.getState();
      String var4 = var3.requestedName() + ":" + var3.generation() + ":" + var3.status();
      long var5 = System.currentTimeMillis();
      if (var0 != M || !var2.equals(E) || !var4.equals(H) || W.size() != 45 || var5 - recoveredState >= 200L) {
         ArrayList var7 = new ArrayList(45);
         ArrayList var8 = new ArrayList(45);

         for (int var9 = 0; var9 < 45; var9++) {
            DefaultedList var27 = var0.slots;
            int var28 = var27.size();
            if (var9 >= var28) {
               break;
            }

            Slot var10 = var0.getSlot(var9);
            ItemStack var26;
            if (var10 == null) {
               var26 = null;
            } else {
               var26 = var10.getStack();
            }

            BigDecimal var11 = C(var26);
            if (var26 != null) {
               boolean var13 = var26.isEmpty();
               if (!var13 && var11 != null) {
                  boolean var14 = A(var26, var1);
                  if (!var14) {
                     boolean var15 = var7.add(var26);
                     boolean var16 = var8.add(var11);
                  }
               }
            }
         }

         BigDecimal var42 = C(var2);
         if (var42 == null) {
            var42 = BigDecimal.ZERO;
         }

         A(var2, var42);
         int var43 = 0;

         while (true) {
            int var29 = var8.size();
            if (var43 >= var29) {
               break;
            }

            Object var17 = var8.get(var43);
            int var18 = ((BigDecimal)var17).compareTo(var42);
            if (var18 <= 0) {
               break;
            }

            var43++;
         }

         int var44 = B(var2);
         int var23;
         if (var44 > 0) {
            var23 = var44;
         } else {
            var23 = var43 + 1;
         }

         I = var23;
         ArrayList var45 = new ArrayList(45);
         ItemStack var24;
         if (var7.isEmpty()) {
            var24 = null;
         } else {
            var24 = (ItemStack)var7.get(Math.min(var43, var7.size() - 1));
         }

         for (int var12 = 0; var12 < 45; var12++) {
            if (var12 == var43 && var24 != null) {
               int var38 = I;
               ItemStack var30 = A(var24, var1, var38);
               boolean var19 = var45.add(var30);
            } else {
               int var25;
               if (var12 < var43) {
                  var25 = var12;
               } else {
                  var25 = var12 - 1;
               }

               if (var25 >= 0) {
                  int var31 = var7.size();
                  if (var25 < var31) {
                     Object var32 = var7.get(var25);
                     int var36 = var12 + 1;
                     ItemStack var33 = A((ItemStack)var32, var36);
                     boolean var20 = var45.add(var33);
                     continue;
                  }
               }

               ItemStack var34 = ItemStack.EMPTY;
               boolean var21 = var45.add(var34);
            }
         }

         M = var0;
         E = var2;
         H = var4;
         recoveredState = var5;
         W = List.copyOf(var45);
         PrintStream var22 = System.out;
         String var35 = var3.requestedName();
         String var37 = String.valueOf(var3.status());
         long var39 = var3.generation();
         boolean var41;
         if (MinecraftProfileTextures.getDisplayedProfile() != null) {
            var41 = true;
         } else {
            var41 = false;
         }

         var22.println("FAKE_BALTOP_HEAD_REFRESH requested=" + var35 + " state=" + var37 + " generation=" + var39 + " targetProfile=" + var41);
      }
   }

   private static void A(String var0, BigDecimal var1) {
      String var2 = A();
      long var3 = System.currentTimeMillis();
      if (!var0.equals(L) || !T && !A(var3)) {
         synchronized (MoneyLeaderboard.class){

         label56: {
            long var7;
            try {
               var7 = System.currentTimeMillis();
               if (var0.equals(L) && (T || A(var7))) {
                  break label56;
               }
            } catch (Throwable var11) {
               throw var11;
            }

            try {
               L = var0;
               O = -1;
               Z = var7;
               T = true;
            } catch (Throwable var10) {
               throw var10;
            }

            CompletableFuture var6 = CompletableFuture.runAsync(() -> A(var2, var0, var1));
            return;
         }

         try {
         } catch (Throwable var9) {
            throw var9;
         }
            }
}
   }

   private static boolean A(long var0) {
      long var3;
      if (O > 0) {
         var3 = 300000L;
      } else {
         var3 = 30000L;
      }

      boolean var2;
      if (Z > 0L && var0 - Z < var3) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static void A(String apiKey, String requestKey, BigDecimal balance) {
      int ahead = 0;
      String previousPage = "";
      try {
         if (apiKey.isEmpty()) {
            B(requestKey, balance);
            return;
         }
         for (int page = 1; page <= 25 && ahead < 1000; page++) {
            HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create("https://api.donutsmp.net/v1/leaderboards/money/" + page))
               .timeout(Duration.ofSeconds(15))
               .header("Accept", "application/json")
               .header("Authorization", "Bearer " + apiKey).GET().build();
            HttpResponse<String> response = NetworkGuard.send(A, request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) return;
            ArrayList<BigDecimal> balances = A(response.body());
            if (balances.isEmpty()) {
               A(requestKey, ahead + 1);
               return;
            }
            String fingerprint = balances.get(0).toPlainString() + ":"
               + balances.get(balances.size() - 1).toPlainString() + ":" + balances.size();
            if (fingerprint.equals(previousPage)) return;
            for (BigDecimal otherBalance : balances) {
               if (ahead >= 1000) {
                  A(requestKey, 1001);
                  return;
               }
               if (otherBalance.compareTo(balance) <= 0) {
                  A(requestKey, ahead + 1);
                  return;
               }
               ahead++;
            }
            if (balances.size() < 10) {
               A(requestKey, ahead + 1);
               return;
            }
            Thread.sleep(225L);
            previousPage = fingerprint;
         }
         A(requestKey, Math.min(ahead, 1000) + 1);
      } catch (InterruptedException exception) {
         Thread.currentThread().interrupt();
      } catch (Exception exception) {
         // Original refresh keeps the last known result after a request failure.
      } finally {
         synchronized (MoneyLeaderboard.class) {
            if (requestKey.equals(L)) T = false;
         }
      }
   }

   private static void B(String var0, BigDecimal var1) throws Exception {
      int var2 = 0;

      for (int var3 = 1; var3 <= 23; var3++) {
         Builder var9 = HttpRequest.newBuilder();
         String var24 = "https://donutstats.org/leaderboards.php?page=" + var3;
         URI var25 = URI.create(var24);
         Builder var10 = var9.uri(var25);
         Duration var26 = Duration.ofSeconds(15L);
         Builder var11 = var10.timeout(var26);
         Builder var12 = var11.header("Accept", "text/html");
         Builder var13 = var12.header("User-Agent", "Core-Rigs/1.0");
         Builder var14 = var13.GET();
         HttpRequest var4 = var14.build();
         HttpClient var15 = A;
         BodyHandler var29 = BodyHandlers.ofString();
         HttpResponse var5 = NetworkGuard.send(var15, var4, var29);
         int var16 = var5.statusCode();
         if (var16 != 200) {
            return;
         }

         Pattern var17 = B;
         Object var27 = var5.body();
         Matcher var6 = var17.matcher((CharSequence)var27);
         boolean var7 = false;

         while (true) {
            boolean var18 = var6.find();
            if (!var18) {
               if (!var7) {
                  return;
               }

               Thread.sleep(75L);
               break;
            }

            var7 = true;

            BigDecimal var8;
            try {
               String var19 = var6.group(1);
               int var20 = Integer.parseInt(var19);
               String var21 = var6.group(2);
               String var28 = var6.group(3);
               var8 = A(var21, var28);
            } catch (RuntimeException var30) {
               continue;
            }

            if (var2 >= 1000) {
               A(var0, 1001);
               return;
            }

            int var23 = var8.compareTo(var1);
            if (var23 <= 0) {
               A(var0, var2 + 1);
               return;
            }

            var2++;
         }
      }

      A(var0, Math.min(1001, var2 + 1));
   }

   private static BigDecimal A(String var0, String var1) {
      BigDecimal var2 = new BigDecimal(var0.replace(",", ""));
      String var5;
      if (var1 == null) {
         var5 = "";
      } else {
         var5 = var1.toUpperCase(Locale.ROOT);
      }
      return var2.multiply(switch (var5) {
         case "K" -> new BigDecimal("1000");
         case "M" -> new BigDecimal("1000000");
         case "B" -> new BigDecimal("1000000000");
         case "T" -> new BigDecimal("1000000000000");
         case "Q" -> new BigDecimal("1000000000000000");
         default -> BigDecimal.ONE;
      });
   }

   private static ArrayList<BigDecimal> A(String var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null && !var0.isBlank()) {
         Matcher var2 = G.matcher(var0);

         while (true) {
            boolean var3 = var2.find();
            if (!var3) {
               return var1;
            }

            try {
               String var7 = var2.group(1);
               BigDecimal var6 = new BigDecimal(var7);
               boolean var4 = var1.add(var6);
            } catch (NumberFormatException var8) {
            }
         }
      } else {
         return var1;
      }
   }

   private static void A(String var0, int var1) {
      synchronized (MoneyLeaderboard.class){

      try {
         if (!var0.equals(L)) {
         } else {
            O = Math.max(1, Math.min(1001, var1));
            Z = System.currentTimeMillis();
            System.out.println("FAKE_BALTOP_REMOTE_RANK money=" + var0 + " rank=" + O);
         }
      } catch (Throwable var3) {
         throw var3;
      }
         }
}

   private static int B(String var0) {
      int var1;
      if (var0.equals(L)) {
         var1 = O;
      } else {
         var1 = -1;
      }

      return var1;
   }

   private static String A() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      return var0 != null && var0.ã() != null ? var0.ã().trim() : "";
   }

   private static ItemStack A(ItemStack var0, MinecraftClient var1, int var2) {
      ItemStack var3 = var0.copy();
      Object var8 = var0.get(DataComponentTypes.CUSTOM_NAME);
      Object var9 = var0.get(DataComponentTypes.LORE);
      Style var4 = A((Text)var8, A(16777215));
      Style var5 = A((LoreComponent)var9, 0, A(11184810));
      Style var6 = A((LoreComponent)var9, 1, A(16777215));
      Style var7 = A((LoreComponent)var9, 2, A(63878));
      Object var10 = var3.set(DataComponentTypes.PROFILE, C());
      Object var11 = var3.set(DataComponentTypes.CUSTOM_NAME, A(D(), var4));
      ComponentType var13 = DataComponentTypes.LORE;
      LoreComponent var14 = new LoreComponent(List.of(A(var5, var6, var7, var2)));
      Object var12 = var3.set(var13, var14);
      var3.setCount(1);
      return var3;
   }

   private static ProfileComponent C() {
      GameProfile var1 = MinecraftProfileTextures.getDisplayedProfile();
      ProfileComponent var3;
      if (var1 == null) {
         Charset var0 = StandardCharsets.UTF_8;
         GameProfile var2 = new GameProfile(UUID.nameUUIDFromBytes(("OfflinePlayer:" + D()).getBytes(var0)), D());
         var3 = ProfileComponent.ofStatic(var2);
      } else {
         var3 = ProfileComponent.ofStatic(var1);
      }

      return var3;
   }

   private static boolean A(ItemStack var0) {
      Identifier var1 = Registries.ITEM.getId(var0.getItem());
      boolean var2;
      if (var1 != null && "minecraft:player_head".equals(var1.toString())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean G() {
      String var0 = NovaSettings.getFakeMediaCustomName();
      boolean var1;
      if (NovaSettings.ø() && NovaSettings.isFakeMediaMasterEnabled() && NovaSettings.isFakeMediaUseCustomName() && var0 != null && !var0.isBlank()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean I() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.currentScreen != null ? VisualStatsScreenDecorator.E(var0.currentScreen) : false;
   }

   private static boolean A(ItemStack var0, MinecraftClient var1) {
      if (var0 != null && var1 != null && var1.getSession() != null) {
         String var2 = var1.getSession().getSessionId();
         if (var2 != null && !var2.isBlank()) {
            Object var3 = var0.get(DataComponentTypes.CUSTOM_NAME);
            String var4;
            if ((Text)var3 == null) {
               var4 = var0.getName().getString();
            } else {
               var4 = ((Text)var3).getString();
            }

            boolean var5;
            if (var4 != null && var2.equalsIgnoreCase(var4.trim())) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static ItemStack A(ItemStack var0, int var1) {
      Object var9 = var0.get(DataComponentTypes.LORE);
      if ((LoreComponent)var9 != null && ((LoreComponent)var9).lines() != null) {
         ArrayList var2 = new ArrayList(((LoreComponent)var9).lines().size());
         boolean var3 = false;
         Iterator var4 = ((LoreComponent)var9).lines().iterator();

         while (true) {
            boolean var10 = var4.hasNext();
            if (!var10) {
               if (!var3) {
                  return var0;
               }

               ItemStack var29 = var0.copy();
               ComponentType var26 = DataComponentTypes.LORE;
               LoreComponent var28 = new LoreComponent(var2);
               Object var20 = var29.set(var26, var28);
               return var29;
            }

            Object var11 = var4.next();
            if ((Text)var11 != null) {
               MutableText var5 = Text.empty();
               Style var21 = Style.EMPTY;
               List var12 = ((Text)var11).getWithStyle(var21);
               Iterator var6 = var12.iterator();

               while (true) {
                  boolean var13 = var6.hasNext();
                  if (!var13) {
                     boolean var14 = var2.add(var5);
                     break;
                  }

                  Object var15 = var6.next();
                  String var7 = ((Text)var15).getString();
                  Pattern var16 = V;
                  Matcher var17 = var16.matcher(var7);
                  String var22 = "#" + var1;
                  String var8 = var17.replaceAll(var22);
                  boolean var23 = var8.equals(var7);
                  boolean var24;
                  if (!var23) {
                     var24 = true;
                  } else {
                     var24 = false;
                  }

                  boolean var18 = var3 | var24;
                  var3 = var18;
                  Style var27 = ((Text)var15).getStyle();
                  MutableText var25 = A(var8, var27);
                  MutableText var19 = var5.append(var25);
               }
            }
         }
      } else {
         return var0;
      }
   }

   private static BigDecimal C(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Object var3 = var0.get(DataComponentTypes.LORE);
         if ((LoreComponent)var3 != null && ((LoreComponent)var3).lines() != null) {
            Iterator var1 = ((LoreComponent)var3).lines().iterator();

            while (true) {
               boolean var4 = var1.hasNext();
               if (!var4) {
                  return null;
               }

               Object var5 = var1.next();
               if ((Text)var5 != null) {
                  String var6 = ((Text)var5).getString();
                  BigDecimal var2 = C(var6);
                  if (var2 != null) {
                     return var2;
                  }
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static BigDecimal C(String var0) {
      if (var0 == null) {
         return null;
      }

      Matcher var1 = J.matcher(var0);
      if (!var1.find()) {
         return null;
      }

      BigDecimal var2;
      byte var4;
      label176: {
         String var3;
         label177: {
            label178: {
               label179: {
                  label180: {
                     try {
                        var2 = new BigDecimal(var1.group(1).replace(",", ""));
                        Locale var8 = Locale.ROOT;
                        var3 = var1.group(2).toUpperCase(var8);
                        var4 = -1;
                        switch (var3.hashCode()) {
                           case 66:
                              break label179;
                           case 75:
                              break;
                           case 77:
                              break label180;
                           case 81:
                              break label177;
                           case 84:
                              break label178;
                           default:
                              break label176;
                        }
                     } catch (NumberFormatException var22) {
                        return null;
                     }

                     try {
                        if (var3.equals("K")) {
                           var4 = 0;
                        }
                        break label176;
                     } catch (NumberFormatException var21) {
                        return null;
                     }
                  }

                  try {
                     if (var3.equals("M")) {
                        var4 = 1;
                     }
                     break label176;
                  } catch (NumberFormatException var20) {
                     return null;
                  }
               }

               try {
                  if (var3.equals("B")) {
                     var4 = 2;
                  }
                  break label176;
               } catch (NumberFormatException var19) {
                  return null;
               }
            }

            try {
               if (var3.equals("T")) {
                  var4 = 3;
               }
               break label176;
            } catch (NumberFormatException var18) {
               return null;
            }
         }

         try {
            if (var3.equals("Q")) {
               var4 = 4;
            }
         } catch (NumberFormatException var17) {
            return null;
         }
      }

      BigDecimal var7;
      label181: {
         label182: {
            label183: {
               label184: {
                  label185: {
                     label186: {
                        try {
                           switch (var4) {
                              case 0:
                                 break;
                              case 1:
                                 break label186;
                              case 2:
                                 break label185;
                              case 3:
                                 break label184;
                              case 4:
                                 break label183;
                              default:
                                 break label182;
                           }
                        } catch (NumberFormatException var16) {
                           return null;
                        }

                        try {
                           var7 = new BigDecimal("1000");
                           break label181;
                        } catch (NumberFormatException var15) {
                           return null;
                        }
                     }

                     try {
                        var7 = new BigDecimal("1000000");
                        break label181;
                     } catch (NumberFormatException var14) {
                        return null;
                     }
                  }

                  try {
                     var7 = new BigDecimal("1000000000");
                     break label181;
                  } catch (NumberFormatException var13) {
                     return null;
                  }
               }

               try {
                  var7 = new BigDecimal("1000000000000");
                  break label181;
               } catch (NumberFormatException var12) {
                  return null;
               }
            }

            try {
               var7 = new BigDecimal("1000000000000000");
               break label181;
            } catch (NumberFormatException var11) {
               return null;
            }
         }

         try {
            var7 = BigDecimal.ONE;
         } catch (NumberFormatException var10) {
            return null;
         }
      }

      try {
         return var2.multiply(var7);
      } catch (NumberFormatException var9) {
         return null;
      }
   }

   private static boolean B() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.currentScreen != null && var0.currentScreen.getTitle() != null) {
         String var1 = var0.currentScreen.getTitle().getString();
         if (var1 == null) {
            return false;
         }

         String var2 = var1.toLowerCase(Locale.ROOT);
         boolean var4;
         if (!var2.contains("most money") && !var2.matches("^\\s*money\\s*(?:\\(\\s*page\\s+\\d+\\s*\\))?\\s*$")) {
            var4 = false;
         } else {
            var4 = true;
         }

         boolean var3;
         if (!var4 || var2.contains("page") && !var2.matches(".*page\\s+1\\b.*")) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      } else {
         return false;
      }
   }

   private static String D() {
      String var0 = NovaSettings.getFakeMediaCustomName();
      if (NovaSettings.ø() && NovaSettings.isFakeMediaMasterEnabled() && NovaSettings.isFakeMediaUseCustomName() && var0 != null && !var0.isBlank()) {
         return var0.trim();
      }

      String var1 = NovaSettings.getFakeStatsName();
      return var1 != null && !var1.isBlank() ? var1.trim() : "GRANDfn";
   }

   private static String H() {
      String var0 = NovaSettings.ģ();
      if (var0 != null && !var0.isBlank()) {
         String var2 = var0.trim();
         String var1;
         if (var2.startsWith("$")) {
            var1 = var2;
         } else {
            var1 = "$" + var2;
         }

         return var1;
      } else {
         return "$0";
      }
   }

   private static MutableText A(Style var0, Style var1, Style var2, int var3) {
      MutableText var4 = Text.empty();
      MutableText var5 = var4.append(A("Money: ", var0));
      MutableText var6 = var4.append(A(H() + " ", var1));
      MutableText var7 = var4.append(A("(#" + var3 + ")", var2));
      return var4;
   }

   private static MutableText A(String var0, Style var1) {
      return Text.literal(var0).setStyle(var1);
   }

   private static Style A(LoreComponent var0, int var1, Style var2) {
      if (var0 != null && var0.lines() != null) {
         Iterator var4 = var0.lines().iterator();

         while (true) {
            boolean var8 = var4.hasNext();
            if (!var8) {
               return var2;
            }

            Object var9 = var4.next();
            if ((Text)var9 != null) {
               Style var3 = Style.EMPTY;
               List var10 = ((Text)var9).getWithStyle(var3);
               Iterator var5 = var10.iterator();

               while (true) {
                  boolean var11 = var5.hasNext();
                  if (!var11) {
                     break;
                  }

                  Object var12 = var5.next();
                  String var6 = ((Text)var12).getString();
                  if (var6 != null) {
                     boolean var13 = var6.isBlank();
                     if (!var13) {
                        Locale var19 = Locale.ROOT;
                        String var7 = var6.toLowerCase(var19);

                        if (switch (var1) {
                           case 0 -> var7.contains("money");
                           case 1 -> {
                              boolean var17 = var6.contains("$");
                              if (var17) {
                                 boolean var18 = var7.contains("money");
                                 if (!var18) {
                                    yield true;
                                 }
                              }

                              yield false;
                           }
                           case 2 -> {
                              boolean var14 = var6.contains("(#");
                              if (!var14) {
                                 boolean var15 = var6.matches(".*#\\d+.*");
                                 if (!var15) {
                                    yield false;
                                 }
                              }

                              yield true;
                           }
                           default -> false;
                        }) {
                           return ((Text)var12).getStyle();
                        }
                     }
                  }
               }
            }
         }
      } else {
         return var2;
      }
   }

   private static Style A(Text var0, Style var1) {
      if (var0 != null) {
         Iterator var2 = var0.getWithStyle(Style.EMPTY).iterator();

         while (true) {
            boolean var3 = var2.hasNext();
            if (!var3) {
               break;
            }

            Object var4 = var2.next();
            String var5 = ((Text)var4).getString();
            if (var5 != null) {
               String var6 = ((Text)var4).getString();
               boolean var7 = var6.isBlank();
               if (!var7) {
                  return ((Text)var4).getStyle();
               }
            }
         }
      }

      return var1;
   }

   private static Style A(int var0) {
      return Style.EMPTY.withColor(var0).withBold(true).withItalic(false);
   }
}
