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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class v8 {
   private final int F;
   private final int l;
   private final int h;
   private final int f;
   private static int i;
   private static final long a = xf.a(4966603237948403191L, -3302009492338153690L, MethodHandles.lookup().lookupClass()).a(66760498752163L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map j;

   public v8(int var1, int var2, int var3, int var4) {
      this.F = var1;
      this.l = var2;
      this.h = var3;
      this.f = var4;
   }

   public final int X() {
      return this.F;
   }

   public final int m() {
      return this.l;
   }

   public final int B() {
      return this.h;
   }

   public final int I() {
      return this.f;
   }

   public final int L() {
      return this.F;
   }

   public final int N() {
      return this.l;
   }

   public final int p() {
      return this.h;
   }

   public final int C() {
      return this.f;
   }

   @NotNull
   public final v8 f(int var1, int var2, int var3, int var4) {
      return new v8(var1, var2, var3, var4);
   }

   public static v8 V(v8 param0, long param1, int param3, int param4, int param5, int param6, int param7, Object param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v8.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 119986521325292L;
      int jx = this.f;
      int k = this.h;
      int lx = this.l;
      int i1 = this.F;
      return a<"r">(4672, 467430129288458243L ^ ix)
         + i1
         + a<"r">(19041, 4176981148303845409L ^ ix)
         + lx
         + a<"r">(12440, 522136702267593434L ^ ix)
         + k
         + a<"r">(16675, 6845091023372804962L ^ ix)
         + jx
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 121085033640627L;
      int jx = Integer.hashCode(this.F);
      jx = jx * b<"z">(28743, 6701352915085672665L ^ ix) + Integer.hashCode(this.l);
      jx = jx * b<"z">(5774, 7156334962754922003L ^ ix) + Integer.hashCode(this.h);
      return jx * b<"z">(5774, 7156334962754922003L ^ ix) + Integer.hashCode(this.f);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v8.txt]
   }

   public static void V(int var0) {
      i = var0;
   }

   public static int v() {
      return i;
   }

   public static int V() {
      int ix = v();

      try {
         return ix == 0 ? 116 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l1 = a ^ 29936884045588L;
      xm.a<"m">(0, 3562534895457796185L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = "\u009a0\u00e1\u00c4\u001c\u00edE\u00d8my\u00fe\u00d0F\u00f8\u00e2\u0086\u0018Y\u00e1\u00c52\u00b7\u00ae\u00f2\u008c\u0087\u00ecU\u0094\u00a8Q\u0093]\u00d6&\u001b:<\u00dc4m";
      int k1 = "\u009a0\u00e1\u00c4\u001c\u00edE\u00d8my\u00fe\u00d0F\u00f8\u00e2\u0086\u0018Y\u00e1\u00c52\u00b7\u00ae\u00f2\u008c\u0087\u00ecU\u0094\u00a8Q\u0093]\u00d6&\u001b:<\u00dc4m"
         .length();
      char c0 = 16;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[4];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "\u00d6\u00dcU\u0016\u0013`\u0082e\u000b^\u00e6\u0015\u0003`\u00d2\u00f2/\u007fZ\u00f9\u00fd\u00b2\u00ba\u0083";
                     int k = "\u00d6\u00dcU\u0016\u0013`\u0082e\u000b^\u00e6\u0015\u0003`\u00d2\u00f2/\u007fZ\u00f9\u00fd\u00b2\u00ba\u0083".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = jx++;
                        long lx = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(lx >>> 56),
                              (byte)(lx >>> 48),
                              (byte)(lx >>> 40),
                              (byte)(lx >>> 32),
                              (byte)(lx >>> 24),
                              (byte)(lx >>> 16),
                              (byte)(lx >>> 8),
                              (byte)lx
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
                     g = new Integer[3];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = " \u0088\u009b>\u00b4P#\u00d1\u00a4\u00db\u001a7\\F\u00be\u00ae\u00f5]<\u0081\u00934\u00dd\u0011j\b7\u0001R\u00fc\u00ea\u008f\u0010\u00e8\u001c\u00c4\u00aev\u00a19H\u00f6\u00d1\u008a\u00aa\u00cck\u00ab\u009a";
                  k1 = " \u0088\u009b>\u00b4P#\u00d1\u00a4\u00db\u001a7\\F\u00be\u00ae\u00f5]<\u0081\u00934\u00dd\u0011j\b7\u0001R\u00fc\u00ea\u008f\u0010\u00e8\u001c\u00c4\u00aev\u00a19H\u00f6\u00d1\u008a\u00aa\u00cck\u00ab\u009a"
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
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31652;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v8", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/v8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9508;
      if (g[ix] == null) {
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
         long jx = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v8", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/v8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
