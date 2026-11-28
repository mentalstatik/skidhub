package su.catlean.model;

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

public final class ci implements Runnable {
   final int l;
   final long R;
   private static final long a = xf.a(-7810729905310492132L, 6187638480246556029L, MethodHandles.lookup().lookupClass()).a(60084391546105L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public ci(int var1, long var2) {
      this.l = var1;
      this.R = var2;
   }

   @Override
   public final void run() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ci.txt]
   }

   static {
      long i1 = a ^ 128147156177443L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l1 = 0;
      String s1 = "\u0091\u00c6'\u0011}\u0080\u000e\u0014)\u008d\u00d5n\u00f0\u0095\u00d4f\u001f\u0083p1{\u001bq\t+\u00d4\u00a1a8\u00db\u0098\u00c3 \u00b0\u00cf\u00a7\u00d4(+un\u0085\u00e2\u00934g\u00a66D\u00b0\u00aa\u0090\u00c4\u0003\u00f9\u00d5\u00d0C\u0092\u0085\r\u00a8?\u00ee)";
      int i2 = "\u0091\u00c6'\u0011}\u0080\u000e\u0014)\u008d\u00d5n\u00f0\u0095\u00d4f\u001f\u0083p1{\u001bq\t+\u00d4\u00a1a8\u00db\u0098\u00c3 \u00b0\u00cf\u00a7\u00d4(+un\u0085\u00e2\u00934g\u00a66D\u00b0\u00aa\u0090\u00c4\u0003\u00f9\u00d5\u00d0C\u0092\u0085\r\u00a8?\u00ee)"
         .length();
      char c0 = ' ';
      int k1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++k1, k1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int l2 = -1;
         astring[l1++] = s2;
         if ((k1 += c0) >= i2) {
            b = astring;
            c = new String[2];
            g = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i1 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[5];
            int j = 0;
            String s = "\u00eemm\u0015\u00f1r\u00c9\u00de\u0091\u00ca\u00f8\u00e4SRx(`\u0080\u00a8;\u00ea\u00ae\u00ef\u00fa";
            int k = "\u00eemm\u0015\u00f1r\u00c9\u00de\u0091\u00ca\u00f8\u00e4SRx(`\u0080\u00a8;\u00ea\u00ae\u00ef\u00fa".length();
            byte b0 = 0;

            label32:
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
                  long lx = j2;
                  byte[] abyte1 = cipher.doFinal(
                     new byte[]{
                        (byte)(lx >>> 56),
                        (byte)(lx >>> 48),
                        (byte)(lx >>> 40),
                        (byte)(lx >>> 32),
                        (byte)(lx >>> 24),
                        (byte)(lx >>> 16),
                        (byte)(lx >>> 8),
                        (byte)lx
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
                           f = new Integer[5];
                           return;
                        }
                        break;
                     default:
                        along1[l2] = k2;
                        if (b0 < k) {
                           continue label32;
                        }

                        s = "\u009bW\u0096\u0018!\u001ak\u00cb\u00ad~\u00ea\u0005C\u008f\u009c,";
                        k = "\u009bW\u0096\u0018!\u001ak\u00cb\u00ad~\u00ea\u0005C\u008f\u009c,".length();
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

         c0 = s1.charAt(k1);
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 19238;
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
            throw new RuntimeException("su/catlean/ci", exception);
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
         throw new RuntimeException("su/catlean/ci" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17818;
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
            throw new RuntimeException("su/catlean/ci", exception);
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
         throw new RuntimeException("su/catlean/ci" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
