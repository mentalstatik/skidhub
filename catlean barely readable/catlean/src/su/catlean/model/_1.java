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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import su.catlean.api.addon.CatLeanAddonLogger;
import su.catlean.api.addon.CatLeanApi;
import su.catlean.api.addon.registry.CatLeanEventBus;
import su.catlean.api.addon.registry.CatLeanRegistry;
import su.catlean.module.Module;

public final class _1 implements CatLeanApi {
   @NotNull
   public static final _1 y;
   @NotNull
   private static final CatLeanRegistry z;
   @NotNull
   private static final CatLeanEventBus q;
   private static Module[] t;
   private static final long a = xf.a(6552163435748296170L, -817194026999809903L, MethodHandles.lookup().lookupClass()).a(140906439225916L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private _1() {
   }

   @NotNull
   @Override
   public CatLeanRegistry getRegistry() {
      return z;
   }

   @NotNull
   @Override
   public CatLeanEventBus getEvents() {
      return q;
   }

   @NotNull
   @Override
   public CatLeanAddonLogger logger(@NotNull String var1) {
      long i = a ^ 108532351466796L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(21753, 8843047766680675780L ^ i));
      Logger logger = LoggerFactory.getLogger(a<"x">(9761, 6029007488599578397L ^ i) + var1);
      return new y9(logger);
   }

   static {
      long i1 = a ^ 66386295201560L;
      Module[] a_7 = new Module[2];
      xm.a<"m">(a_7, 8657098062560527849L, i1);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "\u00d7\u00cd\u00df\u0085\u000b5\u009d\u00c9\u0097\u00d5\u00ee\u00dd\u000b\u00c7\u00a6- \u00c4%\u00ad\u00a68\u00f2%\u00f1\n\r\u00f76P\u008e\u00aa\u00c3\u0090\u008d.\u0081X\u00a5\u00d4\u00fe\u0094\u00baX\u00c6\u0006\u00a80Y";
      int l = "\u00d7\u00cd\u00df\u0085\u000b5\u009d\u00c9\u0097\u00d5\u00ee\u00dd\u000b\u00c7\u00a6- \u00c4%\u00ad\u00a68\u00f2%\u00f1\n\r\u00f76P\u008e\u00aa\u00c3\u0090\u008d.\u0081X\u00a5\u00d4\u00fe\u0094\u00baX\u00c6\u0006\u00a80Y"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            b = astring;
            c = new String[2];
            y = new _1();
            z = n_.Y;
            q = qp.n;
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void h(Module[] var0) {
      t = var0;
   }

   public static Module[] L() {
      return t;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27269;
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
            throw new RuntimeException("su/catlean/_1", exception);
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
         throw new RuntimeException("su/catlean/_1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
