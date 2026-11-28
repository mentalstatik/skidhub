package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public enum nr {
   public static final nr NONE;
   public static final nr SILENT;
   public static final nr FORCE;
   private static Module[] P;

   private nr() {
   }

   @NotNull
   public static EnumEntries X() {
      return T;
   }

   static {
      long i1 = xf.a(2996860420926874469L, -1065688980461009484L, MethodHandles.lookup().lookupClass()).a(227019810169673L) ^ 11522174890689L;
      if (xm.a<"m">(4994756294827003269L, i1) != null) {
         xm.a<"m">(new Module[2], 5024056293956729214L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "\u00c52\u00f2\u00e4\u00883f'\b\u0093\u008c\u00a8\u00ebt\u007f\u00ce\u00f8\bl\u0001\u00c36mbvw";
      int l = "\u00c52\u00f2\u00e4\u00883f'\b\u0093\u008c\u00a8\u00ebt\u007f\u00ce\u00f8\bl\u0001\u00c36mbvw".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NONE = new nr();
            SILENT = new nr();
            FORCE = new nr();
            T = EnumEntriesKt.enumEntries(v);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void e(Module[] var0) {
      P = var0;
   }

   public static Module[] W() {
      return P;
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
