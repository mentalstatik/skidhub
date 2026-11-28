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
import net.minecraft.world.inventory.ContainerInput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class to {
   private final int W;
   private final int V;
   private final int r;
   @NotNull
   private final ContainerInput J;
   private static final long a = xf.a(-1061128954897613710L, 1927986374171401828L, MethodHandles.lookup().lookupClass()).a(227408831119530L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public to(int var1, int var2, int var3, @NotNull ContainerInput var4, long var5) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var4, a<"n">(23806, 5093138117443942584L ^ var5));
      super();
      this.W = var1;
      this.V = var2;
      this.r = var3;
      this.J = var4;
   }

   public final int Y() {
      return this.W;
   }

   public final int n() {
      return this.V;
   }

   public final int s() {
      return this.r;
   }

   @NotNull
   public final ContainerInput K() {
      return this.J;
   }

   public final int B() {
      return this.W;
   }

   public final int D() {
      return this.V;
   }

   public final int N() {
      return this.r;
   }

   @NotNull
   public final ContainerInput z() {
      return this.J;
   }

   @NotNull
   public final to b(int var1, long var2, int var4, int var5, @NotNull ContainerInput var6) {
      var2 = a ^ var2;
      long i = var2 ^ 135986034607233L;
      Intrinsics.checkNotNullParameter(var6, a<"n">(1311, 8429542851926916515L ^ var2));
      return new to(var1, var4, var5, var6, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 112101369695017L;
      ContainerInput containerinput = this.J;
      int j = this.r;
      int k = this.V;
      int l = this.W;
      return a<"n">(30572, 6608730740217098321L ^ i)
         + l
         + a<"n">(2491, 9008893907464507015L ^ i)
         + k
         + a<"n">(1632, 1267155743826821467L ^ i)
         + j
         + a<"n">(21658, 1337272583708906405L ^ i)
         + containerinput
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 22845305889590L;
      int i1 = xm.a<"m">(-309552916505436115L, i);
      int l = Integer.hashCode(this.W);
      int j = i1;
      l = l * b<"m">(24393, 8017306571660042460L ^ i) + Integer.hashCode(this.V);
      l = l * b<"m">(4542, 8792966106888072745L ^ i) + Integer.hashCode(this.r);
      l = l * b<"m">(4542, 8792966106888072745L ^ i) + this.J.hashCode();
      if (j != 0) {
         int k = xm.a<"m">(-395722255497212775L, i);
         xm.a<"m">(++k, -399049452715936926L, i);
      }

      return l;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/to.txt]
   }

   static {
      long i1 = a ^ 63989263839513L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s1 = "\u00f9\u00c2\u00f2\u0007\u0098\u00ae\u0088\u0007&\u00ed\u00ad\u0094\u000e\u009a\u001a\u001a{\u0094\u00ee\u00c6\u00dd\u00c1u\u009b9\u0013W\u00a0~U3I u\u0013\u0089\u00f3\u00da\u00ee\u0006\u009dVhyr\u0098`\u0097K%-\u0019<\u00f9O+R9\u00cc\u00a0p\u0086\u0090\u0094\u0017\u0018 \u00c5WtQs\u00b3\u00b2\u00be\u00a1\u00d7s\u00f6\u00bf\u00bbKSx\u00ee\u007f\u00a6\u00dcM\u00fb(P{n\u001a\u00fa\u0003N5\u0018\u00a6\u001c)\u0088\u0017YYv?\u00cd\u0087-\u00d9\u0011\u00c9\u00ac\u0012\u0098\u00d7E\u00ce\u009c\u001e\u00de\u00da\u00baocT\u000b\u008a";
      int l1 = "\u00f9\u00c2\u00f2\u0007\u0098\u00ae\u0088\u0007&\u00ed\u00ad\u0094\u000e\u009a\u001a\u001a{\u0094\u00ee\u00c6\u00dd\u00c1u\u009b9\u0013W\u00a0~U3I u\u0013\u0089\u00f3\u00da\u00ee\u0006\u009dVhyr\u0098`\u0097K%-\u0019<\u00f9O+R9\u00cc\u00a0p\u0086\u0090\u0094\u0017\u0018 \u00c5WtQs\u00b3\u00b2\u00be\u00a1\u00d7s\u00f6\u00bf\u00bbKSx\u00ee\u007f\u00a6\u00dcM\u00fb(P{n\u001a\u00fa\u0003N5\u0018\u00a6\u001c)\u0088\u0017YYv?\u00cd\u0087-\u00d9\u0011\u00c9\u00ac\u0012\u0098\u00d7E\u00ce\u009c\u001e\u00de\u00da\u00baocT\u000b\u008a"
         .length();
      char c0 = ' ';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[6];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00c9\f\u0014=\u007f\u0011\u001f6k\u00db#G\u00a1\u00c7K\u0006q\u000f(\u0081\u008d;\u00d0\u0098";
                     int k = "\u00c9\f\u0014=\u007f\u0011\u001f6k\u00db#G\u00a1\u00c7K\u0006q\u000f(\u0081\u008d;\u00d0\u0098".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(l >>> 56),
                              (byte)(l >>> 48),
                              (byte)(l >>> 40),
                              (byte)(l >>> 32),
                              (byte)(l >>> 24),
                              (byte)(l >>> 16),
                              (byte)(l >>> 8),
                              (byte)l
                           }
                        );
                        long k2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[3];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u0010\u00a3\u008d\u001d\u00aa\u00c9_\u00d2\u00b0\u00d1\u00b8\u00b2, \u00d1n\u00df\u0003\u00cb4\u00c1 \u0002az\u00b8\u008c]\u001c_\u00a0\u0082\u0018\u0004\u00b6\u00b4a\u0004\u001b\u00b7\u00ec#m\u0091\u00ccg\u001b\u00e5!2\u0004Hq\u00abgW9";
                  l1 = "\u0010\u00a3\u008d\u001d\u00aa\u00c9_\u00d2\u00b0\u00d1\u00b8\u00b2, \u00d1n\u00df\u0003\u00cb4\u00c1 \u0002az\u00b8\u008c]\u001c_\u00a0\u0082\u0018\u0004\u00b6\u00b4a\u0004\u001b\u00b7\u00ec#m\u0091\u00ccg\u001b\u00e5!2\u0004Hq\u00abgW9"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21608;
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
            throw new RuntimeException("su/catlean/to", exception);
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
         throw new RuntimeException("su/catlean/to" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1246;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/to", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/to" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
