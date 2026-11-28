package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.minecraft.ChatFormatting;
import org.jetbrains.annotations.NotNull;

public enum gi {
   @NotNull
   private final ChatFormatting b;
   public static final gi SUCCESS;
   public static final gi INFO;
   public static final gi WARNING;
   public static final gi ERROR;
   public static final gi ENABLED;
   public static final gi DISABLED;
   private static String T;
   private static final long a = xf.a(-8348985402655853062L, -9215459268634813630L, MethodHandles.lookup().lookupClass()).a(204448296709187L);
   private static final long d;

   private gi(ChatFormatting var3) {
      this.b = var3;
   }

   @NotNull
   public final ChatFormatting F() {
      return this.b;
   }

   @NotNull
   public static EnumEntries Q() {
      return c;
   }

   static {
      long j1 = a ^ 9574449818173L;
      long k1 = j1 ^ 78890775879363L;
      if (xm.a<"m">(-6921802086462578173L, j1) == null) {
         xm.a<"m">("scqqAc", -6978670105477062501L, j1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "\u00ebB\u0096\u0081p\u009bZO\b;\u008a\u00df\u00c2\u0012\u00b1\u00dc\u00a5\b\u00f0\u00e6\u00d2_\u00fc\u0017\u00af\u00b6\b6\u00a2\u0095p\u008c\u0004\u00a1/";
      int i1 = "\u00ebB\u0096\u0081p\u009bZO\b;\u008a\u00df\u00c2\u0012\u00b1\u00dc\u00a5\b\u00f0\u00e6\u00d2_\u00fc\u0017\u00af\u00b6\b6\u00a2\u0095p\u008c\u0004\u00a1/"
         .length();
      char c0 = '\b';
      int l1 = -1;

      label41:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((l1 += c0) >= i1) {
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -1947321581064952951L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long i2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     d = i2;
                     SUCCESS = new gi(ChatFormatting.GREEN);
                     INFO = new gi(ChatFormatting.AQUA);
                     WARNING = new gi(ChatFormatting.GOLD);
                     ERROR = new gi(ChatFormatting.RED);
                     ENABLED = new gi(ChatFormatting.DARK_GREEN);
                     DISABLED = new gi(ChatFormatting.DARK_RED);
                     c = EnumEntriesKt.enumEntries(x);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label41;
                  }

                  s = "OZ\u00b0\u0016]\u00c4\u0091\u00df\u0010\u0080\\f\u00a5\u00d5\\[\u00d9y\u008cs\u00fc^T1\u001f";
                  i1 = "OZ\u00b0\u0016]\u00c4\u0091\u00df\u0010\u0080\\f\u00a5\u00d5\\[\u00d9y\u008cs\u00fc^T1\u001f".length();
                  c0 = '\b';
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   public static void k(String var0) {
      T = var0;
   }

   public static String c() {
      return T;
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
