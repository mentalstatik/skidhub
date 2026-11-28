package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

public enum gz {
   @NotNull
   private final Item m;
   @NotNull
   private final Item d;
   @NotNull
   private final Item u;
   public static final gz SPEED;
   public static final gz STRENGTH;
   public static final gz FIRE_RESISTANCE;
   public static final gz INVISIBILITY;
   private static int F;

   private gz(Item var3, Item var4, Item var5) {
      this.m = var3;
      this.d = var4;
      this.u = var5;
   }

   @NotNull
   public final Item m() {
      return this.m;
   }

   @NotNull
   public final Item o() {
      return this.d;
   }

   @NotNull
   public final Item n() {
      return this.u;
   }

   @NotNull
   public static EnumEntries y() {
      return i;
   }

   static {
      long l = xf.a(3269252255167393813L, -3883699796289950858L, MethodHandles.lookup().lookupClass()).a(162872271492674L) ^ 8122119163137L;
      if (xm.a<"m">(7677714152271790674L, l) != 0) {
         xm.a<"m">(97, 7691865006155952993L, l);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte1[ix] = (byte)(l << ix * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/gz/1.txt>";
      int k = 832 /* encrypted table #0, raw/blobs/gz/0.txt */;
      char c0 = 24;
      int i1 = -1;

      label32:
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
                     String s3 = astring[10];
                     Item item = Items.SUGAR;
                     Intrinsics.checkNotNullExpressionValue(Items.SUGAR, astring[7]);
                     Item item1 = Items.AIR;
                     Intrinsics.checkNotNullExpressionValue(Items.AIR, astring[8]);
                     Item item2 = Items.GLOWSTONE_DUST;
                     Intrinsics.checkNotNullExpressionValue(Items.GLOWSTONE_DUST, astring[1]);
                     SPEED = new gz(item, item1, item2);
                     String s4 = astring[5];
                     item = Items.BLAZE_POWDER;
                     Intrinsics.checkNotNullExpressionValue(Items.BLAZE_POWDER, astring[3]);
                     item1 = Items.AIR;
                     Intrinsics.checkNotNullExpressionValue(Items.AIR, astring[9]);
                     item2 = Items.GLOWSTONE_DUST;
                     Intrinsics.checkNotNullExpressionValue(Items.GLOWSTONE_DUST, astring[6]);
                     STRENGTH = new gz(item, item1, item2);
                     String s5 = astring[13];
                     item = Items.MAGMA_CREAM;
                     Intrinsics.checkNotNullExpressionValue(Items.MAGMA_CREAM, astring[14]);
                     item1 = Items.AIR;
                     Intrinsics.checkNotNullExpressionValue(Items.AIR, astring[9]);
                     item2 = Items.REDSTONE;
                     Intrinsics.checkNotNullExpressionValue(Items.REDSTONE, astring[4]);
                     FIRE_RESISTANCE = new gz(item, item1, item2);
                     String s6 = astring[12];
                     item = Items.GOLDEN_CARROT;
                     Intrinsics.checkNotNullExpressionValue(Items.GOLDEN_CARROT, astring[11]);
                     item1 = Items.FERMENTED_SPIDER_EYE;
                     Intrinsics.checkNotNullExpressionValue(Items.FERMENTED_SPIDER_EYE, astring[0]);
                     item2 = Items.REDSTONE;
                     Intrinsics.checkNotNullExpressionValue(Items.REDSTONE, astring[2]);
                     INVISIBILITY = new gz(item, item1, item2);
                     i = EnumEntriesKt.enumEntries(X);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label32;
                  }

                  s = "k\u00fe/V\\\u0082N\u0084N\u001b`5\u00c5G\u00d1\u00b3\u001072\b \u00b6\u0097\u008c-\u008a\u00c0\u001b\u00ff\u009bXFw";
                  k = "k\u00fe/V\\\u0082N\u0084N\u001b`5\u00c5G\u00d1\u00b3\u001072\b \u00b6\u0097\u008c-\u008a\u00c0\u001b\u00ff\u009bXFw".length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void r(int var0) {
      F = var0;
   }

   public static int s() {
      return F;
   }

   public static int t() {
      int ix = s();

      try {
         return ix == 0 ? 93 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }
}
