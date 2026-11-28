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

public final class tc {
   @NotNull
   private final f2 q;
   @NotNull
   private final gj a;
   private static final long b = xf.a(-4319681497468531595L, -3317464922340290348L, MethodHandles.lookup().lookupClass()).a(122746544969662L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;

   public tc(long var1, @NotNull f2 var3, @NotNull gj var4) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"m">(12294, 6581850454179666121L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"m">(5225, 2338554776343215264L ^ var1));
      super();
      this.q = var3;
      this.a = var4;
   }

   @NotNull
   public final f2 V() {
      return this.q;
   }

   @NotNull
   public final gj K() {
      return this.a;
   }

   @NotNull
   public final f2 j() {
      return this.q;
   }

   @NotNull
   public final gj U() {
      return this.a;
   }

   @NotNull
   public final tc X(@NotNull f2 var1, long var2, @NotNull gj var4) {
      var2 = b ^ var2;
      long i = var2 ^ 135902297539441L;
      Intrinsics.checkNotNullParameter(var1, a<"m">(15582, 6383331955525520915L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"m">(23046, 3712382712356890825L ^ var2));
      return new tc(i, var1, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 103789802398192L;
      f2 f2 = this.q;
      gj gj = this.a;
      return a<"m">(1032, 6971134888524084544L ^ i) + f2 + a<"m">(13458, 4033468637524280799L ^ i) + gj + ")";
   }

   @Override
   public int hashCode() {
      long i = b ^ 30286533112102L;
      int j = this.q.hashCode();
      return j * (int)f + this.a.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tc.txt]
   }

   static {
      long k = b ^ 68450793498314L;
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
      String s = ")\u0019\u00de\u0001Uc\u001aSUX\u0096W\u0098\b\u0007\u00b3v{\u00e3@,\u00f3\u00bd\u00ce\u00108\u00fa\t\u001b\u008c!^N\u00ff\u0080\u008f\u00afW\u0098\u00e3\u00d5\u0010\bU(\t\u00dc\u00f18|\u00fb\u00fe\u008a\u00cf=\u00ab\u00dd9\u0010\u00d5Q\t3\n:\u009c\u00fb\u00e1Q\u00ee\u0081\u00c4'\u00ca\u00eb";
      int j1 = ")\u0019\u00de\u0001Uc\u001aSUX\u0096W\u0098\b\u0007\u00b3v{\u00e3@,\u00f3\u00bd\u00ce\u00108\u00fa\t\u001b\u008c!^N\u00ff\u0080\u008f\u00afW\u0098\u00e3\u00d5\u0010\bU(\t\u00dc\u00f18|\u00fb\u00fe\u008a\u00cf=\u00ab\u00dd9\u0010\u00d5Q\t3\n:\u009c\u00fb\u00e1Q\u00ee\u0081\u00c4'\u00ca\u00eb"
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
                     c = astring;
                     d = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -2055721736564828356L;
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
                     f = l1;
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

                  s = "\u001b\tb\u0099\u0098\u00ac\u00caDk\u00c4$\u00c9\u00a5\n\u0098@\u0010<Xx\u00ca\u00fa\u0081\u00c4p\u0082m:\u00f4z@\b\u00a4";
                  j1 = "\u001b\tb\u0099\u0098\u00ac\u00caDk\u00c4$\u00c9\u00a5\n\u0098@\u0010<Xx\u00ca\u00fa\u0081\u00c4p\u0082m:\u00f4z@\b\u00a4".length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 18888;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/tc", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/tc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
