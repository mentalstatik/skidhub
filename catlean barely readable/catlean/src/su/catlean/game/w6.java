package su.catlean.game;

import java.lang.invoke.MethodHandles;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.ChatFormatting;

public final class w6 implements Runnable {
   final int p;
   final String N;
   private static final long a = xf.a(-3917007902236918290L, 2389695659859366879L, MethodHandles.lookup().lookupClass()).a(170588228436667L);
   private static final String b;

   public w6(int var1, String var2) {
      this.p = var1;
      this.N = var2;
   }

   @Override
   public final void run() {
      long i = a ^ 123547171534987L;
      long j = i ^ 3024205835271L;
      long k = i ^ 2075221485736L;
      long l = i ^ 47487187712492L;
      int j1 = xm.a<"m">(2097854454097990101L, i);
      Thread.sleep(this.p);
      int i1 = j1;
      boolean flag = false;

      try {
         Module _7 = ab.a;
         String s = ChatFormatting.WHITE.toString();
         ChatRelay ab = ab.a;
         String s1 = this.N;
         String s2 = ab.o(k, ab.a).name().toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(s2, b);
         da.T(_7, s + ab.x(ab, s1, s2, j), false, l, 2, null);
      } catch (Exception exception1) {
         exception1.printStackTrace();
      }

      try {
         if (xm.a<"m">(2028729775074486844L, i) == 0) {
            xm.a<"m">(++i1, 2050747150226519334L, i);
         }
      } catch (Exception exception) {
         throw xm.a<"m">(exception, 2065170430506562656L, i);
      }
   }

   static {
      long i = a ^ 49595619553701L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal(
         "\u00e0\u00d5\u00c2\u00fe\u0098io\u00bdiX\u008f=#\u00c1F\u00a2\u000fh`\u00ca\u00aa\u00a9\u0082\u00dc".getBytes("ISO-8859-1")
      );
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static Exception a(Exception var0) {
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
