package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum pf {
   @NotNull
   private final String c;
   @NotNull
   private final Map O;
   public static final pf EN;
   public static final pf RU;
   public static final pf PL;
   private static final pf[] o;
   private static final EnumEntries W;

   private pf(String var3, Map var4) {
      this.c = var3;
      this.O = var4;
   }

   @NotNull
   public final String G() {
      return this.c;
   }

   @NotNull
   public final Map d() {
      return this.O;
   }

   @NotNull
   public static EnumEntries b() {
      return W;
   }

   private static final pf[] s() {
      return new pf[]{EN, RU, PL};
   }

   static {
      long l = xf.a(695761252431671454L, -7147794565381456936L, MethodHandles.lookup().lookupClass()).a(161910052879524L) ^ 32647453773950L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j = 0;
      String s = "\u00c6\u00a5T\u00ac\u0010&\\'\b.\u0003\u00ce\u00ad\u0094\u00dfN\n\b:\u0002k\u00cd\u00efP\u00a1\u00ad\bh\u000f\u00f0\u00ce\u008b\u0010\u00e34";
      int k = "\u00c6\u00a5T\u00ac\u0010&\\'\b.\u0003\u00ce\u00ad\u0094\u00dfN\n\b:\u0002k\u00cd\u00efP\u00a1\u00ad\bh\u000f\u00f0\u00ce\u008b\u0010\u00e34"
         .length();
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     EN = new pf(astring[0], new LinkedHashMap());
                     RU = new pf(astring[1], new LinkedHashMap());
                     PL = new pf(astring[4], new LinkedHashMap());
                     o = s();
                     W = EnumEntriesKt.enumEntries(o);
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

                  s = "\u000e\u009c\u00ef\u00b0FF\u00fa\u00b2\b\u0084w\u00ee\u000f\u00cd\u0001\u00a1\t";
                  k = "\u000e\u009c\u00ef\u00b0FF\u00fa\u00b2\b\u0084w\u00ee\u000f\u00cd\u0001\u00a1\t".length();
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
