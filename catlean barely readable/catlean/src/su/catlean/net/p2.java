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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.model.types.op;

public final class p2 implements op {
   @NotNull
   public static final p2 N;
   private static int e;
   private static int C;
   private static int Q;
   private static final long a = xf.a(4158825465678902942L, 2733314902661867261L, MethodHandles.lookup().lookupClass()).a(16040160269650L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private p2() {
   }

   @Flow
   private final void Q(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final int i(@NotNull Item param1, int param2, int param3, boolean param4, char param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public static int K(p2 var0, long var1, Item var3, boolean var4, int var5, Object var6) {
      var1 = a ^ var1;
      long i1 = var1 ^ 101862911638351L;
      int i = (int)((var1 ^ 101862911638351L) >>> 32);
      int j = (int)((var1 ^ 101862911638351L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      String s = xm.a<"m">(-3635969960999273770L, var1);

      try {
         int l = var5 & 2;
         if (s == null) {
            return l;
         }

         if (l == 0) {
            return var0.i(var3, i, j, var4, (char)k);
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -3625737857114052042L, var1);
      }

      var4 = false;
      return var0.i(var3, i, j, var4, (char)k);
   }

   public final int N(@NotNull Item param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final int M(@NotNull w param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   @NotNull
   public final ga s(int param1, char param2, short param3, @NotNull w param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   @NotNull
   public final ga v(@NotNull w param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   @NotNull
   public final ga q(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      long l = var1 ^ 98678359238253L;
      int i = (int)((var1 ^ 98678359238253L) >>> 32);
      int j = (int)((var1 ^ 98678359238253L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, a<"e">(3616, 4834780223664114553L ^ var1));
      return this.s(i, (char)j, (short)k, p2::B);
   }

   @NotNull
   public final ga T(@NotNull Item[] var1, long var2) {
      var2 = a ^ var2;
      long l = var2 ^ 120547878850742L;
      int i = (int)((var2 ^ 120547878850742L) >>> 32);
      int j = (int)((var2 ^ 120547878850742L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"e">(16916, 6938725952530084248L ^ var2));
      return this.s(i, (char)j, (short)k, p2::L);
   }

   @NotNull
   public final ga U(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      long i = var1 ^ 132180740077292L;
      Intrinsics.checkNotNullParameter(var3, a<"e">(3616, 4834816520167688101L ^ var1));
      return this.v(p2::R, i);
   }

   @NotNull
   public final ga w(int var1, long var2, @NotNull Item[] var4) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = i ^ 43830867791897L;
      Intrinsics.checkNotNullParameter(var4, a<"e">(3616, 4834869186948358480L ^ i));
      return this.v(p2::a, j);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   @NotNull
   public final ga G(long var1, @NotNull List var3, short var4) {
      long i = (var1 << 16 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 97994924306634L;
      Intrinsics.checkNotNullParameter(var3, a<"e">(16233, 5578693058937616041L ^ i));
      Iterable iterable = var3;
      boolean flag = false;
      String s = xm.a<"m">(-3555783420388328965L, i);
      var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, b<"g">(28472, 6262102370239841813L ^ i)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      label22:
      while (true) {
         Object object1;
         if (iterator.hasNext()) {
            object1 = iterator.next();
         } else {
            object1 = arraylist;
            if (var4 <= 0) {
               return this.q(j, arraylist);
            }
         }

         do {
            Object object = object1;
            Block block = (Block)object;
            if (s == null) {
               return this.q(j, arraylist);
            }

            boolean flag2 = false;
            arraylist.add(block.asItem());
            if (s != null) {
               continue label22;
            }

            object1 = arraylist;
         } while (var4 > 0);

         return this.q(j, arraylist);
      }
   }

   @NotNull
   public final ga V(long var1, @NotNull Block[] var3) {
      var1 = a ^ var1;
      long i = var1 ^ 1035816923677L;
      Intrinsics.checkNotNullParameter(var3, a<"e">(16650, 4094584266968386074L ^ var1));
      boolean flag = false;
      String s1 = xm.a<"m">(896225124529699628L, var1);
      Block[] ablock = var3;
      Collection collection = new ArrayList(var3.length);
      boolean flag1 = false;
      int j = 0;
      String s = s1;
      int k = var3.length;

      while (true) {
         if (j < k) {
            Block block = ablock[j];
            collection1 = collection;
            if (s == null) {
               break;
            }

            boolean flag2 = false;
            collection.add(block.asItem());
            j++;
            if (s != null) {
               continue;
            }
         }

         collection1 = collection;
         if (var1 >= 0L) {
         }
         break;
      }

      return this.q(i, (List)collection1);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   @NotNull
   public final ga Y(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 10672642073976L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(16650, 4094551660920328611L ^ var2));
      Iterable iterable = var1;
      String s1 = xm.a<"m">(-7509418434556927851L, var2);
      boolean flag = false;
      String s = s1;
      var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, b<"g">(30161, 7642478584615257501L ^ var2)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      label22:
      while (true) {
         if (iterator.hasNext()) {
            s1 = (String)iterator.next();
         } else {
            s1 = arraylist;
            if (var2 > 0L) {
               return this.U(i, arraylist);
            }
         }

         do {
            Object object = s1;
            Block block = (Block)object;
            if (s == null) {
               return this.U(i, arraylist);
            }

            boolean flag2 = false;
            arraylist.add(block.asItem());
            if (s != null) {
               continue label22;
            }

            s1 = arraylist;
         } while (var2 <= 0L);

         return this.U(i, arraylist);
      }
   }

   @NotNull
   public final ga t(long var1, @NotNull Block[] var3) {
      var1 = a ^ var1;
      long i = var1 ^ 81061635365959L;
      Intrinsics.checkNotNullParameter(var3, a<"e">(16650, 4094481280192047260L ^ var1));
      String s1 = xm.a<"m">(-5839357043113731670L, var1);
      boolean flag = false;
      Block[] ablock = var3;
      Collection collection = new ArrayList(var3.length);
      boolean flag1 = false;
      String s = s1;
      int j = 0;
      int k = var3.length;

      while (true) {
         if (j < k) {
            Block block = ablock[j];
            collection1 = collection;
            if (s == null) {
               break;
            }

            boolean flag2 = false;
            collection.add(block.asItem());
            j++;
            if (s != null) {
               continue;
            }
         }

         collection1 = collection;
         if (var1 >= 0L) {
         }
         break;
      }

      return this.U(i, (List)collection1);
   }

   public final void O(short var1, int var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 21715702972856L;
      C = lz.l(j).getInventory().getSelectedSlot();
   }

   public final void q(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final void S(int var1, long var2, int var4) {
      long i = (var2 << 32 | (long)var4 << 32 >>> 32) ^ a;
      long j1 = i ^ 88214109736260L;
      int j = (int)((i ^ 88214109736260L) >>> 48);
      int k = (int)((i ^ 88214109736260L) << 16 >>> 32);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = i ^ 90318873843135L;
      this.O((short)j, k, l);
      this.T(var1, i1);
   }

   @NotNull
   public final ga i(@NotNull w param1, long param2, @NotNull uv param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final boolean F(@NotNull w param1, long param2, @NotNull uv param4, @NotNull Function0 param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final boolean T(@NotNull Item param1, @NotNull uv param2, @NotNull Function0 param3, int param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final void i(int param1, @NotNull uv param2, long param3, @NotNull Function0 param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final void g(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final void T(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final void V(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final int J(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   @NotNull
   public final ga w(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   @NotNull
   public final ga X(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   @NotNull
   public final ga C(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public final void E(int param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   public static void v(p2 var0, int var1, long var2, int var4, int var5, Object var6) {
      var2 = a ^ var2;
      long i = var2 ^ 110581845049314L;
      String s = xm.a<"m">(5442040169345006810L, var2);

      label21: {
         int j;
         label20: {
            try {
               j = var5 & 2;
               if (s == null) {
                  break label20;
               }

               if (j == 0) {
                  break label21;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, 5450121392346721338L, var2);
            }

            j = 1;
         }

         var4 = j;
      }

      var0.E(var1, i, var4);
   }

   public final void b(long var1, int var3) {
      var1 = a ^ var1;
      long i = var1 ^ 111042929447705L;
      long j = var1 ^ 89349160777922L;
      long k = var1 ^ 20557282259165L;
      long k1 = var1 ^ 107607700221069L;
      int l = (int)((var1 ^ 107607700221069L) >>> 32);
      int i1 = (int)((var1 ^ 107607700221069L) << 32 >>> 48);
      int j1 = (int)(k1 << 48 >>> 48);
      String s1 = xm.a<"m">(2611062342406853472L, var1);
      InvMove.R.f(true);
      String s = s1;

      label20: {
         try {
            if (s == null) {
               return;
            }

            if (var3 == -1) {
               break label20;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 2601076627558171520L, var1);
         }

         y6.V(j, var3, lz.l(i).getInventory().getSelectedSlot(), ContainerInput.SWAP, false, b<"g">(11089, 3004393044681959651L ^ var1), null);
         y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, b<"g">(5997, 3547145353903740124L ^ var1), null, k);
         Packet packet = (Packet)(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
         lh.r(l, packet, i1, j1);
         y6.V(j, var3, lz.l(i).getInventory().getSelectedSlot(), ContainerInput.SWAP, false, b<"g">(11089, 3004393044681959651L ^ var1), null);
      }

      InvMove.R.f(false);
   }

   public final void u(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   private static final boolean B(List var0, ItemStack var1) {
      long i = a ^ 134484864463958L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(21342, 1571411370278427957L ^ i));
      return var0.contains(var1.getItem());
   }

   private static final boolean L(Item[] var0, ItemStack var1) {
      long i = a ^ 80898847087557L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(21342, 1571463332797182630L ^ i));
      return ArraysKt.contains(var0, var1.getItem());
   }

   private static final boolean R(List var0, ItemStack var1) {
      long i = a ^ 33358386053298L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(21342, 1571371810805918161L ^ i));
      return var0.contains(var1.getItem());
   }

   private static final boolean a(Item[] var0, ItemStack var1) {
      long i = a ^ 51950594386261L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(16767, 5808259685258138138L ^ i));
      return ArraysKt.contains(var0, var1.getItem());
   }

   private static final boolean d(ItemStack param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p2.txt]
   }

   static {
      long l1 = a ^ 14603017489750L;
      xm.a<"m">(0, -5727776234623736784L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[21];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/p2/1.txt>";
      int k1 = 2562 /* encrypted table #0, raw/blobs/p2/0.txt */;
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
                     c = new String[21];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[15];
                     int j = 0;
                     String s = "5S6\u00cb\u00c2\u00d6\u00a2\u00f2\u00ba\u00ce\u008b\u0015\u00d6S\u00d0I\u0004\u00aa\u00df$\u00a2\u00ea%\u00f5\u00ed\u00d9=\u00c1\u0084\u0002\u00caU\u009c\u00f4\u0007w?\u0081\u0095\u00caRC\u00d0\u00e2\u00c9ZI\u00d1(\u0007\u00bd[V\u0006(\u00c3&\u00ebz\u00c7o<:\u001c\\\u00fa/\u0017\u0013N\u0015\u001b\u0019\u001ed$\u009f\"h\u00ee\u0094\u0085\u0084\u001a\u00b8\u0082\u0083U0y!$\u0013\u00a6\u0001\u0019\u0019%\u009c\u00a0\"@\u00f7\u00f4";
                     int k = "5S6\u00cb\u00c2\u00d6\u00a2\u00f2\u00ba\u00ce\u008b\u0015\u00d6S\u00d0I\u0004\u00aa\u00df$\u00a2\u00ea%\u00f5\u00ed\u00d9=\u00c1\u0084\u0002\u00caU\u009c\u00f4\u0007w?\u0081\u0095\u00caRC\u00d0\u00e2\u00c9ZI\u00d1(\u0007\u00bd[V\u0006(\u00c3&\u00ebz\u00c7o<:\u001c\\\u00fa/\u0017\u0013N\u0015\u001b\u0019\u001ed$\u009f\"h\u00ee\u0094\u0085\u0084\u001a\u00b8\u0082\u0083U0y!$\u0013\u00a6\u0001\u0019\u0019%\u009c\u00a0\"@\u00f7\u00f4"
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
                                    f = along;
                                    g = new Integer[15];
                                    N = new p2();
                                    e = -1;
                                    C = -1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d8\u000e\u00dc\u00b6^d%\u00bd\u008e\u0002\u00e4|[e\u00bb\u00fa";
                                 k = "\u00d8\u000e\u00dc\u00b6^d%\u00bd\u008e\u0002\u00e4|[e\u00bb\u00fa".length();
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

                  s1 = "\u001d\u0090Q3\u00b6\u00beS\u00cb\u008d|gV\u00f7\u0093fs\u00be\u00bc'\u00c23\u00c43\u0092\u00c8\u0015\"\u00dc>\u00b0T}\u0010y\u0006]\u00bcxV\u00d3\u00d2A+:\u00a1\n\u00ffTD";
                  k1 = "\u001d\u0090Q3\u00b6\u00beS\u00cb\u008d|gV\u00f7\u0093fs\u00be\u00bc'\u00c23\u00c43\u0092\u00c8\u0015\"\u00dc>\u00b0T}\u0010y\u0006]\u00bcxV\u00d3\u00d2A+:\u00a1\n\u00ffTD"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void O(int var0) {
      Q = var0;
   }

   public static int p() {
      return Q;
   }

   public static int I() {
      int i = p();

      try {
         return i == 0 ? 76 : 0;
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw a(nowhenbranchmatchedexception);
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1637;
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
            throw new RuntimeException("su/catlean/p2", exception);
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
         throw new RuntimeException("su/catlean/p2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9858;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/p2", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/p2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
