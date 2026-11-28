package su.catlean.render;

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
import org.jetbrains.annotations.NotNull;
import su.catlean.gui.widget.SettingRowWidget;
import su.catlean.model.ch;

public final class lg extends SettingRowWidget {
   @NotNull
   private final Setting c;
   @NotNull
   private final ch m;
   private static final long b = xf.a(-2735005874811032126L, -5751686592203940020L, MethodHandles.lookup().lookupClass()).a(234001764910945L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long l;

   public lg(@NotNull Setting var1, long var2) {
      var2 = b ^ var2;
      long ix = var2 ^ 60446319861499L;
      long jx = var2 ^ 53680754025338L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(31533, 4002657223583318742L ^ var2));
      super(var1, ix);
      this.c = var1;
      this.m = new ch(jx, yr.OUT_QUINT, l);
   }

   @NotNull
   @Override
   public Setting K() {
      return this.c;
   }

   @Override
   public void S(@NotNull GuiGraphicsExtractor param1, long param2, int param4, int param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lg.txt]
   }

   @Override
   public void v(double var1, long var3, double var5, int var7) {
   }

   @Override
   public void O(double var1, double var3, int var5) {
   }

   @Override
   public void z(int var1, long var2) {
   }

   @Override
   public void D(char var1, long var2) {
   }

   @Override
   public boolean S(double var1, long var3, double var5, double var7) {
      return false;
   }

   @Override
   public void o() {
   }

   static {
      long k1 = b ^ 79042442550593L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int j2 = 0;
      String s1 = "\u00da\u00fba9S\n!t,{\u008c\u00a435J\u009a \u0095\u001c+\u00f4K1\u0091\u0003\u00b8\u0089\u0096\u00af&\u001ds,1\u00a2\u00f7W9\u0007c\u0002\u0004\u00c5\u000e\u00cc\u00a3\u00ea0\u00b0\u0010=f\u0011:\u0090\u00d9C\u00f7#\u008f\u00c0@\u0093Z\u0016a";
      int k2 = "\u00da\u00fba9S\n!t,{\u008c\u00a435J\u009a \u0095\u001c+\u00f4K1\u0091\u0003\u00b8\u0089\u0096\u00af&\u001ds,1\u00a2\u00f7W9\u0007c\u0002\u0004\u00c5\u000e\u00cc\u00a3\u00ea0\u00b0\u0010=f\u0011:\u0090\u00d9C\u00f7#\u008f\u00c0@\u0093Z\u0016a"
         .length();
      char c0 = 16;
      int i2 = -1;

      while (true) {
         byte[] abyte3 = cipher2.doFinal(s1.substring(++i2, i2 + c0).getBytes("ISO-8859-1"));
         String s2 = b(abyte3).intern();
         int k3 = -1;
         astring[j2++] = s2;
         if ((i2 += c0) >= k2) {
            d = astring;
            f = new String[3];
            k = new HashMap(13);
            Cipher cipher1;
            cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int kx = 1; kx < 8; kx++) {
               abyte4[kx] = (byte)(k1 << kx * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
            long[] along = new long[5];
            int lx = 0;
            String s = ":$\u00a9I\u00a6|i\u00c8\u00e2\u0014W\u00e3\u00bd\u00ef\u00a4\u008f\u00ce\u00fd0\u0000\u0089\u00f8\u00fa\u00e5";
            int i1 = ":$\u00a9I\u00a6|i\u00c8\u00e2\u0014W\u00e3\u00bd\u00ef\u00a4\u008f\u00ce\u00fd0\u0000\u0089\u00f8\u00fa\u00e5".length();
            byte b0 = 0;

            label42:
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
                           i = along;
                           j = new Integer[5];
                           Cipher cipher;
                           cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                           secretkeyfactory = SecretKeyFactory.getInstance("DES");
                           abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int ix = 1; ix < 8; ix++) {
                              abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                           }

                           cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                           long jx = 9073772907302907048L;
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
                           long i3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           byte b2 = -1;
                           l = i3;
                           return;
                        }
                        break;
                     default:
                        along1[k3] = j3;
                        if (b0 < i1) {
                           continue label42;
                        }

                        s = "\u00ed\u00a6\u00dbPt\u00d0\u00e2\u009e\u00de\u00bd\u00fe@\u00c9\u0099\u0081\u0096";
                        i1 = "\u00ed\u00a6\u00dbPt\u00d0\u00e2\u009e\u00de\u00bd\u00fe@\u00c9\u0099\u0081\u0096".length();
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

         c0 = s1.charAt(i2);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13913;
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
            throw new RuntimeException("su/catlean/lg", exception);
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
         throw new RuntimeException("su/catlean/lg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26403;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])k.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lg", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = kx;
      }

      return j[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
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
         throw new RuntimeException("su/catlean/lg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
