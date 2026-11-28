package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class zp {
   private float y;
   private float c;
   private float U;
   private final float G;
   private float n;
   private float T;
   private boolean e;
   private final float v;
   private final int z;
   private int k;
   private static String[] r;
   private static final long a = xf.a(-1209580411277746232L, -8370356696924756268L, MethodHandles.lookup().lookupClass()).a(169498784374414L);
   private static final String[] b;
   private static final String[] d;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public zp(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7, float var8, int var9, int var10) {
      this.y = var1;
      this.c = var2;
      this.U = var3;
      this.G = var4;
      this.n = var5;
      this.T = var6;
      this.e = var7;
      this.v = var8;
      this.z = var9;
      this.k = var10;
   }

   public zp(
      long var1,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      boolean var10,
      float var11,
      int var12,
      int var13,
      int var14,
      DefaultConstructorMarker var15
   ) {
      long ix = (var1 << 32 | (long)var7 << 32 >>> 32) ^ a;
      if ((var14 & 2) != 0) {
         var4 = var3;
      }

      if ((var14 & b<"x">(25430, 1408348615318027202L ^ ix)) != 0) {
         var8 = 0.0F;
      }

      if ((var14 & b<"x">(12276, 6271451556808259432L ^ ix)) != 0) {
         var9 = 0.0F;
      }

      if ((var14 & b<"x">(27864, 3904855640748569677L ^ ix)) != 0) {
         var10 = true;
      }

      if ((var14 & b<"x">(24001, 1882528777457763678L ^ ix)) != 0) {
         var11 = 1.5F + ThreadLocalRandom.current().nextFloat() * 1.0F;
      }

      if ((var14 & b<"x">(22621, 8683559393003307207L ^ ix)) != 0) {
         var12 = ThreadLocalRandom.current().nextInt(b<"x">(28005, 8899408311288935923L ^ ix), b<"x">(31013, 6736392268825174441L ^ ix));
      }

      if ((var14 & b<"x">(588, 1817955901115226833L ^ ix)) != 0) {
         var13 = 0;
      }

      this(var3, var4, var5, var6, var8, var9, var10, var11, var12, var13);
   }

   public final float Q() {
      return this.y;
   }

   public final void s(float var1) {
      this.y = var1;
   }

   public final float r() {
      return this.c;
   }

   public final void q(float var1) {
      this.c = var1;
   }

   public final float l() {
      return this.U;
   }

   public final void T(float var1) {
      this.U = var1;
   }

   public final float v() {
      return this.G;
   }

   public final float M() {
      return this.n;
   }

   public final void N(float var1) {
      this.n = var1;
   }

   public final float C() {
      return this.T;
   }

   public final void z(float var1) {
      this.T = var1;
   }

   public final boolean y() {
      return this.e;
   }

   public final void i(boolean var1) {
      this.e = var1;
   }

   public final float i() {
      return this.v;
   }

   public final int X() {
      return this.z;
   }

   public final int E() {
      return this.k;
   }

   public final void B(int var1) {
      this.k = var1;
   }

   public final float A() {
      return this.y;
   }

   public final float s() {
      return this.c;
   }

   public final float u() {
      return this.U;
   }

   public final float G() {
      return this.G;
   }

   public final float d() {
      return this.n;
   }

   public final float W() {
      return this.T;
   }

   public final boolean x() {
      return this.e;
   }

   public final float g() {
      return this.v;
   }

   public final int N() {
      return this.z;
   }

   public final int f() {
      return this.k;
   }

   @NotNull
   public final zp C(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7, float var8, int var9, int var10) {
      return new zp(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static zp l(
      zp param0,
      float param1,
      float param2,
      float param3,
      float param4,
      long param5,
      float param7,
      float param8,
      boolean param9,
      float param10,
      int param11,
      int param12,
      int param13,
      Object param14
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zp.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 115757857137805L;
      int j = this.k;
      int kx = this.z;
      float fx = this.v;
      boolean flag = this.e;
      float f1 = this.T;
      float f2 = this.n;
      float f3 = this.G;
      float f4 = this.U;
      float f5 = this.c;
      float f6 = this.y;
      return a<"h">(163, 7548894517436498916L ^ ix)
         + f6
         + a<"h">(11900, 6921020782461939007L ^ ix)
         + f5
         + a<"h">(19116, 1306677824678758890L ^ ix)
         + f4
         + a<"h">(2336, 6832427404168481378L ^ ix)
         + f3
         + a<"h">(4050, 7027484924571700371L ^ ix)
         + f2
         + a<"h">(11219, 1380425721597520027L ^ ix)
         + f1
         + a<"h">(428, 284497826659156712L ^ ix)
         + flag
         + a<"h">(15341, 1381769216193755304L ^ ix)
         + fx
         + a<"h">(9814, 4851888754796225814L ^ ix)
         + kx
         + a<"h">(22993, 8664141186881362584L ^ ix)
         + j
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 2873445990087L;
      int kx = Float.hashCode(this.y);
      kx = kx * b<"x">(9274, 1191091660094734643L ^ ix) + Float.hashCode(this.c);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Float.hashCode(this.U);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Float.hashCode(this.G);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Float.hashCode(this.n);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Float.hashCode(this.T);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Boolean.hashCode(this.e);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Float.hashCode(this.v);
      String[] astring1 = xm.a<"m">(5722940130765270789L, ix);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Integer.hashCode(this.z);
      kx = kx * b<"x">(22783, 2151415904681491965L ^ ix) + Integer.hashCode(this.k);
      String[] astring = astring1;
      if (astring == null) {
         int j = xm.a<"m">(5741251382318660022L, ix);
         xm.a<"m">(++j, 5717693153432094285L, ix);
      }

      return kx;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zp.txt]
   }

   public static void Q(String[] var0) {
      r = var0;
   }

   public static String[] k() {
      return r;
   }

   static {
      long l1 = a ^ 78729639283690L;
      String[] astring1 = new String[3];
      xm.a<"m">(astring1, -4997419388556088421L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/zp/1.txt>";
      int k1 = 934 /* encrypted table #0, raw/blobs/zp/0.txt */;
      char c0 = 24;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     d = new String[10];
                     i = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[17];
                     int j = 0;
                     String s = "\u0006}\u009f\u00e5n=\u00af\n\u009d\\\u0089\u00cf0\u00ba\u0096\u0082d`\u00c6E\u0085\u00be\u00ea7\u0095\u00f8\u00d6\u0089Q\u00a0\u00f0\u00e3\u00fe {\u001f\u00cd\u00deW{\u00b2LM)\u00ff\u0080\u0002K(\u001b\u001c\u00a2\u00be\u0087\u00fa\u0019R\u00fc\u0092QD\t\u009e\u0007\u0000!&e\u00d3\u00c1L\u00e2u\u0080\u001f/\u00ad\u00c5\u000f\u00b9\u00e5\u0081\u00b4\u0080\u00a6\u0096EIc\u001f\f\u009ay\u0016\u00df\u00e2\u00ac)A\u00d1\u0018\u00c5\u0092H\u009d\u00cd\u0011n\u00df\u001c\u00b4\u001c\u008b_'D\u0082\u000b\u00ad\u00a2";
                     int kx = "\u0006}\u009f\u00e5n=\u00af\n\u009d\\\u0089\u00cf0\u00ba\u0096\u0082d`\u00c6E\u0085\u00be\u00ea7\u0095\u00f8\u00d6\u0089Q\u00a0\u00f0\u00e3\u00fe {\u001f\u00cd\u00deW{\u00b2LM)\u00ff\u0080\u0002K(\u001b\u001c\u00a2\u00be\u0087\u00fa\u0019R\u00fc\u0092QD\t\u009e\u0007\u0000!&e\u00d3\u00c1L\u00e2u\u0080\u001f/\u00ad\u00c5\u000f\u00b9\u00e5\u0081\u00b4\u0080\u00a6\u0096EIc\u001f\f\u009ay\u0016\u00df\u00e2\u00ac)A\u00d1\u0018\u00c5\u0092H\u009d\u00cd\u0011n\u00df\u001c\u00b4\u001c\u008b_'D\u0082\u000b\u00ad\u00a2"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= kx) {
                                    g = along;
                                    h = new Integer[17];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "\u0015\u00c8\u00a8s\u009d\u008c|Yv\u00feT\u009b\u00f6\u00caA\b";
                                 kx = "\u0015\u00c8\u00a8s\u009d\u008c|Yv\u00feT\u009b\u00f6\u00caA\b".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "mD\u00cc\u00da%\u00ebLn+4P\u00c0\u0014\u0004w\u0085\u0018\u008f\"\\d\u00d9\u0092|\u0004SW\u0003\u00f6j:q\u00c3\u00b2\u00c5\u00a6\u00dc\u0084U\u0012\u00a0";
                  k1 = "mD\u00cc\u00da%\u00ebLn+4P\u00c0\u0014\u0004w\u0085\u0018\u008f\"\\d\u00d9\u0092|\u0004SW\u0003\u00f6j:q\u00c3\u00b2\u00c5\u00a6\u00dc\u0084U\u0012\u00a0"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22381;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/zp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27488;
      if (h[ix] == null) {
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zp", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = kx;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/zp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
