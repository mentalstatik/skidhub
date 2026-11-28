package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.types.op;

public final class nq implements op {
   @NotNull
   public static final nq Y;
   private static String[] Q;
   private static final long a = xf.a(8193295481963310322L, 2129940755102659527L, MethodHandles.lookup().lookupClass()).a(138365625742384L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private nq() {
   }

   public final int o(@NotNull Player var1, int var2, int var3, char var4) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 100563070301614L;
      long l1 = i ^ 140318074557957L;
      int k = (int)((i ^ 140318074557957L) >>> 48);
      int l = (int)((i ^ 140318074557957L) << 16 >>> 48);
      int i1 = (int)(l1 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var1, a<"o">(14320, 6125029467340457533L ^ i));
      int j1 = ws.w(ws.K, null, 1, j, null);
      int k1 = ws.K.L((char)k, var1, (char)l, i1);
      float fx = 0.12857F * (j1 + k1) - b<"b">(11178, 5537593515085078865L ^ i);
      return RangesKt.coerceIn(MathKt.roundToInt(fx), 0, b<"b">(18498, 5768710827477615288L ^ i));
   }

   public final boolean V(@NotNull Player param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/nq.txt]
   }

   public final boolean x(long param1, @NotNull Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/nq.txt]
   }

   @NotNull
   public final List a(long param1, @NotNull Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/nq.txt]
   }

   public final boolean H(@NotNull Vec3 var1, @NotNull Vec3 var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 27412021440155L;

      try {
         Intrinsics.checkNotNullParameter(var1, a<"o">(14057, 5913037803259612512L ^ var3));
         Intrinsics.checkNotNullParameter(var2, a<"o">(15219, 1864663846019743997L ^ var3));
         if (qh.e(qh.C, var1, i, var2, false, null, null, b<"b">(6881, 1943262525256440411L ^ var3), null) == null) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6063369436042863506L, var3);
      }

      return false;
   }

   public final boolean u(long param1, @NotNull Player param3, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/nq.txt]
   }

   public final boolean w(long var1, @NotNull Player var3) {
      var1 = a ^ var1;
      long i = var1 ^ 19651319596778L;
      long j = var1 ^ 114504184800734L;
      Intrinsics.checkNotNullParameter(var3, a<"o">(1609, 2513382652053340884L ^ var1));
      return Intrinsics.areEqual(lz.M(i).getBlockState(BlockPos.containing((Position)VelocityBase.X.h((Entity)var3, j))).getBlock(), Blocks.SWEET_BERRY_BUSH);
   }

   static {
      long l1 = a ^ 90625972362538L;
      String[] astring1 = new String[5];
      xm.a<"m">(astring1, -6418509640071228749L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "\u00deCe\u0095\u0082\u00c0u\u0084o\u00ef+\u00bc\u00bc\u00a8\u001a\u007f \u00e2\u0019\f\u009a/\u00e3z\u00e7\u007f\u009b\u0084\u00cfG_b\u0019\u00e8\u00de$\u0016\u0089$uqy\u0001\u00ca\u00a6\u00f2\u0003Z\u00f3\u0010\u00ad\u00c3\u0097\u00eez\u00f5\u0012\u00f6eC<2ug\u0087\u00e5\u0010~0\u0003=\u00ca\u00a4H\u0087\u0010L/\u00a6Z\u00a8v\u00f2\u0010\u008aR\u008c\u001f\u00f0\t#\u00c6L\u009e\u00d3Qin)\u0091\u0010\u000e;\u0012p\u00d85\u00b0\u0083\u00f4\u008e\u00f0\u0093\u00af\u00ff9B";
      int k1 = "\u00deCe\u0095\u0082\u00c0u\u0084o\u00ef+\u00bc\u00bc\u00a8\u001a\u007f \u00e2\u0019\f\u009a/\u00e3z\u00e7\u007f\u009b\u0084\u00cfG_b\u0019\u00e8\u00de$\u0016\u0089$uqy\u0001\u00ca\u00a6\u00f2\u0003Z\u00f3\u0010\u00ad\u00c3\u0097\u00eez\u00f5\u0012\u00f6eC<2ug\u0087\u00e5\u0010~0\u0003=\u00ca\u00a4H\u0087\u0010L/\u00a6Z\u00a8v\u00f2\u0010\u008aR\u008c\u001f\u00f0\t#\u00c6L\u009e\u00d3Qin)\u0091\u0010\u000e;\u0012p\u00d85\u00b0\u0083\u00f4\u008e\u00f0\u0093\u00af\u00ff9B"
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u000b\u0087\u00eb\u008f/\u000f\u001eQF\u0084\u009d\u00ed\u0090\"\u00cb\u0012}v\u00c3\u00be\u0010,\u00ac\u00d8";
                     int k = "\u000b\u0087\u00eb\u008f/\u000f\u001eQF\u0084\u009d\u00ed\u0090\"\u00cb\u0012}v\u00c3\u00be\u0010,\u00ac\u00d8".length();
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
                     Y = new nq();
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = " !\u00bd\u001e\u0004\u0088\bU=\u0011\u00d6\u00a3\u0082-pcg]'\u00cen\u0098\u0018\"(\u00f98\u00f0\u00c5\u0017\u000e\u009e\u0083\u0083\u00b3g\u00b6}\u00a7\u00eb!\u00ec\u00c6\u001f\u00e4\u00d6\u00bb.\u008cX\u00defE\u00de\u00cbJ\u000b\u00c1T\u00fey\u00bd\u00ff\u001f\u00db";
                  k1 = " !\u00bd\u001e\u0004\u0088\bU=\u0011\u00d6\u00a3\u0082-pcg]'\u00cen\u0098\u0018\"(\u00f98\u00f0\u00c5\u0017\u000e\u009e\u0083\u0083\u00b3g\u00b6}\u00a7\u00eb!\u00ec\u00c6\u001f\u00e4\u00d6\u00bb.\u008cX\u00defE\u00de\u00cbJ\u000b\u00c1T\u00fey\u00bd\u00ff\u001f\u00db"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   public static void u(String[] var0) {
      Q = var0;
   }

   public static String[] j() {
      return Q;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 20751;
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
            throw new RuntimeException("su/catlean/nq", exception);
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
         throw new RuntimeException("su/catlean/nq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 10811;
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
            throw new RuntimeException("su/catlean/nq", exception);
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
         throw new RuntimeException("su/catlean/nq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
