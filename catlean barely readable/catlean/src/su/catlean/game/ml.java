package su.catlean.game;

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
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.net.su;

public final class ml {
   @NotNull
   private final Identifier r;
   @NotNull
   private final Matrix3x2f j;
   private static final long a = xf.a(6260605786743202892L, 8607714213460083982L, MethodHandles.lookup().lookupClass()).a(90349306631550L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public ml(@NotNull Identifier var1, @NotNull Matrix3x2f var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"q">(10886, 8064018993745957327L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"q">(2654, 3465208572389732630L ^ var3));
      super();
      this.r = var1;
      this.j = var2;
   }

   @NotNull
   public final Identifier b() {
      return this.r;
   }

   @NotNull
   public final Matrix3x2f Z() {
      return this.j;
   }

   @NotNull
   public final Identifier H() {
      return this.r;
   }

   @NotNull
   public final Matrix3x2f w() {
      return this.j;
   }

   @NotNull
   public final ml T(char var1, @NotNull Identifier var2, char var3, @NotNull Matrix3x2f var4, int var5) {
      long i = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var5 << 32 >>> 32) ^ a;
      long jx = i ^ 101010209271564L;
      Intrinsics.checkNotNullParameter(var2, a<"q">(20500, 3370472369422612738L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"q">(27276, 3830024019927008155L ^ i));
      return new ml(var2, var4, jx);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 112888341731353L;
      Identifier identifier = this.r;
      Matrix3x2f matrix3x2f = this.j;
      return a<"q">(13328, 4569114203745236816L ^ i) + identifier + a<"q">(25279, 6750398772335993342L ^ i) + matrix3x2f + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 58858604833851L;
      int jx = this.r.hashCode();
      return jx * (int)e + this.j.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ml.txt]
   }

   static {
      long k = a ^ 81470709781314L;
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
      String s = "\t\u0093\"\u00adi\u00ba\u00ce?]*L\u008a\u00af\u00e5\u00a1p\u00107\u00c4\u0012\u00c8\u00ba\u00cdq)\u00b4\u00f7;\u00e6\\\u00ad\u00d6~ \u00fe\u0086\u008f\u00fb\u00b1\u00df\u00a8\u001d\u00e4S\u008c\u00ad\u00bc\u0085h\u0094ou\u00bc1f\u00baH9\u00f3\u00d8\u00f32\u00f5\u00bb\u00ddn( '\u00c4\u007f\u00dd\u000f\u00cd\u0099x(\r\u0011\u001b\u008d\u00bf\u00a5.\u0090\u00c8`l!k\u00eb}\u00bb\u008d\u00fb\u00a0'\u00de\rxH\u00b9Yp\u0085<q";
      int j1 = "\t\u0093\"\u00adi\u00ba\u00ce?]*L\u008a\u00af\u00e5\u00a1p\u00107\u00c4\u0012\u00c8\u00ba\u00cdq)\u00b4\u00f7;\u00e6\\\u00ad\u00d6~ \u00fe\u0086\u008f\u00fb\u00b1\u00df\u00a8\u001d\u00e4S\u008c\u00ad\u00bc\u0085h\u0094ou\u00bc1f\u00baH9\u00f3\u00d8\u00f32\u00f5\u00bb\u00ddn( '\u00c4\u007f\u00dd\u000f\u00cd\u0099x(\r\u0011\u001b\u008d\u00bf\u00a5.\u0090\u00c8`l!k\u00eb}\u00bb\u008d\u00fb\u00a0'\u00de\rxH\u00b9Yp\u0085<q"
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
                     long jx = 5169233557838639484L;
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

                  s = "\u00abC\u0011]wn\u00f7\u00fe\u00eb#\u00fd\u00a9\u00ae\u00d4\u001c,\u0010\"GN\u00b1\u0013(\u000f\u00b8v\u00dcT\u009f\u00c1\u00bd\ts";
                  j1 = "\u00abC\u0011]wn\u00f7\u00fe\u00eb#\u00fd\u00a9\u00ae\u00d4\u001c,\u0010\"GN\u00b1\u0013(\u000f\u00b8v\u00dcT\u009f\u00c1\u00bd\ts"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 9741;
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
            throw new RuntimeException("su/catlean/ml", exception);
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
         throw new RuntimeException("su/catlean/ml" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
