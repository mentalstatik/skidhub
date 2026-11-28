package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

public final class ym {
   private static int[] n;
   private static final long a = xf.a(-3182229398816403648L, -7326536992017223917L, MethodHandles.lookup().lookupClass()).a(48630394666670L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   @NotNull
   public static final List I(@NotNull LocalPlayer var0, long var1) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"t">(29869, 8946430135365500660L ^ var1));
      ItemStack[] aitemstack = new ItemStack[]{
         var0.getInventory().getItem(b<"y">(20052, 7833251795075792171L ^ var1)),
         var0.getInventory().getItem(b<"y">(26594, 3640167430562469017L ^ var1)),
         var0.getInventory().getItem(b<"y">(30706, 5867978447365391499L ^ var1)),
         var0.getInventory().getItem(b<"y">(10750, 3123106805107071618L ^ var1))
      };
      return CollectionsKt.listOf(aitemstack);
   }

   @NotNull
   public static final List R(@NotNull Player var0, long var1) {
      var1 = a ^ var1;
      int[] aint1 = xm.a<"m">(6335813478703653831L, var1);
      Intrinsics.checkNotNullParameter(var0, a<"t">(29869, 8946425358789997324L ^ var1));
      ItemStack[] aitemstack = new ItemStack[4];
      ItemStack itemstack1 = var0.getInventory().getItem(b<"y">(25220, 4066924995449019393L ^ var1));
      Intrinsics.checkNotNullExpressionValue(itemstack1, a<"t">(23494, 787112480208051297L ^ var1));
      aitemstack[0] = itemstack1;
      itemstack1 = var0.getInventory().getItem(b<"y">(22195, 8861062942083278899L ^ var1));
      Intrinsics.checkNotNullExpressionValue(itemstack1, a<"t">(2235, 8023509932992728859L ^ var1));
      aitemstack[1] = itemstack1;
      itemstack1 = var0.getInventory().getItem(b<"y">(20947, 3493139651393187669L ^ var1));
      Intrinsics.checkNotNullExpressionValue(itemstack1, a<"t">(2235, 8023509932992728859L ^ var1));
      aitemstack[2] = itemstack1;
      int[] aint = aint1;
      ItemStack itemstack = var0.getInventory().getItem(b<"y">(27400, 4721128562005661066L ^ var1));
      Intrinsics.checkNotNullExpressionValue(itemstack, a<"t">(2235, 8023509932992728859L ^ var1));
      aitemstack[3] = itemstack;
      List list = CollectionsKt.mutableListOf(aitemstack);
      if (aint == null) {
         int i = xm.a<"m">(6310364887946176728L, var1);
         xm.a<"m">(++i, 6313325087273705097L, var1);
      }

      return list;
   }

   @NotNull
   public static final List k(long var0, @NotNull LivingEntity var2) {
      var0 = a ^ var0;
      Intrinsics.checkNotNullParameter(var2, a<"t">(16253, 1776041508173998268L ^ var0));
      xm.a<"m">(543384427394970528L, var0);
      ItemStack[] aitemstack = new ItemStack[4];
      ItemStack itemstack1 = Items.AIR.getDefaultInstance();
      Intrinsics.checkNotNullExpressionValue(itemstack1, a<"t">(6995, 1261898871931292816L ^ var0));
      aitemstack[0] = itemstack1;
      itemstack1 = Items.AIR.getDefaultInstance();
      Intrinsics.checkNotNullExpressionValue(itemstack1, a<"t">(30604, 2387589802041745486L ^ var0));
      aitemstack[1] = itemstack1;

      try {
         ItemStack itemstack = Items.AIR.getDefaultInstance();
         Intrinsics.checkNotNullExpressionValue(itemstack, a<"t">(30604, 2387589802041745486L ^ var0));
         aitemstack[2] = itemstack;
         itemstack = Items.AIR.getDefaultInstance();
         Intrinsics.checkNotNullExpressionValue(itemstack, a<"t">(30604, 2387589802041745486L ^ var0));
         aitemstack[3] = itemstack;
         List list = CollectionsKt.mutableListOf(aitemstack);
         if (xm.a<"m">(508361587372372245L, var0) == 0) {
            xm.a<"m">(new int[4], 543251661499931762L, var0);
         }

         return list;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 444531512517098273L, var0);
      }
   }

   public static void H(int[] var0) {
      n = var0;
   }

   public static int[] R() {
      return n;
   }

   static {
      long l1 = a ^ 14224824957723L;
      int[] aint = new int[2];
      xm.a<"m">(aint, -1992232116888731742L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j1 = 0;
      String s1 = "\u0001\u009b\u00f2\u00ac\u00bd\u00e3\u00a8\u00dcb\u0003|\u0001u,\u00dd\u00df~e\u0084\u0007xT(\u001cjN\u00bf8\u00bdul-8\u0088#\u0004\u001f\u0086\f:(\u001e\u00dd\u00f8@\u00ef\t\u00d8\u00dc%\u00ae&\u0093\u00df\u009c\u00a7\u0083k\u0005\u00bda\u00ce\u00fd\u0004:\u00b3S\u00ac\u00a7\u0096x}\u001f\u00eb?7\u00cd\u00a3\u00aff\u00b2\u0010v\u0084\u00fd\u00a4g\u0083\u00d3s!\u00e9\u0092\u00dd\u00ca8\u009f&\u0018\u00a9C\u0019x+\u009f\u009f\u00f6\u00c6)\u0012\u009cY\u008c\u00cf\u00fej\u00e0]{v\u00c7\u00bc\u00c0";
      int k1 = "\u0001\u009b\u00f2\u00ac\u00bd\u00e3\u00a8\u00dcb\u0003|\u0001u,\u00dd\u00df~e\u0084\u0007xT(\u001cjN\u00bf8\u00bdul-8\u0088#\u0004\u001f\u0086\f:(\u001e\u00dd\u00f8@\u00ef\t\u00d8\u00dc%\u00ae&\u0093\u00df\u009c\u00a7\u0083k\u0005\u00bda\u00ce\u00fd\u0004:\u00b3S\u00ac\u00a7\u0096x}\u001f\u00eb?7\u00cd\u00a3\u00aff\u00b2\u0010v\u0084\u00fd\u00a4g\u0083\u00d3s!\u00e9\u0092\u00dd\u00ca8\u009f&\u0018\u00a9C\u0019x+\u009f\u009f\u00f6\u00c6)\u0012\u009cY\u008c\u00cf\u00fej\u00e0]{v\u00c7\u00bc\u00c0"
         .length();
      char c0 = '(';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[6];
                     g = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int j = 0;
                     String s = "\r\u00cb\u008ej\u00ecX\u00e8*z[\u00e1\u00d4As\u00c1Ct$'>I[\u00edB\u00fa4\u00b22\u00e9\u0019\u00d7\u00c1\u0010\u00f0\u00ce\u00d9\u00f0,\u008f\u0092\u00e2\u00d3vJ\\4I[";
                     int k = "\r\u00cb\u008ej\u00ecX\u00e8*z[\u00e1\u00d4As\u00c1Ct$'>I[\u00edB\u00fa4\u00b22\u00e9\u0019\u00d7\u00c1\u0010\u00f0\u00ce\u00d9\u00f0,\u008f\u0092\u00e2\u00d3vJ\\4I["
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "Y^\\X-\u000e\u0010\u00a6)\u0000\u00bb=pP\u00b8\u00b5";
                                 k = "Y^\\X-\u000e\u0010\u00a6)\u0000\u00bb=pP\u00b8\u00b5".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\n'\u0091_\u007f\u008e!\u00dd\u00c3\u00bf\u008f\u00f1\u0013\u00cd\u00e4\u00f6\u0095\u00d29~\u00af4\u00a6\u00c3~0\u0084}%\u00d9V\u0016\u0010M\u0013d\u00e2\u0099/\u0006\u00fc)I\u00b9\u009bf>1i";
                  k1 = "\n'\u0091_\u007f\u008e!\u00dd\u00c3\u00bf\u008f\u00f1\u0013\u00cd\u00e4\u00f6\u0095\u00d29~\u00af4\u00a6\u00c3~0\u0084}%\u00d9V\u0016\u0010M\u0013d\u00e2\u0099/\u0006\u00fc)I\u00b9\u009bf>1i"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 20742;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ym", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ym" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 26659;
      if (f[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ym", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ym" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
