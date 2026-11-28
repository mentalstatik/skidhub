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
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class cz {
   @NotNull
   private final Direction f;
   @NotNull
   private final Vec3 Q;
   private static final long a = xf.a(3487584457507279587L, 489870418787280894L, MethodHandles.lookup().lookupClass()).a(158521482240096L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public cz(@NotNull Direction var1, @NotNull Vec3 var2, int var3, int var4) {
      long i = ((long)var3 << 32 | (long)var4 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"z">(25043, 6372811431865738798L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"z">(8842, 6150596003214861680L ^ i));
      super();
      this.f = var1;
      this.Q = var2;
   }

   @NotNull
   public final Direction j() {
      return this.f;
   }

   @NotNull
   public final Vec3 s() {
      return this.Q;
   }

   @NotNull
   public final Direction S() {
      return this.f;
   }

   @NotNull
   public final Vec3 d() {
      return this.Q;
   }

   @NotNull
   public final cz j(@NotNull Direction var1, long var2, @NotNull Vec3 var4) {
      var2 = a ^ var2;
      int i = (int)((var2 ^ 43396485354174L) >>> 32);
      int j = (int)((var2 ^ 43396485354174L) << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var1, a<"z">(11955, 6337209953596591420L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"z">(28980, 8699282768474772154L ^ var2));
      return new cz(var1, var4, i, j);
   }

   public static cz a(cz var0, Direction var1, Vec3 var2, long var3, int var5, Object var6) {
      var3 = a ^ var3;
      long i = var3 ^ 24133497295999L;
      String s = xm.a<"m">(4572079175624050735L, var3);

      int j;
      label25: {
         label24: {
            try {
               j = var5 & 1;
               if (s == null) {
                  break label25;
               }

               if (j == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 4554673954201536069L, var3);
            }

            var1 = var0.f;
         }

         j = var5 & 2;
      }

      if (j != 0) {
         var2 = var0.Q;
      }

      return var0.j(var1, i, var2);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 35537795790556L;
      Direction direction = this.f;
      Vec3 vec3 = this.Q;
      return a<"z">(25879, 2682481044323244618L ^ i) + direction + a<"z">(16010, 2967775050037117392L ^ i) + vec3 + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 122192338842680L;
      int j = this.f.hashCode();
      return j * (int)e + this.Q.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cz.txt]
   }

   static {
      long k = a ^ 115763126316938L;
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
      String s = "\u0013\u00eb\u00ba\u0089{e\u00c5\u0014\u00bfo#\u0083\u00c6\u00b8\n\u00ed\u0010$m\u00ee}0A\u00adK\u00ddI\u00fd\u00a9S\u001f\u00cd\u001a\u0010v=\u00b1\u0087iw\u00a0\u00cd\u0005!G|i\u00d6\u00c9\u00b3 9\u00b5\u009f\u00fdG\u0000\u00c8;k\u00b1\u00d0`\u00b27\u0086\u00e1SqOI[\u00ad\u0017\u00c4\u0015\u008a\u00d2\u00eb\u00a1\u008a\u00c5\u00a6";
      int j1 = "\u0013\u00eb\u00ba\u0089{e\u00c5\u0014\u00bfo#\u0083\u00c6\u00b8\n\u00ed\u0010$m\u00ee}0A\u00adK\u00ddI\u00fd\u00a9S\u001f\u00cd\u001a\u0010v=\u00b1\u0087iw\u00a0\u00cd\u0005!G|i\u00d6\u00c9\u00b3 9\u00b5\u009f\u00fdG\u0000\u00c8;k\u00b1\u00d0`\u00b27\u0086\u00e1SqOI[\u00ad\u0017\u00c4\u0015\u008a\u00d2\u00eb\u00a1\u008a\u00c5\u00a6"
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
                     long j = -3407856476314762761L;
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

                  s = "'w\u0097\n\u00cd\u00f8\u000b\u00b2\u009f\u00e8E\u00163\u00e9\u00c0\u007fK\u00db\u00d6\u0016\u00b2\n\u008d0\u0010\u00a0\u0095\u00c6\u00cc\u00aaF1P\u00ca\u00a5\u00c7\u00b8\u00b2\\?\u00f9";
                  j1 = "'w\u0097\n\u00cd\u00f8\u000b\u00b2\u009f\u00e8E\u00163\u00e9\u00c0\u007fK\u00db\u00d6\u0016\u00b2\n\u008d0\u0010\u00a0\u0095\u00c6\u00cc\u00aaF1P\u00ca\u00a5\u00c7\u00b8\u00b2\\?\u00f9"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16203;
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
            throw new RuntimeException("su/catlean/cz", exception);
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
         throw new RuntimeException("su/catlean/cz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
