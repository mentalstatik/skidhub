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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class dq {
   private static final long a = xf.a(5270235865112632188L, -588689860843688791L, MethodHandles.lookup().lookupClass()).a(165332527575495L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public static final boolean w(short var0, @NotNull p1 var1, int var2, @NotNull Function1 var3, int var4) {
      long i = ((long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 25849920959493L;
      Intrinsics.checkNotNullParameter(var1, a<"s">(16949, 2139528400247868097L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"s">(9849, 7583977527970475659L ^ i));
      List list = o9.E.n();
      zv zv = new zv(null, null, j, null, null, null, null, null, (int)e, null);
      var3.invoke(zv);
      return list.add(zv);
   }

   public static final void P(@NotNull p1 param0, @NotNull Object param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dq.txt]
   }

   static {
      long k = a ^ 68706143766439L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int i1 = 0;
      String s = ")\u00a8##\u00bf\u0003\u00a7\u00bd)@\u00a0;\\\u00ec=p\u0010\u001c@\u001b\u0090\u001a'4\u0010\u00c2\u00a7$\u008c\u0083[\u00f4=\u0010\nU2\u00cb\u00f9R\u00b7\u00f6C\\I\u00d3`(\u008f~ Q\u00f9\u00e9X0>Q\u00a6=3c\u00f9\u00e2\u00fc-\u00b9\u009c\u009d\u0080\u0089_\u00fbO\u0002\u001f\u00cf0\u009a\u00b6\u00c8\u00c6\u008b";
      int j1 = ")\u00a8##\u00bf\u0003\u00a7\u00bd)@\u00a0;\\\u00ec=p\u0010\u001c@\u001b\u0090\u001a'4\u0010\u00c2\u00a7$\u008c\u0083[\u00f4=\u0010\nU2\u00cb\u00f9R\u00b7\u00f6C\\I\u00d3`(\u008f~ Q\u00f9\u00e9X0>Q\u00a6=3c\u00f9\u00e2\u00fc-\u00b9\u009c\u009d\u0080\u0089_\u00fbO\u0002\u001f\u00cf0\u009a\u00b6\u00c8\u00c6\u008b"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -8988239557816734241L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "BU^|\u0082/\u00a8\u0011\u009d}Em\u0002\u00ee\u00bfa0M\u0095\b\u0088\u00c9\u00b6\u0007+\u001d\u00b5\u00841\u00ba\u000f\u00c8\u00d0S$\u0015ySw/\u00fc\u00af\u0098\u00b2V\u0091\u00aa\u0090\u0010\u00f6o\u00fc\u00ae\u0014\u0083%\u00d0\u00ed\u0017w\u009d\u00a8\u00017\u0017";
                  j1 = "BU^|\u0082/\u00a8\u0011\u009d}Em\u0002\u00ee\u00bfa0M\u0095\b\u0088\u00c9\u00b6\u0007+\u001d\u00b5\u00841\u00ba\u000f\u00c8\u00d0S$\u0015ySw/\u00fc\u00af\u0098\u00b2V\u0091\u00aa\u0090\u0010\u00f6o\u00fc\u00ae\u0014\u0083%\u00d0\u00ed\u0017w\u009d\u00a8\u00017\u0017"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6667;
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
            throw new RuntimeException("su/catlean/dq", exception);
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
         throw new RuntimeException("su/catlean/dq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
