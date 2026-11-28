package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum ol {
   public static final ol GLOBAL;
   public static final ol LOCAL;
   public static final ol WHISPERS;
   public static final ol SILENT;
   private static final ol[] j;
   private static final EnumEntries x;

   private ol() {
   }

   @NotNull
   public static EnumEntries h() {
      return x;
   }

   private static final ol[] D() {
      return new ol[]{GLOBAL, LOCAL, WHISPERS, SILENT};
   }

   static {
      long l = xf.a(-5556756117247810219L, -2111794966771351502L, MethodHandles.lookup().lookupClass()).a(125333224670574L) ^ 62015017070216L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int jx = 0;
      String s = "\u00c8G\u0093\u00a8\u00ab\u009f2\u00aa\u0010\u00ee/\u0097\u00d6\u00ef\u00b0\u00c9\u00det\u001b\u00bc\u00a4\u00c8\u00d2\u001f\u0015";
      int k = "\u00c8G\u0093\u00a8\u00ab\u009f2\u00aa\u0010\u00ee/\u0097\u00d6\u00ef\u00b0\u00c9\u00det\u001b\u00bc\u00a4\u00c8\u00d2\u001f\u0015".length();
      char c0 = '\b';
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
                  astring[jx++] = s2;
                  if ((i1 += c0) >= k) {
                     GLOBAL = new ol();
                     LOCAL = new ol();
                     WHISPERS = new ol();
                     SILENT = new ol();
                     j = D();
                     x = EnumEntriesKt.enumEntries(j);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[jx++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "-\b\u00cd\u0092\u00d2\u00af\u009a\u0014\b<\u008bT\u0013\u00d7\u0085\u00e5\u00a5";
                  k = "-\b\u00cd\u0092\u00d2\u00af\u009a\u0014\b<\u008bT\u0013\u00d7\u0085\u00e5\u00a5".length();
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
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
