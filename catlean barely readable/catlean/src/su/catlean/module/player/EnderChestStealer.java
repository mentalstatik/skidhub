package su.catlean.module.player;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.enums.h;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.setting.ItemList;

public final class EnderChestStealer extends Module {
   @NotNull
   public static final EnderChestStealer c;
   static final KProperty[] C;
   @NotNull
   private static final EnumSetting F;
   @NotNull
   private static final EnumSetting U;
   @NotNull
   private static final ItemListSetting o;
   @NotNull
   private static final IntSetting j;
   @NotNull
   private static final IntSetting s;
   @NotNull
   private static final IntSetting M;
   @NotNull
   private static final IntSetting X;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final ii r;
   @NotNull
   private static final ii i;
   @NotNull
   private static final ii L;
   private static int Q;
   private static int t;
   private static final long d = xf.a(-9200541501762464311L, 3867385205718244349L, MethodHandles.lookup().lookupClass()).a(51375272236045L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] n;
   private static final Integer[] p;
   private static final Map u;

   private EnderChestStealer(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 87655126146477L;
      super(b<"u">(7815, 3133119953580348317L ^ ix), SubCategories.J(), null, jx, 4, null);
   }

   private final qu n(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 90206526776590L;
      return (qu)F.p(this, ix, C[0]);
   }

   private final ik x(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 109966510159677L;
      return (ik)U.p(this, ix, C[1]);
   }

   private final ItemList M(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 20418862315399L;
      return (s4)o.p(this, ix, C[2]);
   }

   private final int v(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 100303573897411L;
      return ((Number)j.p(this, ix, C[3])).intValue();
   }

   private final int y(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 26943560277604L;
      return ((Number)s.p(this, ix, C[4])).intValue();
   }

   private final int Y(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 91204637100361L;
      return ((Number)M.p(this, jx, C[5])).intValue();
   }

   private final int X(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 126803396539683L;
      return ((Number)X.p(this, ix, C[c<"b">(25717, 2451202590706579861L ^ var1)])).intValue();
   }

   private final boolean N(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 104985677774225L;
      return (Boolean)q.p(this, jx, C[c<"b">(21144, 5347757082655983568L ^ ix)]);
   }

   private final boolean V(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 50098544335507L;
      return (Boolean)a.p(this, ix, C[c<"b">(7213, 1816444834373938797L ^ var1)]);
   }

   private final boolean f(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 140014485288095L;
      return (Boolean)P.p(this, ix, C[c<"b">(28446, 1107837322595939139L ^ var1)]);
   }

   private final boolean T(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 48083629908093L;
      return (Boolean)D.p(this, ix, C[c<"b">(12327, 1694718434678372495L ^ var1)]);
   }

   @Flow
   private final void U(PostTasksProcessEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EnderChestStealer.txt]
   }

   @Flow
   private final void P(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EnderChestStealer.txt]
   }

   private final void A(byte param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EnderChestStealer.txt]
   }

   private final void c(long var1) {
      var1 = d ^ var1;
      long j2 = var1 ^ 101540022954483L;
      int ix = (int)((var1 ^ 101540022954483L) >>> 32);
      int jx = (int)((var1 ^ 101540022954483L) << 32 >>> 48);
      int k = (int)(j2 << 48 >>> 48);
      long l = var1 ^ 94090484314233L;
      long i1 = var1 ^ 24377468288734L;
      j2 = var1 ^ 108283362508749L;
      int j1 = (int)((var1 ^ 108283362508749L) >>> 48);
      int k1 = (int)((var1 ^ 108283362508749L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = var1 ^ 138509145380249L;
      t = sp.p(new IntRange(this.v(l), this.y(i1)), false, (char)j1, k1, (short)l1, 2, null);
      Q = sp.p(new IntRange(this.Y(ix, (char)jx, k), this.X(i2)), false, (char)j1, k1, (short)l1, 2, null);
   }

   private final boolean d(ItemStack param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EnderChestStealer.txt]
   }

   private final boolean u(long param1, ChestMenu param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EnderChestStealer.txt]
   }

   private static final boolean A() {
      long ix = d ^ 84497069236521L;
      long jx = ix ^ 122555453114352L;

      try {
         if (c.x(jx) != ik.NONE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6151611650974699653L, ix);
      }

      return false;
   }

   private static final boolean O() {
      long ix = d ^ 97425643371594L;
      long jx = ix ^ 84927644387488L;

      try {
         if (c.n(jx) == qu.FAST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4017775509355704858L, ix);
      }

      return false;
   }

   private static final boolean q() {
      long ix = d ^ 137058544895415L;
      long jx = ix ^ 115453069357405L;

      try {
         if (c.n(jx) == qu.FAST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8196791336811787291L, ix);
      }

      return false;
   }

   private static final boolean a() {
      long ix = d ^ 133478116063404L;
      long jx = ix ^ 119587551005766L;

      try {
         if (c.n(jx) == qu.ON_TICK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3685106092733708032L, ix);
      }

      return false;
   }

   private static final boolean w() {
      long ix = d ^ 112071493972958L;
      long jx = ix ^ 123470702200628L;

      try {
         if (c.n(jx) == qu.ON_TICK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4059499183913188750L, ix);
      }

      return false;
   }

   private static final boolean G() {
      long ix = d ^ 60412425982554L;
      long jx = ix ^ 15439562962721L;
      return c.f(jx);
   }

   static {
      long l1 = d ^ 85875517034810L;
      long i2 = l1 ^ 102594405937739L;
      long j2 = l1 ^ 80977088803942L;
      long k2 = l1 ^ 29671192852103L;
      long l2 = (l1 ^ 90097988939543L) >>> 16;
      int i3 = (int)((l1 ^ 90097988939543L) << 48 >>> 48);
      long j3 = l1 ^ 115481753462330L;
      long k3 = l1 ^ 121350378244834L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[44];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/EnderChestStealer/2.txt>";
      int k1 = 5821 /* encrypted table #0, raw/blobs/EnderChestStealer/0.txt */;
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
                     e = astring;
                     g = new String[44];
                     u = new HashMap(13);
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
                     String sx = "<encrypted string table #3 — raw/blobs/EnderChestStealer/3.txt>";
                     int k = 698 /* encrypted table #1, raw/blobs/EnderChestStealer/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(k4, b0).getBytes("ISO-8859-1");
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
                                    n = along;
                                    p = new Integer[24];
                                    KProperty[] akproperty = new KProperty[c<"b">(20314, 10639787156116200L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(26759, 7406839964751249192L ^ l1), b<"u">(8855, 2944370276589630767L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(16964, 8619846388678727158L ^ l1), b<"u">(18341, 2717036744730251275L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(2820, 6425607029004229806L ^ l1), b<"u">(15003, 3552153497849589031L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(30866, 4657161307558850354L ^ l1), b<"u">(17350, 1774819575209727059L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(23257, 5373424460083563898L ^ l1), b<"u">(1809, 5702292841092468924L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(23524, 64770229215562816L ^ l1), b<"u">(334, 8382621112230401781L ^ l1), 0
                                    );
                                    akproperty[c<"b">(19828, 409817665091604692L ^ l1)] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(29476, 4830189988145112243L ^ l1), b<"u">(31421, 8183425516083391768L ^ l1), 0
                                    );
                                    akproperty[c<"b">(4461, 6787139514343181525L ^ l1)] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(8499, 563483800874481326L ^ l1), b<"u">(9885, 4330394285817590079L ^ l1), 0
                                    );
                                    akproperty[c<"b">(12903, 8382851299637063644L ^ l1)] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(21245, 1235041022550312299L ^ l1), b<"u">(19761, 8492520648064342667L ^ l1), 0
                                    );
                                    akproperty[c<"b">(17816, 6529955345421375535L ^ l1)] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(11197, 5462998753477196802L ^ l1), b<"u">(13863, 4398877139405922741L ^ l1), 0
                                    );
                                    akproperty[c<"b">(28559, 8350737182337118770L ^ l1)] = new PropertyReference1Impl(
                                       EnderChestStealer.class, b<"u">(12267, 6444068850620921922L ^ l1), b<"u">(14004, 7042939682931925258L ^ l1), 0
                                    );
                                    C = akproperty;
                                    c = new EnderChestStealer(l2, (short)i3);
                                    F = SettingFactory.P(
                                       c, b<"u">(2004, 8096863939955773511L ^ l1), qu.FAST, k2, null, null, c<"b">(24694, 1834504293139594709L ^ l1), null
                                    );
                                    U = SettingFactory.P(
                                       c, b<"u">(10031, 5952656467367162032L ^ l1), ik.NONE, k2, null, null, c<"b">(10111, 3168113676698221253L ^ l1), null
                                    );
                                    o = SettingFactory.h(c, b<"u">(11884, 288633035525814781L ^ l1), new ItemList(null, 1, null, i2), j2, null, EnderChestStealer::A, 4, null);
                                    j = SettingFactory.i(
                                       c,
                                       j3,
                                       b<"u">(12035, 5658931866097350838L ^ l1),
                                       c<"b">(28501, 7796546895311811313L ^ l1),
                                       new IntRange(0, c<"b">(24704, 7084815665917672753L ^ l1)),
                                       null,
                                       EnderChestStealer::O,
                                       c<"b">(7213, 1816426332462006683L ^ l1),
                                       null
                                    );
                                    s = SettingFactory.i(
                                       c,
                                       j3,
                                       b<"u">(27311, 8990061808031481110L ^ l1),
                                       c<"b">(15863, 6031420673590976579L ^ l1),
                                       new IntRange(0, c<"b">(18988, 837556371738171277L ^ l1)),
                                       null,
                                       EnderChestStealer::q,
                                       c<"b">(7213, 1816426332462006683L ^ l1),
                                       null
                                    );
                                    M = SettingFactory.i(
                                       c,
                                       j3,
                                       b<"u">(16504, 8502528351962306512L ^ l1),
                                       0,
                                       new IntRange(0, c<"b">(14195, 2456420499061009105L ^ l1)),
                                       null,
                                       EnderChestStealer::a,
                                       c<"b">(7213, 1816426332462006683L ^ l1),
                                       null
                                    );
                                    X = SettingFactory.i(
                                       c,
                                       j3,
                                       b<"u">(18449, 6737407839993044898L ^ l1),
                                       1,
                                       new IntRange(0, c<"b">(28409, 5710231217760678732L ^ l1)),
                                       null,
                                       EnderChestStealer::w,
                                       c<"b">(7213, 1816426332462006683L ^ l1),
                                       null
                                    );
                                    q = SettingFactory.r(c, b<"u">(5870, 4217412032394183026L ^ l1), false, null, null, c<"b">(10111, 3168113676698221253L ^ l1), k3, null);
                                    a = SettingFactory.r(c, b<"u">(31120, 9064238115942346279L ^ l1), false, null, null, c<"b">(10111, 3168113676698221253L ^ l1), k3, null);
                                    P = SettingFactory.r(c, b<"u">(20446, 6145466243997538424L ^ l1), false, null, null, c<"b">(10111, 3168113676698221253L ^ l1), k3, null);
                                    D = SettingFactory.r(c, b<"u">(31820, 4400817272848755708L ^ l1), false, null, EnderChestStealer::G, 4, k3, null);
                                    r = new ii();
                                    i = new ii();
                                    L = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "xU\f\u0017q\u001c\u0099\u0086@\u00ad&Y\u00e1\u0007;\u00d0";
                                 k = "xU\f\u0017q\u001c\u0099\u0086@\u00ad&Y\u00e1\u0007;\u00d0".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "j$\u00b6\u00a0\u001a\u0095\u0007\u0011\u00fcI\u0005|\u00f6T\u00fb)\u00ea\u00b2QP-\u00c9\u00ce\u00ee\u0018\u0006\u00de[\u00bc]6\u00fc\u00c7\u00e1\b\u00de\u00d5M<R\u00cc\u00f8\\\u009e\u00bc[J\u00b2\u00d4";
                  k1 = "j$\u00b6\u00a0\u001a\u0095\u0007\u0011\u00fcI\u0005|\u00f6T\u00fb)\u00ea\u00b2QP-\u00c9\u00ce\u00ee\u0018\u0006\u00de[\u00bc]6\u00fc\u00c7\u00e1\b\u00de\u00d5M<R\u00cc\u00f8\\\u009e\u00bc[J\u00b2\u00d4"
                     .length();
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29494;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jp", exception);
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
         throw new RuntimeException("su/catlean/jp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31027;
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
         long jx = n[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])u.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               u.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jp", exception);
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
         throw new RuntimeException("su/catlean/jp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
