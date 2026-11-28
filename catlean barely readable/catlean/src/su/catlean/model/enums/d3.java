package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum d3 {
   public static final d3 Entity;
   public static final d3 ScoreBoard;
   public static final d3 PlayerList;
   private static final d3[] J;
   private static final EnumEntries Z;

   private d3() {
   }

   @NotNull
   public static EnumEntries Z() {
      return Z;
   }

   private static final d3[] t() {
      return new d3[]{Entity, ScoreBoard, PlayerList};
   }

   static {
      long i1 = xf.a(5285891768828942538L, 6989486644593725120L, MethodHandles.lookup().lookupClass()).a(202395726825882L) ^ 85031773913019L;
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
      String s = "\u00b1\u0006\u00d5\u00b4;\u00eb\u001b\u0089\u0011\u0004N\u00071V\u00e2\u00fd\u0010\u000f\u0083\u008f\u00a3D\u00fa\u00bb\u00ba\u00c5\u00c0\u008a\u00f7\u00db\u00bf\u0002\u00f5\bl\u000e\u00e9\u00b9\u00da\u00fe3z";
      int l = "\u00b1\u0006\u00d5\u00b4;\u00eb\u001b\u0089\u0011\u0004N\u00071V\u00e2\u00fd\u0010\u000f\u0083\u008f\u00a3D\u00fa\u00bb\u00ba\u00c5\u00c0\u008a\u00f7\u00db\u00bf\u0002\u00f5\bl\u000e\u00e9\u00b9\u00da\u00fe3z"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Entity = new d3();
            ScoreBoard = new d3();
            PlayerList = new d3();
            J = t();
            Z = EnumEntriesKt.enumEntries(J);
            return;
         }

         c0 = s.charAt(j);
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
