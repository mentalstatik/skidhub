package su.catlean.world;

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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.StopUsingItemEvent;
import su.catlean.mixin.accessors.KeyMappingAccessor;
import su.catlean.mixin.accessors.LocalPlayerAccessor;

public final class kk {
   @NotNull
   public static final kk Q;
   private static int T;
   private static float t;
   private static float C;
   private static boolean M;
   private static boolean r;
   private static long q;
   private static long z;
   private static long S;
   private static double I;
   private static boolean l;
   private static String x;
   private static final long a = xf.a(5346398435083430272L, -4938948393785345691L, MethodHandles.lookup().lookupClass()).a(212186090611425L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;

   private kk() {
   }

   public final int P() {
      return T;
   }

   public final void a(int var1) {
      T = var1;
   }

   public final float D() {
      return t;
   }

   public final void e(float var1) {
      t = var1;
   }

   public final float U() {
      return C;
   }

   public final void T(float var1) {
      C = var1;
   }

   public final boolean n() {
      return M;
   }

   public final void N(boolean var1) {
      M = var1;
   }

   public final boolean J() {
      return r;
   }

   public final void C(boolean var1) {
      r = var1;
   }

   public final long Y() {
      return q;
   }

   public final void E(long var1) {
      q = var1;
   }

   public final long f() {
      return z;
   }

   public final void n(long var1) {
      z = var1;
   }

   public final long Z() {
      return S;
   }

   public final void P(long var1) {
      S = var1;
   }

   public final double Q() {
      return I;
   }

   public final void u(double var1) {
      I = var1;
   }

   public final boolean m() {
      return l;
   }

   public final void k(boolean var1) {
      l = var1;
   }

   public final float C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 111669344423987L;
      LocalPlayer localplayer = lz.l(ix);
      Intrinsics.checkNotNull(localplayer, a<"l">(8193, 7797986993763420169L ^ var1));
      return ((LocalPlayerAccessor)localplayer).getLastYaw();
   }

   public final float E(int var1, char var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 140415175535905L;
      LocalPlayer localplayer = lz.l(jx);
      Intrinsics.checkNotNull(localplayer, a<"l">(24259, 864936345866537944L ^ ix));
      return ((LocalPlayerAccessor)localplayer).getLastPitch();
   }

   @NotNull
   public final Vec3 V(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @Flow
   private final void W(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @Flow
   private final void Y(StopUsingItemEvent var1) {
      long ix = a ^ 81059990231087L;
      long jx = ix ^ 113011237667057L;

      try {
         if (Intrinsics.areEqual(lz.l(jx).getUseItem().getItem(), Items.CHORUS_FRUIT)) {
            S = lz.S();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4025029725592411562L, ix);
      }
   }

   @Flow
   private final void p(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @Flow
   private final void g(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @Flow
   private final void t(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final long e() {
      return System.currentTimeMillis() - q;
   }

   public final boolean s(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @NotNull
   public final double[] h(float param1, short param2, boolean param3, long param4, float param6, float param7, float param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   public static double[] C(kk var0, short var1, int var2, char var3, float var4, boolean var5, float var6, float var7, float var8, int var9, Object var10) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 96322209484760L;
      int k = (int)((ix ^ 97890158219559L) >>> 48);
      long lx = (ix ^ 97890158219559L) << 16 >>> 16;
      String s = xm.a<"m">(-505132988153557087L, ix);

      int i1;
      label65: {
         label64: {
            try {
               i1 = var9 & 2;
               if (s == null) {
                  break label65;
               }

               if (i1 == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -508072885598088573L, ix);
            }

            var5 = false;
         }

         i1 = var9 & 4;
      }

      String s1;
      label56: {
         label55: {
            label54: {
               try {
                  s1 = s;
                  if (var2 <= 0) {
                     break label56;
                  }

                  if (s == null) {
                     break label55;
                  }

                  if (i1 == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, -508072885598088573L, ix);
               }

               var6 = lz.l(jx).input.getMoveVector().y;
            }

            i1 = var9 & b<"y">(8499, 796046545230436799L ^ ix);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -508072885598088573L, ix);
         }
      }

      label43: {
         label42: {
            try {
               if (s1 == null) {
                  break label43;
               }

               if (i1 == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -508072885598088573L, ix);
            }

            var7 = lz.l(jx).input.getMoveVector().x;
         }

         i1 = var9 & b<"y">(29106, 4023487507781437754L ^ ix);
      }

      if (i1 != 0) {
         var8 = lz.l(jx).getYRot();
      }

      return var0.h(var4, (short)k, var5, lx, var6, var7, var8);
   }

   public final void s(long param1, @NotNull MoveEvent param3, double param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final float A(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @NotNull
   public final double[] b(int var1, double var2, short var4, int var5) {
      long ix = ((long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long jx = ix ^ 122639102270925L;
      LocalPlayer localplayer = lz.B(jx).player;
      Intrinsics.checkNotNull(localplayer);
      float fx = localplayer.getYRot();
      double d0 = var2 * Math.cos(Math.toRadians(fx + 90.0F));
      double d1 = var2 * Math.sin(Math.toRadians(fx + 90.0F));
      return new double[]{d0, d1};
   }

   @Nullable
   public final Entity P(float param1, float param2, float param3, int param4, boolean param5, short param6, short param7, boolean param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public static Entity c(kk var0, float var1, float var2, float var3, boolean var4, long var5, boolean var7, int var8, Object var9) {
      var5 = a ^ var5;
      long i1 = var5 ^ 67369548535825L;
      int ix = (int)((var5 ^ 67369548535825L) >>> 32);
      int jx = (int)((var5 ^ 67369548535825L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      String s = xm.a<"m">(8062057509515958462L, var5);

      int lx;
      label20: {
         try {
            lx = var8 & b<"y">(10425, 4144381912377460523L ^ var5);
            if (s == null) {
               break label20;
            }

            if (lx == 0) {
               return var0.P(var1, var2, var3, ix, var4, (short)jx, (short)k, (boolean)var7);
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8065296885634925980L, var5);
         }

         lx = 1;
      }

      var7 = lx;
      return var0.P(var1, var2, var3, ix, var4, (short)jx, (short)k, (boolean)var7);
   }

   @NotNull
   public final HitResult D(float param1, float param2, double param3, double param5, double param7, long param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @NotNull
   public final Vec3 T(float var1, float var2) {
      return new Vec3(
         (float)Math.sin(-var2 * (float) (Math.PI / 180.0)) * (float)Math.cos(var1 * (float) (Math.PI / 180.0)),
         -((float)Math.sin(var1 * (float) (Math.PI / 180.0))),
         (float)Math.cos(-var2 * (float) (Math.PI / 180.0)) * (float)Math.cos(var1 * (float) (Math.PI / 180.0))
      );
   }

   @NotNull
   public final HitResult E(float var1, long var2, float var4, float var5) {
      var2 = a ^ var2;
      long ix = var2 ^ 83829243690822L;
      long jx = var2 ^ 84715145878046L;
      Vec3 vec33 = lz.l(jx).getEyePosition(1.0F);
      Intrinsics.checkNotNullExpressionValue(vec33, a<"l">(24483, 797328978351259025L ^ var2));
      Vec3 vec3 = vec33;
      Vec3 vec31 = this.T(var5, var4);
      vec33 = vec3.add(vec31.x * var1, vec31.y * var1, vec31.z * var1);
      Intrinsics.checkNotNullExpressionValue(vec33, a<"l">(31696, 4209209094066657785L ^ var2));
      Vec3 vec32 = vec33;
      BlockHitResult blockhitresult = lz.M(ix).clip(new ClipContext(vec3, vec32, Block.OUTLINE, Fluid.NONE, (Entity)lz.l(jx)));
      Intrinsics.checkNotNullExpressionValue(blockhitresult, a<"l">(5016, 7373527515776364981L ^ var2));
      return (HitResult)blockhitresult;
   }

   private final HitResult M(float var1, float var2, float var3, float var4, float var5, float var6, long var7) {
      var7 = a ^ var7;
      long ix = var7 ^ 28914685145522L;
      long jx = var7 ^ 30229958399210L;
      Vec3 vec3 = new Vec3(var4, var5, var6);
      Vec3 vec31 = this.T(var3, var2);
      Vec3 vec33 = vec3.add(vec31.x * var1, vec31.y * var1, vec31.z * var1);
      Intrinsics.checkNotNullExpressionValue(vec33, a<"l">(31696, 4209259456647403277L ^ var7));
      Vec3 vec32 = vec33;
      BlockHitResult blockhitresult = lz.M(ix).clip(new ClipContext(vec3, vec32, Block.OUTLINE, Fluid.NONE, (Entity)lz.l(jx)));
      Intrinsics.checkNotNullExpressionValue(blockhitresult, a<"l">(5016, 7373622150066405185L ^ var7));
      return (HitResult)blockhitresult;
   }

   public final double i(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final double q(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final float s(long var1, @NotNull ItemStack var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"l">(2947, 5533171517980261462L ^ var1));
      return (float)(var3.getMaxDamage() - var3.getDamageValue()) / var3.getMaxDamage() * 100.0F;
   }

   public final float E(long var1, @NotNull Vec3 var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 123551005675546L;
      Intrinsics.checkNotNullParameter(var3, a<"l">(25409, 4668314174726793366L ^ var1));
      return (float)Math.sqrt(this.s(var3, ix));
   }

   public final float s(@NotNull Vec3 param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final boolean E(@NotNull Vec3 var1, long var2, int var4) {
      var2 = a ^ var2;
      long ix = var2 ^ 117467545989387L;
      String s1 = xm.a<"m">(-2006788510028622982L, var2);
      Intrinsics.checkNotNullParameter(var1, a<"l">(23842, 6641522956900152849L ^ var2));
      String s = s1;
      double d0 = var1.x() - lz.B(ix).gameRenderer.mainCamera().position().x;
      double d1 = var1.z() - lz.B(ix).gameRenderer.mainCamera().position().z;
      float fx = Mth.wrapDegrees((float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(d1, d0)) - 90.0) - Mth.wrapDegrees(lz.B(ix).gameRenderer.mainCamera().yRot()));

      try {
         double d2;
         int jx = (d2 = Math.abs((double)fx) - var4) == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
         if (s == null) {
            return (boolean)jx;
         }

         if (jx <= 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2005814711408062888L, var2);
      }

      return (boolean)0;
   }

   public final boolean F(short param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @Nullable
   public final Vec3 p(float param1, float param2, long param3, float param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final float x(short param1, double param2, char param4, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   public final float z(double var1, short var3, long var4, double var6) {
      long ix = ((long)var3 << 48 | var4 << 16 >>> 16) ^ a;
      long i1 = ix ^ 17050813505710L;
      int jx = (int)((ix ^ 17050813505710L) >>> 48);
      int k = (int)((ix ^ 17050813505710L) << 16 >>> 48);
      int lx = (int)(i1 << 32 >>> 32);
      return (float)Math.sqrt(this.x((short)jx, var1, (char)k, var6, lx));
   }

   public final void R(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @NotNull
   public final HitResult D(double param1, short param3, double param4, int param6, float param7, short param8, float param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   private final HitResult W(long param1, HitResult param3, Vec3 param4, double param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   @NotNull
   public final HitResult m(double var1, float var3, long var4, float var6) {
      var4 = a ^ var4;
      long ix = var4 ^ 115158438255179L;
      long jx = var4 ^ 116059238170387L;
      Vec3 vec31 = this.T(var6, var3).scale(var1);
      Intrinsics.checkNotNullExpressionValue(vec31, a<"l">(19504, 3931050599335611159L ^ var4));
      Vec3 vec3 = vec31;
      BlockHitResult blockhitresult = lz.M(ix)
         .clip(new ClipContext(lz.l(jx).getEyePosition(), lz.l(jx).getEyePosition().add(vec3), Block.OUTLINE, Fluid.NONE, (Entity)lz.l(jx)));
      Intrinsics.checkNotNullExpressionValue(blockhitresult, a<"l">(1344, 2578895348513604208L ^ var4));
      return (HitResult)blockhitresult;
   }

   public final void z(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 114959715243452L;
      lz.B(ix).options.keyUp.setDown(false);
      lz.B(ix).options.keyDown.setDown(false);
      lz.B(ix).options.keyLeft.setDown(false);
      lz.B(ix).options.keyRight.setDown(false);
      lz.B(ix).options.keyJump.setDown(false);
      lz.B(ix).options.keyShift.setDown(false);
   }

   public final void X(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 5559300052574L;
      long k = ix ^ 34034433402753L;
      KeyMapping keymapping = lz.B(jx).options.keyUp;
      KeyMapping keymapping1 = lz.B(jx).options.keyUp;
      Intrinsics.checkNotNull(keymapping1, a<"l">(18873, 4664123291845199310L ^ ix));
      keymapping.setDown(qo.a(k, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
      keymapping = lz.B(jx).options.keyDown;
      keymapping1 = lz.B(jx).options.keyDown;
      Intrinsics.checkNotNull(keymapping1, a<"l">(24197, 5009158390039024369L ^ ix));
      keymapping.setDown(qo.a(k, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
      keymapping = lz.B(jx).options.keyLeft;
      keymapping1 = lz.B(jx).options.keyLeft;
      Intrinsics.checkNotNull(keymapping1, a<"l">(24197, 5009158390039024369L ^ ix));
      keymapping.setDown(qo.a(k, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
      keymapping = lz.B(jx).options.keyRight;
      keymapping1 = lz.B(jx).options.keyRight;
      Intrinsics.checkNotNull(keymapping1, a<"l">(24197, 5009158390039024369L ^ ix));
      keymapping.setDown(qo.a(k, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
      keymapping = lz.B(jx).options.keyJump;
      keymapping1 = lz.B(jx).options.keyJump;
      Intrinsics.checkNotNull(keymapping1, a<"l">(24197, 5009158390039024369L ^ ix));
      keymapping.setDown(qo.a(k, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
      keymapping = lz.B(jx).options.keyShift;
      keymapping1 = lz.B(jx).options.keyShift;
      Intrinsics.checkNotNull(keymapping1, a<"l">(24197, 5009158390039024369L ^ ix));
      keymapping.setDown(qo.a(k, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
   }

   private static final boolean H(boolean param0, Entity param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   private static final boolean p(Entity param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kk.txt]
   }

   private static final boolean Z(Entity var0) {
      long ix = a ^ 87110693001367L;
      String s1 = xm.a<"m">(-618013595808399312L, ix);
      Intrinsics.checkNotNullParameter(var0, a<"l">(17880, 3546042487751851444L ^ ix));
      String s = s1;

      try {
         boolean flag = var0.isSpectator();
         if (s == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -620439333897822958L, ix);
      }

      return false;
   }

   static {
      long l2 = a ^ 128839705917618L;
      xm.a<"m">("ngR67b", 1709765977254090675L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/kk/1.txt>";
      int k2 = 4441 /* encrypted table #0, raw/blobs/kk/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[j2++] = s4;
                  if ((i3 += c0) >= k2) {
                     b = astring;
                     c = new String[25];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[8];
                     int j1 = 0;
                     String s1 = "\u008e\u00ba\u00e7\u00ab\u008c\u00bc\u0016\u00adw\u009ax`\u00fa2\u00c0\u00a3\t\u00ec\u0094\u00d3\u00e5i}q\u00b7\u00a6H\u0013\u0001b\u00fc\u0006\u00b3\u008a\u00a9\u00c3U\u00f5\u00a7.\u00e2!\u0086\u001b\u000b\u00fc\u009f*";
                     int k1 = "\u008e\u00ba\u00e7\u00ab\u008c\u00bc\u0016\u00adw\u009ax`\u00fa2\u00c0\u00a3\t\u00ec\u0094\u00d3\u00e5i}q\u00b7\u00a6H\u0013\u0001b\u00fc\u0006\u00b3\u008a\u00a9\u00c3U\u00f5\u00a7.\u00e2!\u0086\u001b\u000b\u00fc\u009f*"
                        .length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        i4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k3;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long l3 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i4] = l3;
                                 if (b1 >= k1) {
                                    e = along1;
                                    f = new Integer[8];
                                    j = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[3];
                                    int jx = 0;
                                    String s = "\u001c\u00d1\u00a9S\u00da\u00d2SOF\u008f(\f\u00ec\u00c9\u00a6\u00d4\u0002\u0017\u0006\u00ff\u0089\u00cdf\u00da";
                                    int k = "\u001c\u00d1\u00a9S\u00da\u00d2SOF\u008f(\f\u00ec\u00c9\u00a6\u00d4\u0002\u0017\u0006\u00ff\u0089\u00cdf\u00da"
                                       .length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                                       j3 = jx++;
                                       long lx = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte[] abyte1 = cipher.doFinal(
                                          new byte[]{
                                             (byte)(lx >>> 56),
                                             (byte)(lx >>> 48),
                                             (byte)(lx >>> 40),
                                             (byte)(lx >>> 32),
                                             (byte)(lx >>> 24),
                                             (byte)(lx >>> 16),
                                             (byte)(lx >>> 8),
                                             (byte)lx
                                          }
                                       );
                                       l3 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j3] = l3;
                                    } while (b0 < k);

                                    h = along;
                                    i = new Long[3];
                                    Q = new kk();
                                    q = c<"x">(25382, 4098179433538714777L ^ l2);
                                    z = c<"x">(28578, 2151821598857883678L ^ l2);
                                    S = c<"x">(28578, 2151821598857883678L ^ l2);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u0098\u0097%\u00b8*\u0091D%cu\u0088o\u0004#\u00d3\u0091";
                                 k1 = "\u0098\u0097%\u00b8*\u0091D%cu\u0088o\u0004#\u00d3\u0091".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((i3 += c0) < k2) {
                     c0 = s2.charAt(i3);
                     continue label72;
                  }

                  s2 = "\r\u001c\u00f39\u0015\u001a\u00b1\u0095pp\u00e3\u00f0\u0099\u008b\u00ca\u00e6\u001d\u0095\u00aa\u00e6\u0086\u0093\u00b0\u00c6\u008e\u0097\u00d3J\u00a1 \u001e\u009c(f\u00cf\u0018\u009cg\u00f1\u0004\r\u0012\u0097.vf\u0087\u00ect^\u009b+\u0019tL\u00f9\u00c5\u00c7\u00d3\u001e\u00b1\u0014\u00e3\u00ea&\u0089J)4BJ\u007f\u00da";
                  k2 = "\r\u001c\u00f39\u0015\u001a\u00b1\u0095pp\u00e3\u00f0\u0099\u008b\u00ca\u00e6\u001d\u0095\u00aa\u00e6\u0086\u0093\u00b0\u00c6\u008e\u0097\u00d3J\u00a1 \u001e\u009c(f\u00cf\u0018\u009cg\u00f1\u0004\r\u0012\u0097.vf\u0087\u00ect^\u009b+\u0019tL\u00f9\u00c5\u00c7\u00d3\u001e\u00b1\u0014\u00e3\u00ea&\u0089J)4BJ\u007f\u00da"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            i4 = 0;
         }
      }
   }

   public static void J(String var0) {
      x = var0;
   }

   public static String I() {
      return x;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3600;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kk", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/kk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16753;
      if (f[ix] == null) {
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
         long jx = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/kk", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = k;
      }

      return f[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/kk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2550;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kk", exception);
         }

         long k = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         i[ix] = k;
      }

      return i[ix];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, k);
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
         throw new RuntimeException("su/catlean/kk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
