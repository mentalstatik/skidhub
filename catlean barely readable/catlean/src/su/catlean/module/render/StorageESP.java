package su.catlean.module.render;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;
import su.catlean.config.r;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.enums.i;
import su.catlean.module.Module;

public final class StorageESP extends Module {
   @NotNull
   public static final StorageESP M;
   static final KProperty[] V;
   @NotNull
   private static final EnumSetting T;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final ColorSetting W;
   @NotNull
   private static final BoolSetting v;
   @NotNull
   private static final ColorSetting h;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final ColorSetting o;
   @NotNull
   private static final BoolSetting F;
   @NotNull
   private static final ColorSetting G;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final ColorSetting C;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final ColorSetting U;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final ColorSetting a;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final ColorSetting S;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final ColorSetting X;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final ColorSetting Q;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final ColorSetting s;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final ColorSetting O;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final ColorSetting J;
   @NotNull
   private static final ColorSetting I;
   @NotNull
   private static final BoolSetting t;
   private static final long j = xf.a(-6963033283481390510L, -5978515998036048870L, MethodHandles.lookup().lookupClass()).a(123194041893717L);
   private static final String[] n;
   private static final String[] r;
   private static final Map u = new HashMap(13);
   private static final long[] w;
   private static final Integer[] y;
   private static final Map L;

   private StorageESP(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 137082669166173L;
      super(b<"v">(3688, 5583656653098917112L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   @NotNull
   public final qz Sn(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 138023744645317L;
      int jx = xm.a<"m">(4085032498542731384L, var1);
      qz qz = (qz)T.p(this, ix, V[0]);
      if (jx == 0) {
         int k = xm.a<"m">(4040202437093312347L, var1);
         xm.a<"m">(++k, 4043716162196779274L, var1);
      }

      return qz;
   }

   private final boolean T(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 48270783268405L;
      return (Boolean)g.p(this, ix, V[1]);
   }

   private final boolean w(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ j;
      long jx = ix ^ 134884492448312L;
      return (Boolean)B.p(this, jx, V[2]);
   }

   private final Color y(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ j;
      long jx = ix ^ 109332129044472L;
      return (Color)W.p(this, jx, V[3]);
   }

   private final boolean Y(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ j;
      long jx = ix ^ 64256456828708L;
      return (Boolean)v.p(this, jx, V[4]);
   }

   private final Color SW(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 4754505706120L;
      return (Color)h.p(this, ix, V[5]);
   }

   private final boolean q(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 75373665693765L;
      return (Boolean)D.p(this, ix, V[c<"m">(5780, 6913077930612039971L ^ var1)]);
   }

   private final Color d(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 84358957820966L;
      return (Color)o.p(this, ix, V[c<"m">(26268, 8489840184394943858L ^ var1)]);
   }

   private final boolean X(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 30516070371585L;
      return (Boolean)F.p(this, ix, V[c<"m">(29370, 5412743749487469651L ^ var1)]);
   }

   private final Color k(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 56845130447235L;
      return (Color)G.p(this, ix, V[c<"m">(26701, 1664082538132559389L ^ var1)]);
   }

   private final boolean v(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 11100556364040L;
      return (Boolean)R.p(this, ix, V[c<"m">(23469, 5184135388962280786L ^ var1)]);
   }

   private final Color n(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 129666400965037L;
      return (Color)C.p(this, ix, V[c<"m">(20343, 179543492290255133L ^ var1)]);
   }

   private final boolean h(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 84757931414333L;
      return (Boolean)p.p(this, ix, V[c<"m">(3966, 4060180440257911743L ^ var1)]);
   }

   private final Color s(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 82124622485823L;
      return (Color)U.p(this, ix, V[c<"m">(1447, 5716615142528015152L ^ var1)]);
   }

   private final boolean i(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 97536256503146L;
      return (Boolean)H.p(this, ix, V[c<"m">(2955, 516452377137602870L ^ var1)]);
   }

   private final Color O(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 938209836962L;
      return (Color)a.p(this, ix, V[c<"m">(30683, 7001524911833911204L ^ var1)]);
   }

   private final boolean C(int var1, char var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 80955127662454L;
      return (Boolean)c.p(this, jx, V[c<"m">(22184, 2728597786022139424L ^ ix)]);
   }

   private final Color Q(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 16349295117224L;
      return (Color)S.p(this, ix, V[c<"m">(5083, 7565730557833713590L ^ var1)]);
   }

   private final boolean N(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 80778496312761L;
      return (Boolean)N.p(this, jx, V[c<"m">(32347, 1638220608999914530L ^ ix)]);
   }

   private final Color x(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 125436214647258L;
      return (Color)X.p(this, ix, V[c<"m">(18432, 4462622553108698648L ^ var1)]);
   }

   private final boolean V(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 12844079637335L;
      return (Boolean)e.p(this, jx, V[c<"m">(27091, 2677660560362933581L ^ ix)]);
   }

   private final Color c(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 12641522500010L;
      return (Color)Q.p(this, ix, V[c<"m">(13215, 1375657190793016784L ^ var1)]);
   }

   private final boolean A(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 48486841959703L;
      return (Boolean)i.p(this, jx, V[c<"m">(19334, 8007667565272926577L ^ ix)]);
   }

   private final Color H(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ j;
      long jx = ix ^ 63511369194463L;
      return (Color)s.p(this, jx, V[c<"m">(27904, 5564801864836575534L ^ ix)]);
   }

   private final boolean Su(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 136811344775785L;
      return (Boolean)q.p(this, ix, V[c<"m">(25734, 3162525512398317846L ^ var1)]);
   }

   private final Color b(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 35424902211562L;
      return (Color)O.p(this, ix, V[c<"m">(8936, 1617155728779166426L ^ var1)]);
   }

   private final boolean m(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 74316822132273L;
      return (Boolean)d.p(this, jx, V[c<"m">(17636, 7138262333239227699L ^ ix)]);
   }

   private final Color a(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 17840114399077L;
      return (Color)J.p(this, ix, V[c<"m">(3012, 3970812836405508967L ^ var1)]);
   }

   private final Color SP(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 46896717119081L;
      return (Color)I.p(this, ix, V[c<"m">(23243, 6065389810243134326L ^ var1)]);
   }

   private final boolean I(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 18622033181149L;
      return (Boolean)t.p(this, ix, V[c<"m">(6647, 748158527921694660L ^ var1)]);
   }

   @Flow
   private final void Y(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/StorageESP.txt]
   }

   private final Color C(BlockEntity param1, short param2, short param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/StorageESP.txt]
   }

   private final Color A(long param1, Entity param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/StorageESP.txt]
   }

   private static final boolean G() {
      long ix = j ^ 102966739953410L;
      long i1 = ix ^ 106258707604702L;
      int jx = (int)((ix ^ 106258707604702L) >>> 32);
      int k = (int)((ix ^ 106258707604702L) << 32 >>> 56);
      int l = (int)(i1 << 40 >>> 40);
      return M.w(jx, (byte)k, l);
   }

   private static final boolean SJ() {
      long ix = j ^ 55434713631689L;
      int jx = (int)((ix ^ 87645251222793L) >>> 56);
      long k = (ix ^ 87645251222793L) << 8 >>> 8;
      return M.Y((byte)jx, k);
   }

   private static final boolean f() {
      long ix = j ^ 99580271932697L;
      long jx = ix ^ 98615185872056L;
      return M.q(jx);
   }

   private static final boolean Sl() {
      long ix = j ^ 591380171054L;
      long jx = ix ^ 102134787574219L;
      return M.X(jx);
   }

   private static final boolean S() {
      long ix = j ^ 108834869587109L;
      long jx = ix ^ 51986858226761L;
      return M.v(jx);
   }

   private static final boolean R() {
      long ix = j ^ 133591243176079L;
      long jx = ix ^ 126695727102550L;
      return M.h(jx);
   }

   private static final boolean Sc() {
      long ix = j ^ 56278259068997L;
      long jx = ix ^ 48613014768843L;
      return M.i(jx);
   }

   private static final boolean U() {
      long ix = j ^ 117103968575799L;
      long i1 = ix ^ 110556902094757L;
      int jx = (int)((ix ^ 110556902094757L) >>> 32);
      int k = (int)((ix ^ 110556902094757L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return M.C(jx, (char)k, (char)l);
   }

   private static final boolean t() {
      long ix = j ^ 138882410261160L;
      long i1 = ix ^ 123742707302133L;
      int jx = (int)((ix ^ 123742707302133L) >>> 32);
      int k = (int)((ix ^ 123742707302133L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return M.N(jx, (short)k, l);
   }

   private static final boolean r() {
      long ix = j ^ 77117901634663L;
      long i1 = ix ^ 11139783986900L;
      int jx = (int)((ix ^ 11139783986900L) >>> 48);
      int k = (int)((ix ^ 11139783986900L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      return M.V((short)jx, k, (short)l);
   }

   private static final boolean M() {
      long ix = j ^ 54546393098458L;
      long i1 = ix ^ 99134617795625L;
      int jx = (int)((ix ^ 99134617795625L) >>> 32);
      int k = (int)((ix ^ 99134617795625L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return M.A(jx, (short)k, l);
   }

   private static final boolean L() {
      long ix = j ^ 11858732949069L;
      long jx = ix ^ 53912396219840L;
      return M.Su(jx);
   }

   private static final boolean J() {
      long ix = j ^ 71351117112927L;
      long i1 = ix ^ 75725558759818L;
      int jx = (int)((ix ^ 75725558759818L) >>> 32);
      int k = (int)((ix ^ 75725558759818L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return M.m(jx, (short)k, (short)l);
   }

   private static final boolean SQ() {
      long ix = j ^ 55555495353051L;
      long i1 = ix ^ 60183353654542L;
      int jx = (int)((ix ^ 60183353654542L) >>> 32);
      int k = (int)((ix ^ 60183353654542L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return M.m(jx, (short)k, (short)l);
   }

   static {
      long l1 = j ^ 71257339317993L;
      long i2 = l1 ^ 99329168671047L;
      long j2 = l1 ^ 118956670124852L;
      long k2 = l1 ^ 51628007243042L;
      long l2 = l1 ^ 103479957585333L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[101];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/StorageESP/2.txt>";
      int k1 = 12956 /* encrypted table #0, raw/blobs/StorageESP/0.txt */;
      char c0 = 16;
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
                     n = astring;
                     r = new String[101];
                     L = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[67];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/StorageESP/3.txt>";
                     int k = 2115 /* encrypted table #1, raw/blobs/StorageESP/1.txt */;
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
                                    w = along;
                                    y = new Integer[67];
                                    KProperty[] akproperty = new KProperty[c<"m">(760, 4554372889598478251L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(3946, 1842814307126936440L ^ l1), b<"v">(28324, 303389422858527464L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(6869, 8931625904519812817L ^ l1), b<"v">(10352, 2142945197459154019L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(931, 901303545563418498L ^ l1), b<"v">(1252, 5822528386634615028L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(23760, 5505772341844693193L ^ l1), b<"v">(16987, 8711363389654584946L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(43, 1919935115137748067L ^ l1), b<"v">(28894, 7589720425086319796L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(26174, 3871552440671529504L ^ l1), b<"v">(19201, 8134195304357086990L ^ l1), 0
                                    );
                                    akproperty[c<"m">(28652, 599950816720628388L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(29684, 4871626162613813141L ^ l1), b<"v">(12161, 6354113849854141316L ^ l1), 0
                                    );
                                    akproperty[c<"m">(676, 8275165369290344410L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(3151, 3148752182576283761L ^ l1), b<"v">(6330, 8220651023247676546L ^ l1), 0
                                    );
                                    akproperty[c<"m">(29370, 5412741722134919159L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(27265, 8193769492366616195L ^ l1), b<"v">(30592, 5324327302532922338L ^ l1), 0
                                    );
                                    akproperty[c<"m">(19537, 356917688417650999L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(15079, 684877435627452048L ^ l1), b<"v">(487, 3378068864025333148L ^ l1), 0
                                    );
                                    akproperty[c<"m">(19513, 8669780891586496861L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(10732, 3512325077146576263L ^ l1), b<"v">(23798, 6741376717478973674L ^ l1), 0
                                    );
                                    akproperty[c<"m">(16213, 6046072220858186302L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(4843, 5887425357953375951L ^ l1), b<"v">(8052, 1447089037994267482L ^ l1), 0
                                    );
                                    akproperty[c<"m">(22491, 1800033876486165121L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(1739, 4331126029960219302L ^ l1), b<"v">(21559, 2677590020635416645L ^ l1), 0
                                    );
                                    akproperty[c<"m">(26301, 480963372700443624L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(24016, 5734559220613239251L ^ l1), b<"v">(5692, 7640810733148609027L ^ l1), 0
                                    );
                                    akproperty[c<"m">(17975, 7172877792810632031L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(3900, 7280809473947173637L ^ l1), b<"v">(6410, 4470464297426064700L ^ l1), 0
                                    );
                                    akproperty[c<"m">(15198, 8530277636571102762L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(17695, 4195629507898034463L ^ l1), b<"v">(16057, 2255934856494428852L ^ l1), 0
                                    );
                                    akproperty[c<"m">(1971, 7496769825074397922L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(7026, 699339254210467586L ^ l1), b<"v">(25334, 4019968118761352923L ^ l1), 0
                                    );
                                    akproperty[c<"m">(26868, 4027169127363816839L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(7592, 3259307274138554754L ^ l1), b<"v">(2855, 7407419397375559488L ^ l1), 0
                                    );
                                    akproperty[c<"m">(21652, 4624967902635102666L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(23666, 793374922904424452L ^ l1), b<"v">(9082, 6809559819329449737L ^ l1), 0
                                    );
                                    akproperty[c<"m">(28464, 6309363745465346649L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(4163, 4042967978526776402L ^ l1), b<"v">(3622, 7623014095574762004L ^ l1), 0
                                    );
                                    akproperty[c<"m">(16110, 8535272074046765999L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(23908, 5138894981321150843L ^ l1), b<"v">(23630, 5794559584025006197L ^ l1), 0
                                    );
                                    akproperty[c<"m">(16986, 7834475805350823700L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(28903, 3396831069522295982L ^ l1), b<"v">(7679, 6223935068877984247L ^ l1), 0
                                    );
                                    akproperty[c<"m">(5283, 8566676089713742332L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(157, 209126454605450467L ^ l1), b<"v">(4103, 4741759453729430560L ^ l1), 0
                                    );
                                    akproperty[c<"m">(13036, 1980724062031083424L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(18275, 5460179333062085387L ^ l1), b<"v">(10791, 8747028704436758110L ^ l1), 0
                                    );
                                    akproperty[c<"m">(10545, 1799952131300486259L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(16680, 4187964887873473863L ^ l1), b<"v">(17247, 5104494892794629934L ^ l1), 0
                                    );
                                    akproperty[c<"m">(8223, 3253366601550488923L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(14931, 7963474368787232317L ^ l1), b<"v">(17008, 4263629477550444051L ^ l1), 0
                                    );
                                    akproperty[c<"m">(30592, 3479674501275136759L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(7445, 7594691987055841594L ^ l1), b<"v">(2535, 7718250784158549501L ^ l1), 0
                                    );
                                    akproperty[c<"m">(23829, 1302247529983416443L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(20521, 6893497966432279628L ^ l1), b<"v">(23578, 3907580449569656844L ^ l1), 0
                                    );
                                    akproperty[c<"m">(11874, 4857712674748689189L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(10238, 4057620991942208469L ^ l1), b<"v">(1431, 5400930785915439533L ^ l1), 0
                                    );
                                    akproperty[c<"m">(13730, 5570018598278000814L ^ l1)] = new PropertyReference1Impl(
                                       StorageESP.class, b<"v">(3024, 6216838320162211772L ^ l1), b<"v">(24547, 4532488289934496746L ^ l1), 0
                                    );
                                    V = akproperty;
                                    M = new StorageESP(j2);
                                    T = SettingFactory.P(
                                       M, b<"v">(5594, 3134323620547107239L ^ l1), qz.DEFAULT, i2, null, null, c<"m">(22491, 1800033876486165121L ^ l1), null
                                    );
                                    g = SettingFactory.r(M, b<"v">(20085, 4123128727707599470L ^ l1), false, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    B = SettingFactory.r(M, b<"v">(14665, 6358062663407809871L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    W = SettingFactory.T(
                                       M,
                                       b<"v">(26828, 6335490104473707702L ^ l1),
                                       new Color(
                                          c<"m">(30525, 7880843841440658043L ^ l1),
                                          c<"m">(29401, 5706138110661146547L ^ l1),
                                          c<"m">(30664, 56364448105214631L ^ l1),
                                          c<"m">(1312, 8302551796066467960L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::G,
                                       4,
                                       null
                                    );
                                    v = SettingFactory.r(M, b<"v">(5437, 2425019007208331550L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    h = SettingFactory.T(
                                       M,
                                       b<"v">(8369, 5655397513397316790L ^ l1),
                                       new Color(
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(22491, 1800033876486165121L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::SJ,
                                       4,
                                       null
                                    );
                                    D = SettingFactory.r(M, b<"v">(846, 7770081340108803923L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    o = SettingFactory.T(
                                       M,
                                       b<"v">(23299, 4863758813240710945L ^ l1),
                                       new Color(
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(1447, 5716519794184339626L ^ l1),
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::f,
                                       4,
                                       null
                                    );
                                    F = SettingFactory.r(M, b<"v">(309, 3534268207305493769L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    G = SettingFactory.T(
                                       M,
                                       b<"v">(27645, 1445350766981769176L ^ l1),
                                       new Color(
                                          c<"m">(19071, 8546129636152774434L ^ l1),
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::Sl,
                                       4,
                                       null
                                    );
                                    R = SettingFactory.r(M, b<"v">(8944, 1885717204968746746L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    C = SettingFactory.T(
                                       M,
                                       b<"v">(5638, 7580187831124433459L ^ l1),
                                       new Color(
                                          c<"m">(27988, 6378094801006700584L ^ l1),
                                          c<"m">(11953, 9071837663448919038L ^ l1),
                                          c<"m">(22169, 575731103224304617L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::S,
                                       4,
                                       null
                                    );
                                    p = SettingFactory.r(M, b<"v">(31026, 5244631798747821382L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    U = SettingFactory.T(
                                       M,
                                       b<"v">(2621, 4676457644458051086L ^ l1),
                                       new Color(
                                          c<"m">(6021, 2795648555187753724L ^ l1),
                                          c<"m">(17215, 6088527592793572928L ^ l1),
                                          c<"m">(329, 395970885332354079L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::R,
                                       4,
                                       null
                                    );
                                    H = SettingFactory.r(M, b<"v">(26540, 7500463906470062988L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    a = SettingFactory.T(
                                       M,
                                       b<"v">(4802, 3276171625738706594L ^ l1),
                                       new Color(
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(18025, 822854670331216659L ^ l1),
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::Sc,
                                       4,
                                       null
                                    );
                                    c = SettingFactory.r(M, b<"v">(12940, 7993880062581849777L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    S = SettingFactory.T(
                                       M,
                                       b<"v">(20633, 6583350254383062158L ^ l1),
                                       new Color(
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1),
                                          c<"m">(29916, 4381588344699367830L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::U,
                                       4,
                                       null
                                    );
                                    N = SettingFactory.r(M, b<"v">(22248, 1189930156774283968L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    X = SettingFactory.T(
                                       M,
                                       b<"v">(21495, 8443525898688847763L ^ l1),
                                       new Color(
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(329, 395970885332354079L ^ l1),
                                          c<"m">(25563, 1510097153636083413L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::t,
                                       4,
                                       null
                                    );
                                    e = SettingFactory.r(M, b<"v">(19253, 2879386139028670272L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    Q = SettingFactory.T(
                                       M,
                                       b<"v">(2263, 8722205677948765435L ^ l1),
                                       new Color(
                                          c<"m">(15199, 2563968708828102206L ^ l1),
                                          c<"m">(22998, 6020368587998600365L ^ l1),
                                          c<"m">(25563, 1510097153636083413L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::r,
                                       4,
                                       null
                                    );
                                    i = SettingFactory.r(M, b<"v">(15070, 6648377974650844833L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    s = SettingFactory.T(
                                       M,
                                       b<"v">(7428, 5088701145500225843L ^ l1),
                                       new Color(
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(31108, 8259613025451818189L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::M,
                                       4,
                                       null
                                    );
                                    q = SettingFactory.r(M, b<"v">(2945, 3661950826906519499L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    O = SettingFactory.T(
                                       M,
                                       b<"v">(21467, 2245684744267947984L ^ l1),
                                       new Color(
                                          c<"m">(17215, 6088527592793572928L ^ l1),
                                          c<"m">(17215, 6088527592793572928L ^ l1),
                                          c<"m">(329, 395970885332354079L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::L,
                                       4,
                                       null
                                    );
                                    d = SettingFactory.r(M, b<"v">(30852, 8830410794363876578L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    J = SettingFactory.T(
                                       M,
                                       b<"v">(21680, 366510958128388246L ^ l1),
                                       new Color(
                                          c<"m">(17215, 6088527592793572928L ^ l1),
                                          c<"m">(8223, 3253366601550488923L ^ l1),
                                          c<"m">(8223, 3253366601550488923L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::J,
                                       4,
                                       null
                                    );
                                    I = SettingFactory.T(
                                       M,
                                       b<"v">(29711, 8107562763557238798L ^ l1),
                                       new Color(
                                          c<"m">(17215, 6088527592793572928L ^ l1),
                                          c<"m">(8223, 3253366601550488923L ^ l1),
                                          c<"m">(8223, 3253366601550488923L ^ l1),
                                          c<"m">(25115, 4613487416644511563L ^ l1)
                                       ),
                                       l2,
                                       null,
                                       StorageESP::SQ,
                                       4,
                                       null
                                    );
                                    t = SettingFactory.r(M, b<"v">(19293, 8056308659315984200L ^ l1), true, null, null, c<"m">(22491, 1800033876486165121L ^ l1), k2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u0088\u00d5\u0002\u00c18\u00c6\u00f3\u0011\u0010\u00c1\u009a&Mw\u00c0\u00b2";
                                 k = "\u0088\u00d5\u0002\u00c18\u00c6\u00f3\u0011\u0010\u00c1\u009a&Mw\u00c0\u00b2".length();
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

                  s1 = ")\u00e9\u008aM\u00c3\u001e\u0002\u00eb\u0004*Y:\u00ef\u00f3[i8\u000ez10\u00ff\u00a9\u001dc\b\u00f7\u00de\u00e1\u0002\u00a4\u0084\u00dawE\u00f3\u00cd_\u008b\u00bb\u00e5W\u00cd?.?\u009bkU\u0019 \u0017{F\u001f\u00abh\t\f\u00fb\u00a8\u00cf4\u00fd\u0096\u0011\u0014+m\u00ba\u00a4D\u00d2";
                  k1 = ")\u00e9\u008aM\u00c3\u001e\u0002\u00eb\u0004*Y:\u00ef\u00f3[i8\u000ez10\u00ff\u00a9\u001dc\b\u00f7\u00de\u00e1\u0002\u00a4\u0084\u00dawE\u00f3\u00cd_\u008b\u00bb\u00e5W\u00cd?.?\u009bkU\u0019 \u0017{F\u001f\u00abh\t\f\u00fb\u00a8\u00cf4\u00fd\u0096\u0011\u0014+m\u00ba\u00a4D\u00d2"
                     .length();
                  c0 = 16;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24425;
      if (r[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])u.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               u.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ef", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = n[ix].getBytes("ISO-8859-1");
         r[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return r[ix];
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
         throw new RuntimeException("su/catlean/ef" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5645;
      if (y[ix] == null) {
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
         long jx = w[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])L.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               L.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ef", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         y[ix] = k;
      }

      return y[ix];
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
         throw new RuntimeException("su/catlean/ef" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
