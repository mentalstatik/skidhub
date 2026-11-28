package su.catlean.model;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

final class w2 {
   private float M;
   private float E;
   private float K;
   private float J;
   private float s;
   private float O;
   private float h;
   private float k;
   private float r;
   private int v;
   private float L;
   private final float y;
   private final int W;
   private final int B;
   private static final long a = xf.a(-1338316272924755875L, 4768868895605093458L, MethodHandles.lookup().lookupClass()).a(161245171914971L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public w2(
      float var1,
      long var2,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12,
      float var13,
      float var14,
      int var15,
      int var16
   ) {
      var2 = a ^ var2;
      super();
      this.M = var1;
      xm.a<"m">(-7883340754886530734L, var2);
      this.E = var4;
      this.K = var5;
      this.J = var6;
      this.s = var7;

      try {
         this.O = var8;
         this.h = var9;
         this.k = var10;
         this.r = var11;
         this.v = var12;
         this.L = var13;
         this.y = var14;
         this.W = var15;
         this.B = var16;
         if (xm.a<"m">(-7916131581403061185L, var2) == 0) {
            xm.a<"m">(new String[4], -7862484203243239238L, var2);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7899337107298188064L, var2);
      }
   }

   public w2(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      long var7,
      float var9,
      float var10,
      float var11,
      int var12,
      float var13,
      float var14,
      int var15,
      int var16,
      int var17,
      DefaultConstructorMarker var18
   ) {
      var7 = a ^ var7;
      long i = var7 ^ 33259960358948L;
      long j = var7 ^ 108414454804925L;
      long k1 = var7 ^ 140079246762329L;
      int kx = (int)((var7 ^ 140079246762329L) >>> 48);
      int l = (int)((var7 ^ 140079246762329L) << 16 >>> 32);
      int i1 = (int)(k1 << 48 >>> 48);
      String[] astring = xm.a<"m">(1947448040856314060L, var7);
      if ((var17 & a<"a">(10548, 7005794466068216913L ^ var7)) != 0) {
         var4 = var1;
      }

      if ((var17 & a<"a">(239, 6898863160955377028L ^ var7)) != 0) {
         var5 = var2;
      }

      if ((var17 & a<"a">(28382, 5907943619913055166L ^ var7)) != 0) {
         var6 = var3;
      }

      if ((var17 & a<"a">(30093, 7468359012316373218L ^ var7)) != 0) {
         var9 = sp.J(i, RangesKt.rangeTo(-0.1F, 0.1F), false, 2, null);
      }

      if ((var17 & a<"a">(6096, 8949284222445847230L ^ var7)) != 0) {
         var10 = sp.J(i, RangesKt.rangeTo(0.01F, 0.03F), false, 2, null);
      }

      if ((var17 & a<"a">(3421, 1139624810013661244L ^ var7)) != 0) {
         var11 = sp.J(i, RangesKt.rangeTo(-0.1F, 0.1F), false, 2, null);
      }

      if ((var17 & a<"a">(10659, 1608397975430675658L ^ var7)) != 0) {
         var12 = 0;
      }

      if ((var17 & a<"a">(7026, 2293926583996550686L ^ var7)) != 0) {
         var13 = sp.J(i, RangesKt.rangeTo(-15.0F, 15.0F), false, 2, null);
      }

      if ((var17 & a<"a">(4502, 5970838060771247349L ^ var7)) != 0) {
         var14 = sp.J(i, RangesKt.rangeTo(-0.5F, 0.5F), false, 2, null);
      }

      if ((var17 & a<"a">(9802, 7421944237602026279L ^ var7)) != 0) {
         var15 = sp.p(new IntRange(0, a<"a">(3848, 4312893075169122914L ^ var7)), false, (char)kx, l, (short)i1, 2, null);
      }

      if ((var17 & a<"a">(4196, 5345635841857979654L ^ var7)) != 0) {
         var16 = sp.p(
            new IntRange(a<"a">(18759, 3171628263856036911L ^ var7), a<"a">(22223, 7314707686981125035L ^ var7)), false, (char)kx, l, (short)i1, 2, null
         );
      }

      this(var1, j, var2, var3, var4, var5, var6, var9, var10, var11, var12, var13, var14, var15, var16);
      if (astring == null) {
         int j1 = xm.a<"m">(1964014186374390795L, var7);
         xm.a<"m">(++j1, 1967528392610779738L, var7);
      }
   }

   public final float U() {
      return this.M;
   }

   public final void M(float var1) {
      this.M = var1;
   }

   public final float k() {
      return this.E;
   }

   public final void F(float var1) {
      this.E = var1;
   }

   public final float r() {
      return this.K;
   }

   public final void J(float var1) {
      this.K = var1;
   }

   public final float d() {
      return this.J;
   }

   public final void d(float var1) {
      this.J = var1;
   }

   public final float W() {
      return this.s;
   }

   public final void H(float var1) {
      this.s = var1;
   }

   public final float f() {
      return this.O;
   }

   public final void y(float var1) {
      this.O = var1;
   }

   public final float J() {
      return this.h;
   }

   public final void Z(float var1) {
      this.h = var1;
   }

   public final float P() {
      return this.k;
   }

   public final void O(float var1) {
      this.k = var1;
   }

   public final float D() {
      return this.r;
   }

   public final void i(float var1) {
      this.r = var1;
   }

   public final int v() {
      return this.v;
   }

   public final void Y(int var1) {
      this.v = var1;
   }

   public final float I() {
      return this.L;
   }

   public final void X(float var1) {
      this.L = var1;
   }

   public final float a() {
      return this.y;
   }

   public final int l() {
      return this.W;
   }

   public final int R() {
      return this.B;
   }

   static {
      long i = a ^ 5977467730713L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte2[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[14];
      int kx = 0;
      String sx = "\u00d6\u00d2\u00aa\b\u00cf\u0005\u00804\u00e7\u00aa\u00d1\u008f\u00f9\u00d09\u00a1\u00f7e4j\u00b1\u00fef\u0088l\u008e#\u0083\u00d7\u0083n\u0081\u008a\u009ca<\u008b\u00a3\u00bf\u0002\u00df\u00d2\u0003\u0012\u001a\u008d%\u001d\u00f7\u00e6>\u0011j\u00f2\u008b#\u00d7ZxICg1Iel_\u00ac\u00a22e?%\u0084{\u00bcQ\u00d1ou\u00b5\u00a7=\u00f7\u0085+\u00d3\u00b0\u0017\u00aaY\u0089\u0095\u0000\u00ef\u00a4";
      int l = "\u00d6\u00d2\u00aa\b\u00cf\u0005\u00804\u00e7\u00aa\u00d1\u008f\u00f9\u00d09\u00a1\u00f7e4j\u00b1\u00fef\u0088l\u008e#\u0083\u00d7\u0083n\u0081\u008a\u009ca<\u008b\u00a3\u00bf\u0002\u00df\u00d2\u0003\u0012\u001a\u008d%\u001d\u00f7\u00e6>\u0011j\u00f2\u008b#\u00d7ZxICg1Iel_\u00ac\u00a22e?%\u0084{\u00bcQ\u00d1ou\u00b5\u00a7=\u00f7\u0085+\u00d3\u00b0\u0017\u00aaY\u0089\u0095\u0000\u00ef\u00a4"
         .length();
      byte b0 = 0;

      label23:
      while (true) {
         int l1 = b0;
         b0 += 8;
         byte[] abyte = sx.substring(l1, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         l1 = kx++;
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
                  if (b0 >= l) {
                     b = along;
                     c = new Integer[14];
                     return;
                  }
                  break;
               default:
                  along1[l1] = k1;
                  if (b0 < l) {
                     continue label23;
                  }

                  sx = "\u00c4\u00e4\u0019Kc\u0080\u0005S[?{\u0018\u00ceB\u00c4h";
                  l = "\u00c4\u00e4\u0019Kc\u0080\u0005S[?{\u0018\u00ceB\u00c4h".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            l1 = kx++;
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

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 3864;
      if (c[i] == null) {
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
         long j = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])d.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/w2", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = kx;
      }

      return c[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/w2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
