package su.catlean.net;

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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.v1;
import su.catlean.model.f;
import su.catlean.model.gh;
import su.catlean.model.types.op;

public final class w4 implements op {
   @NotNull
   public static final w4 W;
   @NotNull
   private static final Map K;
   @NotNull
   private static final Map p;
   @NotNull
   private static Vec3 m;
   private static String[] s;
   private static final long a = xf.a(3975771840890966536L, -6389805569957724764L, MethodHandles.lookup().lookupClass()).a(100888430710826L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private w4() {
   }

   @NotNull
   public final Map f() {
      return p;
   }

   @Flow(
      priority = 10
   )
   public final void u(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   public final boolean N(@NotNull Vec3 var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 1703951965583L;

      try {
         Intrinsics.checkNotNullParameter(var1, a<"x">(945, 8730992462296772586L ^ var2));
         if (qh.e(qh.C, m, i, var1, false, null, null, b<"l">(25818, 8647068381110934903L ^ var2), null) == null) {
            return true;
         }
      } catch (NoSuchElementException nosuchelementexception) {
         throw xm.a<"m">(nosuchelementexception, -2854578657395625886L, var2);
      }

      return false;
   }

   @NotNull
   public final Vec3 Z(int param1, short param2, short param3, @NotNull Entity param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   @Nullable
   public final p8 w(
      @NotNull BlockPos param1,
      long param2,
      byte param4,
      int param5,
      @NotNull tm param6,
      @NotNull eb param7,
      @NotNull t2 param8,
      float param9,
      float param10,
      int param11,
      @NotNull iu param12,
      @NotNull List param13,
      boolean param14
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   public static p8 j(
      w4 var0,
      BlockPos var1,
      int var2,
      tm var3,
      eb var4,
      t2 var5,
      float var6,
      float var7,
      int var8,
      iu var9,
      List var10,
      long var11,
      boolean var13,
      int var14,
      Object var15
   ) {
      var11 = a ^ var11;
      long i = (var11 ^ 88265955006126L) >>> 8;
      int j = (int)((var11 ^ 88265955006126L) << 56 >>> 56);
      String sx = xm.a<"m">(-4604331938839939258L, var11);

      int k;
      label37: {
         label36: {
            try {
               k = var14 & b<"l">(30360, 6916511796624725951L ^ var11);
               if (sx == null) {
                  break label37;
               }

               if (k == 0) {
                  break label36;
               }
            } catch (NoSuchElementException nosuchelementexception1) {
               throw xm.a<"m">(nosuchelementexception1, -4544629174434027282L, var11);
            }

            var10 = new ArrayList();
         }

         k = var14 & b<"l">(9940, 118003472060106742L ^ var11);
      }

      label27: {
         try {
            if (sx == null) {
               break label27;
            }

            if (k == 0) {
               return var0.w(var1, i, (byte)j, var2, var3, var4, var5, var6, var7, var8, var9, var10, (boolean)var13);
            }
         } catch (NoSuchElementException nosuchelementexception) {
            throw xm.a<"m">(nosuchelementexception, -4544629174434027282L, var11);
         }

         k = 0;
      }

      var13 = k;
      return var0.w(var1, i, (byte)j, var2, var3, var4, var5, var6, var7, var8, var9, var10, (boolean)var13);
   }

   public final boolean D(@NotNull BlockPos var1, @NotNull tm var2, @NotNull t2 var3, long var4, float var6, float var7) {
      var4 = a ^ var4;
      long i = var4 ^ 54052321430844L;
      String s1 = xm.a<"m">(1728281405833633952L, var4);
      Intrinsics.checkNotNullParameter(var1, a<"x">(22633, 1831719987031735152L ^ var4));
      String sx = s1;

      label45: {
         try {
            Intrinsics.checkNotNullParameter(var2, a<"x">(22924, 8736874665554999954L ^ var4));
            Intrinsics.checkNotNullParameter(var3, a<"x">(16452, 6412545151583183719L ^ var4));
            boolean flag = p.containsKey(var1);
            if (sx == null) {
               return flag;
            }

            if (!flag) {
               break label45;
            }
         } catch (NoSuchElementException nosuchelementexception1) {
            throw xm.a<"m">(nosuchelementexception1, 1659591233383595784L, var4);
         }

         return false;
      }

      try {
         if (a(this, var1, -1, var2, i, var3, var6, var7, null, b<"l">(21649, 1437772778062242385L ^ var4), null) != null) {
            return true;
         }
      } catch (NoSuchElementException nosuchelementexception) {
         throw xm.a<"m">(nosuchelementexception, 1659591233383595784L, var4);
      }

      return false;
   }

   public final void W(long var1, @NotNull PredictiveAction var3) {
      var1 = a ^ var1;
      long i = var1 ^ 136617605551670L;
      long j = var1 ^ 137930991383406L;
      Intrinsics.checkNotNullParameter(var3, a<"x">(31392, 2262664876062214681L ^ var1));
      var autocloseable = (AutoCloseable & BlockStatePredictionHandler)lz.M(i).getBlockStatePredictionHandler().startPredicting();
      Throwable throwable = null;

      try {
         BlockStatePredictionHandler blockstatepredictionhandler = (BlockStatePredictionHandler)autocloseable;
         boolean flag = false;
         lz.l(j).connection.send(var3.predict(blockstatepredictionhandler.currentSequence()));
         Unit unit = Unit.INSTANCE;
      } catch (Throwable throwable1) {
         throwable = throwable1;
         throw throwable1;
      } finally {
         AutoCloseableKt.closeFinally(autocloseable, throwable);
      }
   }

   @Nullable
   public final BlockHitResult v(
      long param1, @NotNull BlockPos param3, int param4, @NotNull tm param5, @NotNull t2 param6, float param7, float param8, @NotNull List param9
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   public static BlockHitResult a(w4 var0, BlockPos var1, int var2, tm var3, long var4, t2 var6, float var7, float var8, List var9, int var10, Object var11) {
      var4 = a ^ var4;
      long i = var4 ^ 79396359267254L;
      if ((var10 & b<"l">(19291, 4628441433661557192L ^ var4)) != 0) {
         var9 = new ArrayList();
      }

      return var0.v(i, var1, var2, var3, var6, var7, var8, var9);
   }

   @NotNull
   public final List P(@NotNull BlockPos param1, char param2, @NotNull List param3, int param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   @Nullable
   public final _8 a(short param1, @NotNull BlockPos param2, int param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   public final float b(@NotNull Vec3 var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 118205521716453L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(945, 8730939478513263804L ^ var2));
      return (float)var1.distanceToSqr(lz.l(i).getEyePosition());
   }

   public final float f(long var1, @NotNull Vec3 var3) {
      var1 = a ^ var1;
      long i = var1 ^ 71578865805165L;
      Intrinsics.checkNotNullParameter(var3, a<"x">(20651, 6363005110083990591L ^ var1));
      double d0 = var3.x - lz.l(i).getX();
      double d1 = var3.z - lz.l(i).getZ();
      return (float)(d0 * d0 + d1 * d1);
   }

   @NotNull
   public final gh d(long var1, @NotNull BlockPos var3) {
      var1 = a ^ var1;
      long i = var1 ^ 55528535473411L;
      long k1 = var1 ^ 5587314472224L;
      int j = (int)((var1 ^ 5587314472224L) >>> 32);
      int k = (int)((var1 ^ 5587314472224L) << 32 >>> 48);
      int l = (int)(k1 << 48 >>> 48);
      int i1 = (int)((var1 ^ 5583825754746L) >>> 32);
      int j1 = (int)((var1 ^ 5583825754746L) << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var3, a<"x">(22633, 1831707709294093994L ^ var1));
      Vec3 vec3 = n0.V(i1, var3, j1);
      return new gh(
         this.Z(j, (short)k, (short)l, (Entity)lz.l(i)).x - vec3.add(0.5, 0.0, 0.0).x,
         this.Z(j, (short)k, (short)l, (Entity)lz.l(i)).x - vec3.add(-0.5, 0.0, 0.0).x,
         this.Z(j, (short)k, (short)l, (Entity)lz.l(i)).z - vec3.add(0.0, 0.0, 0.5).z,
         this.Z(j, (short)k, (short)l, (Entity)lz.l(i)).z - vec3.add(0.0, 0.0, -0.5).z,
         this.Z(j, (short)k, (short)l, (Entity)lz.l(i)).y - vec3.add(0.0, 0.5, 0.0).y,
         this.Z(j, (short)k, (short)l, (Entity)lz.l(i)).y - vec3.add(0.0, -0.5, 0.0).y
      );
   }

   public final boolean f(long param1, @NotNull BlockPos param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   @NotNull
   public final List S(long param1, @NotNull BlockPos param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   @Nullable
   public final cz J(long param1, @NotNull BlockPos param3, @NotNull tm param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   @Nullable
   public final Vec3 n(@NotNull Direction param1, @NotNull BlockPos param2, float param3, long param4, float param6, boolean param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   @NotNull
   public final AABB k(short var1, int var2, char var3, @NotNull Direction var4) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;

      try {
         Intrinsics.checkNotNullParameter(var4, a<"x">(26, 4275448654453908215L ^ i));
         switch (tj.I[var4.ordinal()]) {
            case 1:
               return new AABB(0.15, 0.0, 0.15, 0.85, 0.0, 0.85);
            case 2:
               return new AABB(0.15, 1.0, 0.15, 0.85, 1.0, 0.85);
            case 3:
               return new AABB(0.15, 0.15, 0.0, 0.85, 0.85, 0.0);
            case 4:
               return new AABB(0.15, 0.15, 1.0, 0.85, 0.85, 1.0);
            case 5:
               return new AABB(0.0, 0.15, 0.15, 0.0, 0.85, 0.85);
            case 6:
               return new AABB(1.0, 0.15, 0.15, 1.0, 0.85, 0.85);
            default:
               throw new NoWhenBranchMatchedException();
         }
      } catch (NoSuchElementException nosuchelementexception) {
         throw xm.a<"m">(nosuchelementexception, 1649553526183788260L, i);
      }
   }

   public final boolean t(@NotNull Vec3 param1, long param2, @NotNull BlockPos param4, float param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   public final boolean i(int param1, char param2, int param3, @NotNull Block param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   public final boolean Z(@NotNull Vec3 var1, int var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 76912901691144L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(9103, 5517371451619768184L ^ var3));
      double d0 = var1.x() - lz.l(i).getX();
      double d1 = var1.z() - lz.l(i).getZ();
      String s1 = xm.a<"m">(6930329886984574833L, var3);
      float fx = Mth.wrapDegrees((float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(d1, d0)) - 90.0) - Mth.wrapDegrees(lz.l(i).getYRot()));
      String sx = s1;

      try {
         double d2;
         int j = (d2 = Math.abs((double)fx) - var2) == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
         if (sx == null) {
            return (boolean)j;
         }

         if (j <= 0) {
            return (boolean)1;
         }
      } catch (NoSuchElementException nosuchelementexception) {
         throw xm.a<"m">(nosuchelementexception, 6978716812707039449L, var3);
      }

      return (boolean)0;
   }

   @NotNull
   public final BlockHitResult B(@NotNull ClipContext var1, long var2, @NotNull BlockPos var4, @NotNull BlockState var5) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"x">(17165, 4459741506612311026L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"x">(18287, 6383238965676586893L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"x">(30001, 5078816426339665344L ^ var2));
      Object object = BlockGetter.traverseBlocks(var1.getFrom(), var1.getTo(), var1, w4::R, w4::R);
      Intrinsics.checkNotNullExpressionValue(object, a<"x">(15819, 522593568200903950L ^ var2));
      return (BlockHitResult)object;
   }

   public static BlockHitResult g(w4 var0, ClipContext var1, BlockPos var2, BlockState var3, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      long i = var5 ^ 86156778587202L;
      if ((var4 & 4) != 0) {
         BlockState blockstate = Blocks.OBSIDIAN.defaultBlockState();
         Intrinsics.checkNotNullExpressionValue(blockstate, a<"x">(3687, 4844662769367319485L ^ var5));
         var3 = blockstate;
      }

      return var0.B(var1, i, var2, var3);
   }

   public final boolean f(long param1, @NotNull Entity param3, @NotNull v1 param4, float param5, boolean param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   private final HitResult c(char var1, HitResult var2, Vec3 var3, float var4, char var5, int var6) {
      long i = ((long)var1 << 48 | (long)var5 << 48 >>> 16 | (long)var6 << 32 >>> 32) ^ a;
      String sx = xm.a<"m">(-3202546960980794158L, i);

      label27: {
         try {
            if (sx == null) {
               return var2;
            }

            if (!var2.getLocation().closerThan((Position)var3, var4)) {
               break label27;
            }
         } catch (NoSuchElementException nosuchelementexception) {
            throw xm.a<"m">(nosuchelementexception, -3208147165340386438L, i);
         }

         return var2;
      }

      Vec3 vec31 = var2.getLocation();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"x">(6288, 1005932928754679800L ^ i));
      Vec3 vec3 = vec31;
      BlockHitResult blockhitresult = BlockHitResult.miss(
         vec3, Direction.getApproximateNearest(vec3.x - var3.x, vec3.y - var3.y, vec3.z - var3.z), BlockPos.containing((Position)vec3)
      );
      Intrinsics.checkNotNullExpressionValue(blockhitresult, a<"x">(11136, 6420686988034854138L ^ i));
      return (HitResult)blockhitresult;
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   @NotNull
   public final List j(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 27359605284246L;
      String s1 = xm.a<"m">(-6146525902674076177L, var1);
      BlockPos blockpos2 = BlockPos.containing((Position)lz.l(i).getEyePosition());
      Intrinsics.checkNotNullExpressionValue(blockpos2, a<"x">(7962, 6480158439818854776L ^ var1));
      BlockPos blockpos = blockpos2;
      int j = (int)Math.ceil(lz.l(i).blockInteractionRange());
      Iterable iterable = new IntRange(blockpos.getX() - j, blockpos.getX() + j);
      boolean flag = false;
      Collection collection = new ArrayList();
      String sx = s1;
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      label77:
      while (true) {
         Iterator iterator3 = iterator;

         label74:
         while (true) {
            if (iterator3.hasNext()) {
               int k = ((IntIterator)iterator).nextInt();
               int l = k;
               boolean flag2 = false;
               Iterable iterable1 = new IntRange(blockpos.getY() - j, blockpos.getY() + j);
               boolean flag3 = false;
               ArrayList arraylist1 = new ArrayList();
               if (var1 < 0L) {
                  return arraylist1;
               }

               s1 = arraylist1;
               if (sx == null) {
                  break;
               }

               Object object = s1;
               boolean flag4 = false;
               Iterator iterator1 = iterable1.iterator();

               while (iterator1.hasNext()) {
                  int i1 = ((IntIterator)iterator1).nextInt();
                  int j1 = i1;
                  boolean flag5 = false;
                  Iterable iterable2 = new IntRange(blockpos.getZ() - j, blockpos.getZ() + j);
                  boolean flag6 = false;
                  var arraylist = new ArrayList();
                  boolean flag7 = false;
                  boolean flag8 = false;
                  iterator3 = iterable2.iterator();
                  if (sx == null) {
                     continue label74;
                  }

                  Iterator iterator2 = iterator3;

                  label66: {
                     label65:
                     while (iterator2.hasNext()) {
                        int k1 = ((IntIterator)iterator2).nextInt();
                        boolean flag9 = false;
                        boolean flag10 = false;
                        BlockPos blockpos1 = new BlockPos(l, j1, k1);
                        boolean flag11 = false;

                        try {
                           s1 = arraylist;
                           if (var1 <= 0L) {
                              break label66;
                           }

                           arraylist.add(blockpos1);
                        } catch (NoSuchElementException nosuchelementexception) {
                           throw xm.a<"m">(nosuchelementexception, -6176901401469140409L, var1);
                        }

                        while (true) {
                           try {
                              if (sx == null) {
                                 break label65;
                              }

                              if (sx != null) {
                                 break;
                              }
                           } catch (NoSuchElementException nosuchelementexception1) {
                              throw xm.a<"m">(nosuchelementexception1, -6176901401469140409L, var1);
                           }

                           if (var1 > 0L) {
                              break label65;
                           }
                        }
                     }

                     s1 = arraylist;
                  }

                  Object object1 = s1;
                  CollectionsKt.addAll((Collection)object, (Iterable)object1);
                  if (sx == null) {
                     break;
                  }
               }

               var iterable3 = (Iterable & List)object;
               CollectionsKt.addAll(collection, iterable3);
               if (var1 >= 0L && sx != null) {
                  continue label77;
               }
            }

            s1 = collection;
            if (var1 > 0L) {
            }
            break;
         }

         return (List)s1;
      }
   }

   @NotNull
   public final v1 o(long var1, @NotNull Direction var3) {
      var1 = a ^ var1;
      long i = var1 ^ 2928352617830L;
      long j = var1 ^ 77086342712924L;

      float f2;
      label47: {
         label46: {
            label45: {
               label44: {
                  try {
                     Intrinsics.checkNotNullParameter(var3, a<"x">(27300, 4078967950943744722L ^ var1));
                     switch (tj.I[var3.ordinal()]) {
                        case 3:
                           f2 = 180.0F;
                           break label47;
                        case 4:
                           break label46;
                        case 5:
                           break label45;
                        case 6:
                           break label44;
                     }
                  } catch (NoSuchElementException nosuchelementexception1) {
                     throw xm.a<"m">(nosuchelementexception1, -6017280685314227074L, var1);
                  }

                  f2 = 0.0F;
                  break label47;
               }

               f2 = -90.0F;
               break label47;
            }

            f2 = 90.0F;
            break label47;
         }

         f2 = 0.0F;
      }

      float fx = f2;

      label30: {
         label29: {
            try {
               switch (tj.I[var3.ordinal()]) {
                  case 1:
                     break label29;
                  case 2:
                     f2 = -88.0F;
                     break label30;
               }
            } catch (NoSuchElementException nosuchelementexception) {
               throw xm.a<"m">(nosuchelementexception, -6017280685314227074L, var1);
            }

            f2 = -10.0F;
            break label30;
         }

         f2 = 88.0F;
      }

      float f1 = f2;
      int k = (int)(kk.Q.C(i) / 360.0F);
      return new v1(fx + k * b<"l">(496, 505862730173451328L ^ var1), f1, false, j, null, b<"l">(14381, 8156602497530639767L ^ var1), null);
   }

   private static final Packet c(BlockHitResult var0, int var1) {
      return (Packet)(new ServerboundUseItemOnPacket(InteractionHand.MAIN_HAND, var0, var1));
   }

   private static final Unit K(int param0, iu param1, BlockHitResult param2, eb param3, BlockPos param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   private static final boolean y(_8 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   private static final boolean u(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean I(ArrayList param0, _8 param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   private static final boolean b(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final BlockHitResult R(BlockPos var0, BlockState var1, ClipContext var2, BlockPos var3) {
      long i = a ^ 55542999748019L;
      long j = i ^ 105330309506979L;

      BlockState blockstate1;
      label59: {
         try {
            Intrinsics.checkNotNullParameter(var2, a<"x">(18172, 4231288496432924637L ^ i));
            Intrinsics.checkNotNullParameter(var3, a<"x">(19831, 8864334738220534909L ^ i));
            if (!var3.equals(var0)) {
               blockstate1 = Blocks.AIR.defaultBlockState();
               break label59;
            }
         } catch (NoSuchElementException nosuchelementexception3) {
            throw xm.a<"m">(nosuchelementexception3, 3831009649819475242L, i);
         }

         blockstate1 = var1;
      }

      BlockState blockstate = blockstate1;
      Intrinsics.checkNotNull(blockstate);
      Vec3 vec32 = var2.getFrom();
      Intrinsics.checkNotNullExpressionValue(vec32, a<"x">(4927, 8176644309106168370L ^ i));
      Vec3 vec31 = vec32;
      Vec3 vec33 = var2.getTo();
      Intrinsics.checkNotNullExpressionValue(vec33, a<"x">(5126, 2433420477759984941L ^ i));
      Vec3 vec3 = vec33;
      VoxelShape voxelshape2 = var2.getBlockShape(blockstate, (BlockGetter)lz.M(j), var3);
      Intrinsics.checkNotNullExpressionValue(voxelshape2, a<"x">(8592, 2607121386576224408L ^ i));
      VoxelShape voxelshape = voxelshape2;
      BlockHitResult blockhitresult = lz.M(j).clipWithInteractionOverride(vec31, vec3, var3, voxelshape, blockstate);
      VoxelShape voxelshape3 = Shapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelshape3, a<"x">(20261, 7163910622178233861L ^ i));
      VoxelShape voxelshape1 = voxelshape3;
      BlockHitResult blockhitresult1 = voxelshape1.clip(vec31, vec3, var3);

      label51: {
         try {
            if (blockhitresult == null) {
               d2 = Double.MAX_VALUE;
               break label51;
            }
         } catch (NoSuchElementException nosuchelementexception2) {
            throw xm.a<"m">(nosuchelementexception2, 3831009649819475242L, i);
         }

         d2 = var2.getFrom().distanceToSqr(blockhitresult.getLocation());
      }

      double d0 = d2;

      label43: {
         try {
            if (blockhitresult1 == null) {
               d3 = Double.MAX_VALUE;
               break label43;
            }
         } catch (NoSuchElementException nosuchelementexception1) {
            throw xm.a<"m">(nosuchelementexception1, 3831009649819475242L, i);
         }

         d3 = var2.getFrom().distanceToSqr(blockhitresult1.getLocation());
      }

      double d1 = d3;

      try {
         if (d0 <= d1) {
            return blockhitresult;
         }
      } catch (NoSuchElementException nosuchelementexception) {
         throw xm.a<"m">(nosuchelementexception, 3831009649819475242L, i);
      }

      return blockhitresult1;
   }

   private static final BlockHitResult R(ClipContext var0) {
      long i = a ^ 132844679279008L;
      Intrinsics.checkNotNullParameter(var0, a<"x">(23604, 3152371320241938688L ^ i));
      Vec3 vec31 = var0.getFrom().subtract(var0.getTo());
      Intrinsics.checkNotNullExpressionValue(vec31, a<"x">(21681, 6099623716729776522L ^ i));
      Vec3 vec3 = vec31;
      return BlockHitResult.miss(var0.getTo(), Direction.getApproximateNearest(vec3.x, vec3.y, vec3.z), BlockPos.containing((Position)var0.getTo()));
   }

   private static final boolean y(Entity param0, Entity param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w4.txt]
   }

   static {
      long l1 = a ^ 53583167289394L;
      xm.a<"m">(null, -4610668969834438721L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[55];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/w4/1.txt>";
      int k1 = 5804 /* encrypted table #0, raw/blobs/w4/0.txt */;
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
                     c = new String[55];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int j = 0;
                     String sx = "\fY\u00ff04\u00e1\u0089\u00f6\u0003\u00f3\u000e\u008f\u001a\u00ac;~\u00b80u\u00c9\u000b\u00f8\u00db\u0093\u00e8?\u00d0Y\u00c4\u00b7B\u0096L\u00fet\u00ab\u008d^\u0081\u00dd\u00a4o\u00f1\u00d9^\u00e43\u0081\u0084\u00f3\u00b0\u00df\u00fb^\\\r";
                     int k = "\fY\u00ff04\u00e1\u0089\u00f6\u0003\u00f3\u000e\u008f\u001a\u00ac;~\u00b80u\u00c9\u000b\u00f8\u00db\u0093\u00e8?\u00d0Y\u00c4\u00b7B\u0096L\u00fet\u00ab\u008d^\u0081\u00dd\u00a4o\u00f1\u00d9^\u00e43\u0081\u0084\u00f3\u00b0\u00df\u00fb^\\\r"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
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
                                    f = new Integer[9];
                                    W = new w4();
                                    Pair[] apair = new Pair[b<"l">(10651, 5343085722670024954L ^ l1)];
                                    apair[0] = TuplesKt.to(Direction.UP, new BlockPos(0, -1, 0));
                                    apair[1] = TuplesKt.to(Direction.DOWN, new BlockPos(0, 1, 0));
                                    apair[2] = TuplesKt.to(Direction.EAST, new BlockPos(-1, 0, 0));
                                    apair[3] = TuplesKt.to(Direction.WEST, new BlockPos(1, 0, 0));
                                    apair[4] = TuplesKt.to(Direction.NORTH, new BlockPos(0, 0, 1));
                                    apair[5] = TuplesKt.to(Direction.SOUTH, new BlockPos(0, 0, -1));
                                    K = MapsKt.mapOf(apair);
                                    p = new LinkedHashMap();
                                    Vec3 vec3 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, a<"x">(13705, 6665512106898374918L ^ l1));
                                    m = vec3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "E\u0015.x\r\u0001\u00e3z\u0099\u00ef\u0018\u00b1\u0005\u00c4\u0091(";
                                 k = "E\u0015.x\r\u0001\u00e3z\u0099\u00ef\u0018\u00b1\u0005\u00c4\u0091(".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "2\u0094\u0081m\u001e\u00c6K\u00b5\u00f0\u00f2\u00e5\u0087r\u0007q'\u0017\u00b6\u0082c\u008c\u0084\u00b8\bVs\u0087\u007f\u0086c\u00cb]\u0018\u008d\u0093\u0000\u00a6\u009b{\u0012?r\u0088\u00c7wn\u00de\u00cc\u00e9\u001c{\u00a7E\u00ce*i\u00ea";
                  k1 = "2\u0094\u0081m\u001e\u00c6K\u00b5\u00f0\u00f2\u00e5\u0087r\u0007q'\u0017\u00b6\u0082c\u008c\u0084\u00b8\bVs\u0087\u007f\u0086c\u00cb]\u0018\u008d\u0093\u0000\u00a6\u009b{\u0012?r\u0088\u00c7wn\u00de\u00cc\u00e9\u001c{\u00a7E\u00ce*i\u00ea"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void x(String[] var0) {
      s = var0;
   }

   public static String[] P() {
      return s;
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13823;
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
            throw new RuntimeException("su/catlean/w4", exception);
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
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/w4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 8249;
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
            throw new RuntimeException("su/catlean/w4", exception);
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
         throw new RuntimeException("su/catlean/w4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
