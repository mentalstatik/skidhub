package su.catlean.world;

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
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

public final class uw extends ud {
   @NotNull
   public static final uw f;
   private static int V;
   private static final long a = xf.a(-8318768368731087539L, 8882565740145116738L, MethodHandles.lookup().lookupClass()).a(39304815715118L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map h;

   private uw(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 45245684855620L;
      super(i);
   }

   @NotNull
   @Override
   public v1 c(@NotNull Entity param1, long param2, @NotNull v1 param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/uw.txt]
   }

   @Override
   public boolean D(long var1) {
      return false;
   }

   static {
      long i2 = a ^ 20378065323270L;
      long j2 = i2 ^ 58644145059608L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k1 = 0;
      String s1 = "\u00b2E~\u009b:\u00a8~\u00c0\u007f\u00ed\u00cea\u008a\n\u00a5\u00b9 j\"h\u0000\u00f8:\u00f3\u0093\u009e\u00b7\u0098\u00e4 3\u00c6\n'\u0082\u00e4\u0016\u000b\u0015\u00c4\u008bP\u0014`\u00d1'\u00c1\u00f3\u00df";
      int l1 = "\u00b2E~\u009b:\u00a8~\u00c0\u007f\u00ed\u00cea\u008a\n\u00a5\u00b9 j\"h\u0000\u00f8:\u00f3\u0093\u009e\u00b7\u0098\u00e4 3\u00c6\n'\u0082\u00e4\u0016\u000b\u0015\u00c4\u008bP\u0014`\u00d1'\u00c1\u00f3\u00df"
         .length();
      char c0 = 16;
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = b(abyte2).intern();
         int i3 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            b = astring;
            c = new String[2];
            h = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i2 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[4];
            int j = 0;
            String s = "dW\u001cWa\u0091R\u00b3O\u00ed\u00a9\u0088\u00f2f\u000f%";
            int k = "dW\u001cWa\u0091R\u00b3O\u00ed\u00a9\u0088\u00f2f\u000f%".length();
            byte b0 = 0;

            label32:
            while (true) {
               i3 = b0;
               b0 += 8;
               byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
               long[] along1 = along;
               i3 = j++;
               long k2 = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte b2 = -1;

               while (true) {
                  long l = k2;
                  byte[] abyte1 = cipher.doFinal(
                     new byte[]{
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                     }
                  );
                  long l2 = (abyte1[0] & 255L) << 56
                     | (abyte1[1] & 255L) << 48
                     | (abyte1[2] & 255L) << 40
                     | (abyte1[3] & 255L) << 32
                     | (abyte1[4] & 255L) << 24
                     | (abyte1[5] & 255L) << 16
                     | (abyte1[6] & 255L) << 8
                     | abyte1[7] & 255L;
                  switch (b2) {
                     case 0:
                        along1[i3] = l2;
                        if (b0 >= k) {
                           e = along;
                           g = new Integer[4];
                           f = new uw(j2);
                           return;
                        }
                        break;
                     default:
                        along1[i3] = l2;
                        if (b0 < k) {
                           continue label32;
                        }

                        s = "\u0016X\u00ff?\u0004\u00da\u00e8\u009e\u00f6WkK\u00118-\u00fc";
                        k = "\u0016X\u00ff?\u0004\u00da\u00e8\u009e\u00f6WkK\u00118-\u00fc".length();
                        b0 = 0;
                  }

                  byte b1 = b0;
                  b0 += 8;
                  abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                  along1 = along;
                  i3 = j++;
                  k2 = (abyte[0] & 255L) << 56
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

         c0 = s1.charAt(j1);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16042;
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
            throw new RuntimeException("su/catlean/uw", exception);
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
         c[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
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
         throw new RuntimeException("su/catlean/uw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15850;
      if (g[i] == null) {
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
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/uw", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/uw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
