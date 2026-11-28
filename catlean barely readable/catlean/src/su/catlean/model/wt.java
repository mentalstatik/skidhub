package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.comparisons.ComparisonsKt;

public final class wt implements Comparator {
   private static final long a = xf.a(3245436738203940755L, 5645649834428611943L, MethodHandles.lookup().lookupClass()).a(117461554059301L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);

   public wt() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 1841619965604L;
      long j = i ^ 11206194242641L;
      _d _d = (_d)var1;
      String s1 = xm.a<"m">(6016717124440914983L, i);
      boolean flag = false;
      Comparable comparable1 = lz.l(j)
         .distanceToSqr((double)_d.T() * a<"z">(31647, 5735040465278231432L ^ i), lz.l(j).getY(), (double)_d.G() * a<"z">(21650, 323811483504200836L ^ i));
      _d = (_d)var2;
      Comparable comparable = comparable1;
      String s = s1;
      flag = false;
      int l = ComparisonsKt.compareValues(
         comparable,
         lz.l(j)
            .distanceToSqr((double)_d.T() * a<"z">(21650, 323811483504200836L ^ i), lz.l(j).getY(), (double)_d.G() * a<"z">(21650, 323811483504200836L ^ i))
      );
      if (s == null) {
         int k = xm.a<"m">(6034387245023880613L, i);
         xm.a<"m">(++k, 6001650331993889374L, i);
      }

      return l;
   }

   static {
      long i = a ^ 41251090797465L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte2[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[2];
      int k = 0;
      String s = ")\u00e4^\u00c9KV\u00ce\u008e\u001e\u00b6\u009f:#N#\u00e0";
      int l = ")\u00e4^\u00c9KV\u00ce\u008e\u001e\u00b6\u009f:#N#\u00e0".length();
      byte b0 = 0;

      do {
         int j1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(j1, b0).getBytes("ISO-8859-1");
         j1 = k++;
         long i1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte[] abyte1 = cipher.doFinal(
            new byte[]{
               (byte)(i1 >>> 56), (byte)(i1 >>> 48), (byte)(i1 >>> 40), (byte)(i1 >>> 32), (byte)(i1 >>> 24), (byte)(i1 >>> 16), (byte)(i1 >>> 8), (byte)i1
            }
         );
         long k1 = (abyte1[0] & 255L) << 56
            | (abyte1[1] & 255L) << 48
            | (abyte1[2] & 255L) << 40
            | (abyte1[3] & 255L) << 32
            | (abyte1[4] & 255L) << 24
            | (abyte1[5] & 255L) << 16
            | (abyte1[6] & 255L) << 8
            | abyte1[7] & 255L;
         byte b1 = -1;
         along[j1] = k1;
      } while (b0 < l);

      b = along;
      c = new Integer[2];
   }

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 19042;
      if (c[i] == null) {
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
         long j = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])d.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wt", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = k;
      }

      return c[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/wt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
