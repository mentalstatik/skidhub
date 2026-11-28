package su.catlean.world;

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
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class tq {
   private static final double u = 0.05;
   private static final double l = 0.95;
   private static final double N = 0.5;
   @NotNull
   private static final Map E;
   @NotNull
   private static final List x;
   private static String[] B;
   private static final long a = xf.a(-8687631643011838257L, 819839946326076638L, MethodHandles.lookup().lookupClass()).a(258928105374000L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public static final Map Q() {
      return E;
   }

   @NotNull
   public static final List l() {
      return x;
   }

   @Nullable
   public static final wv y(@NotNull Blink var0, long var1, @NotNull gr var3) {
      var1 = a ^ var1;
      long i = var1 ^ 118412904687422L;
      long j = var1 ^ 87577608109650L;
      Intrinsics.checkNotNullParameter(var0, a<"l">(21422, 1948768240699345313L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"l">(11316, 8261867992124978741L ^ var1));
      boolean flag = false;
      long k = lz.S();
      boolean flag1 = false;
      Pair pair = TuplesKt.to(k5.l(j, var3, T(var0, var3, false, false, b<"o">(790, 4125087106816317672L ^ var1), null, i)), lz.S() - k);
      wv wv = (wv)pair.component1();
      k = ((Number)pair.component2()).longValue();
      var0.D(k);
      return wv;
   }

   @Nullable
   public static final BlockHitResult c(@NotNull Blink param0, boolean param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   private static final List R(Blink var0, gr var1, boolean var2, boolean var3, long var4) {
      var4 = a ^ var4;
      long l2 = var4 ^ 98858196993504L;
      int i = (int)((var4 ^ 98858196993504L) >>> 32);
      int j = (int)((var4 ^ 98858196993504L) << 32 >>> 48);
      int k = (int)(l2 << 48 >>> 48);
      long lx = var4 ^ 72092135674449L;
      long i1 = var4 ^ 106980485506082L;
      BlockPos blockpos2 = BlockPos.containing((Position)lz.l(i1).getEyePosition());
      Intrinsics.checkNotNullExpressionValue(blockpos2, a<"l">(28695, 1695761485455616260L ^ var4));
      BlockPos blockpos1 = blockpos2;
      String[] astring1 = xm.a<"m">(6000416352548238809L, var4);
      Vec3 vec3 = u6.H.Q(lx, (Player)lz.l(i1), 1);
      String[] astring = astring1;
      int j1 = (int)((float)Math.ceil(var1.P()));
      IntRange intrange = new IntRange(blockpos1.getX() - j1, blockpos1.getX() + j1);
      IntRange intrange1 = new IntRange(blockpos1.getY() - j1, blockpos1.getY() + j1);
      IntRange intrange2 = new IntRange(blockpos1.getZ() - j1, blockpos1.getZ() + j1);
      Iterable iterable = intrange;
      boolean flag = false;
      Collection collection = new ArrayList();
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      label63:
      while (true) {
         Iterator iterator3 = iterator;

         label60:
         while (true) {
            if (iterator3.hasNext()) {
               int k1 = ((IntIterator)iterator).nextInt();
               int l1 = k1;
               boolean flag2 = false;
               Iterable iterable1 = intrange1;
               boolean flag3 = false;
               ArrayList arraylist1 = new ArrayList();
               if (var4 < 0L) {
                  return arraylist1;
               }

               blockpos2 = arraylist1;
               if (astring == null) {
                  break;
               }

               Object object = blockpos2;
               boolean flag4 = false;
               Iterator iterator1 = iterable1.iterator();

               while (iterator1.hasNext()) {
                  int i2 = ((IntIterator)iterator1).nextInt();
                  int j2 = i2;
                  boolean flag5 = false;
                  Iterable iterable2 = intrange2;
                  boolean flag6 = false;
                  var arraylist = new ArrayList();
                  boolean flag7 = false;
                  boolean flag8 = false;
                  iterator3 = iterable2.iterator();
                  if (astring == null) {
                     continue label60;
                  }

                  Iterator iterator2 = iterator3;

                  label52: {
                     while (iterator2.hasNext()) {
                        int k2 = ((IntIterator)iterator2).nextInt();
                        boolean flag9 = false;
                        boolean flag10 = false;
                        if (astring == null) {
                           break label52;
                        }

                        BlockPos blockpos = new BlockPos(l1, j2, k2);
                        wv wvx = t(var0, i, blockpos, (short)j, vec3, var1, k, var2, var3);
                        if (wvx != null) {
                           wv wvx = wvx;
                           boolean flag11 = false;
                           arraylist.add(wvx);
                        }

                        if (astring == null) {
                           break;
                        }
                     }

                     if (var4 > 0L) {
                     }
                  }

                  var iterable3 = arraylist;
                  CollectionsKt.addAll((Collection)object, iterable3);
                  if (astring == null) {
                     break;
                  }
               }

               var iterable4 = (Iterable & List)object;
               CollectionsKt.addAll(collection, iterable4);
               if (var4 > 0L && astring != null) {
                  continue label63;
               }
            }

            blockpos2 = collection;
            if (var4 >= 0L) {
            }
            break;
         }

         return (List)blockpos2;
      }
   }

   static List T(Blink var0, gr var1, boolean var2, boolean var3, int var4, Object var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 43588324959272L;
      String[] astring = xm.a<"m">(-8869130566381411722L, var6);

      int j;
      label37: {
         label36: {
            try {
               j = var4 & 2;
               if (astring == null) {
                  break label37;
               }

               if (j == 0) {
                  break label36;
               }
            } catch (NoSuchElementException nosuchelementexception1) {
               throw xm.a<"m">(nosuchelementexception1, -8882204757522417803L, var6);
            }

            var2 = false;
         }

         j = var4 & 4;
      }

      label27: {
         try {
            if (astring == null) {
               break label27;
            }

            if (j == 0) {
               return R(var0, var1, var2, (boolean)var3, i);
            }
         } catch (NoSuchElementException nosuchelementexception) {
            throw xm.a<"m">(nosuchelementexception, -8882204757522417803L, var6);
         }

         j = 0;
      }

      var3 = j;
      return R(var0, var1, var2, (boolean)var3, i);
   }

   @Nullable
   public static final wv t(
      @NotNull Blink param0,
      int param1,
      @NotNull BlockPos param2,
      short param3,
      @NotNull Vec3 param4,
      @NotNull gr param5,
      int param6,
      boolean param7,
      boolean param8
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   public static wv y(int var0, js var1, char var2, BlockPos var3, Vec3 var4, gr var5, boolean var6, boolean var7, int var8, int var9, Object var10) {
      long i = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var9 << 48 >>> 48) ^ a;
      long j1 = i ^ 103844722468411L;
      int j = (int)((i ^ 103844722468411L) >>> 32);
      int k = (int)((i ^ 103844722468411L) << 32 >>> 48);
      int lx = (int)(j1 << 48 >>> 48);
      String[] astring = xm.a<"m">(3503454690105447938L, i);

      int i1;
      label37: {
         label36: {
            try {
               i1 = var8 & b<"o">(19528, 3876352522845058936L ^ i);
               if (astring == null) {
                  break label37;
               }

               if (i1 == 0) {
                  break label36;
               }
            } catch (NoSuchElementException nosuchelementexception1) {
               throw xm.a<"m">(nosuchelementexception1, 3515147548135834369L, i);
            }

            var6 = false;
         }

         i1 = var8 & b<"o">(25060, 2079551553073339090L ^ i);
      }

      label27: {
         try {
            if (astring == null) {
               break label27;
            }

            if (i1 == 0) {
               return t(var1, j, var3, (short)k, var4, var5, lx, var6, (boolean)var7);
            }
         } catch (NoSuchElementException nosuchelementexception) {
            throw xm.a<"m">(nosuchelementexception, 3515147548135834369L, i);
         }

         i1 = 0;
      }

      var7 = i1;
      return t(var1, j, var3, (short)k, var4, var5, lx, var6, (boolean)var7);
   }

   @Nullable
   public static final BlockHitResult l(@NotNull BlockPos param0, char param1, char param2, int param3, @NotNull gr param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   public static BlockHitResult o(byte var0, BlockPos var1, gr var2, boolean var3, int var4, int var5, int var6, Object var7) {
      long i = ((long)var0 << 56 | (long)var5 << 32 >>> 8 | (long)var6 << 40 >>> 40) ^ a;
      long j1 = i ^ 2423942983908L;
      int j = (int)((i ^ 2423942983908L) >>> 48);
      int k = (int)((i ^ 2423942983908L) << 16 >>> 48);
      int lx = (int)(j1 << 32 >>> 32);
      String[] astring = xm.a<"m">(-84745423488509874L, i);

      int i1;
      label20: {
         try {
            i1 = var4 & 4;
            if (astring == null) {
               break label20;
            }

            if (i1 == 0) {
               return l(var1, (char)j, (char)k, lx, var2, (boolean)var3);
            }
         } catch (NoSuchElementException nosuchelementexception) {
            throw xm.a<"m">(nosuchelementexception, -106827363648467635L, i);
         }

         i1 = 0;
      }

      var3 = i1;
      return l(var1, (char)j, (char)k, lx, var2, (boolean)var3);
   }

   private static final BlockHitResult c(short param0, char param1, BlockPos param2, int param3, gr param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   private static final BlockHitResult v(BlockPos param0, gr param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   private static final boolean I(Vec3 param0, BlockPos param1, long param2, Vec3 param4, gr param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   public static final boolean w(@NotNull Blink param0, @NotNull BlockPos param1, boolean param2, @NotNull gr param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   public static final boolean L(short param0, short param1, int param2, @NotNull BlockPos param3, @NotNull Player param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tq.txt]
   }

   private static final Float a(BlockPos var0, Vec3 var1) {
      long i = a ^ 122511539056665L;
      long j = i ^ 30407348529335L;
      return kk.Q.E(j, new Vec3(var0.getX() + var1.x, var0.getY() + var1.y, var0.getZ() + var1.z));
   }

   private static final Float z(Function1 var0, Object var1) {
      return (Float)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 130778017581456L;
      String[] astring1 = new String[3];
      xm.a<"m">(astring1, -4926606405220222478L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/tq/1.txt>";
      int k1 = 2543 /* encrypted table #0, raw/blobs/tq/0.txt */;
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
                     c = new String[25];
                     g = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int j = 0;
                     String s = "\u00ed\u0092\u008c\u0086\u00f3\u00ae\u00b5\u00ed'*\u00ef3\u00ec\u009eA\u001a\u001b\u0013\n\u0091\f\t\u00ed\u00ea_\u00c04VoE\u0001\u0087\u007f\u00cfX\u00dbb\u00fbg\u00e6Y,m\u0082\u0090\u00fb\u0011:/I_\u0005\u00bd\u00cagpzS\u00f4\u001e\u0093i\u0087\u008d\u0002x\u00e0\u00a4\u00b2,y\u0007M\u00d9\u00a6\u00a8\u00d3\u009fO\u00aa\u00ebH\u00ffF\n~\"\u00c6bM'G\u00a3HH\u00a7";
                     int k = "\u00ed\u0092\u008c\u0086\u00f3\u00ae\u00b5\u00ed'*\u00ef3\u00ec\u009eA\u001a\u001b\u0013\n\u0091\f\t\u00ed\u00ea_\u00c04VoE\u0001\u0087\u007f\u00cfX\u00dbb\u00fbg\u00e6Y,m\u0082\u0090\u00fb\u0011:/I_\u0005\u00bd\u00cagpzS\u00f4\u001e\u0093i\u0087\u008d\u0002x\u00e0\u00a4\u00b2,y\u0007M\u00d9\u00a6\u00a8\u00d3\u009fO\u00aa\u00ebH\u00ffF\n~\"\u00c6bM'G\u00a3HH\u00a7"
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
                           long lx = j2;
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
                                    f = new Integer[14];
                                    Pair[] apair = new Pair[b<"o">(17623, 455173576963159073L ^ l1)];
                                    apair[0] = TuplesKt.to(new Vec3(0.5, 1.0, 0.5), true);
                                    apair[1] = TuplesKt.to(new Vec3(0.5, 0.0, 0.5), true);
                                    apair[2] = TuplesKt.to(new Vec3(0.5, 0.5, 0.0), true);
                                    apair[3] = TuplesKt.to(new Vec3(0.5, 0.5, 1.0), true);
                                    apair[4] = TuplesKt.to(new Vec3(0.0, 0.5, 0.5), true);
                                    apair[5] = TuplesKt.to(new Vec3(1.0, 0.5, 0.5), true);
                                    apair[b<"o">(26214, 9010283990878181021L ^ l1)] = TuplesKt.to(new Vec3(0.05, 0.05, 0.05), false);
                                    apair[b<"o">(32118, 4735958885397056903L ^ l1)] = TuplesKt.to(new Vec3(0.05, 0.05, 0.95), false);
                                    apair[b<"o">(16168, 6714230091895410645L ^ l1)] = TuplesKt.to(new Vec3(0.05, 0.95, 0.05), false);
                                    apair[b<"o">(3587, 2478727678137155324L ^ l1)] = TuplesKt.to(new Vec3(0.05, 0.95, 0.95), false);
                                    apair[b<"o">(18871, 1062920543880608073L ^ l1)] = TuplesKt.to(new Vec3(0.95, 0.05, 0.05), false);
                                    apair[b<"o">(31703, 8273760984446389027L ^ l1)] = TuplesKt.to(new Vec3(0.95, 0.05, 0.95), false);
                                    apair[b<"o">(22523, 5749496293822228227L ^ l1)] = TuplesKt.to(new Vec3(0.95, 0.95, 0.05), false);
                                    apair[b<"o">(8718, 5106240478516318971L ^ l1)] = TuplesKt.to(new Vec3(0.95, 0.95, 0.95), false);
                                    E = MapsKt.mapOf(apair);
                                    Vec3[] avec3 = new Vec3[b<"o">(12229, 6699098941753368373L ^ l1)];
                                    avec3[0] = new Vec3(0.51, 0.0, 0.49);
                                    avec3[1] = new Vec3(0.05, 0.0, 0.05);
                                    avec3[2] = new Vec3(0.05, 0.0, 0.95);
                                    avec3[3] = new Vec3(0.95, 0.0, 0.05);
                                    avec3[4] = new Vec3(0.95, 0.0, 0.95);
                                    avec3[5] = new Vec3(0.475, 0.0, 0.95);
                                    avec3[b<"o">(26214, 9010283990878181021L ^ l1)] = new Vec3(0.475, 0.0, 0.05);
                                    avec3[b<"o">(11738, 1632256543371894061L ^ l1)] = new Vec3(0.95, 0.0, 0.025);
                                    avec3[b<"o">(16168, 6714230091895410645L ^ l1)] = new Vec3(0.05, 0.0, 0.475);
                                    x = CollectionsKt.listOf(avec3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0004\u00da\u00a6W\u00d7uI\u009eb\u001b\u008bW\u00e8>\u009b_";
                                 k = "\u0004\u00da\u00a6W\u00d7uI\u009eb\u001b\u008bW\u00e8>\u009b_".length();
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

                  s1 = "\u0002\u0093J\u001c\u00ac{\u00f4\u0096\u00a1}9\u007f=\u00f2V\u00bc8\u008apj\u00a5@\u00f00\u00abr\u0088\u00f1{<\u0087\u00b6K\u0018I\u00862+\u00ae\u00b6\u00f1N\u00b1>\u00c1\u00af\u00b8\u0017\u0014\u008ef\u00d1\u00de\u0096\u00c2^gx\u001b\u0089\u00e0Y\u008dwr\u00fa\u00f6\u00cdv\u00ff\u0006\u00e7R";
                  k1 = "\u0002\u0093J\u001c\u00ac{\u00f4\u0096\u00a1}9\u007f=\u00f2V\u00bc8\u008apj\u00a5@\u00f00\u00abr\u0088\u00f1{<\u0087\u00b6K\u0018I\u00862+\u00ae\u00b6\u00f1N\u00b1>\u00c1\u00af\u00b8\u0017\u0014\u008ef\u00d1\u00de\u0096\u00c2^gx\u001b\u0089\u00e0Y\u008dwr\u00fa\u00f6\u00cdv\u00ff\u0006\u00e7R"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void n(String[] var0) {
      B = var0;
   }

   public static String[] C() {
      return B;
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 19231;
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
            throw new RuntimeException("su/catlean/tq", exception);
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
         throw new RuntimeException("su/catlean/tq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2794;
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
            throw new RuntimeException("su/catlean/tq", exception);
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
         throw new RuntimeException("su/catlean/tq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
