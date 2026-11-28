package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.HandModifyEvent;
import su.catlean.model.enums.k;
import su.catlean.module.Module;

public final class ViewModel extends Module {
   @NotNull
   public static final ViewModel O;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final GroupSetting S;
   @NotNull
   private static final FloatSetting h;
   @NotNull
   private static final FloatSetting c;
   @NotNull
   private static final FloatSetting C;
   @NotNull
   private static final FloatSetting B;
   @NotNull
   private static final FloatSetting H;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final FloatSetting G;
   @NotNull
   private static final GroupSetting g;
   @NotNull
   private static final FloatSetting V;
   @NotNull
   private static final FloatSetting Y;
   @NotNull
   private static final FloatSetting X;
   @NotNull
   private static final FloatSetting L;
   @NotNull
   private static final FloatSetting j;
   @NotNull
   private static final FloatSetting W;
   @NotNull
   private static final FloatSetting e;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final FloatSetting a;
   @NotNull
   private static final GroupSetting U;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final FloatSetting Q;
   @NotNull
   private static final FloatSetting d;
   private static float P;
   private static float F;
   private static float D;
   private static float y;
   private static float u;
   private static float T;
   private static final long o = xf.a(-4776194609175679770L, 8622137959128051149L, MethodHandles.lookup().lookupClass()).a(21095207938250L);
   private static final String[] q;
   private static final String[] v;
   private static final Map M = new HashMap(13);
   private static final long[] Z;
   private static final Integer[] ab;
   private static final Map fb;

   private ViewModel(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 29095491805095L;
      super(b<"j">(18390, 8464268081127961251L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final boolean U(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ o;
      long jx = ix ^ 58088664316797L;
      return (Boolean)J.p(this, jx, I[0]);
   }

   private final void h(boolean var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 25247086608836L;
      J.E(this, ix, I[0], var1);
   }

   private final Condition c(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ o;
      long jx = ix ^ 109622164499391L;
      return (nl)S.p(this, jx, I[1]);
   }

   private final void S(Condition var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 62123104559766L;
      S.E(this, ix, I[1], var1);
   }

   private final float G(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 10956814837760L;
      return ((Number)h.p(this, ix, I[2])).floatValue();
   }

   private final void D(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 56938516284309L;
      h.E(this, ix, I[2], var1);
   }

   private final float Nt(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 113739809751291L;
      return ((Number)c.p(this, ix, I[3])).floatValue();
   }

   private final void g(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 3282034026321L;
      c.E(this, ix, I[3], var1);
   }

   private final float I(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 83037962975702L;
      return ((Number)C.p(this, ix, I[4])).floatValue();
   }

   private final void U(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 126511468915606L;
      C.E(this, ix, I[4], var1);
   }

   public final float v(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 31518941405297L;
      return ((Number)B.p(this, ix, I[5])).floatValue();
   }

   public final void Z(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 13626776544974L;
      String[] astring = xm.a<"m">(3704612689183737825L, var2);

      try {
         B.E(this, ix, I[5], var1);
         if (xm.a<"m">(3705649575928956278L, var2) == 0) {
            xm.a<"m">(new String[2], 3732501929827941567L, var2);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3711387340762384589L, var2);
      }
   }

   private final float q(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 114267072127402L;
      return ((Number)H.p(this, ix, I[c<"r">(1910, 4774610957748379064L ^ var1)])).floatValue();
   }

   private final void Q(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 92239323500660L;
      H.E(this, ix, I[c<"r">(1910, 4774649475416369642L ^ var1)], var3);
   }

   private final float T(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 135625867669826L;
      return ((Number)R.p(this, ix, I[c<"r">(19320, 2087935096370659691L ^ var1)])).floatValue();
   }

   private final void q(int var1, short var2, short var3, float var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ o;
      long jx = ix ^ 130870810900023L;
      R.E(this, jx, I[c<"r">(19320, 2087920385196721042L ^ ix)], var4);
   }

   private final float k(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 35057887662470L;
      return ((Number)w.p(this, ix, I[c<"r">(26832, 9073917100800721459L ^ var1)])).floatValue();
   }

   private final void u(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 19000235515452L;
      w.E(this, ix, I[c<"r">(26832, 9073935291898595333L ^ var1)], var3);
   }

   private final boolean L(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 20184976704759L;
      return (Boolean)n.p(this, ix, I[c<"r">(680, 3494992842683137282L ^ var1)]);
   }

   private final void X(long var1, boolean var3, char var4) {
      long ix = (var1 << 16 | (long)var4 << 48 >>> 48) ^ o;
      long jx = ix ^ 77291161312603L;
      n.E(this, jx, I[c<"r">(680, 3495057577536250146L ^ ix)], var3);
   }

   private final boolean n(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 71773734134227L;
      return (Boolean)s.p(this, ix, I[c<"r">(19563, 9019579485225047762L ^ var1)]);
   }

   private final void E(boolean var1, int var2, short var3, char var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ o;
      long jx = ix ^ 127895326291477L;
      s.E(this, jx, I[c<"r">(19563, 9019548865341818008L ^ ix)], var1);
   }

   private final boolean w(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 52687837860447L;
      return (Boolean)N.p(this, ix, I[c<"r">(28244, 6469908525928449872L ^ var1)]);
   }

   private final void a(long var1, boolean var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 131847922535342L;
      N.E(this, ix, I[c<"r">(1866, 5083776516350079531L ^ var1)], var3);
   }

   private final float A(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 11015056039697L;
      return ((Number)G.p(this, ix, I[c<"r">(22063, 4524637614130475624L ^ var1)])).floatValue();
   }

   private final void T(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 4388410096768L;
      G.E(this, ix, I[c<"r">(22063, 4524610361341940853L ^ var1)], var3);
   }

   private final Condition S(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ o;
      long jx = ix ^ 31855438889085L;
      return (nl)g.p(this, jx, I[c<"r">(25246, 1214957824442603965L ^ ix)]);
   }

   private final void K(Condition var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 38447117260206L;
      g.E(this, ix, I[c<"r">(25246, 1214927961090066914L ^ var2)], var1);
   }

   private final float NB(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 36699645453991L;
      return ((Number)V.p(this, ix, I[c<"r">(26441, 5353626789246712487L ^ var1)])).floatValue();
   }

   private final void y(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 85507214062372L;
      V.E(this, ix, I[c<"r">(16117, 6033488989531222813L ^ var1)], var3);
   }

   private final float x(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 90250007918924L;
      return ((Number)Y.p(this, ix, I[c<"r">(29093, 6156349358873654151L ^ var1)])).floatValue();
   }

   private final void H(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 65443643763724L;
      Y.E(this, ix, I[c<"r">(29093, 6156358836006675275L ^ var2)], var1);
   }

   private final float N(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 77247997324543L;
      return ((Number)X.p(this, ix, I[c<"r">(26871, 4905310891315052361L ^ var1)])).floatValue();
   }

   private final void I(float var1, byte var2, long var3) {
      long ix = ((long)var2 << 56 | var3 << 8 >>> 8) ^ o;
      long jx = ix ^ 50755168504456L;
      X.E(this, jx, I[c<"r">(26871, 4905355802641783986L ^ ix)], var1);
   }

   private final float J(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ o;
      long jx = ix ^ 32552208941025L;
      return ((Number)L.p(this, jx, I[c<"r">(7084, 1803534578578546439L ^ ix)])).floatValue();
   }

   private final void W(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 60168455529808L;
      L.E(this, ix, I[c<"r">(7084, 1803492874536058938L ^ var2)], var1);
   }

   private final float C(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 33609095021888L;
      return ((Number)j.p(this, ix, I[c<"r">(13651, 8647591793760750449L ^ var1)])).floatValue();
   }

   private final void a(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 89537389798373L;
      j.E(this, ix, I[c<"r">(13651, 8647531570164213848L ^ var2)], var1);
   }

   private final float N5(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 89323674218223L;
      return ((Number)W.p(this, ix, I[c<"r">(26389, 2748854203997762231L ^ var1)])).floatValue();
   }

   private final void G(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 51300951203338L;
      W.E(this, ix, I[c<"r">(26389, 2748755913858992094L ^ var1)], var3);
   }

   private final float NT(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ o;
      long jx = ix ^ 85581213399358L;
      return ((Number)e.p(this, jx, I[c<"r">(8269, 2201034747315266103L ^ ix)])).floatValue();
   }

   private final void F(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 136393365659187L;
      e.E(this, ix, I[c<"r">(9827, 3494460872564508300L ^ var1)], var3);
   }

   private final boolean b(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ o;
      long jx = ix ^ 95023725004343L;
      return (Boolean)t.p(this, jx, I[c<"r">(6611, 6729707888729269431L ^ ix)]);
   }

   private final void g(long var1, boolean var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 90402956615493L;
      t.E(this, ix, I[c<"r">(6611, 6729693750451222601L ^ var1)], var3);
   }

   private final boolean V(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ o;
      long jx = ix ^ 48858585546498L;
      return (Boolean)p.p(this, jx, I[c<"r">(29574, 744953384160475109L ^ ix)]);
   }

   private final void o(boolean var1, short var2, int var3, short var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ o;
      long jx = ix ^ 31818357580145L;
      p.E(this, jx, I[c<"r">(29574, 744987882964380698L ^ ix)], var1);
   }

   private final boolean f(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 122270806481451L;
      return (Boolean)r.p(this, ix, I[c<"r">(26446, 850891618728478213L ^ var1)]);
   }

   private final void I(boolean var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 43774800118188L;
      r.E(this, ix, I[c<"r">(26446, 850794122194786318L ^ var2)], var1);
   }

   private final float R(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 70037290421305L;
      return ((Number)a.p(this, ix, I[c<"r">(28502, 5837897038778898441L ^ var1)])).floatValue();
   }

   private final void x(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 50042261274780L;
      a.E(this, ix, I[c<"r">(28502, 5837900335691813152L ^ var2)], var1);
   }

   private final Condition r(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ o;
      long jx = ix ^ 57959525034417L;
      return (nl)U.p(this, jx, I[c<"r">(304, 7194950449573778395L ^ ix)]);
   }

   private final void o(long var1, nl var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 59445421188289L;
      U.E(this, ix, I[c<"r">(304, 7194934464334928679L ^ var1)], var3);
   }

   private final float X(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 52616669430941L;
      return ((Number)i.p(this, ix, I[c<"r">(13777, 1735437614130055715L ^ var1)])).floatValue();
   }

   private final void E(long var1, float var3) {
      var1 = o ^ var1;
      long ix = var1 ^ 28443665575892L;
      i.E(this, ix, I[c<"r">(13777, 1735473984569615590L ^ var1)], var3);
   }

   private final float y(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 72132960955074L;
      return ((Number)Q.p(this, ix, I[c<"r">(16020, 167953733477855039L ^ var1)])).floatValue();
   }

   private final void i(float var1, long var2) {
      var2 = o ^ var2;
      long ix = var2 ^ 84625509802001L;
      Q.E(this, ix, I[c<"r">(16020, 167949689654796384L ^ var2)], var1);
   }

   private final float i(long var1) {
      var1 = o ^ var1;
      long ix = var1 ^ 20516485607082L;
      return ((Number)d.p(this, ix, I[c<"r">(13059, 7293766607926191869L ^ var1)])).floatValue();
   }

   private final void L(short var1, float var2, short var3, int var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ o;
      long jx = ix ^ 128637522853531L;
      d.E(this, jx, I[c<"r">(6245, 8719665062579050558L ^ ix)], var2);
   }

   private final float H(float param1, float param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   @Flow
   public final void W(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   @Flow
   private final void M(HandModifyEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   private final void K(long var1, PoseStack var3, float var4, InteractionHand var5, ItemStack var6) {
      var1 = o ^ var1;
      long ix = var1 ^ 117387734118247L;
      long jx = var1 ^ 63709001345807L;
      long k = var1 ^ 107406584887625L;
      long l = var1 ^ 4962571960632L;
      String[] astring1 = xm.a<"m">(-3557164619807688150L, var1);
      float f = lz.l(k).getUseItemRemainingTicks() - var4 + 1.0F;
      float f1 = f / var6.getUseDuration((LivingEntity)lz.l(k));
      float f2 = 0.0F;
      String[] astring = astring1;

      float f4;
      label35: {
         label34: {
            try {
               f3 = f1;
               f4 = 0.8F;
               if (astring != null) {
                  break label35;
               }

               if (!(f1 < 0.8F)) {
                  break label34;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -3581915191485139706L, var1);
            }

            f2 = Mth.abs((float)Math.cos(f / 4.0F * (float) Math.PI) * this.i(jx));
            var3.translate(0.0F, f2, 0.0F);
         }

         f3 = 1.0F;
         f4 = (float)Math.pow(f1, 27.0F);
      }

      f2 = f3 - f4;

      label25: {
         try {
            if (var5 == InteractionHand.MAIN_HAND) {
               b1 = 1;
               break label25;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3581915191485139706L, var1);
         }

         b1 = -1;
      }

      byte b0 = b1;
      var3.translate(f2 * 0.6F * b0 * this.X(l), f2 * -0.5F * this.y(ix), f2 * 0.0F);
      var3.mulPose((Quaternionfc)Axis.YP.rotationDegrees(b0 * f2 * 90.0F));
      var3.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f2 * 10.0F));
      var3.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(b0 * f2 * 30.0F));
   }

   public final void j(@NotNull PoseStack param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   public final void R(long param1, @NotNull PoseStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   public final void e(int param1, int param2, @NotNull PoseStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   public final void H(long param1, @NotNull PoseStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel.txt]
   }

   private static final boolean Q() {
      long ix = o ^ 87833706174152L;
      int jx = (int)((ix ^ 66632321514577L) >>> 32);
      int k = (int)((ix ^ 66632321514577L) << 32 >>> 32);
      String[] astring = xm.a<"m">(876876502855956643L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 919675553712715663L, ix);
      }

      return false;
   }

   private static final boolean H() {
      long ix = o ^ 105013426383649L;
      int jx = (int)((ix ^ 49453276348856L) >>> 32);
      int k = (int)((ix ^ 49453276348856L) << 32 >>> 32);
      String[] astring = xm.a<"m">(-1026157809793809078L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1068962336468186522L, ix);
      }

      return false;
   }

   private static final boolean a() {
      long ix = o ^ 43172338354263L;
      int jx = (int)((ix ^ 92615548986062L) >>> 32);
      int k = (int)((ix ^ 92615548986062L) << 32 >>> 32);
      String[] astring = xm.a<"m">(5959425767071999548L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5934671918498539792L, ix);
      }

      return false;
   }

   private static final boolean t() {
      long ix = o ^ 58870170268438L;
      int jx = (int)((ix ^ 78008091646351L) >>> 32);
      int k = (int)((ix ^ 78008091646351L) << 32 >>> 32);
      String[] astring = xm.a<"m">(3023376464416382333L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2962561941578781265L, ix);
      }

      return false;
   }

   private static final boolean h() {
      long ix = o ^ 38565001568399L;
      int jx = (int)((ix ^ 88422475205142L) >>> 32);
      int k = (int)((ix ^ 88422475205142L) << 32 >>> 32);
      String[] astring = xm.a<"m">(4209782056801963748L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4216553401121178056L, ix);
      }

      return false;
   }

   private static final boolean s() {
      long ix = o ^ 64298393055856L;
      int jx = (int)((ix ^ 80276325734633L) >>> 32);
      int k = (int)((ix ^ 80276325734633L) << 32 >>> 32);
      String[] astring = xm.a<"m">(-6299622114422547429L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6306396740101369033L, ix);
      }

      return false;
   }

   private static final boolean M() {
      long ix = o ^ 70486291030L;
      int jx = (int)((ix ^ 126890552514767L) >>> 32);
      int k = (int)((ix ^ 126890552514767L) << 32 >>> 32);
      String[] astring = xm.a<"m">(7544942774840843325L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7520193311365944081L, ix);
      }

      return false;
   }

   private static final boolean Nu() {
      long ix = o ^ 2032312324495L;
      int jx = (int)((ix ^ 126036960394006L) >>> 32);
      int k = (int)((ix ^ 126036960394006L) << 32 >>> 32);
      String[] astring = xm.a<"m">(823038002489442276L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 829812628102721736L, ix);
      }

      return false;
   }

   private static final boolean O() {
      long ix = o ^ 113319316352258L;
      int jx = (int)((ix ^ 22438496257947L) >>> 32);
      int k = (int)((ix ^ 22438496257947L) << 32 >>> 32);
      String[] astring = xm.a<"m">(-585078197136243863L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -645860855544820667L, ix);
      }

      return false;
   }

   private static final boolean Y() {
      long ix = o ^ 136330714884729L;
      int jx = (int)((ix ^ 9369954844896L) >>> 32);
      int k = (int)((ix ^ 9369954844896L) << 32 >>> 32);
      String[] astring = xm.a<"m">(3502250847366251538L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3490971496613284670L, ix);
      }

      return false;
   }

   private static final boolean d() {
      long ix = o ^ 48765508131829L;
      int jx = (int)((ix ^ 104601542701420L) >>> 32);
      int k = (int)((ix ^ 104601542701420L) << 32 >>> 32);
      String[] astring = xm.a<"m">(78295333595821470L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 143617879814257330L, ix);
      }

      return false;
   }

   private static final boolean m() {
      long ix = o ^ 129630908983299L;
      int jx = (int)((ix ^ 7277407470234L) >>> 32);
      int k = (int)((ix ^ 7277407470234L) << 32 >>> 32);
      String[] astring = xm.a<"m">(3666053847506126440L, ix);

      try {
         boolean flag = O.U(jx, k);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3605239320207362372L, ix);
      }

      return false;
   }

   static {
      long l1 = o ^ 32599954994384L;
      long j7 = l1 ^ 93801224397281L;
      int i2 = (int)((l1 ^ 93801224397281L) >>> 32);
      int j2 = (int)((l1 ^ 93801224397281L) << 32 >>> 48);
      int k2 = (int)(j7 << 48 >>> 48);
      j7 = l1 ^ 63469342822027L;
      int l2 = (int)((l1 ^ 63469342822027L) >>> 32);
      int i3 = (int)((l1 ^ 63469342822027L) << 32 >>> 40);
      int j3 = (int)(j7 << 56 >>> 56);
      j7 = l1 ^ 78005490689353L;
      int k3 = (int)((l1 ^ 78005490689353L) >>> 32);
      int l3 = (int)((l1 ^ 78005490689353L) << 32 >>> 48);
      int i4 = (int)(j7 << 48 >>> 48);
      long j4 = l1 ^ 98988077157350L;
      long k4 = l1 ^ 96221149563127L;
      long l4 = l1 ^ 100164887986591L;
      j7 = l1 ^ 121754763136133L;
      int i5 = (int)((l1 ^ 121754763136133L) >>> 48);
      int j5 = (int)((l1 ^ 121754763136133L) << 16 >>> 32);
      int k5 = (int)(j7 << 48 >>> 48);
      long l5 = l1 ^ 110244536597962L;
      long i6 = l1 ^ 27805749525671L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[84];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ViewModel/2.txt>";
      int k1 = 9350 /* encrypted table #0, raw/blobs/ViewModel/0.txt */;
      char c0 = 16;
      int j6 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j6, j6 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j6 += c0) >= k1) {
                     q = astring;
                     v = new String[84];
                     fb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[47];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ViewModel/3.txt>";
                     int k = 1525 /* encrypted table #1, raw/blobs/ViewModel/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k6 = jx++;
                        long l6 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l6;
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
                           long i7 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k6] = i7;
                                 if (b0 >= k) {
                                    Z = along;
                                    ab = new Integer[47];
                                    KProperty[] akproperty = new KProperty[c<"r">(4584, 2906313001006486712L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(31528, 1828378849445584343L ^ l1), b<"j">(18481, 62067783343124181L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(27631, 7095661232462728473L ^ l1), b<"j">(24013, 5230753977893042956L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(ViewModel.class, "x", b<"j">(17416, 5462661352817664683L ^ l1), 0);
                                    akproperty[3] = new MutablePropertyReference1Impl(ViewModel.class, "y", b<"j">(27310, 3919081556269272178L ^ l1), 0);
                                    akproperty[4] = new MutablePropertyReference1Impl(ViewModel.class, "z", b<"j">(14853, 620806974216625380L ^ l1), 0);
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(5357, 7205597346043621890L ^ l1), b<"j">(6964, 3445843687443201478L ^ l1), 0
                                    );
                                    akproperty[c<"r">(13514, 8179301292947992974L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(26889, 8049017968587509729L ^ l1), b<"j">(4981, 6106337440675689872L ^ l1), 0
                                    );
                                    akproperty[c<"r">(25845, 3319420035619299718L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(10216, 1665941072397484326L ^ l1), b<"j">(30437, 1542122510520651847L ^ l1), 0
                                    );
                                    akproperty[c<"r">(9705, 8984550946512887998L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(23017, 1015910850867969801L ^ l1), b<"j">(5043, 1769843260405019924L ^ l1), 0
                                    );
                                    akproperty[c<"r">(16792, 3642806702747747541L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(5041, 8186297126780007696L ^ l1), b<"j">(31496, 3313113343996698072L ^ l1), 0
                                    );
                                    akproperty[c<"r">(5515, 3717353037432115404L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(6699, 6258680655643442398L ^ l1), b<"j">(26598, 375756638674223419L ^ l1), 0
                                    );
                                    akproperty[c<"r">(1866, 5083786696067629585L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(2413, 6944268113566953345L ^ l1), b<"j">(20221, 3504946286008018956L ^ l1), 0
                                    );
                                    akproperty[c<"r">(27876, 1612370484243179962L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(4672, 511010445287879917L ^ l1), b<"j">(29955, 5600858945417417647L ^ l1), 0
                                    );
                                    akproperty[c<"r">(25273, 1734327188827023353L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(24092, 722958702658468049L ^ l1), b<"j">(12398, 2255003134278391485L ^ l1), 0
                                    );
                                    akproperty[c<"r">(26441, 5353564271801704984L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(17072, 8336748817935017081L ^ l1), b<"j">(10538, 6850975973455351796L ^ l1), 0
                                    );
                                    akproperty[c<"r">(7328, 8550994641981659645L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(7689, 5294266833297995938L ^ l1), b<"j">(8099, 6674294935498357081L ^ l1), 0
                                    );
                                    akproperty[c<"r">(11225, 1149877775312252566L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(20831, 4926317764152309743L ^ l1), b<"j">(20846, 4994483528578774972L ^ l1), 0
                                    );
                                    akproperty[c<"r">(29751, 4029029743910072685L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(9569, 7044413655470523329L ^ l1), b<"j">(30600, 3736595021225726290L ^ l1), 0
                                    );
                                    akproperty[c<"r">(2519, 6811889097910799532L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(15935, 6025872289386617056L ^ l1), b<"j">(25022, 5699211353399134077L ^ l1), 0
                                    );
                                    akproperty[c<"r">(6101, 3101792202453537418L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(27919, 2326544456252296169L ^ l1), b<"j">(14581, 4347559056756268566L ^ l1), 0
                                    );
                                    akproperty[c<"r">(8269, 2200994275291096337L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(31795, 7516514876728679118L ^ l1), b<"j">(22125, 1427772267480625351L ^ l1), 0
                                    );
                                    akproperty[c<"r">(32587, 7952257173939010072L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(5075, 4359917411855496505L ^ l1), b<"j">(20372, 5956891560411146604L ^ l1), 0
                                    );
                                    akproperty[c<"r">(24616, 3424290566639101310L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(23422, 5934101920763559356L ^ l1), b<"j">(14434, 737913508135984851L ^ l1), 0
                                    );
                                    akproperty[c<"r">(26793, 2045488838279081436L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(7413, 5450774807616617011L ^ l1), b<"j">(8494, 6458853815157344157L ^ l1), 0
                                    );
                                    akproperty[c<"r">(31664, 2826489671250722496L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(20064, 3465863739118495911L ^ l1), b<"j">(6741, 8920699834623556739L ^ l1), 0
                                    );
                                    akproperty[c<"r">(9279, 7396951525661237568L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(14583, 3765316330860961296L ^ l1), b<"j">(17103, 8656344192028156955L ^ l1), 0
                                    );
                                    akproperty[c<"r">(19515, 3927884967121652090L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(15967, 7153309843468900527L ^ l1), b<"j">(2033, 2672432937092309309L ^ l1), 0
                                    );
                                    akproperty[c<"r">(22494, 7597862385883058836L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(2251, 7158056825138179600L ^ l1), b<"j">(18981, 5210276384776989899L ^ l1), 0
                                    );
                                    akproperty[c<"r">(13059, 7293809093463995983L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel.class, b<"j">(4995, 501834908582409576L ^ l1), b<"j">(25021, 643306970196019039L ^ l1), 0
                                    );
                                    I = akproperty;
                                    O = new ViewModel(k4);
                                    J = SettingFactory.r(O, b<"j">(4529, 7279728719454304121L ^ l1), true, null, null, c<"r">(22063, 4524674995681235809L ^ l1), l4, null);
                                    S = SettingFactory.f(O, b<"j">(32268, 5108154696323143875L ^ l1), null, null, c<"r">(1910, 4774621230681244170L ^ l1), i6, null);
                                    h = SettingFactory.H(
                                       O,
                                       "x",
                                       0.0F,
                                       RangesKt.rangeTo(-3.0F, 3.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    c = SettingFactory.H(
                                       O,
                                       "y",
                                       0.0F,
                                       RangesKt.rangeTo(-3.0F, 3.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    C = SettingFactory.H(
                                       O,
                                       "z",
                                       0.0F,
                                       RangesKt.rangeTo(-3.0F, 3.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    B = SettingFactory.H(
                                       O,
                                       b<"j">(20986, 1605944390646380337L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 1.5F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    H = SettingFactory.H(
                                       O,
                                       b<"j">(28131, 7632060240594307914L ^ l1),
                                       0.0F,
                                       RangesKt.rangeTo(-180.0F, 180.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    R = SettingFactory.H(
                                       O,
                                       b<"j">(2992, 4209039606719180054L ^ l1),
                                       0.0F,
                                       RangesKt.rangeTo(-180.0F, 180.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    w = SettingFactory.H(
                                       O,
                                       b<"j">(20558, 3679043100300752573L ^ l1),
                                       0.0F,
                                       RangesKt.rangeTo(-180.0F, 180.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    n = SettingFactory.r(
                                       O,
                                       b<"j">(18388, 8268744060503597315L ^ l1),
                                       false,
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26832, 9074032387424497069L ^ l1),
                                       l4,
                                       null
                                    );
                                    s = SettingFactory.r(
                                       O,
                                       b<"j">(16629, 6384006506391512612L ^ l1),
                                       false,
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26832, 9074032387424497069L ^ l1),
                                       l4,
                                       null
                                    );
                                    N = SettingFactory.r(
                                       O,
                                       b<"j">(29896, 6538837071363871328L ^ l1),
                                       false,
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26832, 9074032387424497069L ^ l1),
                                       l4,
                                       null
                                    );
                                    G = SettingFactory.H(
                                       O,
                                       b<"j">(20432, 5286343122284980488L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(1.0F, 5.0F),
                                       O.c(l2, i3, (byte)j3),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    g = SettingFactory.f(O, b<"j">(24519, 7846365356343638370L ^ l1), null, ViewModel::Q, 2, i6, null);
                                    V = SettingFactory.X(O, b<"j">(28717, 4757164655391381240L ^ l1), l5, 0.0F, RangesKt.rangeTo(-3.0F, 3.0F), O.S(k3, (char)l3, i4), ViewModel::H);
                                    Y = SettingFactory.X(O, b<"j">(26879, 8863270021298130523L ^ l1), l5, 0.0F, RangesKt.rangeTo(-3.0F, 3.0F), O.S(k3, (char)l3, i4), ViewModel::a);
                                    X = SettingFactory.X(O, b<"j">(27064, 8153690071010545476L ^ l1), l5, 0.0F, RangesKt.rangeTo(-3.0F, 3.0F), O.S(k3, (char)l3, i4), ViewModel::t);
                                    L = SettingFactory.X(O, b<"j">(32703, 7988495753910098262L ^ l1), l5, 1.0F, RangesKt.rangeTo(0.1F, 1.5F), O.S(k3, (char)l3, i4), ViewModel::h);
                                    j = SettingFactory.X(
                                       O, b<"j">(32511, 7385426206984181819L ^ l1), l5, 0.0F, RangesKt.rangeTo(-180.0F, 180.0F), O.S(k3, (char)l3, i4), ViewModel::s
                                    );
                                    W = SettingFactory.X(
                                       O, b<"j">(4392, 7967682865810864098L ^ l1), l5, 0.0F, RangesKt.rangeTo(-180.0F, 180.0F), O.S(k3, (char)l3, i4), ViewModel::M
                                    );
                                    e = SettingFactory.X(
                                       O, b<"j">(18639, 1571389956753042996L ^ l1), l5, 0.0F, RangesKt.rangeTo(-180.0F, 180.0F), O.S(k3, (char)l3, i4), ViewModel::Nu
                                    );
                                    t = SettingFactory.i(O, b<"j">(1372, 7688352855439172514L ^ l1), false, O.S(k3, (char)l3, i4), i2, j2, ViewModel::O, (short)k2);
                                    p = SettingFactory.i(O, b<"j">(10873, 184773533035908281L ^ l1), false, O.S(k3, (char)l3, i4), i2, j2, ViewModel::Y, (short)k2);
                                    r = SettingFactory.i(O, b<"j">(15973, 9077951936067655840L ^ l1), false, O.S(k3, (char)l3, i4), i2, j2, ViewModel::d, (short)k2);
                                    a = SettingFactory.X(O, b<"j">(9776, 8940837864562606210L ^ l1), l5, 1.0F, RangesKt.rangeTo(1.0F, 5.0F), O.S(k3, (char)l3, i4), ViewModel::m);
                                    U = SettingFactory.f(O, b<"j">(924, 406739576087536965L ^ l1), null, null, c<"r">(1910, 4774621230681244170L ^ l1), i6, null);
                                    i = SettingFactory.H(
                                       O,
                                       b<"j">(21852, 3272794265346487208L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(-1.0F, 2.0F),
                                       O.r((short)i5, j5, (char)k5),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    Q = SettingFactory.H(
                                       O,
                                       b<"j">(26370, 6422300391479902703L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(-1.0F, 2.0F),
                                       O.r((short)i5, j5, (char)k5),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    d = SettingFactory.H(
                                       O,
                                       b<"j">(22327, 2962390189806498240L ^ l1),
                                       0.005F,
                                       RangesKt.rangeTo(0.0F, 0.2F),
                                       O.r((short)i5, j5, (char)k5),
                                       null,
                                       c<"r">(26871, 4905268823029067182L ^ l1),
                                       null,
                                       j4
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k6] = i7;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00b6\u00faR\u0087\u00e5\u00e8\u00a0\u0092\u00c3\u00da\u00c9B\u001b\u009a\u00aa\"";
                                 k = "\u00b6\u00faR\u0087\u00e5\u00e8\u00a0\u0092\u00c3\u00da\u00c9B\u001b\u009a\u00aa\"".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k6 = jx++;
                           l6 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j6);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j6 += c0) < k1) {
                     c0 = s1.charAt(j6);
                     continue label54;
                  }

                  s1 = "*Pq\u0094\u00f5y\u00ea\u0089U`S\u00a0&$J\u00e9\u00d4\u0006\u00a8_.\u00b1\u0080\u00eb\u001ay\u00c6Y4U?i\u001fm\u00d1\u0097\u00ad\u00a6\u00c1\u00a3(\u00f0\u0017\u00c2\u00da%\u00aeRL\u009bD\u00e9\u00f4\u0007q\u00829\u00e0\u00e6\u00f2],h\\(X\u00a6v\u00a6\u000f<\t\u00e2\u00bc\u00f8\u00b8r\u009f\u0013\u00177";
                  k1 = "*Pq\u0094\u00f5y\u00ea\u0089U`S\u00a0&$J\u00e9\u00d4\u0006\u00a8_.\u00b1\u0080\u00eb\u001ay\u00c6Y4U?i\u001fm\u00d1\u0097\u00ad\u00a6\u00c1\u00a3(\u00f0\u0017\u00c2\u00da%\u00aeRL\u009bD\u00e9\u00f4\u0007q\u00829\u00e0\u00e6\u00f2],h\\(X\u00a6v\u00a6\u000f<\t\u00e2\u00bc\u00f8\u00b8r\u009f\u0013\u00177"
                     .length();
                  c0 = '(';
                  j6 = -1;
            }

            s2 = s1.substring(++j6, j6 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18717;
      if (v[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])M.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               M.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e8", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = q[ix].getBytes("ISO-8859-1");
         v[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return v[ix];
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
         throw new RuntimeException("su/catlean/e8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27303;
      if (ab[ix] == null) {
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
         long jx = Z[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])fb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               fb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e8", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         ab[ix] = k;
      }

      return ab[ix];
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
         throw new RuntimeException("su/catlean/e8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
