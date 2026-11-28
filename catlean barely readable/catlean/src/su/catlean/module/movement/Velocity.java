package su.catlean.module.movement;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class Velocity extends Module {
   @NotNull
   public static final Velocity U;
   static final KProperty[] n;
   @NotNull
   private static final IntSetting j;
   @NotNull
   private static final EnumSetting V;
   @NotNull
   private static final EnumSetting v;
   @NotNull
   private static final KeybindSetting L;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting Z;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final FloatSetting X;
   @NotNull
   private static final GroupSetting u;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static Vec3 C;
   private static float c;
   private static boolean p;
   @NotNull
   private static final Queue i;
   @NotNull
   private static final Queue I;
   @NotNull
   private static final AtomicBoolean W;
   @Nullable
   private static ClientInput y;
   @Nullable
   private static Vec3 O;
   private static boolean g;
   private static String[] S;
   private static final long e = xf.a(2652011216686751820L, -2003555253973375227L, MethodHandles.lookup().lookupClass()).a(246893119058098L);
   private static final String[] h;
   private static final String[] o;
   private static final Map q = new HashMap(13);
   private static final long[] s;
   private static final Integer[] t;
   private static final Map w;

   private Velocity(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 108809079653049L;
      super(b<"q">(5791, 3528072213668228349L ^ ix), SubCategories.k(), null, jx, 4, null);
   }

   private final int S(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 85734895788179L;
      return ((Number)j.p(this, ix, n[0])).intValue();
   }

   private final void B(long var1, int var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 41027783418613L;
      j.E(this, ix, n[0], var3);
   }

   @NotNull
   public final y t(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 41170993903642L;
      return (y)V.p(this, ix, n[1]);
   }

   public final void H(long var1, @NotNull y var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 81934325909784L;
      String s1 = xm.a<"m">(-2577531830735212144L, var1);
      Intrinsics.checkNotNullParameter(var3, b<"q">(18545, 5311587880520633950L ^ var1));
      String sx = s1;
      V.E(this, ix, n[1], var3);
      if (sx != null) {
         int jx = xm.a<"m">(-2575908863825173750L, var1);
         xm.a<"m">(++jx, -2571823324027398821L, var1);
      }
   }

   private final y H(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ e;
      long jx = ix ^ 49683739291898L;
      return (y)v.p(this, jx, n[2]);
   }

   private final void m(y var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 137089168709996L;
      v.E(this, ix, n[2], var1);
   }

   private final Keybind C(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ e;
      long jx = ix ^ 90015595996217L;
      return (dd)L.p(this, jx, n[3]);
   }

   private final boolean I(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 118400380616892L;
      return (Boolean)J.p(this, jx, n[4]);
   }

   private final boolean A(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 24656590557068L;
      return (Boolean)d.p(this, jx, n[5]);
   }

   private final boolean T(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ e;
      long jx = ix ^ 108847865000400L;
      return (Boolean)Z.p(this, jx, n[c<"a">(31075, 4062924188240158933L ^ ix)]);
   }

   private final boolean h(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 4367148702025L;
      return (Boolean)a.p(this, jx, n[c<"a">(13451, 2850171583071471035L ^ ix)]);
   }

   private final float X(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 34085020130500L;
      return ((Number)X.p(this, ix, n[c<"a">(31595, 566870865206742997L ^ var1)])).floatValue();
   }

   private final Condition m(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 84220467757821L;
      return (nl)u.p(this, jx, n[c<"a">(21286, 8189114306424519098L ^ ix)]);
   }

   private final boolean x(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 45221649578452L;
      return (Boolean)N.p(this, ix, n[c<"a">(7856, 4111712000123883286L ^ var1)]);
   }

   private final boolean w(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 111449430828279L;
      return (Boolean)r.p(this, ix, n[c<"a">(27886, 2352962106835492965L ^ var1)]);
   }

   private final boolean i(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 123374495657730L;
      return (Boolean)B.p(this, ix, n[c<"a">(16215, 989233576446195749L ^ var1)]);
   }

   @Nullable
   public final Vec3 s() {
      return O;
   }

   public final void s(@Nullable Vec3 var1) {
      O = var1;
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   @Flow
   private final void D(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   public final void J(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 25569852329413L;
      long jx = var1 ^ 86584271042140L;
      this.B(ix, c<"a">(12704, 3002932124743530693L ^ var1));
      xm.a<"m">(8196505626024369173L, var1);
      this.m(su.catlean.model.enums.y.OFF, jx);

      try {
         if (xm.a<"m">(8198128628899516047L, var1) != 0) {
            xm.a<"m">("P25bhb", 8187137380807774366L, var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8146754332578044432L, var1);
      }
   }

   @Flow
   private final void N(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   @Flow
   private final void G(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   @Flow
   private final void e(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   private final void k(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   private final void Y(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   @Flow
   private final void S(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Velocity.txt]
   }

   private static final boolean N() {
      long ix = e ^ 70712509953485L;
      long i1 = ix ^ 19312260230053L;
      int jx = (int)((ix ^ 19312260230053L) >>> 32);
      int k = (int)((ix ^ 19312260230053L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      String sx = xm.a<"m">(4551717202386162304L, ix);

      try {
         boolean flag = U.A(jx, (char)k, (short)l);
         if (sx != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4583029702848877701L, ix);
      }

      return false;
   }

   private static final boolean V() {
      long ix = e ^ 14191895052264L;
      long i1 = ix ^ 79973259294533L;
      int jx = (int)((ix ^ 79973259294533L) >>> 48);
      int k = (int)((ix ^ 79973259294533L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      return U.h((char)jx, k, (char)l);
   }

   static {
      long l1 = e ^ 56196776607835L;
      long l6 = l1 ^ 1895957193058L;
      int i2 = (int)((l1 ^ 1895957193058L) >>> 48);
      int j2 = (int)((l1 ^ 1895957193058L) << 16 >>> 32);
      int k2 = (int)(l6 << 48 >>> 48);
      l6 = l1 ^ 30532753104202L;
      int l2 = (int)((l1 ^ 30532753104202L) >>> 32);
      int i3 = (int)((l1 ^ 30532753104202L) << 32 >>> 48);
      int j3 = (int)(l6 << 48 >>> 48);
      long k3 = l1 ^ 138831683828278L;
      long l3 = l1 ^ 98536979519984L;
      long i4 = l1 ^ 46615455140173L;
      long j4 = l1 ^ 48525191524332L;
      l6 = l1 ^ 61752885252930L;
      int k4 = (int)((l1 ^ 61752885252930L) >>> 48);
      int l4 = (int)((l1 ^ 61752885252930L) << 16 >>> 32);
      int i5 = (int)(l6 << 48 >>> 48);
      long j5 = l1 ^ 49736383063445L;
      long k5 = l1 ^ 122523944622253L;
      String[] astring1 = new String[4];
      xm.a<"m">(astring1, 743917781912435194L, l1);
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
      String s1 = "<encrypted string table #2 — raw/blobs/Velocity/2.txt>";
      int k1 = 6085 /* encrypted table #0, raw/blobs/Velocity/0.txt */;
      char c0 = ' ';
      int l5 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l5, l5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l5 += c0) >= k1) {
                     h = astring;
                     o = new String[46];
                     w = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[21];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/Velocity/3.txt>";
                     int k = 634 /* encrypted table #1, raw/blobs/Velocity/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i6 = jx++;
                        long j6 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j6;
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
                           long k6 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i6] = k6;
                                 if (b0 >= k) {
                                    s = along;
                                    t = new Integer[21];
                                    KProperty[] akproperty = new KProperty[c<"a">(1884, 6208251963453977919L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       Velocity.class, b<"q">(16985, 2729175508384256754L ^ l1), b<"q">(70, 8057175353465458912L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       Velocity.class, b<"q">(32719, 8402674358989369204L ^ l1), b<"q">(26598, 8474052659599718230L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       Velocity.class, b<"q">(411, 8987486193297903882L ^ l1), b<"q">(937, 6055265578600354584L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(2645, 5558580751046433504L ^ l1), b<"q">(19763, 6054171623922474404L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(28891, 6012762622784151625L ^ l1), b<"q">(142, 8437009573759995942L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(3536, 1431988128143269246L ^ l1), b<"q">(31337, 7930219935535147717L ^ l1), 0
                                    );
                                    akproperty[c<"a">(11266, 3361662787437796983L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(24288, 5643653445387423326L ^ l1), b<"q">(15857, 5231484757675797835L ^ l1), 0
                                    );
                                    akproperty[c<"a">(21919, 6134535050113542121L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(19429, 1332907158752926546L ^ l1), b<"q">(32531, 8145734765249310606L ^ l1), 0
                                    );
                                    akproperty[c<"a">(7695, 1922379428620643427L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(31927, 1240359880534699019L ^ l1), b<"q">(21612, 6466404778329834748L ^ l1), 0
                                    );
                                    akproperty[c<"a">(29903, 8269832091898431138L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(10048, 6185849932757137407L ^ l1), b<"q">(4728, 6923539579768816321L ^ l1), 0
                                    );
                                    akproperty[c<"a">(9077, 7290117558743535892L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(17604, 1401245508987163741L ^ l1), b<"q">(22840, 6224848227011168679L ^ l1), 0
                                    );
                                    akproperty[c<"a">(19747, 8371183363961454412L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(17414, 695778824439764146L ^ l1), b<"q">(4898, 5988642244757373873L ^ l1), 0
                                    );
                                    akproperty[c<"a">(22123, 7212394099175220252L ^ l1)] = new PropertyReference1Impl(
                                       Velocity.class, b<"q">(30342, 1594972022810748453L ^ l1), b<"q">(6202, 2312725403719518357L ^ l1), 0
                                    );
                                    n = akproperty;
                                    U = new Velocity((char)i2, j2, k2);
                                    j = SettingFactory.i(
                                       U,
                                       i4,
                                       b<"q">(5866, 3765769229863306834L ^ l1),
                                       c<"a">(17111, 7331410967845761214L ^ l1),
                                       new IntRange(1, c<"a">(6839, 4695686521708357853L ^ l1)),
                                       null,
                                       null,
                                       c<"a">(17470, 1853943676354590297L ^ l1),
                                       null
                                    );
                                    V = SettingFactory.P(
                                       U,
                                       b<"q">(11744, 8392342396109618554L ^ l1),
                                       su.catlean.model.enums.y.NONE,
                                       l3,
                                       null,
                                       null,
                                       c<"a">(16215, 989130171927235893L ^ l1),
                                       null
                                    );
                                    v = SettingFactory.P(
                                       U,
                                       b<"q">(8485, 1042785359081140632L ^ l1),
                                       su.catlean.model.enums.y.NONE,
                                       l3,
                                       null,
                                       null,
                                       c<"a">(16215, 989130171927235893L ^ l1),
                                       null
                                    );
                                    L = SettingFactory.B(
                                       l2,
                                       U,
                                       b<"q">(15380, 7188608619204832394L ^ l1),
                                       new Keybind(c<"a">(6260, 1959040819982379537L ^ l1), k3, false, false, c<"a">(11266, 3361662787437796983L ^ l1), null),
                                       (char)i3,
                                       null,
                                       null,
                                       c<"a">(16215, 989130171927235893L ^ l1),
                                       (short)j3,
                                       null
                                    );
                                    J = SettingFactory.r(U, b<"q">(23722, 3964929841079520310L ^ l1), true, null, null, c<"a">(16215, 989130171927235893L ^ l1), j5, null);
                                    d = SettingFactory.r(U, b<"q">(6165, 8525571499148822711L ^ l1), false, null, null, c<"a">(16215, 989130171927235893L ^ l1), j5, null);
                                    Z = SettingFactory.r(U, b<"q">(8389, 4150349934689415268L ^ l1), true, null, Velocity::N, 4, j5, null);
                                    a = SettingFactory.r(U, b<"q">(15139, 4434847408948308868L ^ l1), false, null, null, c<"a">(16215, 989130171927235893L ^ l1), j5, null);
                                    X = SettingFactory.H(
                                       U,
                                       b<"q">(30504, 6008168741439154061L ^ l1),
                                       5.0F,
                                       RangesKt.rangeTo(2.0F, 10.0F),
                                       null,
                                       Velocity::V,
                                       c<"a">(7695, 1922379428620643427L ^ l1),
                                       null,
                                       j4
                                    );
                                    u = SettingFactory.f(U, b<"q">(13907, 1022704298637453000L ^ l1), ConditionMode.BOOLS, null, 4, k5, null);
                                    N = SettingFactory.r(
                                       U,
                                       b<"q">(23076, 1900424794598410894L ^ l1),
                                       true,
                                       U.m((short)k4, l4, i5),
                                       null,
                                       c<"a">(7695, 1922379428620643427L ^ l1),
                                       j5,
                                       null
                                    );
                                    r = SettingFactory.r(
                                       U,
                                       b<"q">(20951, 8696839777451704655L ^ l1),
                                       true,
                                       U.m((short)k4, l4, i5),
                                       null,
                                       c<"a">(7695, 1922379428620643427L ^ l1),
                                       j5,
                                       null
                                    );
                                    B = SettingFactory.r(
                                       U,
                                       b<"q">(12200, 7981974028742819646L ^ l1),
                                       true,
                                       U.m((short)k4, l4, i5),
                                       null,
                                       c<"a">(7695, 1922379428620643427L ^ l1),
                                       j5,
                                       null
                                    );
                                    Vec3 vec3 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, b<"q">(22922, 7002439177577204028L ^ l1));
                                    C = vec3;
                                    i = new LinkedList();
                                    I = new LinkedList();
                                    W = new AtomicBoolean();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i6] = k6;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "`\u00dd\u0081j\u00e7\u0082X\u00c0G\u0018mh\u00d5\u00aeb\u00cd";
                                 k = "`\u00dd\u0081j\u00e7\u0082X\u00c0G\u0018mh\u00d5\u00aeb\u00cd".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i6 = jx++;
                           j6 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l5);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l5 += c0) < k1) {
                     c0 = s1.charAt(l5);
                     continue label54;
                  }

                  s1 = "=\u00f6\u00b9\u00dd\u0018\u00a6\u00a5\u000e\u00fc5Q\u00fb\u00d7\u00ba\u0094\u00de\u00c6\u00a5\u001dC\u0013@=\u0086\u0015C\u000bl\",\u001d}\u008a\u00a2\u00e5-\u00ba\u00a1\u00a2\u00ffh\u00af|\u000f\b\n\u00e4h\u0018@8:\u00a6\u00f5</!\u00ab\u0086\u00f6\u00f9\u008a\u00a8J'9\u00e8K\u00eft\u0082!\u008a";
                  k1 = "=\u00f6\u00b9\u00dd\u0018\u00a6\u00a5\u000e\u00fc5Q\u00fb\u00d7\u00ba\u0094\u00de\u00c6\u00a5\u001dC\u0013@=\u0086\u0015C\u000bl\",\u001d}\u008a\u00a2\u00e5-\u00ba\u00a1\u00a2\u00ffh\u00af|\u000f\b\n\u00e4h\u0018@8:\u00a6\u00f5</!\u00ab\u0086\u00f6\u00f9\u008a\u00a8J'9\u00e8K\u00eft\u0082!\u008a"
                     .length();
                  c0 = '0';
                  l5 = -1;
            }

            s2 = s1.substring(++l5, l5 + c0);
            b1 = 0;
         }
      }
   }

   public static void w(String[] var0) {
      S = var0;
   }

   public static String[] L() {
      return S;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23373;
      if (o[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])q.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bo", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = h[ix].getBytes("ISO-8859-1");
         o[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return o[ix];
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
         throw new RuntimeException("su/catlean/bo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14737;
      if (t[ix] == null) {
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
         long jx = s[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])w.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               w.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bo", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         t[ix] = k;
      }

      return t[ix];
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
         throw new RuntimeException("su/catlean/bo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
