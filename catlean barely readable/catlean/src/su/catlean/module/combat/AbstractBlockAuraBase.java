package su.catlean.module.combat;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.render.q;

public abstract class AbstractBlockAuraBase extends Module {
   static final KProperty[] G;
   private final int O;
   private boolean h;
   @NotNull
   private final EnumSetting V;
   @NotNull
   private final IntSetting u;
   @NotNull
   private final IntSetting B;
   @NotNull
   private final BoolSetting d;
   @NotNull
   private final BoolSetting T;
   @NotNull
   private final EnumSetting W;
   @NotNull
   private final EnumSetting Y;
   @NotNull
   private final EnumSetting j;
   @NotNull
   private final FloatSetting q;
   @NotNull
   private final FloatSetting F;
   @NotNull
   private final GroupSetting s;
   @NotNull
   private final BoolSetting N;
   @NotNull
   private final BoolSetting o;
   @NotNull
   private final BoolSetting y;
   @NotNull
   private final BoolSetting r;
   @NotNull
   private final EnumSetting H;
   @NotNull
   private final EnumSetting I;
   @NotNull
   private final BoolSetting a;
   @NotNull
   private final ColorSetting p;
   @NotNull
   private final ColorSetting i;
   @NotNull
   private final ii M;
   private int v;
   private static boolean t;
   private static final long ab = xf.a(-762508663353805694L, 6984429691085246744L, MethodHandles.lookup().lookupClass()).a(60768921940103L);
   private static final String[] fb;
   private static final String[] gb;
   private static final Map hb = new HashMap(13);
   private static final long[] lb;
   private static final Integer[] mb;
   private static final Map nb;

   public AbstractBlockAuraBase(@NotNull String var1, @NotNull SubCategory var2, int var3, long var4, boolean var6) {
      var4 = ab ^ var4;
      long ix = var4 ^ 124619791913948L;
      long jx = var4 ^ 69134529754104L;
      long k = var4 ^ 121636752130686L;
      long l = var4 ^ 32277474792131L;
      long i1 = var4 ^ 29809354994786L;
      long j1 = var4 ^ 28598203301403L;
      long k1 = var4 ^ 117558936829580L;
      long l1 = var4 ^ 97109126431523L;
      Intrinsics.checkNotNullParameter(var1, b<"e">(2811, 5806904747360274025L ^ var4));
      Intrinsics.checkNotNullParameter(var2, b<"e">(27387, 5343563925660247593L ^ var4));
      super(var1, var2, null, jx, 4, null);
      this.O = var3;
      this.h = var6;
      this.V = SettingFactory.P(this, b<"e">(26163, 8604017616705596128L ^ var4), u_.Vanilla, k, null, null, e<"w">(2342, 2177099905990733471L ^ var4), null);
      this.u = SettingFactory.i(
         this,
         l,
         b<"e">(15302, 2465643963251226399L ^ var4),
         e<"w">(12699, 2443028562145547838L ^ var4),
         new IntRange(2, e<"w">(32057, 6665787569668020881L ^ var4)),
         null,
         AbstractBlockAuraBase::y,
         e<"w">(7772, 8356485205986261474L ^ var4),
         null
      );
      this.B = SettingFactory.i(
         this,
         l,
         b<"e">(23129, 1407699371756852981L ^ var4),
         0,
         new IntRange(0, e<"w">(27848, 5268375804015364963L ^ var4)),
         null,
         AbstractBlockAuraBase::X,
         e<"w">(7772, 8356485205986261474L ^ var4),
         null
      );
      this.d = SettingFactory.r(this, b<"e">(9076, 3069943201350479848L ^ var4), true, null, null, e<"w">(10054, 4942039423866175729L ^ var4), j1, null);
      this.T = SettingFactory.r(this, b<"e">(15586, 8046293133227552848L ^ var4), false, null, AbstractBlockAuraBase::Q, 4, j1, null);
      this.W = SettingFactory.P(this, b<"e">(31319, 6403583254952851156L ^ var4), su.catlean.model.enums.eb.Normal, k, null, null, e<"w">(10054, 4942039423866175729L ^ var4), null);
      this.Y = SettingFactory.P(this, b<"e">(20395, 2915778037215691539L ^ var4), tm.Strict, k, null, null, e<"w">(10054, 4942039423866175729L ^ var4), null);
      this.j = SettingFactory.P(this, b<"e">(20841, 1962077119858646477L ^ var4), iu.Silent, k, null, null, e<"w">(10054, 4942039423866175729L ^ var4), null);
      this.q = SettingFactory.H(
         this, b<"e">(8404, 5161260336792759395L ^ var4), 4.0F, RangesKt.rangeTo(2.0F, 10.0F), null, AbstractBlockAuraBase::E, e<"w">(7772, 8356485205986261474L ^ var4), null, i1
      );
      this.F = SettingFactory.H(
         this,
         b<"e">(13566, 5807483705003899000L ^ var4),
         4.0F,
         RangesKt.rangeTo(2.0F, 10.0F),
         null,
         AbstractBlockAuraBase::V,
         e<"w">(7772, 8356485205986261474L ^ var4),
         null,
         i1
      );
      this.s = SettingFactory.f(this, b<"e">(15220, 4223396130696591354L ^ var4), ConditionMode.BOOLS, null, 4, l1, null);
      this.N = SettingFactory.r(this, b<"e">(10105, 4818336875161775099L ^ var4), false, this.T(ix), null, e<"w">(7772, 8356485205986261474L ^ var4), j1, null);
      this.o = SettingFactory.r(this, b<"e">(19635, 3597355550802542646L ^ var4), false, this.T(ix), null, e<"w">(7772, 8356485205986261474L ^ var4), j1, null);
      this.y = SettingFactory.r(this, b<"e">(5527, 3526316477265205562L ^ var4), false, this.T(ix), null, e<"w">(7772, 8356485205986261474L ^ var4), j1, null);
      this.r = SettingFactory.r(this, b<"e">(20582, 1046326912740596972L ^ var4), false, this.T(ix), null, e<"w">(7772, 8356485205986261474L ^ var4), j1, null);
      this.H = SettingFactory.P(this, b<"e">(9748, 1574120420744522413L ^ var4), su.catlean.model.enums.p.BOTH, k, null, null, e<"w">(10054, 4942039423866175729L ^ var4), null);
      this.I = SettingFactory.P(this, b<"e">(1396, 2796139855614233087L ^ var4), yp.Fade, k, null, null, e<"w">(10054, 4942039423866175729L ^ var4), null);
      this.a = SettingFactory.r(this, b<"e">(12330, 8063642599075740808L ^ var4), false, null, null, e<"w">(10054, 4942039423866175729L ^ var4), j1, null);
      fh fh = this;
      String sx = b<"e">(26982, 6320417142693438917L ^ var4);
      Color color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"e">(5120, 2615114790493083808L ^ var4));
      this.p = SettingFactory.T(fh, sx, color, k1, null, AbstractBlockAuraBase::S, 4, null);
      fh = this;
      sx = b<"e">(18921, 1742025900273010024L ^ var4);
      color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"e">(27752, 2254907781201535183L ^ var4));
      this.i = SettingFactory.T(fh, sx, color, k1, null, AbstractBlockAuraBase::b, 4, null);
      this.M = new ii();
   }

   public AbstractBlockAuraBase(String var1, SubCategory var2, int var3, long var4, boolean var6, int var7, DefaultConstructorMarker var8) {
      var4 = ab ^ var4;
      long ix = var4 ^ 132153659142883L;
      if ((var7 & 4) != 0) {
         var3 = e<"w">(20653, 7043027088832855178L ^ var4);
      }

      if ((var7 & e<"w">(7772, 8356452068787794540L ^ var4)) != 0) {
         var6 = true;
      }

      this(var1, var2, var3, ix, var6);
   }

   public final int X() {
      return this.O;
   }

   private final u_ U(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 48499575472495L;
      return (u_)this.V.p(this, jx, G[0]);
   }

   private final void D(long var1, u_ var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 64072845457866L;
      this.V.E(this, ix, G[0], var3);
   }

   private final int C(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 96443733490514L;
      return ((Number)this.u.p(this, ix, G[1])).intValue();
   }

   private final void H(int var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 60461587369675L;
      this.u.E(this, ix, G[1], var1);
   }

   private final int q(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 12842856303995L;
      return ((Number)this.B.p(this, ix, G[2])).intValue();
   }

   private final void z(long var1, int var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 137216993239960L;
      this.B.E(this, ix, G[2], var3);
   }

   protected final boolean G(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 77577814076089L;
      return (Boolean)this.d.p(this, ix, G[3]);
   }

   protected final void i(boolean var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 9230647918163L;
      this.d.E(this, ix, G[3], var1);
   }

   protected final boolean M(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 6858999235150L;
      return (Boolean)this.T.p(this, ix, G[4]);
   }

   protected final void j(long var1, boolean var3, byte var4) {
      long ix = (var1 << 8 | (long)var4 << 56 >>> 56) ^ ab;
      long jx = ix ^ 6821893970077L;
      this.T.E(this, jx, G[4], var3);
   }

   @NotNull
   protected final eb A(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 137238794365266L;
      return (eb)this.W.p(this, ix, G[5]);
   }

   protected final void H(@NotNull eb var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 45444183021448L;
      Intrinsics.checkNotNullParameter(var1, b<"e">(12603, 8117406925630418552L ^ var2));
      this.W.E(this, ix, G[5], var1);
   }

   @NotNull
   protected final tm Y(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 79973140067833L;
      return (tm)this.Y.p(this, ix, G[e<"w">(16046, 7266017450787482992L ^ var1)]);
   }

   protected final void N(@NotNull tm var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 102279218818500L;
      Intrinsics.checkNotNullParameter(var1, b<"e">(12603, 8117358748715750452L ^ var2));
      this.Y.E(this, ix, G[e<"w">(16046, 7266013562260582593L ^ var2)], var1);
   }

   @NotNull
   protected final iu v(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 5331656520667L;
      return (iu)this.j.p(this, ix, G[e<"w">(25425, 8386196049081644722L ^ var1)]);
   }

   protected final void k(short var1, char var2, int var3, @NotNull iu var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 66792951747024L;
      Intrinsics.checkNotNullParameter(var4, b<"e">(12603, 8117394717885622304L ^ ix));
      this.j.E(this, jx, G[e<"w">(13603, 6028394606057981776L ^ ix)], var4);
   }

   protected final float R(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 138731109621823L;
      return ((Number)this.q.p(this, ix, G[e<"w">(7772, 8356539295376365633L ^ var1)])).floatValue();
   }

   protected final void U(char var1, float var2, short var3, int var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ ab;
      long jx = ix ^ 26163711841756L;
      this.q.E(this, jx, G[e<"w">(13279, 1690725651802326438L ^ ix)], var2);
   }

   protected final float O(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ ab;
      long jx = ix ^ 49261890064242L;
      return ((Number)this.F.p(this, jx, G[e<"w">(26274, 777795586694729716L ^ ix)])).floatValue();
   }

   protected final void z(float var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 122899922181982L;
      this.F.E(this, ix, G[e<"w">(13218, 4763994625232719709L ^ var2)], var1);
   }

   @NotNull
   protected final Condition T(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 8375004539693L;
      return (nl)this.s.p(this, ix, G[e<"w">(27848, 5268412647345136082L ^ var1)]);
   }

   protected final boolean h(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 66214683566935L;
      return (Boolean)this.N.p(this, jx, G[e<"w">(29212, 7273568349452793712L ^ ix)]);
   }

   protected final boolean k(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 3530647463552L;
      return (Boolean)this.o.p(this, jx, G[e<"w">(10054, 4942010669922101229L ^ ix)]);
   }

   protected final boolean Q(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 44480081285751L;
      return (Boolean)this.y.p(this, ix, G[e<"w">(18116, 3064419178305680001L ^ var1)]);
   }

   protected final boolean J(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 44696022341274L;
      return (Boolean)this.r.p(this, ix, G[e<"w">(10018, 6685482706137520024L ^ var1)]);
   }

   @NotNull
   protected final p n(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 72759875186376L;
      return (p)this.H.p(this, ix, G[e<"w">(3858, 7448898765813729273L ^ var1)]);
   }

   protected final void b(int var1, int var2, byte var3, @NotNull p var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ ab;
      long jx = ix ^ 140391586869875L;
      Intrinsics.checkNotNullParameter(var4, b<"e">(17975, 493234795496094952L ^ ix));
      this.H.E(this, jx, G[e<"w">(10604, 6749092102184253605L ^ ix)], var4);
   }

   @NotNull
   protected final yp s(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 72802490688039L;
      return (yp)this.I.p(this, ix, G[e<"w">(9569, 8977061490505408891L ^ var1)]);
   }

   protected final void G(long var1, @NotNull yp var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 75881919655313L;
      Intrinsics.checkNotNullParameter(var3, b<"e">(12603, 8117385110858257505L ^ var1));
      this.I.E(this, ix, G[e<"w">(9569, 8977076870381775681L ^ var1)], var3);
   }

   protected final boolean m(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 81717061863495L;
      return (Boolean)this.a.p(this, jx, G[e<"w">(23433, 7795328389486835174L ^ ix)]);
   }

   @NotNull
   protected final Color S(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 91823142339991L;
      return (Color)this.p.p(this, ix, G[e<"w">(21861, 7630046494816220878L ^ var1)]);
   }

   @NotNull
   protected final Color a(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 75466433491703L;
      return (Color)this.i.p(this, ix, G[e<"w">(27897, 7580270452685535279L ^ var1)]);
   }

   @NotNull
   protected final ii x() {
      return this.M;
   }

   @Flow
   protected final void F(@NotNull ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   protected final boolean F(@NotNull List var1, boolean var2, boolean var3, @NotNull List var4, boolean var5, long var6) {
      var6 = ab ^ var6;
      long l = var6 ^ 36966301691262L;
      int ix = (int)((var6 ^ 36966301691262L) >>> 48);
      int jx = (int)((var6 ^ 36966301691262L) << 16 >>> 48);
      int k = (int)(l << 32 >>> 32);
      boolean flag4 = xm.a<"m">(6793591798811041376L, var6);
      Intrinsics.checkNotNullParameter(var1, b<"e">(15004, 2294681910784948517L ^ var6));
      Intrinsics.checkNotNullParameter(var4, b<"e">(23972, 3960250812252986945L ^ var6));
      boolean flag = flag4;
      Iterable iterable = var4;
      boolean flag1 = false;
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, e<"w">(13894, 7671786243105267357L ^ var6)));
      boolean flag2 = false;
      Iterator iterator = iterable.iterator();

      label22:
      while (true) {
         if (iterator.hasNext()) {
            object1 = iterator.next();
         } else {
            object1 = collection;
            if (var6 >= 0L) {
               break;
            }
         }

         while (true) {
            Object object = object1;
            object1 = collection;
            Block block = (Block)object;
            if (!flag) {
               break label22;
            }

            boolean flag3 = false;
            collection.add(block.asItem());
            if (flag) {
               break;
            }

            object1 = collection;
            if (var6 >= 0L) {
               break label22;
            }
         }
      }

      List list = (List)object1;
      return this.i((short)ix, var1, var2, var3, (char)jx, k, list, var5);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   public static boolean s(AbstractBlockAuraBase var0, List var1, long var2, boolean var4, boolean var5, List var6, boolean var7, int var8, Object var9) {
      var2 = ab ^ var2;
      long ix = var2 ^ 126179853447600L;
      long jx = var2 ^ 35435330863515L;
      boolean flag = xm.a<"m">(7399924708515686038L, var2);

      try {
         if (var9 != null) {
            throw new UnsupportedOperationException(b<"e">(5553, 1283197900347764465L ^ var2));
         }
      } catch (UnsupportedOperationException unsupportedoperationexception3) {
         throw xm.a<"m">(unsupportedoperationexception3, 7382353415078752510L, var2);
      }

      int k;
      boolean flag1;
      label100: {
         label99: {
            label98: {
               try {
                  k = var8 & 2;
                  flag1 = flag;
                  if (var2 < 0L) {
                     break label100;
                  }

                  if (!flag) {
                     break label99;
                  }

                  if (k == 0) {
                     break label98;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception7) {
                  throw xm.a<"m">(unsupportedoperationexception7, 7382353415078752510L, var2);
               }

               var4 = false;
            }

            k = var8 & 4;
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception2) {
            throw xm.a<"m">(unsupportedoperationexception2, 7382353415078752510L, var2);
         }
      }

      label87: {
         label86: {
            label85: {
               try {
                  if (var2 < 0L) {
                     break label87;
                  }

                  if (!flag1) {
                     break label86;
                  }

                  if (k == 0) {
                     break label85;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception6) {
                  throw xm.a<"m">(unsupportedoperationexception6, 7382353415078752510L, var2);
               }

               var5 = false;
            }

            k = var8 & e<"w">(7772, 8356458192915598973L ^ var2);
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception1) {
            throw xm.a<"m">(unsupportedoperationexception1, 7382353415078752510L, var2);
         }
      }

      label74: {
         label73: {
            label72: {
               try {
                  if (var2 <= 0L) {
                     break label74;
                  }

                  if (!flag1) {
                     break label73;
                  }

                  if (k == 0) {
                     break label72;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception5) {
                  throw xm.a<"m">(unsupportedoperationexception5, 7382353415078752510L, var2);
               }

               var6 = var0.t(ix);
            }

            k = var8 & e<"w">(9569, 8976992938421663071L ^ var2);
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception) {
            throw xm.a<"m">(unsupportedoperationexception, 7382353415078752510L, var2);
         }
      }

      try {
         if (!flag1) {
            return (boolean)k;
         }

         if (k == 0) {
            return var0.F(var1, var4, var5, var6, var7, jx);
         }
      } catch (UnsupportedOperationException unsupportedoperationexception4) {
         throw xm.a<"m">(unsupportedoperationexception4, 7382353415078752510L, var2);
      }

      var7 = false;
      return var0.F(var1, var4, var5, var6, var7, jx);
   }

   protected final boolean i(short param1, @NotNull List param2, boolean param3, boolean param4, char param5, int param6, @NotNull List param7, boolean param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   public static boolean t(AbstractBlockAuraBase var0, List var1, boolean var2, int var3, boolean var4, List var5, int var6, byte var7, boolean var8, int var9, Object var10) {
      long ix = ((long)var3 << 32 | (long)var6 << 40 >>> 32 | (long)var7 << 56 >>> 56) ^ ab;
      long jx = ix ^ 25377896523842L;
      long k1 = ix ^ 35019074673165L;
      int k = (int)((ix ^ 35019074673165L) >>> 48);
      int l = (int)((ix ^ 35019074673165L) << 16 >>> 48);
      int i1 = (int)(k1 << 32 >>> 32);
      boolean flag = xm.a<"m">(2969158550257264915L, ix);

      try {
         if (var10 != null) {
            throw new UnsupportedOperationException(b<"e">(21153, 8021263872494429697L ^ ix));
         }
      } catch (UnsupportedOperationException unsupportedoperationexception3) {
         throw xm.a<"m">(unsupportedoperationexception3, 3023642656199311227L, ix);
      }

      int j1;
      label100: {
         label99: {
            label98: {
               try {
                  j1 = var9 & 2;
                  flag1 = flag;
                  if (var6 <= 0) {
                     break label100;
                  }

                  if (!flag) {
                     break label99;
                  }

                  if (j1 == 0) {
                     break label98;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception7) {
                  throw xm.a<"m">(unsupportedoperationexception7, 3023642656199311227L, ix);
               }

               var2 = false;
            }

            j1 = var9 & 4;
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception2) {
            throw xm.a<"m">(unsupportedoperationexception2, 3023642656199311227L, ix);
         }
      }

      label87: {
         label86: {
            label85: {
               try {
                  if (var3 <= 0) {
                     break label87;
                  }

                  if (!flag1) {
                     break label86;
                  }

                  if (j1 == 0) {
                     break label85;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception6) {
                  throw xm.a<"m">(unsupportedoperationexception6, 3023642656199311227L, ix);
               }

               var4 = false;
            }

            j1 = var9 & e<"w">(7772, 8356530105739133432L ^ ix);
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception1) {
            throw xm.a<"m">(unsupportedoperationexception1, 3023642656199311227L, ix);
         }
      }

      label74: {
         label73: {
            label72: {
               try {
                  if (var3 < 0) {
                     break label74;
                  }

                  if (!flag1) {
                     break label73;
                  }

                  if (j1 == 0) {
                     break label72;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception5) {
                  throw xm.a<"m">(unsupportedoperationexception5, 3023642656199311227L, ix);
               }

               var5 = var0.r(jx);
            }

            j1 = var9 & e<"w">(9569, 8977061827578133210L ^ ix);
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception) {
            throw xm.a<"m">(unsupportedoperationexception, 3023642656199311227L, ix);
         }
      }

      try {
         if (!flag1) {
            return (boolean)j1;
         }

         if (j1 == 0) {
            return var0.i((short)k, var1, var2, var4, (char)l, i1, var5, var8);
         }
      } catch (UnsupportedOperationException unsupportedoperationexception4) {
         throw xm.a<"m">(unsupportedoperationexception4, 3023642656199311227L, ix);
      }

      var8 = false;
      return var0.i((short)k, var1, var2, var4, (char)l, i1, var5, var8);
   }

   private final boolean Y(long param1, BlockPos param3, List param4, boolean param5, boolean param6, boolean param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   }

   static boolean D(AbstractBlockAuraBase var0, int var1, BlockPos var2, List var3, boolean var4, boolean var5, boolean var6, int var7, short var8, int var9, Object var10) {
      long ix = ((long)var1 << 32 | (long)var7 << 48 >>> 32 | (long)var8 << 48 >>> 48) ^ ab;
      long jx = ix ^ 109118685410909L;
      boolean flag = xm.a<"m">(-5846946464676403857L, ix);

      try {
         if (var10 != null) {
            throw new UnsupportedOperationException(b<"e">(18867, 3646651729725848163L ^ ix));
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -5844460421762385815L, ix);
      }

      try {
         int k = var9 & e<"w">(29664, 4691555900983094090L ^ ix);
         if (flag) {
            return (boolean)k;
         }

         if (k == 0) {
            return var0.Y(jx, var2, var3, var4, var5, var6);
         }
      } catch (UnsupportedOperationException unsupportedoperationexception1) {
         throw xm.a<"m">(unsupportedoperationexception1, -5844460421762385815L, ix);
      }

      var6 = false;
      return var0.Y(jx, var2, var3, var4, var5, var6);
   }

   protected boolean I(@NotNull Entity var1, long var2) {
      long l = var2 ^ 441122365467L;
      int ix = (int)((var2 ^ 441122365467L) >>> 48);
      int jx = (int)((var2 ^ 441122365467L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      boolean flag1 = xm.a<"m">(-6938240718933158910L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"e">(5883, 3711474774407943198L ^ var2));
      boolean flag = flag1;

      try {
         flag1 = this.i((short)ix, jx, (short)k);
         if (flag) {
            return flag1;
         }

         if (!flag1) {
            return true;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -6950921407892043516L, var2);
      }

      return false;
   }

   private final Entity W(BlockPos var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 110830574713989L;
      List list = lz.M(ix).getEntitiesOfClass(Entity.class, new AABB(var1));
      Intrinsics.checkNotNullExpressionValue(list, b<"e">(25057, 1614939927245411037L ^ var2));
      Iterable iterable = list;
      boolean flag = xm.a<"m">(-5885561346694076954L, var2);
      boolean flag1 = false;

      label27:
      for (Object object1 : iterable) {
         label25:
         while (true) {
            Object object = object1;
            object1 = object;

            do {
               Entity entity = (Entity)object1;
               boolean flag2 = false;
               if (!(entity instanceof EndCrystal)) {
                  continue label27;
               }

               object1 = object;
               if (var2 < 0L) {
                  continue label25;
               }
            } while (flag);

            return (Entity)object;
         }
      }

      return (Entity)null;
   }

   protected final boolean y(@NotNull BlockPos var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 10443233303489L;
      long jx = var2 ^ 103947152268879L;
      boolean flag1 = xm.a<"m">(-8508530545077106228L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"e">(13555, 25983544806580389L ^ var2));
      boolean flag = flag1;

      Class<LivingEntity> oclass;
      AABB aabb;
      label34: {
         try {
            clientlevel = lz.M(ix);
            oclass = LivingEntity.class;
            if (Phase.e.l(jx)) {
               aabb = new AABB(var1).inflate(-1.0E-12, 0.0, -1.0E-12);
               break label34;
            }
         } catch (UnsupportedOperationException unsupportedoperationexception1) {
            throw xm.a<"m">(unsupportedoperationexception1, -8563291719427039324L, var2);
         }

         aabb = new AABB(var1);
      }

      try {
         List list = clientlevel.getEntitiesOfClass(oclass, aabb);
         Intrinsics.checkNotNullExpressionValue(list, b<"e">(30720, 3199226917428718709L ^ var2));
         flag1 = list.isEmpty();
         if (!flag) {
            return flag1;
         }

         if (!flag1) {
            return true;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -8563291719427039324L, var2);
      }

      return false;
   }

   @NotNull
   protected List t(long var1) {
      Block[] ablock = new Block[]{Blocks.OBSIDIAN, Blocks.ENDER_CHEST, Blocks.NETHERITE_BLOCK, Blocks.RESPAWN_ANCHOR};
      return CollectionsKt.listOf(ablock);
   }

   @NotNull
   protected List r(long var1) {
      return CollectionsKt.emptyList();
   }

   @NotNull
   protected t2 N() {
      return t2.ONLY_CRYSTALS;
   }

   protected boolean i(short param1, int param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   }

   private static final boolean y(AbstractBlockAuraBase var0) {
      long ix = ab ^ 119146325792707L;
      long i1 = ix ^ 8712285128520L;
      int jx = (int)((ix ^ 8712285128520L) >>> 32);
      int k = (int)((ix ^ 8712285128520L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (var0.U(jx, (short)k, (char)l) == u_.Instant) {
            return true;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -1208628135859537481L, ix);
      }

      return false;
   }

   private static final boolean X(AbstractBlockAuraBase var0) {
      long ix = ab ^ 135206686111461L;
      long i1 = ix ^ 19004504335982L;
      int jx = (int)((ix ^ 19004504335982L) >>> 32);
      int k = (int)((ix ^ 19004504335982L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (var0.U(jx, (short)k, (char)l) == u_.Instant) {
            return true;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, 1016689512520046737L, ix);
      }

      return false;
   }

   private static final boolean Q(AbstractBlockAuraBase param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   }

   private static final boolean E(AbstractBlockAuraBase var0) {
      return var0.h;
   }

   private static final boolean V(AbstractBlockAuraBase var0) {
      return var0.h;
   }

   private static final boolean S(AbstractBlockAuraBase var0) {
      long ix = ab ^ 59837768280047L;
      long i1 = ix ^ 65500762603084L;
      int jx = (int)((ix ^ 65500762603084L) >>> 48);
      int k = (int)((ix ^ 65500762603084L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      boolean flag = xm.a<"m">(2293737576337760243L, ix);

      try {
         boolean flag1 = var0.m((char)jx, (char)k, l);
         if (!flag) {
            return flag1;
         }

         if (!flag1) {
            return true;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, 2240062723722070427L, ix);
      }

      return false;
   }

   private static final boolean b(AbstractBlockAuraBase var0) {
      long ix = ab ^ 93023091742135L;
      long i1 = ix ^ 98286653738004L;
      int jx = (int)((ix ^ 98286653738004L) >>> 48);
      int k = (int)((ix ^ 98286653738004L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      boolean flag = xm.a<"m">(-1329515325751218773L, ix);

      try {
         boolean flag1 = var0.m((char)jx, (char)k, l);
         if (!flag) {
            return flag1;
         }

         if (!flag1) {
            return true;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -1347086618834060349L, ix);
      }

      return false;
   }

   private static final boolean I(List param0, ItemStack param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AbstractBlockAuraBase.txt]
   }

   private static final Unit d() {
      return Unit.INSTANCE;
   }

   static {
      long l1 = ab ^ 138703306609358L;
      xm.a<"m">(true, -1552464461545017907L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[78];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/AbstractBlockAuraBase/2.txt>";
      int k1 = 10589 /* encrypted table #0, raw/blobs/AbstractBlockAuraBase/0.txt */;
      char c0 = '0';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     fb = astring;
                     gb = new String[78];
                     nb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[33];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/AbstractBlockAuraBase/3.txt>";
                     int k = 1040 /* encrypted table #1, raw/blobs/AbstractBlockAuraBase/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    lb = along;
                                    mb = new Integer[33];
                                    KProperty[] akproperty = new KProperty[e<"w">(21364, 4055756141241880329L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(16452, 4025539840344897342L ^ l1), b<"e">(20500, 682291104391178079L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(28499, 5660290884658501663L ^ l1), b<"e">(31942, 817340360103103394L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(22889, 3884939070553042475L ^ l1), b<"e">(2475, 7662492123788017369L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(9799, 1266893919006609671L ^ l1), b<"e">(12820, 9021038191623914832L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(31697, 232334210750123156L ^ l1), b<"e">(19504, 4232393582876867406L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(13429, 2154401921068909353L ^ l1), b<"e">(27229, 4153154950252469549L ^ l1), 0
                                    );
                                    akproperty[e<"w">(16046, 7266059631088706254L ^ l1)] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(10992, 2759128858008608152L ^ l1), b<"e">(3566, 3562921883928427236L ^ l1), 0
                                    );
                                    akproperty[e<"w">(25425, 8386162488060444462L ^ l1)] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(17582, 6652910163755185099L ^ l1), b<"e">(2519, 1926600993517862570L ^ l1), 0
                                    );
                                    akproperty[e<"w">(7772, 8356565745768563257L ^ l1)] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(24399, 7620384616266934338L ^ l1), b<"e">(23202, 2745666466002185677L ^ l1), 0
                                    );
                                    akproperty[e<"w">(26274, 777717997442890433L ^ l1)] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(7763, 6895898307967052089L ^ l1), b<"e">(704, 7336803839322453395L ^ l1), 0
                                    );
                                    akproperty[e<"w">(27848, 5268446995801764024L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(5596, 7361508438435226320L ^ l1), b<"e">(3540, 5421738870069885589L ^ l1), 0
                                    );
                                    akproperty[e<"w">(13555, 2131632994927061150L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(24657, 8354650726174594847L ^ l1), b<"e">(4992, 5972327474881651957L ^ l1), 0
                                    );
                                    akproperty[e<"w">(10054, 4942113367652350762L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(23226, 2872811109322894830L ^ l1), b<"e">(24062, 8508422342399175306L ^ l1), 0
                                    );
                                    akproperty[e<"w">(12858, 4216489095504997954L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(22842, 785267504854511191L ^ l1), b<"e">(8179, 4370796100942555301L ^ l1), 0
                                    );
                                    akproperty[e<"w">(2232, 2982215256558015694L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(25991, 2534921262259540609L ^ l1), b<"e">(31368, 6983912891734199770L ^ l1), 0
                                    );
                                    akproperty[e<"w">(3858, 7448929069457347446L ^ l1)] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(31116, 7826854856175455980L ^ l1), b<"e">(18612, 8019025431936221163L ^ l1), 0
                                    );
                                    akproperty[e<"w">(9569, 8977021736587933979L ^ l1)] = new MutablePropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(30400, 5998332598976381383L ^ l1), b<"e">(3474, 4509751018914740961L ^ l1), 0
                                    );
                                    akproperty[e<"w">(22168, 6619772452666329849L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(30332, 1124069819018641785L ^ l1), b<"e">(14624, 1304533782509866607L ^ l1), 0
                                    );
                                    akproperty[e<"w">(24739, 844726849041923287L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(1046, 2035465523968242552L ^ l1), b<"e">(3983, 8121134628975605961L ^ l1), 0
                                    );
                                    akproperty[e<"w">(18529, 8573088802692420618L ^ l1)] = new PropertyReference1Impl(
                                       AbstractBlockAuraBase.class, b<"e">(2562, 1796047882781490435L ^ l1), b<"e">(18784, 8745853868772408874L ^ l1), 0
                                    );
                                    G = akproperty;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "#r(\u00cc\u00bd\u0015\u00dd:y\u00e2\u0004;a\u00c0\u009a\u001d";
                                 k = "#r(\u00cc\u00bd\u0015\u00dd:y\u00e2\u0004;a\u00c0\u009a\u001d".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u000f\u0096\u0012\u0012\u00cc\u009cI\u0088\u00e1*\u000f\u0086F\u00b8\u00de\u00a2 \u00c1\u0094\u00c5\u00af\u0091\u00d7\u00d1y\u00d2\u008d\u00f8\u0006\u00e1\u009dH\n\u0004\u00c1\u00ff\"\u001a\u00c6\u000b\u0091\u00d5\u00e2\u00a1\u00ce@\u001bc\u00b0";
                  k1 = "\u000f\u0096\u0012\u0012\u00cc\u009cI\u0088\u00e1*\u000f\u0086F\u00b8\u00de\u00a2 \u00c1\u0094\u00c5\u00af\u0091\u00d7\u00d1y\u00d2\u008d\u00f8\u0006\u00e1\u009dH\n\u0004\u00c1\u00ff\"\u001a\u00c6\u000b\u0091\u00d5\u00e2\u00a1\u00ce@\u001bc\u00b0"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void w(boolean var0) {
      t = var0;
   }

   public static boolean y() {
      return t;
   }

   public static boolean f() {
      boolean flag = y();

      try {
         return !flag;
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw a(unsupportedoperationexception);
      }
   }

   private static UnsupportedOperationException a(UnsupportedOperationException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7394;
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
            throw new RuntimeException("su/catlean/_0", exception);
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
         throw new RuntimeException("su/catlean/_0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30658;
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
            throw new RuntimeException("su/catlean/_0", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         mb[ix] = k;
      }

      return mb[ix];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = e(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
