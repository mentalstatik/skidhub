package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

public final class lt implements Comparator {
   private static final long a = xf.a(-6751133830178006828L, 3483777888301868159L, MethodHandles.lookup().lookupClass()).a(249949248036668L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public lt() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 89647266362117L;
      Module _7 = (Module)var1;
      boolean flag = false;
      String s = _7.g().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(s, a<"n">(21133, 2436673262382700478L ^ i));
      Comparable comparable1 = s;
      _7 = (Module)var2;
      Comparable comparable = comparable1;
      flag = false;
      s = _7.g().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(s, a<"n">(27996, 5030707153572423790L ^ i));
      return ComparisonsKt.compareValues(comparable, s);
   }

   static {
      long i = a ^ 7352264729730L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l = 0;
      String s = "\u008a\u00ff1\u00f3\u0019\u009c\u0017\u00930\u00fcz\u0099&\u00bc\fR\u00fa8\u009b\u0083\u00d5\u00f9\u00b3M)O\u00a4=\u0086}\u00e7m\u00e5\u001c\u0081\u00d2\u00fc\tt\u00e2\u00a5\u009a6Z\u00a3\u00dc\u00d9\u00f0(J.\u00ef\u000f\u00ebrL\u00b5\u0015\u009e\u00bb\u00d4\u00e5\u0090J\u001e\u00c6\u00b9\u00a2\u00b6EU_\u0080\u0013\u00d1\u0017*\u0003\u00b5\u00a2\u00e9\u0004\u009b\u0011D\u00f9Z\u00b3\u00be";
      int i1 = "\u008a\u00ff1\u00f3\u0019\u009c\u0017\u00930\u00fcz\u0099&\u00bc\fR\u00fa8\u009b\u0083\u00d5\u00f9\u00b3M)O\u00a4=\u0086}\u00e7m\u00e5\u001c\u0081\u00d2\u00fc\tt\u00e2\u00a5\u009a6Z\u00a3\u00dc\u00d9\u00f0(J.\u00ef\u000f\u00ebrL\u00b5\u0015\u009e\u00bb\u00d4\u00e5\u0090J\u001e\u00c6\u00b9\u00a2\u00b6EU_\u0080\u0013\u00d1\u0017*\u0003\u00b5\u00a2\u00e9\u0004\u009b\u0011D\u00f9Z\u00b3\u00be"
         .length();
      char c0 = '0';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[2];
            return;
         }

         c0 = s.charAt(k);
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27420;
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
            throw new RuntimeException("su/catlean/lt", exception);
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
         throw new RuntimeException("su/catlean/lt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
