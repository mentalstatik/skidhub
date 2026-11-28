package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.b;
import su.catlean.model.types.op;
import su.catlean.net.su;

public final class ta implements op {
   @NotNull
   public static final ta z;
   @NotNull
   private static final ConcurrentHashMap u;
   @NotNull
   private static final ConcurrentHashMap T;
   @NotNull
   private static final ConcurrentHashMap A;
   @NotNull
   private static final ConcurrentHashMap S;
   private static Module[] R;
   private static final long a = xf.a(9134822416659700264L, 4964402736249201911L, MethodHandles.lookup().lookupClass()).a(203068816773501L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Long[] f;
   private static final Map g;

   private ta() {
   }

   @NotNull
   public final ConcurrentHashMap u() {
      return S;
   }

   public final void J(long var1, @NotNull Pair var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"r">(20155, 7517395438756071230L ^ var1));
      this.z(((Number)var3.getFirst()).intValue(), lz.S());
      this.O(var3);
   }

   public final void K() {
      u.clear();
      T.clear();
      A.clear();
   }

   public final void s(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 114245545948166L;
      long j = lz.S();
      long k = ws.w(ws.K, null, 1, i, null) * b<"n">(8337, 7101615321060306545L ^ var1);
      u.entrySet().removeIf(ta::v);
      T.entrySet().removeIf(ta::H);
      A.entrySet().removeIf(ta::A);
      S.entrySet().removeIf(ta::t);
   }

   public final boolean Z(int var1) {
      return u.containsKey(var1);
   }

   public final long r(long var1, int var3) {
      var1 = a ^ var1;
      Object object = u.getOrDefault(var3, b<"n">(5182, 906996774318281229L ^ var1));
      Intrinsics.checkNotNullExpressionValue(object, a<"r">(21961, 1387165154277527929L ^ var1));
      return ((Number)object).longValue();
   }

   @Nullable
   public final Long z(int var1, long var2) {
      return u.putIfAbsent(var1, var2);
   }

   public final boolean N(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   private final void O(Pair var1) {
      T.compute(var1.getFirst(), ta::Y);
   }

   public final void V(int param1, char param2, @NotNull BlockPos param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   public final boolean Z(@NotNull BlockPos param1, long param2, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   @Nullable
   public final f9 Z(long param1, @NotNull Vec3 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   public final boolean l(long param1, @NotNull BlockPos param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   private static final boolean k(long var0, long var2, Entry var4) {
      long i = a ^ 97872782238670L;
      Module[] a_71 = xm.a<"m">(-5613695152278853569L, i);
      Intrinsics.checkNotNullParameter(var4, a<"r">(24257, 7030955497903521928L ^ i));
      Module[] a_7 = a_71;

      try {
         Object object = var4.getValue();
         Intrinsics.checkNotNullExpressionValue(object, a<"r">(9179, 8858951452184214943L ^ i));
         long k;
         int j = (k = var0 - ((Number)object).longValue() - var2) == 0L ? 0 : (k < 0L ? -1 : 1);
         if (a_7 != null) {
            return (boolean)j;
         }

         if (j > 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5560805160716948568L, i);
      }

      return (boolean)0;
   }

   private static final boolean v(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean h(Entry var0) {
      long i = a ^ 48141986476925L;
      long i1 = i ^ 84803114396588L;
      int j = (int)((i ^ 84803114396588L) >>> 32);
      int k = (int)((i ^ 84803114396588L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"r">(689, 2042901430322809928L ^ i));
      return ((f9)var0.getValue()).Y(j, k, (char)l);
   }

   private static final boolean H(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean b(Entry var0) {
      long i = a ^ 136302909157400L;
      long i1 = i ^ 32020390062281L;
      int j = (int)((i ^ 32020390062281L) >>> 32);
      int k = (int)((i ^ 32020390062281L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"r">(689, 2042813686027685677L ^ i));
      return ((f9)var0.getValue()).Y(j, k, (char)l);
   }

   private static final boolean A(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean l(Entry var0) {
      long i = a ^ 91698116336337L;
      long j = i ^ 7535097290555L;
      Module[] a_71 = xm.a<"m">(794652673752928544L, i);
      Intrinsics.checkNotNullParameter(var0, a<"r">(689, 2042840550446556644L ^ i));
      Module[] a_7 = a_71;

      try {
         long k = lz.S();
         Object object = var0.getValue();
         Intrinsics.checkNotNullExpressionValue(object, a<"r">(20641, 1915583567656466425L ^ i));
         double d0;
         int l = (d0 = k - ((Number)object).longValue() - Math.max(ws.w(ws.K, null, 1, j, null) * 1.5, 50.0)) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1);
         if (a_7 != null) {
            return (boolean)l;
         }

         if (l > 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 849780989961114295L, i);
      }

      return (boolean)0;
   }

   private static final boolean t(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final f9 v(Pair param0, int param1, f9 param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   private static final f9 Y(Function2 var0, Object var1, Object var2) {
      return var0.invoke(var1, var2);
   }

   private static final f9 q(BlockPos param0, boolean param1, BlockPos param2, f9 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ta.txt]
   }

   private static final f9 L(Function2 var0, Object var1, Object var2) {
      return (f9)var0.invoke(var1, var2);
   }

   private static final boolean d(Vec3 var0, BlockPos var1) {
      long i = a ^ 14117685776023L;
      int j = (int)((i ^ 31601037627215L) >>> 32);
      int k = (int)((i ^ 31601037627215L) << 32 >>> 32);
      Module[] a_7 = xm.a<"m">(-2359477372629531290L, i);

      try {
         Intrinsics.checkNotNull(var1);
         double d0;
         int l = (d0 = var0.distanceToSqr(n0.V(j, var1, k)) - 0.3) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1);
         if (a_7 != null) {
            return (boolean)l;
         }

         if (l < 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2338114775042439439L, i);
      }

      return (boolean)0;
   }

   private static final boolean E(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 139130737021488L;
      xm.a<"m">(null, -4370855002621566898L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[18];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ta/1.txt>";
      int k1 = 1813 /* encrypted table #0, raw/blobs/ta/0.txt */;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[18];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "!\u00a3\u0094\u00c6\u00e0\t\u00eb\u00e4@b\"\u0086\u00e3DS\u0001";
                     int k = "!\u00a3\u0094\u00c6\u00e0\t\u00eb\u00e4@b\"\u0086\u00e3DS\u0001".length();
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
                     f = new Long[2];
                     z = new ta();
                     u = new ConcurrentHashMap();
                     T = new ConcurrentHashMap();
                     A = new ConcurrentHashMap();
                     S = new ConcurrentHashMap();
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

                  s1 = "\u00f9\u00bf\u000f-Ax1\u0092\u00da_\u00e7H\u00e0\u00e1U\u00de\u00a3RO.\u00dc\u00d0\u0099\u009e9\u00fe\u00a5\u00e8h\u00f6\u007f\u00d7(= \u001e\u00c7\u00e5Bm\u00eb\u000f\u00ae\u00eb\u00ba9Z\u008fh\u0013\u0099\u00d1\u00ef\u00d4\u0089\u000e\u0085\u00d5u\u008a\u00c3\u00a0g6q\u00aaU\u0016\u00c2G\u001c\u00b5\u00ee";
                  k1 = "\u00f9\u00bf\u000f-Ax1\u0092\u00da_\u00e7H\u00e0\u00e1U\u00de\u00a3RO.\u00dc\u00d0\u0099\u009e9\u00fe\u00a5\u00e8h\u00f6\u007f\u00d7(= \u001e\u00c7\u00e5Bm\u00eb\u000f\u00ae\u00eb\u00ba9Z\u008fh\u0013\u0099\u00d1\u00ef\u00d4\u0089\u000e\u0085\u00d5u\u008a\u00c3\u00a0g6q\u00aaU\u0016\u00c2G\u001c\u00b5\u00ee"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   public static void d(Module[] var0) {
      R = var0;
   }

   public static Module[] l() {
      return R;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27904;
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
            throw new RuntimeException("su/catlean/ta", exception);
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
         throw new RuntimeException("su/catlean/ta" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 12169;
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
            throw new RuntimeException("su/catlean/ta", exception);
         }

         long k = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         f[i] = k;
      }

      return f[i];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      long k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(long.class, k);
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
         throw new RuntimeException("su/catlean/ta" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
