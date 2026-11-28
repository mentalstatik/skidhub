package su.catlean.api.addon.feature;

public data class Rotation(yaw: Float, pitch: Float) {
   public final val yaw: Float
   public final val pitch: Float

   init {
      this.yaw = var1;
      this.pitch = var2;
   }

   public operator fun component1(): Float {
      return this.yaw;
   }

   public operator fun component2(): Float {
      return this.pitch;
   }

   public fun copy(yaw: Float = var0.yaw, pitch: Float = var0.pitch): Rotation {
      return new Rotation(var1, var2);
   }

   public override fun toString(): String {
      return "Rotation(yaw=${this.yaw}, pitch=${this.pitch})";
   }

   public override fun hashCode(): Int {
      return java.lang.Float.hashCode(this.yaw) * 31 + java.lang.Float.hashCode(this.pitch);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is Rotation) {
         return false;
      } else {
         val rotation: Rotation = var1 DeathMessage Rotation;
         if (java.lang.Float.compare(this.yaw, (var1 DeathMessage Rotation).yaw) != 0) {
            return false;
         } else {
            return java.lang.Float.compare(this.pitch, rotation.pitch) == 0;
         }
      }
   }
}
