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

// [body not decompilable by Vineflower — bytecode: raw/bytecode/o1.txt]
final class o1 extends MutablePropertyReference0Impl {
   private static final long a = xf.a(7644285891902051990L, -773984931546031334L, MethodHandles.lookup().lookupClass()).a(94622722923903L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   o1(Object var1, long var2) {
      var2 = a ^ var2;
      super(var1, ks.class, a<"t">(1119, 5936574221292538021L ^ var2), a<"t">(29969, 1737813465524599274L ^ var2), 0);
   }

   @Override
   public Object get() {
      return ((ks)this.receiver).F();
   }

   @Override
   public void set(Object var1) {
      ((ks)this.receiver).K((GuiComponent)var1);
   }

   static {
      long i = a ^ 89146408894377L;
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
      String s = "\u00be\u00ac\u00c72\u00e4\u0007\u00bb\u00ae\u0017\u0097'\u00be\u001cu\u00b4\u00a7\u0016r]C?\u00ce;%\u00f1me=\u00ad\u00e5\u0003\u001e\u00f87\u00190\u00d6\u0018KN\u00da\u00e3\u00b2+\u00afY\u00d8\u00dc.%M\u00ca\u001f\u00b4\u00c9\u001b\u000b\u00db\u0086\u00c2;Y\u00ef\u00f9(*.`\u0006\u0088y\u00b4R\u009d\u0081\u0081\u008d\u00f8\u00a4\u00d3\u00f3\u00ad\u00f5\u00d8\u00a2\u00dc\u0014\"E\u008f\u00b1\u0095\u00c6\u00f9\u00b8\u00f33@\u00e6$!|\u00ce\u00a5\u00aa";
      int i1 = "\u00be\u00ac\u00c72\u00e4\u0007\u00bb\u00ae\u0017\u0097'\u00be\u001cu\u00b4\u00a7\u0016r]C?\u00ce;%\u00f1me=\u00ad\u00e5\u0003\u001e\u00f87\u00190\u00d6\u0018KN\u00da\u00e3\u00b2+\u00afY\u00d8\u00dc.%M\u00ca\u001f\u00b4\u00c9\u001b\u000b\u00db\u0086\u00c2;Y\u00ef\u00f9(*.`\u0006\u0088y\u00b4R\u009d\u0081\u0081\u008d\u00f8\u00a4\u00d3\u00f3\u00ad\u00f5\u00d8\u00a2\u00dc\u0014\"E\u008f\u00b1\u0095\u00c6\u00f9\u00b8\u00f33@\u00e6$!|\u00ce\u00a5\u00aa"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22437;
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
            throw new RuntimeException("su/catlean/o1", exception);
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
         throw new RuntimeException("su/catlean/o1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
