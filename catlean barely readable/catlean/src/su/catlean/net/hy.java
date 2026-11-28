package su.catlean.net;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.mixin.accessors.ServerboundAttackPacketAccessor;

public final class hy {
   private static int I;
   private static final long a = xf.a(-2878155001517444819L, 9143241144664239039L, MethodHandles.lookup().lookupClass()).a(264622421531168L);
   private static final String b;

   public static final void g(@NotNull ServerboundAttackPacket var0, long var1, int var3) {
      var1 = a ^ var1;
      int k = xm.a<"m">(1250098939380932117L, var1);
      Intrinsics.checkNotNullParameter(var0, b);
      int i = k;
      ((ServerboundAttackPacketAccessor)var0).setEntityId(var3);
      if (i != 0) {
         int j = xm.a<"m">(1269558409638750085L, var1);
         xm.a<"m">(++j, 1254875585188108414L, var1);
      }
   }

   public static void k(int var0) {
      I = var0;
   }

   public static int M() {
      return I;
   }

   public static int z() {
      int i = M();

      try {
         return i == 0 ? 4 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j = a ^ 54211943237883L;
      if (xm.a<"m">(6382841285381904344L, j) != 0) {
         xm.a<"m">(87, 6378150613304552792L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0091\u00bc$l\u00a7\u00d6\u00e7\u001d".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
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
}
