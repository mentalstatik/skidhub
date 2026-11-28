package su.catlean.module.world;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class PortalFinder extends Module {
   @NotNull
   public static final PortalFinder n;
   @NotNull
   private static final ii W;
   private static final long a = xf.a(-2734845738977317289L, -7762330485354503935L, MethodHandles.lookup().lookupClass()).a(6918080794800L);
   private static final String c;
   private static final long d;

   private PortalFinder(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 69480989822993L;
      super(c, SubCategories.H(), null, i, 4, null);
   }

   @Flow
   public final void y(@NotNull SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PortalFinder.txt]
   }

   @Flow
   public final void W(@NotNull PlayerUpdateEvent var1) {
      long i = a ^ 7465747286618L;
      long j = i ^ 133000051836673L;
      long k = i ^ 133883538416217L;
      Intrinsics.checkNotNullParameter(var1, "e");
      String s1 = xm.a<"m">(-3066159525395762226L, i);
      int i1 = (int)(lz.l(k).getX() - 2);
      String s = s1;
      int j1 = (int)(lz.l(k).getX() + 2);

      label57:
      while (true) {
         int k2 = i1;

         label55:
         while (k2 < j1) {
            int k1 = (int)(lz.l(k).getZ() - 2);
            int l1 = (int)(lz.l(k).getZ() + 2);

            label52:
            while (true) {
               int l2 = k1;

               label50:
               while (true) {
                  if (l2 >= l1) {
                     break label52;
                  }

                  int i2 = (int)(lz.l(k).getY() - 2);
                  k2 = (int)(lz.l(k).getY() + 2);
                  if (s == null) {
                     continue label55;
                  }

                  int j2 = k2;

                  while (i2 < j2) {
                     l2 = Intrinsics.areEqual(lz.M(j).getBlockState(BlockPos.containing(i1, i2, k1)).getBlock(), Blocks.NETHER_PORTAL);
                     if (s == null) {
                        continue label50;
                     }

                     try {
                        if (l2 != 0) {
                           W.l();
                        }
                     } catch (NumberFormatException numberformatexception) {
                        throw xm.a<"m">(numberformatexception, -3053687836759309746L, i);
                     }

                     i2++;
                     if (s == null) {
                        int l = xm.a<"m">(-3076572064480515577L, i);
                        xm.a<"m">(++l, -3079803705745449898L, i);
                        break;
                     }
                  }

                  k1++;
                  if (s == null) {
                     break label52;
                  }
                  break;
               }
            }

            i1++;
            if (s == null) {
               return;
            }
            continue label57;
         }

         return;
      }
   }

   static {
      long k1 = a ^ 27984565817096L;
      long l1 = k1 ^ 129818776927385L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(k1 << j1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      byte[] abyte2 = cipher2.doFinal("\u0093N\u008b\u00a8\u0080\u00ce\u00d2z\u0006\u00c29\u00b2\u00d8Eu\u0012".getBytes("ISO-8859-1"));
      String s = b(abyte2).intern();
      byte b0 = -1;
      c = s;
      Cipher cipher1;
      cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte3 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte3[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      long i1 = 4392241996363971692L;
      byte[] abyte1 = cipher1.doFinal(
         new byte[]{
            (byte)(i1 >>> 56), (byte)(i1 >>> 48), (byte)(i1 >>> 40), (byte)(i1 >>> 32), (byte)(i1 >>> 24), (byte)(i1 >>> 16), (byte)(i1 >>> 8), (byte)i1
         }
      );
      long i2 = (abyte1[0] & 255L) << 56
         | (abyte1[1] & 255L) << 48
         | (abyte1[2] & 255L) << 40
         | (abyte1[3] & 255L) << 32
         | (abyte1[4] & 255L) << 24
         | (abyte1[5] & 255L) << 16
         | (abyte1[6] & 255L) << 8
         | abyte1[7] & 255L;
      b0 = -1;
      long k = i2;
      Cipher cipher;
      cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte3 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte3[i] = (byte)(k1 << i * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      long j = -5212007727772601324L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
      );
      long j2 = (abyte[0] & 255L) << 56
         | (abyte[1] & 255L) << 48
         | (abyte[2] & 255L) << 40
         | (abyte[3] & 255L) << 32
         | (abyte[4] & 255L) << 24
         | (abyte[5] & 255L) << 16
         | (abyte[6] & 255L) << 8
         | abyte[7] & 255L;
      b0 = -1;
      d = j2;
      n = new PortalFinder(l1);
      W = new ii();
      W.k((int)k);
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
}
