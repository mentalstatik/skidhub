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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class yf {
   private static final long a = xf.a(7929147880846368244L, -2339344878192505898L, MethodHandles.lookup().lookupClass()).a(163040916815337L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static final void E(@NotNull String param0, @NotNull u param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yf.txt]
   }

   public static final void q(long param0, @NotNull String param2, @NotNull u param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yf.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/yf.txt]
   public static final void x(char var0, int var1, @NotNull String var2, @NotNull u var3, char var4) {
      long i;
      label31: {
         i = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
         long j = i ^ 40183751359211L;
         long k = i ^ 38360103482843L;
         long l = i ^ 40183751359211L;
         int i1 = (int)((i ^ 112170488934660L) >>> 48);
         long j1 = (i ^ 112170488934660L) << 16 >>> 16;
         int l1 = xm.a<"m">(-7666730523825221771L, i);
         Intrinsics.checkNotNullParameter(var2, a<"v">(14487, 9084362235458757005L ^ i));
         Intrinsics.checkNotNullParameter(var3, a<"v">(24860, 2958914970030864386L ^ i));
         int k1 = l1;
         un un;
         switch (tn.P[var3.ordinal()]) {
            case 1:
               un = un.W;
               if (var4 <= 0) {
                  break;
               }

               wk wk = un.W.Q();
               boolean flag = false;
               wk.U(k, cb.Y.u(), var2);
               wk.m(l);
               if (k1 != 0) {
                  return;
               }
            case 2:
               un = un.W;
               break;
            default:
               break label31;
         }

         wd wd = un.R();
         boolean flag1 = false;

         try {
            wd.b((char)i1, yu.s.l(), var2, j1);
            wd.m(j);
            if (k1 != 0) {
               return;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
            throw xm.a<"m">(nowhenbranchmatchedexception1, -7697763784074359542L, i);
         }
      }

      try {
         throw new NoWhenBranchMatchedException();
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -7697763784074359542L, i);
      }
   }

   private static final boolean m(String var0, lm var1) {
      long i = a ^ 19401939172165L;
      Intrinsics.checkNotNullParameter(var1, a<"v">(31397, 2913655766225293119L ^ i));
      return Intrinsics.areEqual(var1.D(), var0);
   }

   private static final boolean n(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean w(String var0, t4 var1) {
      long i = a ^ 10531953849847L;
      Intrinsics.checkNotNullParameter(var1, a<"v">(20443, 86900916824257784L ^ i));
      return Intrinsics.areEqual(var1.N(), var0);
   }

   private static final boolean k(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long i = a ^ 15325945967857L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int k = 0;
      String s = "<encrypted string table #1 — raw/blobs/yf/1.txt>";
      int l = 714 /* encrypted table #0, raw/blobs/yf/0.txt */;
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
                     c = new String[12];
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

                  s = "\u00bbz\u00b7>\u008f\u00949I\u0080\u00eb-\u00ef5j\f\u00eb 4\b\u009a\u00c6\u000b\u00e3\u0095NT\u00940Z\u00e8y\u008d2\u00f1\u00e1\u00cd\u00c6I14\u00bd\u00fa\r))\u00c6%\u00c1\u0084";
                  l = "\u00bbz\u00b7>\u008f\u00949I\u0080\u00eb-\u00ef5j\f\u00eb 4\b\u009a\u00c6\u000b\u00e3\u0095NT\u00940Z\u00e8y\u008d2\u00f1\u00e1\u00cd\u00c6I14\u00bd\u00fa\r))\u00c6%\u00c1\u0084"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 3539;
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
            throw new RuntimeException("su/catlean/yf", exception);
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
         throw new RuntimeException("su/catlean/yf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
