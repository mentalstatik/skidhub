package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public abstract class ww extends wp {
   @NotNull
   private final String d;
   @Nullable
   private Object L;
   private boolean J;
   private boolean b;
   @NotNull
   private String s;
   private static String W;
   private static final long a = xf.a(5781380429866991319L, -592769703531486004L, MethodHandles.lookup().lookupClass()).a(69840272951088L);
   private static final String[] i;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] w;
   private static final Integer[] z;
   private static final Map A;
   private static final long D;

   public ww(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 35252576641856L;
      Intrinsics.checkNotNullParameter(var1, b<"a">(1575, 2733882634743602187L ^ var2));
      super(ix);
      this.d = var1;
      this.J = true;
      this.s = "";
   }

   @NotNull
   protected final String P() {
      return this.s;
   }

   protected final void x(@NotNull String var1, int var2, int var3, short var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, b<"a">(21692, 357754908078385263L ^ ix));
      this.s = var1;
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor var1, int var2, int var3, long var4) {
      long ix = var4 ^ 72633002204470L;
      long j = var4 ^ 126475099237880L;
      long k = var4 ^ 129782274430241L;
      long l = var4 ^ 75314371925795L;
      long i1 = var4 ^ 18638003641723L;
      long i2 = var4 ^ 11949353473926L;
      int j1 = (int)((var4 ^ 11949353473926L) >>> 32);
      int k1 = (int)((var4 ^ 11949353473926L) << 32 >>> 48);
      int l1 = (int)(i2 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, b<"a">(23387, 7153031174861234305L ^ var4));
      float f = lz.B(ix).getWindow().getGuiScaledWidth() / 2.0F - this.D() / 2.0F;
      float f1 = lz.B(ix).getWindow().getGuiScaledHeight() / 2.0F - this.r() / 2.0F - 50.0F;
      s6.m(l).C(var1, this.d, i1, f + this.D() / 2.0F, f1 + 3, e<"o">(11706, 8658767565826244532L ^ var4));
      this.w(var1, f, j, f1);
      this.r(var1, f, k, f1);
      this.y(var1, j1, (char)k1, f, l1, f1, var2, var3);
   }

   private final void w(GuiGraphicsExtractor param1, float param2, long param3, float param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ww.txt]
   }

   private final void r(GuiGraphicsExtractor param1, float param2, long param3, float param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ww.txt]
   }

   @NotNull
   protected abstract List z(long var1);

   @NotNull
   protected abstract String W(Object var1, long var2);

   protected abstract boolean r(Object var1, long var2);

   protected abstract void H(Object var1, long var2);

   private final void y(GuiGraphicsExtractor param1, int param2, char param3, float param4, int param5, float param6, int param7, int param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ww.txt]
   }

   @Override
   public void i(int param1, int param2, char param3, int param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ww.txt]
   }

   @Override
   public void J(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ww.txt]
   }

   @Override
   public void u(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ww.txt]
   }

   public void k(@NotNull GuiGraphicsExtractor var1, int var2, short var3, float var4, float var5, char var6, Object var7) {
      long ix = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      Intrinsics.checkNotNullParameter(var1, b<"a">(5051, 940009517733177739L ^ ix));
   }

   public static void r(String var0) {
      W = var0;
   }

   public static String S() {
      return W;
   }

   static {
      long j2 = a ^ 11564058679431L;
      xm.a<"m">("e8d8Nb", -8796631550890768645L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int l1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ww/1.txt>";
      int i2 = 851 /* encrypted table #0, raw/blobs/ww/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     i = astring;
                     o = new String[12];
                     A = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int l = 0;
                     String sx = ".\u000b\u00b0\u00f3\u00fa\u000f\u00e1u\u00db\u0012\u0014:1\u00f4\u00ea\u00a7\u00b3\u009c\u00c5s\b\u00f8E\u00bf\u00e07\u0011\u00a8&v\u00a4I\u0083\u00b6*e\u00d7\u0000^\u00batw\u0093-P\u00e3\u009c\u008f\u0080*\u0092\u0086so\u0013\u001c";
                     int i1 = ".\u000b\u00b0\u00f3\u00fa\u000f\u00e1u\u00db\u0012\u0014:1\u00f4\u00ea\u00a7\u00b3\u009c\u00c5s\b\u00f8E\u00bf\u00e07\u0011\u00a8&v\u00a4I\u0083\u00b6*e\u00d7\u0000^\u00batw\u0093-P\u00e3\u009c\u008f\u0080*\u0092\u0086so\u0013\u001c"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = sx.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = l++;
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
                                    w = along;
                                    z = new Integer[9];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = -4066504327441996416L;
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
                                    D = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 sx = "\u00ec\u00fb \u00b8\\\u00f0\u00d5wj\u00e4n\u0015v\u000f_\u00b0";
                                 i1 = "\u00ec\u00fb \u00b8\\\u00f0\u00d5wj\u00e4n\u0015v\u000f_\u00b0".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = l++;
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
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u000bp\"\u00e2%\u00fe\u0086:\u0017\u00cf\u00fd\u00a5a\u0091D!f\u00ebq_\u00c2T\u008c\u00e5/\u008dg\u000f\u00fd\u00e0y\u008c zHf\u00e2\u0096i\u00b2\u00d75\u00c3p`\u008fJa\u00e5\u00af\u0090J\u00c7\u0094\u00e2\u008d\u00c2\u000e\u00c0&k\u0088\u00f17\\";
                  i2 = "\u000bp\"\u00e2%\u00fe\u0086:\u0017\u00cf\u00fd\u00a5a\u0091D!f\u00ebq_\u00c2T\u008c\u00e5/\u008dg\u000f\u00fd\u00e0y\u008c zHf\u00e2\u0096i\u00b2\u00d75\u00c3p`\u008fJa\u00e5\u00af\u0090J\u00c7\u0094\u00e2\u008d\u00c2\u000e\u00c0&k\u0088\u00f17\\"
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

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29385;
      if (o[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])p.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ww", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = i[ix].getBytes("ISO-8859-1");
         o[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return o[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = b(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/ww" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6932;
      if (z[ix] == null) {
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
         long j = w[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])A.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               A.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ww", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         z[ix] = k;
      }

      return z[ix];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = e(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ww" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
