package su.catlean.setting;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class CallbackPayload {
   @NotNull
   private final Function0 l;
   private static String[] x;
   private static final long a = xf.a(5612328730282289145L, -6373222819639109464L, MethodHandles.lookup().lookupClass()).a(281396977134571L);
   private static final String b;

   public CallbackPayload(long var1, @NotNull Function0 var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b);
      super();
      this.l = var3;
   }

   @NotNull
   public final Function0 m() {
      return this.l;
   }

   public static void R(String[] var0) {
      x = var0;
   }

   public static String[] B() {
      return x;
   }

   static {
      long j = a ^ 27875476661988L;
      if (xm.a<"m">(-5187402841471728696L, j) == null) {
         xm.a<"m">(new String[3], -5154154791638130144L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("<>\u00ef\u00d5\u009b\u009f\u001d\u008d".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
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
}
