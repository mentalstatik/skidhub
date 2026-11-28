package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

enum s8 {
   @NotNull
   private final Identifier Q;
   @NotNull
   private final Identifier G;
   public static final s8 CONTAINER;
   public static final s8 NORMAL;
   public static final s8 ABSORBING;
   private static final s8[] d;
   private static final EnumEntries R;
   private static final long a = xf.a(-8475474035801424724L, 7728036294333805719L, MethodHandles.lookup().lookupClass()).a(8756834567208L);

   private s8(Identifier var3, Identifier var4) {
      this.Q = var3;
      this.G = var4;
   }

   @NotNull
   public final Identifier U(short var1, boolean var2, short var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;

      try {
         if (var2) {
            return this.G;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2398664104907023512L, i);
      }

      return this.Q;
   }

   @NotNull
   public static EnumEntries K() {
      return R;
   }

   private static final s8[] R() {
      return new s8[]{CONTAINER, NORMAL, ABSORBING};
   }

   static {
      long l = a ^ 33173768926677L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/s8/1.txt>";
      int k = 942 /* encrypted table #0, raw/blobs/s8/0.txt */;
      char c0 = 24;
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
                     String s3 = astring[8];
                     Identifier identifier = Identifier.withDefaultNamespace(astring[5]);
                     Intrinsics.checkNotNullExpressionValue(identifier, astring[1]);
                     Identifier identifier1 = Identifier.withDefaultNamespace(astring[0]);
                     Intrinsics.checkNotNullExpressionValue(identifier1, astring[2]);
                     CONTAINER = new s8(identifier, identifier1);
                     String s4 = astring[7];
                     identifier = Identifier.withDefaultNamespace(astring[10]);
                     Intrinsics.checkNotNullExpressionValue(identifier, astring[2]);
                     identifier1 = Identifier.withDefaultNamespace(astring[9]);
                     Intrinsics.checkNotNullExpressionValue(identifier1, astring[2]);
                     NORMAL = new s8(identifier, identifier1);
                     String s5 = astring[6];
                     identifier = Identifier.withDefaultNamespace(astring[4]);
                     Intrinsics.checkNotNullExpressionValue(identifier, astring[2]);
                     identifier1 = Identifier.withDefaultNamespace(astring[3]);
                     Intrinsics.checkNotNullExpressionValue(identifier1, astring[2]);
                     ABSORBING = new s8(identifier, identifier1);
                     d = R();
                     R = EnumEntriesKt.enumEntries(d);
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

                  s = "\u00bb\u00dc\u008c\u001c\u000f\u00a4_db\u00fd\u0082=\u0082\u008f\u008eI\u0010\u00bb\u00dc\u008c\u001c\u000f\u00a4_dy\u00f6\u00d9\u00f0\u0001\u001fB,";
                  k = "\u00bb\u00dc\u008c\u001c\u000f\u00a4_db\u00fd\u0082=\u0082\u008f\u008eI\u0010\u00bb\u00dc\u008c\u001c\u000f\u00a4_dy\u00f6\u00d9\u00f0\u0001\u001fB,"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
