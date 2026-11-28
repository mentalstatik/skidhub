package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNamingStrategy;
import org.jetbrains.annotations.NotNull;

public final class ic {
   @NotNull
   private static final Json P;
   private static boolean v;
   private static final long a = xf.a(-9060565869279309379L, -8983514353434903873L, MethodHandles.lookup().lookupClass()).a(156012331705737L);
   private static final String b;

   @NotNull
   public static final Json K() {
      return P;
   }

   /** @deprecated */
   public static void t() {
   }

   private static final Unit o(JsonBuilder var0) {
      long i = a ^ 83147254518121L;
      Intrinsics.checkNotNullParameter(var0, b);
      var0.setIgnoreUnknownKeys(true);
      var0.setExplicitNulls(false);
      var0.setNamingStrategy(JsonNamingStrategy.Builtins.getSnakeCase());
      return Unit.INSTANCE;
   }

   static {
      long j = a ^ 109388195357348L;
      if (xm.a<"m">(-460061953596750962L, j)) {
         xm.a<"m">(true, -454778145469214944L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0015O\u00e4\u00d1i\u00dc\u009b\u00b9|\u0014\u00f6g\u00e1\u00c8\u0017\u00d1".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
      P = JsonKt.Json$default(null, ic::o, 1, null);
   }

   public static void w(boolean var0) {
      v = var0;
   }

   public static boolean l() {
      return v;
   }

   public static boolean L() {
      boolean flag = l();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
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
