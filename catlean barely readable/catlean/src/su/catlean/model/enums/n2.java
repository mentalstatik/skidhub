package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum n2 {
   public static final n2 OFF;
   public static final n2 CRYSTAL;
   public static final n2 GAPPLE;
   private static final n2[] j;
   private static final EnumEntries k;

   private n2() {
   }

   @NotNull
   public static EnumEntries E() {
      return k;
   }

   private static final n2[] B() {
      return new n2[]{OFF, CRYSTAL, GAPPLE};
   }

   static {
      long i1 = xf.a(2620306737047750006L, -6280388271678442954L, MethodHandles.lookup().lookupClass()).a(278140505367778L) ^ 40326318560849L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int kx = 0;
      String s = "~iH\u00b1dC\u00b1\u0000\bU5m\u009f\u00aa.*\u0000\bD\u00e4`B\u00b7\u00c2}\u0001";
      int l = "~iH\u00b1dC\u00b1\u0000\bU5m\u009f\u00aa.*\u0000\bD\u00e4`B\u00b7\u00c2}\u0001".length();
      char c0 = '\b';
      int jx = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++jx, jx + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[kx++] = s1;
         if ((jx += c0) >= l) {
            OFF = new n2();
            CRYSTAL = new n2();
            GAPPLE = new n2();
            j = B();
            k = EnumEntriesKt.enumEntries(j);
            return;
         }

         c0 = s.charAt(jx);
      }
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }
}
