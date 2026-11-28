package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class k9 {
   @NotNull
   public static final k9 S;
   @NotNull
   private static final List R;
   private static Module[] G;
   private static final long a = xf.a(7400891211273144124L, 5363836455863697548L, MethodHandles.lookup().lookupClass()).a(36226093213698L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private k9() {
   }

   @NotNull
   public final List Y() {
      return R;
   }

   @NotNull
   public final String x(@NotNull String param1, short param2, @NotNull Number param3, short param4, int param5, @NotNull String param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k9.txt]
   }

   static {
      long i1 = a ^ 94020690588349L;
      Module[] a_7 = new Module[2];
      xm.a<"m">(a_7, -1884248936983262519L, i1);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "&C\t\u00aa\u00d2\u0014\u0011\u00b0KQ\u008c\u00e9\u00eep\r\u00f1\u000f\u0094rq/9\u00ce\u00b0\u00f9IbA\u0080\u00c1KP\u0010\u00c6}\u00c6~\u0082\u00aek\u00c8\u00c5\u00aa&\u008ef8\u00a0^\u0010\u00db&\u00de\u007f\u00c3\u0017-\u00bf4\u00ad\u00e1\u00d6a\u00ce[\u0094";
      int l = "&C\t\u00aa\u00d2\u0014\u0011\u00b0KQ\u008c\u00e9\u00eep\r\u00f1\u000f\u0094rq/9\u00ce\u00b0\u00f9IbA\u0080\u00c1KP\u0010\u00c6}\u00c6~\u0082\u00aek\u00c8\u00c5\u00aa&\u008ef8\u00a0^\u0010\u00db&\u00de\u007f\u00c3\u0017-\u00bf4\u00ad\u00e1\u00d6a\u00ce[\u0094"
         .length();
      char c0 = ' ';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            b = astring;
            c = new String[3];
            S = new k9();
            R = new ArrayList();
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void Y(Module[] var0) {
      G = var0;
   }

   public static Module[] O() {
      return G;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 927;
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
            throw new RuntimeException("su/catlean/k9", exception);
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
         throw new RuntimeException("su/catlean/k9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
