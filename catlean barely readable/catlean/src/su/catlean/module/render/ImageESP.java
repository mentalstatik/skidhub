package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.g;
import su.catlean.model.ts;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ImageESP extends Module {
   @NotNull
   public static final ImageESP a;
   static final KProperty[] I;
   @NotNull
   private static final EnumSetting n;
   @NotNull
   private static final EnumSetting q;
   @NotNull
   private static final EnumSetting c;
   @NotNull
   private static final ColorSetting o;
   @NotNull
   private static final IntSetting Z;
   @NotNull
   private static final IntSetting L;
   @NotNull
   private static final FloatSetting r;
   @NotNull
   private static final ArrayList h;
   @NotNull
   private static final ArrayList v;
   private static String H;
   private static final long d = xf.a(-8267198916574082797L, -3807661626713879428L, MethodHandles.lookup().lookupClass()).a(49676292036849L);
   private static final String[] e;
   private static final String[] g;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] p;
   private static final Map s;

   private ImageESP(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 133597134101560L;
      super(b<"w">(22421, 7902181636558533979L ^ ix), SubCategories.M(), null, jx, 4, null);
   }

   private final di t(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 125317510214869L;
      return (di)n.p(this, jx, I[0]);
   }

   private final kz R(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 3837462167499L;
      return (kz)q.p(this, ix, I[1]);
   }

   private final lw a(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 7082983819990L;
      return (lw)c.p(this, ix, I[2]);
   }

   private final Color O(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 36518968036021L;
      return (Color)o.p(this, ix, I[3]);
   }

   private final int w(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 38827388885832L;
      return ((Number)Z.p(this, ix, I[4])).intValue();
   }

   private final int I(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 78654937656030L;
      return ((Number)L.p(this, ix, I[5])).intValue();
   }

   private final float q(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 119345303653200L;
      return ((Number)r.p(this, ix, I[c<"r">(4861, 904034951451925997L ^ var1)])).floatValue();
   }

   @Flow
   private final void T(PlayerUpdateEvent var1) {
      long ix = d ^ 59018990415581L;
      long jx = ix ^ 36046711610394L;
      long k = ix ^ 89412100662385L;
      long l = ix ^ 94233933666523L;
      long i1 = ix ^ 128028520445423L;
      long j1 = ix ^ 101675840653996L;
      long k1 = ix ^ 96765407206006L;
      long l1 = ix ^ 33581991294057L;
      h.removeIf(ImageESP::u);
      v.removeIf(ImageESP::y);
      Vec3 vec31 = this.h((Entity)lz.l(jx), k1).add(lz.l(jx).getDeltaMovement().scale(10.0));
      Intrinsics.checkNotNullExpressionValue(vec31, b<"w">(12747, 5469421179415348870L ^ ix));
      Vec3 vec3 = vec31;
      int i2 = this.w(k);
      int[] aint1 = xm.a<"m">(-6120034264036639291L, ix);
      int j2 = 0;
      int[] aint = aint1;

      while (j2 < i2) {
         boolean flag = false;

         label63: {
            try {
               if (a.a(i1) == lw.RAIN) {
                  tsx = new ts(
                     l,
                     (float)(vec3.x + sp.N(-48.0F, 48.0F, false, 4, j1, null)),
                     (float)(vec3.y + c<"r">(19958, 9171758867719205478L ^ ix) + sp.N(-2.0F, 2.0F, false, 4, j1, null)),
                     (float)(vec3.z + sp.N(-48.0F, 48.0F, false, 4, j1, null)),
                     0.0F,
                     sp.N(-0.3F, -0.1F, false, 4, j1, null),
                     0.0F,
                     sp.N(0.0F, 360.0F, false, 4, j1, null),
                     sp.N(3.0F, 10.0F, false, 4, j1, null),
                     a.q(l1)
                  );
                  break label63;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -6140874328753597106L, ix);
            }

            ts ts;
            float f9;
            float f10;
            float f11;
            float f12;
            label45: {
               label44: {
                  try {
                     tsx = new ts;
                     ts = tsx;
                     f9 = (float)(vec3.x + sp.N(-64.0F, 64.0F, false, 4, j1, null) * 2);
                     f10 = (float)(vec3.y + sp.N(2.0F, 48.0F, false, 4, j1, null));
                     f11 = (float)(vec3.z + sp.N(-64.0F, 64.0F, false, 4, j1, null) * 2);
                     switch (t6.e[a.a(i1).ordinal()]) {
                        case 1:
                           f12 = 0.0F;
                           break label45;
                        case 2:
                           break label44;
                     }
                  } catch (NumberFormatException numberformatexception) {
                     throw xm.a<"m">(numberformatexception, -6140874328753597106L, ix);
                  }

                  f12 = sp.N(0.1F, 0.25F, false, 4, j1, null);
                  break label45;
               }

               f12 = sp.N(-0.4F, 0.4F, false, 4, j1, null);
            }
            float f13 = switch (t6.e[a.a(i1).ordinal()]) {
               case 1 -> sp.N(-0.2F, -0.05F, false, 4, j1, null);
               case 2 -> sp.N(-0.1F, 0.1F, false, 4, j1, null);
               default -> sp.N(-0.4F, -0.1F, false, 4, j1, null);
            };

            float f14 = switch (t6.e[a.a(i1).ordinal()]) {
               case 1 -> 0.0F;
               case 2 -> sp.N(-0.4F, 0.4F, false, 4, j1, null);
               default -> sp.N(0.1F, 0.25F, false, 4, j1, null);
            };
            float f = a.q(l1);
            float f1 = 0.0F;
            float f2 = 0.0F;
            float f3 = f14;
            float f4 = f13;
            float f5 = f12;
            float f6 = f11;
            float f7 = f10;
            float f8 = f9;
            ts./* $VF: Unable to resugar constructor */<init>(l, f8, f7, f6, f5, f4, f3, f2, f1, f);
         }

         ts tsx = tsx;
         h.add(tsx);
         j2++;
         if (aint != null) {
            break;
         }
      }
   }

   @Flow
   private final void f(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ImageESP.txt]
   }

   private final boolean u(ts param1, short param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ImageESP.txt]
   }

   private final void K(ts param1, long param2, PoseStack param4, Quaternionfc param5, wg param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ImageESP.txt]
   }

   private static final boolean f() {
      long ix = d ^ 38687105480237L;
      long jx = ix ^ 114341836642306L;

      try {
         if (a.R(jx) == kz.CUSTOM) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3618411229582396862L, ix);
      }

      return false;
   }

   private static final boolean b(ts var0) {
      long ix = d ^ 56633112488585L;
      int jx = (int)((ix ^ 98080132139741L) >>> 48);
      long k = (ix ^ 98080132139741L) << 16 >>> 16;
      Intrinsics.checkNotNullParameter(var0, b<"w">(24758, 1108554894951945122L ^ ix));
      return a.u(var0, (short)jx, k);
   }

   private static final boolean u(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean y(nm param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ImageESP.txt]
   }

   private static final boolean y(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   public static final lw M(long var0, rr var2) {
      var0 = d ^ var0;
      long ix = var0 ^ 99683239209780L;
      return var2.a(ix);
   }

   public static final int t(ImageESP var0, long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 75870373977371L;
      return var0.I(ix);
   }

   public static final kz Q(ImageESP var0, long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 35878150988027L;
      return var0.R(ix);
   }

   public static final Color q(char var0, char var1, rr var2, int var3) {
      long ix = ((long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ d;
      long jx = ix ^ 55729759786979L;
      return var2.O(jx);
   }

   static {
      long l1 = d ^ 140370185187558L;
      long l4 = l1 ^ 95077003611998L;
      int i2 = (int)((l1 ^ 95077003611998L) >>> 32);
      int j2 = (int)((l1 ^ 95077003611998L) << 32 >>> 48);
      int k2 = (int)(l4 << 48 >>> 48);
      long l2 = l1 ^ 94043352655363L;
      long i3 = l1 ^ 42278595638974L;
      long j3 = l1 ^ 35409451290655L;
      long k3 = l1 ^ 89901138483953L;
      xm.a<"m">("yuIHV", -5363828310094486123L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[33];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ImageESP/1.txt>";
      int k1 = 3699 /* encrypted table #0, raw/blobs/ImageESP/0.txt */;
      char c0 = '(';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s4 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s4;
                  if ((l3 += c0) >= k1) {
                     e = astring;
                     g = new String[33];
                     s = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int jx = 0;
                     String sx = "\u00c6\\k\u00eeB\u0098\u00808~\u00ec\u0096\u00d1D\u00f4N,~\u00a6\u008b\u00e0\u00cf\u0089\b\u00fe\u0015\t\u008f\u00d2\u001b\u0097\n\u0007\u00b2\u00aeF\u0095\u00a8\u00cbw\b\u009d%\u00cbIb@B\u007fp\u0012\u00d1I\u00a9T)6\u008b\u00c1}\u00f7\u009f\bR^{\u007fb^\u00cf8\u0007\u0080\u00b6Q\u00f34\u0011~\u00cb{ \u00b6z\u0083\f\u00ea!W\u008c\u008bU\u0081kL\u00a5\u00df\u00aa\u00e2?\u00d0\nB>6]\u00df\u00fe\u0013SRS-\u00de\u00b0\u000f\u008f\u009a\u00c5\u00e9\u00e8\b\u0094)5'V\u001c{";
                     int k = "\u00c6\\k\u00eeB\u0098\u00808~\u00ec\u0096\u00d1D\u00f4N,~\u00a6\u008b\u00e0\u00cf\u0089\b\u00fe\u0015\t\u008f\u00d2\u001b\u0097\n\u0007\u00b2\u00aeF\u0095\u00a8\u00cbw\b\u009d%\u00cbIb@B\u007fp\u0012\u00d1I\u00a9T)6\u008b\u00c1}\u00f7\u009f\bR^{\u007fb^\u00cf8\u0007\u0080\u00b6Q\u00f34\u0011~\u00cb{ \u00b6z\u0083\f\u00ea!W\u008c\u008bU\u0081kL\u00a5\u00df\u00aa\u00e2?\u00d0\nB>6]\u00df\u00fe\u0013SRS-\u00de\u00b0\u000f\u008f\u009a\u00c5\u00e9\u00e8\b\u0094)5'V\u001c{"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    j = along;
                                    p = new Integer[18];
                                    KProperty[] akproperty = new KProperty[c<"r">(24294, 710308453868224332L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(18669, 1635337031720214933L ^ l1), b<"w">(24341, 3597914774857070188L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(25288, 5481309986065222584L ^ l1), b<"w">(30125, 2753439004030508226L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(31880, 2161382722650969572L ^ l1), b<"w">(15718, 6712712320200365082L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(12889, 6082369685742902052L ^ l1), b<"w">(314, 18201018921936974L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(16636, 216784102333163925L ^ l1), b<"w">(15231, 800310088725713436L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(32379, 5435818830199428893L ^ l1), b<"w">(29549, 801480167311219231L ^ l1), 0
                                    );
                                    akproperty[c<"r">(24138, 4047744689961877474L ^ l1)] = new PropertyReference1Impl(
                                       ImageESP.class, b<"w">(18485, 7973103821846061403L ^ l1), b<"w">(25932, 8476733633318882363L ^ l1), 0
                                    );
                                    I = akproperty;
                                    a = new ImageESP(i2, (short)j2, k2);
                                    n = SettingFactory.P(
                                       a,
                                       b<"w">(25503, 9057075806901013240L ^ l1),
                                       di.SNOW_FLAKE,
                                       l2,
                                       null,
                                       null,
                                       c<"r">(26082, 7616385856766542924L ^ l1),
                                       null
                                    );
                                    q = SettingFactory.P(
                                       a, b<"w">(18382, 3604800003577130672L ^ l1), kz.SYNC, l2, null, null, c<"r">(14207, 6041327207610144473L ^ l1), null
                                    );
                                    c = SettingFactory.P(a, b<"w">(1371, 1352338887516875833L ^ l1), lw.FLY, l2, null, null, c<"r">(14207, 6041327207610144473L ^ l1), null);
                                    fh fh = a;
                                    String s3 = b<"w">(28154, 1164613655658398864L ^ l1);
                                    Color color = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"w">(23237, 6795325509388874687L ^ l1));
                                    o = SettingFactory.T(fh, s3, color, k3, null, ImageESP::f, 4, null);
                                    Z = SettingFactory.i(
                                       a,
                                       i3,
                                       b<"w">(16616, 7724736258361862551L ^ l1),
                                       c<"r">(31482, 611815307905112915L ^ l1),
                                       new IntRange(1, c<"r">(11496, 2810299757270584655L ^ l1)),
                                       null,
                                       null,
                                       c<"r">(4243, 4686606981012320563L ^ l1),
                                       null
                                    );
                                    L = SettingFactory.i(
                                       a,
                                       i3,
                                       b<"w">(2968, 3006159712289350392L ^ l1),
                                       c<"r">(8610, 7262906143883673601L ^ l1),
                                       new IntRange(5, c<"r">(7920, 8394065365693431645L ^ l1)),
                                       null,
                                       null,
                                       c<"r">(4243, 4686606981012320563L ^ l1),
                                       null
                                    );
                                    r = SettingFactory.H(
                                       a,
                                       b<"w">(7057, 7619968894639076089L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 1.5F),
                                       null,
                                       null,
                                       c<"r">(4243, 4686606981012320563L ^ l1),
                                       null,
                                       j3
                                    );
                                    h = new ArrayList();
                                    v = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = ":\f\u008c\u0084Z\f\u00c8S\u00bf\u00bb\u0095;\u0015\u00df\u0093\u0095";
                                 k = ":\f\u008c\u0084Z\f\u00c8S\u00bf\u00bb\u0095;\u0015\u00df\u0093\u0095".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s4;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00a0\u0088 \u00980PR\u00b03\u00d7\u00b9A\u00a1\b\tr\u008cVl\u00b5\u0018%\u009b\u0004^\u0012\u00a7\u0017H\u00c9L8,\u00e1\u00f9F\u0098\u00b7c\u00c6\u00fd2\u008f%uyi\u0015 gU\u00dd0tey \u000f\u0017\u0005\u00de}?\u00f0\u00cf^\u00f7\u00f40t9\u00c3\u0084\u00ec\u0087wju\u00b3\"\u0092";
                  k1 = "\u00a0\u0088 \u00980PR\u00b03\u00d7\u00b9A\u00a1\b\tr\u008cVl\u00b5\u0018%\u009b\u0004^\u0012\u00a7\u0017H\u00c9L8,\u00e1\u00f9F\u0098\u00b7c\u00c6\u00fd2\u008f%uyi\u0015 gU\u00dd0tey \u000f\u0017\u0005\u00de}?\u00f0\u00cf^\u00f7\u00f40t9\u00c3\u0084\u00ec\u0087wju\u00b3\"\u0092"
                     .length();
                  c0 = '0';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
         }
      }
   }

   public static void W(String var0) {
      H = var0;
   }

   public static String V() {
      return H;
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23918;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rr", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/rr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21924;
      if (p[ix] == null) {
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
         Object[] aobject = (Object[])s.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rr", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[ix] = k;
      }

      return p[ix];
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
         throw new RuntimeException("su/catlean/rr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
