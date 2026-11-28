package su.catlean.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.NotNull;

public final class sh {
   private static boolean u;
   private static final long a = xf.a(-187862865648983224L, 5200430842071759676L, MethodHandles.lookup().lookupClass()).a(98729937351313L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static final boolean S(@NotNull ItemStack var0, long var1, @NotNull ResourceKey var3) {
      var1 = a ^ var1;
      long i = var1 ^ 49328493286498L;
      Intrinsics.checkNotNullParameter(var0, a<"b">(8756, 9162845813295031004L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"b">(2575, 579477925259741924L ^ var1));
      return EnchantmentHelper.getEnchantmentsForCrafting(var0).keySet().contains(lz.M(i).registryAccess().get(var3).get());
   }

   public static final int H(@NotNull ItemStack var0, @NotNull ResourceKey var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 9882927432589L;
      Intrinsics.checkNotNullParameter(var0, a<"b">(31351, 1947129475265932657L ^ var2));
      Intrinsics.checkNotNullParameter(var1, a<"b">(6498, 2506059736055795303L ^ var2));
      return EnchantmentHelper.getItemEnchantmentLevel((Holder)lz.M(i).registryAccess().get(var1).get(), (ItemInstance)var0);
   }

   public static void i(boolean var0) {
      u = var0;
   }

   public static boolean o() {
      return u;
   }

   public static boolean X() {
      boolean flag = o();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l = a ^ 12405284776651L;
      xm.a<"m">(false, -8076400184414297082L, l);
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
      String s = "\u00f9\u00e8\u00c9tP\u00a1\u0088\u0095\u00b2\u0005\u00a9\u0004\u000e\u00f2\u008e\u00cd<J\u00e8OV\u0019\u00aa\u007f \u00c9\u00d5\u00f2\u00bf\u00cd`{\u00a5\u0093\\\u00b3#o\u001eZ*Z\u00b1b\u0011/\u00c68\u00db\u00ef\u00b6\u00d1\u0085\u00f5\u0084\u00eb ";
      int k = "\u00f9\u00e8\u00c9tP\u00a1\u0088\u0095\u00b2\u0005\u00a9\u0004\u000e\u00f2\u008e\u00cd<J\u00e8OV\u0019\u00aa\u007f \u00c9\u00d5\u00f2\u00bf\u00cd`{\u00a5\u0093\\\u00b3#o\u001eZ*Z\u00b1b\u0011/\u00c68\u00db\u00ef\u00b6\u00d1\u0085\u00f5\u0084\u00eb "
         .length();
      char c0 = 24;
      int i1 = -1;

      label27:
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
                     b = astring;
                     c = new String[4];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u0082\u0006\u00bad\u0091\u0000\u009e/\u0018\u00e0\u00fe\u00d2\u00a7R\u0090\u001f\u0010\u00ed(\u00dfi\u00dc_\u008ft\u008a\u00a2\u00f1\u00d8\u0005I\u00c3\u00f7";
                  k = "\u0082\u0006\u00bad\u0091\u0000\u009e/\u0018\u00e0\u00fe\u00d2\u00a7R\u0090\u001f\u0010\u00ed(\u00dfi\u00dc_\u008ft\u008a\u00a2\u00f1\u00d8\u0005I\u00c3\u00f7"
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 18420;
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
            throw new RuntimeException("su/catlean/sh", exception);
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
         throw new RuntimeException("su/catlean/sh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
