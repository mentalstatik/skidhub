package su.catlean.render;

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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.enums.j;

public final class e0 extends ed {
   @NotNull
   public static final e0 q;
   private static final long b = xf.a(6718766286295683575L, 3701239746023735455L, MethodHandles.lookup().lookupClass()).a(226626260485617L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long h;

   private e0(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 63858161546962L;
      super(i, b<"f">(21564, 8421894385749996450L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/e0.txt]
   }

   static {
      long j1 = b ^ 91935950451932L;
      long k1 = j1 ^ 88594014401123L;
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
      String s = "\u00b3W\u00d8\u0087j\r\u001e\u00fe\u0001h&g\u0085\u0093\u00f5\u00c8&\u00dc]N1\u00d5\u00ca\u0080\u0080\u0080\u00c2\u00c8\u00ce\u00f6\u00c6\u00b1\u0010,\u00cb\u00d5d\u00a6\u00b9\u00b7\u0097\u00adf\u00bc\u001c\u0090e\u0098:(I\u00bc\u00d16\u00e1\u0005\u00ed\u0007f\u0098\u00b7\u00e3\u0010\u0006\u00b7\u00f9O\u0005N\u0085\u0081M\u00de\u00ab\u009d;\u00d3\u00fb\f\u0097R\u00ee\u0084V\u00c3\u0097ob\u00a3_\u0010\u00d1\u00ac\u00c74\u00e9\u001b\u00cb\u00faK\u008a\u00fcr29\u00d4\\";
      int i1 = "\u00b3W\u00d8\u0087j\r\u001e\u00fe\u0001h&g\u0085\u0093\u00f5\u00c8&\u00dc]N1\u00d5\u00ca\u0080\u0080\u0080\u00c2\u00c8\u00ce\u00f6\u00c6\u00b1\u0010,\u00cb\u00d5d\u00a6\u00b9\u00b7\u0097\u00adf\u00bc\u001c\u0090e\u0098:(I\u00bc\u00d16\u00e1\u0005\u00ed\u0007f\u0098\u00b7\u00e3\u0010\u0006\u00b7\u00f9O\u0005N\u0085\u0081M\u00de\u00ab\u009d;\u00d3\u00fb\f\u0097R\u00ee\u0084V\u00c3\u0097ob\u00a3_\u0010\u00d1\u00ac\u00c74\u00e9\u001b\u00cb\u00faK\u008a\u00fcr29\u00d4\\"
         .length();
      char c0 = ' ';
      int l1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((l1 += c0) >= i1) {
                     d = astring;
                     f = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -2786938377200492164L;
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
                     h = i2;
                     q = new e0(k1);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label37;
                  }

                  s = "j&\u00fa\u00d3\u00b8\u00ee\u001b\u0087\\\u00b2S\u00c5\u00e4\u0004\u001e}\u0010Q\u00dd\u00bd/6uf\u0080u@j\u00d0E\u00ed\u0097\u0000";
                  i1 = "j&\u00fa\u00d3\u00b8\u00ee\u001b\u0087\\\u00b2S\u00c5\u00e4\u0004\u001e}\u0010Q\u00dd\u00bd/6uf\u0080u@j\u00d0E\u00ed\u0097\u0000"
                     .length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 8483;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/e0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
