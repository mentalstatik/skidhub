package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class ox implements Runnable {
   final int u;
   private static final long a = xf.a(3445515857491724973L, 6914611784295945592L, MethodHandles.lookup().lookupClass()).a(131500314974975L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public ox(int var1) {
      this.u = var1;
   }

   @Override
   public final void run() {
      long i = a ^ 83538529616394L;
      long j = i ^ 109923158319983L;
      String[] astring1 = xm.a<"m">(1149299962106107055L, i);
      Thread.sleep(this.u);
      boolean flag = false;
      List list = cn.z.j(j, a<"c">(8474, 3524204497495618708L ^ i));
      cn.H().clear();
      String[] astring = astring1;
      cn.H().addAll(list);
      List list1 = cn.z.j(j, a<"c">(30080, 739426361829859343L ^ i));
      cn.A().clear();
      cn.A().addAll(list1);
      if (astring != null) {
         int k = xm.a<"m">(1096363696763812140L, i);
         xm.a<"m">(++k, 1135829521903093463L, i);
      }
   }

   static {
      long i = a ^ 8554239072351L;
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
      String s = "S`\u000e\u00c4\u001a\u0002\u0013d\u0095\u0087\u00ec\u00cc\u00f3\u009cC}\u0016\u0091\u00bd\u0000\u00d7t}\u0090\u0099\u000b\u0081D3\u00a3\u00ab\u0083\u0010\u00a0&\u00aeM\u00f94B\u00d1\u00b6\u008a\u00cc\u009c\u00fb\u00c4\u00fa\u0002";
      int i1 = "S`\u000e\u00c4\u001a\u0002\u0013d\u0095\u0087\u00ec\u00cc\u00f3\u009cC}\u0016\u0091\u00bd\u0000\u00d7t}\u0090\u0099\u000b\u0081D3\u00a3\u00ab\u0083\u0010\u00a0&\u00aeM\u00f94B\u00d1\u00b6\u008a\u00cc\u009c\u00fb\u00c4\u00fa\u0002"
         .length();
      char c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 23411;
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
            throw new RuntimeException("su/catlean/ox", exception);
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
         throw new RuntimeException("su/catlean/ox" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
