package su.catlean.world;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;

public final class _l extends _w {
   @NotNull
   public static final _l P;
   private static final long g = xf.a(-2669324500541197206L, 7222909251347934860L, MethodHandles.lookup().lookupClass()).a(86772561110265L);
   private static final String D;

   private _l(long var1) {
      var1 = g ^ var1;
      long i = var1 ^ 17088301896143L;
      super(D, SubCategories.l(), i);
   }

   @Flow
   private final void s(PlayerUpdateEvent var1) {
      long i = g ^ 7225477338371L;
      long j = i ^ 41749464023298L;
      long k = i ^ 82864147906607L;
      this.e(k, (Player)lz.l(j));
   }

   static {
      long j = g ^ 140170753020951L;
      long k = j ^ 109209646566172L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u009f\u009a\u00ed\u0093\u00c5pB\u008e\u00f8;\u00116\u0094M\u00fa\u00a4".getBytes("ISO-8859-1"));
      String s = d(abyte).intern();
      byte b0 = -1;
      D = s;
      P = new _l(k);
   }

   private static String d(byte[] var0) {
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
