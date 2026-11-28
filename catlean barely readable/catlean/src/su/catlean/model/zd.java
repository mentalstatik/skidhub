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

// [body not decompilable by Vineflower — bytecode: raw/bytecode/zd.txt]
final class zd extends MutablePropertyReference0Impl {
   private static final long a = xf.a(6845088435918276591L, -1059517730039995097L, MethodHandles.lookup().lookupClass()).a(116052171821015L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   zd(long var1, Object var3) {
      var1 = a ^ var1;
      super(var3, k8.class, a<"x">(1610, 3202395666711149242L ^ var1), a<"x">(32310, 1316454715104690887L ^ var1), 0);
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
      long i = a ^ 2312186136658L;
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
      String s = "`\u00e3\u008cB\u000e{n\r\u00e4>\u00a8\u008b\u008c\u0001\u00f5\u00fc\u00b1Bq\u00f4,V\u0000\u00b4\u00d4\u000b\u008cb\u00f0\u00a56\u0088A\u00b0M\\\u00ad\t\u00f6\u008a\u0004\u00b5I\u0006|\u00c1\u00c7T\u001c\u0091&h\u00fe\u001c\u008a=\u008d\u00af\u00e67\u008e\u00c5\u0093\u00bc \u00e3b\u00cd\u007f\u00e8\u00c6\u00bb\u0000\u001e\u00fa\u009au\u00deQ\u00b5\u009be\u00cb,y\u00fd\u00fc\u00ec\u00a9\u0081\u00ec\u00b8\u00ec\u00a6G\u00f3\u00c9";
      int i1 = "`\u00e3\u008cB\u000e{n\r\u00e4>\u00a8\u008b\u008c\u0001\u00f5\u00fc\u00b1Bq\u00f4,V\u0000\u00b4\u00d4\u000b\u008cb\u00f0\u00a56\u0088A\u00b0M\\\u00ad\t\u00f6\u008a\u0004\u00b5I\u0006|\u00c1\u00c7T\u001c\u0091&h\u00fe\u001c\u008a=\u008d\u00af\u00e67\u008e\u00c5\u0093\u00bc \u00e3b\u00cd\u007f\u00e8\u00c6\u00bb\u0000\u001e\u00fa\u009au\u00deQ\u00b5\u009be\u00cb,y\u00fd\u00fc\u00ec\u00a9\u0081\u00ec\u00b8\u00ec\u00a6G\u00f3\u00c9"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 15629;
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
            throw new RuntimeException("su/catlean/zd", exception);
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
         throw new RuntimeException("su/catlean/zd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
