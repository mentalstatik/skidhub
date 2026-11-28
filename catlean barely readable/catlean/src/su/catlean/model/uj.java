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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class uj {
   @NotNull
   public static final p4 x;
   @NotNull
   private final String y;
   @NotNull
   private final String j;
   private static final long a = xf.a(-9205743092624327187L, 2520258612066633407L, MethodHandles.lookup().lookupClass()).a(185101818837703L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public uj(long var1, @NotNull String var3, @NotNull String var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"q">(29338, 6576009542172674609L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"q">(8440, 92503130588567639L ^ var1));
      super();
      this.y = var3;
      this.j = var4;
   }

   @NotNull
   public final String p() {
      return this.y;
   }

   @NotNull
   public final String A() {
      return this.j;
   }

   @NotNull
   public final String w() {
      return this.y;
   }

   @NotNull
   public final String L() {
      return this.j;
   }

   @NotNull
   public final uj D(@NotNull String var1, long var2, @NotNull String var4) {
      var2 = a ^ var2;
      long i = var2 ^ 76452216368129L;
      Intrinsics.checkNotNullParameter(var1, a<"q">(23903, 7244167611264662012L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"q">(17715, 1124653093466366353L ^ var2));
      return new uj(i, var1, var4);
   }

   public static uj a(uj var0, int var1, String var2, String var3, short var4, int var5, Object var6, short var7) {
      long i = ((long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ a;
      long jx = i ^ 103764612702128L;
      int k = xm.a<"m">(-8196731966067766183L, i);

      int l;
      label25: {
         label24: {
            try {
               l = var5 & 1;
               if (k != 0) {
                  break label25;
               }

               if (l == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -8159451066880086328L, i);
            }

            var2 = var0.y;
         }

         l = var5 & 2;
      }

      if (l != 0) {
         var3 = var0.j;
      }

      return var0.D(var2, jx, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 96122391252071L;
      String s = this.y;
      String s1 = this.j;
      return a<"q">(3948, 8400224103924938700L ^ i) + s + a<"q">(7842, 6118796197734065670L ^ i) + s1 + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 106238970119895L;
      int jx = this.y.hashCode();
      return jx * (int)e + this.j.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/uj.txt]
   }

   @JvmStatic
   public static final void t(uj var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeStringElement(var2, 0, var0.y);
      var1.encodeStringElement(var2, 1, var0.j);
   }

   public uj(int var1, String var2, int var3, String var4, int var5, short var6, SerializationConstructorMarker var7) {
      long i = ((long)var3 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      if (3 != (3 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 3, kt.a.getDescriptor());
      }

      super();
      this.y = var2;
      this.j = var4;
   }

   static {
      long k = a ^ 115540028139261L;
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
      String s = "\u00f5\u00af\u0000\u00cf\u00e2t\"\u00ad\u008b\u00ab\u001f\u007fQ4B\u00e6(\u00ee&\u0085S\u00fe\u00db\u0086\u00abR\u0016\u000f\u00a7(\u00b0\u00eaI\u0093\u0094\u00e6\u00c7AR\u00f2\u008d\u0098\u00f148\tm\u00ea\u0018\b\u00f6\u00d0\u00c9\"5\u0006\u00be\u0010\u0092M\u00c4\u00da\u0086Z%\u0089\u00bd3\u00ad\u00f1\u00d0\u00b3\u001ap\u0010J\u00ce\u00c1\u009bK\u00a4\u00d0p\u00dbl$j\u00d4\u001f\u00b2Q";
      int j1 = "\u00f5\u00af\u0000\u00cf\u00e2t\"\u00ad\u008b\u00ab\u001f\u007fQ4B\u00e6(\u00ee&\u0085S\u00fe\u00db\u0086\u00abR\u0016\u000f\u00a7(\u00b0\u00eaI\u0093\u0094\u00e6\u00c7AR\u00f2\u008d\u0098\u00f148\tm\u00ea\u0018\b\u00f6\u00d0\u00c9\"5\u0006\u00be\u0010\u0092M\u00c4\u00da\u0086Z%\u0089\u00bd3\u00ad\u00f1\u00d0\u00b3\u001ap\u0010J\u00ce\u00c1\u009bK\u00a4\u00d0p\u00dbl$j\u00d4\u001f\u00b2Q"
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
                     long jx = 6310212375484575769L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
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
                     x = new p4(null);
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

                  s = "9]T\u00c8q\u0096Kd\u00ec\u00876\u00b5\u00a4Q\u0088\u00a7\u0010\u00fa\u00b1\u00efd\u009e\u00b0\u00b4\u00cd\u00cbj8\u00d9\u00f4n\u00beA";
                  j1 = "9]T\u00c8q\u0096Kd\u00ec\u00876\u00b5\u00a4Q\u0088\u00a7\u0010\u00fa\u00b1\u00efd\u009e\u00b0\u00b4\u00cd\u00cbj8\u00d9\u00f4n\u00beA"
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
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17609;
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
            throw new RuntimeException("su/catlean/uj", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/uj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
