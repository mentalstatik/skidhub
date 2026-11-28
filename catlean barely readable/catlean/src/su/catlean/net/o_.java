package su.catlean.net;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.Grouping;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.item.ItemEntity;

public final class o_ implements Grouping {
   final Iterable V;
   private static final long a = xf.a(-6569444353746354499L, -3340168206415838265L, MethodHandles.lookup().lookupClass()).a(138485235869370L);
   private static final String b;

   public o_(Iterable var1) {
      this.V = var1;
   }

   @Override
   public Iterator sourceIterator() {
      return this.V.iterator();
   }

   @Override
   public Object keyOf(Object var1) {
      long i = a ^ 66919631924762L;
      long j = i ^ 14095618726486L;
      ItemEntity itementity = (ItemEntity)var1;
      boolean flag = false;
      Component component = itementity.getItem().getHoverName();
      Intrinsics.checkNotNullExpressionValue(component, b);
      return uh.G(component, j);
   }

   static {
      long i = a ^ 140403279148123L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal(
         "r\u00fc\u000e\u0007`O{\u00be\u00e7r\u0084\u00b7E\u00af\u00bb\u0010\bB\u0014\u00bbV\u00b6\u008c\u0015".getBytes("ISO-8859-1")
      );
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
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
