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
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

final class ld {
   @NotNull
   private final Vec3 H;
   private final long b;
   @NotNull
   private final Item g;
   private static final long a = xf.a(510522493566712099L, 8697866279812705063L, MethodHandles.lookup().lookupClass()).a(254258693154431L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] h;
   private static final Map i;

   public ld(@NotNull Vec3 var1, long var2, long var4, @NotNull Item var6) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var1, a<"t">(4178, 4348602926992072342L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"t">(23024, 4397743370430437169L ^ var4));
      super();
      this.H = var1;
      this.b = var2;
      this.g = var6;
   }

   @NotNull
   public final Vec3 W() {
      return this.H;
   }

   public final long t() {
      return this.b;
   }

   @NotNull
   public final Item P() {
      return this.g;
   }

   @NotNull
   public final Vec3 m() {
      return this.H;
   }

   public final long h() {
      return this.b;
   }

   @NotNull
   public final Item C() {
      return this.g;
   }

   @NotNull
   public final ld E(@NotNull Vec3 var1, long var2, @NotNull Item var4, char var5, long var6) {
      long ix = ((long)var5 << 48 | var6 << 16 >>> 16) ^ a;
      long j = ix ^ 105461631750824L;
      Intrinsics.checkNotNullParameter(var1, a<"t">(2500, 7388677451380241589L ^ ix));
      Intrinsics.checkNotNullParameter(var4, a<"t">(8351, 4273374858797817321L ^ ix));
      return new ld(var1, var2, j, var4);
   }

   public static ld W(ld var0, long var1, Vec3 var3, long var4, Item var6, int var7, Object var8) {
      var1 = a ^ var1;
      int ix = (int)((var1 ^ 6013984961142L) >>> 48);
      long j = (var1 ^ 6013984961142L) << 16 >>> 16;
      int[] aint = xm.a<"m">(-3961054501968720650L, var1);

      int k;
      label41: {
         label40: {
            try {
               k = var7 & 1;
               if (aint != null) {
                  break label41;
               }

               if (k == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -3961664894325073607L, var1);
            }

            var3 = var0.H;
         }

         k = var7 & 2;
      }

      label32: {
         label31: {
            try {
               if (aint != null) {
                  break label32;
               }

               if (k == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -3961664894325073607L, var1);
            }

            var4 = var0.b;
         }

         k = var7 & 4;
      }

      if (k != 0) {
         var6 = var0.g;
      }

      return var0.E(var3, var4, var6, (char)ix, j);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 107869794229474L;
      Item item = this.g;
      long j = this.b;
      Vec3 vec3 = this.H;
      return a<"t">(32440, 7256504982916080942L ^ ix)
         + vec3
         + a<"t">(10343, 2550038860665353200L ^ ix)
         + j
         + a<"t">(12238, 7445976640734721118L ^ ix)
         + item
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 8409655908153L;
      int j = this.H.hashCode();
      j = j * b<"m">(12648, 1612300643953093998L ^ ix) + Long.hashCode(this.b);
      return j * b<"m">(11050, 6546216916473493293L ^ ix) + this.g.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ld.txt]
   }

   static {
      long i1 = a ^ 1425625676803L;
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
      String s1 = ";p\u00bb\u0017\u00cfF\"a\u0000\u00d9\u00c6\u00a7Mr\u00e4\u001e\u0010L\u00a7\u00b6\u009e\u00a8~[\u008ab\u00d5\u0015]@\u00bd\u0015j \u00bf\u00d3\u00c7\u00e1\u00e0\u009cc8IR\u00a0\u00f6\u00cf\u00ce\u009e\u00f2\u0010$\u0017\u00dex\u00fd\u0002$\u00af\u0093\u00c8\u00baM\u000eE\u00f8 \u00a5\u00e4\u00ac\u00c1\u009f\u00c39u\u00ef\u0006\u00c7\u0087\u00da\u0099\u00e5\u0005\u001fM\u00a7q\u0091\u009c\u00day\u00ca\u00e6\u0001\u0015\u00cdF\u00c7-\u0010\u0090\u0003\u0096\u0003\u00a5\u00107x\u0093\u00ca\u00b0\u00ce\u0010\u00e9\u0003\u00f8";
      int l1 = ";p\u00bb\u0017\u00cfF\"a\u0000\u00d9\u00c6\u00a7Mr\u00e4\u001e\u0010L\u00a7\u00b6\u009e\u00a8~[\u008ab\u00d5\u0015]@\u00bd\u0015j \u00bf\u00d3\u00c7\u00e1\u00e0\u009cc8IR\u00a0\u00f6\u00cf\u00ce\u009e\u00f2\u0010$\u0017\u00dex\u00fd\u0002$\u00af\u0093\u00c8\u00baM\u000eE\u00f8 \u00a5\u00e4\u00ac\u00c1\u009f\u00c39u\u00ef\u0006\u00c7\u0087\u00da\u0099\u00e5\u0005\u001fM\u00a7q\u0091\u009c\u00day\u00ca\u00e6\u0001\u0015\u00cdF\u00c7-\u0010\u0090\u0003\u0096\u0003\u00a5\u00107x\u0093\u00ca\u00b0\u00ce\u0010\u00e9\u0003\u00f8"
         .length();
      char c0 = 16;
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
                     c = astring;
                     d = new String[7];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "DL\u00bb\u00b7\u00b5\u00dd\u00ea\u00ee\u0012\u0090\u00e3\u00c2\u0090\u00d2\u00c6/";
                     int k = "DL\u00bb\u00b7\u00b5\u00dd\u00ea\u00ee\u0012\u0090\u00e3\u00c2\u0090\u00d2\u00c6/".length();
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

                     f = along;
                     h = new Integer[2];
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

                  s1 = "\u0085\u001e\u0011b#}\u00c2\u00eb\u008a\u00d3oq1\u00ee\u00fa\u00d9\u00102\u0010*\u00ac\u00a8a\u009b\u00b7\u0096PB\u00dd/ \u00dc\u000f";
                  l1 = "\u0085\u001e\u0011b#}\u00c2\u00eb\u008a\u00d3oq1\u00ee\u00fa\u00d9\u00102\u0010*\u00ac\u00a8a\u009b\u00b7\u0096PB\u00dd/ \u00dc\u000f"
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
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9839;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ld", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/ld" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10791;
      if (h[ix] == null) {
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
         long j = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ld", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/ld" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
