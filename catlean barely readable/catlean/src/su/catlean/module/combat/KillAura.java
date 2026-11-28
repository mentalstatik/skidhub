package su.catlean.module.combat;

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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.PostTickEvent;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.SprintEvent;
import su.catlean.event.events.player.UpdateCrosshairTarget;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.game.v1;
import su.catlean.model.enums.y;
import su.catlean.model.types.gy;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class KillAura extends Module {
   @NotNull
   public static final KillAura I;
   static final KProperty[] u;
   @NotNull
   private static final FloatSetting U;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final IntSetting D;
   @NotNull
   private static final EnumSetting ac;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final EnumSetting X;
   @NotNull
   private static final BoolSetting aB;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final IntSetting w;
   @NotNull
   private static final IntSetting r;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final IntSetting F;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final EnumSetting T;
   @NotNull
   private static final BoolSetting Z;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final EnumSetting q;
   @NotNull
   private static final EnumSetting a2;
   @NotNull
   private static final EnumSetting W;
   @NotNull
   private static final EnumSetting v;
   @NotNull
   private static final GroupSetting Q;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting a9;
   @NotNull
   private static final BoolSetting p;
   @Nullable
   private static Entity G;
   @NotNull
   private static List a;
   @NotNull
   private static v1 d;
   private static boolean aJ;
   private static int[] N;
   private static final long ab = xf.a(-436647028369525271L, 1509263353713755888L, MethodHandles.lookup().lookupClass()).a(24819644757630L);
   private static final String[] fb;
   private static final String[] gb;
   private static final Map hb = new HashMap(13);
   private static final long[] lb;
   private static final Integer[] mb;
   private static final Map nb;

   private KillAura(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 94121176494770L;
      super(b<"w">(5999, 423447867695149002L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   public final float C(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 120475809032944L;
      return ((Number)U.p(this, jx, u[0])).floatValue();
   }

   public final boolean P4(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 110381914731268L;
      return (Boolean)n.p(this, ix, u[1]);
   }

   public final int P9(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 126914706255696L;
      return ((Number)D.p(this, ix, u[2])).intValue();
   }

   @NotNull
   public final cg x(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 7271064128438L;
      return (cg)ac.p(this, jx, u[3]);
   }

   public final boolean A(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 33572806607925L;
      return (Boolean)O.p(this, ix, u[4]);
   }

   @NotNull
   public final fj Pq(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 41710529399609L;
      return (fj)X.p(this, ix, u[5]);
   }

   public final boolean Pa(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 135216174190879L;
      return (Boolean)aB.p(this, ix, u[c<"x">(8834, 4339554142363372131L ^ var1)]);
   }

   public final boolean Pj(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 113453030612344L;
      return (Boolean)c.p(this, ix, u[c<"x">(30307, 837179849622213312L ^ var1)]);
   }

   public final int N(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 25925444678373L;
      return ((Number)w.p(this, jx, u[c<"x">(1083, 4971328149899284267L ^ ix)])).intValue();
   }

   public final int Po(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 128331798825503L;
      return ((Number)r.p(this, ix, u[c<"x">(882, 2090075496981393563L ^ var1)])).intValue();
   }

   public final boolean w(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ ab;
      long jx = ix ^ 46966715344457L;
      return (Boolean)R.p(this, jx, u[c<"x">(19245, 2444310141973075109L ^ ix)]);
   }

   public final boolean i(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 119965114988802L;
      return (Boolean)B.p(this, ix, u[c<"x">(11391, 5774937361708674226L ^ var1)]);
   }

   public final boolean Pm(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 39383622191528L;
      return (Boolean)J.p(this, ix, u[c<"x">(13280, 3021483336415970278L ^ var1)]);
   }

   public final int J(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 59190131177150L;
      return ((Number)F.p(this, ix, u[c<"x">(18470, 3348946804448413492L ^ var1)])).intValue();
   }

   public final int q(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 107833191271716L;
      return ((Number)t.p(this, jx, u[c<"x">(15053, 2827187431633817095L ^ ix)])).intValue();
   }

   public final boolean Px(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 131448333392882L;
      return (Boolean)s.p(this, ix, u[c<"x">(32369, 1248980167256742977L ^ var1)]);
   }

   public final boolean r(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 39514346876131L;
      return (Boolean)C.p(this, ix, u[c<"x">(12249, 270363279465970402L ^ var1)]);
   }

   @NotNull
   public final k M(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 6011841638159L;
      return (k)T.p(this, ix, u[c<"x">(25317, 7885074137791116341L ^ var1)]);
   }

   public final boolean m(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 44885242250175L;
      return (Boolean)Z.p(this, ix, u[c<"x">(18835, 7053982848417002476L ^ var1)]);
   }

   public final boolean t(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 107881932614373L;
      return (Boolean)g.p(this, ix, u[c<"x">(28970, 3797458612018979391L ^ var1)]);
   }

   public final boolean I(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 25300819764125L;
      return (Boolean)h.p(this, ix, u[c<"x">(3981, 338002971331155394L ^ var1)]);
   }

   public final boolean c(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 63077556491985L;
      return (Boolean)L.p(this, ix, u[c<"x">(4138, 3392917654252109648L ^ var1)]);
   }

   @NotNull
   public final n9 S(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 125450735103198L;
      return (n9)q.p(this, ix, u[c<"x">(7060, 1085733507588853429L ^ var1)]);
   }

   @NotNull
   public final ko P0(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 107204806493191L;
      return (ko)a2.p(this, ix, u[c<"x">(32178, 9167682788672012365L ^ var1)]);
   }

   @NotNull
   public final ds P5(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 51045540673765L;
      return (ds)W.p(this, jx, u[c<"x">(13054, 7416770000443356128L ^ ix)]);
   }

   @NotNull
   public final qq PB(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 129471036928490L;
      return (qq)v.p(this, jx, u[c<"x">(22681, 40518287722959059L ^ ix)]);
   }

   @NotNull
   public final Condition f(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 132929235024369L;
      return (nl)Q.p(this, jx, u[c<"x">(12192, 4107798061361557416L ^ ix)]);
   }

   public final boolean V(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 15489498926735L;
      return (Boolean)o.p(this, ix, u[c<"x">(29403, 6142003846772688304L ^ var1)]);
   }

   public final boolean X(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 105958974330551L;
      return (Boolean)H.p(this, jx, u[c<"x">(27654, 3396942778695533381L ^ ix)]);
   }

   public final boolean h(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 79372097023352L;
      return (Boolean)i.p(this, ix, u[c<"x">(32359, 3795546623525661378L ^ var1)]);
   }

   public final boolean Y(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 25136878772366L;
      return (Boolean)S.p(this, ix, u[c<"x">(28441, 7528537549193131585L ^ var1)]);
   }

   public final boolean PM(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 86665154369631L;
      return (Boolean)e.p(this, ix, u[c<"x">(16890, 4301574114537431119L ^ var1)]);
   }

   public final boolean y(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 124103514923386L;
      return (Boolean)V.p(this, ix, u[c<"x">(28125, 3423722855314945399L ^ var1)]);
   }

   public final boolean PP(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 104256582285794L;
      return (Boolean)M.p(this, ix, u[c<"x">(4868, 6892707936269751103L ^ var1)]);
   }

   public final boolean Ph(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 39904691113928L;
      return (Boolean)y.p(this, ix, u[c<"x">(18238, 690700395242336599L ^ var1)]);
   }

   public final boolean T(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 135794837411233L;
      return (Boolean)Y.p(this, jx, u[c<"x">(30978, 1731900689128658248L ^ ix)]);
   }

   public final boolean s(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 15846501553930L;
      return (Boolean)j.p(this, ix, u[c<"x">(20972, 3568666601940647729L ^ var1)]);
   }

   public final boolean Q(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 19052157865956L;
      return (Boolean)P.p(this, ix, u[c<"x">(2398, 3481958986849271638L ^ var1)]);
   }

   public final boolean H(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 127609535731884L;
      return (Boolean)a9.p(this, ix, u[c<"x">(2876, 869936721772751423L ^ var1)]);
   }

   public final boolean b(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 96518134617989L;
      return (Boolean)p.p(this, jx, u[c<"x">(1277, 5732858325418994328L ^ ix)]);
   }

   @Nullable
   public final Entity PW() {
      return G;
   }

   public final void f(@Nullable Entity var1) {
      G = var1;
   }

   @Flow
   private final void S(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @Flow
   private final void T(SprintEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @Flow
   private final void l(PostTickEvent var1) {
      uu.h.M();
   }

   @Flow
   private final void K(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @Flow
   private final void O(PostTasksProcessEvent var1) {
      long ix = ab ^ 96837349973543L;
      long jx = ix ^ 82748643712227L;
      long k = ix ^ 66450595579499L;

      try {
         if (this.Pm(k)) {
            ht.l.L(jx);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4964842544872318063L, ix);
      }
   }

   @Flow
   private final void Y(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @Flow
   private final void i(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @Flow
   private final void T(UpdateCrosshairTarget param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long jx = ix ^ 95732119936118L;
      this.P7(jx);
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   public final boolean O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   public final void P7(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   private final boolean PZ(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   private final void s(long param1, Entity param3, v1 param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   public final boolean G(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 43595917739261L;
      long jx = var1 ^ 42418092581285L;
      int k = xm.a<"m">(6220700960471070593L, var1);
      boolean flag = lz.M(ix).getBlockCollisions((Entity)lz.l(jx), lz.l(jx).getBoundingBox().inflate(-0.25, 1.0, -0.25)).iterator().hasNext();
      if (k != 0) {
         int l = xm.a<"m">(6217887373362389073L, var1);
         xm.a<"m">(++l, 6250443816163401642L, var1);
      }

      return flag;
   }

   private final boolean Ps(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   @NotNull
   public final cg n(long param1, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   private static final boolean d() {
      long ix = ab ^ 106697445473308L;
      long i1 = ix ^ 35434475693646L;
      int jx = (int)((ix ^ 35434475693646L) >>> 32);
      int k = (int)((ix ^ 35434475693646L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (I.x(jx, k, (short)l) == cg.SNAP) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2800553858669020756L, ix);
      }

      return false;
   }

   private static final boolean k() {
      long ix = ab ^ 15266847472431L;
      long jx = ix ^ 49896675719091L;
      return I.Pj(jx);
   }

   private static final boolean L() {
      long ix = ab ^ 69407034070232L;
      long jx = ix ^ 34789154936900L;
      return I.Pj(jx);
   }

   private static final boolean v() {
      long ix = ab ^ 136268069487982L;
      long jx = ix ^ 34713773137186L;
      return I.Pm(jx);
   }

   private static final boolean U() {
      long ix = ab ^ 114086250277694L;
      long jx = ix ^ 88722862627744L;
      return I.y(jx);
   }

   private static final Unit b(boolean param0, boolean param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   private static final Unit a() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/KillAura.txt]
   }

   private static final boolean e(ItemStack var0) {
      long ix = ab ^ 6675861167218L;
      Intrinsics.checkNotNullParameter(var0, b<"w">(1959, 2516746679856392580L ^ ix));
      return var0.getItem() instanceof AxeItem;
   }

   static {
      long l1 = ab ^ 71008737602117L;
      long j6 = l1 ^ 62413531725729L;
      int i2 = (int)((l1 ^ 62413531725729L) >>> 32);
      int j2 = (int)((l1 ^ 62413531725729L) << 32 >>> 48);
      int k2 = (int)(j6 << 48 >>> 48);
      long l2 = l1 ^ 72804972241850L;
      long i3 = l1 ^ 76263123778423L;
      long j3 = l1 ^ 61072050935206L;
      long k3 = l1 ^ 54755842749191L;
      long l3 = l1 ^ 60015463014367L;
      long i4 = l1 ^ 118193957326411L;
      long j4 = (l1 ^ 140584017969744L) >>> 16;
      int k4 = (int)((l1 ^ 140584017969744L) << 48 >>> 48);
      long l4 = l1 ^ 84047794066027L;
      long i5 = l1 ^ 128393804341991L;
      int[] aint = new int[3];
      xm.a<"m">(aint, 8072793439762389817L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[130];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/KillAura/2.txt>";
      int k1 = 18235 /* encrypted table #0, raw/blobs/KillAura/0.txt */;
      char c0 = 24;
      int j5 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j5, j5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j5 += c0) >= k1) {
                     fb = astring;
                     gb = new String[130];
                     nb = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[78];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/KillAura/3.txt>";
                     int k = 2518 /* encrypted table #1, raw/blobs/KillAura/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k5 = jx++;
                        long l5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l5;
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
                           long i6 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k5] = i6;
                                 if (b0 >= k) {
                                    lb = along;
                                    mb = new Integer[78];
                                    KProperty[] akproperty = new KProperty[c<"x">(22064, 3358023392235851661L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(904, 3006063658619771802L ^ l1), b<"w">(20500, 2113643924274006116L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(29274, 6332150801180617227L ^ l1), b<"w">(530, 4897294173527939684L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(8921, 4638535397857868499L ^ l1), b<"w">(25492, 7096747916606045133L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(56, 3698895623857510508L ^ l1), b<"w">(5072, 4703291080988527587L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(13233, 213470631735405463L ^ l1), b<"w">(10843, 8147548742370865761L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(7071, 6150536781315507139L ^ l1), b<"w">(26025, 562726708604534168L ^ l1), 0
                                    );
                                    akproperty[c<"x">(15156, 7034067984750830250L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(3306, 5187863541957006574L ^ l1), b<"w">(15093, 2543407775161590439L ^ l1), 0
                                    );
                                    akproperty[c<"x">(31831, 6439203599859623379L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(15606, 1949491495708140793L ^ l1), b<"w">(25376, 1210637029341952847L ^ l1), 0
                                    );
                                    akproperty[c<"x">(26050, 5362773561256655952L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(10394, 3014743882299257073L ^ l1), b<"w">(20422, 2630430921657309159L ^ l1), 0
                                    );
                                    akproperty[c<"x">(8329, 6292051455414565180L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(18918, 4547458623158669727L ^ l1), b<"w">(8435, 3320853031818705096L ^ l1), 0
                                    );
                                    akproperty[c<"x">(507, 1640720407049263215L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(4401, 646654004986448265L ^ l1), b<"w">(5495, 8161200121965219147L ^ l1), 0
                                    );
                                    akproperty[c<"x">(30097, 6884852632167230564L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(28663, 334288461466204065L ^ l1), b<"w">(27906, 2115101967629219132L ^ l1), 0
                                    );
                                    akproperty[c<"x">(13280, 3021441801792842262L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(18191, 2173633499858493262L ^ l1), b<"w">(3398, 4263578024482182467L ^ l1), 0
                                    );
                                    akproperty[c<"x">(11980, 2785032547529520979L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(17858, 5296662246067199456L ^ l1), b<"w">(5489, 8459462420951371035L ^ l1), 0
                                    );
                                    akproperty[c<"x">(12649, 6754720940070365413L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(10815, 8397967934864568869L ^ l1), b<"w">(25965, 2602611949047512356L ^ l1), 0
                                    );
                                    akproperty[c<"x">(12925, 8631596434801355760L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(21355, 7222203963553925995L ^ l1), b<"w">(12222, 6432648054836377587L ^ l1), 0
                                    );
                                    akproperty[c<"x">(24108, 1711233781043791762L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(15369, 2058246079299888190L ^ l1), b<"w">(993, 3050162985249184761L ^ l1), 0
                                    );
                                    akproperty[c<"x">(28971, 1195691657982716032L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(13577, 8235307496440737095L ^ l1), b<"w">(13216, 2193550719256832968L ^ l1), 0
                                    );
                                    akproperty[c<"x">(9172, 8632293362030901869L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(25689, 8554913258204363803L ^ l1), b<"w">(4225, 2630166747233421561L ^ l1), 0
                                    );
                                    akproperty[c<"x">(29027, 8842070890337282265L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(27519, 835827761117852469L ^ l1), b<"w">(3253, 2723814405917021373L ^ l1), 0
                                    );
                                    akproperty[c<"x">(230, 3841837486205720925L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(32517, 3630259546071459614L ^ l1), b<"w">(27097, 7360493095570862507L ^ l1), 0
                                    );
                                    akproperty[c<"x">(30261, 3923835185935953818L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(8184, 3941992864700729337L ^ l1), b<"w">(28654, 8925278091404146685L ^ l1), 0
                                    );
                                    akproperty[c<"x">(16668, 3340820893542520986L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(220, 334987484320110833L ^ l1), b<"w">(14993, 6674037163026817683L ^ l1), 0
                                    );
                                    akproperty[c<"x">(4272, 8345001923324168469L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(28772, 2422207224046381075L ^ l1), b<"w">(4302, 5231233719968303271L ^ l1), 0
                                    );
                                    akproperty[c<"x">(5759, 3575422527510761357L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(18801, 1611332285375107395L ^ l1), b<"w">(21912, 1703852129646923224L ^ l1), 0
                                    );
                                    akproperty[c<"x">(17972, 616145462601031620L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(6310, 6424192677435277498L ^ l1), b<"w">(18336, 4160150844013895574L ^ l1), 0
                                    );
                                    akproperty[c<"x">(7516, 4088794944381338869L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(10803, 7081770790078952013L ^ l1), b<"w">(9131, 4517573556048870275L ^ l1), 0
                                    );
                                    akproperty[c<"x">(14409, 8888320272898056671L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(22732, 8079779006192828595L ^ l1), b<"w">(15037, 7657742371539690221L ^ l1), 0
                                    );
                                    akproperty[c<"x">(28175, 2704049421223868400L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(7761, 1555908999769327154L ^ l1), b<"w">(16759, 1845315081904871764L ^ l1), 0
                                    );
                                    akproperty[c<"x">(22871, 3595365295097348339L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(22101, 607427822393544278L ^ l1), b<"w">(23426, 3415851003839923091L ^ l1), 0
                                    );
                                    akproperty[c<"x">(29084, 4091918108707858476L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(31421, 7106585898005750517L ^ l1), b<"w">(28939, 7543033319197010189L ^ l1), 0
                                    );
                                    akproperty[c<"x">(4066, 7885969951010018899L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(5005, 2801881390754433961L ^ l1), b<"w">(5243, 5979994978949729290L ^ l1), 0
                                    );
                                    akproperty[c<"x">(5065, 3793589575638043235L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(21175, 7451899649610992315L ^ l1), b<"w">(9409, 49925480672312450L ^ l1), 0
                                    );
                                    akproperty[c<"x">(6327, 5068099440667771144L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(17340, 1755724251979602849L ^ l1), b<"w">(3207, 2370680491891791100L ^ l1), 0
                                    );
                                    akproperty[c<"x">(22694, 3838845819442561339L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(15540, 2718367577131459712L ^ l1), b<"w">(6419, 6249922906472022275L ^ l1), 0
                                    );
                                    akproperty[c<"x">(2511, 8071394758052892755L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(6187, 8211152725929263217L ^ l1), b<"w">(3846, 5376842353416967951L ^ l1), 0
                                    );
                                    akproperty[c<"x">(27933, 2207939712688960703L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(8400, 521191918206433436L ^ l1), b<"w">(6364, 8613941140390084850L ^ l1), 0
                                    );
                                    akproperty[c<"x">(10065, 8814633621135261357L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(25012, 3978414771484916207L ^ l1), b<"w">(3930, 2731317160979568446L ^ l1), 0
                                    );
                                    akproperty[c<"x">(1216, 7645458182766386523L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(15537, 6711151519132689636L ^ l1), b<"w">(32663, 4200455886356932553L ^ l1), 0
                                    );
                                    akproperty[c<"x">(24511, 5864213991483147854L ^ l1)] = new PropertyReference1Impl(
                                       KillAura.class, b<"w">(26524, 554910579796148106L ^ l1), b<"w">(18884, 7470244856961880548L ^ l1), 0
                                    );
                                    u = akproperty;
                                    I = new KillAura(i3);
                                    U = SettingFactory.H(
                                       I,
                                       b<"w">(19034, 7502666989951898117L ^ l1),
                                       3.0F,
                                       RangesKt.rangeTo(3.0F, 6.0F),
                                       null,
                                       null,
                                       c<"x">(5759, 3575422527510761357L ^ l1),
                                       null,
                                       j3
                                    );
                                    n = SettingFactory.r(I, b<"w">(5829, 2691072285687910096L ^ l1), true, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    D = k_.g(
                                       i4,
                                       SettingFactory.i(
                                          I,
                                          k3,
                                          b<"w">(20151, 2946855359827695248L ^ l1),
                                          c<"x">(23146, 8324030138011386873L ^ l1),
                                          new IntRange(1, c<"x">(2079, 632659827072848285L ^ l1)),
                                          null,
                                          null,
                                          c<"x">(5759, 3575422527510761357L ^ l1),
                                          null
                                       ),
                                       1,
                                       b<"w">(22220, 8873047062707424903L ^ l1)
                                    );
                                    ac = SettingFactory.P(
                                       I, b<"w">(6829, 1199831223452140248L ^ l1), cg.DEFAULT, l2, null, null, c<"x">(13280, 3021441801792842262L ^ l1), null
                                    );
                                    O = SettingFactory.r(I, b<"w">(11363, 630980595007173742L ^ l1), true, null, KillAura::d, 4, l3, null);
                                    X = SettingFactory.P(
                                       I, b<"w">(2708, 3624616189121860237L ^ l1), fj.NONE, l2, null, null, c<"x">(13280, 3021441801792842262L ^ l1), null
                                    );
                                    aB = SettingFactory.r(
                                       I, b<"w">(18797, 5949197398138638677L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null
                                    );
                                    c = SettingFactory.r(I, b<"w">(20898, 8280840009529674156L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    w = SettingFactory.i(
                                       I,
                                       k3,
                                       b<"w">(2529, 6284434684922597817L ^ l1),
                                       c<"x">(8329, 6292051455414565180L ^ l1),
                                       new IntRange(1, c<"x">(230, 3841837486205720925L ^ l1)),
                                       null,
                                       KillAura::k,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       null
                                    );
                                    r = SettingFactory.i(
                                       I,
                                       k3,
                                       b<"w">(26443, 4920943744251035414L ^ l1),
                                       c<"x">(11391, 5774980855767234024L ^ l1),
                                       new IntRange(1, c<"x">(230, 3841837486205720925L ^ l1)),
                                       null,
                                       KillAura::L,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       null
                                    );
                                    R = SettingFactory.r(I, b<"w">(321, 1117638043012864263L ^ l1), true, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    B = SettingFactory.r(I, b<"w">(21153, 5332846713036720886L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    J = SettingFactory.r(I, b<"w">(18252, 6803737641319489371L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    F = SettingFactory.i(
                                       I,
                                       k3,
                                       b<"w">(19327, 7354069910793474847L ^ l1),
                                       c<"x">(4215, 4636553381348592124L ^ l1),
                                       new IntRange(0, c<"x">(24556, 3747780760379491857L ^ l1)),
                                       null,
                                       KillAura::v,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       null
                                    );
                                    t = SettingFactory.i(
                                       I,
                                       k3,
                                       b<"w">(27194, 4579779119821517382L ^ l1),
                                       c<"x">(3120, 7804479751834031525L ^ l1),
                                       new IntRange(c<"x">(11680, 6411951440688804905L ^ l1), c<"x">(3120, 7804479751834031525L ^ l1)),
                                       null,
                                       null,
                                       c<"x">(5759, 3575422527510761357L ^ l1),
                                       null
                                    );
                                    s = SettingFactory.r(I, b<"w">(7920, 7891444722808948374L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    C = SettingFactory.r(I, b<"w">(3136, 6639178421954810925L ^ l1), true, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    T = SettingFactory.P(
                                       I,
                                       b<"w">(6545, 8520533223737917932L ^ l1),
                                       su.catlean.model.enums.k.UNPRESS,
                                       l2,
                                       null,
                                       null,
                                       c<"x">(13280, 3021441801792842262L ^ l1),
                                       null
                                    );
                                    Z = SettingFactory.r(I, b<"w">(28928, 2517939612117264762L ^ l1), true, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    g = SettingFactory.r(I, b<"w">(9520, 5314755673122225545L ^ l1), true, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    h = SettingFactory.r(I, b<"w">(6242, 8542577261567246437L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    L = SettingFactory.r(I, b<"w">(18125, 4152402294039600871L ^ l1), false, null, null, c<"x">(13280, 3021441801792842262L ^ l1), l3, null);
                                    q = SettingFactory.P(
                                       I, b<"w">(31447, 3406155237388640915L ^ l1), n9.OFF, l2, null, null, c<"x">(13280, 3021441801792842262L ^ l1), null
                                    );
                                    a2 = SettingFactory.P(
                                       I, b<"w">(27270, 6492258181061931765L ^ l1), ko.NORMAL, l2, null, null, c<"x">(13280, 3021441801792842262L ^ l1), null
                                    );
                                    W = SettingFactory.P(
                                       I, b<"w">(20261, 2163475358456141632L ^ l1), ds.COMETS, l2, null, null, c<"x">(13280, 3021441801792842262L ^ l1), null
                                    );
                                    v = SettingFactory.P(
                                       I, b<"w">(5788, 8143104705100484257L ^ l1), qq.Distance, l2, null, null, c<"x">(13280, 3021441801792842262L ^ l1), null
                                    );
                                    Q = SettingFactory.f(I, b<"w">(26638, 7068164157970739233L ^ l1), ConditionMode.BOOLS, null, 4, i5, null);
                                    o = SettingFactory.r(
                                       I,
                                       b<"w">(19302, 1356736326057087839L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    H = SettingFactory.r(
                                       I,
                                       b<"w">(7761, 2489322664442103347L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    i = SettingFactory.r(
                                       I,
                                       b<"w">(17566, 619825582651235547L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    S = SettingFactory.r(
                                       I,
                                       b<"w">(13279, 2897637682144390134L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    e = SettingFactory.r(
                                       I,
                                       b<"w">(15359, 5748746030318265313L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    V = SettingFactory.r(
                                       I,
                                       b<"w">(28165, 7658252366824404494L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    M = SettingFactory.i(I, b<"w">(26453, 5968276774589595504L ^ l1), true, I.f(j4, (char)k4), i2, j2, KillAura::U, (short)k2);
                                    y = SettingFactory.r(
                                       I,
                                       b<"w">(11886, 5385795646641813083L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    Y = SettingFactory.r(
                                       I,
                                       b<"w">(23894, 257402895203157353L ^ l1),
                                       false,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    j = SettingFactory.r(
                                       I,
                                       b<"w">(7858, 7215963773825779358L ^ l1),
                                       false,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    P = SettingFactory.r(
                                       I,
                                       b<"w">(26271, 4605294808078155518L ^ l1),
                                       false,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    a9 = SettingFactory.r(
                                       I,
                                       b<"w">(10431, 2883557844217442507L ^ l1),
                                       true,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    p = SettingFactory.r(
                                       I,
                                       b<"w">(17126, 8387009328924777129L ^ l1),
                                       false,
                                       I.f(j4, (char)k4),
                                       null,
                                       c<"x">(1083, 4971312632477212054L ^ l1),
                                       l3,
                                       null
                                    );
                                    gy[] agy = new gy[]{co.l, uu.h, h0.h, sm.I, he.G};
                                    a = CollectionsKt.listOf(agy);
                                    d = new v1(0.0F, 0.0F, false, l4, null, c<"x">(13280, 3021441801792842262L ^ l1), null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k5] = i6;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "A\u0012\u00d6DNt\u0015\f\u00de\u00e2\u00d8\u009e\u0099I*\u00ba";
                                 k = "A\u0012\u00d6DNt\u0015\f\u00de\u00e2\u00d8\u009e\u0099I*\u00ba".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k5 = jx++;
                           l5 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j5);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j5 += c0) < k1) {
                     c0 = s1.charAt(j5);
                     continue label54;
                  }

                  s1 = "\u0083\u00f0\u00ba%\u00f0O\u0081\u001c!\u00d0]\u00f3\u00e4\u0082C\u00c0<*\u00b6\u001ek0\u0002\u00b8\u00a5\u00d4,Y\u00af(s7(\u0016\u0087\u0083:?\f\u000fH.BK\u00a3x\u0097&\u007f\\\u00fa\u00a2\u009f Aoq\u00fd\u0096\u00db\u009f(\\\u00d3\u00f5\u00be\u007f\u00ef\u00c8f\"\u00b8\u00a8";
                  k1 = "\u0083\u00f0\u00ba%\u00f0O\u0081\u001c!\u00d0]\u00f3\u00e4\u0082C\u00c0<*\u00b6\u001ek0\u0002\u00b8\u00a5\u00d4,Y\u00af(s7(\u0016\u0087\u0083:?\f\u000fH.BK\u00a3x\u0097&\u007f\\\u00fa\u00a2\u009f Aoq\u00fd\u0096\u00db\u009f(\\\u00d3\u00f5\u00be\u007f\u00ef\u00c8f\"\u00b8\u00a8"
                     .length();
                  c0 = ' ';
                  j5 = -1;
            }

            s2 = s1.substring(++j5, j5 + c0);
            b1 = 0;
         }
      }
   }

   public static void r(int[] var0) {
      N = var0;
   }

   public static int[] R() {
      return N;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27012;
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
            throw new RuntimeException("su/catlean/jv", exception);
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
         throw new RuntimeException("su/catlean/jv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10248;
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
            throw new RuntimeException("su/catlean/jv", exception);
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
         throw new RuntimeException("su/catlean/jv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
