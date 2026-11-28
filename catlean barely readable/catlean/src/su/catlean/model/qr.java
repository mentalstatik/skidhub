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
import kotlin.jvm.internal.MutablePropertyReference0Impl;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/qr.txt]
final class qr extends MutablePropertyReference0Impl {
   private static final long a = xf.a(7235270402540355100L, 3892544935733118226L, MethodHandles.lookup().lookupClass()).a(127912455328792L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   qr(long var1, Object var3) {
      var1 = a ^ var1;
      super(var3, kv.class, a<"c">(22724, 7776847166310855873L ^ var1), a<"c">(29177, 3453490210901630461L ^ var1), 0);
   }

   @Override
   public Object get() {
      return ((kv)this.receiver).P();
   }

   @Override
   public void set(Object var1) {
      ((kv)this.receiver).w((GuiComponent)var1);
   }

   static {
      long i = a ^ 40255835445492L;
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
      String s = "Un\u0095\u0014\u00c4\u00fa\u00ef\u00cc\u00c2\u00afU\u00e0\\\u00a9o\u009c\u007fd\u00d8\u00a2\u0085e^\u00eck9{\u001fR\u0099\u0013\u00a3\u00c4[+\n\u00c4(\u00bd\u00c3H\u0093)\t?\u001dDP\u009a\u0090\u00b64\u0010Px}\u0085\u008a\u00ff\u00cb\u0091X\u000e\u00cf\u0093\u00e5\u00ff\u009e\u0001G\u00ec\u00cdI\b\u00d9\u00a68H\u00fb\u00e8\u00f0\u00a7\u00a0|\u00a4\u0086\r\u009c\u00bd(\u00ad^\f'\u00bf\u00cd\u00f50\u0092\u0000\u001a\u00c3\u0001\u00ff\u0016\u000ei* \u00eb|\u00adz";
      int i1 = "Un\u0095\u0014\u00c4\u00fa\u00ef\u00cc\u00c2\u00afU\u00e0\\\u00a9o\u009c\u007fd\u00d8\u00a2\u0085e^\u00eck9{\u001fR\u0099\u0013\u00a3\u00c4[+\n\u00c4(\u00bd\u00c3H\u0093)\t?\u001dDP\u009a\u0090\u00b64\u0010Px}\u0085\u008a\u00ff\u00cb\u0091X\u000e\u00cf\u0093\u00e5\u00ff\u009e\u0001G\u00ec\u00cdI\b\u00d9\u00a68H\u00fb\u00e8\u00f0\u00a7\u00a0|\u00a4\u0086\r\u009c\u00bd(\u00ad^\f'\u00bf\u00cd\u00f50\u0092\u0000\u001a\u00c3\u0001\u00ff\u0016\u000ei* \u00eb|\u00adz"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 3538;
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
            throw new RuntimeException("su/catlean/qr", exception);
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
         throw new RuntimeException("su/catlean/qr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
