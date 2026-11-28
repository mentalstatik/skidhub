package su.catlean.module.movement;

import com.google.common.collect.Queues;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.enums.i;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class Tower extends Module {
   @NotNull
   public static final Tower V;
   static final KProperty[] a;
   @NotNull
   private static final EnumSetting P;
   @NotNull
   private static final EnumSetting S;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final BoolSetting Z;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final ii O;
   @Nullable
   private static _8 X;
   private static int e;
   @Nullable
   private static v1 s;
   private static boolean j;
   @NotNull
   private static final ConcurrentLinkedQueue U;
   @NotNull
   private static final ConcurrentLinkedQueue J;
   @NotNull
   private static final ii C;
   @NotNull
   private static final BlockPos[] F;
   private static final long d = xf.a(-6229495681093516057L, -5304260084611054399L, MethodHandles.lookup().lookupClass()).a(169005351810743L);
   private static final String[] g;
   private static final String[] h;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] t;
   private static final Map v;

   private Tower(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 66407186531339L;
      super(b<"l">(20729, 1821396891616449811L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final lp H(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 101340327698933L;
      return (lp)P.p(this, jx, a[0]);
   }

   private final ib w(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 44257850539883L;
      return (ib)S.p(this, ix, a[1]);
   }

   private final boolean V(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 47710589127980L;
      return (Boolean)G.p(this, ix, a[2]);
   }

   private final boolean h(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 106282553269934L;
      return (Boolean)i.p(this, jx, a[3]);
   }

   private final boolean v(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 71606250773069L;
      return (Boolean)u.p(this, ix, a[4]);
   }

   private final boolean n(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 73659035136164L;
      return (Boolean)w.p(this, ix, a[5]);
   }

   private final boolean R(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ d;
      long jx = ix ^ 53545580753105L;
      return (Boolean)c.p(this, jx, a[c<"c">(23003, 2535044326932658291L ^ ix)]);
   }

   private final boolean U(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 25100612892122L;
      return (Boolean)Z.p(this, ix, a[c<"c">(21975, 1240479862810358113L ^ var1)]);
   }

   private final boolean T(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 86804740136899L;
      return (Boolean)n.p(this, ix, a[c<"c">(31015, 66831754793531287L ^ var1)]);
   }

   private final boolean A(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 131122211118598L;
      return (Boolean)W.p(this, ix, a[c<"c">(5836, 4928297995717073341L ^ var1)]);
   }

   private final boolean m(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 134120086108320L;
      return (Boolean)L.p(this, jx, a[c<"c">(32114, 4782106117755999419L ^ ix)]);
   }

   private final boolean c(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 127656754100957L;
      return (Boolean)B.p(this, ix, a[c<"c">(21955, 4241736741416009314L ^ var1)]);
   }

   private final boolean X(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 133357370604206L;
      return (Boolean)r.p(this, ix, a[c<"c">(6548, 9132846416881021527L ^ var1)]);
   }

   private final boolean a(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 46835310643695L;
      return (Boolean)o.p(this, ix, a[c<"c">(22229, 4473229917534916161L ^ var1)]);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      e = c<"c">(2755, 5247759835323671669L ^ ix);
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   @Flow(
      priority = -10
   )
   private final void D(PlayerUpdateEvent var1) {
      long ix = d ^ 61292546624775L;
      long jx = ix ^ 2820803923005L;
      this.k(jx);
   }

   private final void k(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private final boolean n(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private final void q(BlockHitResult param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private final _8 g(BlockPos param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private final boolean c(long param1, ItemStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private final int U(boolean param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   @Flow
   private final void o(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   @Flow
   private final void y(PostTasksProcessEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private final void H(boolean var1) {
      U.removeIf(Tower::r);
   }

   static void g(Tower var0, boolean var1, int var2, int var3, Object var4, short var5, char var6) {
      long ix = ((long)var3 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ d;
      byte b0 = xm.a<"m">(6087320097371130600L, ix);

      label31: {
         int l;
         label30: {
            try {
               l = var2 & 1;
               if (b0 == 0) {
                  break label30;
               }

               if (l == 0) {
                  break label31;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, 6095059164061127550L, ix);
            }

            l = 0;
         }

         var1 = l;
      }

      var0.H((boolean)var1);
      int k = b0;
      if (var5 >= 0) {
         if (b0 != 0) {
            return;
         }

         k = xm.a<"m">(6089117833430379466L, ix);
      }

      int jx = k;
      xm.a<"m">(++jx, 6093195135636397467L, ix);
   }

   private final void r() {
      U.removeIf(Tower::k);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   private final void j(long var1, int var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 88704978597383L;
      long jx = var1 ^ 12470449629699L;
      long k = var1 ^ 125199234889422L;
      long l = var1 ^ 23029311459103L;
      byte b0 = xm.a<"m">(-5120071349253446045L, var1);

      int k1;
      label61: {
         try {
            k1 = var3;
            if (b0 == 0) {
               break label61;
            }

            switch (var3) {
               case -2:
               case -1:
                  return;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception3) {
            throw xm.a<"m">(nowhenbranchmatchedexception3, -5179883562619715595L, var1);
         }

         k1 = on.U[this.w(k).ordinal()];
      }

      label65: {
         int l1;
         label49: {
            label48: {
               try {
                  l1 = b0;
                  if (var1 < 0L) {
                     break label49;
                  }

                  if (b0 == 0) {
                     break label48;
                  }

                  switch (k1) {
                     case 1:
                        break;
                     case 2:
                     default:
                        return;
                     case 3:
                        break label65;
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception2) {
                  throw xm.a<"m">(nowhenbranchmatchedexception2, -5179883562619715595L, var1);
               }

               k1 = var3;
            }

            l1 = lz.l(l).getInventory().getSelectedSlot();
         }

         boolean flag = true;
         ContainerInput containerinput = ContainerInput.SWAP;
         int i1 = l1;
         int j1 = k1;

         try {
            y6.Q(ix, j1, i1, containerinput, flag);
            if (var1 < 0L || b0 != 0) {
               return;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
            throw xm.a<"m">(nowhenbranchmatchedexception1, -5179883562619715595L, var1);
         }
      }

      try {
         p2.N.T(var3, jx);
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -5179883562619715595L, var1);
      }
   }

   private static final boolean d() {
      long ix = d ^ 75009318563754L;
      long jx = (ix ^ 109114100211936L) >>> 16;
      int k = (int)((ix ^ 109114100211936L) << 48 >>> 48);
      boolean flag = xm.a<"m">(5697759932672583842L, ix);

      try {
         boolean flag1 = V.h(jx, (short)k);
         if (flag) {
            return flag1;
         }

         if (!flag1) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5761794227051644958L, ix);
      }

      return false;
   }

   private static final Unit F(Ref.ObjectRef var0) {
      long ix = d ^ 127481784905963L;
      long jx = ix ^ 132324186951871L;
      V.q((BlockHitResult)var0.element, jx);
      return Unit.INSTANCE;
   }

   private static final Unit X(Ref.ObjectRef var0) {
      long ix = d ^ 95699450649560L;
      long jx = ix ^ 101847791270796L;
      V.q((BlockHitResult)var0.element, jx);
      return Unit.INSTANCE;
   }

   private static final Unit I(Ref.ObjectRef var0) {
      long ix = d ^ 77110166835266L;
      long jx = ix ^ 85251186749462L;
      V.q((BlockHitResult)var0.element, jx);
      return Unit.INSTANCE;
   }

   private static final Packet D(boolean var0, int var1) {
      long ix = d ^ 120308177507697L;
      long j1 = ix ^ 9043480232436L;
      int jx = (int)((ix ^ 9043480232436L) >>> 32);
      int k = (int)((ix ^ 9043480232436L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = ix ^ 19917480836326L;

      ServerboundUseItemPacket serverbounduseitempacket1;
      InteractionHand interactionhand;
      label17: {
         try {
            serverbounduseitempacket1 = new ServerboundUseItemPacket;
            serverbounduseitempacket = serverbounduseitempacket1;
            if (var0) {
               interactionhand = InteractionHand.MAIN_HAND;
               break label17;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, -779923173999512891L, ix);
         }

         interactionhand = InteractionHand.OFF_HAND;
      }

      serverbounduseitempacket./* $VF: Unable to resugar constructor */<init>(interactionhand, var1, kk.Q.C(i1), kk.Q.E(jx, (char)k, (char)l));
      return (Packet)serverbounduseitempacket1;
   }

   private static final Packet z(boolean var0, BlockHitResult var1, int var2) {
      long ix = d ^ 59451153376208L;

      ServerboundUseItemOnPacket serverbounduseitemonpacket;
      ServerboundUseItemOnPacket serverbounduseitemonpacket1;
      InteractionHand interactionhand;
      label17: {
         try {
            serverbounduseitemonpacket = new ServerboundUseItemOnPacket;
            serverbounduseitemonpacket1 = serverbounduseitemonpacket;
            if (var0) {
               interactionhand = InteractionHand.MAIN_HAND;
               break label17;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 255706238210671716L, ix);
         }

         interactionhand = InteractionHand.OFF_HAND;
      }

      serverbounduseitemonpacket1./* $VF: Unable to resugar constructor */<init>(interactionhand, var1, var2);
      return (Packet)serverbounduseitemonpacket;
   }

   private static final boolean u(ItemStack var0) {
      long ix = d ^ 60161806253640L;
      long jx = ix ^ 81436141928126L;
      Intrinsics.checkNotNullParameter(var0, b<"l">(3963, 3214120786716471861L ^ ix));
      return V.c(jx, var0);
   }

   private static final boolean l(ItemStack var0) {
      long ix = d ^ 56853210388654L;
      long jx = ix ^ 86940811548760L;
      Intrinsics.checkNotNullParameter(var0, b<"l">(8925, 9122944830631803207L ^ ix));
      return V.c(jx, var0);
   }

   private static final boolean g(Packet var0) {
      long ix = d ^ 22390685654574L;
      long jx = ix ^ 110043751650521L;
      Tower br = V;

      try {
         boolean flag = false;
         Intrinsics.checkNotNull(var0, b<"l">(16289, 2018218139926848166L ^ ix));
         var0.handle((PacketListener)lz.x(jx));
         Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }

      return true;
   }

   private static final boolean E(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean i(boolean param0, zx param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Tower.txt]
   }

   private static final boolean r(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean i(zx var0) {
      long ix = d ^ 56009815277960L;
      long jx = ix ^ 73360176548735L;
      Tower br = V;

      try {
         boolean flag = false;
         Packet packet = var0.x();
         Intrinsics.checkNotNull(packet, b<"l">(27891, 4108016640230764154L ^ ix));
         packet.handle((PacketListener)lz.x(jx));
         Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }

      return true;
   }

   private static final boolean k(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = d ^ 29510751171352L;
      long i2 = l1 ^ 130711099839635L;
      long j2 = l1 ^ 52033708458084L;
      long k2 = l1 ^ 101091726146561L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[56];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/Tower/2.txt>";
      int k1 = 8696 /* encrypted table #0, raw/blobs/Tower/0.txt */;
      char c0 = '(';
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     g = astring;
                     h = new String[56];
                     v = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[25];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/Tower/3.txt>";
                     int k = 726 /* encrypted table #1, raw/blobs/Tower/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    q = along;
                                    t = new Integer[25];
                                    KProperty[] akproperty = new KProperty[c<"c">(14496, 928703683581667929L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(25779, 5329157105608021121L ^ l1), b<"l">(27698, 8027564188578602010L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(3896, 2249141987148578620L ^ l1), b<"l">(31199, 3416813632417221059L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(32524, 6012723446467940108L ^ l1), b<"l">(10381, 4460501222879500471L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(16790, 1954084790163173760L ^ l1), b<"l">(3991, 5956809616287776697L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(23794, 206109750093016312L ^ l1), b<"l">(16393, 8523118052031393793L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(28136, 6725939347099868629L ^ l1), b<"l">(6350, 7901456935565568217L ^ l1), 0
                                    );
                                    akproperty[c<"c">(23003, 2534982596760144676L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(27901, 7592674058782170363L ^ l1), b<"l">(14516, 5691073144750344332L ^ l1), 0
                                    );
                                    akproperty[c<"c">(12123, 3748763273250176435L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(13719, 4048486700500977034L ^ l1), b<"l">(2348, 6739604128998996245L ^ l1), 0
                                    );
                                    akproperty[c<"c">(23792, 3175866516395822621L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(225, 3974796629695049950L ^ l1), b<"l">(4126, 40481391376048174L ^ l1), 0
                                    );
                                    akproperty[c<"c">(23731, 5803141868283760197L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(12395, 8614419166966939741L ^ l1), b<"l">(899, 2427496773676643222L ^ l1), 0
                                    );
                                    akproperty[c<"c">(13324, 183688125702694640L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(20045, 61363019619434077L ^ l1), b<"l">(11554, 2072508749950164265L ^ l1), 0
                                    );
                                    akproperty[c<"c">(4346, 26847612982444558L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(14850, 1374360111824669201L ^ l1), b<"l">(2666, 410870188122913375L ^ l1), 0
                                    );
                                    akproperty[c<"c">(9695, 6277428425231497011L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(748, 6754697310256902910L ^ l1), b<"l">(15465, 2910776965257301106L ^ l1), 0
                                    );
                                    akproperty[c<"c">(16117, 7366492870778383362L ^ l1)] = new PropertyReference1Impl(
                                       Tower.class, b<"l">(4183, 2150120453584527484L ^ l1), b<"l">(32440, 7282935551839817393L ^ l1), 0
                                    );
                                    a = akproperty;
                                    V = new Tower(i2);
                                    P = SettingFactory.P(V, b<"l">(2285, 1423395927804164348L ^ l1), lp.GRIM, j2, null, null, c<"c">(9695, 6277428425231497011L ^ l1), null);
                                    S = SettingFactory.P(
                                       V,
                                       b<"l">(6061, 8104091687717971882L ^ l1),
                                       su.catlean.model.enums.ib.Silent,
                                       j2,
                                       null,
                                       null,
                                       c<"c">(9695, 6277428425231497011L ^ l1),
                                       null
                                    );
                                    G = SettingFactory.r(V, b<"l">(18096, 4711943041307276942L ^ l1), true, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    i = SettingFactory.r(V, b<"l">(5852, 7015392353152935670L ^ l1), false, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    u = SettingFactory.r(V, b<"l">(18978, 8372243040879999546L ^ l1), false, null, Tower::d, 4, k2, null);
                                    w = SettingFactory.r(V, b<"l">(25433, 6566619557241017175L ^ l1), true, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    c = SettingFactory.r(V, b<"l">(17458, 3548536619196576795L ^ l1), true, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    Z = SettingFactory.r(V, b<"l">(12976, 8271205776623731381L ^ l1), false, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    n = SettingFactory.r(V, b<"l">(30168, 1066548080129328578L ^ l1), true, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    W = SettingFactory.r(V, b<"l">(5509, 5423736891385947562L ^ l1), false, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    L = SettingFactory.r(V, b<"l">(21765, 6221977970412020996L ^ l1), false, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    B = SettingFactory.r(V, b<"l">(23242, 4557471465269455613L ^ l1), false, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    r = SettingFactory.r(V, b<"l">(1421, 8999340142688417153L ^ l1), true, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    o = SettingFactory.r(V, b<"l">(21653, 4180917771273954465L ^ l1), false, null, null, c<"c">(9695, 6277428425231497011L ^ l1), k2, null);
                                    O = new ii();
                                    long i3 = 8739146026016040360L ^ l1;
                                    ConcurrentLinkedQueue concurrentlinkedqueue = Queues.newConcurrentLinkedQueue();
                                    Intrinsics.checkNotNullExpressionValue(concurrentlinkedqueue, b<"l">(26030, 301958967445214636L ^ l1));
                                    U = concurrentlinkedqueue;
                                    ConcurrentLinkedQueue concurrentlinkedqueue1 = Queues.newConcurrentLinkedQueue();
                                    Intrinsics.checkNotNullExpressionValue(concurrentlinkedqueue1, b<"l">(12259, 8138630523426152415L ^ l1));
                                    J = concurrentlinkedqueue1;
                                    C = new ii();
                                    BlockPos[] ablockpos = new BlockPos[c<"c">(14171, i3)];
                                    ablockpos[0] = new BlockPos(0, 0, 0);
                                    ablockpos[1] = new BlockPos(-1, 0, 0);
                                    ablockpos[2] = new BlockPos(1, 0, 0);
                                    ablockpos[3] = new BlockPos(0, 0, 1);
                                    ablockpos[4] = new BlockPos(0, 0, -1);
                                    ablockpos[5] = new BlockPos(c<"c">(26610, 5707668452381570332L ^ l1), 0, 0);
                                    ablockpos[c<"c">(23003, 2534982596760144676L ^ l1)] = new BlockPos(2, 0, 0);
                                    ablockpos[c<"c">(12123, 3748763273250176435L ^ l1)] = new BlockPos(0, 0, 2);
                                    ablockpos[c<"c">(23792, 3175866516395822621L ^ l1)] = new BlockPos(0, 0, c<"c">(26610, 5707668452381570332L ^ l1));
                                    ablockpos[c<"c">(5836, 4928287401532605501L ^ l1)] = new BlockPos(0, -1, 0);
                                    ablockpos[c<"c">(13324, 183688125702694640L ^ l1)] = new BlockPos(1, -1, 0);
                                    ablockpos[c<"c">(4346, 26847612982444558L ^ l1)] = new BlockPos(-1, -1, 0);
                                    ablockpos[c<"c">(9695, 6277428425231497011L ^ l1)] = new BlockPos(0, -1, 1);
                                    ablockpos[c<"c">(16117, 7366492870778383362L ^ l1)] = new BlockPos(0, -1, -1);
                                    F = ablockpos;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00d65(\u0082m\u00d8\u0015O\u00d3H(\u00e6e\u00bf\u0004\u00c3";
                                 k = "\u00d65(\u0082m\u00d8\u0015O\u00d3H(\u00e6e\u00bf\u0004\u00c3".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "\u00e2\u00e1\u0080nbY\u0001\u0007\u00c7%\u001e-\u0006\u009dc\u00a0\u00e3I\u00fd\u00e8\u00e0\u009a\u00bc+\u00bcdNzI\u00c0\u0016+0{\u00e6,\u001e\u00c9\u0003\u00f5\u00d6\u00e1\u0085d\u00ae\u00d4\u00a5\u00f4\u00f4\u0094\u00f5\u00ab/\u00f9\u00aa\u0085\u0016\u0003\u00afk\u008a\u00f030\u0005\u00d0u\b)y\u00aa\u00da\u00d4\u00c8\u0091\u00bd\u00d2\u00fb\u009b\u00b3G";
                  k1 = "\u00e2\u00e1\u0080nbY\u0001\u0007\u00c7%\u001e-\u0006\u009dc\u00a0\u00e3I\u00fd\u00e8\u00e0\u009a\u00bc+\u00bcdNzI\u00c0\u0016+0{\u00e6,\u001e\u00c9\u0003\u00f5\u00d6\u00e1\u0085d\u00ae\u00d4\u00a5\u00f4\u00f4\u0094\u00f5\u00ab/\u00f9\u00aa\u0085\u0016\u0003\u00afk\u008a\u00f030\u0005\u00d0u\b)y\u00aa\u00da\u00d4\u00c8\u0091\u00bd\u00d2\u00fb\u009b\u00b3G"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            l3 = 0;
         }
      }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25213;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])p.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/br", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/br" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 157;
      if (t[ix] == null) {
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
         long jx = q[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])v.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/br", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         t[ix] = k;
      }

      return t[ix];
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
         throw new RuntimeException("su/catlean/br" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
