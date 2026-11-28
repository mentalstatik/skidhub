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
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ig {
   @NotNull
   private final String W;
   @NotNull
   private final Number R;
   @NotNull
   private final String N;
   private static final long a = xf.a(-1200860863626891954L, -5518007745749741193L, MethodHandles.lookup().lookupClass()).a(269900319666161L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public ig(@NotNull String var1, @NotNull Number var2, long var3, @NotNull String var5) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"g">(23793, 7293617857381929424L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"g">(2023, 891806978592557761L ^ var3));
      Intrinsics.checkNotNullParameter(var5, a<"g">(8000, 6746466606209618532L ^ var3));
      super();
      this.W = var1;
      this.R = var2;
      this.N = var5;
   }

   @NotNull
   public final String y() {
      return this.W;
   }

   @NotNull
   public final Number M() {
      return this.R;
   }

   @NotNull
   public final String F() {
      return this.N;
   }

   @NotNull
   public final String l() {
      return this.W;
   }

   @NotNull
   public final Number V() {
      return this.R;
   }

   @NotNull
   public final String E() {
      return this.N;
   }

   @NotNull
   public final ig l(long var1, @NotNull String var3, @NotNull Number var4, @NotNull String var5) {
      var1 = a ^ var1;
      long i = var1 ^ 3819324845474L;
      Intrinsics.checkNotNullParameter(var3, a<"g">(24962, 3505129665640633794L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"g">(24425, 4327591314661845804L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"g">(17148, 1438807955999602366L ^ var1));
      return new ig(var3, var4, i, var5);
   }

   public static ig z(ig var0, String var1, Number var2, String var3, int var4, Object var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 36879134563676L;
      Module[] a_7 = xm.a<"m">(6198619388764780943L, var6);

      int j;
      label41: {
         label40: {
            try {
               j = var4 & 1;
               if (a_7 == null) {
                  break label41;
               }

               if (j == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 6217977395579409820L, var6);
            }

            var1 = var0.W;
         }

         j = var4 & 2;
      }

      label32: {
         label31: {
            try {
               if (a_7 == null) {
                  break label32;
               }

               if (j == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 6217977395579409820L, var6);
            }

            var2 = var0.R;
         }

         j = var4 & 4;
      }

      if (j != 0) {
         var3 = var0.N;
      }

      return var0.l(i, var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 37808125901858L;
      String s = this.N;
      Number number = this.R;
      String s1 = this.W;
      return a<"g">(7421, 8046496923472977578L ^ i) + s1 + a<"g">(25491, 6199247097809772997L ^ i) + number + a<"g">(6482, 4423897719321582348L ^ i) + s + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 32494331363128L;
      xm.a<"m">(7679966431977948446L, i);
      int j = this.W.hashCode();
      j = j * b<"t">(17125, 2292833755231059421L ^ i) + this.R.hashCode();
      j = j * b<"t">(31775, 1348691620228023078L ^ i) + this.N.hashCode();

      try {
         if (xm.a<"m">(7652754784923999279L, i) == 0) {
            xm.a<"m">(new Module[4], 7689324451108029861L, i);
         }

         return j;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7699997330790902029L, i);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ig.txt]
   }

   static {
      long i1 = a ^ 140487944016469L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ig/1.txt>";
      int l1 = 766 /* encrypted table #0, raw/blobs/ig/0.txt */;
      char c0 = 24;
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u0092\u00a2%$4=\u00c6\u0085\u00f1\u0089\u00c8r\u00b55\u0095\u000f";
                     int k = "\u0092\u00a2%$4=\u00c6\u0085\u00f1\u0089\u00c8r\u00b55\u0095\u000f".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "t\u00bdv\u00a6\u00bf\u00b3\u0000\u00eb-\u0007\u008fH\u0089\u00d8\u00f2e\u009b\u009e\u00d8\n\u007f\u00ab\u0010(\u00e99\u000ba\u00a4zz\u00c5\u0018t\u00ad\u0000z\u00f1\u00ad\u00899\u00a5\u00c24\u00a0X(\u000f3\u009e\u00a1\u00b9\u00fa\u0089\r\u0080\u00c6";
                  l1 = "t\u00bdv\u00a6\u00bf\u00b3\u0000\u00eb-\u0007\u008fH\u0089\u00d8\u00f2e\u009b\u009e\u00d8\n\u007f\u00ab\u0010(\u00e99\u000ba\u00a4zz\u00c5\u0018t\u00ad\u0000z\u00f1\u00ad\u00899\u00a5\u00c24\u00a0X(\u000f3\u009e\u00a1\u00b9\u00fa\u0089\r\u0080\u00c6"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10931;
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
            throw new RuntimeException("su/catlean/ig", exception);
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
         throw new RuntimeException("su/catlean/ig" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 21703;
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
            throw new RuntimeException("su/catlean/ig", exception);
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
         throw new RuntimeException("su/catlean/ig" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
