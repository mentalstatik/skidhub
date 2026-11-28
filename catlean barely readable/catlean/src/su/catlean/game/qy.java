package su.catlean.game;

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
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class qy {
   @NotNull
   private final String k;
   @NotNull
   private final ItemStack D;
   private final long K;
   private static final long a = xf.a(-2037895560910546937L, -5092202071509338268L, MethodHandles.lookup().lookupClass()).a(208383356088781L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public qy(@NotNull String var1, @NotNull ItemStack var2, long var3, long var5) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"x">(21207, 2395956271766662837L ^ var5));
      Intrinsics.checkNotNullParameter(var2, "i");
      super();
      this.k = var1;
      this.D = var2;
      this.K = var3;
   }

   @NotNull
   public final String g() {
      return this.k;
   }

   @NotNull
   public final ItemStack Y() {
      return this.D;
   }

   public final long y() {
      return this.K;
   }

   @NotNull
   public final String h() {
      return this.k;
   }

   @NotNull
   public final ItemStack c() {
      return this.D;
   }

   public final long v() {
      return this.K;
   }

   @NotNull
   public final qy x(@NotNull String var1, @NotNull ItemStack var2, long var3, short var5, int var6, char var7) {
      long i = ((long)var5 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48) ^ a;
      long j = i ^ 137637010541732L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(11057, 6447492113657867168L ^ i));
      Intrinsics.checkNotNullParameter(var2, "i");
      return new qy(var1, var2, var3, j);
   }

   public static qy F(qy var0, String var1, ItemStack var2, long var3, long var5, int var7, Object var8) {
      var5 = a ^ var5;
      long j1 = var5 ^ 7558901473L;
      int i = (int)((var5 ^ 7558901473L) >>> 48);
      int j = (int)((var5 ^ 7558901473L) << 16 >>> 32);
      int kx = (int)(j1 << 48 >>> 48);
      Module[] a_7 = xm.a<"m">(-7354601432024025286L, var5);

      int i1;
      label55: {
         label54: {
            try {
               i1 = var7 & 1;
               if (a_7 == null) {
                  break label55;
               }

               if (i1 == 0) {
                  break label54;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -7357172771237069127L, var5);
            }

            var1 = var0.k;
         }

         i1 = var7 & 2;
      }

      label46: {
         label45: {
            try {
               if (a_7 == null) {
                  break label46;
               }

               if (i1 == 0) {
                  break label45;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -7357172771237069127L, var5);
            }

            var2 = var0.D;
         }

         i1 = var7 & 4;
      }

      if (i1 != 0) {
         var3 = var0.K;
      }

      try {
         qy qy = var0.x(var1, var2, var3, (short)i, j, (char)kx);
         int l = xm.a<"m">(-7366023025611250036L, var5);
         if (var5 > 0L) {
            if (l == 0) {
               return qy;
            }

            l = 3;
         }

         xm.a<"m">(new Module[l], -7421435638770831783L, var5);
         return qy;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7357172771237069127L, var5);
      }
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 137647482259218L;
      long j = this.K;
      ItemStack itemstack = this.D;
      String s = this.k;
      return a<"x">(18827, 6890786542001567772L ^ i)
         + s
         + a<"x">(32329, 1455856343418638299L ^ i)
         + itemstack
         + a<"x">(12182, 4381329477240610307L ^ i)
         + j
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 47987042710803L;
      int kx = this.k.hashCode();
      kx = kx * b<"t">(27587, 7031389988599402978L ^ i) + this.D.hashCode();
      Module[] a_71 = xm.a<"m">(-4296651647906174326L, i);
      kx = kx * b<"t">(25936, 7578224116246093680L ^ i) + Long.hashCode(this.K);
      Module[] a_7 = a_71;
      if (a_7 == null) {
         int j = xm.a<"m">(-4283629978308676970L, i);
         xm.a<"m">(++j, -4289349696178074259L, i);
      }

      return kx;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qy.txt]
   }

   static {
      long i1 = a ^ 64113430764955L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k1 = 0;
      String s1 = "\u00dd\u007f\u00d16\u0010\u00dbG\u009eI\u0091\u00a1]lze\u00acu\u00bb\u007f\u00a6\u007f\u0003\u00b8k\u00a8\u0093\u00a8\u0006fo\u001bc(\u00de\u00c3\u00fa\u0082\u00c8\u00a5\u00c7\u00b8\u0003\u0098\u0096\u00e3\u0011\u0080\u0015\u00fe\u00b5\u007fM\u008e\u0087./if\u00b7}\u00b7 \u00aez:a\u0083\t\u00f5\u00da\u00a8\u0019b \u0094t/%\u00fe\u00a4\u00c3Q#aWd\u00b8\u00847\u00b9\u00a5\u00a3=k\u00de\u008c\u001a':\u001b\u00d9\u0013T\u00aa\u00fdr";
      int l1 = "\u00dd\u007f\u00d16\u0010\u00dbG\u009eI\u0091\u00a1]lze\u00acu\u00bb\u007f\u00a6\u007f\u0003\u00b8k\u00a8\u0093\u00a8\u0006fo\u001bc(\u00de\u00c3\u00fa\u0082\u00c8\u00a5\u00c7\u00b8\u0003\u0098\u0096\u00e3\u0011\u0080\u0015\u00fe\u00b5\u007fM\u008e\u0087./if\u00b7}\u00b7 \u00aez:a\u0083\t\u00f5\u00da\u00a8\u0019b \u0094t/%\u00fe\u00a4\u00c3Q#aWd\u00b8\u00847\u00b9\u00a5\u00a3=k\u00de\u008c\u001a':\u001b\u00d9\u0013T\u00aa\u00fdr"
         .length();
      char c0 = ' ';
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
                     c = new String[5];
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
                     String s = "\u001aI\u0085\u00c0\u00d2\"9\u00e3\u0017\u0096\u0082FL\u0011b\u00b4";
                     int kx = "\u001aI\u0085\u00c0\u00d2\"9\u00e3\u0017\u0096\u0082FL\u0011b\u00b4".length();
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
                     } while (b0 < kx);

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

                  s1 = "\u00ad\u00b1!\u00e6M\u00afNfjyn\u00f8\u00df\u001b\u00a0L\u00bc\u0001p\u000b\u00a4^{\u00ed\u0010\u0000\u00cb\u008c\u0082\u009cg\u000b\u0004m\u00d2M\u00eb\b\u00ab\u0085\u008f";
                  l1 = "\u00ad\u00b1!\u00e6M\u00afNfjyn\u00f8\u00df\u001b\u00a0L\u00bc\u0001p\u000b\u00a4^{\u00ed\u0010\u0000\u00cb\u008c\u0082\u009cg\u000b\u0004m\u00d2M\u00eb\b\u00ab\u0085\u008f"
                     .length();
                  c0 = 24;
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

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1745;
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
            throw new RuntimeException("su/catlean/qy", exception);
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
         throw new RuntimeException("su/catlean/qy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16231;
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
            throw new RuntimeException("su/catlean/qy", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = kx;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(i, j);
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
         throw new RuntimeException("su/catlean/qy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
