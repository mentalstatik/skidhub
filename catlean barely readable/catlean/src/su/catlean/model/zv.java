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
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class zv {
   @NotNull
   private Object K;
   @Nullable
   private String Y;
   @Nullable
   private String u;
   @Nullable
   private Pair w;
   @Nullable
   private Pair t;
   @Nullable
   private Pair s;
   @Nullable
   private Pair V;
   private static final long a = xf.a(6605701553756922490L, 5127780929169406120L, MethodHandles.lookup().lookupClass()).a(210504778399339L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public zv(
      @NotNull Object var1,
      @Nullable String var2,
      @Nullable String var3,
      @Nullable Pair var4,
      char var5,
      char var6,
      @Nullable Pair var7,
      @Nullable Pair var8,
      @Nullable Pair var9,
      int var10
   ) {
      long i = ((long)var5 << 48 | (long)var6 << 48 >>> 16 | (long)var10 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"r">(13418, 6551892247530934326L ^ i));
      super();
      this.K = var1;
      this.Y = var2;
      this.u = var3;
      this.w = var4;
      this.t = var7;
      this.s = var8;
      this.V = var9;
   }

   @NotNull
   public final Object g() {
      return this.K;
   }

   public final void O(long var1, @NotNull Object var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"r">(9900, 6527501180046962683L ^ var1));
      this.K = var3;
   }

   @Nullable
   public final String s() {
      return this.Y;
   }

   public final void s(@Nullable String var1) {
      this.Y = var1;
   }

   @Nullable
   public final String y() {
      return this.u;
   }

   public final void c(@Nullable String var1) {
      this.u = var1;
   }

   @Nullable
   public final Pair Q() {
      return this.w;
   }

   public final void n(@Nullable Pair var1) {
      this.w = var1;
   }

   @Nullable
   public final Pair Z() {
      return this.t;
   }

   public final void d(@Nullable Pair var1) {
      this.t = var1;
   }

   @Nullable
   public final Pair n() {
      return this.s;
   }

   public final void L(@Nullable Pair var1) {
      this.s = var1;
   }

   @Nullable
   public final Pair z() {
      return this.V;
   }

   public final void M(@Nullable Pair var1) {
      this.V = var1;
   }

   public zv(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 3971412415744L;
      this(null, null, i, null, null, null, null, null, b<"y">(22731, 5082095058199578585L ^ var1), null);
   }

   static {
      long i1 = a ^ 60618437784032L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l1 = 0;
      String s1 = "\f\u00a7:\u00e7h\u00e5/\u00e4\u00be\r\u00bf\u00a9_\u00ba\u00c2\u0093\u0010\u00eb,\u00b7\u00a3:\u009aa\u009f0*\u00fcj\u00e6\u00c1\u00d6\u00dd";
      int i2 = "\f\u00a7:\u00e7h\u00e5/\u00e4\u00be\r\u00bf\u00a9_\u00ba\u00c2\u0093\u0010\u00eb,\u00b7\u00a3:\u009aa\u009f0*\u00fcj\u00e6\u00c1\u00d6\u00dd"
         .length();
      char c0 = 16;
      int k1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++k1, k1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int l2 = -1;
         astring[l1++] = s2;
         if ((k1 += c0) >= i2) {
            b = astring;
            c = new String[2];
            g = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i1 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[5];
            int j = 0;
            String sx = "\u00f9\u0091A\u0007\u0004\u00ad\u00ae:0\u00e1\u008b\u00b4\u0088\u00c6\u00f3n\u00b1r\u00f9+\u0091\u008a\u0081\u0092";
            int k = "\u00f9\u0091A\u0007\u0004\u00ad\u00ae:0\u00e1\u008b\u00b4\u0088\u00c6\u00f3n\u00b1r\u00f9+\u0091\u008a\u0081\u0092".length();
            byte b0 = 0;

            label32:
            while (true) {
               l2 = b0;
               b0 += 8;
               byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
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
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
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
                        if (b0 >= k) {
                           e = along;
                           f = new Integer[5];
                           return;
                        }
                        break;
                     default:
                        along1[l2] = k2;
                        if (b0 < k) {
                           continue label32;
                        }

                        sx = "U}\u0011\u00a2\u0006\u00cb\u00b8\u00fdK@\u00a6>n\u009f@\u00ca";
                        k = "U}\u0011\u00a2\u0006\u00cb\u00b8\u00fdK@\u00a6>n\u009f@\u00ca".length();
                        b0 = 0;
                  }

                  byte b1 = b0;
                  b0 += 8;
                  abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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

         c0 = s1.charAt(k1);
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16502;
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
            throw new RuntimeException("su/catlean/zv", exception);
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
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/zv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 11496;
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
            throw new RuntimeException("su/catlean/zv", exception);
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
         throw new RuntimeException("su/catlean/zv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
