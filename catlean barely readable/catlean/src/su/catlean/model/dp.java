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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class dp {
   private final float l;
   private final float r;
   @NotNull
   private final SubCategory z;
   @NotNull
   private final ch P;
   private static final long a = xf.a(6369011917015032391L, 4541505241278322045L, MethodHandles.lookup().lookupClass()).a(273306279446767L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   public dp(float var1, long var2, float var4, @NotNull SubCategory var5, @NotNull ch var6) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var5, a<"e">(8854, 1942106457589064846L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"e">(5158, 7310899338123940409L ^ var2));
      super();
      this.l = var1;
      this.r = var4;
      this.z = var5;
      this.P = var6;
   }

   public final float R() {
      return this.l;
   }

   public final float D() {
      return this.r;
   }

   @NotNull
   public final SubCategory N() {
      return this.z;
   }

   @NotNull
   public final ch B() {
      return this.P;
   }

   public final float v() {
      return this.l;
   }

   public final float w() {
      return this.r;
   }

   @NotNull
   public final SubCategory W() {
      return this.z;
   }

   @NotNull
   public final ch d() {
      return this.P;
   }

   @NotNull
   public final dp k(float var1, float var2, @NotNull SubCategory var3, long var4, @NotNull ch var6) {
      var4 = a ^ var4;
      long i = var4 ^ 118215610557665L;
      Intrinsics.checkNotNullParameter(var3, a<"e">(18646, 8077427421172121012L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"e">(20766, 7519971035866637439L ^ var4));
      return new dp(var1, i, var2, var3, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 124081369710818L;
      ch ch = this.P;
      SubCategory subcategory = this.z;
      float fx = this.r;
      float f1 = this.l;
      return a<"e">(21275, 2712856387529627447L ^ i)
         + f1
         + a<"e">(2528, 4679347923946147278L ^ i)
         + fx
         + a<"e">(21199, 5620548983147157216L ^ i)
         + subcategory
         + a<"e">(21935, 5075971521099256198L ^ i)
         + ch
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 66698452688952L;
      int j = Float.hashCode(this.l);
      j = j * b<"m">(17103, 2396198475377572124L ^ i) + Float.hashCode(this.r);
      j = j * b<"m">(12823, 6005906537274935750L ^ i) + this.z.hashCode();
      return j * b<"m">(12823, 6005906537274935750L ^ i) + this.P.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dp.txt]
   }

   static {
      long k1 = a ^ 61192868383808L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/dp/1.txt>";
      int j2 = 745 /* encrypted table #0, raw/blobs/dp/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int lx = 0;
                     String s = "\u00d9^RP\u009f\u0015\u00a1eU\u0000\u00cb?\u00ecv\u001f\u00f0";
                     int i1 = "\u00d9^RP\u009f\u0015\u00a1eU\u0000\u00cb?\u00ecv\u001f\u00f0".length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = lx++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    e = along;
                                    f = new Integer[4];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int i = 1; i < 8; i++) {
                                       abyte4[i] = (byte)(k1 << i * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = 7187848469341982696L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(j >>> 56),
                                          (byte)(j >>> 48),
                                          (byte)(j >>> 40),
                                          (byte)(j >>> 32),
                                          (byte)(j >>> 24),
                                          (byte)(j >>> 16),
                                          (byte)(j >>> 8),
                                          (byte)j
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    h = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u001f\u00d7&\u00f1A\u00f7\u00e6\u00fe@'\u0081\u00e1\u00cf\u00c1\u00fe\u001f";
                                 i1 = "\u001f\u00d7&\u00f1A\u00f7\u00e6\u00fe@'\u0081\u00e1\u00cf\u00c1\u00fe\u001f".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = lx++;
                           l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u00e5\u00b5\u00cf\u00dc\u00cb\u0083\u00b4\u00fa\u008a\u00a1\u00d9\u00acC\u00f2\u001e\u00e5A:\u009a\u008d\u0089\u00f4\f[\u00feI!t\u00cc\u00c1\u0016[ \u00edt\u00feW\u0013\u00db\u00c1>\u000bc\u00ab\u00d7\u00ec\u0010b\u00eb\u008f\u0080\u001c{Yf\u00ce\u00dd \u00b6T\u0081{\u00a8\u009f\u00a8";
                  j2 = "\u00e5\u00b5\u00cf\u00dc\u00cb\u0083\u00b4\u00fa\u008a\u00a1\u00d9\u00acC\u00f2\u001e\u00e5A:\u009a\u008d\u0089\u00f4\f[\u00feI!t\u00cc\u00c1\u0016[ \u00edt\u00feW\u0013\u00db\u00c1>\u000bc\u00ab\u00d7\u00ec\u0010b\u00eb\u008f\u0080\u001c{Yf\u00ce\u00dd \u00b6T\u0081{\u00a8\u009f\u00a8"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4950;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/dp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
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
         throw new RuntimeException("su/catlean/dp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 19571;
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
            throw new RuntimeException("su/catlean/dp", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/dp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
