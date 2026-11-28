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
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import su.catlean.api.addon.CatLeanAddonLogger;

public final class y9 implements CatLeanAddonLogger {
   final Logger E;
   private static final long a = xf.a(-3627362991041672955L, -3798004668861549086L, MethodHandles.lookup().lookupClass()).a(207698937184797L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   y9(Logger var1) {
      this.E = var1;
   }

   @Override
   public void info(String var1) {
      long i = a ^ 127779443507330L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(8753, 8082454775717999509L ^ i));
      this.E.info(var1);
   }

   @Override
   public void warn(String var1) {
      long i = a ^ 26862317501989L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(17659, 8014670060792294394L ^ i));
      this.E.warn(var1);
   }

   @Override
   public void error(String var1) {
      long i = a ^ 126036508614409L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(17659, 8014640677533829846L ^ i));
      this.E.error(var1);
   }

   @Override
   public void error(String var1, Throwable var2) {
      long i = a ^ 48059587190641L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(17659, 8014683504568732334L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"z">(18134, 6029488065725532290L ^ i));
      this.E.error(var1, var2);
   }

   static {
      long i = a ^ 81191901253340L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l = 0;
      String s = "\u00112\u00a3R\u00bc/\u00a5\u00e2._\u00d1K\u0080\u00cb\u0086S \u00ea\b\u0000?\u000b\u00e5[^\u0006\u00b3\u00a5U\u00ba\u00dd\u001f\u0017\u00dfq\u0089\u00b3\u009a`j<Ms6\u001f\u001e<\u00cb\u001e\u0010\u0016\u00af\u0083\u00a8-\u0012\u00dc\u00ee\u0013\u00f3\u00d2\u00cfw\u00b3\u00f8\u0093";
      int i1 = "\u00112\u00a3R\u00bc/\u00a5\u00e2._\u00d1K\u0080\u00cb\u0086S \u00ea\b\u0000?\u000b\u00e5[^\u0006\u00b3\u00a5U\u00ba\u00dd\u001f\u0017\u00dfq\u0089\u00b3\u009a`j<Ms6\u001f\u001e<\u00cb\u001e\u0010\u0016\u00af\u0083\u00a8-\u0012\u00dc\u00ee\u0013\u00f3\u00d2\u00cfw\u00b3\u00f8\u0093"
         .length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28952;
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
            throw new RuntimeException("su/catlean/y9", exception);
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
         throw new RuntimeException("su/catlean/y9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
