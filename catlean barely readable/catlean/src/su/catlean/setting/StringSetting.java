package su.catlean.setting;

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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StringSetting extends Setting {
   private static String B;
   private static final long b = xf.a(-7502215171463071637L, 1954869451473264601L, MethodHandles.lookup().lookupClass()).a(90121594216924L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long m;

   public StringSetting(@NotNull String var1, @NotNull String var2, @Nullable Condition var3, @NotNull Function0 var4, long var5) {
      var5 = b ^ var5;
      long i = var5 ^ 121585172796020L;
      Intrinsics.checkNotNullParameter(var1, b<"o">(10552, 4297597211167860370L ^ var5));
      Intrinsics.checkNotNullParameter(var2, b<"o">(8031, 9145973392253554932L ^ var5));
      Intrinsics.checkNotNullParameter(var4, b<"o">(15200, 6588564260358042824L ^ var5));
      super(var1, var2, null, var3, var4, i, 4, null);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"o">(6017, 6808700958922484409L ^ var2));
      this.f(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return (String)this.v();
   }

   private static final boolean t() {
      return true;
   }

   public static void l(String var0) {
      B = var0;
   }

   public static String r() {
      return B;
   }

   static {
      long j1 = b ^ 18950240224761L;
      xm.a<"m">("qPYwMb", 4570441527783971445L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(j1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int l = 0;
      String s = "\u00f4\u00b2\u0094K\u00fa2\u00e3\u00ba6l\"l\u00ddf\u00e8\u00e6\u0010#_]`'tK\u00fc\u00e0\u00d1\u000f\u00e0\u00b6\u00f2\u00150";
      int i1 = "\u00f4\u00b2\u0094K\u00fa2\u00e3\u00ba6l\"l\u00ddf\u00e8\u00e6\u0010#_]`'tK\u00fc\u00e0\u00d1\u000f\u00e0\u00b6\u00f2\u00150".length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     f = astring;
                     g = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 55588966233399427L;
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
                     m = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "G\u00b0|\bK\u00d5\u00ab\u0000ao&\u00d4\u00d7\u00e6m\u00a6 \u0084z\u00ffu\u008e\u00d7\u00b1\u00ad`\u00e9\u00a1\u00a9\u00e4N\u00fa\u00d5\u0084\u00b1\u00b1\u0000;\u0080\u0088+z\u00d2a7,\u00ddC\u00f1";
                  i1 = "G\u00b0|\bK\u00d5\u00ab\u0000ao&\u00d4\u00d7\u00e6m\u00a6 \u0084z\u00ffu\u008e\u00d7\u00b1\u00ad`\u00e9\u00a1\u00a9\u00e4N\u00fa\u00d5\u0084\u00b1\u00b1\u0000;\u0080\u0088+z\u00d2a7,\u00ddC\u00f1"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 24673;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hb", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/hb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
