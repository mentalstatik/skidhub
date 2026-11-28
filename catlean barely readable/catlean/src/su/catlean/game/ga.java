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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class ga {
   @NotNull
   public static final hm J;
   private final int Z;
   private final boolean V;
   @NotNull
   private final ItemStack u;
   @NotNull
   private static final ga w;
   private static Module[] A;
   private static final long a = xf.a(7562767884491534277L, -7944825143855492527L, MethodHandles.lookup().lookupClass()).a(249322884151772L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public ga(int var1, long var2, boolean var4, @NotNull ItemStack var5) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var5, a<"c">(9402, 6899584591795644068L ^ var2));
      super();
      this.Z = var1;
      this.V = var4;
      this.u = var5;
   }

   public final int S() {
      return this.Z;
   }

   public final boolean b() {
      return this.V;
   }

   @NotNull
   public final ItemStack T() {
      return this.u;
   }

   public final boolean i(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ga.txt]
   }

   private final boolean x(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ga.txt]
   }

   public final void v(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ga.txt]
   }

   public final void S(long param1, @NotNull Function1 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ga.txt]
   }

   public final int O() {
      return this.Z;
   }

   public final boolean Q() {
      return this.V;
   }

   @NotNull
   public final ItemStack G() {
      return this.u;
   }

   @NotNull
   public final ga O(long var1, int var3, boolean var4, @NotNull ItemStack var5) {
      var1 = a ^ var1;
      long i = var1 ^ 19718841244830L;
      Intrinsics.checkNotNullParameter(var5, a<"c">(4316, 7669706799337012195L ^ var1));
      return new ga(var3, i, var4, var5);
   }

   public static ga U(ga var0, int var1, boolean var2, ItemStack var3, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      long i = var5 ^ 75976234639181L;
      String s = xm.a<"m">(-761050386481774036L, var5);

      int j;
      label41: {
         label40: {
            try {
               j = var4 & 1;
               if (s == null) {
                  break label41;
               }

               if (j == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -788530239899835330L, var5);
            }

            var1 = var0.Z;
         }

         j = var4 & 2;
      }

      label32: {
         label31: {
            try {
               if (s == null) {
                  break label32;
               }

               if (j == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -788530239899835330L, var5);
            }

            var2 = var0.V;
         }

         j = var4 & 4;
      }

      if (j != 0) {
         var3 = var0.u;
      }

      return var0.O(i, var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 89528524257972L;
      ItemStack itemstack = this.u;
      boolean flag = this.V;
      int j = this.Z;
      return a<"c">(150, 5025861400131746338L ^ i)
         + j
         + a<"c">(26644, 7155329340728365729L ^ i)
         + flag
         + a<"c">(22090, 4670552545719774456L ^ i)
         + itemstack
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 47225606323775L;
      int j = Integer.hashCode(this.Z);
      j = j * b<"a">(11163, 1850415736957928546L ^ i) + Boolean.hashCode(this.V);
      return j * b<"a">(15847, 6756021011405705756L ^ i) + this.u.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ga.txt]
   }

   public static final ga N() {
      return w;
   }

   static {
      long l1 = a ^ 35875069176399L;
      long i2 = l1 ^ 70461229686253L;
      xm.a<"m">(null, -6981038487975250493L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "|{\u00fbu\u00182\u0095\u00b05\u0093\n\u00c6{&\\\u001f\u0010\u00d4\u00b0\u00d0}xe\u0010%\r\u00df\u00856\u0019\u0000%[(\u0082VG;&\u0015\u001c\u00d8u\u00c3\u00f0\u0006\u00cb\u00bb~\u00b8z\u00adH\u0000,\u00e5\u00d7\\}t]Y\u00ad\u008d\u00ea\u001e\u00f9\u00e7Nb\u00c1\u00e9\u00d8\u0086 \u0092)L\u00af\u00b8\u0004\u0000\u00a3\u001d\u00a4'\u00f1\u00ad\u0091\u00bd\u00ff\u00c4\u00bb u\u00a9*N\u001d1\u000f\u00d8f\u00ebi\u0089\u0016 \u00d3E\t\u00a0;H\u00b2\u009b\u0086\u00bb\u0002\u00a8>\u00e0\u0012\u009c\u00ad\u00e9\u00f3}\u001bX\u0014\u00eb\fY\u0003\u00b0\b|\u00a5i";
      int k1 = "|{\u00fbu\u00182\u0095\u00b05\u0093\n\u00c6{&\\\u001f\u0010\u00d4\u00b0\u00d0}xe\u0010%\r\u00df\u00856\u0019\u0000%[(\u0082VG;&\u0015\u001c\u00d8u\u00c3\u00f0\u0006\u00cb\u00bb~\u00b8z\u00adH\u0000,\u00e5\u00d7\\}t]Y\u00ad\u008d\u00ea\u001e\u00f9\u00e7Nb\u00c1\u00e9\u00d8\u0086 \u0092)L\u00af\u00b8\u0004\u0000\u00a3\u001d\u00a4'\u00f1\u00ad\u0091\u00bd\u00ff\u00c4\u00bb u\u00a9*N\u001d1\u000f\u00d8f\u00ebi\u0089\u0016 \u00d3E\t\u00a0;H\u00b2\u009b\u0086\u00bb\u0002\u00a8>\u00e0\u0012\u009c\u00ad\u00e9\u00f3}\u001bX\u0014\u00eb\fY\u0003\u00b0\b|\u00a5i"
         .length();
      char c0 = 16;
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (k2) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     b = astring;
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00b32$\rH\u00d6\u00a8\u00b0\u0000_B\u00f6\u008aT\u00e7WV8\"\f\u00ff\u00aeU*";
                     int k = "\u00b32$\rH\u00d6\u00a8\u00b0\u0000_B\u00f6\u008aT\u00e7WV8\"\f\u00ff\u00aeU*".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = j++;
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
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[k2] = l2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[3];
                     J = new hm(null);
                     ItemStack itemstack = ItemStack.EMPTY;
                     Intrinsics.checkNotNullExpressionValue(ItemStack.EMPTY, a<"c">(27026, 1464807495760823257L ^ l1));
                     w = new ga(-1, i2, false, itemstack);
                     return;
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label45;
                  }

                  s1 = "U\u00ff+\u00e8\u00a5\u0083V\u008b\u0003Rc\u00f1@\u0001K\u009a\u0010\u00c995S\u0003\u00d0\u00ae1\u00b5:\u00cb\u00aa\u00f4\u00b7\u0006k";
                  k1 = "U\u00ff+\u00e8\u00a5\u0083V\u008b\u0003Rc\u00f1@\u0001K\u009a\u0010\u00c995S\u0003\u00d0\u00ae1\u00b5:\u00cb\u00aa\u00f4\u00b7\u0006k"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
         }
      }
   }

   public static void f(Module[] var0) {
      A = var0;
   }

   public static Module[] y() {
      return A;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13756;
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
            throw new RuntimeException("su/catlean/ga", exception);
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
         throw new RuntimeException("su/catlean/ga" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9336;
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
            throw new RuntimeException("su/catlean/ga", exception);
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
         throw new RuntimeException("su/catlean/ga" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
