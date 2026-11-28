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
import su.catlean.model.ch;

public class wp {
   @NotNull
   private final ch P;
   private float K;
   private float e;
   private float f;
   private boolean n;
   private static boolean c;
   private static final long g = xf.a(-7008969359982259614L, -3488874552918880347L, MethodHandles.lookup().lookupClass()).a(136872189980432L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final long[] u;
   private static final Integer[] x;
   private static final Map y;
   private static final long C;

   public wp(long var1) {
      var1 = g ^ var1;
      long i = var1 ^ 113988368526143L;
      super();
      this.P = new ch(i, yr.OUT_QUINT, C);
      this.K = 200.0F;
      this.e = 250.0F;
   }

   @NotNull
   public final ch f() {
      return this.P;
   }

   public final float D() {
      return this.K;
   }

   public final void Z(float var1) {
      this.K = var1;
   }

   public final float r() {
      return this.e;
   }

   public final void n(float var1) {
      this.e = var1;
   }

   public final float W() {
      return this.f;
   }

   public final void H(float var1) {
      this.f = var1;
   }

   public final boolean t() {
      return this.n;
   }

   public final void s(boolean var1) {
      this.n = var1;
   }

   public final void s(@NotNull GuiGraphicsExtractor param1, int param2, short param3, short param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wp.txt]
   }

   public void k(@NotNull GuiGraphicsExtractor var1, int var2, int var3, long var4) {
      Intrinsics.checkNotNullParameter(var1, a<"m">(869, 5590592866826164985L ^ var4));
   }

   public void i(int param1, int param2, char param3, int param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wp.txt]
   }

   public void x() {
   }

   public void J(int var1, int var2, long var3) {
      long i = (long)var2 << 32 | var3 << 32 >>> 32;

      try {
         if (var1 == d<"i">(32424, 3809875560429120877L ^ i)) {
            this.n = true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7698268482668646799L, i);
      }
   }

   public void u(char var1, long var2) {
   }

   public void q(double var1, double var3, long var5, double var7) {
      this.f += (float)var7 * 10.0F;
      this.f = Math.min(this.f, 0.0F);
   }

   public static void x(boolean var0) {
      c = var0;
   }

   public static boolean H() {
      return c;
   }

   public static boolean B() {
      boolean flag = H();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw c(numberformatexception);
      }
   }

   static {
      long j2 = g ^ 15691890423126L;
      xm.a<"m">(false, 4039725765394886728L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int l1 = 0;
      String s1 = "\u0089\u009f7j\u00ded\u0098\u00b9\u00fc\u00ca\u0087p\u00bc7\u0096\u008f\u0010Jh\u00f4I\\\u00cb\u00a3\u00c1v\u00ec\u0096\u00e6\u00e3\u0095\u00c4O\u00182e=\u00aa~\u0099OG\u00b2\u00f3\u00d5,\u00d3\u00d6\u0088\u00e2\u00c5p\u009f\u001es?\u00f3\u000b";
      int i2 = "\u0089\u009f7j\u00ded\u0098\u00b9\u00fc\u00ca\u0087p\u00bc7\u0096\u008f\u0010Jh\u00f4I\\\u00cb\u00a3\u00c1v\u00ec\u0096\u00e6\u00e3\u0095\u00c4O\u00182e=\u00aa~\u0099OG\u00b2\u00f3\u00d5,\u00d3\u00d6\u0088\u00e2\u00c5p\u009f\u001es?\u00f3\u000b"
         .length();
      char c0 = 16;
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
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     j = astring;
                     k = new String[5];
                     y = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(j2 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int lx = 0;
                     String s = "yRT\u00b6i\u00da\u00dd\u00917\u0084\u008c\u00c6\u00acP&\u00ac\u00a6\u000fZn\u008b\u00bb%Y\u00dc\u0014\u00da?\u0081`\u00c8\u00f72\u00a2d\u00b2\u001c6\u009b((\u00a4v\u00ed\t\u00bb\u00a0\u00ca&A\u00b4h\u00f2\u00e5O\u0007\u0004\u00a4\u00ea\u00ac\u00dc\u00ecu8\u00dc\u00a51\u0018\u008f3\u00cb\u0018";
                     int i1 = "yRT\u00b6i\u00da\u00dd\u00917\u0084\u008c\u00c6\u00acP&\u00ac\u00a6\u000fZn\u008b\u00bb%Y\u00dc\u0014\u00da?\u0081`\u00c8\u00f72\u00a2d\u00b2\u001c6\u009b((\u00a4v\u00ed\t\u00bb\u00a0\u00ca&A\u00b4h\u00f2\u00e5O\u0007\u0004\u00a4\u00ea\u00ac\u00dc\u00ecu8\u00dc\u00a51\u0018\u008f3\u00cb\u0018"
                        .length();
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
                                    u = along;
                                    x = new Integer[11];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int i = 1; i < 8; i++) {
                                       abyte4[i] = (byte)(j2 << i * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = -7033163543679905748L;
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
                                    C = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00e5\u00d7\u009a\u008d3\u0007\u00e6\u00b7\u00b2\u00ed\u00d9\u00b9\u00ae\u00cfs\u00ff";
                                 i1 = "\u00e5\u00d7\u009a\u008d3\u0007\u00e6\u00b7\u00b2\u00ed\u00d9\u00b9\u00ae\u00cfs\u00ff".length();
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
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u009c\u008e\u00de;f\u0010\u0099y\u00b4f\u00c6\u0091\n\u00a4h\u00c25\u0083\u0018\u00dc\u00de\u00dc\u00db\u0095 `\u00a8\u00cd\u001e\\\u008d\u00fc\u00d0b\u00813\u0018<\u00ffE\u00ea\u008a\u00cf\u0004?sWg.p\u0094b\u00ea\u0084_\u00d4\u00b8";
                  i2 = "\u009c\u008e\u00de;f\u0010\u0099y\u00b4f\u00c6\u0091\n\u00a4h\u00c25\u0083\u0018\u00dc\u00de\u00dc\u00db\u0095 `\u00a8\u00cd\u001e\\\u008d\u00fc\u00d0b\u00813\u0018<\u00ffE\u00ea\u008a\u00cf\u0004?sWg.p\u0094b\u00ea\u0084_\u00d4\u00b8"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException c(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4231;
      if (k[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])l.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = j[i].getBytes("ISO-8859-1");
         k[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return k[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/wp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 30862;
      if (x[i] == null) {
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
         long jx = u[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])y.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               y.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wp", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         x[i] = kx;
      }

      return x[i];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = d(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/wp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
