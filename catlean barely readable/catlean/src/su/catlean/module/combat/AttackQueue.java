package su.catlean.module.combat;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class AttackQueue extends Module {
   @NotNull
   public static final AttackQueue T;
   @NotNull
   private static final ConcurrentLinkedQueue r;
   private static float g;
   private static float Y;
   private static int q;
   private static File S;
   private static final long a = xf.a(-3188728494147439340L, -8444191909132118717L, MethodHandles.lookup().lookupClass()).a(235025378829900L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AttackQueue(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 34359075427295L;
      super(b<"o">(20060, 5777566411710521225L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   public final int V() {
      return q;
   }

   public final void u(int var1) {
      q = var1;
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AttackQueue.txt]
   }

   @Flow
   private final void f(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AttackQueue.txt]
   }

   private final void A(String var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 118771436276417L;

      try {
         r.add(var1);
         if (r.size() >= c<"d">(9887, 1730532063227891723L ^ var2)) {
            this.C(ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2735893187343297098L, var2);
      }
   }

   private final void C(long var1) {
      var1 = a ^ var1;
      int[] aint = xm.a<"m">(2138088935401232373L, var1);

      try {
         FileWriter filewriter2;
         FileWriter filewriter3;
         File file1;
         try {
            filewriter2 = new FileWriter;
            filewriter3 = filewriter2;
            file1 = S;
            if (S == null) {
               Intrinsics.throwUninitializedPropertyAccessException(b<"o">(1323, 5101441716063500414L ^ var1));
               file1 = null;
            }
         } catch (Throwable throwable4) {
            throw xm.a<"m">(throwable4, 2119860158302327509L, var1);
         }

         filewriter3./* $VF: Unable to resugar constructor */<init>(file1, true);
         var filewriter = filewriter2;
         Throwable throwable = null;

         try {
            FileWriter filewriter1 = filewriter;
            boolean flag = false;

            while (true) {
               boolean flag1;
               if (!r.isEmpty()) {
                  try {
                     flag1 = true;
                     if (var1 >= 0L && aint != null) {
                     }
                  } catch (Throwable throwable1) {
                     throw xm.a<"m">(throwable1, 2119860158302327509L, var1);
                  }
               } else {
                  flag1 = false;
               }

               try {
                  if (!flag1) {
                     break;
                  }

                  filewriter1.append((CharSequence)r.poll());
                  filewriter1.append("\n");
                  if (aint != null) {
                     continue;
                  }
               } catch (Throwable throwable2) {
                  throw xm.a<"m">(throwable2, 2119860158302327509L, var1);
               }

               if (var1 < 0L) {
               }
               break;
            }

            Unit unit = Unit.INSTANCE;
         } catch (Throwable throwable3) {
            throwable = throwable3;
            throw throwable3;
         } finally {
            CloseableKt.closeFinally(filewriter, throwable);
         }
      } catch (IOException ioexception) {
         System.out.println(b<"o">(16393, 7471920907253202262L ^ var1) + ioexception.getMessage());
      }
   }

   static {
      long l1 = a ^ 76613728957522L;
      long i2 = l1 ^ 11832431281165L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AttackQueue/1.txt>";
      int k1 = 3519 /* encrypted table #0, raw/blobs/AttackQueue/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k2) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     c = astring;
                     d = new String[15];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "\u00a6/\u00b5\u000f \u0017\u00e6\u00bd4\u008a)\u00d9XI\u00b1\u00ce\u00c2\u00c6\u00d7\u00a7gg\u00d9j";
                     int k = "\u00a6/\u00b5\u000f \u0017\u00e6\u00bd4\u008a)\u00d9XI\u00b1\u00ce\u00c2\u00c6\u00d7\u00a7gg\u00d9j".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = jx++;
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

                     h = along;
                     i = new Integer[3];
                     T = new AttackQueue(i2);
                     r = new ConcurrentLinkedQueue();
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

                  s1 = "d\u0091\u0089\u0097\u00c6\u00f4F;\u00ac2\u0015n\u00c6\u00df\u00c3\u00d5x)\u00adxD\u008d\u00ae\u00b7)\u00c3\u0013\u000fV\u0094\n\u0083\u0090\u0086f\u00fd\u0083\u00fbJ\u0000\u0010\u00b6\u0007w\u0097\u0013oGy\u009d\u00c1\u009c8\"n\u00c8\u0017";
                  k1 = "d\u0091\u0089\u0097\u00c6\u00f4F;\u00ac2\u0015n\u00c6\u00df\u00c3\u00d5x)\u00adxD\u008d\u00ae\u00b7)\u00c3\u0013\u000fV\u0094\n\u0083\u0090\u0086f\u00fd\u0083\u00fbJ\u0000\u0010\u00b6\u0007w\u0097\u0013oGy\u009d\u00c1\u009c8\"n\u00c8\u0017"
                     .length();
                  c0 = '(';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24967;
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
            throw new RuntimeException("su/catlean/j8", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/j8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11554;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j8", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/j8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
