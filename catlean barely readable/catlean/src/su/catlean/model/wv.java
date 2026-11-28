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
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class wv {
   private final Object W;
   @NotNull
   private final kn f;
   private static final long a = xf.a(2935813043028295259L, -6628374871917543609L, MethodHandles.lookup().lookupClass()).a(101730010905344L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public wv(Object var1, @NotNull kn var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var2, a<"l">(10020, 3287575125080876447L ^ var3));
      super();
      this.W = var1;
      this.f = var2;
   }

   public final Object u() {
      return this.W;
   }

   @NotNull
   public final kn z() {
      return this.f;
   }

   public final Object x() {
      return this.W;
   }

   @NotNull
   public final kn n() {
      return this.f;
   }

   @NotNull
   public final wv z(Object var1, @NotNull kn var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 40209415253364L;
      Intrinsics.checkNotNullParameter(var2, a<"l">(8995, 2628768528098720209L ^ var3));
      return new wv(var1, var2, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 132184947557677L;
      Object object = this.W;
      kn kn = this.f;
      return a<"l">(755, 5131276517443208435L ^ i) + object + a<"l">(10359, 1131489544112221814L ^ i) + kn + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wv.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wv.txt]
   }

   static {
      long k = a ^ 28425478435081L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "\u0019\u0082\u000e\u009cF\u009ew\u0004T\u000e\u000e\u0010\u00b3\u00df.\u009b\u00c4l\u00c5\u0095\u009b\u00fcRz(\u00adX\u001eX,\u00f2v<0\u00f1M\u00d1\u0099\u0013\u00b1y\u00ff\u00e9\u0004\u00d5\u0099,\u00bcC\u00c6\u00cc\u00d2\u0089\u00e3\u00f16C/'\u008d\u008d\u00dc\u008eJ\u0005";
      int j1 = "\u0019\u0082\u000e\u009cF\u009ew\u0004T\u000e\u000e\u0010\u00b3\u00df.\u009b\u00c4l\u00c5\u0095\u009b\u00fcRz(\u00adX\u001eX,\u00f2v<0\u00f1M\u00d1\u0099\u0013\u00b1y\u00ff\u00e9\u0004\u00d5\u0099,\u00bcC\u00c6\u00cc\u00d2\u0089\u00e3\u00f16C/'\u008d\u008d\u00dc\u008eJ\u0005"
         .length();
      char c0 = 24;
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
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -1420325401593698514L;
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

                  s = "\u0085\u0095\u00eeZ\u000b\u00f0\u0000\u00b2\u00c0\u00f9\u00e3|k'\u00d3\u00cbdk\u0097\u00d9\u0002\u00a0\u00abn\u00ff\u00ea'\u00e0\u009f\u0093\u0099\u0086 \u00a7\u00fb\u00b1\u00b789n\u0087&\u001fl6(\u00f0\u0014\u00e4Q\u00c3;U\u00da8\u00ee\u0091\u00a2\u00f8^\u00c7\u00aa3\u00df\u00cc";
                  j1 = "\u0085\u0095\u00eeZ\u000b\u00f0\u0000\u00b2\u00c0\u00f9\u00e3|k'\u00d3\u00cbdk\u0097\u00d9\u0002\u00a0\u00abn\u00ff\u00ea'\u00e0\u009f\u0093\u0099\u0086 \u00a7\u00fb\u00b1\u00b789n\u0087&\u001fl6(\u00f0\u0014\u00e4Q\u00c3;U\u00da8\u00ee\u0091\u00a2\u00f8^\u00c7\u00aa3\u00df\u00cc"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30224;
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
            throw new RuntimeException("su/catlean/wv", exception);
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
         throw new RuntimeException("su/catlean/wv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
