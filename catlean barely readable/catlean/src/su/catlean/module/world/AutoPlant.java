package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoPlant extends Module {
   @NotNull
   public static final AutoPlant J;
   static final KProperty[] C;
   @NotNull
   private static final EnumSetting w;
   @NotNull
   private static final IntSetting e;
   @NotNull
   private static final GroupSetting i;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting Q;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final oy o;
   private static final long a = xf.a(1767493893759456720L, -8991810171746563326L, MethodHandles.lookup().lookupClass()).a(139193840442935L);
   private static final String[] c;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map p;

   private AutoPlant(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 103773465098702L;
      super(b<"t">(32690, 1804361769647569085L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final uv L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 12085101014204L;
      return (uv)w.p(this, ix, C[0]);
   }

   private final void m(long var1, uv var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 57639624848719L;
      w.E(this, ix, C[0], var3);
   }

   private final int s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 130267733285186L;
      return ((Number)e.p(this, ix, C[1])).intValue();
   }

   private final void m(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 91737599357390L;
      e.E(this, ix, C[1], var3);
   }

   private final Condition d(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 139549424032908L;
      return (nl)i.p(this, jx, C[2]);
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 62404718084514L;
      return (Boolean)d.p(this, ix, C[3]);
   }

   private final void a(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 115420388003719L;
      d.E(this, ix, C[3], var3);
   }

   private final boolean b(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 35167207155771L;
      return (Boolean)t.p(this, ix, C[4]);
   }

   private final void m(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 57080002552072L;
      t.E(this, ix, C[4], var1);
   }

   private final boolean f(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 124599085457614L;
      return (Boolean)Q.p(this, jx, C[5]);
   }

   private final void W(int var1, short var2, char var3, boolean var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 24256670514223L;
      Q.E(this, jx, C[5], var4);
   }

   private final boolean M(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 12375657656018L;
      return (Boolean)q.p(this, jx, C[c<"i">(29219, 5470795973816701596L ^ ix)]);
   }

   private final void k(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 115300669039622L;
      q.E(this, ix, C[c<"i">(29219, 5470845912516042180L ^ var1)], var3);
   }

   private final boolean H(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 48211807585736L;
      return (Boolean)s.p(this, jx, C[c<"i">(7176, 3015508924844529573L ^ ix)]);
   }

   private final void T(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 71371750867552L;
      s.E(this, ix, C[c<"i">(7176, 3015519917878728065L ^ var1)], var3);
   }

   private final boolean y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 36694005389647L;
      return (Boolean)X.p(this, ix, C[c<"i">(23771, 9001659899766426619L ^ var1)]);
   }

   private final void q(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 83737392836315L;
      X.E(this, ix, C[c<"i">(23771, 9001620038981450211L ^ var2)], var1);
   }

   private final boolean c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 117485365776963L;
      return (Boolean)H.p(this, ix, C[c<"i">(16841, 6413891905621532134L ^ var1)]);
   }

   private final void D(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 14456917472022L;
      H.E(this, ix, C[c<"i">(29614, 4914280903153748820L ^ var1)], var3);
   }

   private final boolean U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 28339263957076L;
      return (Boolean)S.p(this, ix, C[c<"i">(7388, 8473119437821934318L ^ var1)]);
   }

   private final void F(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 113488973912304L;
      S.E(this, ix, C[c<"i">(7388, 8473240115026169798L ^ var1)], var3);
   }

   @Flow
   private final void T(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlant.txt]
   }

   private final boolean G(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlant.txt]
   }

   private final boolean n(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlant.txt]
   }

   private final boolean i(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlant.txt]
   }

   private final List N(char param1, char param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlant.txt]
   }

   private static final boolean F(List var0, ItemStack var1) {
      long ix = a ^ 25755641083348L;
      Intrinsics.checkNotNullParameter(var1, b<"t">(5468, 7587269574350023151L ^ ix));
      return var0.contains(var1.getItem());
   }

   private static final Unit J(BlockHitResult var0) {
      long ix = a ^ 37954203412874L;
      long jx = ix ^ 6404351937423L;
      long k = ix ^ 121156359548466L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, var0);
      lz.l(jx).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   private static final Unit C(ga var0, BlockHitResult var1) {
      long ix = a ^ 105366583805130L;
      long jx = ix ^ 20366212315538L;
      long k = ix ^ 2314689240993L;
      p2.N.i(var0.S(), J.L(jx), k, AutoPlant::J);
      return Unit.INSTANCE;
   }

   private static final boolean b(ItemStack var0) {
      long ix = a ^ 131603059297310L;
      Intrinsics.checkNotNullParameter(var0, b<"t">(10515, 6598307385715305599L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.NETHER_WART);
   }

   private static final Unit X(BlockHitResult var0) {
      long ix = a ^ 40353369862008L;
      long jx = ix ^ 4278988443005L;
      long k = ix ^ 114381678225600L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, var0);
      lz.l(jx).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   private static final Unit E(ga var0, BlockHitResult var1) {
      long ix = a ^ 67324190279960L;
      long jx = ix ^ 123601968133184L;
      long k = ix ^ 106606952190579L;
      p2.N.i(var0.S(), J.L(jx), k, AutoPlant::X);
      return Unit.INSTANCE;
   }

   private static final boolean M(ItemStack var0) {
      long ix = a ^ 136448459289067L;
      Intrinsics.checkNotNullParameter(var0, b<"t">(10515, 6598316836114026890L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.SUGAR_CANE);
   }

   private static final Unit D(BlockHitResult var0) {
      long ix = a ^ 70966361242909L;
      long jx = ix ^ 114198399950616L;
      long k = ix ^ 13465457179301L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, var0);
      lz.l(jx).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   private static final Unit I(ga var0, BlockHitResult var1) {
      long ix = a ^ 81538516608471L;
      long jx = ix ^ 8219951126671L;
      long k = ix ^ 26280194424508L;
      p2.N.i(var0.S(), J.L(jx), k, AutoPlant::D);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 21253942873639L;
      long i2 = l1 ^ 12389559076864L;
      long j2 = l1 ^ 132762930043069L;
      long l5 = l1 ^ 131048498111562L;
      int k2 = (int)((l1 ^ 131048498111562L) >>> 48);
      int l2 = (int)((l1 ^ 131048498111562L) << 16 >>> 32);
      int i3 = (int)(l5 << 48 >>> 48);
      long j3 = l1 ^ 140629604316261L;
      long k3 = l1 ^ 32324335506537L;
      l5 = l1 ^ 46262323512143L;
      int l3 = (int)((l1 ^ 46262323512143L) >>> 32);
      int i4 = (int)((l1 ^ 46262323512143L) << 32 >>> 56);
      int j4 = (int)(l5 << 40 >>> 40);
      long k4 = l1 ^ 67850062514525L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[46];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoPlant/1.txt>";
      int k1 = 4737 /* encrypted table #0, raw/blobs/AutoPlant/0.txt */;
      char c0 = ' ';
      int l4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l4, l4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l4 += c0) >= k1) {
                     c = astring;
                     g = new String[46];
                     p = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int jx = 0;
                     String sx = "\u00ecSXfAt?\u0084\u00ab\u00bb\u009cc\u00f0\u00b1F\u00de\u001b\f3\u00c2\u0016P\u00ff\u0095\u00cf\u00c5_e\u0003@Z\u00b5\u0098d\n\n\u00a3\u00e5\u0010d\u00e4\u00f3\u00da\u0081\u00f0:\u00c1\u00c3a\u00ecl5\u00b1%}\u009a\u001e]\u00f0|\u00f0\u0084\u009a\u00ad3\u00a5\u000f\u00ae\u00ab\u00d84\u00a4r\u00b6\u00e4\u00d5\u00eb\u00b0$@\u00ec|2\u00b4\u00cb\u00b8'\u0082";
                     int k = "\u00ecSXfAt?\u0084\u00ab\u00bb\u009cc\u00f0\u00b1F\u00de\u001b\f3\u00c2\u0016P\u00ff\u0095\u00cf\u00c5_e\u0003@Z\u00b5\u0098d\n\n\u00a3\u00e5\u0010d\u00e4\u00f3\u00da\u0081\u00f0:\u00c1\u00c3a\u00ecl5\u00b1%}\u009a\u001e]\u00f0|\u00f0\u0084\u009a\u00ad3\u00a5\u000f\u00ae\u00ab\u00d84\u00a4r\u00b6\u00e4\u00d5\u00eb\u00b0$@\u00ec|2\u00b4\u00cb\u00b8'\u0082"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i5 = jx++;
                        long j5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j5;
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
                           long k5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i5] = k5;
                                 if (b0 >= k) {
                                    j = along;
                                    n = new Integer[13];
                                    KProperty[] akproperty = new KProperty[c<"i">(9516, 6440873101294133423L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(21160, 3858615514316903925L ^ l1), b<"t">(23436, 4871117333434211520L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(6353, 2302454729102417808L ^ l1), b<"t">(8667, 1210970039917831810L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoPlant.class, b<"t">(29692, 2515432141208401060L ^ l1), b<"t">(9892, 4847686412595454404L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(3718, 3403674011691600336L ^ l1), b<"t">(3838, 1152826152627063214L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(17862, 6084856482498183820L ^ l1), b<"t">(8573, 6887233125193868846L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(23857, 8969356625018264163L ^ l1), b<"t">(2392, 2309746222482050590L ^ l1), 0
                                    );
                                    akproperty[c<"i">(28996, 702243323991635140L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(28064, 8762197734584756975L ^ l1), b<"t">(32486, 1173811481132480903L ^ l1), 0
                                    );
                                    akproperty[c<"i">(2961, 6502756126937959952L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(26462, 5222024833268457494L ^ l1), b<"t">(21876, 8104049272685400633L ^ l1), 0
                                    );
                                    akproperty[c<"i">(7981, 5795274825480428203L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(4472, 6743913987292976663L ^ l1), b<"t">(29815, 4730391177133110042L ^ l1), 0
                                    );
                                    akproperty[c<"i">(29614, 4914369048490358316L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(27057, 2656112727898730234L ^ l1), b<"t">(3334, 9015774911755176514L ^ l1), 0
                                    );
                                    akproperty[c<"i">(7388, 8473175257898309976L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoPlant.class, b<"t">(12346, 5998053531151071056L ^ l1), b<"t">(21153, 7296146856016319949L ^ l1), 0
                                    );
                                    C = akproperty;
                                    J = new AutoPlant(k3);
                                    w = SettingFactory.P(
                                       J,
                                       b<"t">(27058, 1047470101819403995L ^ l1),
                                       uv.SILENT_FULL,
                                       i2,
                                       null,
                                       null,
                                       c<"i">(18238, 7420996660248019643L ^ l1),
                                       null
                                    );
                                    e = SettingFactory.i(
                                       J,
                                       j2,
                                       b<"t">(11712, 9016696907078232734L ^ l1),
                                       0,
                                       new IntRange(0, c<"i">(7388, 8473175257898309976L ^ l1)),
                                       null,
                                       null,
                                       c<"i">(2509, 2103417619428985927L ^ l1),
                                       null
                                    );
                                    i = SettingFactory.f(J, b<"t">(20718, 1411025316060469173L ^ l1), ConditionMode.BOOLS, null, 4, k4, null);
                                    d = SettingFactory.r(
                                       J,
                                       b<"t">(26881, 3377233509379944036L ^ l1),
                                       true,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    t = SettingFactory.r(
                                       J,
                                       b<"t">(24170, 547653350468163888L ^ l1),
                                       true,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    Q = SettingFactory.r(
                                       J,
                                       b<"t">(20232, 2293054407058163796L ^ l1),
                                       true,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    q = SettingFactory.r(
                                       J,
                                       b<"t">(6053, 2969113320688177357L ^ l1),
                                       false,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    s = SettingFactory.r(
                                       J,
                                       b<"t">(29054, 3242764410175206959L ^ l1),
                                       false,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    X = SettingFactory.r(
                                       J,
                                       b<"t">(3225, 7219106061771623387L ^ l1),
                                       false,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    H = SettingFactory.r(
                                       J,
                                       b<"t">(29518, 7143884378476688424L ^ l1),
                                       false,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    S = SettingFactory.r(
                                       J,
                                       b<"t">(32644, 4804975172280924399L ^ l1),
                                       false,
                                       J.d(l3, (byte)i4, j4),
                                       null,
                                       c<"i">(23771, 9001636105084410198L ^ l1),
                                       j3,
                                       null
                                    );
                                    o = new oy((short)k2, l2, (char)i3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i5] = k5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u0013;\u00a7\u00f2\u0004 \u00f0.\f~i\u0083=\u0001\u0081\u00ec";
                                 k = "\u0013;\u00a7\u00f2\u0004 \u00f0.\f~i\u0083=\u0001\u0081\u00ec".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i5 = jx++;
                           j5 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l4 += c0) < k1) {
                     c0 = s1.charAt(l4);
                     continue label54;
                  }

                  s1 = "M\u009c\u00f0\u008f\u0080\u00c6\b\u00a3d^\u0081\u001e\u00a4d\u00c8\u00d1\u0010T::dj\u00cd%\u00ecp\u00a6\u0081M\u00c4\u001e\u00000\u0087\u00b8\u00f3~\u00ce\u00ca\f:i\u001c\u00db&\u00b5\u001f\u0096,\u00d1\u008e\u00c7\u00da\u0084m\u0089K\u009c\u00c4\ri\u00f5\u00ee\u00eb\u00ef\u00d1=\u00daOK\u001b\u0083\u00ae\u0096\t\u00e3\u00e6\u008b\u00c4\u0003l";
                  k1 = "M\u009c\u00f0\u008f\u0080\u00c6\b\u00a3d^\u0081\u001e\u00a4d\u00c8\u00d1\u0010T::dj\u00cd%\u00ecp\u00a6\u0081M\u00c4\u001e\u00000\u0087\u00b8\u00f3~\u00ce\u00ca\f:i\u001c\u00db&\u00b5\u001f\u0096,\u00d1\u008e\u00c7\u00da\u0084m\u0089K\u009c\u00c4\ri\u00f5\u00ee\u00eb\u00ef\u00d1=\u00daOK\u001b\u0083\u00ae\u0096\t\u00e3\u00e6\u008b\u00c4\u0003l"
                     .length();
                  c0 = ' ';
                  l4 = -1;
            }

            s2 = s1.substring(++l4, l4 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7499;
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
            throw new RuntimeException("su/catlean/rj", exception);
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
         throw new RuntimeException("su/catlean/rj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8064;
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
            throw new RuntimeException("su/catlean/rj", exception);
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
         throw new RuntimeException("su/catlean/rj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
