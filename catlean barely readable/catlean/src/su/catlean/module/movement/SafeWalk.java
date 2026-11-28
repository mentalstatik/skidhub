package su.catlean.module.movement;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class SafeWalk extends Module {
   @NotNull
   public static final SafeWalk c;
   static final KProperty[] O;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final IntSetting j;
   @NotNull
   private static final FloatSetting D;
   @NotNull
   private static final FloatSetting n;
   @NotNull
   private static final IntSetting s;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final FloatSetting C;
   @NotNull
   private static final IntSetting e;
   @NotNull
   private static final IntSetting H;
   @NotNull
   private static final IntSetting g;
   private static final long a = xf.a(-1942653655846268874L, -463089283620810985L, MethodHandles.lookup().lookupClass()).a(191559149133540L);
   private static final String[] d;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;

   private SafeWalk(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 54916356043355L;
      super(b<"v">(26918, 6150999592979515755L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 80852366553861L;
      return (Boolean)I.p(this, ix, O[0]);
   }

   private final int M(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 58006553524210L;
      return ((Number)j.p(this, jx, O[1])).intValue();
   }

   private final float C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 5076953731243L;
      return ((Number)D.p(this, ix, O[2])).floatValue();
   }

   private final float b(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 129245900506407L;
      return ((Number)n.p(this, ix, O[3])).floatValue();
   }

   private final int N(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 138470055262044L;
      return ((Number)s.p(this, jx, O[4])).intValue();
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 84292021923355L;
      return (Boolean)G.p(this, ix, O[5]);
   }

   private final float L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 128469206719627L;
      return ((Number)C.p(this, ix, O[c<"g">(3306, 5306686736534851426L ^ var1)])).floatValue();
   }

   public final int S(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 51491053360924L;
      Module[] a_7 = xm.a<"m">(-4102392181233896818L, ix);

      try {
         int k = ((Number)e.p(this, jx, O[c<"g">(19651, 8885340830361486534L ^ ix)])).intValue();
         if (xm.a<"m">(-4092875788345904856L, ix) == 0) {
            xm.a<"m">(new Module[2], -4059321703406192716L, ix);
         }

         return k;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4043545452658481581L, ix);
      }
   }

   public final int i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 122402337445702L;
      Module[] a_7 = xm.a<"m">(-4086135350151302444L, var1);
      int k = ((Number)H.p(this, ix, O[c<"g">(12064, 5120782042886989667L ^ var1)])).intValue();
      if (a_7 != null) {
         int jx = xm.a<"m">(-4077606351986069134L, var1);
         xm.a<"m">(++jx, -4063028926301319543L, var1);
      }

      return k;
   }

   private final int h(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 64164071815271L;
      return ((Number)g.p(this, ix, O[c<"g">(3736, 8789074408040180222L ^ var1)])).intValue();
   }

   @Flow
   private final void D(PlayerUpdateEvent var1) {
      long ix = a ^ 101156879511040L;
      long jx = ix ^ 68820344254590L;
      long j2 = ix ^ 13951073923203L;
      int k = (int)((ix ^ 13951073923203L) >>> 48);
      int l = (int)((ix ^ 13951073923203L) << 16 >>> 32);
      int i1 = (int)(j2 << 48 >>> 48);
      long j1 = ix ^ 4551969990263L;
      long k1 = ix ^ 75196944216023L;
      int l1 = (int)((ix ^ 40919565920376L) >>> 32);
      int i2 = (int)((ix ^ 40919565920376L) << 32 >>> 32);
      Module[] a_7 = xm.a<"m">(8704372332031708499L, ix);

      try {
         if (!ClientSettings.u.l(k1)) {
            return;
         }
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, 8664701772900505998L, ix);
      }

      BlockPos blockpos1 = this.v((short)k, l, (short)i1);

      BlockPos blockpos3;
      try {
         label43: {
            if (a_7 == null) {
               blockpos3 = blockpos1;
               if (blockpos1 != null) {
                  break label43;
               }
            }

            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8664701772900505998L, ix);
      }

      BlockPos blockpos2 = blockpos3;
      boolean flag = false;
      blockpos3 = blockpos2.below();
      Intrinsics.checkNotNullExpressionValue(blockpos3, b<"v">(7879, 447984862716827260L ^ ix));
      BlockPos blockpos = blockpos3;
      Vec3 vec3 = n0.V(l1, blockpos, i2);
      n8.D.v(v1.C.x(vec3, j1).A(nr.FORCE), jx, 0);
   }

   @Flow(
      priority = -10
   )
   private final void k(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SafeWalk.txt]
   }

   private final BlockPos v(short param1, int param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SafeWalk.txt]
   }

   private final double n(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      int jx = (int)((ix ^ 74278685375281L) >>> 48);
      long k = (ix ^ 74278685375281L) << 16 >>> 16;
      long l = ix ^ 64735271017670L;
      long i1 = ix ^ 83503545731402L;

      try {
         if (kk.Q.e() < this.N((short)jx, k) * c<"g">(5917, 3123418745387094876L ^ ix)) {
            return 0.2873 * this.b(i1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8379490779783927289L, ix);
      }

      return 0.2873 * this.C(l);
   }

   private static final boolean U() {
      long ix = a ^ 57707488533571L;
      long jx = ix ^ 48483178487188L;
      Module[] a_7 = xm.a<"m">(760911493624069904L, ix);

      try {
         boolean flag = ClientSettings.u.l(jx);
         if (a_7 != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 755580158519995341L, ix);
      }

      return false;
   }

   private static final boolean s() {
      long ix = a ^ 18019443163913L;
      long jx = ix ^ 8827071693534L;
      Module[] a_7 = xm.a<"m">(-7654596647176773542L, ix);

      try {
         boolean flag = ClientSettings.u.l(jx);
         if (a_7 != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7694830723698363257L, ix);
      }

      return false;
   }

   private static final boolean x() {
      long ix = a ^ 53832584207360L;
      long jx = ix ^ 44606137064919L;
      Module[] a_7 = xm.a<"m">(-3833609532082438317L, ix);

      try {
         boolean flag = ClientSettings.u.l(jx);
         if (a_7 != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3873279644501333106L, ix);
      }

      return false;
   }

   private static final boolean m() {
      long ix = a ^ 103240203796657L;
      long jx = ix ^ 76421281595750L;
      Module[] a_7 = xm.a<"m">(6232178561031021538L, ix);

      try {
         boolean flag = ClientSettings.u.l(jx);
         if (a_7 != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6236981631800620863L, ix);
      }

      return false;
   }

   private static final boolean k() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SafeWalk.txt]
   }

   static {
      long l1 = a ^ 37388849352833L;
      long i2 = l1 ^ 35316451132703L;
      long j2 = l1 ^ 42165437653950L;
      long k2 = l1 ^ 74356038910298L;
      long l2 = l1 ^ 43187612854727L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[35];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/SafeWalk/2.txt>";
      int k1 = 4159 /* encrypted table #0, raw/blobs/SafeWalk/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     d = astring;
                     h = new String[35];
                     q = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[20];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/SafeWalk/3.txt>";
                     int k = 606 /* encrypted table #1, raw/blobs/SafeWalk/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l3, b0).getBytes("ISO-8859-1");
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
                                    o = along;
                                    p = new Integer[20];
                                    KProperty[] akproperty = new KProperty[c<"g">(22455, 7747362005791350527L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(20631, 7593011700205446836L ^ l1), b<"v">(17686, 4345944197119275822L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(20475, 4650530364791323084L ^ l1), b<"v">(5703, 4988220282508222570L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(7446, 9060351819405536034L ^ l1), b<"v">(26863, 1770969686940606152L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(13052, 8100490602913203420L ^ l1), b<"v">(1949, 1145034346309824950L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(25819, 629423712146313983L ^ l1), b<"v">(5332, 2504815256400863994L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(26394, 5180465551447019814L ^ l1), b<"v">(3219, 9110257276983261862L ^ l1), 0
                                    );
                                    akproperty[c<"g">(5127, 7996665667586252101L ^ l1)] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(26595, 1157602275353743836L ^ l1), b<"v">(15998, 5776535845387569262L ^ l1), 0
                                    );
                                    akproperty[c<"g">(8166, 7213069750669498025L ^ l1)] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(30140, 5800086654270456714L ^ l1), b<"v">(17842, 9170478366543377312L ^ l1), 0
                                    );
                                    akproperty[c<"g">(13984, 1217606997575991291L ^ l1)] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(22623, 1006645100475248243L ^ l1), b<"v">(6606, 2271305415762128883L ^ l1), 0
                                    );
                                    akproperty[c<"g">(29709, 6474610835955268938L ^ l1)] = new PropertyReference1Impl(
                                       SafeWalk.class, b<"v">(24570, 6915806629453261279L ^ l1), b<"v">(10483, 7546363737664003794L ^ l1), 0
                                    );
                                    O = akproperty;
                                    c = new SafeWalk(k2);
                                    I = SettingFactory.r(c, b<"v">(29164, 1189559925613742037L ^ l1), false, null, null, c<"g">(32021, 1350325218900096095L ^ l1), l2, null);
                                    j = SettingFactory.i(
                                       c,
                                       i2,
                                       b<"v">(14362, 795744941283020329L ^ l1),
                                       c<"g">(6049, 7531228735201664746L ^ l1),
                                       new IntRange(0, c<"g">(21913, 2626227154546891991L ^ l1)),
                                       null,
                                       null,
                                       c<"g">(9050, 6062936575155038722L ^ l1),
                                       null
                                    );
                                    D = SettingFactory.H(
                                       c,
                                       b<"v">(26656, 4152017488800505374L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       null,
                                       SafeWalk::U,
                                       c<"g">(12064, 5120829355296876133L ^ l1),
                                       null,
                                       j2
                                    );
                                    n = SettingFactory.H(
                                       c,
                                       b<"v">(9950, 7180316498688970990L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       null,
                                       SafeWalk::s,
                                       c<"g">(12064, 5120829355296876133L ^ l1),
                                       null,
                                       j2
                                    );
                                    s = SettingFactory.i(
                                       c,
                                       i2,
                                       b<"v">(5869, 5581390579493937349L ^ l1),
                                       c<"g">(29659, 708494433091828383L ^ l1),
                                       new IntRange(1, c<"g">(15562, 4526343145346594192L ^ l1)),
                                       null,
                                       SafeWalk::x,
                                       c<"g">(12064, 5120829355296876133L ^ l1),
                                       null
                                    );
                                    G = SettingFactory.r(c, b<"v">(7261, 9206539293473188475L ^ l1), false, null, SafeWalk::m, 4, l2, null);
                                    C = SettingFactory.H(
                                       c,
                                       b<"v">(2934, 2319318446926904660L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(1.0F, 10.0F),
                                       null,
                                       SafeWalk::k,
                                       c<"g">(12064, 5120829355296876133L ^ l1),
                                       null,
                                       j2
                                    );
                                    e = SettingFactory.i(
                                       c,
                                       i2,
                                       b<"v">(25635, 2272920604522074642L ^ l1),
                                       3,
                                       new IntRange(1, 3),
                                       null,
                                       null,
                                       c<"g">(15144, 7681864700223877742L ^ l1),
                                       null
                                    );
                                    H = SettingFactory.i(
                                       c,
                                       i2,
                                       b<"v">(15818, 6405844339699420133L ^ l1),
                                       3,
                                       new IntRange(1, 3),
                                       null,
                                       null,
                                       c<"g">(15144, 7681864700223877742L ^ l1),
                                       null
                                    );
                                    g = SettingFactory.i(
                                       c,
                                       i2,
                                       b<"v">(30865, 5474374579508825787L ^ l1),
                                       c<"g">(418, 8170618385229891810L ^ l1),
                                       new IntRange(c<"g">(29659, 708494433091828383L ^ l1), c<"g">(21460, 9079600665018538648L ^ l1)),
                                       null,
                                       null,
                                       c<"g">(15144, 7681864700223877742L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00a5\u00ed)wJc\u00a5\u009b\u00e0\u00c3\u00fe\u0005\u0083\u00fd?C";
                                 k = "\u00a5\u00ed)wJc\u00a5\u009b\u00e0\u00c3\u00fe\u0005\u0083\u00fd?C".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "\u00f1}*\u0090\u00c0\u00b1\u0098\u00da\t\u00da\u0001U>n\u00cf\u009b\u00cb\u00f9\u00a2{\u00d4\u00f2\u00d0d(\u00b6\u00f5T\u0098#x\u00ed\u0000\u00f6E\u00ff\u00962\u008d\u00b11Q\u00d8\u00aa\u009d\u00d6\u00b5\u00fbe\b\u00dc\u0087&\u00c7\u00cdD\u00b0\u001fw C\u00d1\u00e9\u00b3\u00c2";
                  k1 = "\u00f1}*\u0090\u00c0\u00b1\u0098\u00da\t\u00da\u0001U>n\u00cf\u009b\u00cb\u00f9\u00a2{\u00d4\u00f2\u00d0d(\u00b6\u00f5T\u0098#x\u00ed\u0000\u00f6E\u00ff\u00962\u008d\u00b11Q\u00d8\u00aa\u009d\u00d6\u00b5\u00fbe\b\u00dc\u0087&\u00c7\u00cdD\u00b0\u001fw C\u00d1\u00e9\u00b3\u00c2"
                     .length();
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29078;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b2", exception);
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
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/b2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3822;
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
         long jx = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b2", exception);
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
         throw new RuntimeException("su/catlean/b2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
