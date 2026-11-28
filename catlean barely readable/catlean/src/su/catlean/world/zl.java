package su.catlean.world;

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
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class zl {
   @NotNull
   private final BlockPos T;
   @NotNull
   private final Vec3 L;
   @NotNull
   private final Direction C;
   private static final long a = xf.a(2136921646551209488L, -3867121875321454359L, MethodHandles.lookup().lookupClass()).a(188742999909432L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public zl(@NotNull BlockPos var1, int var2, int var3, @NotNull Vec3 var4, @NotNull Direction var5, char var6) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"e">(22198, 7863776800136426552L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"e">(11058, 4475558651720927664L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"e">(9736, 3565353856773850249L ^ i));
      super();
      this.T = var1;
      this.L = var4;
      this.C = var5;
   }

   @NotNull
   public final BlockPos o() {
      return this.T;
   }

   @NotNull
   public final Vec3 m() {
      return this.L;
   }

   @NotNull
   public final Direction r() {
      return this.C;
   }

   @NotNull
   public final BlockPos h() {
      return this.T;
   }

   @NotNull
   public final Vec3 y() {
      return this.L;
   }

   @NotNull
   public final Direction A() {
      return this.C;
   }

   @NotNull
   public final zl p(@NotNull BlockPos var1, long var2, @NotNull Vec3 var4, @NotNull Direction var5, short var6) {
      long i = (var2 << 16 | (long)var6 << 48 >>> 48) ^ a;
      long i1 = i ^ 83892775556997L;
      int j = (int)((i ^ 83892775556997L) >>> 32);
      int k = (int)((i ^ 83892775556997L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"e">(19519, 1453210836089954550L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"e">(2651, 1889432424306321040L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"e">(30103, 3728544007452711257L ^ i));
      return new zl(var1, j, k, var4, var5, (char)l);
   }

   public static zl t(byte var0, zl var1, BlockPos var2, Vec3 var3, int var4, Direction var5, int var6, int var7, Object var8) {
      long i = ((long)var0 << 56 | (long)var4 << 32 >>> 8 | (long)var7 << 40 >>> 40) ^ a;
      long j = (i ^ 120829591575349L) >>> 16;
      int k = (int)((i ^ 120829591575349L) << 48 >>> 48);
      boolean flag = xm.a<"m">(-7581991257743541279L, i);

      int l;
      label41: {
         label40: {
            try {
               l = var6 & 1;
               if (flag) {
                  break label41;
               }

               if (l == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -7614829863485428961L, i);
            }

            var2 = var1.T;
         }

         l = var6 & 2;
      }

      label32: {
         label31: {
            try {
               if (flag) {
                  break label32;
               }

               if (l == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -7614829863485428961L, i);
            }

            var3 = var1.L;
         }

         l = var6 & 4;
      }

      if (l != 0) {
         var5 = var1.C;
      }

      return var1.p(var2, j, var3, var5, (short)k);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 13381740213010L;
      Direction direction = this.C;
      Vec3 vec3 = this.L;
      BlockPos blockpos = this.T;
      return a<"e">(23866, 3647049080813915791L ^ i)
         + blockpos
         + a<"e">(18913, 8934174559768025683L ^ i)
         + vec3
         + a<"e">(12480, 1801490102421513079L ^ i)
         + direction
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 130534191906599L;
      int j = this.T.hashCode();
      j = j * b<"c">(9420, 7076767110350880151L ^ i) + this.L.hashCode();
      return j * b<"c">(10718, 6859770383166222468L ^ i) + this.C.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zl.txt]
   }

   static {
      long i1 = a ^ 128042517924053L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int k1 = 0;
      String s1 = "\u00d0+\u0080X\u0003\u0084b\u00ef\u000e\u00fd\u008c\u00dd\u0094+j\u00a6\u0018\u009c\u00d6p\u00a4|\u00f0V\u009d\u00a4\u00e1\u008e\u001d\u00ee\"\u00c8z\u00ddOyt\u001c\u00e7\u0002^\u0010\u0015\u008a\u00c9A\u009f\u00f6\u0083y\u00acl9;\u009a\u0018x>\u0010\u00ca\u008f\u00e5\u00be#+\u0001\u00a6M-]z\u0087\u00ecNB\u0010\u0002'\u00c5\u00eb^\u00ffz\u001e\u00fa\u0015\u009c3\u0010\u00c7\n[\u0010\u0082\u00fb\u00ea5\u0091\u00c1K\u0014k\u00903\u00de\u0014m\u00cd\u00d8 \u001f\u0002\ni\u00cd\u008a\u00e5z+\u00e6\u008a\u0007\u0003\u0080\u0016^Q\u0098\u00ee_ \u00ea\u00f7\t:\u00d6,G\u00db^31";
      int l1 = "\u00d0+\u0080X\u0003\u0084b\u00ef\u000e\u00fd\u008c\u00dd\u0094+j\u00a6\u0018\u009c\u00d6p\u00a4|\u00f0V\u009d\u00a4\u00e1\u008e\u001d\u00ee\"\u00c8z\u00ddOyt\u001c\u00e7\u0002^\u0010\u0015\u008a\u00c9A\u009f\u00f6\u0083y\u00acl9;\u009a\u0018x>\u0010\u00ca\u008f\u00e5\u00be#+\u0001\u00a6M-]z\u0087\u00ecNB\u0010\u0002'\u00c5\u00eb^\u00ffz\u001e\u00fa\u0015\u009c3\u0010\u00c7\n[\u0010\u0082\u00fb\u00ea5\u0091\u00c1K\u0014k\u00903\u00de\u0014m\u00cd\u00d8 \u001f\u0002\ni\u00cd\u008a\u00e5z+\u00e6\u008a\u0007\u0003\u0080\u0016^Q\u0098\u00ee_ \u00ea\u00f7\t:\u00d6,G\u00db^31"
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
                     b = astring;
                     c = new String[9];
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
                     String s = "\u00fa\u00b1\u008c\u0089\u0082\u00fa\n\u00e4\u00ba\u00dd\u00bf\u00e5\u00fe\u0019\u00f8\r";
                     int k = "\u00fa\u00b1\u008c\u0089\u0082\u00fa\n\u00e4\u00ba\u00dd\u00bf\u00e5\u00fe\u0019\u00f8\r".length();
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

                  s1 = "hH\u009d\u00e6\u009d\u0095\u00b5\u00dc\u0082\u0093m\u00d6)\u00cf\u00c0\u00dc\u0010\u00fc16\u00ab\u00837\u00d2\u00a6\u0086\u00fd\u00a4d\u0012\u00fd\u0019\u00bb";
                  l1 = "hH\u009d\u00e6\u009d\u0095\u00b5\u00dc\u0082\u0093m\u00d6)\u00cf\u00c0\u00dc\u0010\u00fc16\u00ab\u00837\u00d2\u00a6\u0086\u00fd\u00a4d\u0012\u00fd\u0019\u00bb"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31086;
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
            throw new RuntimeException("su/catlean/zl", exception);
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
         throw new RuntimeException("su/catlean/zl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16308;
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
            throw new RuntimeException("su/catlean/zl", exception);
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
         throw new RuntimeException("su/catlean/zl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
