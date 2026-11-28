package su.catlean.render;

import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class el extends ed {
   @NotNull
   public static final el j;
   @Nullable
   private static MainTarget M;
   private static boolean h;
   private static long p;
   private static final long b = xf.a(1117804358964552604L, -2726771698087124960L, MethodHandles.lookup().lookupClass()).a(276957596680511L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] k;
   private static final Map l;
   private static final long m;

   private el(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long jx = ix ^ 44867887656798L;
      super(jx, b<"k">(27876, 9031663839681727732L ^ ix));
   }

   @Nullable
   public final MainTarget u() {
      return M;
   }

   public final void m(@Nullable MainTarget var1) {
      M = var1;
   }

   public final boolean K() {
      return h;
   }

   public final void U(boolean var1) {
      h = var1;
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/el.txt]
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor var1, long var2) {
      long ix = var2 ^ 131702612461164L;
      long jx = var2 ^ 77486025298389L;
      long j1 = var2 ^ 22029724948978L;
      int kx = (int)((var2 ^ 22029724948978L) >>> 48);
      int lx = (int)((var2 ^ 22029724948978L) << 16 >>> 48);
      int i1 = (int)(j1 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var1, b<"k">(3488, 2821460334447767339L ^ var2));
      this.C((char)kx, (char)lx, i1);
      this.A(ix, var1, this.a(jx));
   }

   private final void b(long param1, GuiGraphicsExtractor param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/el.txt]
   }

   private final void C(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ b;
      long jx = ix ^ 114451647340052L;
      long kx = (ix ^ 125982113495421L) >>> 16;
      int lx = (int)((ix ^ 125982113495421L) << 48 >>> 48);
      long i1 = ix ^ 44239402828871L;
      long j1 = ix ^ 76551329359005L;
      long k1 = ix ^ 96995654709559L;
      long l1 = ix ^ 111073615272627L;
      float fx = lz.B(jx).getWindow().getGuiScaledWidth();
      float f1 = lz.B(jx).getWindow().getGuiScaledHeight();
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, b<"k">(3814, 3386983291470937087L ^ ix));
      wg wg = new wg(vertexformat, 0, false, d<"q">(6532, 5207950537895094333L ^ ix), j1, null);
      wg wgx = wg.e(wg, kx, 0.0F, f1, 0.0F, 4, null, (short)lx).J(i1, 0.0F, 0.0F);
      Color color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"k">(17401, 3832523600889132778L ^ ix));
      wgx.q(color, l1);
      wgx = wg.e(wg, kx, fx, f1, 0.0F, 4, null, (short)lx).J(i1, 1.0F, 0.0F);
      color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"k">(27850, 7270281487689423320L ^ ix));
      wgx.q(color, l1);
      wgx = wg.e(wg, kx, fx, 0.0F, 0.0F, 4, null, (short)lx).J(i1, 1.0F, 1.0F);
      color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"k">(27850, 7270281487689423320L ^ ix));
      wgx.q(color, l1);
      wgx = wg.e(wg, kx, 0.0F, 0.0F, 0.0F, 4, null, (short)lx).J(i1, 0.0F, 1.0F);
      color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"k">(27850, 7270281487689423320L ^ ix));
      wgx.q(color, l1);
      RenderPipeline renderpipeline = l0.f.s();
      RenderTarget rendertarget = lz.B(jx).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, b<"k">(5953, 2912064816010224221L ^ ix));
      String s = b<"k">(11563, 8922566081490999358L ^ ix);
      MainTarget maintarget = M;
      Intrinsics.checkNotNull(M);
      GpuTextureView gputextureview = maintarget.getColorTextureView();
      Intrinsics.checkNotNull(gputextureview);
      wg.P(
         wg,
         renderpipeline,
         rendertarget,
         null,
         null,
         null,
         MapsKt.mapOf(TuplesKt.to(s, gputextureview)),
         null,
         d<"q">(12443, 4010990039145349416L ^ ix),
         null,
         k1
      );
   }

   private final void A(long param1, GuiGraphicsExtractor param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/el.txt]
   }

   static {
      long j2 = b ^ 56070037885500L;
      long k4 = j2 ^ 38665582775567L;
      int k2 = (int)((j2 ^ 38665582775567L) >>> 32);
      int l2 = (int)((j2 ^ 38665582775567L) << 32 >>> 48);
      int i3 = (int)(k4 << 48 >>> 48);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int l1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/el/1.txt>";
      int i2 = 1270 /* encrypted table #0, raw/blobs/el/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (b1) {
               case 0:
                  astring[l1++] = s3;
                  if ((j3 += c0) >= i2) {
                     d = astring;
                     f = new String[13];
                     l = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(j2 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[16];
                     int lx = 0;
                     String s = "\u008b\u00b9`\u0006\u0094\u008b-\u00b3\u0006+\u00b7\u00e3$\u0012\f\u00df\u008b\u009dA\n\u009a4\u00ee~\u00b5\u00bc\u000fa\u00ec\u00cf\u00fa\u00ad\u00ee\u00d8\u00f8\u00f2\u00e6];\u009c\u00f0\u008b\u00df\u00ff\u00f0A\u0096\u00aa\u00f0z\u0081G&\f\u008d\u0092Y&\u00d7;\u00d2\u009fh\u00b1S\u0016\u0005\u0081r\u00fd`\u0002b=\u00cas\u00b8J8\u00d8SoZz\u00c5d\u00f5\u00e8\u00b5__\u0013\u000b\u009f\u0086C\u00e6\u0093j\n\u0011b\u0087\u00059\u00e9\u00e4V\u00f2\n\u00f9\u00ee";
                     int i1 = "\u008b\u00b9`\u0006\u0094\u008b-\u00b3\u0006+\u00b7\u00e3$\u0012\f\u00df\u008b\u009dA\n\u009a4\u00ee~\u00b5\u00bc\u000fa\u00ec\u00cf\u00fa\u00ad\u00ee\u00d8\u00f8\u00f2\u00e6];\u009c\u00f0\u008b\u00df\u00ff\u00f0A\u0096\u00aa\u00f0z\u0081G&\f\u008d\u0092Y&\u00d7;\u00d2\u009fh\u00b1S\u0016\u0005\u0081r\u00fd`\u0002b=\u00cas\u00b8J8\u00d8SoZz\u00c5d\u00f5\u00e8\u00b5__\u0013\u000b\u009f\u0086C\u00e6\u0093j\n\u0011b\u0087\u00059\u00e9\u00e4V\u00f2\n\u00f9\u00ee"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k3 = lx++;
                        long l3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b5 = -1;

                        while (true) {
                           long j1 = l3;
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
                           long j4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b5) {
                              case 0:
                                 along1[k3] = j4;
                                 if (b0 >= i1) {
                                    i = along;
                                    k = new Integer[16];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = 33771060567753700L;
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
                                    long i4 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b4 = -1;
                                    m = i4;
                                    j = new el(k2, l2, i3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j4;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u008b\u00cf\u00c4\u001e\u00af\u00be^\u0017c\u00a0\n\u00dc\u0092\u001aLz";
                                 i1 = "\u008b\u00cf\u00c4\u001e\u00af\u00be^\u0017c\u00a0\n\u00dc\u0092\u001aLz".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = lx++;
                           l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b5 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((j3 += c0) < i2) {
                     c0 = s1.charAt(j3);
                     continue label64;
                  }

                  s1 = "(ZG\u00f8\u0093\u00cby\u00d4\u00cb\u0090\f3\u00c8\u00e5Hk\u00fa\u0084\u0095\u008en\u00af\u00900\u0018v\u0099\u0096\u00d9'\u0096C\u00bbj\u00e10\u000bZ\u00b5#(p*\u0097<\u00b1|\u00b4\u00e4\u00c1\u00eb\u0093\u0003`\u00cfV\u0005\u00b9J%\u001f\u007fR\u00a2\u00b1b\\\u0083cTB\u00cb\u00cc\u00f6\u0098+\u00adG\u008f\u00bc\u00f3";
                  i2 = "(ZG\u00f8\u0093\u00cby\u00d4\u00cb\u0090\f3\u00c8\u00e5Hk\u00fa\u0084\u0095\u008en\u00af\u00900\u0018v\u0099\u0096\u00d9'\u0096C\u00bbj\u00e10\u000bZ\u00b5#(p*\u0097<\u00b1|\u00b4\u00e4\u00c1\u00eb\u0093\u0003`\u00cfV\u0005\u00b9J%\u001f\u007fR\u00a2\u00b1b\\\u0083cTB\u00cb\u00cc\u00f6\u0098+\u00adG\u008f\u00bc\u00f3"
                     .length();
                  c0 = '(';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32552;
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
            throw new RuntimeException("su/catlean/el", exception);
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
         throw new RuntimeException("su/catlean/el" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15233;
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])l.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/el", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         k[ix] = kx;
      }

      return k[ix];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = d(ix, jx);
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
         throw new RuntimeException("su/catlean/el" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
