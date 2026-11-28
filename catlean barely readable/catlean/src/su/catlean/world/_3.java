package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class _3 {
   @NotNull
   private final UUID p;
   @NotNull
   private final Player T;
   private long L;
   private static final long a = xf.a(8209151393212128125L, 2718731506643125177L, MethodHandles.lookup().lookupClass()).a(235851836335446L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public _3(long var1, @NotNull UUID var3, @NotNull Player var4, long var5) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(15516, 5247578817609510528L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"g">(16550, 8613917572304786109L ^ var1));
      super();
      this.p = var3;
      this.T = var4;
      this.L = var5;
   }

   @NotNull
   public final UUID V() {
      return this.p;
   }

   @NotNull
   public final Player I() {
      return this.T;
   }

   public final long S() {
      return this.L;
   }

   public final void N(long var1) {
      this.L = var1;
   }

   @NotNull
   public final UUID T() {
      return this.p;
   }

   @NotNull
   public final Player U() {
      return this.T;
   }

   public final long F() {
      return this.L;
   }

   @NotNull
   public final _3 M(long var1, @NotNull UUID var3, @NotNull Player var4, long var5) {
      var1 = a ^ var1;
      long i = var1 ^ 20254646504804L;
      Intrinsics.checkNotNullParameter(var3, a<"g">(16831, 3222943864652468090L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"g">(22779, 8451554597773514300L ^ var1));
      return new _3(i, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 23999923351319L;
      long j = this.L;
      Player player = this.T;
      UUID uuid = this.p;
      return a<"g">(12640, 3227972422087991833L ^ i)
         + uuid
         + a<"g">(2416, 4311360395064957450L ^ i)
         + player
         + a<"g">(14894, 3358921689183381845L ^ i)
         + j
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 137957324018950L;
      xm.a<"m">(-8828400369918629179L, i);
      int j = this.p.hashCode();
      j = j * b<"i">(31370, 4742262064455801457L ^ i) + this.T.hashCode();
      j = j * b<"i">(30390, 161462064730101324L ^ i) + Long.hashCode(this.L);

      try {
         if (xm.a<"m">(-8824067573596095808L, i) != 0) {
            xm.a<"m">("bZxsFb", -8826794211094988360L, i);
         }

         return j;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8836373784409680164L, i);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_3.txt]
   }

   static {
      long i1 = a ^ 34821731550994L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int k1 = 0;
      String s1 = "Cu\u00e7\u00b1d\u0097m\u00e87<\u00ee\u0017\u00e2tLT\u00c5\u00f7p]\u00a9\u00de\u00a0sj\u0087>\u00b5\u00cb\u00cf{y \u009bn\u001f3\u0093\u00f0R$\u00ef\u0014Mt\u00e8.#u@\u0004<\u00ca\u00b9\u00caD\u00c5|\u00ab\u007f1+I\u0092\u00e1\u00108FR\u0000_\u0099]\u00eb|\nkr-\u00bcB\u0010(\u000f{\u0088\u00a9tU\u00d8Y\u00c0W;\u00beW\u001fk\u00fa\u00914\u00de\u008b\u00b4 P\u00a1\u0094:;\u00ba\u00c3\u00e3wd\u00d6\u00a7\u0086Vj\u0099\u00d4?\u0010\u009by\u00a7N\u0089\u00dd\u00a8\u0007\u00f6]\u00f7\u00c6a\u00aa\u00c3.";
      int l1 = "Cu\u00e7\u00b1d\u0097m\u00e87<\u00ee\u0017\u00e2tLT\u00c5\u00f7p]\u00a9\u00de\u00a0sj\u0087>\u00b5\u00cb\u00cf{y \u009bn\u001f3\u0093\u00f0R$\u00ef\u0014Mt\u00e8.#u@\u0004<\u00ca\u00b9\u00caD\u00c5|\u00ab\u007f1+I\u0092\u00e1\u00108FR\u0000_\u0099]\u00eb|\nkr-\u00bcB\u0010(\u000f{\u0088\u00a9tU\u00d8Y\u00c0W;\u00beW\u001fk\u00fa\u00914\u00de\u008b\u00b4 P\u00a1\u0094:;\u00ba\u00c3\u00e3wd\u00d6\u00a7\u0086Vj\u0099\u00d4?\u0010\u009by\u00a7N\u0089\u00dd\u00a8\u0007\u00f6]\u00f7\u00c6a\u00aa\u00c3."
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
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = ",\u00ab\u00e4\u0097\u00d2\u00f0\u0094\u0000=\u00e4\u00c8)\u00df\u00d5nE";
                     int k = ",\u00ab\u00e4\u0097\u00d2\u00f0\u0094\u0000=\u00e4\u00c8)\u00df\u00d5nE".length();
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
                     f = new Integer[2];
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

                  s1 = "\u0019`Y\u000e\u0003q\u00ca\u00a4\u008c\u0082\u0091\u0097c=\u0081:\u0010\u00cd\n\u0080~g'G\u00d8R\u00b9\u0080\u0018\u0019\u009akN";
                  l1 = "\u0019`Y\u000e\u0003q\u00ca\u00a4\u008c\u0082\u0091\u0097c=\u0081:\u0010\u00cd\n\u0080~g'G\u00d8R\u00b9\u0080\u0018\u0019\u009akN"
                     .length();
                  c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28113;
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
            throw new RuntimeException("su/catlean/_3", exception);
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
         throw new RuntimeException("su/catlean/_3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9280;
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
            throw new RuntimeException("su/catlean/_3", exception);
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
         throw new RuntimeException("su/catlean/_3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
