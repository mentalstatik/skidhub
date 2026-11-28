package su.catlean.model;

import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class iz {
   @NotNull
   private final Long2ByteOpenHashMap P;
   private int i;
   private static final long a = xf.a(1369222667370517019L, 5148400980296099283L, MethodHandles.lookup().lookupClass()).a(69334197069320L);
   private static final String b;

   public iz(@NotNull Long2ByteOpenHashMap var1, int var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, b);
      super();
      this.P = var1;
      this.i = var2;
   }

   @NotNull
   public final Long2ByteOpenHashMap F() {
      return this.P;
   }

   public final int k() {
      return this.i;
   }

   public final void W(int var1) {
      this.i = var1;
   }

   static {
      long ix = a ^ 80517978240314L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(ix >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(ix << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u00deJn\u00e0\u00f0dj\u0083".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
}
