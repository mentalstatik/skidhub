package su.catlean.module.movement;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.EventPlayerTravel;
import su.catlean.event.events.player.ShouldDismountEvent;
import su.catlean.module.Module;

public final class VehicleFly extends Module {
   @NotNull
   public static final VehicleFly Z;
   static final KProperty[] P;
   @NotNull
   private static final EnumSetting p;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final FloatSetting c;
   @NotNull
   private static final GroupSetting g;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final FloatSetting q;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final IntSetting J;
   @NotNull
   private static final IntSetting N;
   @NotNull
   private static final FloatSetting L;
   @NotNull
   private static final ArrayList n;
   private static int Q;
   private static int X;
   private static boolean M;
   private static boolean W;
   private static boolean B;
   private static final long a = xf.a(7200874740945279364L, 6258603642965646175L, MethodHandles.lookup().lookupClass()).a(6376442303582L);
   private static final String[] h;
   private static final String[] s;
   private static final Map t = new HashMap(13);
   private static final long[] v;
   private static final Integer[] y;
   private static final Map F;

   private VehicleFly(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 17241256181552L;
      super(b<"v">(9428, 4754149593125741078L ^ ix), SubCategories.k(), null, jx, 4, null);
   }

   private final z4 a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 20026262746550L;
      return (z4)p.p(this, ix, P[0]);
   }

   private final boolean L(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 59659746398834L;
      return (Boolean)d.p(this, jx, P[1]);
   }

   private final boolean c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 17186659303499L;
      return (Boolean)o.p(this, ix, P[2]);
   }

   private final boolean k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 69651374135969L;
      return (Boolean)C.p(this, ix, P[3]);
   }

   private final boolean H(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 57149493013157L;
      return (Boolean)j.p(this, jx, P[4]);
   }

   private final float d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 83355516399695L;
      return ((Number)i.p(this, ix, P[5])).floatValue();
   }

   private final float n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 120517539888118L;
      return ((Number)c.p(this, ix, P[c<"s">(8849, 3182400877431500336L ^ var1)])).floatValue();
   }

   private final Condition J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 36912127521681L;
      return (nl)g.p(this, ix, P[c<"s">(26544, 3529867638296879961L ^ var1)]);
   }

   private final float b(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 102720430152250L;
      return ((Number)w.p(this, ix, P[c<"s">(21939, 8903116499715930317L ^ var1)])).floatValue();
   }

   private final boolean R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 78999586176739L;
      return (Boolean)u.p(this, ix, P[c<"s">(4448, 5565787606504970440L ^ var1)]);
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 131965810325779L;
      return (Boolean)R.p(this, ix, P[c<"s">(29177, 1538984300909313959L ^ var1)]);
   }

   private final boolean r(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 101022333816756L;
      return (Boolean)r.p(this, jx, P[c<"s">(10117, 1297494322248949604L ^ ix)]);
   }

   private final boolean x(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 13116549032997L;
      return (Boolean)D.p(this, ix, P[c<"s">(30534, 2283360574082772017L ^ var1)]);
   }

   private final float q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 45794757916466L;
      return ((Number)q.p(this, ix, P[c<"s">(14242, 3326014074577549279L ^ var1)])).floatValue();
   }

   private final boolean M(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 139483763841777L;
      return (Boolean)e.p(this, jx, P[c<"s">(2688, 2572590414023911224L ^ ix)]);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 15711591390406L;
      return (Boolean)I.p(this, ix, P[c<"s">(11188, 7719524236011307048L ^ var1)]);
   }

   private final boolean y(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 113747058300765L;
      return (Boolean)U.p(this, jx, P[c<"s">(23645, 1664346202741980253L ^ ix)]);
   }

   private final int i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 60848685148160L;
      return ((Number)J.p(this, ix, P[c<"s">(9658, 8947187431763524346L ^ var1)])).intValue();
   }

   private final int I(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long jx = ix ^ 63312794393262L;
      return ((Number)N.p(this, jx, P[c<"s">(6638, 2590261611089294343L ^ ix)])).intValue();
   }

   private final float S(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 19960294024475L;
      return ((Number)L.p(this, ix, P[c<"s">(25906, 8642192577790162796L ^ var1)])).floatValue();
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleFly.txt]
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleFly.txt]
   }

   private final float h(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 9077274143849L;
      Module[] a_7 = xm.a<"m">(2845022206344552460L, ix);

      boolean flag;
      label34: {
         label33: {
            try {
               flag = B;
               if (a_7 != null) {
                  break label34;
               }

               if (!B) {
                  break label33;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 2835479130891207083L, ix);
            }

            flag = false;
            break label34;
         }

         flag = true;
      }

      try {
         B = flag;
         if (B) {
            return this.q(jx);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2835479130891207083L, ix);
      }

      return -this.q(jx);
   }

   private final void T(ServerboundMoveVehiclePacket var1, long var2) {
      var2 = a ^ var2;
      long l = var2 ^ 125255611168064L;
      int ix = (int)((var2 ^ 125255611168064L) >>> 32);
      int jx = (int)((var2 ^ 125255611168064L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      n.add(var1);
      lh.r(ix, (Packet)var1, jx, k);
   }

   private final void Q(Entity param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleFly.txt]
   }

   private final void s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 131199915758304L;
      long jx = var1 ^ 96136079283632L;
      long k = var1 ^ 130159256041400L;
      Module[] a_71 = xm.a<"m">(1102515188647796L, var1);
      Iterator iterator = lz.M(ix).entitiesForRendering().iterator();
      Module[] a_7 = a_71;

      while (iterator.hasNext()) {
         a_71 = (Module[])iterator.next();
         Intrinsics.checkNotNullExpressionValue(a_71, b<"v">(12524, 5507725158768798498L ^ var1));
         Entity entity = (Entity)a_71;

         label28: {
            try {
               l = entity instanceof Boat;
               if (a_7 != null) {
                  break label28;
               }

               if (l == 0) {
                  continue;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 9503198413055699L, var1);
            }

            double d0;
            l = (d0 = lz.l(k).distanceToSqr(entity) - 25.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1);
         }

         if (l <= 0) {
            EntityHitResult entityhitresult = new EntityHitResult(entity, ((Boat)entity).getBoundingBox().getCenter());
            MultiPlayerGameMode multiplayergamemode = lz.B(jx).gameMode;
            Intrinsics.checkNotNull(multiplayergamemode);
            multiplayergamemode.interact((Player)lz.l(k), entity, entityhitresult, InteractionHand.MAIN_HAND);
            break;
         }
      }
   }

   @Flow
   private final void q(ShouldDismountEvent var1) {
      long ix = a ^ 65924575994879L;
      int jx = (int)((ix ^ 87565204445374L) >>> 48);
      long k = (ix ^ 87565204445374L) << 16 >>> 16;

      try {
         if (this.H((short)jx, k)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5627802446553458923L, ix);
      }
   }

   @Flow
   private final void b(EventPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleFly.txt]
   }

   @Flow
   private final void G(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleFly.txt]
   }

   @Flow
   private final void u(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleFly.txt]
   }

   private static final boolean X() {
      long ix = a ^ 75488095532875L;
      long jx = ix ^ 9786738510474L;
      return Z.x(jx);
   }

   private static final boolean T() {
      long ix = a ^ 51939309027901L;
      long i1 = ix ^ 17465017074820L;
      int jx = (int)((ix ^ 17465017074820L) >>> 32);
      int k = (int)((ix ^ 17465017074820L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return Z.y(jx, (short)k, (char)l);
   }

   private static final boolean Q() {
      long ix = a ^ 68318555196121L;
      long i1 = ix ^ 34075515931744L;
      int jx = (int)((ix ^ 34075515931744L) >>> 32);
      int k = (int)((ix ^ 34075515931744L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return Z.y(jx, (short)k, (char)l);
   }

   static {
      long l1 = a ^ 65354732030066L;
      long i2 = l1 ^ 33352640486256L;
      long j2 = l1 ^ 102591377435143L;
      long k2 = l1 ^ 125589325706799L;
      long k5 = l1 ^ 110560827757762L;
      int l2 = (int)((l1 ^ 110560827757762L) >>> 48);
      int i3 = (int)((l1 ^ 110560827757762L) << 16 >>> 48);
      int j3 = (int)(k5 << 32 >>> 32);
      long k3 = l1 ^ 8268890079283L;
      long l3 = l1 ^ 7263896848970L;
      long i4 = l1 ^ 63524631852575L;
      long j4 = l1 ^ 75626635474802L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[67];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/VehicleFly/2.txt>";
      int k1 = 7675 /* encrypted table #0, raw/blobs/VehicleFly/0.txt */;
      char c0 = ' ';
      int k4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k4, k4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k4 += c0) >= k1) {
                     h = astring;
                     s = new String[67];
                     F = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[35];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/VehicleFly/3.txt>";
                     int k = 1136 /* encrypted table #1, raw/blobs/VehicleFly/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l4 = jx++;
                        long i5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i5;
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
                           long j5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l4] = j5;
                                 if (b0 >= k) {
                                    v = along;
                                    y = new Integer[35];
                                    KProperty[] akproperty = new KProperty[c<"s">(26802, 2411963609446394409L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(251, 3758584990926962340L ^ l1), b<"v">(12728, 121125708591976422L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(12846, 1646626486063418476L ^ l1), b<"v">(19949, 8339959970000352148L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(16583, 617897094937231010L ^ l1), b<"v">(24697, 8472990427310399029L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(11837, 6965144971961978958L ^ l1), b<"v">(32339, 5473750242389491774L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(13792, 1964976446677961658L ^ l1), b<"v">(15217, 7713830878754161979L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(19475, 3771829011887108700L ^ l1), b<"v">(4922, 9021741564852071764L ^ l1), 0
                                    );
                                    akproperty[c<"s">(18202, 5887717564259075483L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(1830, 6271842840983468356L ^ l1), b<"v">(2546, 4718358348519700403L ^ l1), 0
                                    );
                                    akproperty[c<"s">(12161, 7042909487955438876L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(1556, 1511548740375574628L ^ l1), b<"v">(7417, 5219922525243073159L ^ l1), 0
                                    );
                                    akproperty[c<"s">(22133, 6319490874538824897L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(14696, 6171407132368258848L ^ l1), b<"v">(25204, 3153549791885368348L ^ l1), 0
                                    );
                                    akproperty[c<"s">(29622, 4802847913816830242L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(19451, 2937786401286108585L ^ l1), b<"v">(13451, 1687070219487726296L ^ l1), 0
                                    );
                                    akproperty[c<"s">(19015, 7027011652927293641L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(15385, 2447484736349192813L ^ l1), b<"v">(2620, 2643303460230788220L ^ l1), 0
                                    );
                                    akproperty[c<"s">(19463, 5769427237003988612L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(28445, 3338598835999740256L ^ l1), b<"v">(23240, 8368016241871594682L ^ l1), 0
                                    );
                                    akproperty[c<"s">(10732, 2254956813041953661L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(16557, 6795547451244723940L ^ l1), b<"v">(32441, 7826282087686242502L ^ l1), 0
                                    );
                                    akproperty[c<"s">(16885, 5799739429176378233L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(12783, 6420566049013616521L ^ l1), b<"v">(13526, 6570592358423906963L ^ l1), 0
                                    );
                                    akproperty[c<"s">(7304, 2272622705240301118L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(19826, 1270712943885169442L ^ l1), b<"v">(19363, 4405616918094656972L ^ l1), 0
                                    );
                                    akproperty[c<"s">(26919, 929254655770438560L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(8006, 4843109243402477837L ^ l1), b<"v">(15317, 5596258160663676306L ^ l1), 0
                                    );
                                    akproperty[c<"s">(17980, 2413517037416088746L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(15841, 910138449108288423L ^ l1), b<"v">(12122, 1583495698899980592L ^ l1), 0
                                    );
                                    akproperty[c<"s">(32020, 5727858919677312906L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(10327, 5642114423562753547L ^ l1), b<"v">(21868, 1369031354427222809L ^ l1), 0
                                    );
                                    akproperty[c<"s">(13932, 1397068418437281013L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(15269, 4611203256270308806L ^ l1), b<"v">(32604, 3860270272349405500L ^ l1), 0
                                    );
                                    akproperty[c<"s">(23958, 1508107937402330883L ^ l1)] = new PropertyReference1Impl(
                                       VehicleFly.class, b<"v">(6947, 1317487464808408423L ^ l1), b<"v">(27622, 6512570776498083230L ^ l1), 0
                                    );
                                    P = akproperty;
                                    Z = new VehicleFly((short)l2, (short)i3, j3);
                                    p = SettingFactory.P(
                                       Z, b<"v">(21729, 490450322341276336L ^ l1), z4.Packet, k2, null, null, c<"s">(30534, 2283358216420406745L ^ l1), null
                                    );
                                    d = SettingFactory.r(Z, b<"v">(29833, 4276334993796434664L ^ l1), false, null, null, c<"s">(30534, 2283358216420406745L ^ l1), l3, null);
                                    o = SettingFactory.r(Z, b<"v">(31207, 783231592756184982L ^ l1), false, null, null, c<"s">(30534, 2283358216420406745L ^ l1), l3, null);
                                    C = SettingFactory.r(Z, b<"v">(25267, 2987677016839789705L ^ l1), true, null, null, c<"s">(30534, 2283358216420406745L ^ l1), l3, null);
                                    j = SettingFactory.r(Z, b<"v">(3553, 1725806510813705111L ^ l1), true, null, null, c<"s">(30534, 2283358216420406745L ^ l1), l3, null);
                                    i = SettingFactory.H(
                                       Z,
                                       b<"v">(17754, 6821111928365005630L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 25.0F),
                                       null,
                                       null,
                                       c<"s">(21489, 4441123288591405421L ^ l1),
                                       null,
                                       k3
                                    );
                                    c = SettingFactory.H(
                                       Z,
                                       b<"v">(29012, 7538536392010010371L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.0F, 10.0F),
                                       null,
                                       null,
                                       c<"s">(15727, 361493557586264042L ^ l1),
                                       null,
                                       k3
                                    );
                                    g = SettingFactory.f(Z, b<"v">(5051, 1974374056085482967L ^ l1), null, null, c<"s">(8849, 3182479947017707531L ^ l1), j4, null);
                                    w = SettingFactory.H(
                                       Z,
                                       b<"v">(30769, 731690406817760882L ^ l1),
                                       0.0F,
                                       RangesKt.rangeTo(0.0F, 10.0F),
                                       Z.J(j2),
                                       null,
                                       c<"s">(23645, 1664257051866144461L ^ l1),
                                       null,
                                       k3
                                    );
                                    u = SettingFactory.r(
                                       Z, b<"v">(12975, 7724055018295577851L ^ l1), false, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    R = SettingFactory.r(
                                       Z, b<"v">(30324, 1260190936375625761L ^ l1), true, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    r = SettingFactory.r(
                                       Z, b<"v">(12836, 8615616979729370195L ^ l1), false, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    D = SettingFactory.r(
                                       Z, b<"v">(2218, 3000864659099907777L ^ l1), false, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    q = SettingFactory.X(Z, b<"v">(30973, 7314781512375404196L ^ l1), i4, 0.1F, RangesKt.rangeTo(0.0F, 10.0F), Z.J(j2), VehicleFly::X);
                                    e = SettingFactory.r(
                                       Z, b<"v">(15923, 3896116388182605914L ^ l1), true, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    I = SettingFactory.r(
                                       Z, b<"v">(25980, 8216565367441103666L ^ l1), true, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    U = SettingFactory.r(
                                       Z, b<"v">(24993, 3128237703591468954L ^ l1), false, Z.J(j2), null, c<"s">(21939, 8903143276805265210L ^ l1), l3, null
                                    );
                                    J = SettingFactory.L(
                                       Z,
                                       b<"v">(3733, 8063168660249571533L ^ l1),
                                       c<"s">(29177, 1539069516011221881L ^ l1),
                                       new IntRange(1, c<"s">(22416, 4790280220946109723L ^ l1)),
                                       Z.J(j2),
                                       i2,
                                       VehicleFly::T
                                    );
                                    N = SettingFactory.L(
                                       Z,
                                       b<"v">(18840, 6809248932304533474L ^ l1),
                                       c<"s">(29177, 1539069516011221881L ^ l1),
                                       new IntRange(1, c<"s">(28809, 3016392536274022938L ^ l1)),
                                       Z.J(j2),
                                       i2,
                                       VehicleFly::Q
                                    );
                                    L = SettingFactory.H(
                                       Z,
                                       b<"v">(21745, 5014681930489113238L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       Z.J(j2),
                                       null,
                                       c<"s">(23645, 1664257051866144461L ^ l1),
                                       null,
                                       k3
                                    );
                                    n = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = j5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00df\u0099~~\u0083!\u00ab\u00de\u00b8\u00af\u0087\u009aCZ\u0086\u00ea";
                                 k = "\u00df\u0099~~\u0083!\u00ab\u00de\u00b8\u00af\u0087\u009aCZ\u0086\u00ea".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = jx++;
                           i5 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k4 += c0) < k1) {
                     c0 = s1.charAt(k4);
                     continue label54;
                  }

                  s1 = "\u000f\u009c\u001a\u00bf\u00af\u00ebZ\u00d2\u00ba\u00b1\u00ec\u00d7{\u00e3\u000en &\u00d0\u00d8]!\u00e3~#\u009c\u00bc\u008aB\u00b6\u0010\u00b2\u0089D\u0013\u00d4\u0019B\u00c0o1,\u0092V0\u00ce?\u0006K";
                  k1 = "\u000f\u009c\u001a\u00bf\u00af\u00ebZ\u00d2\u00ba\u00b1\u00ec\u00d7{\u00e3\u000en &\u00d0\u00d8]!\u00e3~#\u009c\u00bc\u008aB\u00b6\u0010\u00b2\u0089D\u0013\u00d4\u0019B\u00c0o1,\u0092V0\u00ce?\u0006K"
                     .length();
                  c0 = 16;
                  k4 = -1;
            }

            s2 = s1.substring(++k4, k4 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23123;
      if (s[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])t.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bb", exception);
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
         s[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return s[ix];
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
         throw new RuntimeException("su/catlean/bb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26301;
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
         long jx = v[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])F.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               F.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bb", exception);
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
         throw new RuntimeException("su/catlean/bb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
