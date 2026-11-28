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
import kotlin.reflect.KProperty;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class AutoFirework extends Module {
   @NotNull
   public static final AutoFirework J;
   static final KProperty[] d;
   @NotNull
   private static final EnumSetting V;
   @NotNull
   private static final KeybindSetting U;
   @NotNull
   private static final KeybindSetting G;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final EnumSetting g;
   @NotNull
   private static final EnumSetting s;
   @NotNull
   private static final EnumSetting v;
   @NotNull
   private static final BoolSetting R;
   private static boolean M;
   private static boolean u;
   private static int e;
   @NotNull
   private static final Item[] I;
   private static String B;
   private static final long a = xf.a(-7382536344099940695L, -3271371602815023191L, MethodHandles.lookup().lookupClass()).a(273053030556098L);
   private static final String[] c;
   private static final String[] h;
   private static final Map j = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;

   private AutoFirework(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 23246897945858L;
      super(b<"y">(8311, 673367017044238768L ^ ix), SubCategories.J(), null, jx, 4, null);
   }

   private final fx a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 17737239601846L;
      return (fx)V.p(this, ix, d[0]);
   }

   private final Keybind m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 121827512941005L;
      return (dd)U.p(this, ix, d[1]);
   }

   private final Keybind I(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 21557272558488L;
      return (dd)G.p(this, jx, d[2]);
   }

   private final boolean H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 60338659484109L;
      return (Boolean)i.p(this, ix, d[3]);
   }

   private final i6 G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 71134141516190L;
      return (i6)g.p(this, ix, d[4]);
   }

   private final nz r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 47173581137830L;
      return (nz)s.p(this, ix, d[5]);
   }

   private final np X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 132890034001645L;
      return (np)v.p(this, ix, d[c<"u">(8357, 2266255025360308058L ^ var1)]);
   }

   private final boolean Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 28955236842002L;
      return (Boolean)R.p(this, ix, d[c<"u">(31032, 2832691137731342894L ^ var1)]);
   }

   public final boolean M() {
      return M;
   }

   public final void k(boolean var1) {
      M = var1;
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   @Flow
   private final void U(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   @Flow
   private final void u(AfterSendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   @Flow
   private final void u(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private final void L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 48424561788856L;
      mt.U(mt.h, 0, (byte)c<"u">(8177, 8382156119535597121L ^ var1), false, AutoFirework::U, 5, ix, null);
   }

   public final int N(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private final int J(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private final void k(boolean var1, long var2, boolean var4) {
      var2 = a ^ var2;
      long ix = var2 ^ 76265741218431L;
      mt.U(mt.h, 0, (byte)c<"u">(3015, 240887617750276005L ^ var2), false, AutoFirework::a, 5, ix, null);
   }

   static void T(long param0, jr param2, boolean param3, boolean param4, int param5, Object param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private final void L(long param1, int param3, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private final void A(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 109521642973680L;
      mt.U(mt.h, -1, (byte)c<"u">(3015, 240917041790159914L ^ var1), false, AutoFirework::V, 4, ix, null);
   }

   private static final boolean Y() {
      long ix = a ^ 71429511988188L;
      long jx = ix ^ 25819302850702L;

      try {
         if (J.a(jx) == fx.BIND) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1570889182039751498L, ix);
      }

      return false;
   }

   private static final boolean T() {
      long ix = a ^ 8675243543424L;
      long jx = ix ^ 88436063140050L;

      try {
         if (J.a(jx) == fx.BIND) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2130392248607879958L, ix);
      }

      return false;
   }

   private static final boolean f() {
      long ix = a ^ 87802914689917L;
      long jx = ix ^ 26758877667375L;

      try {
         if (J.a(jx) == fx.BIND) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 391219768788626411L, ix);
      }

      return false;
   }

   private static final boolean v() {
      long ix = a ^ 1587843925952L;
      long jx = ix ^ 95643791013010L;

      try {
         if (J.a(jx) == fx.BIND) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3327972228052254890L, ix);
      }

      return false;
   }

   private static final boolean O() {
      long ix = a ^ 37858374217609L;
      long jx = ix ^ 129621745851611L;

      try {
         if (J.a(jx) == fx.BIND) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4150500243545888543L, ix);
      }

      return false;
   }

   private static final void U() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private static final void a(boolean param0, boolean param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   private static final void V() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFirework.txt]
   }

   static {
      long l1 = a ^ 88774412448195L;
      long j5 = l1 ^ 98546956562546L;
      int i2 = (int)((l1 ^ 98546956562546L) >>> 32);
      int j2 = (int)((l1 ^ 98546956562546L) << 32 >>> 48);
      int k2 = (int)(j5 << 48 >>> 48);
      long l2 = l1 ^ 66110024275726L;
      long i3 = l1 ^ 30762033788104L;
      long j3 = l1 ^ 122424062380205L;
      j5 = l1 ^ 23961051172673L;
      int k3 = (int)((l1 ^ 23961051172673L) >>> 32);
      int l3 = (int)((l1 ^ 23961051172673L) << 32 >>> 48);
      int i4 = (int)(j5 << 48 >>> 48);
      xm.a<"m">("tKfy6", -1859134774308442766L, l1);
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
      String s1 = "<encrypted string table #2 — raw/blobs/AutoFirework/2.txt>";
      int k1 = 5910 /* encrypted table #0, raw/blobs/AutoFirework/0.txt */;
      char c0 = '(';
      int j4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j4, j4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j4 += c0) >= k1) {
                     c = astring;
                     h = new String[42];
                     p = new HashMap(13);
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
                     String sx = "<encrypted string table #3 — raw/blobs/AutoFirework/3.txt>";
                     int k = 651 /* encrypted table #1, raw/blobs/AutoFirework/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k4 = jx++;
                        long l4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l4;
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
                           long i5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k4] = i5;
                                 if (b0 >= k) {
                                    n = along;
                                    o = new Integer[20];
                                    KProperty[] akproperty = new KProperty[c<"u">(22144, 1462848126590177470L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(31988, 7008880103716840823L ^ l1), b<"y">(5462, 7540325084997520588L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(30004, 5133397479560539305L ^ l1), b<"y">(24391, 83724872399242971L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(9986, 8660429851179859601L ^ l1), b<"y">(18848, 675292325596450828L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(4164, 848511285829208521L ^ l1), b<"y">(2494, 1839546189785403423L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(25252, 5457328342694132518L ^ l1), b<"y">(30814, 774591158622347723L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(20819, 7485305174988310741L ^ l1), b<"y">(31164, 2432320657612562482L ^ l1), 0
                                    );
                                    akproperty[c<"u">(8357, 2266294028254127773L ^ l1)] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(13620, 454234015293385898L ^ l1), b<"y">(29498, 6095388542545586849L ^ l1), 0
                                    );
                                    akproperty[c<"u">(31032, 2832759238628441878L ^ l1)] = new PropertyReference1Impl(
                                       AutoFirework.class, b<"y">(20255, 6735506183876007565L ^ l1), b<"y">(29785, 3262002861939453405L ^ l1), 0
                                    );
                                    d = akproperty;
                                    J = new AutoFirework(k3, (short)l3, i4);
                                    V = SettingFactory.P(
                                       J, b<"y">(1570, 8375049891717488519L ^ l1), fx.ENABLE, i3, null, null, c<"u">(32622, 1967123525259131201L ^ l1), null
                                    );
                                    U = SettingFactory.B(
                                       i2,
                                       J,
                                       b<"y">(13063, 5189019968350890663L ^ l1),
                                       new Keybind(0, l2, false, false, c<"u">(31032, 2832759238628441878L ^ l1), null),
                                       (char)j2,
                                       null,
                                       AutoFirework::Y,
                                       4,
                                       (short)k2,
                                       null
                                    );
                                    G = SettingFactory.B(
                                       i2,
                                       J,
                                       b<"y">(18662, 2771868867543322991L ^ l1),
                                       new Keybind(0, l2, false, false, c<"u">(31032, 2832759238628441878L ^ l1), null),
                                       (char)j2,
                                       null,
                                       AutoFirework::T,
                                       4,
                                       (short)k2,
                                       null
                                    );
                                    i = SettingFactory.r(J, b<"y">(25901, 4145286831643327669L ^ l1), false, null, AutoFirework::f, 4, j3, null);
                                    g = SettingFactory.P(J, b<"y">(18381, 7194836978251685450L ^ l1), i6.SILENT, i3, null, AutoFirework::v, 4, null);
                                    s = SettingFactory.P(J, b<"y">(5826, 8665159053958745939L ^ l1), nz.ALT, i3, null, null, c<"u">(29573, 7445061341598676406L ^ l1), null);
                                    v = SettingFactory.P(
                                       J, b<"y">(27690, 7290686289564759486L ^ l1), np.DEFAULT, i3, null, null, c<"u">(29573, 7445061341598676406L ^ l1), null
                                    );
                                    R = SettingFactory.r(J, b<"y">(24408, 4661185045893564159L ^ l1), false, null, AutoFirework::O, 4, j3, null);
                                    Item[] aitem = new Item[c<"u">(8357, 2266294028254127773L ^ l1)];
                                    Item item = Items.NETHERITE_CHESTPLATE;
                                    Intrinsics.checkNotNullExpressionValue(Items.NETHERITE_CHESTPLATE, b<"y">(22841, 2881055074734784672L ^ l1));
                                    aitem[0] = item;
                                    Item item1 = Items.DIAMOND_CHESTPLATE;
                                    Intrinsics.checkNotNullExpressionValue(Items.DIAMOND_CHESTPLATE, b<"y">(2158, 5685052068134097390L ^ l1));
                                    aitem[1] = item1;
                                    Item item2 = Items.CHAINMAIL_CHESTPLATE;
                                    Intrinsics.checkNotNullExpressionValue(Items.CHAINMAIL_CHESTPLATE, b<"y">(7976, 8968839141224154791L ^ l1));
                                    aitem[2] = item2;
                                    Item item3 = Items.IRON_CHESTPLATE;
                                    Intrinsics.checkNotNullExpressionValue(Items.IRON_CHESTPLATE, b<"y">(7479, 4597899746645116065L ^ l1));
                                    aitem[3] = item3;
                                    Item item4 = Items.GOLDEN_CHESTPLATE;
                                    Intrinsics.checkNotNullExpressionValue(Items.GOLDEN_CHESTPLATE, b<"y">(10775, 5690019243300696978L ^ l1));
                                    aitem[4] = item4;
                                    Item item5 = Items.LEATHER_CHESTPLATE;
                                    Intrinsics.checkNotNullExpressionValue(Items.LEATHER_CHESTPLATE, b<"y">(11766, 1280076872576250982L ^ l1));
                                    aitem[5] = item5;
                                    I = aitem;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = i5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u008f\u0005\u00d5\u008bO&\u0093\u00b3$\u009d\u007f\u00c9\\\u00b3dZ";
                                 k = "\u008f\u0005\u00d5\u008bO&\u0093\u00b3$\u009d\u007f\u00c9\\\u00b3dZ".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = jx++;
                           l4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j4 += c0) < k1) {
                     c0 = s1.charAt(j4);
                     continue label54;
                  }

                  s1 = "N|\u009f=\u00a0\u0010\u00c2U\u00ec\u00ffZ\u00ferO\u009d\u00b6gydz\n\u00d5\r\u00aa\u00f4\u000b3\u00c3\u00b8\u000b\u00fa^-y\u009a\u00fe/\u00aaI\u00b0\u00cf\u00b7\u00a1\u00fb\u00e0\u00cb\u001am\u00aa\u00eav`\u0080<\u0090\u0080 \u00e2\u00cc\u00e3\u00ebH4\u00f9W|x\u00864\u007f4E\u00df\u00a3F\u00e9\u00eep\u000e\u00a9\u00be\u00e5\u00b1h>\u00das\u008d(";
                  k1 = "N|\u009f=\u00a0\u0010\u00c2U\u00ec\u00ffZ\u00ferO\u009d\u00b6gydz\n\u00d5\r\u00aa\u00f4\u000b3\u00c3\u00b8\u000b\u00fa^-y\u009a\u00fe/\u00aaI\u00b0\u00cf\u00b7\u00a1\u00fb\u00e0\u00cb\u001am\u00aa\u00eav`\u0080<\u0090\u0080 \u00e2\u00cc\u00e3\u00ebH4\u00f9W|x\u00864\u007f4E\u00df\u00a3F\u00e9\u00eep\u000e\u00a9\u00be\u00e5\u00b1h>\u00das\u008d("
                     .length();
                  c0 = '8';
                  j4 = -1;
            }

            s2 = s1.substring(++j4, j4 + c0);
            b1 = 0;
         }
      }
   }

   public static void o(String var0) {
      B = var0;
   }

   public static String S() {
      return B;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32586;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jr", exception);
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
         throw new RuntimeException("su/catlean/jr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24816;
      if (o[ix] == null) {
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
         long jx = n[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jr", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         o[ix] = k;
      }

      return o[ix];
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
         throw new RuntimeException("su/catlean/jr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
