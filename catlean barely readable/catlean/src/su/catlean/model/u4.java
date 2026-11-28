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

// [body not decompilable by Vineflower — bytecode: raw/bytecode/u4.txt]
final class u4 extends MutablePropertyReference0Impl {
   private static final long a = xf.a(-1293192446195633857L, -722961800632060414L, MethodHandles.lookup().lookupClass()).a(153794207209164L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   u4(long var1, Object var3) {
      var1 = a ^ var1;
      super(var3, kv.class, a<"s">(7150, 2474693684138311807L ^ var1), a<"s">(27950, 2115579023173580478L ^ var1), 0);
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
      long i = a ^ 49408479862190L;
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
      String s = "\u00d4\u00a2\u009f\u0015U\u0019\u00e1;\u008fn\u00e8\u001c\u009e\u0099I\u00e2A\u00f4yr'\u0017\u00e0\u0099\u00f4\u0002R\u00c8ZJ\u00fe\u00ab\u00da\u008c\u00ef\u00f3\u0017{\u0015fps\u00b3\u00b3\u00f4\u00ffg\u001f<\u001d\u0001P\u00f8\u00ce\u00d5nd@\u0016C\u009a\u00aa\u00c9\u0091(\u00cb\u0096\u0097A4\u008b\u00de\u0080Jhw\u00e65\u00df\u0087'\u0082\u00f1\u00e54>\u0081\u0097S\n\u00bf\u00c0\u007f\u0090\f\u008f\u00ff\u00da\u00b3A\u00f3\u00aaBZ\u00c9";
      int i1 = "\u00d4\u00a2\u009f\u0015U\u0019\u00e1;\u008fn\u00e8\u001c\u009e\u0099I\u00e2A\u00f4yr'\u0017\u00e0\u0099\u00f4\u0002R\u00c8ZJ\u00fe\u00ab\u00da\u008c\u00ef\u00f3\u0017{\u0015fps\u00b3\u00b3\u00f4\u00ffg\u001f<\u001d\u0001P\u00f8\u00ce\u00d5nd@\u0016C\u009a\u00aa\u00c9\u0091(\u00cb\u0096\u0097A4\u008b\u00de\u0080Jhw\u00e65\u00df\u0087'\u0082\u00f1\u00e54>\u0081\u0097S\n\u00bf\u00c0\u007f\u0090\f\u008f\u00ff\u00da\u00b3A\u00f3\u00aaBZ\u00c9"
         .length();
      char c0 = '@';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27856;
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
            throw new RuntimeException("su/catlean/u4", exception);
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
         throw new RuntimeException("su/catlean/u4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
