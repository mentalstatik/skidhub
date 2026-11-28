package su.catlean.model;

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
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.game.z;

public final class lo {
   @NotNull
   public static final lo C;
   @NotNull
   private static final z E;
   private static final long a = xf.a(-2436938757852769122L, -2974808517871211199L, MethodHandles.lookup().lookupClass()).a(71914064960514L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private lo() {
   }

   @NotNull
   public final List K(long var1) {
      var1 = a ^ var1;
      long l = var1 ^ 113920335446712L;
      int i = (int)((var1 ^ 113920335446712L) >>> 56);
      int j = (int)((var1 ^ 113920335446712L) << 8 >>> 32);
      int k = (int)(l << 40 >>> 40);
      return un.W.r().G((byte)i, j, k).J();
   }

   @Flow
   private final void R(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lo.txt]
   }

   private final boolean B(long param1, zs param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lo.txt]
   }

   public final boolean g(@NotNull zs var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 80261145550634L;
      Intrinsics.checkNotNullParameter(var1, a<"m">(21854, 9139686417100745007L ^ var2));
      return this.K(i).remove(var1);
   }

   public final boolean Z(long var1, @NotNull zs var3) {
      var1 = a ^ var1;
      long i = var1 ^ 3141459678914L;
      Intrinsics.checkNotNullParameter(var3, a<"m">(13350, 2550806324367491514L ^ var1));
      return this.K(i).add(var3);
   }

   public final int f(@NotNull String param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lo.txt]
   }

   static {
      long l1 = a ^ 74946027402714L;
      long i2 = l1 ^ 29905097499240L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/lo/1.txt>";
      int k1 = 942 /* encrypted table #0, raw/blobs/lo/0.txt */;
      char c0 = ' ';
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
                     c = new String[11];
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
                     String s = "N\u00a6\u00bd\u0091N\u00e1\u00b8\u00dd\u00c26k\u0018H\u008b\u00ff\u00af\u00c0K-\u009f\u00812\u00ca\u009c";
                     int k = "N\u00a6\u00bd\u0091N\u00e1\u00b8\u00dd\u00c26k\u0018H\u008b\u00ff\u00af\u00c0K-\u009f\u00812\u00ca\u009c".length();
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
                     C = new lo();
                     E = new z(a<"m">(24460, 6431633874719263929L ^ l1), i2, b<"a">(25947, 5580893955002299032L ^ l1), b<"a">(28767, 9203827707204298655L ^ l1));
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

                  s1 = "va\u00e1\u0018\u008a\u00c6PA\t\u00a4\u00b9h\\\u0081\u0095\u00f2(y?s\u00d8\u00dds\u00c6\u008f\u00a3~\u00b2\u00f6V){ Q3\u0090G\u0016z\u00b0\u0081\u008a\u00ea\u001d\r\u00cb\u00cb?\u00b1\u00cc\u00b0\u00a7\u00db\r;\u0086\u00e3Gx|j|\u00ac7\u00f8";
                  k1 = "va\u00e1\u0018\u008a\u00c6PA\t\u00a4\u00b9h\\\u0081\u0095\u00f2(y?s\u00d8\u00dds\u00c6\u008f\u00a3~\u00b2\u00f6V){ Q3\u0090G\u0016z\u00b0\u0081\u008a\u00ea\u001d\r\u00cb\u00cb?\u00b1\u00cc\u00b0\u00a7\u00db\r;\u0086\u00e3Gx|j|\u00ac7\u00f8"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4383;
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
            throw new RuntimeException("su/catlean/lo", exception);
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
         throw new RuntimeException("su/catlean/lo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 5613;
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
            throw new RuntimeException("su/catlean/lo", exception);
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
         throw new RuntimeException("su/catlean/lo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
