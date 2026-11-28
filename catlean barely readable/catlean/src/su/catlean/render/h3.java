package su.catlean.render;

import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.Camera;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4d;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.FrustrumEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.game.fp;
import su.catlean.game.gb;
import su.catlean.game.l3;
import su.catlean.net.su;

public final class h3 {
   @NotNull
   public static final h3 M;
   @NotNull
   private static Matrix4f P;
   @NotNull
   private static Frustum C;
   private static float I;
   private static float p;
   private static float Q;
   private static Module[] S;
   private static final long a = xf.a(856485387398703321L, 4054439991638272846L, MethodHandles.lookup().lookupClass()).a(59849909464242L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private h3() {
   }

   @NotNull
   public final Matrix4f E() {
      return P;
   }

   public final void k(long var1, @NotNull Matrix4f var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(14031, 1847021254266877121L ^ var1));
      P = var3;
   }

   @NotNull
   public final Frustum Z() {
      return C;
   }

   public final void s(long var1, @NotNull Frustum var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(29137, 2788751554900663835L ^ var1));
      C = var3;
   }

   public final float J() {
      return I;
   }

   public final void o(float var1) {
      I = var1;
   }

   public final float O() {
      return p;
   }

   public final void H(float var1) {
      p = var1;
   }

   public final float u() {
      return Q;
   }

   public final void f(float var1) {
      Q = var1;
   }

   @Flow
   private final void R(FrustrumEvent var1) {
      C = var1.getFrustrum();
   }

   @Flow(
      priority = 20
   )
   private final void B(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h3.txt]
   }

   public final void b(
      int var1, @NotNull String var2, @NotNull Vec3 var3, @NotNull Color var4, float var5, char var6, float var7, boolean var8, @NotNull k4 var9, int var10
   ) {
      long i = ((long)var1 << 32 | (long)var6 << 48 >>> 32 | (long)var10 << 48 >>> 48) ^ a;
      long j = i ^ 27716107467270L;
      long k = i ^ 102638061501014L;
      long l = i ^ 8886378018048L;
      long i1 = i ^ 123111151717961L;
      long j1 = i ^ 13110513958598L;
      long k1 = i ^ 71409746828898L;
      Intrinsics.checkNotNullParameter(var2, a<"h">(15885, 4529589375998225220L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"h">(20182, 6643767745703910276L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"h">(13432, 4518639492036976953L ^ i));
      Intrinsics.checkNotNullParameter(var9, a<"h">(10465, 8399219058574556567L ^ i));
      Vector4d vector4d = sf.q.b(var3, j1);
      if (vector4d != null) {
         Matrix3x2fStack matrix3x2fstack = new Matrix3x2fStack(b<"u">(28799, 7330570852500130120L ^ i));

         try {
            matrix3x2fstack.translate((float)vector4d.x, (float)vector4d.y);
            TabList e2 = e2.p;
            Entity entity = lz.B(j).getCameraEntity();
            Intrinsics.checkNotNull(entity);
            matrix3x2fstack.scale(1.0F - RangesKt.coerceIn((float)e2.h(entity, k1).distanceTo(var3), RangesKt.rangeTo(1.0F, 10.0F)).floatValue() / 10.0F);
            if (var1 >= 0 && var8) {
               float fx = var5 + 1.0F;
               float f1 = var7 + 1.0F;
               sf sf = sf.q;
               Color color = Color.BLACK;
               Intrinsics.checkNotNullExpressionValue(Color.BLACK, a<"h">(28922, 8983057359247517112L ^ i));
               var9.g(matrix3x2fstack, var2, i1, fx, f1, sf.x(l, color, sf.q.g(k, var4)));
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8029310460111829718L, i);
         }

         var9.g(matrix3x2fstack, var2, i1, var5, var7, var4);
      }
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/h3.txt]
   public static void G(
      h3 var0, long var1, String var3, Vec3 var4, Color var5, float var6, float var7, boolean var8, char var9, k4 var10, int var11, Object var12
   ) {
      long i = (var1 << 16 | (long)var9 << 48 >>> 48) ^ a;
      long k1 = i ^ 74498314542657L;
      int j = (int)((i ^ 74498314542657L) >>> 32);
      int k = (int)((i ^ 74498314542657L) << 32 >>> 48);
      int l = (int)(k1 << 48 >>> 48);
      long i1 = i ^ 7417062799905L;
      boolean flag = xm.a<"m">(-7196349268400932471L, i);

      int j1;
      label65: {
         label64: {
            try {
               j1 = var11 & b<"u">(9800, 6674559759790500936L ^ i);
               if (flag) {
                  break label65;
               }

               if (j1 == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -7180774902394861085L, i);
            }

            var6 = 0.0F;
         }

         j1 = var11 & b<"u">(22305, 3574152465523973422L ^ i);
      }

      label56: {
         label55: {
            label54: {
               try {
                  flag1 = flag;
                  if (var9 < 0) {
                     break label56;
                  }

                  if (flag) {
                     break label55;
                  }

                  if (j1 == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, -7180774902394861085L, i);
               }

               var7 = 0.0F;
            }

            j1 = var11 & b<"u">(14379, 1674666748034052646L ^ i);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -7180774902394861085L, i);
         }
      }

      label43: {
         label42: {
            try {
               if (flag1) {
                  break label43;
               }

               if (j1 == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -7180774902394861085L, i);
            }

            var8 = false;
         }

         j1 = var11 & b<"u">(10423, 1497123878655550128L ^ i);
      }

      if (j1 != 0) {
         var10 = s6.u(i1);
      }

      var0.b(j, var3, var4, var5, var6, (char)k, var7, var8, var10, l);
   }

   public final float I(byte var1, long var2) {
      long i = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      long j = i ^ 41871475518534L;
      return lz.B(j).getDeltaTracker().getGameTimeDeltaPartialTick(true);
   }

   public final boolean C(long var1, @NotNull AABB var3, @NotNull Color var4, @NotNull Color var5) {
      var1 = a ^ var1;
      long i = var1 ^ 113295265125426L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(31975, 2284821891699861376L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(4606, 3374435931493665438L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"h">(18827, 5274414194666099437L ^ var1));
      return fz.w.U().add(new gb(i, var3, var4, var5));
   }

   public static boolean S(h3 var0, AABB var1, long var2, Color var4, Color var5, int var6, Object var7) {
      var2 = a ^ var2;
      long i = var2 ^ 126157877577822L;
      boolean flag = xm.a<"m">(-4294685594555547183L, var2);

      try {
         int j = var6 & 4;
         if (!flag) {
            return (boolean)j;
         }

         if (j == 0) {
            return var0.C(i, var1, var4, var5);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4296804175329979931L, var2);
      }

      return var0.C(i, var1, var4, var4);
   }

   public final boolean I(char var1, @NotNull AABB var2, @NotNull Color var3, char var4, @NotNull Color var5, int var6) {
      long i = ((long)var1 << 48 | (long)var4 << 48 >>> 16 | (long)var6 << 32 >>> 32) ^ a;
      long j = i ^ 87510442804942L;
      Intrinsics.checkNotNullParameter(var2, a<"h">(6606, 9017855213120049256L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"h">(4606, 3374408901103278178L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"h">(23793, 847787843633616196L ^ i));
      return fz.w.o().add(new gb(j, var2, var3, var5));
   }

   public static boolean f(h3 var0, AABB var1, long var2, Color var4, Color var5, int var6, Object var7) {
      var2 = a ^ var2;
      long i1 = var2 ^ 41101630869151L;
      int i = (int)((var2 ^ 41101630869151L) >>> 48);
      int j = (int)((var2 ^ 41101630869151L) << 16 >>> 48);
      int k = (int)(i1 << 32 >>> 32);
      boolean flag = xm.a<"m">(1160377486435906994L, var2);

      try {
         int l = var6 & 4;
         if (flag) {
            return (boolean)l;
         }

         if (l == 0) {
            return var0.I((char)i, var1, var4, (char)j, var5, k);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1181016360603895256L, var2);
      }

      return var0.I((char)i, var1, var4, (char)j, var4, k);
   }

   public final boolean b(long var1, @NotNull AABB var3, @NotNull Color var4, @NotNull Color var5) {
      var1 = a ^ var1;
      long i = var1 ^ 25893801550441L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(6606, 9017758493710529743L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(4606, 3374347445522742469L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"h">(23793, 847708718557655523L ^ var1));
      return fz.w.E().add(new gb(i, var3, var4, var5));
   }

   public static boolean w(long var0, h3 var2, AABB var3, Color var4, Color var5, int var6, Object var7) {
      var0 = a ^ var0;
      long i = var0 ^ 76906587337859L;
      boolean flag = xm.a<"m">(5665886382314826505L, var0);

      try {
         int j = var6 & 4;
         if (flag) {
            return (boolean)j;
         }

         if (j == 0) {
            return var2.b(i, var3, var4, var5);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5681546665844939619L, var0);
      }

      return var2.b(i, var3, var4, var4);
   }

   public final boolean O(@NotNull AABB var1, @NotNull Direction var2, @NotNull Color var3, long var4) {
      var4 = a ^ var4;
      long l = var4 ^ 98563721482658L;
      int i = (int)((var4 ^ 98563721482658L) >>> 32);
      int j = (int)((var4 ^ 98563721482658L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"h">(6606, 9017849989032392083L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"h">(25877, 4247690531781724499L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"h">(4606, 3374394883095182745L ^ var4));
      return fz.w.D().add(new fp(i, (char)j, var1, var3, var2, (char)k));
   }

   public final boolean i(long var1, @NotNull AABB var3, @NotNull Direction var4, @NotNull Color var5) {
      var1 = a ^ var1;
      long l = var1 ^ 66122683025639L;
      int i = (int)((var1 ^ 66122683025639L) >>> 32);
      int j = (int)((var1 ^ 66122683025639L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, a<"h">(6606, 9017810978994842838L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(26744, 7344565904188644728L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"h">(4606, 3374365740728280284L ^ var1));
      return fz.w.L().add(new fp(i, (char)j, var3, var5, var4, (char)k));
   }

   public final boolean i(long var1, @NotNull Vec3 var3, @NotNull Vec3 var4, @NotNull Color var5, @NotNull Color var6, boolean var7) {
      var1 = a ^ var1;
      long i = var1 ^ 94080047753466L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(26863, 9106600736736944877L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(26846, 8697607960883176142L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"h">(161, 825047772197243574L ^ var1));
      Intrinsics.checkNotNullParameter(var6, a<"h">(5193, 7890492432584465994L ^ var1));
      return fz.w.K().add(new l3(var3, var4, var5, var6, i, var7));
   }

   public static boolean n(long var0, h3 var2, Vec3 var3, Vec3 var4, Color var5, Color var6, boolean var7, int var8, Object var9) {
      var0 = a ^ var0;
      long i = var0 ^ 65250795487248L;
      boolean flag = xm.a<"m">(-7118380306053728098L, var0);

      int j;
      label37: {
         label36: {
            try {
               j = var8 & b<"u">(9800, 6674559053541928287L ^ var0);
               if (flag) {
                  break label37;
               }

               if (j == 0) {
                  break label36;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -7111249911259019020L, var0);
            }

            var6 = var5;
         }

         j = var8 & b<"u">(7351, 1285269736890357681L ^ var0);
      }

      try {
         if (flag) {
            return (boolean)j;
         }

         if (j == 0) {
            return var2.i(i, var3, var4, var5, var6, var7);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7111249911259019020L, var0);
      }

      var7 = false;
      return var2.i(i, var3, var4, var5, var6, var7);
   }

   public final boolean O(@NotNull Vec3 var1, @NotNull Vec3 var2, @NotNull Color var3, long var4, @NotNull Color var6) {
      var4 = a ^ var4;
      long i = var4 ^ 41689065494747L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(20109, 3944134901539943380L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"h">(13699, 7262378820103850238L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"h">(32198, 4435910136212619397L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"h">(29449, 2446326076063846000L ^ var4));
      return fz.w.d().add(new l3(var1, i, var2, var3, var6, false, b<"u">(22305, 3574066770088740373L ^ var4), null));
   }

   public static boolean q(h3 var0, Vec3 var1, Vec3 var2, Color var3, Color var4, long var5, int var7, Object var8) {
      var5 = a ^ var5;
      long i = var5 ^ 80152584653257L;
      boolean flag = xm.a<"m">(2586780793243002449L, var5);

      try {
         int j = var7 & b<"u">(9800, 6674477579633382350L ^ var5);
         if (!flag) {
            return (boolean)j;
         }

         if (j == 0) {
            return var0.O(var1, var2, var3, i, var4);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2584659399482046053L, var5);
      }

      return var0.O(var1, var2, var3, i, var3);
   }

   @NotNull
   public final AABB s(long var1, @NotNull AABB var3, @NotNull AABB var4, float var5) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(19100, 8434773150845679137L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(24655, 3225646353519516926L ^ var1));
      return new AABB(
         sf.q.Y(var3.minX, var4.minX, var5),
         sf.q.Y(var3.minY, var4.minY, var5),
         sf.q.Y(var3.minZ, var4.minZ, var5),
         sf.q.Y(var3.maxX, var4.maxX, var5),
         sf.q.Y(var3.maxY, var4.maxY, var5),
         sf.q.Y(var3.maxZ, var4.maxZ, var5)
      );
   }

   public static AABB N(h3 var0, AABB var1, long var2, AABB var4, float var5, int var6, Object var7) {
      var2 = a ^ var2;
      long i = var2 ^ 50058777186859L;
      int j = (int)((var2 ^ 131083700383133L) >>> 56);
      long k = (var2 ^ 131083700383133L) << 8 >>> 8;
      if ((var6 & 4) != 0) {
         var5 = var0.I((byte)j, k);
      }

      return var0.s(i, var1, var4, var5);
   }

   @NotNull
   public final Vec3 X(@NotNull Vec3 var1, @NotNull Vec3 var2, float var3, long var4) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var1, a<"h">(31083, 6386786007464031426L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"h">(22401, 102579070746630715L ^ var4));
      return new Vec3(sf.q.v(var1.x, var2.x, var3), sf.q.v(var1.y, var2.y, var3), sf.q.v(var1.z, var2.z, var3));
   }

   public static Vec3 g(h3 var0, Vec3 var1, Vec3 var2, float var3, int var4, Object var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 78554949067301L;
      int j = (int)((var6 ^ 134071216204930L) >>> 56);
      long k = (var6 ^ 134071216204930L) << 8 >>> 8;
      if ((var4 & 4) != 0) {
         var3 = var0.I((byte)j, k);
      }

      return var0.X(var1, var2, var3, i);
   }

   private final AABB P(long var1, Entity var3) {
      var1 = a ^ var1;
      long l = var1 ^ 137078250454618L;
      int i = (int)((var1 ^ 137078250454618L) >>> 32);
      int j = (int)((var1 ^ 137078250454618L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      double d0 = sf.q.w(var3.xo, i, var3.getX(), (short)j, (short)k);
      double d1 = sf.q.w(var3.yo, i, var3.getY(), (short)j, (short)k);
      double d2 = sf.q.w(var3.zo, i, var3.getZ(), (short)j, (short)k);
      AABB aabb = var3.getBoundingBox();
      boolean flag = false;
      return new AABB(
         aabb.minX - var3.getX() + d0 - 0.05,
         aabb.minY - var3.getY() + d1,
         aabb.minZ - var3.getZ() + d2 - 0.05,
         aabb.maxX - var3.getX() + d0 + 0.05,
         aabb.maxY - var3.getY() + d1 + 0.15,
         aabb.maxZ - var3.getZ() + d2 + 0.05
      );
   }

   public final void c(
      @NotNull Identifier param1,
      @NotNull Vec3 param2,
      float param3,
      float param4,
      float param5,
      float param6,
      @NotNull Color param7,
      boolean param8,
      @Nullable wg param9,
      float param10,
      long param11,
      float param13,
      float param14,
      float param15,
      boolean param16
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h3.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/h3.txt]
   public static void Z(
      h3 var0,
      Identifier var1,
      Vec3 var2,
      float var3,
      float var4,
      long var5,
      float var7,
      float var8,
      Color var9,
      boolean var10,
      wg var11,
      float var12,
      float var13,
      float var14,
      float var15,
      boolean var16,
      int var17,
      Object var18
   ) {
      var5 = a ^ var5;
      long i = var5 ^ 65770639227844L;
      boolean flag = xm.a<"m">(-8385010943716626934L, var5);

      int j;
      label157: {
         label156: {
            try {
               j = var17 & b<"u">(30982, 4240416575727019137L ^ var5);
               if (flag) {
                  break label157;
               }

               if (j == 0) {
                  break label156;
               }
            } catch (NumberFormatException numberformatexception11) {
               throw xm.a<"m">(numberformatexception11, -8368856018684813728L, var5);
            }

            var10 = true;
         }

         j = var17 & b<"u">(14960, 4041030717335988218L ^ var5);
      }

      boolean flag1;
      label148: {
         label147: {
            label146: {
               try {
                  flag1 = flag;
                  if (var5 <= 0L) {
                     break label148;
                  }

                  if (flag) {
                     break label147;
                  }

                  if (j == 0) {
                     break label146;
                  }
               } catch (NumberFormatException numberformatexception10) {
                  throw xm.a<"m">(numberformatexception10, -8368856018684813728L, var5);
               }

               var11 = null;
            }

            j = var17 & b<"u">(28173, 7747500971113362312L ^ var5);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, -8368856018684813728L, var5);
         }
      }

      label135: {
         label134: {
            label133: {
               try {
                  if (var5 <= 0L) {
                     break label135;
                  }

                  if (flag1) {
                     break label134;
                  }

                  if (j == 0) {
                     break label133;
                  }
               } catch (NumberFormatException numberformatexception9) {
                  throw xm.a<"m">(numberformatexception9, -8368856018684813728L, var5);
               }

               var12 = 0.0F;
            }

            j = var17 & b<"u">(15619, 2778288227863093387L ^ var5);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, -8368856018684813728L, var5);
         }
      }

      label122: {
         label121: {
            label120: {
               try {
                  if (var5 < 0L) {
                     break label122;
                  }

                  if (flag1) {
                     break label121;
                  }

                  if (j == 0) {
                     break label120;
                  }
               } catch (NumberFormatException numberformatexception8) {
                  throw xm.a<"m">(numberformatexception8, -8368856018684813728L, var5);
               }

               var13 = 0.0F;
            }

            j = var17 & b<"u">(23054, 8042576213532542853L ^ var5);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -8368856018684813728L, var5);
         }
      }

      label109: {
         label108: {
            label107: {
               try {
                  if (var5 < 0L) {
                     break label109;
                  }

                  if (flag1) {
                     break label108;
                  }

                  if (j == 0) {
                     break label107;
                  }
               } catch (NumberFormatException numberformatexception7) {
                  throw xm.a<"m">(numberformatexception7, -8368856018684813728L, var5);
               }

               var14 = 1.0F;
            }

            j = var17 & b<"u">(19096, 2952587372081649425L ^ var5);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -8368856018684813728L, var5);
         }
      }

      label96: {
         label95: {
            label94: {
               try {
                  if (var5 <= 0L) {
                     break label96;
                  }

                  if (flag1) {
                     break label95;
                  }

                  if (j == 0) {
                     break label94;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -8368856018684813728L, var5);
               }

               var15 = 1.0F;
            }

            j = var17 & b<"u">(14828, 22661451886158972L ^ var5);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -8368856018684813728L, var5);
         }
      }

      label83: {
         label82: {
            try {
               if (flag1) {
                  break label82;
               }

               if (j == 0) {
                  break label83;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, -8368856018684813728L, var5);
            }

            j = 0;
         }

         var16 = j;
      }

      var0.c(var1, var2, var3, var4, var7, var8, var9, var10, var11, var12, i, var13, var14, var15, (boolean)var16);
   }

   public final void c(@NotNull PoseStack var1, @NotNull Vec3 var2, @NotNull Player var3, float var4, boolean var5, int var6, long var7) {
      long i = ((long)var6 << 32 | var7 << 32 >>> 32) ^ a;
      long j = i ^ 15555837992020L;
      long k = i ^ 89202220455370L;
      long j3 = i ^ 28177298642599L;
      int l = (int)((i ^ 28177298642599L) >>> 32);
      int i1 = (int)((i ^ 28177298642599L) << 32 >>> 40);
      int j1 = (int)(j3 << 56 >>> 56);
      long k1 = i ^ 34109789852498L;
      long l1 = i ^ 39227130717917L;
      int i2 = (int)((i ^ 140631845428582L) >>> 56);
      long j2 = (i ^ 140631845428582L) << 8 >>> 8;
      long k2 = i ^ 68194256630647L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(14847, 506574836616792818L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"h">(1143, 543920611250157393L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"h">(12563, 5813690422082798138L ^ i));
      int i3 = xm.a<"m">(-8572785334116823888L, i);
      GpuTextureView gputextureview1 = lz.B(j).getTextureManager().getTexture(((AbstractClientPlayer)var3).getSkin().body().texturePath()).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"h">(30815, 3521469328675523411L ^ i));
      GpuTextureView gputextureview = gputextureview1;
      byte b0 = (byte)i3;

      label58: {
         label57: {
            try {
               float fx;
               i3 = (fx = var4 - 1.0F) == 0.0F ? 0 : (fx < 0.0F ? -1 : 1);
               if (b0 == 0) {
                  break label58;
               }

               if (!i3) {
                  break label57;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -8556909375958754172L, i);
            }

            i3 = 0;
            break label58;
         }

         i3 = 1;
      }

      label49: {
         try {
            if (i3) {
               color1 = new Color(0.8F, 0.8F, 0.8F, var4);
               break label49;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -8556909375958754172L, i);
         }

         color1 = sf.q.x(k1, zo.p.U(), var4);
      }

      Color color = color1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"h">(15392, 7043233052383907634L ^ i));
      wg wg = new wg(vertexformat, b<"u">(14205, 770946330239854606L ^ i), false, 4, l1, null);
      dw dw = new dw(wg, l, i1, color, (byte)j1);
      EntityRenderer entityrenderer = lz.B(j).getEntityRenderDispatcher().getRenderer((Entity)var3);
      Intrinsics.checkNotNull(entityrenderer, a<"h">(3702, 3287036190905810274L ^ i));
      EntityModel entitymodel = ((AvatarRenderer)entityrenderer).getModel();
      Intrinsics.checkNotNullExpressionValue(entitymodel, a<"h">(18936, 6922726146430401250L ^ i));
      PlayerModel playermodel = (PlayerModel)entitymodel;
      EntityRenderState entityrenderstate = lz.B(j).getEntityRenderDispatcher().getRenderer((Entity)var3).createRenderState((Entity)var3, this.I((byte)i2, j2));
      Intrinsics.checkNotNull(entityrenderstate, a<"h">(25965, 201232847355631182L ^ i));
      AvatarRenderState avatarrenderstate = (AvatarRenderState)entityrenderstate;
      var1.pushPose();
      double d3 = var2.x;
      Camera camera = lz.B(j).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      double d0 = d3 - camera.position().x();
      double d4 = var2.y;
      Camera camera1 = lz.B(j).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera1);
      double d1 = d4 - camera1.position().y();
      double d5 = var2.z;
      Camera camera2 = lz.B(j).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera2);
      double d2 = d5 - camera2.position().z();

      label41: {
         try {
            var1.translate((float)d0, (float)d1, (float)d2);
            var1.scale(avatarrenderstate.scale, avatarrenderstate.scale, avatarrenderstate.scale);
            e2.p.f(k, avatarrenderstate, var1, avatarrenderstate.bodyRot);
            var1.scale(-1.0F, -1.0F, 1.0F);
            var1.scale(0.9375F, 0.9375F, 0.9375F);
            var1.translate(0.0F, -1.501F, 0.0F);
            playermodel.setupAnim(avatarrenderstate);
            playermodel.renderToBuffer(var1, dw, b<"u">(14499, 149452719744411592L ^ i), 0, color.getRGB());
            wgx = wg;
            if (var5) {
               renderpipeline = l0.f.K();
               break label41;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -8556909375958754172L, i);
         }

         renderpipeline = l0.f.G();
      }

      wg.P(
         wgx,
         renderpipeline,
         null,
         null,
         new PoseStack().last().pose(),
         null,
         MapsKt.mapOf(TuplesKt.to(a<"h">(6053, 7120433096833148045L ^ i), gputextureview)),
         null,
         b<"u">(25648, 4431157383640496985L ^ i),
         null,
         k2
      );
      var1.popPose();
      i3 = b0;
      if (var6 > 0) {
         if (b0 != 0) {
            return;
         }

         i3 = xm.a<"m">(-8524374970332069976L, i);
      }

      int l2 = i3;
      xm.a<"m">(++l2, -8554868729040469933L, i);
   }

   public static void d(h3 var0, PoseStack var1, Vec3 var2, Player var3, long var4, float var6, boolean var7, int var8, Object var9) {
      var4 = a ^ var4;
      int i = (int)((var4 ^ 53665859493186L) >>> 32);
      long j = (var4 ^ 53665859493186L) << 32 >>> 32;
      boolean flag = xm.a<"m">(-5084552531700294440L, var4);

      label21: {
         int k;
         label20: {
            try {
               k = var8 & b<"u">(22305, 3574051218567575679L ^ var4);
               if (flag) {
                  break label20;
               }

               if (k == 0) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -5113371891782390606L, var4);
            }

            k = 0;
         }

         var7 = k;
      }

      var0.c(var1, var2, var3, var6, (boolean)var7, i, j);
   }

   @NotNull
   public final AABB W(long var1, @NotNull Entity var3) {
      var1 = a ^ var1;
      long i = var1 ^ 69768100671398L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(9773, 3174613060495706574L ^ var1));
      return this.P(i, var3);
   }

   @NotNull
   public final Vec3 K(@NotNull Player var1, float var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 5592093245879L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(27050, 6858039886792263490L ^ var3));
      Camera camera = lz.B(i).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      Vec3 vec31 = camera.position();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"h">(30608, 3098246913210849646L ^ var3));
      Vec3 vec3 = vec31;
      double d0 = var1.xo + (var1.getX() - var1.xo) * var2 - vec3.x;
      double d1 = var1.yo + (var1.getY() - var1.yo) * var2 - vec3.y;
      double d2 = var1.zo + (var1.getZ() - var1.zo) * var2 - vec3.z;
      return new Vec3(d0, d1, d2);
   }

   public static Vec3 E(long var0, h3 var2, Player var3, float var4, int var5, Object var6) {
      var0 = a ^ var0;
      long i = var0 ^ 17273192871648L;
      int j = (int)((var0 ^ 49165804608273L) >>> 56);
      long k = (var0 ^ 49165804608273L) << 8 >>> 8;
      if ((var5 & 2) != 0) {
         var4 = var2.I((byte)j, k);
      }

      return var2.K(var3, var4, i);
   }

   static {
      long l1 = a ^ 37204640325851L;
      xm.a<"m">(null, 894653167216296972L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[47];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/h3/1.txt>";
      int k1 = 5717 /* encrypted table #0, raw/blobs/h3/0.txt */;
      char c0 = ' ';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[47];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[21];
                     int j = 0;
                     String s = "\u00cb@\u00ac\u00e6#\u00fe\u009bJ6\u00cf\u00c4\u009f%\u008f\u009bh.\u00f5\u00b3\u001d\u00ec\u0000\u00e84\u00ca\u0017 \u00ea6 ~\u00aaQUor\u00e9\u00bcz/5\u0019L\u001c\u009c\"\u00be\u001f\u00bf\u00c6L=\u00bc\u008bV\u00029{\u00fa\u0006\u0086\u00e3\u0086\u00eb\u00be-\u00898O\u00baX\u00fe\u0013u\u00baI\u0089-~\u00cbh\u00cdg?\tN_\u00c7M\u00c9\u0007\u0015:m\u000f\u008e\u00b8\u00ed\u00a8\u00a6\u0083X\u00cc^(\u0013\u0005vu#\u00aa\u00f6'\u000e\u00ff\u00fb\u00ddL\"3\u0000\u00c9F\u008d\u00aa3\u00af\u0096<\u00a7\u00d4\u00f3\u0087\u00b7[F4\u00ee\u00f8\u00aceG^\u00aeL\u00d8\u00e1y\u0090\r>\u00ff";
                     int k = "\u00cb@\u00ac\u00e6#\u00fe\u009bJ6\u00cf\u00c4\u009f%\u008f\u009bh.\u00f5\u00b3\u001d\u00ec\u0000\u00e84\u00ca\u0017 \u00ea6 ~\u00aaQUor\u00e9\u00bcz/5\u0019L\u001c\u009c\"\u00be\u001f\u00bf\u00c6L=\u00bc\u008bV\u00029{\u00fa\u0006\u0086\u00e3\u0086\u00eb\u00be-\u00898O\u00baX\u00fe\u0013u\u00baI\u0089-~\u00cbh\u00cdg?\tN_\u00c7M\u00c9\u0007\u0015:m\u000f\u008e\u00b8\u00ed\u00a8\u00a6\u0083X\u00cc^(\u0013\u0005vu#\u00aa\u00f6'\u000e\u00ff\u00fb\u00ddL\"3\u0000\u00c9F\u008d\u00aa3\u00af\u0096<\u00a7\u00d4\u00f3\u0087\u00b7[F4\u00ee\u00f8\u00aceG^\u00aeL\u00d8\u00e1y\u0090\r>\u00ff"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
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
                                    e = along;
                                    f = new Integer[21];
                                    M = new h3();
                                    P = new Matrix4f();
                                    C = new Frustum((Matrix4fc)(new Matrix4f()), new Matrix4f());
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "N$\u00a2\u00faS\u00f5\u00b7U\u008dy\u00ac\u00fd\u00db\u0001\u00e2\u0011";
                                 k = "N$\u00a2\u00faS\u00f5\u00b7U\u008dy\u00ac\u00fd\u00db\u0001\u00e2\u0011".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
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

                  s1 = "Wrt]\t\u000b\u00ab\u0006\u00eb\u00e22\u00dez\u00fb\u00f8\u00b6\u0099Q\u0018\u00eei\u000e\u00dd\u00c6\u00b9p\u00be\u008b4\u00eeEW\u0010\fzbs\u0004\u00ba\u00d9\u00d0\u00bc\u0016q.#3\u00f2\u00d0";
                  k1 = "Wrt]\t\u000b\u00ab\u0006\u00eb\u00e22\u00dez\u00fb\u00f8\u00b6\u0099Q\u0018\u00eei\u000e\u00dd\u00c6\u00b9p\u00be\u008b4\u00eeEW\u0010\fzbs\u0004\u00ba\u00d9\u00d0\u00bc\u0016q.#3\u00f2\u00d0"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void L(Module[] var0) {
      S = var0;
   }

   public static Module[] l() {
      return S;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15216;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/h3", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/h3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22303;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/h3", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/h3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
