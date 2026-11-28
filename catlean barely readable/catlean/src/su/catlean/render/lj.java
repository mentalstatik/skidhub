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
import java.util.Iterator;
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
import su.catlean.gui.widget.SettingRowWidget;
import su.catlean.model.ch;

public final class lj extends SettingRowWidget {
   @NotNull
   private final Setting S;
   private boolean f;
   private boolean L;
   private boolean u;
   private boolean g;
   @NotNull
   private final ch K;
   @NotNull
   private final ch x;
   @NotNull
   private final ch X;
   @NotNull
   private final ArrayList d;
   private static final long b = xf.a(-6448275464653679398L, 8796984848115856505L, MethodHandles.lookup().lookupClass()).a(81848786813487L);
   private static final String[] c;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static final long[] o;
   private static final Long[] q;
   private static final Map r;

   public lj(long var1, @NotNull Setting var3) {
      var1 = b ^ var1;
      long ix = var1 ^ 102816903063657L;
      long jx = var1 ^ 114843032045903L;
      long kx = var1 ^ 100784290256360L;
      Intrinsics.checkNotNullParameter(var3, a<"t">(21098, 2225626091510170528L ^ var1));
      super(var3, ix);
      this.S = var3;
      this.K = new ch(kx, yr.OUT_QUINT, c<"e">(24342, 5841647565467746642L ^ var1));
      this.x = new ch(kx, yr.OUT_QUINT, c<"e">(14819, 9088128735068022694L ^ var1));
      this.X = new ch(kx, yr.OUT_QUINT, c<"e">(14819, 9088128735068022694L ^ var1));
      this.d = new ArrayList();
      byte b0 = 4;

      for (int lx = 0; lx < b0; lx++) {
         boolean flag = false;
         this.d.add(new hz(this.K(), this.Y(), this.d(), jx, lx));
         if (var1 > 0L && var1 > 0L) {
            continue;
         }
         break;
      }
   }

   @NotNull
   @Override
   public Setting K() {
      return this.S;
   }

   @Override
   public void S(@NotNull GuiGraphicsExtractor param1, long param2, int param4, int param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lj.txt]
   }

   private final void k(long var1, Matrix3x2fStack var3, int var4, int var5) {
      var1 = b ^ var1;
      long ix = var1 ^ 6494825476568L;
      long jx = (var1 ^ 77714065760029L) >>> 8;
      int kx = (int)((var1 ^ 77714065760029L) << 56 >>> 56);
      float fx = this.Y() + this.E() - 48.0F + 2.0F;
      int[] aint1 = xm.a<"m">(3141606819469283884L, var1);
      float f1 = this.d() + 10.0F + 2.0F;
      float[] afloat = new float[3];
      Color.RGBtoHSB(((Color)this.K().v()).getRed(), ((Color)this.K().v()).getGreen(), ((Color)this.K().v()).getBlue(), afloat);
      int[] aint = aint1;

      label20: {
         try {
            float f4 = fx - 4.0F + b<"z">(28101, 8965763366811539084L ^ var1) * afloat[1];
            float f5 = f1 - 4.0F + b<"z">(12341, 2632717815024667515L ^ var1) * (1.0F - afloat[2]);
            Color color = (Color)this.K().v();
            Color color1 = Color.BLACK;
            Intrinsics.checkNotNullExpressionValue(Color.BLACK, a<"t">(22023, 7133748163077673994L ^ var1));
            q0.O(
               var3, f4, f5, 7.0F, 7.0F, 2.5F, 1.5F, 1.0F, jx, 1.0F, color, color1, 0.0F, 0.0F, 0.0F, (byte)kx, b<"z">(7179, 585398132949149510L ^ var1), null
            );
            lx = this.L;
            if (aint == null) {
               break label20;
            }

            if (!this.L) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3029384003746906810L, var1);
         }

         lx = var4;
      }

      float f2 = Math.clamp((lx - fx) / 40.0F, 0.0F, 1.0F);
      float f3 = Math.clamp(1.0F - (var5 - f1) / 40.0F, 0.0F, 1.0F);
      this.K().f(sf.q.x(ix, new Color(Color.HSBtoRGB(afloat[0], f2, f3)), ((Color)this.K().v()).getAlpha() / 255.0F));
   }

   private final void f(Matrix3x2fStack var1, long var2, int var4) {
      var2 = b ^ var2;
      long ix = var2 ^ 17064823383657L;
      long jx = (var2 ^ 84401211246764L) >>> 8;
      int kx = (int)((var2 ^ 84401211246764L) << 56 >>> 56);
      float fx = this.d() + 11.0F;
      q0.O(
         var1,
         this.Y() + 58.0F,
         fx - 4.0F + b<"z">(26976, 4232468241206019475L ^ var2) * (1.0F - ((Color)this.K().v()).getAlpha() / 255.0F),
         7.0F,
         7.0F,
         2.5F,
         1.0F,
         1.0F,
         jx,
         1.0F,
         (Color)this.K().v(),
         sf.q.x(ix, (Color)this.K().v(), 1.0F),
         0.0F,
         0.0F,
         0.0F,
         (byte)kx,
         b<"z">(14176, 7532571928685566875L ^ var2),
         null
      );
      if (this.u) {
         float f1 = Math.clamp(1.0F - (var4 - fx) / 39.0F, 0.0F, 1.0F);
         this.K().f(sf.q.x(ix, (Color)this.K().v(), f1));
      }
   }

   private final void s(Matrix3x2fStack var1, long var2, int var4) {
      var2 = b ^ var2;
      long ix = var2 ^ 5879691777835L;
      long jx = (var2 ^ 77098932500974L) >>> 8;
      int kx = (int)((var2 ^ 77098932500974L) << 56 >>> 56);
      float fx = this.Y();
      int[] aint1 = xm.a<"m">(5578335346184828127L, var2);
      float[] afloat = new float[3];
      Color.RGBtoHSB(((Color)this.K().v()).getRed(), ((Color)this.K().v()).getGreen(), ((Color)this.K().v()).getBlue(), afloat);
      int[] aint = aint1;

      label20: {
         try {
            q0.O(
               var1,
               fx - 3.5F + b<"z">(15860, 2441125693896237128L ^ var2) * afloat[0],
               this.d() + 52.0F,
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
               b<"z">(7179, 585397792725205429L ^ var2),
               null
            );
            lx = this.g;
            if (aint == null) {
               break label20;
            }

            if (!this.g) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 5546613965748347977L, var2);
         }

         lx = var4;
      }

      float f1 = Math.clamp((lx - fx) / 107.0F, 0.0F, 1.0F);
      this.K().f(sf.q.x(ix, new Color(Color.HSBtoRGB(f1, afloat[1], afloat[2])), ((Color)this.K().v()).getAlpha() / 255.0F));
   }

   @Override
   public void v(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lj.txt]
   }

   @Override
   public void O(double var1, double var3, int var5) {
      this.L = false;
      this.g = false;
      this.u = false;
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/lj.txt]
   @Override
   public void z(int var1, long var2) {
      long ix = var2 ^ 106314941726396L;
      Iterable iterable = this.d;
      boolean flag = false;
      int[] aint1 = xm.a<"m">(6074824538200747515L, var2);
      Iterator iterator = iterable.iterator();
      int[] aint = aint1;

      label38:
      while (iterator.hasNext()) {
         Object object = iterator.next();
         hz hz = (hz)object;
         boolean flag1 = false;

         try {
            hz.k(ix, var1);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 6187293644705545581L, var2);
         }

         do {
            try {
               aint1 = aint;
               if (var2 >= 0L) {
                  if (aint == null) {
                     return;
                  }

                  aint1 = aint;
               }

               if (aint1 != null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 6187293644705545581L, var2);
            }
         } while (var2 < 0L);

         return;
      }
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/lj.txt]
   @Override
   public void D(char var1, long var2) {
      long lx = var2 ^ 80914847495775L;
      int ix = (int)((var2 ^ 80914847495775L) >>> 32);
      int jx = (int)((var2 ^ 80914847495775L) << 32 >>> 48);
      int kx = (int)(lx << 48 >>> 48);
      int[] aint1 = xm.a<"m">(8066898044305610310L, var2);
      Iterable iterable = this.d;
      boolean flag = false;
      int[] aint = aint1;

      label38:
      for (Object object : iterable) {
         hz hz = (hz)object;
         boolean flag1 = false;

         try {
            hz.K(ix, var1, jx, kx);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 7953589443143501520L, var2);
         }

         do {
            try {
               aint1 = aint;
               if (var2 >= 0L) {
                  if (aint == null) {
                     return;
                  }

                  aint1 = aint;
               }

               if (aint1 != null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 7953589443143501520L, var2);
            }
         } while (var2 < 0L);

         return;
      }
   }

   @Override
   public boolean S(double param1, long param3, double param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lj.txt]
   }

   @Override
   public void o() {
      this.L = false;
      this.g = false;
      this.u = false;
   }

   static {
      long i2 = b ^ 63939701879106L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j2 = 1; j2 < 8; j2++) {
         abyte5[j2] = (byte)(i2 << j2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int k2 = 0;
      String s2 = "0\u00a5XN\u00ba\u00e9\u0086}7k{S\u00dd\u00e8Y\u0003\u0010\u001a\u00e9+T\u0090\u0004p\u007f\u00b0\u0018\u00f04\u000b\u00fc]\u00ea\u0010\u00c4\"p\u00e5!\u00d3?F\u00ea\u0090\u0001\u00ff\u0099\u00be+\u00cb\u0018g\u00ea\u00b87P\u0007C\"\u00a8\u00act@\f\u00bc\u0080\u001dR\u00ec\u00a3\u00a8Lry\u00a7\u0018\u0097\u00ecbe\u00f4\u00a8\u00c4\u00bfJ\u0096IJ\u00dc\u00b8\u00fen\u00b9Ic \r@\u0019%\u0010\u00bbZ\u007fcV];\\\u00a8j\u00c4\u009b\u009cq+\u00f2\u0018ds\u0080s\u0003f\u009d\u00ab8\u00a6\u00ea\u0017P\u00a3_J\u00a5MW96f#\u00c6";
      int l2 = "0\u00a5XN\u00ba\u00e9\u0086}7k{S\u00dd\u00e8Y\u0003\u0010\u001a\u00e9+T\u0090\u0004p\u007f\u00b0\u0018\u00f04\u000b\u00fc]\u00ea\u0010\u00c4\"p\u00e5!\u00d3?F\u00ea\u0090\u0001\u00ff\u0099\u00be+\u00cb\u0018g\u00ea\u00b87P\u0007C\"\u00a8\u00act@\f\u00bc\u0080\u001dR\u00ec\u00a3\u00a8Lry\u00a7\u0018\u0097\u00ecbe\u00f4\u00a8\u00c4\u00bfJ\u0096IJ\u00dc\u00b8\u00fen\u00b9Ic \r@\u0019%\u0010\u00bbZ\u007fcV];\\\u00a8j\u00c4\u009b\u009cq+\u00f2\u0018ds\u0080s\u0003f\u009d\u00ab8\u00a6\u00ea\u0017P\u00a3_J\u00a5MW96f#\u00c6"
         .length();
      char c0 = 16;
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[k2++] = s4;
                  if ((i3 += c0) >= l2) {
                     c = astring;
                     i = new String[9];
                     m = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(i2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[11];
                     int j1 = 0;
                     String s1 = "b\u00be\u00a5u\u0087\u00a3*#\u00d8D\u00df\u00abi\u00c8\u0083/\u00f2V\u00e2\u0015\u0091\u008b\u00ab\u0006\u00d8\u00efd\u00a0\u00f24\u00d0\u00eb\u00a0\u00d3v\u00e2\u00f9\u00ce\u008f\u008e%\u00a5\u00c1(3_\u00cc]\u00ed\u0085\u00ea\u0083\u00b5X^\u0099\u0095Nr\u00bc\u000b\u00b7\u0007\u00a9\u00b0\u00fd\u00d1\u00ab1y\u008a\u0005";
                     int k1 = "b\u00be\u00a5u\u0087\u00a3*#\u00d8D\u00df\u00abi\u00c8\u0083/\u00f2V\u00e2\u0015\u0091\u008b\u00ab\u0006\u00d8\u00efd\u00a0\u00f24\u00d0\u00eb\u00a0\u00d3v\u00e2\u00f9\u00ce\u008f\u008e%\u00a5\u00c1(3_\u00cc]\u00ed\u0085\u00ea\u0083\u00b5X^\u0099\u0095Nr\u00bc\u000b\u00b7\u0007\u00a9\u00b0\u00fd\u00d1\u00ab1y\u008a\u0005"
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
                                    k = along1;
                                    l = new Integer[11];
                                    r = new HashMap(13);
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
                                    String s = "\u00c4\u00ddyb\u00f7\u0090iE\u00be\u0093e`\u0091\u009d^\u00a3";
                                    int kx = "\u00c4\u00ddyb\u00f7\u0090iE\u00be\u0093e`\u0091\u009d^\u00a3".length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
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

                                    o = along;
                                    q = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u00f0\u00dcp\u00c5\u00b0\n\u008cYb\r\u0013\u00aa\u009fN@\u0084";
                                 k1 = "\u00f0\u00dcp\u00c5\u00b0\n\u008cYb\r\u0013\u00aa\u009fN@\u0084".length();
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

                  s2 = ".\u00b9\"R\u00e1\f\u00f41\u00f2\u009f\u0095\u00d7\u00b00<J`\f\u00cb\u00ce\u00a2s\u00ac\u0097\u00a8S\u00967O\u0016\u00c3\u00b8\u0010\u001b/\u0096\u00d1\u009f\u00f8LQ\u00d2!?\u001a\u0018\u00b17\u00c6";
                  l2 = ".\u00b9\"R\u00e1\f\u00f41\u00f2\u009f\u0095\u00d7\u00b00<J`\f\u00cb\u00ce\u00a2s\u00ac\u0097\u00a8S\u00967O\u0016\u00c3\u00b8\u0010\u001b/\u0096\u00d1\u009f\u00f8LQ\u00d2!?\u001a\u0018\u00b17\u00c6"
                     .length();
                  c0 = ' ';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26874;
      if (i[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lj", exception);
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
         i[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/lj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20920;
      if (l[ix] == null) {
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
         long jx = k[ix];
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
            throw new RuntimeException("su/catlean/lj", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         l[ix] = kx;
      }

      return l[ix];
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
         throw new RuntimeException("su/catlean/lj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26485;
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
         long jx = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/lj", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         q[ix] = kx;
      }

      return q[ix];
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
         throw new RuntimeException("su/catlean/lj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
