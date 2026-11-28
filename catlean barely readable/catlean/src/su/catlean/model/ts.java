package su.catlean.model;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

public final class ts {
   private float d;
   private float s;
   private float c;
   private float a;
   private float t;
   private float E;
   private float B;
   private float l;
   private float D;
   private float Z;
   private float X;
   private float Q;
   private float L;
   private int z;
   private int h;
   private boolean I;
   private boolean x;
   private int J;
   @NotNull
   private final Color v;
   private float N;
   private static final long b = xf.a(1633040815523045225L, 3618373667977962767L, MethodHandles.lookup().lookupClass()).a(129195031026349L);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g = new HashMap(13);

   public ts(long param1, float param3, float param4, float param5, float param6, float param7, float param8, float param9, float param10, float param11) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ts.txt]
   }

   public final float M() {
      return this.d;
   }

   public final void r(float var1) {
      this.d = var1;
   }

   public final float T() {
      return this.s;
   }

   public final void w(float var1) {
      this.s = var1;
   }

   public final float s() {
      return this.c;
   }

   public final void a(float var1) {
      this.c = var1;
   }

   public final float F() {
      return this.a;
   }

   public final void e(float var1) {
      this.a = var1;
   }

   public final float m() {
      return this.t;
   }

   public final void x(float var1) {
      this.t = var1;
   }

   public final float S() {
      return this.E;
   }

   public final void z(float var1) {
      this.E = var1;
   }

   public final float L() {
      return this.B;
   }

   public final void t(float var1) {
      this.B = var1;
   }

   public final float G() {
      return this.l;
   }

   public final void d(float var1) {
      this.l = var1;
   }

   public final float J() {
      return this.D;
   }

   public final void i(float var1) {
      this.D = var1;
   }

   public final float B() {
      return this.Z;
   }

   public final void f(float var1) {
      this.Z = var1;
   }

   public final float d() {
      return this.X;
   }

   public final void W(float var1) {
      this.X = var1;
   }

   public final float w() {
      return this.Q;
   }

   public final void J(float var1) {
      this.Q = var1;
   }

   public final float b() {
      return this.L;
   }

   public final void o(float var1) {
      this.L = var1;
   }

   public final int X() {
      return this.z;
   }

   public final void w(int var1) {
      this.z = var1;
   }

   public final int Z() {
      return this.h;
   }

   public final void v(int var1) {
      this.h = var1;
   }

   public final boolean a() {
      return this.I;
   }

   public final void l(boolean var1) {
      this.I = var1;
   }

   public final boolean A() {
      return this.x;
   }

   public final void g(boolean var1) {
      this.x = var1;
   }

   public final int g() {
      return this.J;
   }

   public final void f(int var1) {
      this.J = var1;
   }

   @NotNull
   public final Color n() {
      return this.v;
   }

   public final float v() {
      return this.N;
   }

   public final void A(float var1) {
      this.N = var1;
   }

   static {
      long i = b ^ 65574934291622L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte2[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[5];
      int k = 0;
      String sx = "[\u00ad\u000b\u00b2\u008a\u00cf\u00ccyV\u00dd\u0097\f/ZJ\u00c5d7\u00e1\u00c0S\u0089NO";
      int lx = "[\u00ad\u000b\u00b2\u008a\u00cf\u00ccyV\u00dd\u0097\f/ZJ\u00c5d7\u00e1\u00c0S\u0089NO".length();
      byte b0 = 0;

      label23:
      while (true) {
         int l1 = b0;
         b0 += 8;
         byte[] abyte = sx.substring(l1, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         l1 = k++;
         long j1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte b2 = -1;

         while (true) {
            long i1 = j1;
            byte[] abyte1 = cipher.doFinal(
               new byte[]{
                  (byte)(i1 >>> 56), (byte)(i1 >>> 48), (byte)(i1 >>> 40), (byte)(i1 >>> 32), (byte)(i1 >>> 24), (byte)(i1 >>> 16), (byte)(i1 >>> 8), (byte)i1
               }
            );
            long k1 = (abyte1[0] & 255L) << 56
               | (abyte1[1] & 255L) << 48
               | (abyte1[2] & 255L) << 40
               | (abyte1[3] & 255L) << 32
               | (abyte1[4] & 255L) << 24
               | (abyte1[5] & 255L) << 16
               | (abyte1[6] & 255L) << 8
               | abyte1[7] & 255L;
            switch (b2) {
               case 0:
                  along1[l1] = k1;
                  if (b0 >= lx) {
                     e = along;
                     f = new Integer[5];
                     return;
                  }
                  break;
               default:
                  along1[l1] = k1;
                  if (b0 < lx) {
                     continue label23;
                  }

                  sx = "\u007f\u00acm\u0007]\u00e3\u0099B/\u00b0\u00b6\u008b\u00ffx\u00c4j";
                  lx = "\u007f\u00acm\u0007]\u00e3\u0099B/\u00b0\u00b6\u008b\u00ffx\u00c4j".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            l1 = k++;
            j1 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b2 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 3380;
      if (f[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ts", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ts" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
