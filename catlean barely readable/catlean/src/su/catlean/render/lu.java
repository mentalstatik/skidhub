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
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.gui.widget.SettingRowWidget;
import su.catlean.model.ch;

public abstract class lu extends SettingRowWidget {
   @NotNull
   private final Setting T;
   @NotNull
   private final ch g;
   private boolean k;
   private float s;
   private boolean F;
   @NotNull
   private String N;
   private static int[] X;
   private static final long c = xf.a(-676628637858112684L, 2501615275105859655L, MethodHandles.lookup().lookupClass()).a(126170800509793L);
   private static final String[] d;
   private static final String[] f;
   private static final Map i = new HashMap(13);
   private static final long[] o;
   private static final Integer[] q;
   private static final Map r;
   private static final long t;

   public lu(@NotNull Setting var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 46456683996025L;
      long j = var2 ^ 48841513475832L;
      Intrinsics.checkNotNullParameter(var1, a<"k">(19727, 5604649748154982550L ^ var2));
      super(var1, ix);
      this.T = var1;
      this.p(24.0F);
      this.g = new ch(j, yr.OUT_QUINT, t);
      this.N = "-";
   }

   @NotNull
   @Override
   public Setting K() {
      return this.T;
   }

   public final boolean Q() {
      return this.k;
   }

   public final void O(boolean var1) {
      this.k = var1;
   }

   public final float X() {
      return this.s;
   }

   public final void x(float var1) {
      this.s = var1;
   }

   @Override
   public void S(@NotNull GuiGraphicsExtractor param1, long param2, int param4, int param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   private final boolean T(int param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   private final boolean B(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   private final void d(long var1, GuiGraphicsExtractor var3) {
      var1 = c ^ var1;
      long j1 = var1 ^ 129641659810518L;
      int ix = (int)((var1 ^ 129641659810518L) >>> 48);
      int j = (int)((var1 ^ 129641659810518L) << 16 >>> 32);
      int kx = (int)(j1 << 48 >>> 48);
      long l = (var1 ^ 6404779636984L) >>> 8;
      int i1 = (int)((var1 ^ 6404779636984L) << 56 >>> 56);
      Matrix3x2fStack matrix3x2fstack = var3.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, a<"k">(2695, 8628216456569313320L ^ var1));
      q0.O(
         matrix3x2fstack,
         this.Y(),
         this.d() + 15.0F,
         this.E() - 7.0F,
         4.0F,
         2.0F,
         2.0F,
         0.0F,
         l,
         1.0F,
         zo.p.e(),
         zo.p.l(),
         0.0F,
         0.0F,
         0.0F,
         (byte)i1,
         c<"h">(9605, 5890741845392653571L ^ var1),
         null
      );
      float fx = this.Y();
      float f2 = this.d() + 15.0F;
      float f4 = (this.E() - 7.0F) * this.s;
      Color color = zo.p.r();
      Color color1 = zo.p.r();
      Color color2 = zo.p.r();
      Color color3 = zo.p.r();
      Matrix3x2fStack matrix3x2fstack1 = var3.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack1, a<"k">(13077, 697300561485488569L ^ var1));
      li.M(fx, f2, f4, 4.0F, 2.0F, color, color1, color2, color3, matrix3x2fstack1, (char)ix, 1.0F, j, kx, zo.p.l());
      float f1 = this.Y() - 2 + (this.E() - 11.0F) * this.s;
      float f3 = this.d() + 15.0F - 1.5F;
      color = zo.p.r();
      color1 = zo.p.r();
      color2 = zo.p.r();
      color3 = zo.p.r();
      matrix3x2fstack1 = var3.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack1, a<"k">(13077, 697300561485488569L ^ var1));
      li.M(f1, f3, 7.0F, 7.0F, 2.5F, color, color1, color2, color3, matrix3x2fstack1, (char)ix, 1.0F + this.g.v(), j, kx, zo.p.l());
   }

   private final void V(int param1, int param2, GuiGraphicsExtractor param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   public abstract void J(long var1, int var3);

   public abstract float O(long var1);

   @Override
   public void v(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   @Override
   public void O(double var1, double var3, int var5) {
      this.k = false;
   }

   @Override
   public void z(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   @Override
   public void D(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   @Override
   public boolean S(double param1, long param3, double param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lu.txt]
   }

   @NotNull
   public final IntRange j(long var1) {
      var1 = c ^ var1;
      Setting hs = this.K();
      Intrinsics.checkNotNull(hs, a<"k">(29779, 8610592822888744106L ^ var1));
      return ((IntSetting)hs).k();
   }

   @NotNull
   public final ClosedFloatingPointRange A(long var1) {
      var1 = c ^ var1;
      Setting hs = this.K();
      Intrinsics.checkNotNull(hs, a<"k">(26542, 1834325931012446278L ^ var1));
      return ((FloatSetting)hs).r();
   }

   @NotNull
   public abstract Number N(long var1, @NotNull String var3);

   @NotNull
   public abstract Number D(long var1, @NotNull Number var3, int var4);

   private final float w(float var1, long var2, float var4, float var5) {
      var2 = c ^ var2;

      float f1;
      label17: {
         try {
            if (zi.N.a() > 5) {
               f1 = 1.0F / zi.N.a();
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3166353663834941687L, var2);
         }

         f1 = 0.016F;
      }

      float fx = Math.clamp(f1 * var5, 0.0F, 1.0F);
      return (1.0F - fx) * var1 + fx * var4;
   }

   @Override
   public void o() {
      this.k = false;
      this.F = false;
   }

   public static void i(int[] var0) {
      X = var0;
   }

   public static int[] C() {
      return X;
   }

   static {
      long j2 = c ^ 11677746985500L;
      int[] aint = new int[4];
      xm.a<"m">(aint, -8273142728879724091L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l1 = 0;
      String s1 = "\u000fe\\C\u00dc\u00e2\u00e2\u00f9\u00e4\u009e0\u00efss\u0016\u00a6\u00182\n\u00da\u00b4Eb\u00a3\u0002\u00c2S\u00db\u00ec\u00f0F\u0086\u00f1\u0015\u00b4e\u000e\u00af6\u00eb\u00d7 \u00b0\u00fb\u00a98\u00d9(\u00bf\u0092i\r\u0089\u00d9(e\u00d9\u00d4\u00a7_B-41P\u00ee\u001c\u0004\u00c5\u0004\u00922\u00a1[\u0010}\u00b4\u00d4sFY\u00b1\u00fe.T\u00d0\u00b5\u008f]\u001a\u000f";
      int i2 = "\u000fe\\C\u00dc\u00e2\u00e2\u00f9\u00e4\u009e0\u00efss\u0016\u00a6\u00182\n\u00da\u00b4Eb\u00a3\u0002\u00c2S\u00db\u00ec\u00f0F\u0086\u00f1\u0015\u00b4e\u000e\u00af6\u00eb\u00d7 \u00b0\u00fb\u00a98\u00d9(\u00bf\u0092i\r\u0089\u00d9(e\u00d9\u00d4\u00a7_B-41P\u00ee\u001c\u0004\u00c5\u0004\u00922\u00a1[\u0010}\u00b4\u00d4sFY\u00b1\u00fe.T\u00d0\u00b5\u008f]\u001a\u000f"
         .length();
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
                     d = astring;
                     f = new String[6];
                     r = new HashMap(13);
                     Cipher cipher1;
                     Cipher cipher4 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(j2 << kx * 8 >>> 56);
                     }

                     cipher4.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int l = 0;
                     String sx = "<\u0087\u00a0=<\u00aaHu\u00ff\u00b2\u008f\u00fa\u0094>\u0096\u00e4\u0083\u00fc\u00fc`j\u008eH\u00f0\u00a0\u009f\u009d\u0080\u0012\u00edb\u00ab\u00e7\u001ev1mD\u00f8\u00df\u00fd\u00e2B\u0087}\u0000#a\u00cb\u000fc\u00fb\u00b6\u00a8\u00d2+La\u00bdi\u00f54`]";
                     int i1 = "<\u0087\u00a0=<\u00aaHu\u00ff\u00b2\u008f\u00fa\u0094>\u0096\u00e4\u0083\u00fc\u00fc`j\u008eH\u00f0\u00a0\u009f\u009d\u0080\u0012\u00edb\u00ab\u00e7\u001ev1mD\u00f8\u00df\u00fd\u00e2B\u0087}\u0000#a\u00cb\u000fc\u00fb\u00b6\u00a8\u00d2+La\u00bdi\u00f54`]"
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
                                    o = along;
                                    q = new Integer[10];
                                    Cipher cipher;
                                    Cipher cipher5 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher5.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = 4494474833161468949L;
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
                                    t = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 sx = "t\u00ef\u0019\u00a3\u0093\u00a5\ts\u00dcIf\u001e\u00e3\u00e7`\u00af";
                                 i1 = "t\u00ef\u0019\u00a3\u0093\u00a5\ts\u00dcIf\u001e\u00e3\u00e7`\u00af".length();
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

                  s1 = "<encrypted string table #1 — raw/blobs/lu/1.txt>";
                  i2 = 963 /* encrypted table #0, raw/blobs/lu/0.txt */;
                  c0 = 128;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8121;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lu", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String sx = a(ix, j);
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
         throw new RuntimeException("su/catlean/lu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5523;
      if (q[ix] == null) {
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
         long j = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])r.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lu", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         q[ix] = kx;
      }

      return q[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = c(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/lu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
