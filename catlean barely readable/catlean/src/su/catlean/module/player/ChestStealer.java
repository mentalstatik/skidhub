package su.catlean.module.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import su.catlean.config.r;
import su.catlean.config.wx;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.render.w0;
import su.catlean.setting.ItemList;

public final class ChestStealer extends Module {
   @NotNull
   public static final ChestStealer a;
   static final KProperty[] X;
   @NotNull
   private static final ButtonSetting M;
   @NotNull
   private static final ItemListSetting H;
   @NotNull
   private static final IntSetting Q;
   @NotNull
   private static final IntSetting F;
   @NotNull
   private static final EnumSetting W;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final ii u;
   private static boolean i;
   private static int y;
   private static final long c = xf.a(6408060156010736710L, 1677880663359576258L, MethodHandles.lookup().lookupClass()).a(50652431812169L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map n;

   private ChestStealer(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 31136211912283L;
      super(b<"i">(20276, 6736110993151216390L ^ var1), SubCategories.J(), null, ix, 4, null);
   }

   private final CallbackPayload v(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 49669534214519L;
      return (cr)M.p(this, ix, X[0]);
   }

   private final void i(CallbackPayload var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 126738979043988L;
      M.E(this, ix, X[0], var1);
   }

   /** @deprecated */
   private static void S() {
   }

   private final ItemList O(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 89602121176312L;
      return (s4)H.p(this, ix, X[1]);
   }

   private final void V(long var1, s4 var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 123225166997229L;
      H.E(this, ix, X[1], var3);
   }

   private final int q(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 43194344344160L;
      return ((Number)Q.p(this, ix, X[2])).intValue();
   }

   private final void u(int var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 60413335454885L;
      Q.E(this, ix, X[2], var1);
   }

   private final int V(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 49917763174009L;
      return ((Number)F.p(this, ix, X[3])).intValue();
   }

   private final void J(long var1, int var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 104609245906277L;
      F.E(this, ix, X[3], var3);
   }

   private final c9 r(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 25299172923448L;
      return (c9)W.p(this, ix, X[4]);
   }

   private final int m(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 76754970086770L;
      return ((Number)t.p(this, ix, X[5])).intValue();
   }

   private final boolean c(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ c;
      long jx = ix ^ 99086487546447L;
      return (Boolean)o.p(this, jx, X[c<"x">(11702, 209814463097404532L ^ ix)]);
   }

   @Flow
   private final void m(PlayerUpdateEvent var1) {
      long ix = c ^ 4389184787626L;
      long jx = (ix ^ 28158884390849L) >>> 16;
      int k = (int)((ix ^ 28158884390849L) << 48 >>> 48);
      long l = ix ^ 18315554706866L;
      long i1 = ix ^ 65609466992265L;
      long j1 = ix ^ 15491650895186L;
      long k1 = ix ^ 115685824166711L;
      long l1 = ix ^ 108961734053678L;
      int i2 = xm.a<"m">(2383501406377996514L, ix);

      label60: {
         int i3;
         label55: {
            try {
               i3 = y;
               if (i2 != 0) {
                  break label55;
               }

               if (y > 0) {
                  break label60;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 2424402223195399387L, ix);
            }

            i3 = un.W.a().v(l).t().isEmpty();
         }

         label46: {
            try {
               if (i2 != 0) {
                  break label46;
               }

               if (i3 != 0) {
                  return;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 2424402223195399387L, ix);
            }

            i3 = 0;
         }

         int l2 = i3;
         AbstractContainerMenu abstractcontainermenu = lz.l(i1).containerMenu;
         Intrinsics.checkNotNullExpressionValue(abstractcontainermenu, b<"i">(3324, 8821779587349663141L ^ ix));
         Iterator iterator1 = this.T(abstractcontainermenu, jx, (char)k).iterator();
         Intrinsics.checkNotNullExpressionValue(iterator1, b<"i">(29657, 3327375759626384004L ^ ix));
         Iterator iterator = iterator1;

         label35:
         while (iterator.hasNext()) {
            Object object = iterator.next();
            Intrinsics.checkNotNullExpressionValue(object, b<"i">(9253, 511894932847814015L ^ ix));
            int k2 = ((Number)object).intValue();
            y6.V(j1, k2, 0, null, false, c<"x">(5689, 9108840577491705076L ^ ix), null);
            l2++;

            while (l2 >= this.V(k1)) {
               if (i2 == 0) {
                  break label35;
               }
            }
         }

         y = this.q(l1);
         return;
      }

      int j2 = y;
      y = j2 + -1;
   }

   private final int s(long param1, Item param3, AbstractContainerMenu param4, IntRange param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestStealer.txt]
   }

   private final IntRange N(long var1, int var3) {
      var1 = c ^ var1;

      try {
         switch (var3) {
            case 46:
               return new IntRange(c<"x">(13159, 184595577802593507L ^ var1), c<"x">(20731, 6575928177218221933L ^ var1));
            case 63:
               return new IntRange(0, c<"x">(26216, 8708301236149895665L ^ var1));
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8288222638792636028L, var1);
      }

      return new IntRange(0, c<"x">(11385, 600541591500491772L ^ var1));
   }

   private final IntRange Z(int var1, int var2, int var3) {
      long ix = ((long)var2 << 32 | (long)var3 << 32 >>> 32) ^ c;

      try {
         switch (var1) {
            case 46:
               return new IntRange(c<"x">(14343, 7232746483479413262L ^ ix), c<"x">(30498, 5687599958486469936L ^ ix));
            case 63:
               return new IntRange(c<"x">(7099, 5758378075164975541L ^ ix), c<"x">(7471, 3965115911326934830L ^ ix));
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7968182760994892779L, ix);
      }

      return new IntRange(c<"x">(3543, 160481013208496081L ^ ix), c<"x">(28486, 7008993374134949207L ^ ix));
   }

   private final ArrayList T(AbstractContainerMenu param1, long param2, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestStealer.txt]
   }

   @Flow
   private final void j(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestStealer.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestStealer.txt]
   @NotNull
   public final wx y(@NotNull String var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 62811583798451L;
      long jx = var2 ^ 97629664721982L;
      int i1 = xm.a<"m">(-6113100563671975208L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"i">(1435, 7706364504932175594L ^ var2));
      int k = i1;
      Map map = new LinkedHashMap();
      int l = c<"x">(14343, 7232645854696126714L ^ var2);

      while (true) {
         if (l < c<"x">(28481, 3988418713348829111L ^ var2)) {
            map.put(l - c<"x">(14343, 7232645854696126714L ^ var2), ((Slot)lz.l(ix).containerMenu.slots.get(l)).getItem().getItem());
            l++;
            if (k == 0) {
               continue;
            }
         }

         do {
            if (var2 > 0L) {
               return new wx(var1, jx, map);
            }

            l++;
         } while (k == 0);
      }
   }

   private final void v(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestStealer.txt]
   }

   private static final Unit C() {
      long ix = c ^ 46212541017945L;
      long jx = ix ^ 19304723774868L;
      ClickGuiScreen.C.M(new w0(jx));
      return Unit.INSTANCE;
   }

   private static final boolean G() {
      long ix = c ^ 34663408687785L;
      long jx = ix ^ 87034847581045L;

      try {
         if (a.r(jx) != c9.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5789895735317157160L, ix);
      }

      return false;
   }

   private static final boolean h() {
      long ix = c ^ 6295698431475L;
      long jx = ix ^ 93557303759919L;

      try {
         if (a.r(jx) != c9.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6270080789025116798L, ix);
      }

      return false;
   }

   static {
      long l1 = c ^ 136695189580543L;
      long i2 = l1 ^ 67003131283506L;
      long j2 = l1 ^ 44094488645151L;
      long k2 = l1 ^ 27422694566595L;
      long l2 = l1 ^ 53122560315172L;
      long i3 = l1 ^ 135528265616638L;
      long j3 = l1 ^ 9589826083907L;
      long k3 = l1 ^ 17460803252379L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[31];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ChestStealer/2.txt>";
      int k1 = 4857 /* encrypted table #0, raw/blobs/ChestStealer/0.txt */;
      char c0 = ' ';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         int k4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k4) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     d = astring;
                     e = new String[31];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[32];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/ChestStealer/3.txt>";
                     int k = 1006 /* encrypted table #1, raw/blobs/ChestStealer/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k4 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k4] = j4;
                                 if (b0 >= k) {
                                    h = along;
                                    j = new Integer[32];
                                    KProperty[] akproperty = new KProperty[c<"x">(629, 4648700339881637605L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       ChestStealer.class, b<"i">(25688, 2413399586963184448L ^ l1), b<"i">(22085, 6887205537410771270L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       ChestStealer.class, b<"i">(24317, 5279886260112712168L ^ l1), b<"i">(26249, 5868151115904276866L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       ChestStealer.class, b<"i">(11817, 2709184323654914340L ^ l1), b<"i">(30503, 7173827544684578874L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       ChestStealer.class, b<"i">(18213, 1553162182212352057L ^ l1), b<"i">(12468, 6269563745980059554L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ChestStealer.class, b<"i">(25466, 8057905325408017533L ^ l1), b<"i">(12874, 5126023699468782941L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ChestStealer.class, b<"i">(31959, 4084022981706367943L ^ l1), b<"i">(32281, 1083911548020605215L ^ l1), 0
                                    );
                                    akproperty[c<"x">(29738, 8925018196252065982L ^ l1)] = new PropertyReference1Impl(
                                       ChestStealer.class, b<"i">(24430, 1326178734035066990L ^ l1), b<"i">(15794, 6424655302488949416L ^ l1), 0
                                    );
                                    X = akproperty;
                                    a = new ChestStealer(l2);
                                    M = SettingFactory.D(a, b<"i">(25689, 4846535849311361884L ^ l1), ChestStealer::C, null, null, c<"x">(554, 305382301383554740L ^ l1), k2, null);
                                    H = SettingFactory.h(
                                       a,
                                       b<"i">(7087, 159910600858412193L ^ l1),
                                       new ItemList(null, 1, null, i2),
                                       j2,
                                       null,
                                       null,
                                       c<"x">(3571, 136571133379115365L ^ l1),
                                       null
                                    );
                                    Q = SettingFactory.i(
                                       a,
                                       j3,
                                       b<"i">(2194, 6111308398639986584L ^ l1),
                                       0,
                                       new IntRange(0, c<"x">(1217, 4402007224262848606L ^ l1)),
                                       null,
                                       null,
                                       c<"x">(22253, 2241026368021093L ^ l1),
                                       null
                                    );
                                    F = SettingFactory.i(
                                       a,
                                       j3,
                                       b<"i">(29625, 3075477931989814459L ^ l1),
                                       1,
                                       new IntRange(1, 3),
                                       null,
                                       null,
                                       c<"x">(23475, 3494717810423312182L ^ l1),
                                       null
                                    );
                                    W = SettingFactory.P(a, b<"i">(3344, 5782961315084808706L ^ l1), c9.OFF, i3, null, null, c<"x">(3571, 136571133379115365L ^ l1), null);
                                    t = SettingFactory.i(
                                       a,
                                       j3,
                                       b<"i">(9883, 999134979998128538L ^ l1),
                                       c<"x">(22476, 3505353889643799370L ^ l1),
                                       new IntRange(0, c<"x">(22600, 2485385644765031631L ^ l1)),
                                       null,
                                       ChestStealer::G,
                                       c<"x">(23130, 1627110839721635550L ^ l1),
                                       null
                                    );
                                    o = SettingFactory.r(a, b<"i">(24394, 5319501402318856259L ^ l1), false, null, ChestStealer::h, 4, k3, null);
                                    u = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0098\u00e8-\u0007\u00cc\u00fb\u00a2u\u00c4Uk/\u00ff\u0003\u0087U";
                                 k = "\u0098\u00e8-\u0007\u00cc\u00fb\u00a2u\u00c4Uk/\u00ff\u0003\u0087U".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "E\u00a9\u00bc\u00bb\u009b\u00a8\u0082\u008e\u00e83\u0000\u0018j\u00a1\u00cd\u00984(\u00d1\u00bdsFe\u00c9;x\u009by0\u00f3\u0094\u0083\u00d7\u008e,\u00a8ef\u00e8\u0014\u0010\u00f2g\u00be\u00e4\u00bf\u00f8\u00c3$O\u007f\u0096\u00e9\u00d5\u00a2\u00ff[";
                  k1 = "E\u00a9\u00bc\u00bb\u009b\u00a8\u0082\u008e\u00e83\u0000\u0018j\u00a1\u00cd\u00984(\u00d1\u00bdsFe\u00c9;x\u009by0\u00f3\u0094\u0083\u00d7\u008e,\u00a8ef\u00e8\u0014\u0010\u00f2g\u00be\u00e4\u00bf\u00f8\u00c3$O\u007f\u0096\u00e9\u00d5\u00a2\u00ff["
                     .length();
                  c0 = '(';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            k4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25080;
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
            throw new RuntimeException("su/catlean/jl", exception);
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
         throw new RuntimeException("su/catlean/jl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10870;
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
            throw new RuntimeException("su/catlean/jl", exception);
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
         throw new RuntimeException("su/catlean/jl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
