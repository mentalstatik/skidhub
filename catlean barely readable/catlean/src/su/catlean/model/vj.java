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

// [body not decompilable by Vineflower — bytecode: raw/bytecode/vj.txt]
final class vj extends MutablePropertyReference0Impl {
   private static final long a = xf.a(6822924085126445847L, -1642931161322524295L, MethodHandles.lookup().lookupClass()).a(42388282229487L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   vj(Object var1, long var2) {
      var2 = a ^ var2;
      super(var1, k8.class, a<"h">(10321, 2542715775307248277L ^ var2), a<"h">(15694, 3104942864441960331L ^ var2), 0);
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
      long i = a ^ 70680363888473L;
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
      String s = "\f\u00d3\u00b0\u0002\u001d\u008d$\u00e9\u00dc4\u00bdW\u008a'\u00e8}\u008f\u009etF\u00ff\u0014)^\u00a4o\u00f5\u00b9J\u009a\u000f\u00a9\u0093\u00e3Bo\u0082m1\u00a0@\u001a\u008e4\u00f2{\u00da\u001b5\u00d9W\u0091K\t\u00d9\u00cb\u00f3pN \f\u008a\u00e5\u00f3\u00dc\u00d9\u001f\u0015\u0096\u00c1\u00ef}`\u00c6Z\u000e\u00b1\u00bc\u00a1\u00f1Ce\u00bbZ\u00b6\u00a0\u009d\u000b\u00f7\u00f2\u00ac0\u00a2\u0099W\u00b55\u00f8\u0092\u00f2\u0095\u00e7\u0091\u00cco";
      int i1 = "\f\u00d3\u00b0\u0002\u001d\u008d$\u00e9\u00dc4\u00bdW\u008a'\u00e8}\u008f\u009etF\u00ff\u0014)^\u00a4o\u00f5\u00b9J\u009a\u000f\u00a9\u0093\u00e3Bo\u0082m1\u00a0@\u001a\u008e4\u00f2{\u00da\u001b5\u00d9W\u0091K\t\u00d9\u00cb\u00f3pN \f\u008a\u00e5\u00f3\u00dc\u00d9\u001f\u0015\u0096\u00c1\u00ef}`\u00c6Z\u000e\u00b1\u00bc\u00a1\u00f1Ce\u00bbZ\u00b6\u00a0\u009d\u000b\u00f7\u00f2\u00ac0\u00a2\u0099W\u00b55\u00f8\u0092\u00f2\u0095\u00e7\u0091\u00cco"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 19035;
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
            throw new RuntimeException("su/catlean/vj", exception);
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
         throw new RuntimeException("su/catlean/vj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
