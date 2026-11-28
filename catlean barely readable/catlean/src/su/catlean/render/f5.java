package su.catlean.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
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
import org.joml.Matrix3x2fStack;
import su.catlean.model.ch;
import su.catlean.model.yg;

public final class f5 {
   @NotNull
   private String l;
   @NotNull
   private final ng b;
   private float T;
   private float q;
   @NotNull
   private Color y;
   private boolean B;
   private boolean C;
   private boolean I;
   private boolean S;
   private float M;
   private float p;
   @NotNull
   private final ch n;
   @NotNull
   private final ch W;
   @NotNull
   private final ch s;
   @NotNull
   private final ArrayList d;
   private static final long a = xf.a(-9092454853461826731L, -907329586407766265L, MethodHandles.lookup().lookupClass()).a(243017053674579L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final long[] j;
   private static final Long[] k;
   private static final Map m;

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   public f5(@NotNull String var1, @NotNull ng var2, long var3, float var5, float var6, @NotNull Color var7) {
      var3 = a ^ var3;
      int ix = (int)((var3 ^ 121567623140987L) >>> 48);
      long jx = (var3 ^ 121567623140987L) << 16 >>> 16;
      long kx = var3 ^ 117438880779870L;
      long lx = var3 ^ 67556068015094L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(29570, 7825927685219807005L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"i">(17555, 3429809382943447056L ^ var3));
      String[] astring1 = xm.a<"m">(6264566838064881144L, var3);
      Intrinsics.checkNotNullParameter(var7, a<"i">(3817, 265145951506207340L ^ var3));
      super();
      this.l = var1;
      this.b = var2;
      this.T = var5;
      this.q = var6;
      String[] astring = astring1;
      this.y = var7;
      this.M = 116.0F;
      this.p = 14.0F;
      this.n = new ch(lx, yr.OUT_QUINT, c<"x">(11542, 2479782773373019362L ^ var3));
      this.W = new ch(lx, yr.OUT_QUINT, c<"x">(1737, 1433319178741288764L ^ var3));
      this.s = new ch(lx, yr.OUT_QUINT, c<"x">(1737, 1433319178741288764L ^ var3));
      this.d = new ArrayList();
      byte b0 = 4;
      int i1 = 0;

      label38:
      while (i1 < b0) {
         int j1 = i1;
         boolean flag = false;

         try {
            this.d.add(new n6(new yg(this, (short)ix, jx), this.T, this.q, j1, kx));
            i1++;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 6324287134418956449L, var3);
         }

         do {
            try {
               astring1 = astring;
               if (var3 >= 0L) {
                  if (astring == null) {
                     return;
                  }

                  astring1 = astring;
               }

               if (astring1 != null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 6324287134418956449L, var3);
            }
         } while (var3 <= 0L);

         return;
      }
   }

   @NotNull
   public final String y() {
      return this.l;
   }

   public final void k(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"i">(6572, 7173882794939224095L ^ var1));
      this.l = var3;
   }

   @NotNull
   public final ng B() {
      return this.b;
   }

   public final float j() {
      return this.T;
   }

   public final void v(float var1) {
      this.T = var1;
   }

   public final float H() {
      return this.q;
   }

   public final void a(float var1) {
      this.q = var1;
   }

   @NotNull
   public final Color N() {
      return this.y;
   }

   public final void Z(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"i">(7669, 1804305345131095869L ^ var1));
      this.y = var3;
   }

   public final float r() {
      return this.M;
   }

   public final void W(float var1) {
      this.M = var1;
   }

   public final float R() {
      return this.p;
   }

   public final void r(float var1) {
      this.p = var1;
   }

   public final void D(int param1, @NotNull GuiGraphicsExtractor param2, int param3, short param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   private final void z(Matrix3x2fStack var1, int var2, int var3, int var4, short var5, char var6) {
      long ix = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long jx = ix ^ 71539262069949L;
      long kx = (ix ^ 2570785845880L) >>> 8;
      int lx = (int)((ix ^ 2570785845880L) << 56 >>> 56);
      float fx = this.T + this.M - 48.0F + 2.0F;
      String[] astring1 = xm.a<"m">(5064643278358940993L, ix);
      float f1 = this.q + 10.0F + 2.0F;
      String[] astring = astring1;
      float[] afloat = new float[3];

      label20: {
         try {
            Color.RGBtoHSB(this.y.getRed(), this.y.getGreen(), this.y.getBlue(), afloat);
            float f4 = fx - 4.0F + b<"d">(17626, 4672863736272396321L ^ ix) * afloat[1];
            float f5 = f1 - 4.0F + b<"d">(32122, 8926460168727370112L ^ ix) * (1.0F - afloat[2]);
            Color color = this.y;
            Color color1 = Color.BLACK;
            Intrinsics.checkNotNullExpressionValue(Color.BLACK, a<"i">(7688, 5143197075275354677L ^ ix));
            q0.O(var1, f4, f5, 7.0F, 7.0F, 2.5F, 1.5F, 1.0F, kx, 1.0F, color, color1, 0.0F, 0.0F, 0.0F, (byte)lx, b<"d">(6727, 3547784875842436788L ^ ix), null);
            i1 = this.C;
            if (astring == null) {
               break label20;
            }

            if (!this.C) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 5151394251702427672L, ix);
         }

         i1 = var2;
      }

      float f2 = Math.clamp((i1 - fx) / 40.0F, 0.0F, 1.0F);
      float f3 = Math.clamp(1.0F - (var3 - f1) / 40.0F, 0.0F, 1.0F);
      this.y = sf.q.x(jx, new Color(Color.HSBtoRGB(afloat[0], f2, f3)), this.y.getAlpha() / 255.0F);
   }

   private final void o(Matrix3x2fStack param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   private final void Y(Matrix3x2fStack var1, long var2, int var4) {
      var2 = a ^ var2;
      long ix = var2 ^ 71599894943818L;
      long jx = (var2 ^ 2579677755023L) >>> 8;
      int kx = (int)((var2 ^ 2579677755023L) << 56 >>> 56);
      String[] astring1 = xm.a<"m">(197659429983209910L, var2);
      float fx = this.T;
      String[] astring = astring1;
      float[] afloat = new float[3];

      label20: {
         try {
            Color.RGBtoHSB(this.y.getRed(), this.y.getGreen(), this.y.getBlue(), afloat);
            q0.O(
               var1,
               fx - 3.5F + b<"d">(30220, 5930967138946799115L ^ var2) * afloat[0],
               this.q + 52.0F,
               7.0F,
               7.0F,
               2.5F,
               1.0F,
               1.0F,
               jx,
               1.0F,
               new Color(Color.HSBtoRGB(afloat[0], 1.0F, 1.0F)),
               new Color(Color.HSBtoRGB(afloat[0], 1.0F, 1.0F)),
               0.0F,
               0.0F,
               0.0F,
               (byte)kx,
               b<"d">(6727, 3547784832590756419L ^ var2),
               null
            );
            lx = this.S;
            if (astring == null) {
               break label20;
            }

            if (!this.S) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 255137040980911343L, var2);
         }

         lx = var4;
      }

      float f1 = Math.clamp((lx - fx) / 107.0F, 0.0F, 1.0F);
      this.y = sf.q.x(ix, new Color(Color.HSBtoRGB(f1, afloat[1], afloat[2])), this.y.getAlpha() / 255.0F);
   }

   public final void U(double param1, int param3, double param4, int param6, long param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   public final void C() {
      this.C = false;
      this.S = false;
      this.I = false;
   }

   public final void T(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   public final void B(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   public final void h(double param1, char param3, int param4, short param5, double param6, double param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   private final void Y(ng param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f5.txt]
   }

   static {
      long i2 = a ^ 136899838950911L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j2 = 1; j2 < 8; j2++) {
         abyte5[j2] = (byte)(i2 << j2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[26];
      int k2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/f5/1.txt>";
      int l2 = 2296 /* encrypted table #0, raw/blobs/f5/0.txt */;
      char c0 = 16;
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[k2++] = s4;
                  if ((i3 += c0) >= l2) {
                     c = astring;
                     e = new String[26];
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(i2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[10];
                     int j1 = 0;
                     String s1 = "h\b\u00f0\u00f7\u00b8M\u00054\u0004A@-b\u00b5\u0084\u00d6\u00196\u00b98\u00c0fw\u00a8\u00b3\u0082\u008d\u00a9\u00b7Zy\u00a89\u0001\u00b5\u00dd\u00f6\u0093\u00a8D\u0087:\u00ed\u00fe\u00a0l{a\u0090dRo3\u00a6`i\u001e\u00c6\u00f6\u00dfY\u008b\u00d8\f";
                     int k1 = "h\b\u00f0\u00f7\u00b8M\u00054\u0004A@-b\u00b5\u0084\u00d6\u00196\u00b98\u00c0fw\u00a8\u00b3\u0082\u008d\u00a9\u00b7Zy\u00a89\u0001\u00b5\u00dd\u00f6\u0093\u00a8D\u0087:\u00ed\u00fe\u00a0l{a\u0090dRo3\u00a6`i\u001e\u00c6\u00f6\u00dfY\u008b\u00d8\f"
                        .length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        i4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k3;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long l3 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i4] = l3;
                                 if (b1 >= k1) {
                                    g = along1;
                                    h = new Integer[10];
                                    m = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(i2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String sx = "k\u0081{\u00ccf\u00fa\u00ee\u0093\u0015\u00ae\u00c6\u008c\u00b4\u0092\u00d3\u00c5";
                                    int kx = "k\u0081{\u00ccf\u00fa\u00ee\u0093\u0015\u00ae\u00c6\u008c\u00b4\u0092\u00d3\u00c5".length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(j3, b0).getBytes("ISO-8859-1");
                                       j3 = jx++;
                                       long lx = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte[] abyte1 = cipher.doFinal(
                                          new byte[]{
                                             (byte)(lx >>> 56),
                                             (byte)(lx >>> 48),
                                             (byte)(lx >>> 40),
                                             (byte)(lx >>> 32),
                                             (byte)(lx >>> 24),
                                             (byte)(lx >>> 16),
                                             (byte)(lx >>> 8),
                                             (byte)lx
                                          }
                                       );
                                       l3 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j3] = l3;
                                    } while (b0 < kx);

                                    j = along;
                                    k = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u001ar\u00d7\u00ef\u00b3e\u00c09\u00e9\u0093\u00cf\u008f\u00f29\u00d0;";
                                 k1 = "\u001ar\u00d7\u00ef\u00b3e\u00c09\u00e9\u0093\u00cf\u008f\u00f29\u00d0;".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[k2++] = s4;
                  if ((i3 += c0) < l2) {
                     c0 = s2.charAt(i3);
                     continue label72;
                  }

                  s2 = "\u00d5B\t8'\u0084ua\u00b1\u0086\u00b5\u00fd\u007f\u0006\u009b{\u0010\u001d\u00bd\u009c\u00b6\u00e3.\u008c\u00a4\u00966\u00d2}\u00a4\u008c0\u000f";
                  l2 = "\u00d5B\t8'\u0084ua\u00b1\u0086\u00b5\u00fd\u007f\u0006\u009b{\u0010\u001d\u00bd\u009c\u00b6\u00e3.\u008c\u00a4\u00966\u00d2}\u00a4\u008c0\u000f"
                     .length();
                  c0 = 16;
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            i4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19369;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/f5", exception);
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
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = a(ix, jx);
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
         throw new RuntimeException("su/catlean/f5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9060;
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
            throw new RuntimeException("su/catlean/f5", exception);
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
         throw new RuntimeException("su/catlean/f5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24283;
      if (k[ix] == null) {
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
         long jx = j[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])m.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/f5", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         k[ix] = kx;
      }

      return k[ix];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long kx = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, kx);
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
         throw new RuntimeException("su/catlean/f5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
