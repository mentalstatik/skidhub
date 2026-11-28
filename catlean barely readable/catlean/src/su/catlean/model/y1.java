package su.catlean.model;

import java.lang.invoke.MethodHandles;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

final class y1 {
   private float a;
   private float g;
   private static final long b = xf.a(-3386068289270693166L, 3261909088504774943L, MethodHandles.lookup().lookupClass()).a(271973507319733L);

   public y1(float var1, float var2) {
      this.a = var1;
      this.g = var2;
   }

   public y1(int var1, int var2, char var3, float var4, float var5, int var6, DefaultConstructorMarker var7) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      if ((var6 & 1) != 0) {
         var4 = 0.0F;
      }

      if ((var6 & 2) != 0) {
         var5 = 0.0F;
      }

      this(var4, var5);
   }

   public final float G() {
      return this.a;
   }

   public final void d(float var1) {
      this.a = var1;
   }

   public final float H() {
      return this.g;
   }

   public final void F(float var1) {
      this.g = var1;
   }

   public final float J(short var1, short var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ b;
      long j = i ^ 91106108049246L;
      long k = i ^ 93471889697474L;
      this.g = sp.N(-0.1F, 0.1F, false, 4, j, null);
      this.a = this.a + this.g;
      this.a = um.o.a(this.a, k, RangesKt.rangeTo(-1.0F, 1.0F));
      return this.a;
   }

   public y1(long var1) {
      var1 = b ^ var1;
      long l = var1 ^ 8973478411805L;
      int i = (int)((var1 ^ 8973478411805L) >>> 32);
      int j = (int)((var1 ^ 8973478411805L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      this(i, j, (char)k, 0.0F, 0.0F, 3, null);
   }
}
