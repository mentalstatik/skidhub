package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum h {
   public static final h NCP;
   public static final h VANILLA;
   public static final h STRICT_NCP;
   public static final h NCP_2;
   private static final h[] D;
   private static final EnumEntries Q;
   private static int[] N;

   private h() {
   }

   @NotNull
   public static EnumEntries o() {
      return Q;
   }

   private static final h[] n() {
      return new h[]{NCP, VANILLA, STRICT_NCP, NCP_2};
   }

   static {
      long l = xf.a(-6532725226736728599L, 7950827868102189402L, MethodHandles.lookup().lookupClass()).a(277687806177668L) ^ 127908688027206L;
      if (xm.a<"m">(-1484908724607323545L, l) == null) {
         xm.a<"m">(new int[4], -1574033241308763825L, l);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "\u00e0D\u00c4,AP\u00d4\f\bY\u009a^\u00ee\u00d7\u001a\u00aa\u0097";
      int k = "\u00e0D\u00c4,AP\u00d4\f\bY\u009a^\u00ee\u00d7\u001a\u00aa\u0097".length();
      char c0 = '\b';
      int i1 = -1;

      label32:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     NCP = new h();
                     VANILLA = new h();
                     STRICT_NCP = new h();
                     NCP_2 = new h();
                     D = n();
                     Q = EnumEntriesKt.enumEntries(D);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label32;
                  }

                  s = "F\u00f3\u0088\u0011\u00f7\u00fb\u00d4\u00ad\u00b4|U\u0013\u00ce\u00e1\u00ddR\b\u00ad\u00aa\u00be\u00c3\u00ba\u0010\u009eP";
                  k = "F\u00f3\u0088\u0011\u00f7\u00fb\u00d4\u00ad\u00b4|U\u0013\u00ce\u00e1\u00ddR\b\u00ad\u00aa\u00be\u00c3\u00ba\u0010\u009eP".length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void X(int[] var0) {
      N = var0;
   }

   public static int[] I() {
      return N;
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
