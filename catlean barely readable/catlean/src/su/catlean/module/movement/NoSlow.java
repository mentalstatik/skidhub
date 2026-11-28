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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ClearClickMapEvent;
import su.catlean.event.events.network.SlowDownEvent;
import su.catlean.event.events.player.KeyboardInputEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.ShouldStopSprintingEvent;
import su.catlean.event.events.world.SlipperinessEvent;
import su.catlean.event.events.world.StepOnSlimeEvent;
import su.catlean.event.events.world.SweetBerryBushCollisionEvent;
import su.catlean.event.events.world.VelocityMultiplierEvent;
import su.catlean.model.f;
import su.catlean.module.Module;

public final class NoSlow extends Module {
   @NotNull
   public static final NoSlow q;
   static final KProperty[] H;
   @NotNull
   private static final EnumSetting g;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final GroupSetting s;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting F;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting I;
   private static boolean u;
   private static boolean v;
   private static boolean W;
   private static boolean C;
   private static boolean L;
   private static boolean S;
   private static final long c = xf.a(2969961952061012625L, -8204677835567110012L, MethodHandles.lookup().lookupClass()).a(267832498848873L);
   private static final String[] d;
   private static final String[] e;
   private static final Map h = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;

   private NoSlow(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 67356314018568L;
      super(b<"m">(16383, 3967380789815747764L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   @NotNull
   public final mf C(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 86399781756368L;
      Module[] a_7 = xm.a<"m">(-3661713327652508014L, var1);
      mf mf = (mf)g.p(this, ix, H[0]);
      if (a_7 == null) {
         int jx = xm.a<"m">(-3673638045651520946L, var1);
         xm.a<"m">(++jx, -3671813100749241313L, var1);
      }

      return mf;
   }

   private final boolean I(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 124517883304358L;
      return (Boolean)V.p(this, ix, H[1]);
   }

   private final int c(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ c;
      long jx = ix ^ 74371025568786L;
      return ((Number)t.p(this, jx, H[2])).intValue();
   }

   private final boolean Q(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 8010236529030L;
      return (Boolean)Y.p(this, ix, H[3]);
   }

   private final Condition S(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 55989861610945L;
      return (nl)s.p(this, ix, H[4]);
   }

   private final boolean J(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 34863779621751L;
      return (Boolean)D.p(this, ix, H[5]);
   }

   private final boolean X(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 113164784987978L;
      return (Boolean)M.p(this, ix, H[c<"y">(15948, 5264732751283994846L ^ var1)]);
   }

   private final boolean L(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 72328984342609L;
      return (Boolean)j.p(this, ix, H[c<"y">(9735, 3422534592188319619L ^ var1)]);
   }

   private final boolean R(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 10234484694572L;
      return (Boolean)i.p(this, ix, H[c<"y">(20677, 4235066402968067894L ^ var1)]);
   }

   private final boolean b(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ c;
      long jx = ix ^ 35143376224504L;
      return (Boolean)r.p(this, jx, H[c<"y">(6674, 5608481289443232573L ^ ix)]);
   }

   private final boolean s(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 56839110978833L;
      return (Boolean)F.p(this, ix, H[c<"y">(28436, 6731410903606399943L ^ var1)]);
   }

   private final boolean x(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 63824323283164L;
      return (Boolean)X.p(this, ix, H[c<"y">(1008, 4135109032014093050L ^ var1)]);
   }

   private final boolean i(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 44632353545714L;
      return (Boolean)a.p(this, ix, H[c<"y">(25681, 182808648462362720L ^ var1)]);
   }

   private final boolean O(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 136015469285618L;
      return (Boolean)N.p(this, ix, H[c<"y">(20849, 8716816615533924442L ^ var1)]);
   }

   private final boolean w(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 54438016810008L;
      return (Boolean)I.p(this, ix, H[c<"y">(15882, 8749576402369500098L ^ var1)]);
   }

   @Flow(
      priority = -10
   )
   private final void r(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   @Flow
   private final void x(SlipperinessEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   @Flow
   private final void N(VelocityMultiplierEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   @Flow
   private final void P(StepOnSlimeEvent var1) {
      long ix = c ^ 30359212449327L;
      long jx = ix ^ 122603400602330L;

      try {
         if (this.s(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 715378609761007110L, ix);
      }
   }

   @Flow
   private final void u(ClearClickMapEvent var1) {
      long ix = c ^ 99068999444442L;

      try {
         if (S) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1145945614830252045L, ix);
      }
   }

   @Flow
   private final void h(KeyboardInputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   @Flow
   private final void m(SlowDownEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   @Flow
   private final void C(ShouldStopSprintingEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   @Flow
   private final void Q(SweetBerryBushCollisionEvent var1) {
      long ix = c ^ 23784858500768L;
      long jx = ix ^ 134804639888054L;

      try {
         if (this.i(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7593780576905057929L, ix);
      }
   }

   private final boolean w(long param1, boolean param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoSlow.txt]
   }

   private static final boolean H() {
      long ix = c ^ 75219169031667L;
      long jx = ix ^ 85012144159175L;

      try {
         if (q.C(jx) == mf.GRIM) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7075672867253050842L, ix);
      }

      return false;
   }

   private static final boolean m() {
      long ix = c ^ 56127022424373L;
      long jx = ix ^ 63995721886977L;

      try {
         if (q.C(jx) == mf.GRIM_2) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3960812100286056732L, ix);
      }

      return false;
   }

   static {
      long l1 = c ^ 33805529723197L;
      long i2 = l1 ^ 127196631183797L;
      long j2 = l1 ^ 23637989242364L;
      long k2 = l1 ^ 112718363223361L;
      long l2 = l1 ^ 107605828241817L;
      long i3 = l1 ^ 118740417697048L;
      long j3 = l1 ^ 39095416452257L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[48];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/NoSlow/1.txt>";
      int k1 = 5753 /* encrypted table #0, raw/blobs/NoSlow/0.txt */;
      char c0 = 16;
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
                     e = new String[48];
                     p = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[19];
                     int jx = 0;
                     String sx = "\u008b\u0001qTC\u00bbXod\u0081\u00df\u0086\u00cf\u009cA\u00a9\u00b9\u009f\u00cc\u00d3\u009b{\u00a7\u00b5q\u00a4v\u0005\u008b\u0097\u001c\u00d2\u0003\u00da\u0083\u00b3I\u00df.\u007fI\u0018~\u00d5\u00ce\u00e1\tS\u009e'\u00d5y\u001d\u00cdS\tzv21\u00e4w\u00fe\u00f4`\u0000\u001dP\u00db\u001fB4\u00c57]6\u00a4\u00c1\u001d\u007f\u00a6\u00c3\u00a3\u00cd\u00fb\u001d,\u00b7&f=s0\u00d9k\u0007\u00e7\u00fc\u0084\u00b3\u00ba\u0018\u00fe\u00e2b\n\u0099\u00e7\u001a\u00f1Lb\u0090\u00e9\u00cf\u00cd\u00c6\u0000\u0094m\u00f4\u001eR\u00b9\u00fd\u0014\u00a1P\u00a2v>\u00bc\u00a3,3\u001d";
                     int k = "\u008b\u0001qTC\u00bbXod\u0081\u00df\u0086\u00cf\u009cA\u00a9\u00b9\u009f\u00cc\u00d3\u009b{\u00a7\u00b5q\u00a4v\u0005\u008b\u0097\u001c\u00d2\u0003\u00da\u0083\u00b3I\u00df.\u007fI\u0018~\u00d5\u00ce\u00e1\tS\u009e'\u00d5y\u001d\u00cdS\tzv21\u00e4w\u00fe\u00f4`\u0000\u001dP\u00db\u001fB4\u00c57]6\u00a4\u00c1\u001d\u007f\u00a6\u00c3\u00a3\u00cd\u00fb\u001d,\u00b7&f=s0\u00d9k\u0007\u00e7\u00fc\u0084\u00b3\u00ba\u0018\u00fe\u00e2b\n\u0099\u00e7\u001a\u00f1Lb\u0090\u00e9\u00cf\u00cd\u00c6\u0000\u0094m\u00f4\u001eR\u00b9\u00fd\u0014\u00a1P\u00a2v>\u00bc\u00a3,3\u001d"
                        .length();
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
                                    n = along;
                                    o = new Integer[19];
                                    KProperty[] akproperty = new KProperty[c<"y">(610, 8967574141514016167L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(2177, 74405013972153513L ^ l1), b<"m">(13623, 8956829068240111878L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(1615, 4540370899900234335L ^ l1), b<"m">(29167, 3834151991814720984L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(17789, 7110505861669894477L ^ l1), b<"m">(10074, 9198175534239800180L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(29181, 2070471048552058351L ^ l1), b<"m">(10539, 9132677957161571599L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(30486, 5248630559980620553L ^ l1), b<"m">(8444, 5636303353943874753L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(16950, 7647958647743856167L ^ l1), b<"m">(22012, 6962347602587331008L ^ l1), 0
                                    );
                                    akproperty[c<"y">(15948, 5264746066366060938L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(26856, 51296428779869399L ^ l1), b<"m">(25840, 3012270596576254175L ^ l1), 0
                                    );
                                    akproperty[c<"y">(22416, 4910760263891300435L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(23778, 8737224029302595802L ^ l1), b<"m">(21096, 8205694928918097531L ^ l1), 0
                                    );
                                    akproperty[c<"y">(20677, 4234969120577271556L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(14769, 824674988468618647L ^ l1), b<"m">(5093, 3268513148254285823L ^ l1), 0
                                    );
                                    akproperty[c<"y">(32192, 3466424233866402319L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(2184, 5959993383264253107L ^ l1), b<"m">(30538, 7069107057654958940L ^ l1), 0
                                    );
                                    akproperty[c<"y">(651, 3205477412530840907L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(12228, 9093308985778689010L ^ l1), b<"m">(8530, 6878881363523886432L ^ l1), 0
                                    );
                                    akproperty[c<"y">(5375, 1264664195542020914L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(12335, 939172645436738568L ^ l1), b<"m">(23339, 671717661041338119L ^ l1), 0
                                    );
                                    akproperty[c<"y">(13573, 5627376926588883674L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(13498, 890537910502541466L ^ l1), b<"m">(10484, 3352282353366652126L ^ l1), 0
                                    );
                                    akproperty[c<"y">(20048, 2725731050547390866L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(15030, 6050836366059652770L ^ l1), b<"m">(2704, 2227826721990866609L ^ l1), 0
                                    );
                                    akproperty[c<"y">(20921, 7239650599297595005L ^ l1)] = new PropertyReference1Impl(
                                       NoSlow.class, b<"m">(29291, 5357209693744369246L ^ l1), b<"m">(23314, 3708034322434565895L ^ l1), 0
                                    );
                                    H = akproperty;
                                    q = new NoSlow(i2);
                                    g = SettingFactory.P(
                                       q, b<"m">(7543, 3208719253173526857L ^ l1), mf.VANILLA, j2, null, null, c<"y">(25681, 182691729091789708L ^ l1), null
                                    );
                                    V = SettingFactory.r(q, b<"m">(9597, 5802469420978297189L ^ l1), false, null, NoSlow::H, 4, l2, null);
                                    t = SettingFactory.i(
                                       q,
                                       k2,
                                       b<"m">(9939, 433197203453991631L ^ l1),
                                       3,
                                       new IntRange(1, c<"y">(28436, 6731377297333061832L ^ l1)),
                                       null,
                                       NoSlow::m,
                                       c<"y">(20677, 4234969120577271556L ^ l1),
                                       null
                                    );
                                    Y = SettingFactory.r(q, b<"m">(25299, 7487902100392976074L ^ l1), true, null, null, c<"y">(25681, 182691729091789708L ^ l1), l2, null);
                                    s = SettingFactory.f(q, b<"m">(21579, 8223577360645466197L ^ l1), ConditionMode.BOOLS, null, 4, j3, null);
                                    D = SettingFactory.r(
                                       q, b<"m">(32334, 7650980832198591059L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    M = SettingFactory.r(
                                       q, b<"m">(21368, 4995664326561214299L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    j = SettingFactory.r(
                                       q, b<"m">(10582, 7548482169081222508L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    i = SettingFactory.r(
                                       q, b<"m">(30382, 7641240820437715595L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    r = SettingFactory.r(
                                       q, b<"m">(3256, 8256902461826986129L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    F = SettingFactory.r(
                                       q, b<"m">(21594, 8323421060890830925L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    X = SettingFactory.r(
                                       q, b<"m">(17865, 7584152878108621306L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    a = SettingFactory.r(
                                       q, b<"m">(26910, 1507055925110248755L ^ l1), true, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    N = SettingFactory.r(
                                       q, b<"m">(7148, 5098219289839822791L ^ l1), false, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    I = SettingFactory.r(
                                       q, b<"m">(15276, 6711166815951013774L ^ l1), false, q.S(i3), null, c<"y">(20677, 4234969120577271556L ^ l1), l2, null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00f9\u00b5\u00be\u00f3\u00a1\u00ce\u00acgR\u009e\u00e3 -b\u00de\u0087";
                                 k = "\u00f9\u00b5\u00be\u00f3\u00a1\u00ce\u00acgR\u009e\u00e3 -b\u00de\u0087".length();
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

                  s1 = "\u00b9 \u0002\u00d0\u0098J\u001e\u00e0\u00ef\u0081\u00e0SgA\u00cd%d\u008d\u00ecEMl\u0097\u0089\u0010\u00eeU\u00edCD\u00d1a%\u001d}V\u00a4\u00ce\u00d2GE";
                  k1 = "\u00b9 \u0002\u00d0\u0098J\u001e\u00e0\u00ef\u0081\u00e0SgA\u00cd%d\u008d\u00ecEMl\u0097\u0089\u0010\u00eeU\u00edCD\u00d1a%\u001d}V\u00a4\u00ce\u00d2GE"
                     .length();
                  c0 = 24;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            j4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7106;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bp", exception);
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
         throw new RuntimeException("su/catlean/bp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 55;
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
            throw new RuntimeException("su/catlean/bp", exception);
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
         throw new RuntimeException("su/catlean/bp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
