package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class da {
   private static int[] g;
   private static final long a = xf.a(-69184439954434437L, 2284188514377724727L, MethodHandles.lookup().lookupClass()).a(274917185487511L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map h;

   public static final void e(@NotNull Module var0, long var1, @NotNull Object var3) {
      var1 = a ^ var1;
      long i = var1 ^ 59378961485362L;
      Intrinsics.checkNotNullParameter(var0, a<"z">(29614, 4767564830858393532L ^ var1));
      Intrinsics.checkNotNullParameter(var3, "m");
      D(var0, var3.toString(), i, null, 0, null, b<"c">(31624, 8179839548985251320L ^ var1), null);
   }

   public static final void t(@NotNull Module var0, long var1, @NotNull String var3, @NotNull gi var4, int var5, char var6, @Nullable ItemStack var7) {
      long i = (var1 << 16 | (long)var6 << 48 >>> 48) ^ a;
      long j = i ^ 23272700508816L;
      Intrinsics.checkNotNullParameter(var0, a<"z">(29614, 4767555403445100211L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"z">(17783, 3635762175880128621L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"z">(12188, 7744673152556761735L ^ i));
      vo.W.O(var0.B(), j, var3, var5, var4, var7);
   }

   public static final void l(long var0, @NotNull Module var2, @NotNull Object var3) {
      var0 = a ^ var0;
      long i = var0 ^ 47109163393347L;
      Intrinsics.checkNotNullParameter(var2, a<"z">(23982, 2407762701841927798L ^ var0));
      Intrinsics.checkNotNullParameter(var3, "m");
      T(var2, var3.toString(), false, i, 2, null);
   }

   public static final void l(@NotNull Module param0, long param1, @NotNull String param3, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/da.txt]
   }

   @NotNull
   public static final String g(@NotNull Module var0, @NotNull String var1, int var2, @NotNull Object[] var3, short var4, char var5, boolean var6) {
      long i = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 134927302876145L;
      Intrinsics.checkNotNullParameter(var0, a<"z">(29614, 4767614230219653280L ^ i));
      int[] aint1 = xm.a<"m">(7235711001041128964L, i);
      Intrinsics.checkNotNullParameter(var1, a<"z">(2645, 4275159805417748822L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"z">(26016, 7521622833284028075L ^ i));
      int[] aint = aint1;

      String s1;
      label40: {
         try {
            t9 = t9.a;
            if (var6) {
               s1 = a<"z">(29819, 7479310152479803258L ^ i);
               break label40;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 7218604170542694709L, i);
         }

         s1 = var0.Z().U() + "." + var0.g();
      }

      String s = a<"z">(1799, 8358567814037697543L ^ i) + s1 + "." + var1;
      t9 t9x = t9;
      boolean flag = false;
      Object[] aobject1 = var3;
      Collection collection1 = new ArrayList(var3.length);
      boolean flag1 = false;
      int l = 0;
      int i1 = var3.length;

      label32:
      while (true) {
         if (l < i1) {
            Object object = aobject1[l];
            collection2 = collection1;
            if (aint == null) {
               break;
            }

            boolean flag2 = false;
            Intrinsics.checkNotNull(object, a<"z">(6287, 3015703559809690496L ^ i));
            collection1.add(object);

            int k;
            do {
               l++;
               if (aint != null) {
                  continue label32;
               }

               k = xm.a<"m">(7253512487892294627L, i);
               k++;
            } while (var5 < 0);

            xm.a<"m">(k, 7252523782568275378L, i);
         }

         collection2 = collection1;
         break;
      }

      List list = (List)collection2;
      Collection collection = list;
      flag = false;
      Object[] aobject = collection.toArray(new Object[0]);
      return t9x.u(s, j, Arrays.copyOf(aobject, aobject.length));
   }

   private static final void c(Component var0) {
      long i = a ^ 114219484462726L;
      long j = i ^ 80636920749434L;
      lz.l(j).sendSystemMessage(var0);
   }

   public static void n(int[] var0) {
      g = var0;
   }

   public static int[] k() {
      return g;
   }

   static {
      long l1 = a ^ 95199201035048L;
      int[] aint = new int[1];
      xm.a<"m">(aint, -7494809100959283730L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/da/1.txt>";
      int k1 = 1052 /* encrypted table #0, raw/blobs/da/0.txt */;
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
                     c = new String[12];
                     h = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00a1xS\u001d+A1\u00d9\u009aiP\u008d\u0080p\u00ec\u00ea";
                     int k = "\u00a1xS\u001d+A1\u00d9\u009aiP\u008d\u0080p\u00ec\u00ea".length();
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "K'[\u001cF\u008dp\u00d4u\u009b\u00a0\u00a4K\u00ca\u000e\u00d5L\u00ed\u00df\u00eb,{\u00e3\u0001\u00102\u00e5\u00a9\u00ccKfx\u00d4\u00c8\u00f2\u0017/\u0086\u00ce\u00f0\u00da";
                  k1 = "K'[\u001cF\u008dp\u00d4u\u009b\u00a0\u00a4K\u00ca\u000e\u00d5L\u00ed\u00df\u00eb,{\u00e3\u0001\u00102\u00e5\u00a9\u00ccKfx\u00d4\u00c8\u00f2\u0017/\u0086\u00ce\u00f0\u00da"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5779;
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
            throw new RuntimeException("su/catlean/da", exception);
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
         throw new RuntimeException("su/catlean/da" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15605;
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
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/da", exception);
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
         throw new RuntimeException("su/catlean/da" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
