package dev.nova.client.module.media;

import java.util.UUID;

final class MinecraftProfileTextures$TextureProperty {
      private final UUID component1;
      private final String component2;
      private final String component3;
      private final boolean component4;

      MinecraftProfileTextures$TextureProperty(UUID component1, String component2, String component3, boolean component4) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
      }

      public UUID component1() { return this.component1; }

      public String component2() { return this.component2; }

      public String component3() { return this.component3; }

      public boolean component4() { return this.component4; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != MinecraftProfileTextures$TextureProperty.class) return false;
         MinecraftProfileTextures$TextureProperty other = (MinecraftProfileTextures$TextureProperty) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3)
            && this.component4 == other.component4;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         hash = 31 * hash + Boolean.hashCode(this.component4);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("MinecraftProfileTextures$TextureProperty[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         return text.append(']').toString();
      }

}
