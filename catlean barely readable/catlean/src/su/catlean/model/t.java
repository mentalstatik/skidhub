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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class t {
   private final float g;
   @NotNull
   private final String d;
   @NotNull
   private final ch J;
   @NotNull
   private final Function0 P;
   private static final long a = xf.a(-1808575866178603837L, -3883049101234696797L, MethodHandles.lookup().lookupClass()).a(224551605723158L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] h;
   private static final Map i;
   private static final long j;

   public t(float var1, char var2, int var3, int var4, @NotNull String var5, @NotNull ch var6, @NotNull Function0 var7) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var5, a<"d">(5753, 9180365599008277193L ^ ix));
      Intrinsics.checkNotNullParameter(var6, a<"d">(14774, 4688568951496994053L ^ ix));
      Intrinsics.checkNotNullParameter(var7, a<"d">(27209, 6710012495314370290L ^ ix));
      super();
      this.g = var1;
      this.d = var5;
      this.J = var6;
      this.P = var7;
   }

   public final float k() {
      return this.g;
   }

   @NotNull
   public final String T() {
      return this.d;
   }

   @NotNull
   public final ch P() {
      return this.J;
   }

   @NotNull
   public final Function0 G() {
      return this.P;
   }

   public final float u() {
      return this.g;
   }

   @NotNull
   public final String J() {
      return this.d;
   }

   @NotNull
   public final ch r() {
      return this.J;
   }

   @NotNull
   public final Function0 m() {
      return this.P;
   }

   @NotNull
   public final t e(float var1, @NotNull String var2, @NotNull ch var3, long var4, @NotNull Function0 var6) {
      var4 = a ^ var4;
      long l = var4 ^ 22183637146900L;
      int ix = (int)((var4 ^ 22183637146900L) >>> 48);
      int jx = (int)((var4 ^ 22183637146900L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var2, a<"d">(1164, 2354926018726689410L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"d">(12454, 5359313745782853290L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"d">(21915, 7805208671429438356L ^ var4));
      return new t(var1, (char)ix, jx, k, var2, var3, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 120208752889239L;
      Function0 function0 = this.P;
      ch ch = this.J;
      String s = this.d;
      float fx = this.g;
      return a<"d">(15799, 6793362071815118729L ^ ix)
         + fx
         + a<"d">(261, 5536345907206808371L ^ ix)
         + s
         + a<"d">(32230, 4528670594080612315L ^ ix)
         + ch
         + a<"d">(8493, 5849504196034609941L ^ ix)
         + function0
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 39600243626007L;
      int jx = Float.hashCode(this.g);
      jx = jx * b<"z">(1342, 8729520936185006713L ^ ix) + this.d.hashCode();
      jx = jx * b<"z">(4696, 7429841641660456220L ^ ix) + this.J.hashCode();
      return jx * b<"z">(4696, 7429841641660456220L ^ ix) + this.P.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t.txt]
   }

   static {
      long k1 = a ^ 130222125964949L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/t/1.txt>";
      int j2 = 777 /* encrypted table #0, raw/blobs/t/0.txt */;
      char c0 = 24;
      int k2 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (i3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[10];
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int l = 0;
                     String s = "\u00f7\u001eC\u0083\u00d1\u000b\u0001\u00c5\u00d6\u00d9\u00dfp\u00c0!`\u0004k\u008f\u00d3\u00d40\u00e9xV";
                     int i1 = "\u00f7\u001eC\u0083\u00d1\u000b\u0001\u00c5\u00d6\u00d9\u00dfp\u00c0!`\u0004k\u008f\u00d3\u00d40\u00e9xV".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = l++;
                        long j1 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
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
                        byte b2 = -1;
                        along[i3] = j3;
                     } while (b0 < i1);

                     f = along;
                     h = new Integer[3];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long jx = -8043594119476601104L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     j = l2;
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label56;
                  }

                  s1 = "\f\u00ba\u00fb6e\u00e0>\u00ba:\u00d8/t\u00af\u00b5\u009c\u0084\u0010\u0010\u00d0\u00d2\u008dIRu\u00d5\u00f9\u00c7\u0094+Q\u00a7)\u00cc";
                  j2 = "\f\u00ba\u00fb6e\u00e0>\u00ba:\u00d8/t\u00af\u00b5\u009c\u0084\u0010\u0010\u00d0\u00d2\u008dIRu\u00d5\u00f9\u00c7\u0094+Q\u00a7)\u00cc"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            i3 = 0;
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
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22532;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t", exception);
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
         throw new RuntimeException("su/catlean/t" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10492;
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/t", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/t" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
