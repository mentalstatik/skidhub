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

// [body not decompilable by Vineflower — bytecode: raw/bytecode/qg.txt]
final class qg extends MutablePropertyReference0Impl {
   private static final long a = xf.a(-5169252014008825497L, -2912784401684134066L, MethodHandles.lookup().lookupClass()).a(98455882120660L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   qg(Object var1, long var2) {
      var2 = a ^ var2;
      super(var1, k8.class, a<"b">(10223, 3248503819897389197L ^ var2), a<"b">(9166, 3295212599648863405L ^ var2), 0);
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
      long i = a ^ 7703312127777L;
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
      String s = "\u009a\u0002\u0016d\u00c4\u00d8\u00eb\u0018\u00aa\u009e\u00aa\"\u007f\u00ec\u00a6\u00eay&\u0092R\u00be\u0014\u00fb\u00c8i$\u00e0N\u00c6\u00c7\u00a2\u0004\u00b8M0\u00b4\u00bd\u00b8\u00d3\u0088@\b\u00a7\u00fc\u008bG[\u00bc\u0098\u00cde\u00bc\u00d5\u007f\u0000\u00ec7\u0006\u00f4\u0088\u00cbo\u00a4\u00c3\u008c'&\u00cfn\u00a9\u00e9\u0007\u000fi\u0087\u00e4\u00d3e\u0019X\u0081\u0089H\u008eG\u008b/\u00b9\u0001\u00ce&\u00d7\u00d5^\u0007?\u00eb\u00f8\u00b9\u00d8\u00c8\u0095\u009d\u0095 ";
      int i1 = "\u009a\u0002\u0016d\u00c4\u00d8\u00eb\u0018\u00aa\u009e\u00aa\"\u007f\u00ec\u00a6\u00eay&\u0092R\u00be\u0014\u00fb\u00c8i$\u00e0N\u00c6\u00c7\u00a2\u0004\u00b8M0\u00b4\u00bd\u00b8\u00d3\u0088@\b\u00a7\u00fc\u008bG[\u00bc\u0098\u00cde\u00bc\u00d5\u007f\u0000\u00ec7\u0006\u00f4\u0088\u00cbo\u00a4\u00c3\u008c'&\u00cfn\u00a9\u00e9\u0007\u000fi\u0087\u00e4\u00d3e\u0019X\u0081\u0089H\u008eG\u008b/\u00b9\u0001\u00ce&\u00d7\u00d5^\u0007?\u00eb\u00f8\u00b9\u00d8\u00c8\u0095\u009d\u0095 "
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26797;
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
            throw new RuntimeException("su/catlean/qg", exception);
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
         throw new RuntimeException("su/catlean/qg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
