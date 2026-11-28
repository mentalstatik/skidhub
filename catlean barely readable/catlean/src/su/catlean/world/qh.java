package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.annotation.ExcludeFlow;
import su.catlean.annotation.ExcludeIndy;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.model.lx;
import su.catlean.model.types.op;

@ExcludeFlow
@ExcludeIndy
public final class qh implements op {
   @NotNull
   public static final qh C;
   public static final double I = -1.0E-7;
   @NotNull
   private static final AtomicInteger k;
   @NotNull
   private static final lx h;
   @NotNull
   private static final VoxelShape M;
   @Nullable
   private static DamageSource U;
   private static boolean L;
   private static final long a = xf.a(3500494746027792098L, 1001925781362452908L, MethodHandles.lookup().lookupClass()).a(58556169970788L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private qh() {
   }

   public final boolean V() {
      return L;
   }

   public final void c(boolean var1) {
      L = var1;
   }

   @Flow
   private final void a(PostTasksProcessEvent var1) {
      k.incrementAndGet();
   }

   public final float k(@NotNull Vec3 param1, long param2, @NotNull Player param4, int param5, boolean param6, @NotNull List param7, @NotNull List param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   public static float A(qh var0, Vec3 var1, Player var2, int var3, long var4, boolean var6, List var7, List var8, int var9, Object var10) {
      var4 = a ^ var4;
      long i = var4 ^ 38917748207393L;
      long j = var4 ^ 83787155827963L;
      if ((var9 & 2) != 0) {
         var2 = (Player)lz.l(i);
      }

      if ((var9 & 4) != 0) {
         var3 = 0;
      }

      if ((var9 & b<"h">(25232, 6886341032103903505L ^ var4)) != 0) {
         var6 = false;
      }

      if ((var9 & b<"h">(24844, 8758668389992792716L ^ var4)) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      if ((var9 & b<"h">(18244, 5091833974317786311L ^ var4)) != 0) {
         var8 = CollectionsKt.emptyList();
      }

      return var0.k(var1, j, var2, var3, var6, var7, var8);
   }

   private final float x(Player param1, long param2, double param4, double param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   private final float O(Iterable var1) {
      float fx = 0.0F;
      boolean flag = false;

      for (Object object : var1) {
         ItemStack itemstack = (ItemStack)object;
         boolean flag1 = false;
         if (!itemstack.isEmpty()) {
            fx += 8.0F;
         }
      }

      return fx;
   }

   private final float l(double var1, double var3) {
      double d0 = (1.0 - var1) * var3;
      return (float)((d0 * d0 + d0) / 2.0 * 7.0 * 12.0 + 1.0);
   }

   private final float e(Vec3 param1, AABB param2, boolean param3, List param4, List param5, long param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   static float H(qh var0, Vec3 var1, AABB var2, boolean var3, long var4, List var6, List var7, int var8, Object var9) {
      var4 = a ^ var4;
      long i = var4 ^ 36347467536899L;
      if ((var8 & b<"h">(25232, 6886372134677346642L ^ var4)) != 0) {
         var6 = CollectionsKt.emptyList();
      }

      if ((var8 & b<"h">(24844, 8758786767305439951L ^ var4)) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      return var0.e(var1, var2, var3, var6, var7, i);
   }

   private final boolean r(double param1, double param3, double param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   private final Pair o(Vec3 var1, AABB var2, boolean var3, List var4, List var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 98564071749510L;
      double d0 = 1.0 / ((var2.maxX - var2.minX) * 2.0 + 1.0);
      double d1 = 1.0 / ((var2.maxZ - var2.minZ) * 2.0 + 1.0);
      double d2 = (1.0 - Math.floor(1.0 / d0) * d0) / 2.0;
      double d3 = (1.0 - Math.floor(1.0 / d1) * d1) / 2.0;
      int j = 0;
      int kx = 0;

      for (double d4 = 0.0; d4 <= 1.0; d4++) {
         for (double d5 = 0.0; d5 <= 1.0; d5++) {
            for (double d6 = 0.0; d6 <= 1.0; d6++) {
               double d7 = Mth.lerp(d4, var2.minX, var2.maxX);
               double d8 = Mth.lerp(d5, var2.minY, var2.maxY);
               double d9 = Mth.lerp(d6, var2.minZ, var2.maxZ);
               Vec3 vec3 = new Vec3(d7 + d2, d8, d9 + d3);

               try {
                  if (this.J(vec3, var1, var3, var4, var5, i) == null) {
                     j++;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -6479920189961436610L, var6);
               }

               kx++;
            }
         }
      }

      return new Pair<>(j, kx);
   }

   static Pair p(char var0, qh var1, Vec3 var2, AABB var3, boolean var4, List var5, int var6, List var7, int var8, short var9, Object var10) {
      long i = ((long)var0 << 48 | (long)var6 << 32 >>> 16 | (long)var9 << 48 >>> 48) ^ a;
      long j = i ^ 122175620078919L;
      if ((var8 & b<"h">(10432, 4879181954091566116L ^ i)) != 0) {
         var5 = CollectionsKt.emptyList();
      }

      if ((var8 & b<"h">(18407, 8059592010970147588L ^ i)) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      return var1.o(var2, var3, var4, var5, var7, j);
   }

   private final BlockHitResult q(
      iz param1, BlockPos param2, short param3, char param4, Vec3 param5, Vec3 param6, int param7, boolean param8, List param9, List param10
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   static BlockHitResult r(qh var0, iz var1, BlockPos var2, Vec3 var3, Vec3 var4, boolean var5, long var6, List var8, List var9, int var10, Object var11) {
      var6 = a ^ var6;
      long l = var6 ^ 110126534142688L;
      int i = (int)((var6 ^ 110126534142688L) >>> 48);
      int j = (int)((var6 ^ 110126534142688L) << 16 >>> 48);
      int kx = (int)(l << 32 >>> 32);
      if ((var10 & b<"h">(24844, 8758672193287870475L ^ var6)) != 0) {
         var5 = false;
      }

      return var0.q(var1, var2, (short)i, (char)j, var3, var4, kx, var5, var8, var9);
   }

   private final float O(byte param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   private final VoxelShape i(byte var1) {
      byte b0 = var1;

      VoxelShape voxelshape1;
      label31: {
         try {
            if (b0 == 1) {
               voxelshape1 = Shapes.empty();
               break label31;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw a(numberformatexception1);
         }

         try {
            if (b0 == 4) {
               voxelshape1 = M;
               break label31;
            }
         } catch (NumberFormatException numberformatexception) {
            throw a(numberformatexception);
         }

         voxelshape1 = Shapes.block();
      }

      VoxelShape voxelshape = voxelshape1;
      Intrinsics.checkNotNull(voxelshape);
      return voxelshape;
   }

   private final byte Z(Block var1, boolean var2) {
      try {
         if (var2) {
            return 1;
         }
      } catch (NumberFormatException numberformatexception1) {
         throw a(numberformatexception1);
      }

      try {
         if (Intrinsics.areEqual(var1, Blocks.ENDER_CHEST)) {
            return 4;
         }
      } catch (NumberFormatException numberformatexception2) {
         throw a(numberformatexception2);
      }

      try {
         return (byte)(var1.getExplosionResistance() >= 600.0F ? 3 : 2);
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private final iz P() {
      iz iz = (iz)h.get();
      int i = k.get();

      try {
         if (iz.k() != i) {
            iz.F().clear();
            iz.W(i);
         }
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }

      Intrinsics.checkNotNull(iz);
      return iz;
   }

   @Nullable
   public final BlockHitResult J(@NotNull Vec3 param1, @NotNull Vec3 param2, boolean param3, @NotNull List param4, @NotNull List param5, long param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   public static BlockHitResult e(qh var0, Vec3 var1, long var2, Vec3 var4, boolean var5, List var6, List var7, int var8, Object var9) {
      var2 = a ^ var2;
      long i = var2 ^ 17859283269818L;
      if ((var8 & 4) != 0) {
         var5 = false;
      }

      if ((var8 & b<"h">(25232, 6886351536920178792L ^ var2)) != 0) {
         var6 = CollectionsKt.emptyList();
      }

      if ((var8 & b<"h">(24844, 8758662265766491125L ^ var2)) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      return var0.J(var1, var4, var5, var6, var7, i);
   }

   public final boolean A(long param1, @NotNull Vec3 param3, @NotNull Vec3 param4, @NotNull List param5, @NotNull List param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   public static boolean v(qh var0, short var1, Vec3 var2, Vec3 var3, short var4, List var5, List var6, int var7, Object var8, int var9) {
      long i = ((long)var1 << 48 | (long)var4 << 48 >>> 16 | (long)var9 << 32 >>> 32) ^ a;
      long j = i ^ 73723298632321L;
      long kx = i ^ 9514849103966L;
      long k1 = i ^ 69488317184125L;
      int l = (int)((i ^ 69488317184125L) >>> 32);
      int i1 = (int)((i ^ 69488317184125L) << 32 >>> 48);
      int j1 = (int)(k1 << 48 >>> 48);
      if ((var7 & 2) != 0) {
         var3 = w4.W.Z(l, (short)i1, (short)j1, (Entity)lz.l(kx));
      }

      if ((var7 & 4) != 0) {
         var5 = CollectionsKt.emptyList();
      }

      if ((var7 & b<"h">(25232, 6886313259213643374L ^ i)) != 0) {
         var6 = CollectionsKt.emptyList();
      }

      return var0.A(j, var2, var3, var5, var6);
   }

   private final int D(long var1, Iterable var3) {
      var1 = a ^ var1;
      long i = var1 ^ 68730347675794L;
      int j = 0;
      boolean flag = false;

      for (Object object : var3) {
         ItemStack itemstack = (ItemStack)object;
         boolean flag1 = false;
         j += C.C(i, itemstack);
      }

      return j;
   }

   private final int C(long param1, ItemStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qh.txt]
   }

   @NotNull
   public final Difficulty q(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 133245564225290L;
      Difficulty difficulty = lz.M(i).getDifficulty();
      Intrinsics.checkNotNullExpressionValue(difficulty, a<"z">(25969, 1539774799954414451L ^ var1));
      return difficulty;
   }

   public static final AtomicInteger K() {
      return k;
   }

   static {
      long l1 = a ^ 37341571537028L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[19];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/qh/1.txt>";
      int k1 = 1853 /* encrypted table #0, raw/blobs/qh/0.txt */;
      char c0 = 16;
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
                     c = new String[19];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "\u00b0\u00dc|1\u0091\u00bc\u00c3\u00e1f\u00a9\u00a1\r\u00b2\u0095\u00cfC\u00f0\u00c9\u00bb\u00fbu\u00cb9\u00e3\u001b9\n\u0004o!\u00f0y";
                     int kx = "\u00b0\u00dc|1\u0091\u00bc\u00c3\u00e1f\u00a9\u00a1\r\u00b2\u0095\u00cfC\u00f0\u00c9\u00bb\u00fbu\u00cb9\u00e3\u001b9\n\u0004o!\u00f0y"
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
                                 if (b0 >= kx) {
                                    e = along;
                                    f = new Integer[6];
                                    C = new qh();
                                    k = new AtomicInteger();
                                    h = new lx();
                                    VoxelShape voxelshape = Block.column(14.0, 0.0, 14.0);
                                    Intrinsics.checkNotNullExpressionValue(voxelshape, a<"z">(19581, 238467902672716522L ^ l1));
                                    M = voxelshape;
                                    L = true;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "\u00aa\u00fb\u0086\u00b6\u00c5i\u0097w}\u0001,f\u00fa\u009dSp";
                                 kx = "\u00aa\u00fb\u0086\u00b6\u00c5i\u0097w}\u0001,f\u00fa\u009dSp".length();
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

                  s1 = ",:\u0005\u00818\u0000\u00fd\u00b6\u00a7Ty\u0080\u00d6=\u00de\u00ef/\u0017\u00fb\u0086+2\u0099B\u0006\u00f2&\u0004\u00c0!O1-\u0086\u00d4\n\u00ef\u00f6RS\u00fc\u00ae\u00fb\u00f8\u00d0\u001b^\u00e8\u0010\u001b\u008f\u001b\u0018\u00d8A\u00d2\u00d2\u00f3n\u00d0\u00f8\u0088\u001eu\u00c9";
                  k1 = ",:\u0005\u00818\u0000\u00fd\u00b6\u00a7Ty\u0080\u00d6=\u00de\u00ef/\u0017\u00fb\u0086+2\u0099B\u0006\u00f2&\u0004\u00c0!O1-\u0086\u00d4\n\u00ef\u00f6RS\u00fc\u00ae\u00fb\u00f8\u00d0\u001b^\u00e8\u0010\u001b\u008f\u001b\u0018\u00d8A\u00d2\u00d2\u00f3n\u00d0\u00f8\u0088\u001eu\u00c9"
                     .length();
                  c0 = '0';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31354;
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
            throw new RuntimeException("su/catlean/qh", exception);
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
         throw new RuntimeException("su/catlean/qh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 14981;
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
            throw new RuntimeException("su/catlean/qh", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = kx;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/qh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
