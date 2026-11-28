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
import su.catlean.model.types.gy;

public final class co implements gy {
   @NotNull
   public static final co l;
   private static int O;
   private static int E;
   private static int e;
   private static String v;
   private static final long a = xf.a(6963670034928172710L, 989207531747137870L, MethodHandles.lookup().lookupClass()).a(232006001402978L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map f;

   private co() {
   }

   public final int T() {
      return O;
   }

   public final void j(int var1) {
      O = var1;
   }

   public final int e() {
      return E;
   }

   public final void S(int var1) {
      E = var1;
   }

   public final int F() {
      return e;
   }

   public final void Y(int var1) {
      e = var1;
   }

   @Override
   public void P(long var1) {
   }

   @Override
   public void r(@NotNull v1 param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/co.txt]
   }

   @Override
   public void k(long var1) {
      int i = O;
      O = i + -1;
   }

   public final boolean R(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/co.txt]
   }

   public static boolean Q(int var0, co var1, short var2, char var3, int var4, int var5, Object var6) {
      long i = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 20741068485635L;
      String s = xm.a<"m">(-5603548515270467203L, i);

      try {
         int k = var5 & 1;
         if (s != null) {
            return (boolean)k;
         }

         if (k == 0) {
            return var1.R(var4, j);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5568833505527850150L, i);
      }

      byte b0 = 0;
      return var1.R(b0, j);
   }

   public final boolean q(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/co.txt]
   }

   private final boolean g(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/co.txt]
   }

   static boolean z(int var0, co var1, int var2, int var3, long var4, Object var6) {
      long i = ((long)var0 << 32 | var4 << 32 >>> 32) ^ a;
      long j = i ^ 124219880619103L;
      String s = xm.a<"m">(235649251818885124L, i);

      try {
         int k = var3 & 1;
         if (s != null) {
            return (boolean)k;
         }

         if (k == 0) {
            return var1.g(var2, j);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 274302312780573219L, i);
      }

      byte b0 = 0;
      return var1.g(b0, j);
   }

   private final int A(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/co.txt]
   }

   static {
      long j1 = a ^ 2849118866168L;
      if (xm.a<"m">(9019722033367756397L, j1) != null) {
         xm.a<"m">("m3SU0", 9032483397137347186L, j1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(j1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      byte[] abyte2 = cipher1.doFinal("jg\u00ca\u00ba\u00d9 P\u00c1.4\u0092\u001a\u00a6\u00e5\u00f52".getBytes("ISO-8859-1"));
      String s1 = a(abyte2).intern();
      int i2 = -1;
      b = s1;
      f = new HashMap(13);
      Cipher cipher;
      cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte3 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte3[i] = (byte)(j1 << i * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      long[] along = new long[9];
      int j = 0;
      String s = "\u00b9\u0090\u00a7]\u00f7u\u009f\u00e0P[\u00ae\u00aa\u0097\"\u000e\n\u00a1N\u00eb\u008b\u0094\u00ff\t\u00ee\u0000\u00ef\u00f3\u008aBe\u0086!\u0012W\u00e1\u009cW\u009f\u009e=\u001a\u00f23\u0091A\u00d4\u0019\u0003\u009dW`R\u0080\u0093\u0089.";
      int k = "\u00b9\u0090\u00a7]\u00f7u\u009f\u00e0P[\u00ae\u00aa\u0097\"\u000e\n\u00a1N\u00eb\u008b\u0094\u00ff\t\u00ee\u0000\u00ef\u00f3\u008aBe\u0086!\u0012W\u00e1\u009cW\u009f\u009e=\u001a\u00f23\u0091A\u00d4\u0019\u0003\u009dW`R\u0080\u0093\u0089."
         .length();
      byte b0 = 0;

      label33:
      while (true) {
         i2 = b0;
         b0 += 8;
         byte[] abyte = s.substring(i2, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         i2 = j++;
         long k1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte b2 = -1;

         while (true) {
            long lx = k1;
            byte[] abyte1 = cipher.doFinal(
               new byte[]{
                  (byte)(lx >>> 56), (byte)(lx >>> 48), (byte)(lx >>> 40), (byte)(lx >>> 32), (byte)(lx >>> 24), (byte)(lx >>> 16), (byte)(lx >>> 8), (byte)lx
               }
            );
            long l1 = (abyte1[0] & 255L) << 56
               | (abyte1[1] & 255L) << 48
               | (abyte1[2] & 255L) << 40
               | (abyte1[3] & 255L) << 32
               | (abyte1[4] & 255L) << 24
               | (abyte1[5] & 255L) << 16
               | (abyte1[6] & 255L) << 8
               | abyte1[7] & 255L;
            switch (b2) {
               case 0:
                  along1[i2] = l1;
                  if (b0 >= k) {
                     c = along;
                     d = new Integer[9];
                     l = new co();
                     return;
                  }
                  break;
               default:
                  along1[i2] = l1;
                  if (b0 < k) {
                     continue label33;
                  }

                  s = "<\u009aZ\u00dfH\u0015}fO\u00cd\u00be\u00bfo\t{\u00b7";
                  k = "<\u009aZ\u00dfH\u0015}fO\u00cd\u00be\u00bfo\t{\u00b7".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            i2 = j++;
            k1 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b2 = 0;
         }
      }
   }

   public static void d(String var0) {
      v = var0;
   }

   public static String U() {
      return v;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17849;
      if (d[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = c[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])f.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/co", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         d[i] = k;
      }

      return d[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/co" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
