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

public final class g implements Comparator {
   private static final long a = xf.a(-4904492239873934949L, 6173484596655965632L, MethodHandles.lookup().lookupClass()).a(144186427859325L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public g() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 99643895948382L;
      SettingRow w3 = (SettingRow)var1;
      boolean flag = false;
      String s = w3.n().g().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(s, a<"p">(4099, 4872160793751790490L ^ i));
      Comparable comparable1 = s;
      w3 = (SettingRow)var2;
      Comparable comparable = comparable1;
      flag = false;
      s = w3.n().g().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(s, a<"p">(15841, 7938988125010202233L ^ i));
      return ComparisonsKt.compareValues(comparable, s);
   }

   static {
      long i = a ^ 70299320119705L;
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
      String s = "\u00b3\u00fas\u00a3\u00a2B|D\u0092\u00d5M\u001ak\u00f5\u001d\u0084\u00df\u00c9\u00b5b\u0085Y}?]\u0012\u00e4\b\u00a4\u00e7\u00da\u00f3\u00b7\u00ca\u00a7\u0081j\u00fb\u008d\u00cc(\u00fdCw\u00a6O\u00db-j\u00ab)\u00c4\u0017\u00f4\u00af\u00e8{\u0080\u00b0W\u0000\u00a3\u00c3\u00deN\u00d2\u00ceQ\u00ca\u0094\u0095\"8\u009a*\u0082\u008a\u0084O\u00b4\u00da";
      int i1 = "\u00b3\u00fas\u00a3\u00a2B|D\u0092\u00d5M\u001ak\u00f5\u001d\u0084\u00df\u00c9\u00b5b\u0085Y}?]\u0012\u00e4\b\u00a4\u00e7\u00da\u00f3\u00b7\u00ca\u00a7\u0081j\u00fb\u008d\u00cc(\u00fdCw\u00a6O\u00db-j\u00ab)\u00c4\u0017\u00f4\u00af\u00e8{\u0080\u00b0W\u0000\u00a3\u00c3\u00deN\u00d2\u00ceQ\u00ca\u0094\u0095\"8\u009a*\u0082\u008a\u0084O\u00b4\u00da"
         .length();
      char c0 = '(';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10965;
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
            throw new RuntimeException("su/catlean/g", exception);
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
         throw new RuntimeException("su/catlean/g" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
