package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum tr {
   public static final tr OFF;
   public static final tr NOTIFICATION;
   public static final tr CHAT;
   public static final tr BOTH;
   private static final tr[] a;
   private static final EnumEntries Q;

   private tr() {
   }

   @NotNull
   public static EnumEntries U() {
      return Q;
   }

   private static final tr[] J() {
      return new tr[]{OFF, NOTIFICATION, CHAT, BOTH};
   }

   static {
      long l = xf.a(-5699763051648385743L, -7408620844469090117L, MethodHandles.lookup().lookupClass()).a(245575061832242L) ^ 96533854084270L;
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
      String s = "\u00a9\u00c0Z\u00fd\u00c7\u0016Qu\u00bf\u0011G:\u00cc-]*\b\u00b8\u00c9L\u009b|\u00a9\u00a3\u00da";
      int k = "\u00a9\u00c0Z\u00fd\u00c7\u0016Qu\u00bf\u0011G:\u00cc-]*\b\u00b8\u00c9L\u009b|\u00a9\u00a3\u00da".length();
      char c0 = 16;
      int i1 = -1;

      label28:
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
                     OFF = new tr();
                     NOTIFICATION = new tr();
                     CHAT = new tr();
                     BOTH = new tr();
                     a = J();
                     Q = EnumEntriesKt.enumEntries(a);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "\u00a6\u00b3<1\u00ee\u0005\u000e \b\u008b>\u00a8\u0088\u00bf\u007f\u0093?";
                  k = "\u00a6\u00b3<1\u00ee\u0005\u000e \b\u008b>\u00a8\u0088\u00bf\u007f\u0093?".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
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
