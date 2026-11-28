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
import su.catlean.api.addon.registry.CatLeanEventBus;
import su.catlean.event.bus.Gofra;

final class qp implements CatLeanEventBus {
   @NotNull
   public static final qp n;
   private static final long a = xf.a(8435366040616783981L, -6138196120775756017L, MethodHandles.lookup().lookupClass()).a(184986581335145L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private qp() {
   }

   @Override
   public void subscribe(@NotNull Object var1) {
      long i = a ^ 35020744834267L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(5027, 8554819138661903234L ^ i));
      Gofra.INSTANCE.plug(var1);
   }

   @Override
   public void unsubscribe(@NotNull Object var1) {
      long i = a ^ 124940693073183L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(26728, 4408676553701114254L ^ i));
      Gofra.INSTANCE.unplug(var1);
   }

   @Override
   public void post(@NotNull Object var1) {
      long i = a ^ 133096821959848L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(23992, 7726108856837322216L ^ i));
      Gofra.INSTANCE.drain(var1);
   }

   static {
      long i = a ^ 107262829072606L;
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
      String s = "\u00c2\u001f\u00dbd\u00a6\\\u00e1\u00cf\u00b2L\u008d\u00fb\u00f6.\u0088M m\u009a`\u00c8r\u00a3u^sh\u00c8F\u00fdy\\\u00c0\u0091\u001b\u00fd\u00f6\u00d9\u00e7!\u00d5\u00c6S\u00bafZ\u0010q\u00fc\u0018\rq\u00fffs|\u009b\u00f6\u00d7\u00d9LL\u00bbU9\u00f6\"S7\u00e3\u00d3\u00f3NO";
      int i1 = "\u00c2\u001f\u00dbd\u00a6\\\u00e1\u00cf\u00b2L\u008d\u00fb\u00f6.\u0088M m\u009a`\u00c8r\u00a3u^sh\u00c8F\u00fdy\\\u00c0\u0091\u001b\u00fd\u00f6\u00d9\u00e7!\u00d5\u00c6S\u00bafZ\u0010q\u00fc\u0018\rq\u00fffs|\u009b\u00f6\u00d7\u00d9LL\u00bbU9\u00f6\"S7\u00e3\u00d3\u00f3NO"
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
            n = new qp();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16459;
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
            throw new RuntimeException("su/catlean/qp", exception);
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
         throw new RuntimeException("su/catlean/qp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
