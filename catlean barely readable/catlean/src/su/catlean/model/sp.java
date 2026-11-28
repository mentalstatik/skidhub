package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedRange;
import org.jetbrains.annotations.NotNull;

public final class sp {
   @NotNull
   private static final Random O;
   private static int[] J;
   private static final long a = xf.a(-603945920878023958L, 6958450122023970578L, MethodHandles.lookup().lookupClass()).a(5959332330021L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final Random U() {
      return O;
   }

   public static final int e(int var0, int var1, boolean var2) {
      return MathKt.roundToInt(var0 + (var1 - var0) * (float)Z(var2));
   }

   public static final float A(float var0, float var1, boolean var2) {
      return var0 + (var1 - var0) * (float)Z(var2);
   }

   public static final double T(double var0, double var2, boolean var4) {
      return var0 + (var2 - var0) * Z(var4);
   }

   public static final double M(int var0, @NotNull ClosedRange var1, short var2, boolean var3, int var4) {
      long i = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"o">(16094, 1640457073264318664L ^ i));
      return T(((Number)var1.getStart()).doubleValue(), ((Number)var1.getEndInclusive()).doubleValue(), var3);
   }

   public static final float W(int var0, @NotNull ClosedRange var1, char var2, boolean var3, int var4) {
      long i = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"o">(16094, 1640526840868357637L ^ i));
      return A(((Number)var1.getStart()).floatValue(), ((Number)var1.getEndInclusive()).floatValue(), var3);
   }

   public static final int q(@NotNull ClosedRange var0, long var1, boolean var3) {
      var1 = a ^ var1;
      xm.a<"m">(-7355889247176969328L, var1);
      Intrinsics.checkNotNullParameter(var0, a<"o">(22615, 8491560133422776502L ^ var1));

      try {
         int i = e(((Number)var0.getStart()).intValue(), ((Number)var0.getEndInclusive()).intValue(), var3);
         if (xm.a<"m">(-7389258544241102993L, var1) == 0) {
            xm.a<"m">(new int[2], -7396829609103309989L, var1);
         }

         return i;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7351260062934579450L, var1);
      }
   }

   public static final double Z(boolean var0) {
      return O.nextDouble();
   }

   public static final double h() {
      return O.nextGaussian();
   }

   static {
      long l1 = a ^ 76097999655944L;
      int[] aint = new int[1];
      xm.a<"m">(aint, -2037546084786619973L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(l1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int j1 = 0;
      String s = "\u00efm\u00e9\u001d\u0081\u0004\u00fa\u00c3E\u0016\u00bb\u001eQ\u00fb\u00b3\u00dc\u0010U\u00f5\u00bdl\u00a3m\u00a2\u00fd\u0094\u00ee\u00ecR4$<\u00c1";
      int k1 = "\u00efm\u00e9\u001d\u0081\u0004\u00fa\u00c3E\u0016\u00bb\u001eQ\u00fb\u00b3\u00dc\u0010U\u00f5\u00bdl\u00a3m\u00a2\u00fd\u0094\u00ee\u00ecR4$<\u00c1"
         .length();
      char c0 = 16;
      int i1 = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++i1, i1 + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[j1++] = s1;
         if ((i1 += c0) >= k1) {
            b = astring;
            c = new String[2];
            Cipher cipher;
            Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int j = 1; j < 8; j++) {
               abyte2[j] = (byte)(l1 << j * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long k = 5501785694337483358L;
            byte[] abyte = cipher.doFinal(
               new byte[]{(byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k}
            );
            long i2 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b0 = -1;
            long i = i2;
            O = new Random(i);
            return;
         }

         c0 = s.charAt(i1);
      }
   }

   public static void I(int[] var0) {
      J = var0;
   }

   public static int[] X() {
      return J;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16479;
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
            throw new RuntimeException("su/catlean/sp", exception);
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
         throw new RuntimeException("su/catlean/sp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
