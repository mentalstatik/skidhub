package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum ib {
   public static final ib Normal;
   public static final ib Silent;
   public static final ib Inventory;
   public static final ib None;
   private static final ib[] P;
   private static final EnumEntries v;

   private ib() {
   }

   @NotNull
   public static EnumEntries U() {
      return v;
   }

   private static final ib[] C() {
      return new ib[]{Normal, Silent, Inventory, None};
   }

   static {
      long l = xf.a(-7283901657196627346L, 485278229617655744L, MethodHandles.lookup().lookupClass()).a(108617822657247L) ^ 20098007672764L;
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
      String s = "\u0007\u00b3\u00d4\u00f0\u00c6D\u0083\u0099p\u00f8\u001e&\u00b7\u00f3m\u0086\b\u00fc(b\u00a1&\\\u00ba\u0090";
      int k = "\u0007\u00b3\u00d4\u00f0\u00c6D\u0083\u0099p\u00f8\u001e&\u00b7\u00f3m\u0086\b\u00fc(b\u00a1&\\\u00ba\u0090".length();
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
                     Normal = new ib();
                     Silent = new ib();
                     Inventory = new ib();
                     None = new ib();
                     P = C();
                     v = EnumEntriesKt.enumEntries(P);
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

                  s = "\u008by[4\u00a7\u00fc\u00f7\u00b8\bEp\u009f\u00ed\u0001P\\\u0087";
                  k = "\u008by[4\u00a7\u00fc\u00f7\u00b8\bEp\u009f\u00ed\u0001P\\\u0087".length();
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
