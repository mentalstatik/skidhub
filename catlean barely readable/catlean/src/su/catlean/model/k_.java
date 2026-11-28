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
import org.jetbrains.annotations.NotNull;

public final class k_ {
   private static final long a = xf.a(-27246084580185509L, -9112544665977749672L, MethodHandles.lookup().lookupClass()).a(52616763223187L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final IntSetting g(long var0, @NotNull IntSetting var2, int var3, @NotNull String var4) {
      var0 = a ^ var0;
      long i = var0 ^ 84910387667879L;
      Intrinsics.checkNotNullParameter(var2, a<"d">(2432, 4477891536451494590L ^ var0));
      Intrinsics.checkNotNullParameter(var4, a<"d">(7788, 5251276614207534417L ^ var0));
      k9.S.Y().add(new ig(var2.J(), var3, i, var4));
      return var2;
   }

   @NotNull
   public static final FloatSetting O(@NotNull FloatSetting var0, float var1, char var2, int var3, @NotNull String var4, int var5) {
      long i = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 90245366670228L;
      Intrinsics.checkNotNullParameter(var0, a<"d">(6063, 1043611604968914080L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"d">(17195, 1905237329933887527L ^ i));
      k9.S.Y().add(new ig(var0.J(), var1, j, var4));
      return var0;
   }

   static {
      long i = a ^ 105498202965559L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k = 0;
      String s = "vc^S0\u0088vT\u00b7$(\u00cb\u00da\u00c7\u001c\u00dc\u0010^\u00b2\u001aA<D\u00b9!e\u00e4\u009f\u0019\u0091n4\u0083";
      int l = "vc^S0\u0088vT\u00b7$(\u00cb\u00da\u00c7\u001c\u00dc\u0010^\u00b2\u001aA<D\u00b9!e\u00e4\u009f\u0019\u0091n4\u0083".length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[4];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u0013\r\u00a8\u00b3\r$\n\u00a7\u0014c\u00fbE\u00dd\u00e3\u0005(\u0010\u00fc\u00d5n\u00c3E\u00e6CJ\u0085\u0090\u00bf\u0098\u00a2\u00ef\u00a4\b";
                  l = "\u0013\r\u00a8\u00b3\r$\n\u00a7\u0014c\u00fbE\u00dd\u00e3\u0005(\u0010\u00fc\u00d5n\u00c3E\u00e6CJ\u0085\u0090\u00bf\u0098\u00a2\u00ef\u00a4\b"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 15309;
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
            throw new RuntimeException("su/catlean/k_", exception);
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
         throw new RuntimeException("su/catlean/k_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
