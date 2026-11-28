package su.catlean.game;

import java.lang.invoke.MethodHandles;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.player.LocalPlayer;

public final class oy {
   private int k;
   private static int[] V;
   private static final long a = xf.a(-7022405261877258004L, 1288718967235051364L, MethodHandles.lookup().lookupClass()).a(39865323115790L);

   public oy(short var1, int var2, char var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 1711928576018L;
      super();
      this.n(j);
   }

   public final boolean z(byte param1, int param2, int param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oy.txt]
   }

   public final boolean A(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oy.txt]
   }

   public final void t(long param1, int param3, byte param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oy.txt]
   }

   public final void n(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 109623257096818L;

      int j;
      oy oy;
      label17: {
         try {
            oy = this;
            if (lz.B(i).player == null) {
               j = 0;
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8551538779401663863L, var1);
         }

         LocalPlayer localplayer = lz.B(i).player;
         Intrinsics.checkNotNull(localplayer);
         j = localplayer.tickCount;
      }

      oy.k = j;
   }

   public final int W(int var1, byte var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long j = i ^ 40478743409448L;
      return this.c(j);
   }

   private final int c(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oy.txt]
   }

   public static void x(int[] var0) {
      V = var0;
   }

   public static int[] t() {
      return V;
   }

   static {
      long i = a ^ 74465747417145L;
      if (xm.a<"m">(-1967742397567647174L, i) == null) {
         xm.a<"m">(new int[1], -1952692862737173896L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
