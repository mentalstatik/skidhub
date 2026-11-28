package dev.nova.client.module.media;
import dev.nova.client.module.media.MinecraftProfileTextures;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;

import com.mojang.authlib.GameProfile;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.network.NetworkGuard;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public final class FakeMediaSettings {
   private static final String C = "\ud83d\udcf9";
   private static final int H = 16711935;
   private static final int D = 3974394;
   private static final int G = 12105912;
   private static String A = "Player";
   private static volatile SkinTextures E;
   private static volatile String F = "";
   private static volatile boolean B;

   private FakeMediaSettings() {
   }

   public static void A() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null) {
         ClientPlayNetworkHandler var1 = var0.getNetworkHandler();
         if (var1 != null) {
            A = D(var1.getProfile().name());
         }
      }
   }

   public static boolean H() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      boolean var1;
      if (var0 != null && var0.j() && var0.å()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean D() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      boolean var1;
      if (H() && var0 != null && var0.Å()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean M() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      boolean var1;
      if (!D() && (!H() || var0 == null || !var0.ý())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean L() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      boolean var1;
      if (M() && var0 != null && var0.M()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean B() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      boolean var1;
      if (M() && var0 != null && var0.Ø()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean F() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      boolean var1;
      if (M() && var0 != null && var0.u()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static SkinTextures B(GameProfile var0) {
      return MinecraftProfileTextures.A(var0);
   }

   public static SkinTextures A(Object var0) {
      return MinecraftProfileTextures.A(var0);
   }

   public static void J() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      if (var0 != null) {
         String var1 = var0.l();
      }

      if (var0 != null) {
         var0.F(true);
         var0.K(true);
         var0.D(true);
         var0.A(true);
         var0.Q(true);
      }

      P();
      MinecraftProfileTextures.refreshProfile();
   }

   public static void P() {
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      if (var0 == null) {
         System.err.println("[FakeMediaUI][TEMP] legacy settings sync skipped: client state unavailable");
      } else {
         NovaSettings.A(var0.l(), var0.j(), var0.å(), var0.ý(), var0.Å(), var0.Ø(), var0.u(), var0.M());
      }
   }

   public static void A(String var0) {
      MinecraftProfileTextures.refreshProfile();
   }

   public static void A(String var0, boolean var1) {
      MinecraftProfileTextures.refreshProfile();
   }

   public static boolean A(GameProfile var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      boolean var2;
      if (var0 != null && var1 != null && var1.player != null && var0.id() != null && var0.id().equals(var1.player.getUuid())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

    private static void E(String string) {
        String string2 = string.replaceAll("[^A-Za-z0-9_]", "");
        if (string2.isBlank()) {
            B = false;
            return;
        }
        try (InputStream inputStream = FakeMediaSettings.C(string2);){
            NativeImage nativeImage = NativeImage.read((InputStream)inputStream);
            Identifier identifier = Identifier.of((String)"casinorigger", (String)("fake_media_skin_" + string2.toLowerCase(Locale.ROOT)));
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            if (minecraftClient == null) {
                nativeImage.close();
                B = false;
                return;
            }
            minecraftClient.execute(() -> {
                SkinTextures skinTextures;
                TextureManager textureManager = minecraftClient.getTextureManager();
                NativeImageBackedTexture nativeImageBackedTexture = new NativeImageBackedTexture(() -> "fake_media_skin", nativeImage);
                textureManager.registerTexture(identifier, (AbstractTexture)nativeImageBackedTexture);
                AssetInfo.TextureAssetInfo textureAssetInfo = new AssetInfo.TextureAssetInfo(identifier);
                UUID uUID = minecraftClient.player != null ? minecraftClient.player.getUuid() : minecraftClient.getGameProfile().id();
                E = skinTextures = new SkinTextures((AssetInfo.TextureAsset)textureAssetInfo, null, null, DefaultSkinHelper.getSkinTextures((UUID)uUID).model(), true);
                FakeMediaSettings.A(minecraftClient);
                B = false;
            });
            return;
        }
        catch (Exception exception) {
            B = false;
        }
    }

   private static void A(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         SkinTextures var3 = var0.player.getSkin();
         if (var0.worldRenderer != null) {
            var0.worldRenderer.reload();
         }

         ClientPlayNetworkHandler var2 = var0.getNetworkHandler();
         if (var2 != null) {
            GameProfile var1 = var2.getProfile();
            if (var1 != null) {
               SkinTextures var4 = B(var1);
            }
         }
      }
   }

   public static String I() {
      String var0;
      if (D()) {
         var0 = A(16711935) + "\ud83d\udcf9" + A(3974394) + "+§r";
      } else {
         var0 = "";
      }

      return var0 + K();
   }

   public static Text N() {
      MutableText var1 = Text.empty();
      if (D()) {
         Style var0 = Style.EMPTY;
         MutableText var2 = var1.append(Text.literal("\ud83d\udcf9").setStyle(var0.withColor(TextColor.fromRgb(16711935))));
         Style var5 = Style.EMPTY;
         MutableText var3 = var1.append(Text.literal("+").setStyle(var5.withColor(TextColor.fromRgb(3974394))));
      }

      Style var6 = Style.EMPTY;
      MutableText var4 = var1.append(Text.literal(K()).setStyle(var6.withColor(TextColor.fromRgb(12105912))));
      return var1;
   }

   public static boolean C() {
      if (!H()) {
         return false;
      }

      boolean var0;
      if (!E().equalsIgnoreCase(D(A))) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static String O() {
      return E();
   }

   private static String E() {
      CasinoRiggerClient var1 = CasinoRiggerClient.getInstance();
      if (var1 != null) {
         String var0 = var1.l();
         if (var0 != null && !var0.trim().isEmpty()) {
            return var0.trim();
         }
      }

      return K();
   }

   public static Text A(Text var0) {
      if (L() && var0 != null) {
         String var1 = var0.getString();
         if (var1 != null && !var1.isBlank() && var1.contains(A)) {
            MutableText var2 = Text.empty();
            int var3 = 0;

            while (true) {
               int var9 = var1.length();
               if (var3 >= var9) {
                  break;
               }

               String var10 = A;
               int var4 = var1.indexOf(var10, var3);
               if (var4 < 0) {
                  MutableText var5 = var2.append(Text.literal(var1.substring(var3)).setStyle(var0.getStyle()));
                  break;
               }

               if (var4 > var3) {
                  String var11 = var1.substring(var3, var4);
                  MutableText var12 = Text.literal(var11);
                  Style var18 = var0.getStyle();
                  MutableText var13 = var12.setStyle(var18);
                  MutableText var6 = var2.append(var13);
               }

               Text var14 = N();
               MutableText var15 = var14.copy();
               MutableText var7 = var2.append(var15);
               String var16 = A;
               int var17 = var16.length();
               int var8 = var4 + var17;
               var3 = var8;
            }

            return var2;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static String K() {
      CasinoRiggerClient var1 = CasinoRiggerClient.getInstance();
      if (var1 != null && var1.ý()) {
         String var0 = var1.l();
         if (var0 != null && !var0.trim().isEmpty()) {
            return var0.trim();
         }
      }

      return D(A);
   }

   private static String D(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();

         while (true) {
            boolean var2 = var1.startsWith("+");
            if (!var2) {
               boolean var3 = var1.startsWith("?+");
               if (!var3) {
                  if (var1.isBlank()) {
                     var1 = "Player";
                  }

                  return var1;
               }
            }

            boolean var4 = var1.startsWith("+");
            String var7;
            if (var4) {
               String var5 = var1.substring(1);
               var7 = var5.trim();
            } else {
               String var6 = var1.substring(2);
               var7 = var6.trim();
            }

            var1 = var7;
         }
      } else {
         return "Player";
      }
   }

   private static String A(int var0) {
      Object[] var2 = new Object[]{var0};
      String var1 = String.format("%06X", var2);
      return "§x§" + var1.charAt(0) + "§" + var1.charAt(1) + "§" + var1.charAt(2) + "§" + var1.charAt(3) + "§" + var1.charAt(4) + "§" + var1.charAt(5);
   }

   private static InputStream C(String var0) throws Exception {
      Exception var1 = null;
      String[] var2 = new String[]{"https://mc-heads.net/skin/" + var0, "https://minotar.net/skin/" + var0};

      for (int var3 = 0; var3 < var2.length; var3++) {
         String var5 = var2[var3];
         String var4 = var5;

         try {
            String var6 = var4;
            return B(var6);
         } catch (Exception var9) {
            var1 = var9;
         }
      }

      if (var1 != null) {
         throw var1;
      }

      IllegalStateException var8 = new IllegalStateException("No skin sources available");
      throw var8;
   }

   private static InputStream B(String var0) throws Exception {
      Redirect var1 = Redirect.NORMAL;
      HttpResponse var2 = NetworkGuard.send(
         HttpClient.newBuilder().followRedirects(var1).build(),
         HttpRequest.newBuilder(URI.create(var0)).header("User-Agent", "CasinoRigger/1.0").GET().build(),
         BodyHandlers.ofInputStream()
      );
      if (var2.statusCode() >= 200 && var2.statusCode() < 300) {
         return (InputStream)var2.body();
      }

      try {
         ((InputStream)var2.body()).close();
      } catch (Exception var5) {
      }

      IllegalStateException var3 = new IllegalStateException("HTTP " + var2.statusCode() + " for " + var0);
      throw var3;
   }
}
