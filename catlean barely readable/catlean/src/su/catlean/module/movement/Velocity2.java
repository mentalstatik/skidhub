package su.catlean.module.movement;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render.wg;

public final class Velocity2 extends Module {
   @NotNull
   public static final Velocity2 g;
   static final KProperty[] i;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final ColorSetting R;
   @NotNull
   private static final IntSetting w;
   @NotNull
   private static final BoolSetting Q;
   @NotNull
   private static final ColorSetting Z;
   @NotNull
   private static final Identifier S;
   @Nullable
   private static Vec3 L;
   @Nullable
   private static Vec3 D;
   @NotNull
   private static final List e;
   private static final long a = xf.a(-5796681126128901333L, 303941695976301703L, MethodHandles.lookup().lookupClass()).a(47220826531334L);
   private static final String[] c;
   private static final String[] d;
   private static final Map h = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;

   private Velocity2(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 107349686372777L;
      super(b<"l">(7325, 7290251671897443526L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final boolean h(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 38485204472672L;
      return (Boolean)I.p(this, jx, i[0]);
   }

   private final Color L(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 106528967988715L;
      return (Color)R.p(this, jx, i[1]);
   }

   private final int v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 95476673047114L;
      return ((Number)w.p(this, ix, i[2])).intValue();
   }

   private final boolean i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 50009044071766L;
      return (Boolean)Q.p(this, ix, i[3]);
   }

   private final Color r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 89028866350198L;
      return (Color)Z.p(this, ix, i[4]);
   }

   @Flow
   private final void N(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity2.txt]
   }

   public final void U(@NotNull PoseStack param1, float param2, long param3, float param5, float param6, @NotNull Color param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity2.txt]
   }

   public final void w(long var1, float var3, float var4) {
      var1 = a ^ var1;
      long ix = var1 ^ 58815402997930L;
      long jx = (var1 ^ 52766389313475L) >>> 16;
      int k = (int)((var1 ^ 52766389313475L) << 48 >>> 48);
      long l = var1 ^ 102817413541766L;
      long i1 = var1 ^ 61512831017544L;
      long j1 = var1 ^ 22473346161314L;
      long k1 = var1 ^ 129010468086521L;
      long l1 = var1 ^ 40787592928160L;
      long i2 = var1 ^ 27447528538659L;
      long k4 = var1 ^ 102643357717506L;
      int j2 = (int)((var1 ^ 102643357717506L) >>> 48);
      int k2 = (int)((var1 ^ 102643357717506L) << 16 >>> 48);
      int l2 = (int)(k4 << 32 >>> 32);
      long i3 = var1 ^ 5902651381641L;
      long j3 = var1 ^ 62038816242701L;
      long k3 = var1 ^ 20944610968960L;
      int j4 = xm.a<"m">(-1311050896665119430L, var1);
      float f = lz.l(j1).getHealth() + lz.l(j1).getAbsorptionAmount();
      byte b0 = (byte)j4;

      label70: {
         label69: {
            try {
               float f7;
               j4 = (f7 = f - var3) == 0.0F ? 0 : (f7 < 0.0F ? -1 : 1);
               if (b0 != 0) {
                  break label70;
               }

               if (j4 <= 0) {
                  break label69;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -1408564017184439419L, var1);
            }

            j4 = 0;
            break label70;
         }

         j4 = 1;
      }

      int i4 = j4;

      label60: {
         try {
            if (i4 != 0) {
               f4 = f / var3;
               break label60;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -1408564017184439419L, var1);
         }

         f4 = 1.0F;
      }

      float f1 = Math.abs(f4 - 1.0F) * var4;

      label52: {
         label51: {
            label50: {
               try {
                  f5 = f;
                  if (var1 <= 0L) {
                     break label52;
                  }

                  f6 = 4.0F;
                  if (b0 != 0) {
                     break label51;
                  }

                  if (!(f <= 4.0F)) {
                     break label50;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -1408564017184439419L, var1);
               }

               f1 += Math.abs(0.2F * (float)Math.sin((float)Math.toRadians(lz.l(j1).tickCount * 16.0 + sf.q.a(l))));
            }

            f5 = f1;
            f6 = 0.0F;
         }

         f5 = RangesKt.coerceIn(f5, f6, 1.0F);
      }

      f1 = f5;
      Color color = new Color(
         (int)((1.0F - sf.q.o(k3, this.r(i1))) * f1 * c<"m">(27050, 7908849271371735639L ^ var1)),
         (int)((1.0F - sf.q.z(this.r(i1), l1)) * f1 * c<"m">(29880, 849971473226940225L ^ var1)),
         (int)((1.0F - sf.q.Y((short)j2, (short)k2, l2, this.r(i1))) * f1 * c<"m">(29880, 849971473226940225L ^ var1)),
         c<"m">(29880, 849971473226940225L ^ var1)
      );
      float f2 = lz.B(ix).getWindow().getGuiScaledWidth();
      float f3 = lz.B(ix).getWindow().getGuiScaledHeight();
      GpuTextureView gputextureview1 = lz.B(ix).getTextureManager().getTexture(S).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, b<"l">(28216, 8614395356183689421L ^ var1));
      GpuTextureView gputextureview = gputextureview1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, b<"l">(17592, 5653325587553243718L ^ var1));
      wg wg = new wg(vertexformat, 0, false, c<"m">(3418, 6981870875244381857L ^ var1), i2, null);
      wg.e(wg, jx, 0.0F, f3, 0.0F, 4, null, (short)k).J(k1, 0.0F, 1.0F).q(color, j3);
      wg.e(wg, jx, f2, f3, 0.0F, 4, null, (short)k).J(k1, 1.0F, 1.0F).q(color, j3);
      wg.e(wg, jx, f2, 0.0F, 0.0F, 4, null, (short)k).J(k1, 1.0F, 0.0F).q(color, j3);
      wg.e(wg, jx, 0.0F, 0.0F, 0.0F, 4, null, (short)k).J(k1, 0.0F, 0.0F).q(color, j3);
      wg.P(
         wg,
         l0.f.b(),
         null,
         null,
         null,
         null,
         MapsKt.mapOf(TuplesKt.to(b<"l">(23554, 3870756753999153893L ^ var1), gputextureview)),
         null,
         c<"m">(22738, 6863956126988702506L ^ var1),
         null,
         i3
      );
      j4 = b0;
      if (var1 >= 0L) {
         if (b0 == 0) {
            return;
         }

         j4 = xm.a<"m">(-1347300338228438186L, var1);
      }

      int l3 = j4;
      xm.a<"m">(++l3, -1316956078462507859L, var1);
   }

   @Flow
   private final void N(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity2.txt]
   }

   private static final boolean c() {
      long ix = a ^ 66123408885165L;
      long i1 = ix ^ 97374417405737L;
      int jx = (int)((ix ^ 97374417405737L) >>> 32);
      int k = (int)((ix ^ 97374417405737L) << 32 >>> 40);
      int l = (int)(i1 << 56 >>> 56);
      return g.h(jx, k, (byte)l);
   }

   private static final boolean d() {
      long ix = a ^ 90908780212149L;
      long i1 = ix ^ 59383967788337L;
      int jx = (int)((ix ^ 59383967788337L) >>> 32);
      int k = (int)((ix ^ 59383967788337L) << 32 >>> 40);
      int l = (int)(i1 << 56 >>> 56);
      return g.h(jx, k, (byte)l);
   }

   private static final boolean I() {
      long ix = a ^ 70962627053460L;
      long jx = ix ^ 46580469146406L;
      return g.i(jx);
   }

   private static final boolean j(mg var0) {
      long ix = a ^ 33131910719706L;
      Intrinsics.checkNotNullParameter(var0, b<"l">(11665, 2514242655257099370L ^ ix));
      return var0.j().w();
   }

   private static final boolean q(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 57465886978912L;
      long i2 = l1 ^ 83742023447175L;
      long j2 = l1 ^ 6265142237513L;
      long k2 = l1 ^ 82944733191775L;
      long l2 = l1 ^ 65531676679880L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[27];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Velocity2/1.txt>";
      int k1 = 2997 /* encrypted table #0, raw/blobs/Velocity2/0.txt */;
      char c0 = '8';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s5 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s5;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     d = new String[27];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int jx = 0;
                     String s = "\u0087Q\u00fa\f\u00e1\u00ab\u008e\u0013=\u00ad\u000f-{\u00cb\u00daP5n\u007fg7M}\u00de@\\\u0016\u0085P1N\u00ca\u00c9\u00a0\u0092\u0091w\u00d6\u00b0\u00f10\u00b7\u008c\u00f7}\u00d3\u0000\u00e4\u0082vb\u0082WW\u001e ^\u0011\u00d7'\u00dbh\u00f8$";
                     int k = "\u0087Q\u00fa\f\u00e1\u00ab\u008e\u0013=\u00ad\u000f-{\u00cb\u00daP5n\u007fg7M}\u00de@\\\u0016\u0085P1N\u00ca\u00c9\u00a0\u0092\u0091w\u00d6\u00b0\u00f10\u00b7\u008c\u00f7}\u00d3\u0000\u00e4\u0082vb\u0082WW\u001e ^\u0011\u00d7'\u00dbh\u00f8$"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    j = along;
                                    n = new Integer[10];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          Velocity2.class, b<"l">(32210, 3554463967273777055L ^ l1), b<"l">(24349, 302382288255014212L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Velocity2.class, b<"l">(19992, 747634004964426816L ^ l1), b<"l">(31845, 5503929879214028320L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Velocity2.class, b<"l">(31842, 805482123357156897L ^ l1), b<"l">(31144, 6528922762878252022L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Velocity2.class, b<"l">(9095, 2689970862883285458L ^ l1), b<"l">(27394, 3676412123873927508L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Velocity2.class, b<"l">(5333, 6706586325356551823L ^ l1), b<"l">(13429, 6452155736921488951L ^ l1), 0
                                       )
                                    };
                                    i = akproperty;
                                    g = new Velocity2(j2);
                                    I = SettingFactory.r(g, b<"l">(7824, 3104212248979576004L ^ l1), true, null, null, c<"m">(18353, 3036424619039756533L ^ l1), k2, null);
                                    fh fh = g;
                                    String s3 = b<"l">(14451, 1677280294993932832L ^ l1);
                                    Color color = Color.RED;
                                    Intrinsics.checkNotNullExpressionValue(Color.RED, b<"l">(25724, 4992390473021681184L ^ l1));
                                    R = SettingFactory.T(fh, s3, color, l2, null, Velocity2::c, 4, null);
                                    w = SettingFactory.i(
                                       g,
                                       i2,
                                       b<"l">(16375, 5002737380308923814L ^ l1),
                                       c<"m">(14037, 8970083579952423315L ^ l1),
                                       new IntRange(c<"m">(11063, 8879786492245048434L ^ l1), c<"m">(8671, 3616690018382739091L ^ l1)),
                                       null,
                                       Velocity2::d,
                                       c<"m">(15372, 8912297024400976716L ^ l1),
                                       null
                                    );
                                    Q = SettingFactory.r(g, b<"l">(22613, 5209271109576643091L ^ l1), true, null, null, c<"m">(32640, 8122553438570817741L ^ l1), k2, null);
                                    fh fhx = g;
                                    String s4 = b<"l">(6665, 6694284150386397257L ^ l1);
                                    Color color1 = Color.RED;
                                    Intrinsics.checkNotNullExpressionValue(Color.RED, b<"l">(13290, 4973788065539439021L ^ l1));
                                    Z = SettingFactory.T(fhx, s4, color1, l2, null, Velocity2::I, 4, null);
                                    Identifier identifier = Identifier.withDefaultNamespace(b<"l">(14740, 7631363625272488899L ^ l1));
                                    Intrinsics.checkNotNullExpressionValue(identifier, b<"l">(31601, 8749622479945593130L ^ l1));
                                    S = identifier;
                                    e = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00f8\u00a9\u00ff\u00a2\u009b\u0005|Q\u00aen4Z\u00c6\u00a0.\u00c6";
                                 k = "\u00f8\u00a9\u00ff\u00a2\u009b\u0005|Q\u00aen4Z\u00c6\u00a0.\u00c6".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s5;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "\u00ddd#\\\u000b\u0015Y8Wo\u00c5C\u00dc\u000b4\u0088\u00a9\u00ab\u00d9C\u00f8\u0097\u008a\u00e4L\u00fa\u00e7\u00164\u00ed20\u0010Bo\u00f8e\u0011O\u009a\u00f0\u009a)\u00b8\u0001B\u00a8g\u0018";
                  k1 = "\u00ddd#\\\u000b\u0015Y8Wo\u00c5C\u00dc\u000b4\u0088\u00a9\u00ab\u00d9C\u00f8\u0097\u008a\u00e4L\u00fa\u00e7\u00164\u00ed20\u0010Bo\u00f8e\u0011O\u009a\u00f0\u009a)\u00b8\u0001B\u00a8g\u0018"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31339;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r3", exception);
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
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/r3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10104;
      if (n[ix] == null) {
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
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r3", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/r3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
