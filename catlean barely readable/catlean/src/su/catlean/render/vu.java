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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.ch;
import su.catlean.model.g;
import su.catlean.module.Module;

public final class vu {
   private float X;
   private float m;
   private float a;
   private float z;
   @NotNull
   private String f;
   @NotNull
   private Function0 V;
   private final int P;
   @NotNull
   private final Color H;
   @NotNull
   private final Color n;
   private final float F;
   private final float k;
   @NotNull
   private final ch D;
   private static Module[] l;
   private static final long b = xf.a(6614547930356396259L, 5226821414113649007L, MethodHandles.lookup().lookupClass()).a(196192259134081L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final long j;

   public vu(
      float var1,
      float var2,
      float var3,
      float var4,
      @NotNull String var5,
      @NotNull Function0 var6,
      int var7,
      long var8,
      @NotNull Color var10,
      @NotNull Color var11,
      float var12,
      float var13
   ) {
      var8 = b ^ var8;
      long ix = var8 ^ 70859584748682L;
      Intrinsics.checkNotNullParameter(var5, a<"n">(26709, 6924439923336171510L ^ var8));
      Intrinsics.checkNotNullParameter(var6, a<"n">(8524, 7265289787849180910L ^ var8));
      Intrinsics.checkNotNullParameter(var10, a<"n">(24433, 2862283331252484311L ^ var8));
      Intrinsics.checkNotNullParameter(var11, a<"n">(29050, 6375754783129982683L ^ var8));
      super();
      this.X = var1;
      xm.a<"m">(5862780979512429759L, var8);
      this.m = var2;
      this.a = var3;
      this.z = var4;

      try {
         this.f = var5;
         this.V = var6;
         this.P = var7;
         this.H = var10;
         this.n = var11;
         this.F = var12;
         this.k = var13;
         this.D = new ch(ix, yr.OUT_QUINT, j);
         if (xm.a<"m">(5879864196730054530L, var8) == 0) {
            xm.a<"m">(new Module[2], 5810916560300886724L, var8);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5870376918887433219L, var8);
      }
   }

   public final float a() {
      return this.X;
   }

   public final void p(float var1) {
      this.X = var1;
   }

   public final float c() {
      return this.m;
   }

   public final void w(float var1) {
      this.m = var1;
   }

   public final float j() {
      return this.a;
   }

   public final void n(float var1) {
      this.a = var1;
   }

   public final float n() {
      return this.z;
   }

   public final void R(float var1) {
      this.z = var1;
   }

   @NotNull
   public final Function0 M() {
      return this.V;
   }

   public final void C(@NotNull Function0 var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"n">(31909, 2452065721386640191L ^ var2));
      this.V = var1;
   }

   public final int S() {
      return this.P;
   }

   @NotNull
   public final Color Q() {
      return this.H;
   }

   @NotNull
   public final Color r() {
      return this.n;
   }

   public final float P() {
      return this.k;
   }

   public final void P(float param1, long param2, float param4, float param5, float param6, @NotNull GuiGraphicsExtractor param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vu.txt]
   }

   public final void k(float param1, float param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vu.txt]
   }

   private final boolean s(float param1, long param2, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vu.txt]
   }

   public static void q(Module[] var0) {
      l = var0;
   }

   public static Module[] L() {
      return l;
   }

   static {
      long j2 = b ^ 91279487168019L;
      xm.a<"m">(null, 1081079394059228512L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int l1 = 0;
      String s1 = "\u00e9\u0014p\u00f1gP\u00ca\u00ffGR!\u00caES<L 0\u001e\r\u00f5\u00f8s'\u00f3\u00b44\u009f\u00ac\u00b7\u00ff\u00031\u001e%\u00fa/\u00c5\u009d\u00d0\u00e3h\u00a4\u00ffd\u00dcW\u00d1\u00a5\u0010\u009a\u00a0N\u0081\u00efiO\u001b\u00fc?\u00b7\u000fw27\u00e8\u0010\u00bf\u00c3\u00a6\u00a0\u000b\u0084\u00ac/lW\t\u00cd\u00a0\u00c5\u00f3\"\u0010\u00f9\u00e5\u0006\u00064\u00e2i\u00b2s\u00abvPG@g\u00e1\u0010\u0007\u001d\u00bb\u008b^V\u00a6\u008f5\u00d9\u00a9\u00ed\u00f1\u00acu\u00f4 B\u00ee\u00b4F\u0097H X~A\u00e9k\u0002\u00eej\u00baoB\u0017\u0010\u00c6\u00cfG)\u0085OG(\u00f9hw\u00cd";
      int i2 = "\u00e9\u0014p\u00f1gP\u00ca\u00ffGR!\u00caES<L 0\u001e\r\u00f5\u00f8s'\u00f3\u00b44\u009f\u00ac\u00b7\u00ff\u00031\u001e%\u00fa/\u00c5\u009d\u00d0\u00e3h\u00a4\u00ffd\u00dcW\u00d1\u00a5\u0010\u009a\u00a0N\u0081\u00efiO\u001b\u00fc?\u00b7\u000fw27\u00e8\u0010\u00bf\u00c3\u00a6\u00a0\u000b\u0084\u00ac/lW\t\u00cd\u00a0\u00c5\u00f3\"\u0010\u00f9\u00e5\u0006\u00064\u00e2i\u00b2s\u00abvPG@g\u00e1\u0010\u0007\u001d\u00bb\u008b^V\u00a6\u008f5\u00d9\u00a9\u00ed\u00f1\u00acu\u00f4 B\u00ee\u00b4F\u0097H X~A\u00e9k\u0002\u00eej\u00baoB\u0017\u0010\u00c6\u00cfG)\u0085OG(\u00f9hw\u00cd"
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
                     c = astring;
                     d = new String[9];
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(j2 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int lx = 0;
                     String s = "\u0095IG\u00de\u00ebn+\u00c0\u0080F\u0096(BJ\u007f\u0006h\u0016\u00af\u00d2,\u0016/\u00c4x\u009e\u00f2$B\u00146\u00e2";
                     int i1 = "\u0095IG\u00de\u00ebn+\u00c0\u0080F\u0096(BJ\u007f\u0006h\u0016\u00af\u00d2,\u0016/\u00c4x\u009e\u00f2$B\u00146\u00e2".length();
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
                                    g = along;
                                    h = new Integer[6];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = -6660362088405710819L;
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
                                    j = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00f9\u00a5\u00cb`G\u0014w\u00fflW,3j\u00be\n\u000e";
                                 i1 = "\u00f9\u00a5\u00cb`G\u0014w\u00fflW,3j\u00be\n\u000e".length();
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

                  s1 = "\u007fXZop\"+\u00e6\u00f3v!\u0097\u00d8\u00e6\u00c3<\u0010\u0007pr@\u00cf\u00d6\u00d7\u0083-|\u00ea7qG\u00de~";
                  i2 = "\u007fXZop\"+\u00e6\u00f3v!\u0097\u00d8\u00e6\u00c3<\u0010\u0007pr@\u00cf\u00d6\u00d7\u0083-|\u00ea7qG\u00de~".length();
                  c0 = 16;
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

   private static String a(byte[] var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30705;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vu", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/vu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3824;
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
         long jx = g[ix];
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
            throw new RuntimeException("su/catlean/vu", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = kx;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/vu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
