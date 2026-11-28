package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum vv {
   public static final vv NONE;
   public static final vv NORMAL;
   public static final vv SILENT;
   public static final vv INVENTORY;
   private static final vv[] P;
   private static final EnumEntries H;

   private vv() {
   }

   @NotNull
   public static EnumEntries v() {
      return H;
   }

   private static final vv[] X() {
      return new vv[]{NONE, NORMAL, SILENT, INVENTORY};
   }

   static {
      long l = xf.a(-1676376841919054413L, 4819434876971534924L, MethodHandles.lookup().lookupClass()).a(144883894087103L) ^ 29440475619004L;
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
      String s = "\u00e9jY\u0082n\u0083\u00030\u00bc\u00e5\u00da\u0012\u00f2y\u0080\u00aa\b\u0089\u0007\u00f1\u0082=\u0012PI";
      int k = "\u00e9jY\u0082n\u0083\u00030\u00bc\u00e5\u00da\u0012\u00f2y\u0080\u00aa\b\u0089\u0007\u00f1\u0082=\u0012PI".length();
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
                     NONE = new vv();
                     NORMAL = new vv();
                     SILENT = new vv();
                     INVENTORY = new vv();
                     P = X();
                     H = EnumEntriesKt.enumEntries(P);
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

                  s = "\u00fd\f4fE\u00fd\u008c\u00df\b\t\u0013\u008a\u0091\u00f0eS\u00df";
                  k = "\u00fd\f4fE\u00fd\u008c\u00df\b\t\u0013\u008a\u0091\u00f0eS\u00df".length();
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
