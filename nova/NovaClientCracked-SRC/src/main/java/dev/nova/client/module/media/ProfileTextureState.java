package dev.nova.client.module.media;

import java.util.UUID;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;

public final class ProfileTextureState {
      private final String requestedName;
      private final String resolvedName;
      private final UUID profileId;
      private final Identifier skinTexture;
      private final Identifier capeTexture;
      private final PlayerSkinType skinType;
      private final SkinTextures textures;
      private final ProfileTextureState.LoadStatus status;
      private final long generation;

      public ProfileTextureState(String requestedName, String resolvedName, UUID profileId, Identifier skinTexture, Identifier capeTexture, PlayerSkinType skinType, SkinTextures textures, ProfileTextureState.LoadStatus status, long generation) {
         this.requestedName = requestedName;
         this.resolvedName = resolvedName;
         this.profileId = profileId;
         this.skinTexture = skinTexture;
         this.capeTexture = capeTexture;
         this.skinType = skinType;
         this.textures = textures;
         this.status = status;
         this.generation = generation;
      }

      public String requestedName() { return this.requestedName; }

      public String resolvedName() { return this.resolvedName; }

      public UUID profileId() { return this.profileId; }

      public Identifier skinTexture() { return this.skinTexture; }

      public Identifier capeTexture() { return this.capeTexture; }

      public PlayerSkinType skinType() { return this.skinType; }

      public SkinTextures textures() { return this.textures; }

      public ProfileTextureState.LoadStatus status() { return this.status; }

      public long generation() { return this.generation; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != ProfileTextureState.class) return false;
         ProfileTextureState other = (ProfileTextureState) candidate;
         return java.util.Objects.equals(this.requestedName, other.requestedName)
            && java.util.Objects.equals(this.resolvedName, other.resolvedName)
            && java.util.Objects.equals(this.profileId, other.profileId)
            && java.util.Objects.equals(this.skinTexture, other.skinTexture)
            && java.util.Objects.equals(this.capeTexture, other.capeTexture)
            && java.util.Objects.equals(this.skinType, other.skinType)
            && java.util.Objects.equals(this.textures, other.textures)
            && java.util.Objects.equals(this.status, other.status)
            && this.generation == other.generation;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.requestedName);
         hash = 31 * hash + java.util.Objects.hashCode(this.resolvedName);
         hash = 31 * hash + java.util.Objects.hashCode(this.profileId);
         hash = 31 * hash + java.util.Objects.hashCode(this.skinTexture);
         hash = 31 * hash + java.util.Objects.hashCode(this.capeTexture);
         hash = 31 * hash + java.util.Objects.hashCode(this.skinType);
         hash = 31 * hash + java.util.Objects.hashCode(this.textures);
         hash = 31 * hash + java.util.Objects.hashCode(this.status);
         hash = 31 * hash + Long.hashCode(this.generation);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("ProfileTextureState[");
         text.append("requestedName=").append((Object) this.requestedName);
         text.append(", resolvedName=").append((Object) this.resolvedName);
         text.append(", profileId=").append((Object) this.profileId);
         text.append(", skinTexture=").append((Object) this.skinTexture);
         text.append(", capeTexture=").append((Object) this.capeTexture);
         text.append(", skinType=").append((Object) this.skinType);
         text.append(", textures=").append((Object) this.textures);
         text.append(", status=").append((Object) this.status);
         text.append(", generation=").append((Object) this.generation);
         return text.append(']').toString();
      }

   public static ProfileTextureState idle() {
      return idle(0L);
   }

   public static ProfileTextureState idle(long var0) {
      return new ProfileTextureState("", "", null, null, null, null, null, ProfileTextureState.LoadStatus.IDLE, var0);
   }

   public static ProfileTextureState loading(String var0, long var1) {
      return new ProfileTextureState(var0, "", null, null, null, null, null, ProfileTextureState.LoadStatus.LOADING, var1);
   }

   public static ProfileTextureState ready(String var0, String var1, UUID var2, Identifier var3, Identifier var4, PlayerSkinType var5, SkinTextures var6, long var7) {
      return new ProfileTextureState(var0, var1, var2, var3, var4, var5, var6, ProfileTextureState.LoadStatus.READY, var7);
   }

   public static ProfileTextureState failed(String var0, long var1) {
      return new ProfileTextureState(var0, "", null, null, null, null, null, ProfileTextureState.LoadStatus.FAILED, var1);
   }

   public enum LoadStatus {
   IDLE(),
   LOADING(),
   READY(),
   FAILED();

      private static ProfileTextureState.LoadStatus[] A() {
         return new ProfileTextureState.LoadStatus[]{IDLE, LOADING, READY, FAILED};
      }

   }
}
