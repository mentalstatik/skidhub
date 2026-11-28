package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class BlockESP extends Module {
   @NotNull
   public static final BlockESP s;
   static final KProperty[] Y;
   @NotNull
   private static final EnumSetting Z;
   @NotNull
   private static final IntSetting y;
   @NotNull
   private static final IntSetting G;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final ColorSetting L;
   @NotNull
   private static final ColorSetting T;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final FloatSetting V;
   @NotNull
   private static final FloatSetting a;
   @NotNull
   private static final IntSetting I;
   private static final long c = xf.a(-8425147313423035932L, 6013167134727513995L, MethodHandles.lookup().lookupClass()).a(49860573572238L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map n;

   private BlockESP(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 84188262813007L;
      super(b<"g">(7463, 8942616992645530905L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   private final vq S(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 92091609847890L;
      return (vq)Z.p(this, ix, Y[0]);
   }

   public final int y(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 34826499428871L;
      return ((Number)y.p(this, ix, Y[1])).intValue();
   }

   public final int H(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 101887598001169L;
      int[] aint = xm.a<"m">(-1368385688645780249L, var1);

      try {
         int jx = ((Number)G.p(this, ix, Y[2])).intValue();
         if (xm.a<"m">(-1385543430338407537L, var1) != 0) {
            xm.a<"m">(new int[2], -1399599316298592113L, var1);
         }

         return jx;
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1415160191911547180L, var1);
      }
   }

   private final float O(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 111038258208931L;
      return ((Number)i.p(this, ix, Y[3])).floatValue();
   }

   private final boolean Y(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 131707316455028L;
      return (Boolean)H.p(this, ix, Y[4]);
   }

   private final Color I(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 102296395878485L;
      return (Color)L.p(this, ix, Y[5]);
   }

   private final Color C(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 2195222738937L;
      return (Color)T.p(this, ix, Y[c<"e">(19961, 2721879226291923781L ^ var1)]);
   }

   private final boolean V(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 119557496805125L;
      return (Boolean)W.p(this, ix, Y[c<"e">(9742, 7476632771026182229L ^ var1)]);
   }

   private final float w(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 26933403545664L;
      return ((Number)V.p(this, ix, Y[c<"e">(5367, 423236766769067511L ^ var1)])).floatValue();
   }

   private final float Q(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 64194967802386L;
      return ((Number)a.p(this, jx, Y[c<"e">(16033, 3869906903076666864L ^ ix)])).floatValue();
   }

   private final int a(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 8527490488920L;
      return ((Number)I.p(this, ix, Y[c<"e">(7211, 3285092919326594871L ^ var1)])).intValue();
   }

   @Flow
   private final void w(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockESP.txt]
   }

   private final void v(long param1, PoseStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockESP.txt]
   }

   private final Color L(AABB param1, long param2, Color param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockESP.txt]
   }

   static Color s(BlockESP param0, long param1, AABB param3, Color param4, int param5, int param6, Object param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockESP.txt]
   }

   private static final boolean n() {
      long ix = c ^ 77894416138534L;
      long jx = ix ^ 120706466809799L;
      return s.V(jx);
   }

   private static final boolean X() {
      long ix = c ^ 87007234455308L;
      long jx = ix ^ 110165581885933L;
      return s.V(jx);
   }

   private static final boolean U() {
      long ix = c ^ 49678170069332L;
      long jx = ix ^ 6865618247605L;
      return s.V(jx);
   }

   static {
      long l1 = c ^ 122042233430239L;
      long i2 = l1 ^ 41253209032408L;
      long j2 = l1 ^ 95103172646501L;
      long k2 = l1 ^ 88206980296900L;
      long l2 = l1 ^ 89229153958589L;
      long i3 = l1 ^ 125608956743184L;
      long j3 = l1 ^ 37171114457642L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[42];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/BlockESP/2.txt>";
      int k1 = 4809 /* encrypted table #0, raw/blobs/BlockESP/0.txt */;
      char c0 = ' ';
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j4) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     d = astring;
                     e = new String[42];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[24];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/BlockESP/3.txt>";
                     int k = 701 /* encrypted table #1, raw/blobs/BlockESP/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = jx++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= k) {
                                    h = along;
                                    j = new Integer[24];
                                    KProperty[] akproperty = new KProperty[c<"e">(31315, 7550083932747214382L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(23927, 3627175923966803810L ^ l1), b<"g">(11671, 4777632862331277246L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(46, 7665631560577458739L ^ l1), b<"g">(19159, 3474079910434760904L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(10894, 6376390131752700054L ^ l1), b<"g">(2369, 7092145118055967556L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(11339, 8242103721922072166L ^ l1), b<"g">(29698, 5866332891793577511L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(29116, 2924783049084851104L ^ l1), b<"g">(15061, 1290894311955830999L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(6349, 3236215851525782213L ^ l1), b<"g">(14592, 3627872761685056299L ^ l1), 0
                                    );
                                    akproperty[c<"e">(9320, 4155796786406125582L ^ l1)] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(25493, 4594285177943703993L ^ l1), b<"g">(16117, 2040954218030472444L ^ l1), 0
                                    );
                                    akproperty[c<"e">(28649, 182557243627912072L ^ l1)] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(9841, 2376178197332657277L ^ l1), b<"g">(125, 969427732332192382L ^ l1), 0
                                    );
                                    akproperty[c<"e">(21640, 984437420620906728L ^ l1)] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(29006, 6315320163969061724L ^ l1), b<"g">(28241, 3115596566672428155L ^ l1), 0
                                    );
                                    akproperty[c<"e">(21651, 2926749716619297018L ^ l1)] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(14560, 7079979021271341814L ^ l1), b<"g">(30713, 7264977143664072167L ^ l1), 0
                                    );
                                    akproperty[c<"e">(19796, 2881548042856044840L ^ l1)] = new PropertyReference1Impl(
                                       BlockESP.class, b<"g">(18696, 2434523634024901381L ^ l1), b<"g">(2617, 6634516533195221047L ^ l1), 0
                                    );
                                    Y = akproperty;
                                    s = new BlockESP(i3);
                                    Z = SettingFactory.P(
                                       s,
                                       b<"g">(9498, 7091367331981756171L ^ l1),
                                       vq.CubeOutline,
                                       i2,
                                       null,
                                       null,
                                       c<"e">(16769, 8931379433922270690L ^ l1),
                                       null
                                    );
                                    y = SettingFactory.i(
                                       s,
                                       j2,
                                       b<"g">(1129, 6572251770736191078L ^ l1),
                                       c<"e">(19796, 2881548042856044840L ^ l1),
                                       new IntRange(1, c<"e">(13577, 84056883864461671L ^ l1)),
                                       null,
                                       null,
                                       c<"e">(21308, 4955316124855273297L ^ l1),
                                       null
                                    );
                                    G = SettingFactory.i(
                                       s,
                                       j2,
                                       b<"g">(31125, 6260448018646916029L ^ l1),
                                       5,
                                       new IntRange(1, c<"e">(9561, 7879055769789428017L ^ l1)),
                                       null,
                                       null,
                                       c<"e">(21096, 8975533365199177223L ^ l1),
                                       null
                                    );
                                    i = SettingFactory.H(
                                       s,
                                       b<"g">(13953, 5756838992315520155L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.01F, 5.0F),
                                       null,
                                       null,
                                       c<"e">(21096, 8975533365199177223L ^ l1),
                                       null,
                                       k2
                                    );
                                    H = SettingFactory.r(s, b<"g">(9583, 7663746530907686780L ^ l1), true, null, null, c<"e">(1272, 3460803689045086367L ^ l1), l2, null);
                                    L = SettingFactory.T(
                                       s,
                                       b<"g">(18115, 765095943557735621L ^ l1),
                                       new Color(c<"e">(27721, 1061936032301627427L ^ l1)),
                                       j3,
                                       null,
                                       null,
                                       c<"e">(1272, 3460803689045086367L ^ l1),
                                       null
                                    );
                                    T = SettingFactory.T(
                                       s,
                                       b<"g">(8820, 6259148021568503898L ^ l1),
                                       new Color(c<"e">(24975, 3018436658288965111L ^ l1)),
                                       j3,
                                       null,
                                       null,
                                       c<"e">(1272, 3460803689045086367L ^ l1),
                                       null
                                    );
                                    W = SettingFactory.r(s, b<"g">(23238, 7287648427843746001L ^ l1), true, null, null, c<"e">(1272, 3460803689045086367L ^ l1), l2, null);
                                    V = SettingFactory.H(
                                       s,
                                       b<"g">(14478, 7437993741748640399L ^ l1),
                                       0.8F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       BlockESP::n,
                                       c<"e">(5367, 423296432384065677L ^ l1),
                                       null,
                                       k2
                                    );
                                    a = SettingFactory.H(
                                       s,
                                       b<"g">(5533, 6400680839163852685L ^ l1),
                                       0.4F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       BlockESP::X,
                                       c<"e">(5367, 423296432384065677L ^ l1),
                                       null,
                                       k2
                                    );
                                    I = SettingFactory.i(
                                       s,
                                       j2,
                                       b<"g">(21949, 6295618206319540150L ^ l1),
                                       2,
                                       new IntRange(1, c<"e">(19796, 2881548042856044840L ^ l1)),
                                       null,
                                       BlockESP::U,
                                       c<"e">(5367, 423296432384065677L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\f\u00af\u00b3\u00a4\u00f8\u00c3r\u000b\u00c6\u0092\u009a\u0091:{py";
                                 k = "\f\u00af\u00b3\u00a4\u00f8\u00c3r\u000b\u00c6\u0092\u009a\u0091:{py".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = jx++;
                           l3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "D\u0084;\u00a1\u0015\u00fc\u00ad\\\u00b0)\u0003\u00fa\u00ee\u0087\u00a4\u00aa7\u007f\u00c5\u008b\u00df\u00a2\u00f1\\!G\u001f\u00bf\u00baY#\u00bc \u001f\u0085\u00ca\u00b19\u00b0C\u00fd$@\u0089\u00e1x\u00fe\u00a76`}`6\u00c3\u00a3\r\u00d7\u00b0\u00c0\u00c2^xX\u00c0\u00cd";
                  k1 = "D\u0084;\u00a1\u0015\u00fc\u00ad\\\u00b0)\u0003\u00fa\u00ee\u0087\u00a4\u00aa7\u007f\u00c5\u008b\u00df\u00a2\u00f1\\!G\u001f\u00bf\u00baY#\u00bc \u001f\u0085\u00ca\u00b19\u00b0C\u00fd$@\u0089\u00e1x\u00fe\u00a76`}`6\u00c3\u00a3\r\u00d7\u00b0\u00c0\u00c2^xX\u00c0\u00cd"
                     .length();
                  c0 = ' ';
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            j4 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14034;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ej", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(ix, jx);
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
         throw new RuntimeException("su/catlean/ej" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16562;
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ej", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/ej" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
