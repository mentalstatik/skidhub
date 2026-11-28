package su.catlean.render;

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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;

public final class e3 extends ed {
   @NotNull
   public static final e3 o;
   private static final long b = xf.a(-7690132944050253044L, 1787839897914360623L, MethodHandles.lookup().lookupClass()).a(200206567896407L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private e3(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 12753016816186L;
      super(ix, b<"j">(3607, 9169930371422440924L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/e3.txt]
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor var1, long var2) {
      long l2 = var2 ^ 46757896213092L;
      int ix = (int)((var2 ^ 46757896213092L) >>> 48);
      int jx = (int)((var2 ^ 46757896213092L) << 16 >>> 32);
      int k = (int)(l2 << 48 >>> 48);
      long l = var2 ^ 45996078803841L;
      long i1 = var2 ^ 28566276900495L;
      long j1 = var2 ^ 117203993428851L;
      long k1 = var2 ^ 18340101200113L;
      long l1 = var2 ^ 77486025298389L;
      long i2 = var2 ^ 14140082139216L;
      int k2 = xm.a<"m">(6727593331442861992L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"j">(22053, 6271513443911694879L ^ var2));
      byte b0 = 2;
      int j2 = k2;

      for (ItemStack itemstack : ym.I(lz.l(l), k1)) {
         Color color = zo.p.P(b0, i2);
         Color color1 = zo.p.P(b0 * 2, i2);
         Color color2 = sf.q.x(i1, color, 0.4F);
         Color color3 = sf.q.x(i1, color1, 0.4F);
         float f1 = this.a(l1) + b0;
         float f3 = this.T(j1) + 15.0F;
         Matrix3x2fStack matrix3x2fstack = var1.pose();
         Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, b<"j">(13747, 3677548544768186764L ^ var2));
         li.M(f1, f3, 16.0F, 4.0F, 1.5F, color2, color2, color3, color3, matrix3x2fstack, (char)ix, 1.0F, jx, k, color1);
         float fx = Mth.clamp(16.0F - itemstack.getDamageValue() * 16.0F / itemstack.getMaxDamage() + 2.0F, 0.0F, 16.0F);
         float f2 = this.a(l1) + b0;
         float f4 = this.T(j1) + 15.0F;
         matrix3x2fstack = var1.pose();
         Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, b<"j">(13747, 3677548544768186764L ^ var2));
         li.M(f2, f4, fx, 4.0F, 1.5F, color, color, color1, color1, matrix3x2fstack, (char)ix, 1.0F, jx, k, color1);
         b0 += 20;
         if (j2 == 0) {
            break;
         }
      }
   }

   static {
      long l1 = b ^ 78069516168913L;
      long i2 = l1 ^ 129207492205702L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "z\u008f\u00b1\u00ca\u0097\u00d43?\u00bf\u00c3j.\u000b\u00e38\u00be\u0010\u00b6\u00ce|S\u0006\u00e1\u001a\u0010C?g\u00a5G\u00beo\u009b\u008dg\f9\u009b\u001f'\u0004 !\u0013h\u00d8\\@\fy\u00b4\u0017\u0082\u0088QTDj\u00d0\u00fbb\u00c6i%\u008a\u00c5\tG\u0098lK\u00fc%\u00c5";
      int k1 = "z\u008f\u00b1\u00ca\u0097\u00d43?\u00bf\u00c3j.\u000b\u00e38\u00be\u0010\u00b6\u00ce|S\u0006\u00e1\u001a\u0010C?g\u00a5G\u00beo\u009b\u008dg\f9\u009b\u001f'\u0004 !\u0013h\u00d8\\@\fy\u00b4\u0017\u0082\u0088QTDj\u00d0\u00fbb\u00c6i%\u008a\u00c5\tG\u0098lK\u00fc%\u00c5"
         .length();
      char c0 = 24;
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k2) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     d = astring;
                     f = new String[5];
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
                     String s = "\u00d9KY\u00c6{l\b=\u00993\u00e2\u00ca\u00ae\u001b\u00a1\u001f\u0095M\u00b7\u00c3\u001c\u0014\u0091$";
                     int k = "\u00d9KY\u00c6{l\b=\u00993\u00e2\u00ca\u00ae\u001b\u00a1\u001f\u0095M\u00b7\u00c3\u001c\u0014\u0091$".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = jx++;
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
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[k2] = l2;
                     } while (b0 < k);

                     h = along;
                     i = new Integer[3];
                     o = new e3(i2);
                     return;
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label45;
                  }

                  s1 = "=\u00e0YA\u00ff\u00fc6U\u00b8#{\u0013K\f\u001af\u0018W\u0091\u00b3\u00131d\u00fcU\u001d\u000e\u001e\u00ca\u00abM\u00b0\u00f6\u00f5{@\u00d3\u00b8\u007f\u00f4>";
                  k1 = "=\u00e0YA\u00ff\u00fc6U\u00b8#{\u0013K\f\u001af\u0018W\u0091\u00b3\u00131d\u00fcU\u001d\u000e\u001e\u00ca\u00abM\u00b0\u00f6\u00f5{@\u00d3\u00b8\u007f\u00f4>"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29086;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e3", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         f[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/e3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17040;
      if (i[ix] == null) {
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/e3", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = d(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/e3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
