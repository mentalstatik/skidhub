package su.catlean.render;

import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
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
import kotlin.ranges.RangesKt;
import net.minecraft.client.Camera;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public final class mz {
   @NotNull
   private Identifier y;
   @NotNull
   private PlayerModel l;
   @NotNull
   private zz r;
   private double u;
   private double K;
   private double t;
   private double v;
   private double H;
   private double N;
   private double q;
   private double W;
   private double O;
   private double T;
   private double c;
   private double a;
   private double X;
   private double i;
   private double Z;
   private int j;
   private double U;
   private double n;
   private double Q;
   private static final long b = xf.a(-8737431336673908724L, 3913832983087662529L, MethodHandles.lookup().lookupClass()).a(211461774047911L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map k;

   public mz(@NotNull Identifier var1, @NotNull PlayerModel var2, long var3, @NotNull zz var5, double var6, double var8, double var10) {
      var3 = b ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"j">(25284, 1369341932467107745L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"j">(5685, 5740493250190558038L ^ var3));
      Intrinsics.checkNotNullParameter(var5, a<"j">(2053, 7506098041104719213L ^ var3));
      super();
      this.y = var1;
      this.l = var2;
      this.r = var5;
      this.u = var6;
      this.K = var8;
      this.t = var10;
      this.v = this.q();
      this.H = this.q();
      this.N = this.q();
      this.q = this.F() * 5.0;
      this.W = this.F() * 5.0;
      this.O = this.F() * 5.0;
      this.T = this.q;
      this.c = this.W;
      this.a = this.O;
      this.X = this.F();
      this.i = this.F();
      this.Z = this.F();
      this.U = this.u;
      this.n = this.K;
      this.Q = this.t;
   }

   @NotNull
   public final Identifier s() {
      return this.y;
   }

   public final void U(long var1, @NotNull Identifier var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"j">(6596, 8970531446592449549L ^ var1));
      this.y = var3;
   }

   @NotNull
   public final PlayerModel W() {
      return this.l;
   }

   public final void O(long var1, @NotNull PlayerModel var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"j">(9211, 681371738444222477L ^ var1));
      this.l = var3;
   }

   @NotNull
   public final zz P() {
      return this.r;
   }

   public final void z(short var1, @NotNull zz var2, int var3, int var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var2, a<"j">(9211, 681450559645262155L ^ ix));
      this.r = var2;
   }

   public final double O() {
      return this.u;
   }

   public final void s(double var1) {
      this.u = var1;
   }

   public final double H() {
      return this.K;
   }

   public final void e(double var1) {
      this.K = var1;
   }

   public final double a() {
      return this.t;
   }

   public final void b(double var1) {
      this.t = var1;
   }

   public final double q() {
      return Math.random() * 0.3 - 0.15;
   }

   public final double F() {
      return Math.random() * 5.0 - 2.5;
   }

   public final double f() {
      return this.v;
   }

   public final void v(double var1) {
      this.v = var1;
   }

   public final double t() {
      return this.H;
   }

   public final void F(double var1) {
      this.H = var1;
   }

   public final double D() {
      return this.N;
   }

   public final void u(double var1) {
      this.N = var1;
   }

   public final double M() {
      return this.q;
   }

   public final void j(double var1) {
      this.q = var1;
   }

   public final double v() {
      return this.W;
   }

   public final void K(double var1) {
      this.W = var1;
   }

   public final double m() {
      return this.O;
   }

   public final void N(double var1) {
      this.O = var1;
   }

   public final double I() {
      return this.T;
   }

   public final void n(double var1) {
      this.T = var1;
   }

   public final double z() {
      return this.c;
   }

   public final void D(double var1) {
      this.c = var1;
   }

   public final double u() {
      return this.a;
   }

   public final void o(double var1) {
      this.a = var1;
   }

   public final double S() {
      return this.X;
   }

   public final void B(double var1) {
      this.X = var1;
   }

   public final double N() {
      return this.i;
   }

   public final void X(double var1) {
      this.i = var1;
   }

   public final double A() {
      return this.Z;
   }

   public final void r(double var1) {
      this.Z = var1;
   }

   public final int p() {
      return this.j;
   }

   public final void K(int var1) {
      this.j = var1;
   }

   public final double K() {
      return this.U;
   }

   public final void S(double var1) {
      this.U = var1;
   }

   public final double T() {
      return this.n;
   }

   public final void G(double var1) {
      this.n = var1;
   }

   public final double j() {
      return this.Q;
   }

   public final void Y(double var1) {
      this.Q = var1;
   }

   public final boolean L(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mz.txt]
   }

   public final void b(@NotNull PoseStack var1, long var2) {
      var2 = b ^ var2;
      long ix = var2 ^ 2354574504827L;
      long jx = var2 ^ 87363961773109L;
      long kx = var2 ^ 41672645256761L;
      long lx = var2 ^ 20908341820541L;
      long i1 = var2 ^ 52418206239218L;
      long l2 = var2 ^ 16984285482854L;
      int j1 = (int)((var2 ^ 16984285482854L) >>> 32);
      int k1 = (int)((var2 ^ 16984285482854L) << 32 >>> 48);
      int l1 = (int)(l2 << 48 >>> 48);
      long i2 = var2 ^ 54994402286680L;
      Intrinsics.checkNotNullParameter(var1, a<"j">(24735, 6354657017501500250L ^ var2));
      String s1 = xm.a<"m">(-6413483279903243294L, var2);
      Camera camera1 = lz.B(ix).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, a<"j">(22511, 1456590890914247718L ^ var2));
      Camera camera = camera1;
      String s = s1;

      label46: {
         label45: {
            try {
               double d0;
               k2 = (d0 = this.H - 0.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1);
               if (s == null) {
                  break label46;
               }

               if (!k2) {
                  break label45;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -6424552794870759276L, var2);
            }

            k2 = 0;
            break label46;
         }

         k2 = 1;
      }

      int j2 = k2;
      GpuTextureView gputextureview1 = lz.B(ix).getTextureManager().getTexture(this.y).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"j">(1430, 5294181269478712923L ^ var2));
      GpuTextureView gputextureview = gputextureview1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"j">(3845, 1156794219261734081L ^ var2));
      wg wgx = new wg(vertexformat, b<"g">(16391, 5748883968576937185L ^ var2), false, 4, i1, null);

      wg wgx;
      double d1;
      double d2;
      double d3;
      label36: {
         try {
            rt = rt.s;
            posestack = var1;
            playermodel = this.l;
            wgx = wgx;
            d1 = sf.q.w(this.U, j1, this.u, (short)k1, (short)l1) - (float)camera.position().x;
            d2 = sf.q.w(this.n, j1, this.K, (short)k1, (short)l1);
            if (j2) {
               d3 = this.r.g();
               break label36;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -6424552794870759276L, var2);
         }

         d3 = this.r.H();
      }

      try {
         d2 = d2 + d3 - (float)camera.position().y;
         d3 = sf.q.w(this.Q, j1, this.t, (short)k1, (short)l1) - (float)camera.position().z;
         double d4 = sf.q.w(this.T, j1, this.q, (short)k1, (short)l1) + 180.0;
         double d5 = sf.q.w(this.c, j1, this.W, (short)k1, (short)l1);
         double d6 = sf.q.w(this.a, j1, this.O, (short)k1, (short)l1);
         zz zz = this.r;
         sf sf = sf.q;
         Color color = Color.WHITE;
         Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"j">(10065, 8224707982596146321L ^ var2));
         rt.H(
            posestack,
            playermodel,
            wgx,
            d1,
            d2,
            d3,
            d4,
            kx,
            d5,
            d6,
            zz,
            sf.x(lx, color, RangesKt.coerceIn(rt.s.t(jx) * b<"g">(4963, 2568007722427125636L ^ var2) - this.j, 0, 3) / 3.0F)
         );
         wg.P(
            wgx,
            l0.f.K(),
            null,
            null,
            new PoseStack().last().pose(),
            null,
            MapsKt.mapOf(TuplesKt.to(a<"j">(26702, 3901892047669480333L ^ var2), gputextureview)),
            null,
            b<"g">(18276, 7721081350654745472L ^ var2),
            null,
            i2
         );
         if (var2 > 0L && xm.a<"m">(-6441174268217585529L, var2) == 0) {
            xm.a<"m">("XVhenc", -6434220476097696677L, var2);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6424552794870759276L, var2);
      }
   }

   static {
      long i1 = b ^ 136934255909628L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/mz/1.txt>";
      int l1 = 1444 /* encrypted table #0, raw/blobs/mz/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     d = astring;
                     e = new String[15];
                     k = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "E;\u00cb\r)|H\u00ac\u00e3 \u00acF\u00d7\u00bde-";
                     int kx = "E;\u00cb\r)|H\u00ac\u00e3 \u00acF\u00d7\u00bde-".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long lx = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= kx) {
                                    g = along;
                                    h = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "k\u0016\u0015*[)M\u00b9B\u00de\u0080\u00dcN1\u00f7-";
                                 kx = "k\u0016\u0015*[)M\u00b9B\u00de\u0080\u00dcN1\u00f7-".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "Xi&\u0000l!\u00e1\u00a9\u001a\u0011}\u00c6\u00f5QJ2$\u00a5\u00a7Uep\u00c7\u00fc\u0010\u00f1]k\u00c3\u00ee\u007f\u00b7a \u00fb\u001c\u00d1\u0092\u009c\u0080\u00db";
                  l1 = "Xi&\u0000l!\u00e1\u00a9\u001a\u0011}\u00c6\u00f5QJ2$\u00a5\u00a7Uep\u00c7\u00fc\u0010\u00f1]k\u00c3\u00ee\u007f\u00b7a \u00fb\u001c\u00d1\u0092\u009c\u0080\u00db"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1177;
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
            throw new RuntimeException("su/catlean/mz", exception);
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
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/mz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15282;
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
            throw new RuntimeException("su/catlean/mz", exception);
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
         throw new RuntimeException("su/catlean/mz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
