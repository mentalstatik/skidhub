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

// [body not decompilable by Vineflower — bytecode: raw/bytecode/_9.txt]
final class _9 extends MutablePropertyReference0Impl {
   private static final long a = xf.a(-8379496776360372531L, 5570626777616524890L, MethodHandles.lookup().lookupClass()).a(201924262246374L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   _9(int var1, short var2, Object var3, char var4) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      super(var3, k8.class, a<"r">(1160, 7126570504859377753L ^ i), a<"r">(29372, 4262651631150569068L ^ i), 0);
   }

   @Override
   public Object get() {
      return ((k8)this.receiver).Y();
   }

   @Override
   public void set(Object var1) {
      ((k8)this.receiver).o((GuiComponent)var1);
   }

   static {
      long i = a ^ 91986245138584L;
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
      String s = "\u00b9\u0081\u00dfW\u00d72NU\u00e7\u00f8\u000f\u00fb\u001d\u00ee\u0084\\YhD\u008c\u00828\u00a5\u00ce+nD\u000b@\u00dbZ\u001e\u00e7\u00a389 P*x@\u00d4\u0090\u0001>\u009c\u0018\u0010.Zx{l\"\u00e4\u0093\u0010\u00a4\u00a2\u00c5_\u00f6\u009f\u0095\u00bb\u00d8\u001b\"\u009eN\u00fb\u001e\u00a3\u009e\u0092\u00a7\u00ec\u001b\u00cdA\u00fc\u00ba?\u0002\u00ba-}\u00d5\u00a1\u0011d\\\u00e3\u0080Uo\u00b2\u000eSG\"w\u00de\u0007\u00a7";
      int i1 = "\u00b9\u0081\u00dfW\u00d72NU\u00e7\u00f8\u000f\u00fb\u001d\u00ee\u0084\\YhD\u008c\u00828\u00a5\u00ce+nD\u000b@\u00dbZ\u001e\u00e7\u00a389 P*x@\u00d4\u0090\u0001>\u009c\u0018\u0010.Zx{l\"\u00e4\u0093\u0010\u00a4\u00a2\u00c5_\u00f6\u009f\u0095\u00bb\u00d8\u001b\"\u009eN\u00fb\u001e\u00a3\u009e\u0092\u00a7\u00ec\u001b\u00cdA\u00fc\u00ba?\u0002\u00ba-}\u00d5\u00a1\u0011d\\\u00e3\u0080Uo\u00b2\u000eSG\"w\u00de\u0007\u00a7"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22133;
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
            throw new RuntimeException("su/catlean/_9", exception);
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
         throw new RuntimeException("su/catlean/_9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
