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
import org.jetbrains.annotations.NotNull;

public final class nk {
   @NotNull
   public static final nk X;
   private static boolean f;
   private static final long a = xf.a(-5091306318802595074L, -2088036490249384660L, MethodHandles.lookup().lookupClass()).a(259350734815759L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private nk() {
   }

   public final void e(int param1, int param2, boolean param3, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/nk.txt]
   }

   static {
      long l = a ^ 4557980036686L;
      xm.a<"m">(true, -1365030319692275054L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "\u00ef\u00e6\u0093*\u00cb\u0018\u00d8]\u0004\u00f5MZ\u000f\u00ccb\u007f\u009d3T\u008d;Z\u000bl\u00a7f\u008bv]c\u00c5\u0012\u00d1\u0015\u00d09|\u0013v& \u00ae\u00f5\u00b6\u00ed\u00b5\u00ef91\u0014\u009b\u00b3\u001a\u00e6\u00adE\u00f4\u00fcJ\u00a2\u0086(\u00a4\u00c2bZ\u00e8j\u00ba\u0017n7\u001d";
      int k = "\u00ef\u00e6\u0093*\u00cb\u0018\u00d8]\u0004\u00f5MZ\u000f\u00ccb\u007f\u009d3T\u008d;Z\u000bl\u00a7f\u008bv]c\u00c5\u0012\u00d1\u0015\u00d09|\u0013v& \u00ae\u00f5\u00b6\u00ed\u00b5\u00ef91\u0014\u009b\u00b3\u001a\u00e6\u00adE\u00f4\u00fcJ\u00a2\u0086(\u00a4\u00c2bZ\u00e8j\u00ba\u0017n7\u001d"
         .length();
      char c0 = '(';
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     b = astring;
                     c = new String[4];
                     X = new nk();
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "7\u00a8\u00ca\b\u00f6\u00e5F_\u00ec\u00f8\u001e\u009b\u008b+e\u00bd(6w3\u001e\u0085\u007f\u0088@C\u001a\u00ed\u00c8\u001dmS\u00dd\u0002\u00f1\u0016}\u00c9\u00b0aAN`,\u00f9zZj\u0017\u00ea\u00fdf/\u009f\u008c\u00b6\u00b5";
                  k = "7\u00a8\u00ca\b\u00f6\u00e5F_\u00ec\u00f8\u001e\u009b\u008b+e\u00bd(6w3\u001e\u0085\u007f\u0088@C\u001a\u00ed\u00c8\u001dmS\u00dd\u0002\u00f1\u0016}\u00c9\u00b0aAN`,\u00f9zZj\u0017\u00ea\u00fdf/\u009f\u008c\u00b6\u00b5"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void G(boolean var0) {
      f = var0;
   }

   public static boolean e() {
      return f;
   }

   public static boolean q() {
      boolean flag = e();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static Throwable a(Throwable var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 11591;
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
            throw new RuntimeException("su/catlean/nk", exception);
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
         throw new RuntimeException("su/catlean/nk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
