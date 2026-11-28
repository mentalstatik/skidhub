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
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

public final class yb extends ObservableProperty {
   final boolean Y;
   private static final long a = xf.a(-395868827041178730L, -8439380076872839234L, MethodHandles.lookup().lookupClass()).a(82476064406079L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public yb(Object var1, boolean var2) {
      super(var1);
      this.Y = var2;
   }

   @Override
   protected void afterChange(KProperty param1, Object param2, Object param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yb.txt]
   }

   static {
      long i = a ^ 85449691479981L;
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
      String s = "\u00cbL\u00d4\u0089\u00ba\u0088\u00aa/7\u00a3\u00a6m\u00b8j\n\u008ay\u00c0\u009e\u00ed\u00a4\u0083\u008e\u00dfm\u0089\u007f\u00f4\r5\u00c5\u00e0hY\u0012!\u00e1\u00ad\u0085I\u00bc0`\u00a8C\u00fdP5\u008f\u009c\u00b3\u000e/8\u00c8\u0007\u00a6\tC\u00fa\u0090\u00a9]k\u00ce\u00da*\u00aa\u00f8\u00d1\u0001\u0006\u00aa\u0019{\u00cc\u0006Y\u00c1\u0088\u00cc\u00ad\u00f2\u0093\u0019V\u0091\u009a\u000b\u00b7\u00d8\u0085y\u00f1\u0093\u0018 \u00a8\u00cf\u0002O\u00a9\u00b7\u00a8qh\u00f0\u0014V\u00d7\u00f2\u00f6V\u0090B@\u00ae<\u0099\u00ef\u0014\u00ccd\u00a2\u0004\u00ec:U\u0099";
      int i1 = "\u00cbL\u00d4\u0089\u00ba\u0088\u00aa/7\u00a3\u00a6m\u00b8j\n\u008ay\u00c0\u009e\u00ed\u00a4\u0083\u008e\u00dfm\u0089\u007f\u00f4\r5\u00c5\u00e0hY\u0012!\u00e1\u00ad\u0085I\u00bc0`\u00a8C\u00fdP5\u008f\u009c\u00b3\u000e/8\u00c8\u0007\u00a6\tC\u00fa\u0090\u00a9]k\u00ce\u00da*\u00aa\u00f8\u00d1\u0001\u0006\u00aa\u0019{\u00cc\u0006Y\u00c1\u0088\u00cc\u00ad\u00f2\u0093\u0019V\u0091\u009a\u000b\u00b7\u00d8\u0085y\u00f1\u0093\u0018 \u00a8\u00cf\u0002O\u00a9\u00b7\u00a8qh\u00f0\u0014V\u00d7\u00f2\u00f6V\u0090B@\u00ae<\u0099\u00ef\u0014\u00ccd\u00a2\u0004\u00ec:U\u0099"
         .length();
      char c0 = '`';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6171;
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
            throw new RuntimeException("su/catlean/yb", exception);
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
         throw new RuntimeException("su/catlean/yb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
