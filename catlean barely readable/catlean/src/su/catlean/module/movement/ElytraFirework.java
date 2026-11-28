package su.catlean.module.movement;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PostSyncEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.game.oy;
import su.catlean.game.v1;
import su.catlean.game.w;
import su.catlean.game.x;
import su.catlean.model.enums.n;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ElytraFirework extends Module {
   @NotNull
   public static final ElytraFirework c;
   static final KProperty[] s;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final BoolSetting Kq;
   @NotNull
   private static final IntSetting K9;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final IntSetting J;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final FloatSetting h;
   @NotNull
   private static final FloatSetting N;
   @NotNull
   private static final FloatSetting O;
   @NotNull
   private static final FloatSetting n;
   @NotNull
   private static final FloatSetting KE;
   @NotNull
   private static final FloatSetting u;
   @NotNull
   private static final FloatSetting X;
   @NotNull
   private static final FloatSetting g;
   @NotNull
   private static final FloatSetting o;
   @NotNull
   private static final FloatSetting v;
   @NotNull
   private static final FloatSetting Y;
   @NotNull
   private static final FloatSetting KA;
   @NotNull
   private static final FloatSetting y;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final FloatSetting I;
   @NotNull
   private static final FloatSetting P;
   @NotNull
   private static final FloatSetting r;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final oy S;
   @NotNull
   private static final oy H;
   @NotNull
   private static final oy q;
   @NotNull
   private static final oy V;
   private static boolean C;
   @Nullable
   private static v1 G;
   @Nullable
   private static Direction T;
   private static boolean M;
   @Nullable
   private static AABB a;
   @Nullable
   private static AABB d;
   @Nullable
   private static Vec3 Q;
   @NotNull
   private static final HashMap U;
   @NotNull
   private static HashMap KD;
   private static String F;
   private static final long ab = xf.a(-6844393683850086369L, 1417522219889080749L, MethodHandles.lookup().lookupClass()).a(208649621225674L);
   private static final String[] fb;
   private static final String[] gb;
   private static final Map hb = new HashMap(13);
   private static final long[] lb;
   private static final Integer[] mb;
   private static final Map nb;

   private ElytraFirework(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 53586237985267L;
      super(b<"p">(21240, 7029373108821305173L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final float QX(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 107950171451312L;
      return ((Number)w.p(this, ix, s[0])).floatValue();
   }

   private final boolean V(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 105952803908104L;
      return (Boolean)Kq.p(this, ix, s[1]);
   }

   private final int Q8(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 15819041900466L;
      return ((Number)K9.p(this, ix, s[2])).intValue();
   }

   private final boolean Qp(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 15103567927706L;
      return (Boolean)t.p(this, ix, s[3]);
   }

   private final boolean a(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 86022731740153L;
      return (Boolean)j.p(this, ix, s[4]);
   }

   private final int QD(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 83529191073519L;
      return ((Number)J.p(this, ix, s[5])).intValue();
   }

   private final boolean X(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 45996873018893L;
      return (Boolean)W.p(this, ix, s[c<"w">(23287, 2158496023784759725L ^ var1)]);
   }

   private final boolean Qo(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 15269388596226L;
      return (Boolean)L.p(this, ix, s[c<"w">(9994, 3225450442103490138L ^ var1)]);
   }

   private final boolean T(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 1420746457283L;
      return (Boolean)e.p(this, ix, s[c<"w">(7961, 8813391175933266571L ^ var1)]);
   }

   private final boolean Qd(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 19852905132235L;
      return (Boolean)B.p(this, ix, s[c<"w">(16529, 1096208920212399375L ^ var1)]);
   }

   private final boolean QL(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ ab;
      long jx = ix ^ 33182376080369L;
      return (Boolean)p.p(this, jx, s[c<"w">(12419, 3462981058676889096L ^ ix)]);
   }

   private final boolean x(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 33206377308154L;
      return (Boolean)D.p(this, ix, s[c<"w">(6186, 7568689810503324291L ^ var1)]);
   }

   private final float c(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 75976970444334L;
      return ((Number)R.p(this, ix, s[c<"w">(22057, 8268499656880708935L ^ var1)])).floatValue();
   }

   private final float n(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 131021728052232L;
      return ((Number)h.p(this, ix, s[c<"w">(20561, 6012096747573162280L ^ var1)])).floatValue();
   }

   private final float QZ(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 25119631827928L;
      return ((Number)N.p(this, ix, s[c<"w">(13331, 7851216590773338759L ^ var1)])).floatValue();
   }

   private final float m(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 68690333372549L;
      return ((Number)O.p(this, ix, s[c<"w">(26391, 7077475928412578548L ^ var1)])).floatValue();
   }

   private final float QO(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 123604877471219L;
      return ((Number)n.p(this, ix, s[c<"w">(18568, 2279100438340710428L ^ var1)])).floatValue();
   }

   private final float r(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 4877246633105L;
      return ((Number)KE.p(this, jx, s[c<"w">(23609, 1828529384299388395L ^ ix)])).floatValue();
   }

   private final float N(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ ab;
      long jx = ix ^ 133851467700343L;
      return ((Number)u.p(this, jx, s[c<"w">(1580, 2383221886484564779L ^ ix)])).floatValue();
   }

   private final float Qb(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 94737881578979L;
      return ((Number)X.p(this, ix, s[c<"w">(13025, 8712056544217569908L ^ var1)])).floatValue();
   }

   private final float S(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 5800167643802L;
      return ((Number)g.p(this, ix, s[c<"w">(14900, 8742950727667332572L ^ var1)])).floatValue();
   }

   private final float q(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 118823424610697L;
      return ((Number)o.p(this, ix, s[c<"w">(30171, 3523509328668799280L ^ var1)])).floatValue();
   }

   private final float Y(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 129145253398966L;
      return ((Number)v.p(this, ix, s[c<"w">(15780, 5867039415439368574L ^ var1)])).floatValue();
   }

   private final float U(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ ab;
      long jx = ix ^ 10897119607177L;
      return ((Number)Y.p(this, jx, s[c<"w">(24618, 7780953702971575516L ^ ix)])).floatValue();
   }

   private final float QP(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 90038485297059L;
      return ((Number)KA.p(this, jx, s[c<"w">(17404, 5688953537194979633L ^ ix)])).floatValue();
   }

   private final float R(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 100267975138945L;
      return ((Number)y.p(this, ix, s[c<"w">(7934, 2941169566303081762L ^ var1)])).floatValue();
   }

   private final float C(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 10096143215303L;
      return ((Number)i.p(this, ix, s[c<"w">(27736, 8895173355433972698L ^ var1)])).floatValue();
   }

   private final float Ql(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 35209527684566L;
      return ((Number)I.p(this, ix, s[c<"w">(29926, 16707117437652041L ^ var1)])).floatValue();
   }

   private final float A(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 80241569225267L;
      return ((Number)P.p(this, jx, s[c<"w">(20766, 1170088060649446989L ^ ix)])).floatValue();
   }

   private final float QI(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 56586703270149L;
      return ((Number)r.p(this, ix, s[c<"w">(30071, 3547029002001912121L ^ var1)])).floatValue();
   }

   private final float k(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ ab;
      long jx = ix ^ 38620361753941L;
      return ((Number)Z.p(this, jx, s[c<"w">(4511, 3229143255110943151L ^ ix)])).floatValue();
   }

   @NotNull
   public final HashMap f() {
      return U;
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   @Flow
   private final void J(PostSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   @Flow(
      priority = -10
   )
   private final void O(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   @Flow
   private final void N(FireWorkVelocityEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   @Flow
   private final void E(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   @Flow
   private final void l(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   public final void L(long param1, boolean param3, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   public final void P(@NotNull AABB var1, long var2) {
      var2 = ab ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"p">(9118, 7648192276819686195L ^ var2));
      d = a;
      a = var1;
   }

   private final v1 J(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 84119066251867L;
      long jx = var1 ^ 116007029642688L;
      long k = var1 ^ 61601864993226L;
      long l = var1 ^ 85432057984771L;
      long i1 = var1 ^ 58798232187247L;
      long j1 = var1 ^ 137108547052272L;
      String[] astring1 = xm.a<"m">(-9205647846519544548L, var1);
      Iterator iterator = sv.U.iterator();
      String[] astring = astring1;

      label53:
      while (iterator.hasNext()) {
         Direction direction = (Direction)iterator.next();
         Vector3f vector3f = direction.step().mul(14.0F);
         v1 v1 = w4.W.o(jx, direction);

         v1 v1x;
         do {
            if (astring != null) {
               return v1;
            }

            v1x = v1;

            try {
               if (direction == T && astring == null) {
                  continue label53;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -9169138679557727176L, var1);
            }

            BlockHitResult blockhitresult2 = lz.M(ix)
               .clip(
                  new ClipContext(
                     this.h((Entity)lz.l(l), i1),
                     this.h((Entity)lz.l(l), i1).add(vector3f.x, vector3f.y, vector3f.z),
                     Block.COLLIDER,
                     Fluid.NONE,
                     (Entity)lz.l(l)
                  )
               );
            Intrinsics.checkNotNullExpressionValue(blockhitresult2, b<"p">(29463, 8240161178511979936L ^ var1));
            BlockHitResult blockhitresult = blockhitresult2;
            BlockHitResult blockhitresult3 = lz.M(ix)
               .clip(
                  new ClipContext(
                     this.h((Entity)lz.l(l), i1).add(0.0, lz.l(l).getBoundingBox().getYsize(), 0.0),
                     this.h((Entity)lz.l(l), i1).add(vector3f.x, vector3f.y + lz.l(l).getBoundingBox().getYsize(), vector3f.z),
                     Block.COLLIDER,
                     Fluid.NONE,
                     (Entity)lz.l(l)
                  )
               );
            Intrinsics.checkNotNullExpressionValue(blockhitresult3, b<"p">(15771, 1983911406543010575L ^ var1));
            BlockHitResult blockhitresult1 = blockhitresult3;

            Type type1;
            label42: {
               try {
                  type = blockhitresult.getType();
                  type1 = Type.MISS;
                  if (astring != null) {
                     break label42;
                  }

                  if (type != Type.MISS) {
                     continue label53;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -9169138679557727176L, var1);
               }

               type = blockhitresult1.getType();
               type1 = Type.MISS;
            }

            if (type != type1) {
               continue label53;
            }

            T = direction;
            G = v1x;
            v1 = v1x;
         } while (var1 < 0L);

         return v1x;
      }

      return new v1(kk.Q.C(k), -88.0F, false, j1, null, c<"w">(22057, 8268587972906603434L ^ var1), null);
   }

   private final void QB(long var1) {
      var1 = ab ^ var1;
      long j7 = var1 ^ 85240743641588L;
      int ix = (int)((var1 ^ 85240743641588L) >>> 32);
      int jx = (int)((var1 ^ 85240743641588L) << 32 >>> 56);
      int k = (int)(j7 << 40 >>> 40);
      long l = var1 ^ 90946342804389L;
      long i1 = var1 ^ 84942504071866L;
      long j1 = var1 ^ 44522617465332L;
      j7 = var1 ^ 70369084058860L;
      int k1 = (int)((var1 ^ 70369084058860L) >>> 32);
      int l1 = (int)((var1 ^ 70369084058860L) << 32 >>> 48);
      int i2 = (int)(j7 << 48 >>> 48);
      long j2 = var1 ^ 110408000886187L;
      long k2 = var1 ^ 34492677220092L;
      long l2 = var1 ^ 134237863028984L;
      long i3 = var1 ^ 20093585622430L;
      long j3 = var1 ^ 57194034746766L;
      int k3 = (int)((var1 ^ 67977519095818L) >>> 32);
      long l3 = (var1 ^ 67977519095818L) << 32 >>> 32;
      j7 = var1 ^ 13834978157134L;
      int i4 = (int)((var1 ^ 13834978157134L) >>> 48);
      int j4 = (int)((var1 ^ 13834978157134L) << 16 >>> 48);
      int k4 = (int)(j7 << 32 >>> 32);
      j7 = var1 ^ 23691863859166L;
      int l4 = (int)((var1 ^ 23691863859166L) >>> 48);
      int i5 = (int)((var1 ^ 23691863859166L) << 16 >>> 32);
      int j5 = (int)(j7 << 48 >>> 48);
      long k5 = var1 ^ 71648411722471L;
      long l5 = var1 ^ 53994151719371L;
      int i6 = (int)((var1 ^ 113591252303144L) >>> 32);
      long j6 = (var1 ^ 113591252303144L) << 32 >>> 32;
      long k6 = var1 ^ 1607435167315L;
      long l6 = var1 ^ 56377238178933L;
      long i7 = var1 ^ 130947522972024L;
      Pair[] apair = new Pair[c<"w">(13025, 8711968385851644638L ^ var1)];
      apair[0] = TuplesKt.to(0.0F, this.c(k6));
      apair[1] = TuplesKt.to(5.0F, this.n(l6));
      apair[2] = TuplesKt.to(10.0F, this.QZ(l));
      apair[3] = TuplesKt.to(15.0F, this.m(l2));
      apair[4] = TuplesKt.to(20.0F, this.QO(j3));
      apair[5] = TuplesKt.to(25.0F, this.r(k1, l1, (char)i2));
      apair[c<"w">(4615, 7343971266447342090L ^ var1)] = TuplesKt.to(30.0F, this.N(k3, l3));
      apair[c<"w">(9994, 3225441060610264849L ^ var1)] = TuplesKt.to(35.0F, this.Qb(i3));
      apair[c<"w">(7961, 8813390148678678273L ^ var1)] = TuplesKt.to(40.0F, this.S(k5));
      apair[c<"w">(23732, 1951670284713637050L ^ var1)] = TuplesKt.to(45.0F, this.q(j1));
      apair[c<"w">(12419, 3462954454604044464L ^ var1)] = TuplesKt.to(50.0F, this.Y(l5));
      apair[c<"w">(6186, 7568715892420571184L ^ var1)] = TuplesKt.to(55.0F, this.U(ix, (byte)jx, k));
      apair[c<"w">(22057, 8268573471440158240L ^ var1)] = TuplesKt.to(60.0F, this.QP((short)l4, i5, (short)j5));
      apair[c<"w">(20561, 6012080588859816041L ^ var1)] = TuplesKt.to(65.0F, this.R(k2));
      apair[c<"w">(13331, 7851198324297489430L ^ var1)] = TuplesKt.to(70.0F, this.C(i1));
      apair[c<"w">(26391, 7077414345443774264L ^ var1)] = TuplesKt.to(75.0F, this.Ql(j2));
      apair[c<"w">(21766, 6879571778361703682L ^ var1)] = TuplesKt.to(80.0F, this.A((short)i4, (short)j4, k4));
      apair[c<"w">(23609, 1828531669144417331L ^ var1)] = TuplesKt.to(85.0F, this.QI(i7));
      apair[c<"w">(30252, 3228823931961974282L ^ var1)] = TuplesKt.to(90.0F, this.k(i6, j6));
      KD = MapsKt.hashMapOf(apair);
   }

   public final float Qh(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   @NotNull
   public final Vec3 w(int var1, byte var2, @NotNull Entity var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var4 << 40 >>> 40) ^ ab;
      Intrinsics.checkNotNullParameter(var3, b<"p">(23872, 647313538757083807L ^ ix));
      return new Vec3(var3.getX() - var3.xo, var3.getY() - var3.yo, var3.getZ() - var3.zo);
   }

   private static final boolean G() {
      long ix = ab ^ 133718044961906L;
      long jx = ix ^ 56682888487948L;
      return c.Qp(jx);
   }

   private static final boolean Q() {
      long ix = ab ^ 128167151625130L;
      long jx = ix ^ 69126068553292L;
      return c.Qo(jx);
   }

   private static final boolean QG() {
      long ix = ab ^ 115858632898445L;
      long jx = ix ^ 38555516785259L;
      return c.Qo(jx);
   }

   private static final boolean Qj() {
      long ix = ab ^ 22429501821664L;
      long i1 = ix ^ 85655085527285L;
      int jx = (int)((ix ^ 85655085527285L) >>> 56);
      int k = (int)((ix ^ 85655085527285L) << 8 >>> 32);
      int l = (int)(i1 << 40 >>> 40);
      return c.QL((byte)jx, k, l);
   }

   private static final boolean v() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean i() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean d() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean I() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean h() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean L() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean Qs() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean Qw() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean O() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean w() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean H() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean QV() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean b() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean Qq() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean QH() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean s() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean t() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   private static final boolean Qg() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFirework.txt]
   }

   public static final void x(boolean var0) {
      C = var0;
   }

   public static final void G(boolean var0) {
      M = var0;
   }

   public static final boolean B(short var0, bi var1, int var2, int var3) {
      long ix = ((long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 89244314461383L;
      return var1.T(jx);
   }

   static {
      long l1 = ab ^ 80962298399088L;
      long i2 = l1 ^ 138648398211166L;
      long j2 = l1 ^ 132346194857727L;
      long l4 = l1 ^ 131741201986056L;
      int k2 = (int)((l1 ^ 131741201986056L) >>> 48);
      int l2 = (int)((l1 ^ 131741201986056L) << 16 >>> 32);
      int i3 = (int)(l4 << 48 >>> 48);
      long j3 = l1 ^ 139670612238887L;
      long k3 = l1 ^ 45411362372355L;
      xm.a<"m">("t0EWp", -8281490684765425375L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[107];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ElytraFirework/2.txt>";
      int k1 = 14040 /* encrypted table #0, raw/blobs/ElytraFirework/0.txt */;
      char c0 = '(';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     fb = astring;
                     gb = new String[107];
                     nb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[59];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ElytraFirework/3.txt>";
                     int k = 1895 /* encrypted table #1, raw/blobs/ElytraFirework/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    lb = along;
                                    mb = new Integer[59];
                                    KProperty[] akproperty = new KProperty[c<"w">(6225, 5571928768241701031L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(5226, 6919897875932471193L ^ l1), b<"p">(26402, 198385445632945345L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(18104, 2407119854122306886L ^ l1), b<"p">(3892, 5757215559924794560L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(5174, 181745935950766065L ^ l1), b<"p">(1747, 4372442691800124723L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(19583, 2910437956414703556L ^ l1), b<"p">(29225, 6940606573454866854L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(20817, 4617661466475960966L ^ l1), b<"p">(22692, 8784460651373105990L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(16878, 2118611246739261998L ^ l1), b<"p">(23664, 4717800306759604208L ^ l1), 0
                                    );
                                    akproperty[c<"w">(4615, 7344047821528505059L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(19621, 5279112265411233601L ^ l1), b<"p">(3380, 2124599754956424926L ^ l1), 0
                                    );
                                    akproperty[c<"w">(18424, 3146945505634602812L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(24568, 7043640910340396148L ^ l1), b<"p">(15892, 5169165143434917317L ^ l1), 0
                                    );
                                    akproperty[c<"w">(29006, 404718382264809910L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(454, 5685437956163258995L ^ l1), b<"p">(18144, 2599576036537077090L ^ l1), 0
                                    );
                                    akproperty[c<"w">(23732, 1951733921414534227L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(16074, 8145712028826924310L ^ l1), b<"p">(7615, 2435198047344907808L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31909, 3744015437033567358L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(26152, 180465959047048685L ^ l1), b<"p">(32503, 4472159385769522442L ^ l1), 0
                                    );
                                    akproperty[c<"w">(32659, 2401282981308102482L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(17089, 2707121563286210867L ^ l1), b<"p">(29735, 8594205635159310254L ^ l1), 0
                                    );
                                    akproperty[c<"w">(26071, 5273160998630976811L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(2397, 2195642157084295876L ^ l1), b<"p">(10715, 6468125734929883757L ^ l1), 0
                                    );
                                    akproperty[c<"w">(7004, 6987310383670924195L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(14145, 3272949029939969209L ^ l1), b<"p">(4830, 6814114601240484184L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31963, 5672270540345472037L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(7865, 5865451045966730615L ^ l1), b<"p">(32481, 835240729707591024L ^ l1), 0
                                    );
                                    akproperty[c<"w">(25017, 3144231053937076575L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(16452, 1082988542275324840L ^ l1), b<"p">(2617, 857197449321824746L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21766, 6879649153521671659L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(5214, 9201421744436928438L ^ l1), b<"p">(2240, 5705059472805544769L ^ l1), 0
                                    );
                                    akproperty[c<"w">(14230, 2162976669417422719L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(5644, 544140985770761620L ^ l1), b<"p">(1644, 6677246363248741879L ^ l1), 0
                                    );
                                    akproperty[c<"w">(30252, 3228900767203819235L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(26584, 1801725327468801050L ^ l1), b<"p">(15567, 655869780608743208L ^ l1), 0
                                    );
                                    akproperty[c<"w">(29519, 1152194933937896339L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(32031, 3617455927417583348L ^ l1), b<"p">(5023, 4999743176726566981L ^ l1), 0
                                    );
                                    akproperty[c<"w">(24501, 2334988208282687319L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(19580, 3510052007645579146L ^ l1), b<"p">(24576, 106930665027152778L ^ l1), 0
                                    );
                                    akproperty[c<"w">(25603, 1927399330792303842L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(13489, 764920963645538159L ^ l1), b<"p">(18741, 3373065179667890859L ^ l1), 0
                                    );
                                    akproperty[c<"w">(30490, 9007198247651344335L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(5509, 4815903875823361613L ^ l1), b<"p">(22625, 6458207552606049257L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21073, 3908820989267073682L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(22878, 2145269152877810377L ^ l1), b<"p">(1435, 5063000547276017220L ^ l1), 0
                                    );
                                    akproperty[c<"w">(608, 8457094436974922384L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(8012, 8491572519051482311L ^ l1), b<"p">(26450, 357422648439024775L ^ l1), 0
                                    );
                                    akproperty[c<"w">(6368, 7785069460222971919L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(1087, 9075905004640325546L ^ l1), b<"p">(23070, 6684471069656977903L ^ l1), 0
                                    );
                                    akproperty[c<"w">(9750, 8655070920988864236L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(11482, 1862116304608290631L ^ l1), b<"p">(29613, 76820090879522909L ^ l1), 0
                                    );
                                    akproperty[c<"w">(25603, 3635396451809160439L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(11619, 855074679530579596L ^ l1), b<"p">(7149, 962280174095683604L ^ l1), 0
                                    );
                                    akproperty[c<"w">(3350, 3488728051149702593L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(2963, 854663687779860565L ^ l1), b<"p">(14109, 3875497003019140249L ^ l1), 0
                                    );
                                    akproperty[c<"w">(12249, 6206824449727309575L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(29752, 5543876173023723516L ^ l1), b<"p">(4511, 2247792131249527369L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21673, 1806220296581372995L ^ l1)] = new PropertyReference1Impl(
                                       ElytraFirework.class, b<"p">(7781, 7828259822639011203L ^ l1), b<"p">(15631, 7490816176216733407L ^ l1), 0
                                    );
                                    s = akproperty;
                                    c = new ElytraFirework(k3);
                                    w = SettingFactory.H(
                                       c,
                                       b<"p">(5875, 3278551786573323576L ^ l1),
                                       0.0F,
                                       RangesKt.rangeTo(0.0F, 5.0F),
                                       null,
                                       null,
                                       c<"w">(608, 8457094436974922384L ^ l1),
                                       null,
                                       i2
                                    );
                                    Kq = SettingFactory.r(c, b<"p">(6902, 394165454603145542L ^ l1), false, null, null, c<"w">(22057, 8268491967292006089L ^ l1), j3, null);
                                    K9 = SettingFactory.i(
                                       c,
                                       j2,
                                       b<"p">(22672, 4472897655399289636L ^ l1),
                                       c<"w">(12419, 3462890822632159321L ^ l1),
                                       new IntRange(0, c<"w">(4511, 3229177228916201818L ^ l1)),
                                       null,
                                       null,
                                       c<"w">(608, 8457094436974922384L ^ l1),
                                       null
                                    );
                                    t = SettingFactory.r(c, b<"p">(7579, 4679690218122237526L ^ l1), true, null, null, c<"w">(22057, 8268491967292006089L ^ l1), j3, null);
                                    j = SettingFactory.r(c, b<"p">(2238, 4002213344994345823L ^ l1), true, null, ElytraFirework::G, 4, j3, null);
                                    J = SettingFactory.i(
                                       c,
                                       j2,
                                       b<"p">(13522, 8608355869001416549L ^ l1),
                                       c<"w">(19962, 3590221650694325538L ^ l1),
                                       new IntRange(0, c<"w">(15380, 6027664625732236540L ^ l1)),
                                       null,
                                       null,
                                       c<"w">(608, 8457094436974922384L ^ l1),
                                       null
                                    );
                                    W = SettingFactory.r(c, b<"p">(6001, 5202876419304021244L ^ l1), true, null, null, c<"w">(22057, 8268491967292006089L ^ l1), j3, null);
                                    L = SettingFactory.r(c, b<"p">(9689, 1989101095676407331L ^ l1), true, null, null, c<"w">(22057, 8268491967292006089L ^ l1), j3, null);
                                    e = SettingFactory.r(c, b<"p">(32316, 39766983757706688L ^ l1), true, null, ElytraFirework::Q, 4, j3, null);
                                    B = SettingFactory.r(c, b<"p">(5908, 4347767392290233510L ^ l1), true, null, ElytraFirework::QG, 4, j3, null);
                                    p = SettingFactory.r(c, b<"p">(9074, 2761502500416055498L ^ l1), true, null, null, c<"w">(22057, 8268491967292006089L ^ l1), j3, null);
                                    D = SettingFactory.r(c, b<"p">(22279, 2206865752452570310L ^ l1), false, null, ElytraFirework::Qj, 4, j3, null);
                                    R = SettingFactory.H(
                                       c,
                                       b<"p">(15709, 8963060868073420516L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::v,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    h = SettingFactory.H(
                                       c,
                                       b<"p">(24600, 7075172502580702102L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::i,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    N = SettingFactory.H(
                                       c,
                                       b<"p">(28659, 2365541808274023540L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::d,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    O = SettingFactory.H(
                                       c,
                                       b<"p">(7029, 617204974838304906L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::I,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    n = SettingFactory.H(
                                       c,
                                       b<"p">(9255, 2876200517657554942L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::h,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    KE = SettingFactory.H(
                                       c,
                                       b<"p">(9465, 1382547022613311244L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::L,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    u = SettingFactory.H(
                                       c,
                                       b<"p">(27629, 3989078907762352255L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::Qs,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    X = SettingFactory.H(
                                       c,
                                       b<"p">(6463, 8831999594410169046L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::Qw,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    g = SettingFactory.H(
                                       c,
                                       b<"p">(19297, 8644736390332448939L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::O,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    o = SettingFactory.H(
                                       c,
                                       b<"p">(9599, 8973524851790605997L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::y,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    v = SettingFactory.H(
                                       c,
                                       b<"p">(14360, 8165410262931469195L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::w,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    Y = SettingFactory.H(
                                       c,
                                       b<"p">(21954, 3278089893262597745L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::H,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    KA = SettingFactory.H(
                                       c,
                                       b<"p">(26521, 3332358871772965914L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::QV,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    y = SettingFactory.H(
                                       c,
                                       b<"p">(20188, 7380584061805495626L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::b,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    i = SettingFactory.H(
                                       c,
                                       b<"p">(28768, 5609419902835243918L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::Qq,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    I = SettingFactory.H(
                                       c,
                                       b<"p">(16055, 3399124336557127028L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::QH,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    P = SettingFactory.H(
                                       c,
                                       b<"p">(25992, 4416643345617399364L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::s,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    r = SettingFactory.H(
                                       c,
                                       b<"p">(3219, 4795471111997245302L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::t,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    Z = SettingFactory.H(
                                       c,
                                       b<"p">(25003, 2590430190254565958L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraFirework::Qg,
                                       c<"w">(7961, 8813326512584366056L ^ l1),
                                       null,
                                       i2
                                    );
                                    S = new oy((short)k2, l2, (char)i3);
                                    l4 = 8712050165095742007L ^ l1;
                                    H = new oy((short)k2, l2, (char)i3);
                                    q = new oy((short)k2, l2, (char)i3);
                                    V = new oy((short)k2, l2, (char)i3);
                                    Pair[] apair = new Pair[c<"w">(13025, l4)];
                                    apair[0] = TuplesKt.to(0.0F, 0.155F);
                                    apair[1] = TuplesKt.to(5.0F, 0.16F);
                                    apair[2] = TuplesKt.to(10.0F, 0.19F);
                                    apair[3] = TuplesKt.to(15.0F, 0.22F);
                                    apair[4] = TuplesKt.to(20.0F, 0.22F);
                                    apair[5] = TuplesKt.to(25.0F, 0.27F);
                                    apair[c<"w">(4615, 7344047821528505059L ^ l1)] = TuplesKt.to(30.0F, 0.28F);
                                    apair[c<"w">(9994, 3225522842520432632L ^ l1)] = TuplesKt.to(35.0F, 0.34F);
                                    apair[c<"w">(7961, 8813326512584366056L ^ l1)] = TuplesKt.to(40.0F, 0.37F);
                                    apair[c<"w">(23732, 1951733921414534227L ^ l1)] = TuplesKt.to(45.0F, 0.37F);
                                    apair[c<"w">(12419, 3462890822632159321L ^ l1)] = TuplesKt.to(50.0F, 0.34F);
                                    apair[c<"w">(6186, 7568634943121658073L ^ l1)] = TuplesKt.to(55.0F, 0.34F);
                                    apair[c<"w">(22057, 8268491967292006089L ^ l1)] = TuplesKt.to(60.0F, 0.2F);
                                    apair[c<"w">(20561, 6012157139520739456L ^ l1)] = TuplesKt.to(65.0F, 0.18F);
                                    apair[c<"w">(13331, 7851257558962552063L ^ l1)] = TuplesKt.to(70.0F, 0.16F);
                                    apair[c<"w">(26391, 7077491170969579473L ^ l1)] = TuplesKt.to(75.0F, 0.16F);
                                    apair[c<"w">(21766, 6879649153521671659L ^ l1)] = TuplesKt.to(80.0F, 0.13F);
                                    apair[c<"w">(23609, 1828590902400210138L ^ l1)] = TuplesKt.to(85.0F, 0.13F);
                                    apair[c<"w">(30252, 3228900767203819235L ^ l1)] = TuplesKt.to(90.0F, 0.13F);
                                    U = MapsKt.hashMapOf(apair);
                                    Pair[] apair1 = new Pair[c<"w">(13025, 8712050165095742007L ^ l1)];
                                    apair1[0] = TuplesKt.to(0.0F, 0.155F);
                                    apair1[1] = TuplesKt.to(5.0F, 0.16F);
                                    apair1[2] = TuplesKt.to(10.0F, 0.19F);
                                    apair1[3] = TuplesKt.to(15.0F, 0.22F);
                                    apair1[4] = TuplesKt.to(20.0F, 0.22F);
                                    apair1[5] = TuplesKt.to(25.0F, 0.27F);
                                    apair1[c<"w">(4615, 7344047821528505059L ^ l1)] = TuplesKt.to(30.0F, 0.28F);
                                    apair1[c<"w">(9994, 3225522842520432632L ^ l1)] = TuplesKt.to(35.0F, 0.34F);
                                    apair1[c<"w">(7961, 8813326512584366056L ^ l1)] = TuplesKt.to(40.0F, 0.37F);
                                    apair1[c<"w">(23732, 1951733921414534227L ^ l1)] = TuplesKt.to(45.0F, 0.37F);
                                    apair1[c<"w">(12419, 3462890822632159321L ^ l1)] = TuplesKt.to(50.0F, 0.34F);
                                    apair1[c<"w">(6186, 7568634943121658073L ^ l1)] = TuplesKt.to(55.0F, 0.34F);
                                    apair1[c<"w">(22057, 8268491967292006089L ^ l1)] = TuplesKt.to(60.0F, 0.2F);
                                    apair1[c<"w">(20561, 6012157139520739456L ^ l1)] = TuplesKt.to(65.0F, 0.18F);
                                    apair1[c<"w">(13331, 7851257558962552063L ^ l1)] = TuplesKt.to(70.0F, 0.16F);
                                    apair1[c<"w">(26391, 7077491170969579473L ^ l1)] = TuplesKt.to(75.0F, 0.16F);
                                    apair1[c<"w">(21766, 6879649153521671659L ^ l1)] = TuplesKt.to(80.0F, 0.13F);
                                    apair1[c<"w">(23609, 1828590902400210138L ^ l1)] = TuplesKt.to(85.0F, 0.13F);
                                    apair1[c<"w">(30252, 3228900767203819235L ^ l1)] = TuplesKt.to(90.0F, 0.13F);
                                    KD = MapsKt.hashMapOf(apair1);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "3\u0083DlT\u0089\u008bZ\u0013Al\u00d6\u00b3\u00ab1\u009b";
                                 k = "3\u0083DlT\u0089\u008bZ\u0013Al\u00d6\u00b3\u00ab1\u009b".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\bC3-\u0080J\u00ee\u00b6\u0095\u000b\"\u000b(\u009a\u00b7\u0004 R[`\u00e7d\u00b2\u00c19\u0004\u00ac\u00e3\u00d0j:eO\\\u00cb\u007f\u008d\u008cP\u0014={}_\u0019\u00b9[=\u0018";
                  k1 = "\bC3-\u0080J\u00ee\u00b6\u0095\u000b\"\u000b(\u009a\u00b7\u0004 R[`\u00e7d\u00b2\u00c19\u0004\u00ac\u00e3\u00d0j:eO\\\u00cb\u007f\u008d\u008cP\u0014={}_\u0019\u00b9[=\u0018"
                     .length();
                  c0 = 16;
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
         }
      }
   }

   public static void b(String var0) {
      F = var0;
   }

   public static String M() {
      return F;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18325;
      if (gb[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])hb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               hb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bi", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = fb[ix].getBytes("ISO-8859-1");
         gb[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return gb[ix];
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
         throw new RuntimeException("su/catlean/bi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1202;
      if (mb[ix] == null) {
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
         long jx = lb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])nb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               nb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bi", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         mb[ix] = k;
      }

      return mb[ix];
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
         throw new RuntimeException("su/catlean/bi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
