package su.catlean.net;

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
import net.minecraft.network.protocol.Packet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class zx {
   @NotNull
   private final Packet g;
   private final long O;
   private static final long a = xf.a(2911762575393898271L, 327121693276627230L, MethodHandles.lookup().lookupClass()).a(161071021090243L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public zx(@NotNull Packet var1, long var2, long var4) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var1, a<"g">(1012, 7890461136045023287L ^ var4));
      super();
      this.g = var1;
      this.O = var2;
   }

   @NotNull
   public final Packet x() {
      return this.g;
   }

   public final long Q() {
      return this.O;
   }

   @NotNull
   public final Packet f() {
      return this.g;
   }

   public final long w() {
      return this.O;
   }

   @NotNull
   public final zx v(int var1, long var2, @NotNull Packet var4, long var5) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = i ^ 98022361305025L;
      Intrinsics.checkNotNullParameter(var4, a<"g">(29288, 3597965819693430514L ^ i));
      return new zx(var4, var5, j);
   }

   public static zx o(zx var0, Packet var1, long var2, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      int i = (int)((var5 ^ 106112254566135L) >>> 32);
      long j = (var5 ^ 106112254566135L) << 32 >>> 32;
      String s = xm.a<"m">(3236214067343884200L, var5);

      int k;
      label25: {
         label24: {
            try {
               k = var4 & 1;
               if (s != null) {
                  break label25;
               }

               if (k == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 3219693124127237690L, var5);
            }

            var1 = var0.g;
         }

         k = var4 & 2;
      }

      if (k != 0) {
         var2 = var0.O;
      }

      return var0.v(i, j, var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 126490572417420L;
      long j = this.O;
      Packet packet = this.g;
      return a<"g">(25477, 3416799762703121790L ^ i) + packet + a<"g">(29004, 5459724559358717878L ^ i) + j + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 52752792938096L;
      int j = this.g.hashCode();
      return j * (int)e + Long.hashCode(this.O);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zx.txt]
   }

   static {
      long k = a ^ 26543524970279L;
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
      String s = "\u00ccL\u00f0\u00fa\u0095\u0080k\u00e4nx\"I\u007fF~\u00c2\u0010cC\u0013\u00b4\u00a9\u00e2\u00dd\u0083\u00d0@\u0003\f\u0092\u0010\u00b5\u00a2";
      int j1 = "\u00ccL\u00f0\u00fa\u0095\u0080k\u00e4nx\"I\u007fF~\u00c2\u0010cC\u0013\u00b4\u00a9\u00e2\u00dd\u0083\u00d0@\u0003\f\u0092\u0010\u00b5\u00a2"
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
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 6303058307437577421L;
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

                  s = "\u00cd\u000b\u00fa\u00aa\u00ae\u0019\u00bbN5\u00e6\u00cb\u0016\u000b\u00ed\u00fdr\u008e\u00ee5Jo\u00c7\u000e\u0097*\r\u0003\u009d\u00dc\u00f4 b\u009f\u00e6^\u008d\u0010\u0093[\u00fd\u0018>T#\nJ\u0092w\nO\b\u00c9A\u009d\u00d3\u00ae\u00f9\u00b7\u00a2\u00de\u00cc\u0006[\u001f?";
                  j1 = "\u00cd\u000b\u00fa\u00aa\u00ae\u0019\u00bbN5\u00e6\u00cb\u0016\u000b\u00ed\u00fdr\u008e\u00ee5Jo\u00c7\u000e\u0097*\r\u0003\u009d\u00dc\u00f4 b\u009f\u00e6^\u008d\u0010\u0093[\u00fd\u0018>T#\nJ\u0092w\nO\b\u00c9A\u009d\u00d3\u00ae\u00f9\u00b7\u00a2\u00de\u00cc\u0006[\u001f?"
                     .length();
                  c0 = '(';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 24556;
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
            throw new RuntimeException("su/catlean/zx", exception);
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
         throw new RuntimeException("su/catlean/zx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
