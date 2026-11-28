package su.catlean.module.combat;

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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.mixin.accessors.LocalPlayerAccessor;
import su.catlean.module.Module;

public final class Criticals extends Module {
   @NotNull
   public static final Criticals t;
   static final KProperty[] I;
   @NotNull
   private static final EnumSetting g;
   @NotNull
   private static final EnumSetting O;
   @NotNull
   private static final GroupSetting D;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final FloatSetting L;
   @NotNull
   private static final GroupSetting s;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final FloatSetting J;
   @NotNull
   private static final GroupSetting r;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final FloatSetting B;
   @NotNull
   private static final GroupSetting Z;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final BoolSetting Q;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final FloatSetting p;
   @NotNull
   private static final GroupSetting V;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final FloatSetting i;
   private static Module[] d;
   private static final long a = xf.a(9073468249917679626L, 4795863116604252665L, MethodHandles.lookup().lookupClass()).a(7560326140050L);
   private static final String[] n;
   private static final String[] u;
   private static final Map v = new HashMap(13);
   private static final long[] w;
   private static final Integer[] y;
   private static final Map C;

   private Criticals(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 112492073558285L;
      super(b<"d">(24073, 8620077817121424856L ^ ix), SubCategories.s(), null, jx, 4, null);
   }

   @NotNull
   public final c5 O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 25015580196406L;
      return (c5)g.p(this, ix, I[0]);
   }

   private final h8 i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 42385698214976L;
      return (h8)O.p(this, ix, I[1]);
   }

   private final Condition vG(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 128036626817017L;
      return (nl)D.p(this, jx, I[2]);
   }

   private final boolean vX(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 92704872392450L;
      return (Boolean)P.p(this, ix, I[3]);
   }

   private final boolean vN(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 9647198512116L;
      return (Boolean)q.p(this, ix, I[4]);
   }

   private final boolean vd(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 29060587880497L;
      return (Boolean)Y.p(this, jx, I[5]);
   }

   private final float J(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 91767596422064L;
      return ((Number)L.p(this, jx, I[c<"z">(19920, 6909509035945097560L ^ ix)])).floatValue();
   }

   private final Condition vJ(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 59947806015886L;
      return (nl)s.p(this, jx, I[c<"z">(29399, 2226703475495244926L ^ ix)]);
   }

   private final boolean v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 37340943085032L;
      return (Boolean)S.p(this, ix, I[c<"z">(11251, 1895167730339143951L ^ var1)]);
   }

   private final boolean v6(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 91621802048866L;
      return (Boolean)e.p(this, ix, I[c<"z">(450, 3280937597007256454L ^ var1)]);
   }

   private final boolean d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 62473946966492L;
      return (Boolean)c.p(this, ix, I[c<"z">(9546, 7040472807903308704L ^ var1)]);
   }

   private final float a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 125626584402057L;
      return ((Number)J.p(this, ix, I[c<"z">(20373, 4808238755706527783L ^ var1)])).floatValue();
   }

   private final Condition H(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 131983176520598L;
      return (nl)r.p(this, jx, I[c<"z">(19654, 377788802441361487L ^ ix)]);
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 45642815974859L;
      return (Boolean)M.p(this, ix, I[c<"z">(29238, 7652407365203785930L ^ var1)]);
   }

   private final boolean I(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 41445500079699L;
      return (Boolean)N.p(this, jx, I[c<"z">(9679, 8535611872721685686L ^ ix)]);
   }

   private final boolean vD(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 62904492854534L;
      return (Boolean)X.p(this, jx, I[c<"z">(30708, 7500629107851025870L ^ ix)]);
   }

   private final float c(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 29550318534377L;
      return ((Number)B.p(this, jx, I[c<"z">(6129, 9074421953742016056L ^ ix)])).floatValue();
   }

   private final Condition ve(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 4159549441996L;
      return (nl)Z.p(this, ix, I[c<"z">(738, 7959778211596902975L ^ var1)]);
   }

   private final boolean s(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 77328955265769L;
      return (Boolean)T.p(this, jx, I[c<"z">(17470, 7191934732733428218L ^ ix)]);
   }

   private final boolean y(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 52482078365314L;
      return (Boolean)Q.p(this, jx, I[c<"z">(3093, 3898025020056468905L ^ ix)]);
   }

   private final boolean L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 6803182049768L;
      return (Boolean)h.p(this, ix, I[c<"z">(30576, 8335038893118884239L ^ var1)]);
   }

   private final float m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 9226083927462L;
      return ((Number)p.p(this, ix, I[c<"z">(22932, 8786713841868372744L ^ var1)])).floatValue();
   }

   private final Condition n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 7945599103580L;
      return (nl)V.p(this, ix, I[c<"z">(22340, 194830869492187700L ^ var1)]);
   }

   private final boolean R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 29608594932864L;
      return (Boolean)U.p(this, ix, I[c<"z">(31240, 8305937518491425184L ^ var1)]);
   }

   private final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 125111223035819L;
      return (Boolean)o.p(this, ix, I[c<"z">(20650, 466017306209964081L ^ var1)]);
   }

   private final boolean vv(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 136868027374353L;
      return (Boolean)j.p(this, jx, I[c<"z">(27644, 3520021770946598864L ^ ix)]);
   }

   private final float vW(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 135083145515900L;
      return ((Number)i.p(this, ix, I[c<"z">(15382, 9183742419149703236L ^ var1)])).floatValue();
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/Criticals.txt]
   @Flow
   private final void I(SendPacket var1) {
      long ix = a ^ 140707665172307L;
      long j1 = ix ^ 79717699393121L;
      int jx = (int)((ix ^ 79717699393121L) >>> 48);
      int k = (int)((ix ^ 79717699393121L) << 16 >>> 32);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = ix ^ 126622295112700L;
      boolean flag = xm.a<"m">(6680655971918756090L, ix);
      if (var1.getPacket() instanceof ServerboundAttackPacket) {
         Entity entity = this.g((short)jx, k, (ServerboundAttackPacket)var1.getPacket(), (short)l);

         label36: {
            label35: {
               Entity entity1;
               label34: {
                  try {
                     entity1 = entity;
                     if (flag) {
                        break label34;
                     }

                     if (entity == null) {
                        break label35;
                     }
                  } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception2) {
                     throw xm.a<"m">(nowhenbranchmatchedexception2, 6772004174749716076L, ix);
                  }

                  entity1 = entity;
               }

               try {
                  if (!(entity1 instanceof EndCrystal)) {
                     break label36;
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
                  throw xm.a<"m">(nowhenbranchmatchedexception1, 6772004174749716076L, ix);
               }
            }

            try {
               return;
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, 6772004174749716076L, ix);
            }
         }

         this.vB(i1);
      }
   }

   private final void vB(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Criticals.txt]
   }

   private final void vp(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Criticals.txt]
   }

   private final void vs(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Criticals.txt]
   }

   private final void h(double var1, boolean var3, boolean var4, long var5) {
      var5 = a ^ var5;
      long ix = var5 ^ 52138438547819L;
      long jx = var5 ^ 15827255999331L;
      long j1 = var5 ^ 12393079555319L;
      int k = (int)((var5 ^ 12393079555319L) >>> 32);
      int l = (int)((var5 ^ 12393079555319L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      boolean flag2 = xm.a<"m">(-3675139113212663629L, var5);
      LocalPlayer localplayer = lz.l(jx);
      boolean flag = flag2;
      boolean flag1 = false;

      label24: {
         label23: {
            try {
               if (flag) {
                  break label23;
               }

               if (var3) {
                  break label24;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, -3624341421857382875L, var5);
            }

            Packet packet = (Packet)(new Pos(localplayer.getX(), localplayer.getY() + var1, localplayer.getZ(), var4, localplayer.horizontalCollision));
            lh.r(k, packet, l, i1);
         }

         if (!flag) {
            return;
         }
      }

      double d0 = localplayer.getX();
      double d1 = localplayer.getY() + var1;
      double d2 = localplayer.getZ();
      LocalPlayer localplayer1 = lz.B(ix).player;
      Intrinsics.checkNotNull(localplayer1, b<"d">(12729, 3055926336390292886L ^ var5));
      float f = ((LocalPlayerAccessor)localplayer1).getLastYaw();
      LocalPlayer localplayer2 = lz.B(ix).player;
      Intrinsics.checkNotNull(localplayer2, b<"d">(2653, 4081720229500837491L ^ var5));
      Packet packet1 = (Packet)(new PosRot(d0, d1, d2, f, ((LocalPlayerAccessor)localplayer2).getLastPitch(), var4, localplayer.horizontalCollision));
      lh.r(k, packet1, l, i1);
   }

   static void M(Criticals var0, double var1, boolean var3, boolean var4, long var5, int var7, Object var8) {
      var5 = a ^ var5;
      long ix = var5 ^ 46141832058266L;
      byte b0 = xm.a<"m">(-7838495315463637132L, var5);

      int k;
      label47: {
         label46: {
            try {
               k = var7 & 2;
               if (b0 != 0) {
                  break label47;
               }

               if (k == 0) {
                  break label46;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, -7893514006154083870L, var5);
            }

            var3 = false;
         }

         k = var7 & 4;
      }

      label38: {
         label37: {
            try {
               if (b0 != 0) {
                  break label37;
               }

               if (k == 0) {
                  break label38;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, -7893514006154083870L, var5);
            }

            k = 0;
         }

         var4 = k;
      }

      var0.h(var1, var3, (boolean)var4, ix);
      k = b0;
      if (var5 > 0L) {
         if (b0 == 0) {
            return;
         }

         k = xm.a<"m">(-7833117550998182576L, var5);
      }

      int jx = k;
      xm.a<"m">(++jx, -7800380784003376469L, var5);
   }

   @Nullable
   public final Entity g(short param1, int param2, @NotNull ServerboundAttackPacket param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Criticals.txt]
   }

   private static final boolean v_() {
      long ix = a ^ 99768483024683L;
      long jx = ix ^ 12996387201273L;

      try {
         if (t.O(jx) == c5.NCP) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -8826254073764211180L, ix);
      }

      return false;
   }

   private static final boolean V() {
      long ix = a ^ 131351393180405L;
      long jx = ix ^ 41895205467431L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -8044285018200308790L, ix);
      }

      return false;
   }

   private static final boolean k() {
      long ix = a ^ 14296440104423L;
      long jx = ix ^ 101621003225653L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1202866736593437480L, ix);
      }

      return false;
   }

   private static final boolean vq() {
      long ix = a ^ 113522087318361L;
      long jx = ix ^ 59733168307339L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 6480931843892660838L, ix);
      }

      return false;
   }

   private static final boolean U() {
      long ix = a ^ 13751334621120L;
      long jx = ix ^ 103274210205714L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5001685620505401087L, ix);
      }

      return false;
   }

   private static final boolean v3() {
      long ix = a ^ 122026138927913L;
      long jx = ix ^ 69920748301563L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 684807627618064918L, ix);
      }

      return false;
   }

   private static final boolean C() {
      long ix = a ^ 15521618320479L;
      long jx = ix ^ 104939833308045L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -2957022112700250784L, ix);
      }

      return false;
   }

   private static final boolean vz() {
      long ix = a ^ 13649148318955L;
      long jx = ix ^ 102276816730937L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2180461824970722772L, ix);
      }

      return false;
   }

   private static final boolean G() {
      long ix = a ^ 56203444334086L;
      long jx = ix ^ 108238538457556L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6579845855915231431L, ix);
      }

      return false;
   }

   private static final boolean Q() {
      long ix = a ^ 129047652592365L;
      long jx = ix ^ 39800967693631L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -2286430796880219182L, ix);
      }

      return false;
   }

   private static final boolean b() {
      long ix = a ^ 102805972623443L;
      long jx = ix ^ 14210915225473L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6126338517502543508L, ix);
      }

      return false;
   }

   private static final boolean f() {
      long ix = a ^ 120055634996596L;
      long jx = ix ^ 66367924290214L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2872715072989770827L, ix);
      }

      return false;
   }

   private static final boolean w() {
      long ix = a ^ 21589702939432L;
      long jx = ix ^ 73454198226170L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 1837910314043968023L, ix);
      }

      return false;
   }

   private static final boolean Y() {
      long ix = a ^ 110954433830784L;
      long jx = ix ^ 58846595395666L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 6136689929969747647L, ix);
      }

      return false;
   }

   private static final boolean N() {
      long ix = a ^ 7308030667814L;
      long jx = ix ^ 96522232726516L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7390271432160146713L, ix);
      }

      return false;
   }

   private static final boolean q() {
      long ix = a ^ 87307455362599L;
      long jx = ix ^ 33032663439861L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -248035031311585512L, ix);
      }

      return false;
   }

   private static final boolean X() {
      long ix = a ^ 139724089538883L;
      long jx = ix ^ 51096442525329L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 3741080650610122876L, ix);
      }

      return false;
   }

   private static final boolean t() {
      long ix = a ^ 46471459332915L;
      long jx = ix ^ 135442450353377L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7609579582514952716L, ix);
      }

      return false;
   }

   private static final boolean A() {
      long ix = a ^ 135828205107304L;
      long jx = ix ^ 47159447459770L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 8269164835697549655L, ix);
      }

      return false;
   }

   private static final boolean vY() {
      long ix = a ^ 85121650450541L;
      long jx = ix ^ 30812905639871L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1529869853883500206L, ix);
      }

      return false;
   }

   private static final boolean S() {
      long ix = a ^ 52963430589967L;
      long jx = ix ^ 106959172798941L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7829140957319298864L, ix);
      }

      return false;
   }

   private static final boolean v5() {
      long ix = a ^ 130111841781432L;
      long jx = ix ^ 43133751208298L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5481430802385428359L, ix);
      }

      return false;
   }

   private static final boolean M() {
      long ix = a ^ 107360530720838L;
      long jx = ix ^ 53635815606164L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -2094204926429826695L, ix);
      }

      return false;
   }

   private static final boolean h() {
      long ix = a ^ 108750039711629L;
      long jx = ix ^ 56644353069151L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 8441118972596807346L, ix);
      }

      return false;
   }

   private static final boolean x() {
      long ix = a ^ 19104506719657L;
      long jx = ix ^ 70423515579003L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2810408292937577622L, ix);
      }

      return false;
   }

   private static final boolean v7() {
      long ix = a ^ 95930470870437L;
      long jx = ix ^ 6954899784311L;

      try {
         if (t.O(jx) == c5.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6409513783245491046L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 110968148356424L;
      long i8 = l1 ^ 120417483434248L;
      int i2 = (int)((l1 ^ 120417483434248L) >>> 32);
      int j2 = (int)((l1 ^ 120417483434248L) << 32 >>> 48);
      int k2 = (int)(i8 << 48 >>> 48);
      long l2 = l1 ^ 25770134222099L;
      long i3 = l1 ^ 35768627493728L;
      i8 = l1 ^ 91192872005573L;
      int j3 = (int)((l1 ^ 91192872005573L) >>> 32);
      int k3 = (int)((l1 ^ 91192872005573L) << 32 >>> 48);
      int l3 = (int)(i8 << 48 >>> 48);
      i8 = l1 ^ 23939603283234L;
      int i4 = (int)((l1 ^ 23939603283234L) >>> 32);
      int j4 = (int)((l1 ^ 23939603283234L) << 32 >>> 40);
      int k4 = (int)(i8 << 56 >>> 56);
      i8 = l1 ^ 100372487614266L;
      int l4 = (int)((l1 ^ 100372487614266L) >>> 32);
      int i5 = (int)((l1 ^ 100372487614266L) << 32 >>> 48);
      int j5 = (int)(i8 << 48 >>> 48);
      i8 = l1 ^ 95875104416597L;
      int k5 = (int)((l1 ^ 95875104416597L) >>> 32);
      int l5 = (int)((l1 ^ 95875104416597L) << 32 >>> 48);
      int i6 = (int)(i8 << 48 >>> 48);
      long j6 = l1 ^ 101770920129827L;
      long k6 = l1 ^ 40104437403376L;
      long l6 = l1 ^ 36838641857614L;
      xm.a<"m">(null, 7362342595437455564L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[85];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/Criticals/2.txt>";
      int k1 = 10413 /* encrypted table #0, raw/blobs/Criticals/0.txt */;
      char c0 = 16;
      int i7 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i7, i7 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i7 += c0) >= k1) {
                     n = astring;
                     u = new String[85];
                     C = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[43];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/Criticals/3.txt>";
                     int k = 1347 /* encrypted table #1, raw/blobs/Criticals/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int j7 = jx++;
                        long k7 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = k7;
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
                           long l7 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[j7] = l7;
                                 if (b0 >= k) {
                                    w = along;
                                    y = new Integer[43];
                                    KProperty[] akproperty = new KProperty[c<"z">(15958, 6546595769633566642L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(29062, 9189682577827368893L ^ l1), b<"d">(14728, 2555516148042188761L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(12245, 1609749259699114393L ^ l1), b<"d">(25322, 7781514665288965309L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(16644, 6127260435044155176L ^ l1), b<"d">(32325, 1171892610739241074L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(13664, 1831463636825688866L ^ l1), b<"d">(13490, 67291808561580792L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(16749, 7435830159065661209L ^ l1), b<"d">(3741, 3126186966569775272L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(2295, 9084240338612221604L ^ l1), b<"d">(8376, 8730138469171912401L ^ l1), 0
                                    );
                                    akproperty[c<"z">(28943, 2615309467905630423L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(5553, 5762916839218506731L ^ l1), b<"d">(8811, 1985867720478874645L ^ l1), 0
                                    );
                                    akproperty[c<"z">(11692, 393110916652825664L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(19794, 8165272126488392459L ^ l1), b<"d">(2669, 4231361636445156447L ^ l1), 0
                                    );
                                    akproperty[c<"z">(6679, 3248174450633984963L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(11448, 2573442311044485866L ^ l1), b<"d">(16609, 8253376533971549841L ^ l1), 0
                                    );
                                    akproperty[c<"z">(12116, 5746105169734401668L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(32069, 6925960049668916008L ^ l1), b<"d">(23063, 2750760737078682749L ^ l1), 0
                                    );
                                    akproperty[c<"z">(13336, 4024390848985327067L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(18924, 4975595155841759151L ^ l1), b<"d">(18239, 2058294315158616432L ^ l1), 0
                                    );
                                    akproperty[c<"z">(13151, 416720102267314877L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(275, 4214412572590931829L ^ l1), b<"d">(3869, 2024133040727224630L ^ l1), 0
                                    );
                                    akproperty[c<"z">(19408, 8560804655438699032L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(30092, 933324050924178378L ^ l1), b<"d">(20446, 962187297005777378L ^ l1), 0
                                    );
                                    akproperty[c<"z">(2252, 4737837543875991838L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(6709, 8119793168545670215L ^ l1), b<"d">(22846, 1096350734467311433L ^ l1), 0
                                    );
                                    akproperty[c<"z">(32064, 4568664892010638464L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(5578, 7902479693226503060L ^ l1), b<"d">(6814, 2268715695107663073L ^ l1), 0
                                    );
                                    akproperty[c<"z">(8647, 6745318855868051461L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(30365, 1825351417127143659L ^ l1), b<"d">(5505, 7756490122294717410L ^ l1), 0
                                    );
                                    akproperty[c<"z">(31062, 8520352663262341260L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(24097, 5390616880442515545L ^ l1), b<"d">(13315, 8857411361887767138L ^ l1), 0
                                    );
                                    akproperty[c<"z">(13443, 4842459138128143687L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(5851, 8816341124261865699L ^ l1), b<"d">(22370, 1117596688377850153L ^ l1), 0
                                    );
                                    akproperty[c<"z">(31931, 825220608642231644L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(30691, 3310018903233005978L ^ l1), b<"d">(26161, 5297638576429602924L ^ l1), 0
                                    );
                                    akproperty[c<"z">(9709, 1359006876257776680L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(3308, 2491445306715075292L ^ l1), b<"d">(21328, 6682724229651967255L ^ l1), 0
                                    );
                                    akproperty[c<"z">(18071, 3875596414100969334L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(8631, 8846699265142644637L ^ l1), b<"d">(3025, 7492678216187245973L ^ l1), 0
                                    );
                                    akproperty[c<"z">(31284, 8870878945056304087L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(10437, 2438668361120470701L ^ l1), b<"d">(25078, 7495083071734357957L ^ l1), 0
                                    );
                                    akproperty[c<"z">(8858, 8216665634827826039L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(1094, 6058921461746825770L ^ l1), b<"d">(9775, 485994066761406539L ^ l1), 0
                                    );
                                    akproperty[c<"z">(15293, 8418941889185442414L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(17259, 1693024079050063170L ^ l1), b<"d">(3740, 7348181777314640045L ^ l1), 0
                                    );
                                    akproperty[c<"z">(27437, 1353832686112815843L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(10118, 7226863892764613038L ^ l1), b<"d">(7277, 1681342563452478036L ^ l1), 0
                                    );
                                    akproperty[c<"z">(28146, 752954810416675879L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(6551, 4944488499201042418L ^ l1), b<"d">(7149, 3780462166079825363L ^ l1), 0
                                    );
                                    akproperty[c<"z">(24095, 4887788517340450753L ^ l1)] = new PropertyReference1Impl(
                                       Criticals.class, b<"d">(31189, 9107605797585979361L ^ l1), b<"d">(26814, 6258807755000583902L ^ l1), 0
                                    );
                                    I = akproperty;
                                    t = new Criticals(j3, (char)k3, (short)l3);
                                    g = SettingFactory.P(t, b<"d">(26176, 8524795583432824846L ^ l1), c5.NCP, l2, null, null, c<"z">(19654, 377744007191600424L ^ l1), null);
                                    O = SettingFactory.P(t, b<"d">(24756, 6192102022411787990L ^ l1), h8.NEW, l2, null, Criticals::v_, 4, null);
                                    D = SettingFactory.f(t, b<"d">(29140, 7542449284186214283L ^ l1), null, Criticals::V, 2, l6, null);
                                    P = SettingFactory.i(t, b<"d">(18094, 7115361144718342345L ^ l1), true, t.vG(k5, (short)l5, i6), i2, j2, Criticals::k, (short)k2);
                                    q = SettingFactory.i(t, b<"d">(7382, 7874906194239873699L ^ l1), true, t.vG(k5, (short)l5, i6), i2, j2, Criticals::vq, (short)k2);
                                    Y = SettingFactory.i(t, b<"d">(6095, 1862855846058551732L ^ l1), true, t.vG(k5, (short)l5, i6), i2, j2, Criticals::U, (short)k2);
                                    L = SettingFactory.X(
                                       t, b<"d">(31717, 3329492714539517402L ^ l1), j6, 0.0F, RangesKt.rangeTo(0.0F, 1.5F), t.vG(k5, (short)l5, i6), Criticals::v3
                                    );
                                    s = SettingFactory.f(t, b<"d">(3008, 326020542991725980L ^ l1), null, Criticals::C, 2, l6, null);
                                    S = SettingFactory.i(t, b<"d">(26793, 7231775179927656154L ^ l1), true, t.vJ(i4, j4, (byte)k4), i2, j2, Criticals::vz, (short)k2);
                                    e = SettingFactory.i(t, b<"d">(17347, 8152475100763504050L ^ l1), false, t.vJ(i4, j4, (byte)k4), i2, j2, Criticals::G, (short)k2);
                                    c = SettingFactory.i(t, b<"d">(932, 147774529521417694L ^ l1), true, t.vJ(i4, j4, (byte)k4), i2, j2, Criticals::Q, (short)k2);
                                    J = SettingFactory.X(
                                       t, b<"d">(9854, 463606218175240234L ^ l1), j6, 0.0625F, RangesKt.rangeTo(0.0F, 1.5F), t.vJ(i4, j4, (byte)k4), Criticals::b
                                    );
                                    r = SettingFactory.f(t, b<"d">(9257, 7869791545054059113L ^ l1), null, Criticals::f, 2, l6, null);
                                    M = SettingFactory.i(t, b<"d">(32032, 1607270372645274397L ^ l1), true, t.H(l4, (short)i5, (short)j5), i2, j2, Criticals::w, (short)k2);
                                    N = SettingFactory.i(t, b<"d">(23703, 8375275988949476058L ^ l1), false, t.H(l4, (short)i5, (short)j5), i2, j2, Criticals::Y, (short)k2);
                                    X = SettingFactory.i(t, b<"d">(29249, 8654247461564156948L ^ l1), true, t.H(l4, (short)i5, (short)j5), i2, j2, Criticals::N, (short)k2);
                                    B = SettingFactory.X(
                                       t,
                                       b<"d">(14752, 8683137967518042104L ^ l1),
                                       j6,
                                       0.04535F,
                                       RangesKt.rangeTo(0.0F, 1.5F),
                                       t.H(l4, (short)i5, (short)j5),
                                       Criticals::q
                                    );
                                    Z = SettingFactory.f(t, b<"d">(7794, 2745648376814231593L ^ l1), null, Criticals::X, 2, l6, null);
                                    T = SettingFactory.i(t, b<"d">(23677, 5637621151448670738L ^ l1), false, t.ve(i3), i2, j2, Criticals::t, (short)k2);
                                    Q = SettingFactory.i(t, b<"d">(25518, 2665000650946321899L ^ l1), false, t.ve(i3), i2, j2, Criticals::A, (short)k2);
                                    h = SettingFactory.i(t, b<"d">(30114, 2294450718180215796L ^ l1), false, t.ve(i3), i2, j2, Criticals::vY, (short)k2);
                                    p = SettingFactory.X(t, b<"d">(15799, 505293017334858742L ^ l1), j6, 0.0F, RangesKt.rangeTo(0.0F, 1.5F), t.ve(i3), Criticals::S);
                                    V = SettingFactory.f(t, b<"d">(30471, 3204749218379991401L ^ l1), null, Criticals::v5, 2, l6, null);
                                    U = SettingFactory.i(t, b<"d">(2153, 4768033856600798722L ^ l1), false, t.n(k6), i2, j2, Criticals::M, (short)k2);
                                    o = SettingFactory.i(t, b<"d">(17295, 637305569432550879L ^ l1), false, t.n(k6), i2, j2, Criticals::h, (short)k2);
                                    j = SettingFactory.i(t, b<"d">(21004, 6281074692087229494L ^ l1), false, t.n(k6), i2, j2, Criticals::x, (short)k2);
                                    i = SettingFactory.X(t, b<"d">(14819, 1112463674028476373L ^ l1), j6, 0.0F, RangesKt.rangeTo(0.0F, 1.5F), t.n(k6), Criticals::v7);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j7] = l7;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u0095Jn[\u00f4.Z\u00f3\u00c76\u000e\u00f9\u00b9#\u008a\u00b9";
                                 k = "\u0095Jn[\u00f4.Z\u00f3\u00c76\u000e\u00f9\u00b9#\u008a\u00b9".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j7 = jx++;
                           k7 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i7);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i7 += c0) < k1) {
                     c0 = s1.charAt(i7);
                     continue label54;
                  }

                  s1 = "\u00d0\u00e1\u00c62a\u00e1)3\u001e\u00f9i\nr\u00a6\u00c7\u00dd\u00e8\u0090[U\u00adA\u00bbK\u0010R\u009f\u00f5\u00c30J\u00171\u0002\u00b9z\u00c2\u00db\u0005\u0011$";
                  k1 = "\u00d0\u00e1\u00c62a\u00e1)3\u001e\u00f9i\nr\u00a6\u00c7\u00dd\u00e8\u0090[U\u00adA\u00bbK\u0010R\u009f\u00f5\u00c30J\u00171\u0002\u00b9z\u00c2\u00db\u0005\u0011$"
                     .length();
                  c0 = 24;
                  i7 = -1;
            }

            s2 = s1.substring(++i7, i7 + c0);
            b1 = 0;
         }
      }
   }

   public static void B(Module[] var0) {
      d = var0;
   }

   public static Module[] vE() {
      return d;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6509;
      if (u[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])v.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j1", exception);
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
         u[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return u[ix];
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
         throw new RuntimeException("su/catlean/j1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14033;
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
         Object[] aobject = (Object[])C.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               C.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j1", exception);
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
         throw new RuntimeException("su/catlean/j1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
