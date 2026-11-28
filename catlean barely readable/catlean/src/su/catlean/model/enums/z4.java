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

public enum z4 {
   public static final z4 Packet;
   public static final z4 Motion;
   private static final z4[] V;
   private static final EnumEntries F;
   private static Module[] H;

   private z4() {
   }

   @NotNull
   public static EnumEntries m() {
      return F;
   }

   private static final z4[] I() {
      return new z4[]{Packet, Motion};
   }

   static {
      long i1 = xf.a(-5024726594790841240L, 1296110517578616302L, MethodHandles.lookup().lookupClass()).a(52797401402028L) ^ 113100391985216L;
      if (xm.a<"m">(-5464604947362647202L, i1) != null) {
         xm.a<"m">(new Module[1], -5416211560593963309L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "m\u0001R\u00c6\u00fa\u00e0\u00e9#\bo\u000e\u0089\u009fx<\bm";
      int l = "m\u0001R\u00c6\u00fa\u00e0\u00e9#\bo\u000e\u0089\u009fx<\bm".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Packet = new z4();
            Motion = new z4();
            V = I();
            F = EnumEntriesKt.enumEntries(V);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void m(Module[] var0) {
      H = var0;
   }

   public static Module[] E() {
      return H;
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
