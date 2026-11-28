package dev.nova.client.module.media;

import com.google.common.collect.ArrayListMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.network.NetworkGuard;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.PlayerSkinTextureDownloader;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.SkinAssetInfo;

public final class MinecraftProfileTextures {
   private static final Pattern PROFILE_ID_PATTERN = Pattern.compile("\"id\"\\s*:\\s*\"([0-9a-fA-F]{32})\"");
   private static final Pattern PROFILE_NAME_PATTERN = Pattern.compile("\"name\"\\s*:\\s*\"([A-Za-z0-9_]{1,16})\"");
   private static final Pattern TEXTURE_VALUE_PATTERN = Pattern.compile("\"value\"\\s*:\\s*\"([A-Za-z0-9+/=]+)\"");
   private static final Pattern TEXTURE_SIGNATURE_PATTERN = Pattern.compile("\"signature\"\\s*:\\s*\"([A-Za-z0-9+/=]+)\"");
   private static final Pattern SKIN_URL_PATTERN = Pattern.compile("\"SKIN\"\\s*:\\s*\\{.*?\"url\"\\s*:\\s*\"([^\"]+)\"", 32);
   private static final Pattern CAPE_URL_PATTERN = Pattern.compile("\"CAPE\"\\s*:\\s*\\{.*?\"url\"\\s*:\\s*\"([^\"]+)\"", 32);
   private static final Pattern SLIM_MODEL_PATTERN = Pattern.compile("\"SKIN\"\\s*:\\s*\\{.*?\"metadata\"\\s*:\\s*\\{.*?\"model\"\\s*:\\s*\"slim\"", 34);
   private static final HttpClient httpClient;
   private static final AtomicLong generationCounter;
   private static final ConcurrentHashMap<String, MinecraftProfileTextures.CachedProfile> profileCache;
   private static volatile ProfileTextureState currentState = ProfileTextureState.idle();
   private static volatile GameProfile displayedProfile;
   private static volatile long retryAfterMillis;

   private MinecraftProfileTextures() {
   }

   public static SkinTextures A(Object var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return isProfileOverrideEnabled() && var1 != null && var1.player != null && var0 == var1.player ? getReadyTextures() : null;
   }

   public static SkinTextures A(GameProfile var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (isProfileOverrideEnabled() && var0 != null && var0.id() != null && var1 != null && var1.player != null) {
         ProfileTextureState var2 = ensureProfileLoaded();
         boolean var3 = var0.id().equals(var1.player.getUuid());
         boolean var4;
         if (var2.profileId() != null && var0.id().equals(var2.profileId())) {
            var4 = true;
         } else {
            var4 = false;
         }

         return !var3 && !var4 ? null : getReadyTextures();
      } else {
         return null;
      }
   }

   public static GameProfile getDisplayedProfile() {
      ProfileTextureState var0 = ensureProfileLoaded();
      if (var0.status() == ProfileTextureState.LoadStatus.READY && var0.profileId() != null) {
         GameProfile var1 = displayedProfile;
         GameProfile var2;
         if (displayedProfile != null && var0.profileId().equals(displayedProfile.id())) {
            var2 = var1;
         } else {
            var2 = null;
         }

         return var2;
      } else {
         return null;
      }
   }

   public static ProfileTextureState getState() {
      return ensureProfileLoaded();
   }

   public static void refreshProfile() {
      long var0 = generationCounter.incrementAndGet();
      System.out.println("[FakeMediaUI][TEMP] profile reset/apply generation=" + var0 + " requested=" + getRequestedName());
      currentState = ProfileTextureState.idle(var0);
      displayedProfile = null;
      retryAfterMillis = 0L;
      if (isProfileOverrideEnabled()) {
         ProfileTextureState var2 = ensureProfileLoaded();
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3 != null && var2.status() == ProfileTextureState.LoadStatus.READY) {
            var3.execute(() -> A(var3));
         }
      }
   }

   private static SkinTextures getReadyTextures() {
      ProfileTextureState var0 = ensureProfileLoaded();
      SkinTextures var1;
      if (var0.status() == ProfileTextureState.LoadStatus.READY) {
         var1 = var0.textures();
      } else {
         var1 = null;
      }

      return var1;
   }

   private static ProfileTextureState ensureProfileLoaded() {
      if (!isProfileOverrideEnabled()) {
         return currentState;
      }

      String var0 = getRequestedName();
      if (var0.isEmpty()) {
         return currentState;
      }

      ProfileTextureState var1 = currentState;
      if (!var0.equalsIgnoreCase(currentState.requestedName()) || var1.status() == ProfileTextureState.LoadStatus.FAILED && System.currentTimeMillis() >= retryAfterMillis) {
         synchronized (MinecraftProfileTextures.class){

         ProfileTextureState var9;
         label87: {
            try {
               var9 = currentState;
               if (var0.equalsIgnoreCase(currentState.requestedName())
                  && (
                     var9.status() == ProfileTextureState.LoadStatus.LOADING
                        || var9.status() == ProfileTextureState.LoadStatus.READY
                        || var9.status() == ProfileTextureState.LoadStatus.FAILED && System.currentTimeMillis() < retryAfterMillis
                  )) {
                  break label87;
               }
            } catch (Throwable var14) {
               throw var14;
            }

            long var2;
            try {
               var2 = generationCounter.incrementAndGet();
               Object var6 = profileCache.get(F(var0));
               if ((MinecraftProfileTextures.CachedProfile)var6 != null) {
                  System.out.println("[FakeMediaUI][TEMP] profile cache hit requested=" + var0);
                  ProfileTextureState var10 = ((MinecraftProfileTextures.CachedProfile)var6).state();
                  currentState = ProfileTextureState.ready(
                     var0, var10.resolvedName(), var10.profileId(), var10.skinTexture(), var10.capeTexture(), var10.skinType(), var10.textures(), var2
                  );
                  displayedProfile = ((MinecraftProfileTextures.CachedProfile)var6).profile();
                  ProfileTextureState var8 = currentState;
                  return var8;
               }
            } catch (Throwable var13) {
               throw var13;
            }

            try {
               currentState = ProfileTextureState.loading(var0, var2);
               System.out.println("[FakeMediaUI][TEMP] profile lookup started requested=" + var0 + " generation=" + var2);
               Thread var4 = new Thread(() -> D(var0, var2), "CoreRigs-FakeVisualProfile-" + var2);
               var4.setDaemon(true);
               var4.start();
               ProfileTextureState var7 = currentState;
               return var7;
            } catch (Throwable var12) {
               throw var12;
            }
         }

         try {
            return var9;
         } catch (Throwable var11) {
            throw var11;
         }
            }
} else {
         return var1;
      }
   }

   private static void D(String var0, long var1) {
      MinecraftProfileTextures.TextureImage var3 = null;
      MinecraftProfileTextures.TextureImage var4 = null;

      MinecraftProfileTextures.ProfileTextures var5;
      MinecraftProfileTextures.TextureImage var7;
      try {
         var5 = D(var0);
         var7 = A(var5.skinUrl(), A("skin", var5.profileId(), var5.skinUrl()), true);
         var3 = var7;
         label44:
         if (var5.capeUrl() != null) {
            try {
               var3 = var7;
               var4 = A(var5.capeUrl(), A("cape", var5.profileId(), var5.capeUrl()), false);
               var3 = var7;
            } catch (Exception var12) {
               System.err.println("[FakeMediaUI][TEMP] optional cape texture lookup failed requested=" + var0 + " cause=" + var12);
               var3 = var7;
               var4 = null;
               var3 = var7;
               break label44;
            }

            var3 = var7;
         }
      } catch (Exception var13) {
         System.err.println("[FakeMediaUI][TEMP] profile/texture lookup failed requested=" + var0 + " generation=" + var1 + " cause=" + var13);
         A(var3);
         A(var4);
         A(var0, var1);
         return;
      }

      MinecraftClient var6;
      try {
         var6 = MinecraftClient.getInstance();
         var3 = var7;
         if (var6 == null) {
            A(var7);
            A(var4);
            A(var0, var1);
            var3 = var7;
            return;
         }
      } catch (Exception var11) {
         System.err.println("[FakeMediaUI][TEMP] profile/texture lookup failed requested=" + var0 + " generation=" + var1 + " cause=" + var11);
         A(var3);
         A(var4);
         A(var0, var1);
         return;
      }

      try {
         final TextureImage capeImage = var4;
         var6.execute(() -> A(var6, var0, var1, var5, var7, capeImage));
         var3 = var7;
      } catch (Exception var10) {
         System.err.println("[FakeMediaUI][TEMP] profile/texture lookup failed requested=" + var0 + " generation=" + var1 + " cause=" + var10);
         A(var3);
         A(var4);
         A(var0, var1);
      }
   }

   private static void A(
      MinecraftClient var0,
      String var1,
      long var2,
      MinecraftProfileTextures.ProfileTextures var4,
      MinecraftProfileTextures.TextureImage var5,
      MinecraftProfileTextures.TextureImage var6
   ) {
      if (!B(var1, var2)) {
         A(var5);
         A(var6);
      } else {
         TextureManager var14 = var0.getTextureManager();
         Identifier var23 = var5.textureId();
         NativeImageBackedTexture var7 = new NativeImageBackedTexture(() -> "core_rigs_fake_media_skin", var5.image());
         var14.registerTexture(var23, var7);
         System.out.println("[FakeMediaUI][TEMP] skin texture registered id=" + var5.textureId() + " requested=" + var1);
         SkinAssetInfo var8 = new SkinAssetInfo(var5.textureId(), var4.skinUrl());
         SkinAssetInfo var9 = null;
         if (var6 != null) {
            TextureManager var15 = var0.getTextureManager();
            Identifier var24 = var6.textureId();
            NativeImageBackedTexture var27 = new NativeImageBackedTexture(() -> "core_rigs_fake_media_cape", var6.image());
            var15.registerTexture(var24, var27);
            System.out.println("[FakeMediaUI][TEMP] cape texture registered id=" + var6.textureId() + " requested=" + var1);
            SkinAssetInfo var16 = new SkinAssetInfo(var6.textureId(), var4.capeUrl());
            var9 = var16;
         }

         PlayerSkinType var21;
         if (var4.slim()) {
            var21 = PlayerSkinType.SLIM;
         } else {
            var21 = PlayerSkinType.WIDE;
         }

         SkinTextures var10 = new SkinTextures(var8, var9, null, var21, true);
         String var25 = var4.profileName();
         UUID var28 = var4.profileId();
         Identifier var32 = var5.textureId();
         Identifier var36;
         if (var6 == null) {
            var36 = null;
         } else {
            var36 = var6.textureId();
         }

         ProfileTextureState var11 = ProfileTextureState.ready(var1, var25, var28, var32, var36, var21, var10, var2);
         Property var22;
         if (var4.textureSignature() == null) {
            var22 = new Property("textures", var4.textureValue());
         } else {
            var22 = new Property("textures", var4.textureValue(), var4.textureSignature());
         }

         ArrayListMultimap var12 = ArrayListMultimap.create();
         boolean var17 = var12.put("textures", var22);
         UUID var29 = var4.profileId();
         String var33 = var4.profileName();
         PropertyMap var35 = new PropertyMap(var12);
         GameProfile var13 = new GameProfile(var29, var33, var35);
         displayedProfile = var13;
         currentState = var11;
         ConcurrentHashMap var18 = profileCache;
         String var26 = F(var1);
         MinecraftProfileTextures.CachedProfile var30 = new MinecraftProfileTextures.CachedProfile(var11, var13);
         Object var19 = var18.put(var26, var30);
         PrintStream var20 = System.out;
         String var31 = var4.profileName();
         String var34;
         if (var4.slim()) {
            var34 = "slim";
         } else {
            var34 = "classic";
         }

         var20.println("[FakeMediaUI][TEMP] profile published requested=" + var1 + " resolved=" + var31 + " model=" + var34);
         retryAfterMillis = 0L;
         A(var0);
      }
   }

   private static MinecraftProfileTextures.ProfileTextures D(String var0) throws Exception {
      String var1 = A("https://api.mojang.com/users/profiles/minecraft/" + URLEncoder.encode(var0, StandardCharsets.UTF_8));
      Matcher var2 = PROFILE_ID_PATTERN.matcher(var1);
      if (!var2.find()) {
         IllegalStateException var15 = new IllegalStateException("Minecraft profile not found");
         throw var15;
      }

      String var3 = var2.group(1);
      UUID var4 = B(var3);
      Matcher var5 = PROFILE_NAME_PATTERN.matcher(var1);
      if (var5.find()) {
         var0 = var5.group(1);
      }

      String var6 = A("https://sessionserver.mojang.com/session/minecraft/profile/" + var3 + "?unsigned=false");
      Matcher var7 = TEXTURE_VALUE_PATTERN.matcher(var6);
      if (!var7.find()) {
         IllegalStateException var16 = new IllegalStateException("Minecraft textures property missing");
         throw var16;
      }

      String var8 = var7.group(1);
      Charset var20 = StandardCharsets.UTF_8;
      String var9 = new String(Base64.getDecoder().decode(var8), var20);
      Matcher var10 = TEXTURE_SIGNATURE_PATTERN.matcher(var6);
      String var19;
      if (var10.find()) {
         var19 = var10.group(1);
      } else {
         var19 = null;
      }

      Matcher var11 = SKIN_URL_PATTERN.matcher(var9);
      if (!var11.find()) {
         IllegalStateException var17 = new IllegalStateException("Minecraft skin URL missing");
         throw var17;
      }

      String var12 = E(var11.group(1));
      String var13 = null;
      Matcher var14 = CAPE_URL_PATTERN.matcher(var9);
      if (var14.find()) {
         var13 = E(var14.group(1));
      }

      return new MinecraftProfileTextures.ProfileTextures(var4, var0, var12, var13, SLIM_MODEL_PATTERN.matcher(var9).find(), var8, var19);
   }

   private static MinecraftProfileTextures.TextureImage A(String var0, Identifier var1, boolean var2) throws Exception {
      InputStream var3 = C(var0);

      MinecraftProfileTextures.TextureImage var5;
      label58: {
         Throwable var7;
         label48: {
            NativeImage var6;
            label54: {
               NativeImage var4;
               try {
                  var4 = NativeImage.read(var3);
                  if (var2) {
                     var6 = A(var4, var0);
                     break label54;
                  }
               } catch (Throwable var12) {
                  var7 = var12;
                  if (var3 == null) {
                     throw var12;
                  }
                  break label48;
               }

               try {
                  var6 = var4;
               } catch (Throwable var11) {
                  var7 = var11;
                  if (var3 == null) {
                     throw var11;
                  }
                  break label48;
               }
            }

            try {
               var5 = new MinecraftProfileTextures.TextureImage(var1, var6);
               break label58;
            } catch (Throwable var10) {
               var7 = var10;
               if (var3 == null) {
                  throw var10;
               }
            }
         }

         try {
            var3.close();
         } catch (Throwable var9) {
            var7.addSuppressed(var9);
         }

         throw dev.nova.client.util.ReconstructedExceptions.rethrow(var7);
      }

      if (var3 != null) {
         var3.close();
      }

      return var5;
   }

   private static String A(String var0) throws Exception {
      HttpResponse var1 = NetworkGuard.send(
         httpClient,
         HttpRequest.newBuilder(URI.create(var0))
            .timeout(Duration.ofSeconds(15L))
            .header("Accept", "application/json")
            .header("User-Agent", "Core-Rigs/1.0")
            .GET()
            .build(),
         BodyHandlers.ofString()
      );
      if (var1.statusCode() >= 200 && var1.statusCode() < 300) {
         return (String)var1.body();
      }

      IllegalStateException var2 = new IllegalStateException("HTTP " + var1.statusCode());
      throw var2;
   }

   private static InputStream C(String var0) throws Exception {
      HttpResponse var1 = NetworkGuard.send(
         httpClient,
         HttpRequest.newBuilder(URI.create(var0)).timeout(Duration.ofSeconds(15L)).header("User-Agent", "Core-Rigs/1.0").GET().build(),
         BodyHandlers.ofInputStream()
      );
      if (var1.statusCode() >= 200 && var1.statusCode() < 300) {
         return (InputStream)var1.body();
      }

      ((InputStream)var1.body()).close();
      IllegalStateException var2 = new IllegalStateException("HTTP " + var1.statusCode());
      throw var2;
   }

   private static NativeImage A(NativeImage var0, String var1) throws Exception {
      Object var4;
      try {
         Class[] var5 = new Class[]{NativeImage.class, String.class};
         Method var2 = dev.nova.client.loader.MappedReflection.getDeclaredMethod(PlayerSkinTextureDownloader.class, "remapTexture", var5);
         var2.setAccessible(true);
         Object[] var6 = new Object[]{var0, var1};
         var4 = NetworkGuard.invoke(var2, null, var6);
      } catch (InvocationTargetException var8) {
         Throwable var3 = var8.getCause();
         if (var3 instanceof Exception) {
            throw (Exception)var3;
         }

         throw var8;
      }

      return (NativeImage)var4;
   }

   private static Identifier A(String var0, UUID var1, String var2) {
      String var3 = Integer.toUnsignedString(var2.hashCode(), 16);
      return Identifier.of("core-rigs", "fake_media/" + var0 + "/" + var1.toString().replace("-", "") + "_" + var3);
   }

   private static void A(MinecraftClient var0) {
      if (var0.player != null) {
         SkinTextures var1 = var0.player.getSkin();
      }

      if (var0.worldRenderer != null) {
         var0.worldRenderer.reload();
      }
   }

   private static void A(String var0, long var1) {
      synchronized (MinecraftProfileTextures.class){

      try {
         if (B(var0, var1)) {
            currentState = ProfileTextureState.failed(var0, var1);
            displayedProfile = null;
            retryAfterMillis = System.currentTimeMillis() + 5000L;
            System.err.println("[FakeMediaUI][TEMP] missing profile preview asset requested=" + var0 + " generation=" + var1);
         }
      } catch (Throwable var5) {
         throw var5;
      }

      try {
      } catch (Throwable var4) {
         throw var4;
      }
         }
}

   private static boolean B(String var0, long var1) {
      ProfileTextureState var3 = currentState;
      boolean var4;
      if (currentState.generation() == var1 && var0.equalsIgnoreCase(var3.requestedName()) && var0.equalsIgnoreCase(getRequestedName())) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private static void A(MinecraftProfileTextures.TextureImage var0) {
      if (var0 != null && var0.image() != null) {
         var0.image().close();
      }
   }

   private static String E(String var0) {
      return var0.replace("http://", "https://");
   }

   private static String F(String var0) {
      String var1;
      if (var0 == null) {
         var1 = "";
      } else {
         var1 = var0.trim().toLowerCase(Locale.ROOT);
      }

      return var1;
   }

   private static UUID B(String var0) {
      return UUID.fromString(
         var0.substring(0, 8) + "-" + var0.substring(8, 12) + "-" + var0.substring(12, 16) + "-" + var0.substring(16, 20) + "-" + var0.substring(20)
      );
   }

   private static boolean isProfileOverrideEnabled() {
      boolean var0;
      if (NovaSettings.ø()
         && NovaSettings.isFakeMediaMasterEnabled()
         && NovaSettings.isFakeMediaUseCustomName()
         && NovaSettings.isFakeMediaGameProfileEnabled()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static String getRequestedName() {
      String var0 = NovaSettings.getFakeMediaCustomName();
      if (var0 == null) {
         return "";
      }

      String var2 = var0.trim().replaceAll("[^A-Za-z0-9_]", "");
      String var1;
      if (var2.length() > 16) {
         var1 = var2.substring(0, 16);
      } else {
         var1 = var2;
      }

      return var1;
   }

   static {
      Redirect var2 = Redirect.NORMAL;
      httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(var2).build();
      AtomicLong var0 = new AtomicLong();
      generationCounter = var0;
      ConcurrentHashMap var1 = new ConcurrentHashMap();
      profileCache = var1;
   }

   private static final class ProfileTextures {
      private final UUID profileId;
      private final String profileName;
      private final String skinUrl;
      private final String capeUrl;
      private final boolean slim;
      private final String textureValue;
      private final String textureSignature;

      private ProfileTextures(UUID profileId, String profileName, String skinUrl, String capeUrl, boolean slim, String textureValue, String textureSignature) {
         this.profileId = profileId;
         this.profileName = profileName;
         this.skinUrl = skinUrl;
         this.capeUrl = capeUrl;
         this.slim = slim;
         this.textureValue = textureValue;
         this.textureSignature = textureSignature;
      }

      public UUID profileId() { return this.profileId; }

      public String profileName() { return this.profileName; }

      public String skinUrl() { return this.skinUrl; }

      public String capeUrl() { return this.capeUrl; }

      public boolean slim() { return this.slim; }

      public String textureValue() { return this.textureValue; }

      public String textureSignature() { return this.textureSignature; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != ProfileTextures.class) return false;
         ProfileTextures other = (ProfileTextures) candidate;
         return java.util.Objects.equals(this.profileId, other.profileId)
            && java.util.Objects.equals(this.profileName, other.profileName)
            && java.util.Objects.equals(this.skinUrl, other.skinUrl)
            && java.util.Objects.equals(this.capeUrl, other.capeUrl)
            && this.slim == other.slim
            && java.util.Objects.equals(this.textureValue, other.textureValue)
            && java.util.Objects.equals(this.textureSignature, other.textureSignature);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.profileId);
         hash = 31 * hash + java.util.Objects.hashCode(this.profileName);
         hash = 31 * hash + java.util.Objects.hashCode(this.skinUrl);
         hash = 31 * hash + java.util.Objects.hashCode(this.capeUrl);
         hash = 31 * hash + Boolean.hashCode(this.slim);
         hash = 31 * hash + java.util.Objects.hashCode(this.textureValue);
         hash = 31 * hash + java.util.Objects.hashCode(this.textureSignature);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("ProfileTextures[");
         text.append("profileId=").append((Object) this.profileId);
         text.append(", profileName=").append((Object) this.profileName);
         text.append(", skinUrl=").append((Object) this.skinUrl);
         text.append(", capeUrl=").append((Object) this.capeUrl);
         text.append(", slim=").append((Object) this.slim);
         text.append(", textureValue=").append((Object) this.textureValue);
         text.append(", textureSignature=").append((Object) this.textureSignature);
         return text.append(']').toString();
      }

   }

   private static final class CachedProfile {
      private final ProfileTextureState state;
      private final GameProfile profile;

      private CachedProfile(ProfileTextureState state, GameProfile profile) {
         this.state = state;
         this.profile = profile;
      }

      public ProfileTextureState state() { return this.state; }

      public GameProfile profile() { return this.profile; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != CachedProfile.class) return false;
         CachedProfile other = (CachedProfile) candidate;
         return java.util.Objects.equals(this.state, other.state)
            && java.util.Objects.equals(this.profile, other.profile);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.state);
         hash = 31 * hash + java.util.Objects.hashCode(this.profile);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("CachedProfile[");
         text.append("state=").append((Object) this.state);
         text.append(", profile=").append((Object) this.profile);
         return text.append(']').toString();
      }

   }

   private static final class TextureImage {
      private final Identifier textureId;
      private final NativeImage image;

      private TextureImage(Identifier textureId, NativeImage image) {
         this.textureId = textureId;
         this.image = image;
      }

      public Identifier textureId() { return this.textureId; }

      public NativeImage image() { return this.image; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != TextureImage.class) return false;
         TextureImage other = (TextureImage) candidate;
         return java.util.Objects.equals(this.textureId, other.textureId)
            && java.util.Objects.equals(this.image, other.image);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.textureId);
         hash = 31 * hash + java.util.Objects.hashCode(this.image);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("TextureImage[");
         text.append("textureId=").append((Object) this.textureId);
         text.append(", image=").append((Object) this.image);
         return text.append(']').toString();
      }

   }
}
