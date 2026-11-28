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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AddHandlersEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.net.su;

public final class t0 {
   @NotNull
   public static final t0 u;
   @Nullable
   private static ve d;
   @NotNull
   private static oy f;
   private static int j;
   private static final long a = xf.a(-5360744041888461527L, -2468613782173570319L, MethodHandles.lookup().lookupClass()).a(137787733465107L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final long k;

   private t0() {
   }

   @NotNull
   public final List I(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 14365965267862L;
      return un.W.w().y(jx).p();
   }

   @Nullable
   public final ve n() {
      return d;
   }

   public final void k(@Nullable ve var1) {
      d = var1;
   }

   @Flow
   private final void t(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t0.txt]
   }

   @Flow
   private final void i(AddHandlersEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t0.txt]
   }

   public final boolean O(@NotNull ve var1, long var2) {
      var2 = a ^ var2;
      long l = var2 ^ 12075669139655L;
      int ix = (int)((var2 ^ 12075669139655L) >>> 32);
      int jx = (int)((var2 ^ 12075669139655L) << 32 >>> 40);
      int kx = (int)(l << 56 >>> 56);
      Intrinsics.checkNotNullParameter(var1, a<"p">(32104, 7635065213097804580L ^ var2));
      return this.I(ix, jx, (byte)kx).remove(var1);
   }

   public final boolean r(int var1, @NotNull ve var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long i1 = ix ^ 73792404260917L;
      int jx = (int)((ix ^ 73792404260917L) >>> 32);
      int kx = (int)((ix ^ 73792404260917L) << 32 >>> 40);
      int l = (int)(i1 << 56 >>> 56);
      Intrinsics.checkNotNullParameter(var2, a<"p">(30227, 8569466140464918700L ^ ix));
      return this.I(jx, kx, (byte)l).add(var2);
   }

   public final void N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 114236267339595L;
      long i2 = var1 ^ 18828115430333L;
      int jx = (int)((var1 ^ 18828115430333L) >>> 32);
      int kx = (int)((var1 ^ 18828115430333L) << 32 >>> 40);
      int l = (int)(i2 << 56 >>> 56);
      Iterable iterable = this.I(jx, kx, (byte)l);
      boolean flag = false;
      int i1 = 0;

      for (Object object : iterable) {
         int j1 = i1++;

         int l1;
         label30: {
            try {
               if (var1 <= 0L) {
                  break;
               }

               l1 = j1;
               if (var1 < 0L) {
                  break label30;
               }

               if (j1 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -5372683226034928148L, var1);
            }

            l1 = j1;
         }

         ve ve = (ve)object;
         int k1 = l1;
         boolean flag1 = false;
         u.t(ve, k1, ix);
         if (var1 < 0L) {
            break;
         }
      }
   }

   private final void t(ve var1, int var2, long var3) {
      var3 = a ^ var3;
      long ix = System.currentTimeMillis();
      var1.X(b<"g">(29702, 5512118618786918801L ^ var3));
      new Thread(t0::P).start();
   }

   private static final void P(int param0, ve param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t0.txt]
   }

   static {
      long k2 = a ^ 67281129372479L;
      long i4 = k2 ^ 112003643104482L;
      int l2 = (int)((k2 ^ 112003643104482L) >>> 48);
      int i3 = (int)((k2 ^ 112003643104482L) << 16 >>> 32);
      int j3 = (int)(i4 << 48 >>> 48);
      xm.a<"m">(95, 2590721451273037552L, k2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(k2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int i2 = 0;
      String s1 = "\u00f9Y\u00db\u00b2:\u00c2\u00b6\u0099\u00fa\u00c8\u00e8\u00fb\u0084\u00ec\u00ee\u00a5\u0010\u0088\u00a7`L\u00d8\u00cd\u00e0\u00c6\u0003#\u00c8{i2\u0098\u00fc 5\u0085\u00cd\u0007\u00a1\u00a2\u001a\u00af&\u00e1\tMs?\u00c1\u00ac\u00e8\u0099\u0094tu\u0005\u00f5)\u0011WP\u00c9*\u00d9\u00ed\u0080";
      int j2 = "\u00f9Y\u00db\u00b2:\u00c2\u00b6\u0099\u00fa\u00c8\u00e8\u00fb\u0084\u00ec\u00ee\u00a5\u0010\u0088\u00a7`L\u00d8\u00cd\u00e0\u00c6\u0003#\u00c8{i2\u0098\u00fc 5\u0085\u00cd\u0007\u00a1\u00a2\u001a\u00af&\u00e1\tMs?\u00c1\u00ac\u00e8\u0099\u0094tu\u0005\u00f5)\u0011WP\u00c9*\u00d9\u00ed\u0080"
         .length();
      char c0 = 16;
      int l1 = -1;

      while (true) {
         byte[] abyte3 = cipher2.doFinal(s1.substring(++l1, l1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte3).intern();
         byte b1 = -1;
         astring[i2++] = s2;
         if ((l1 += c0) >= j2) {
            b = astring;
            c = new String[3];
            i = new HashMap(13);
            Cipher cipher1;
            cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int kx = 1; kx < 8; kx++) {
               abyte4[kx] = (byte)(k2 << kx * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
            long[] along = new long[3];
            int l = 0;
            String s = ".9\u000e3-\u00de\u00c6\u00f0d\u0091H\u009d\u00e3E\u00a4`I\u0090\u00b8!\u0015\u000e\u0088\u00a6";
            int i1 = ".9\u000e3-\u00de\u00c6\u00f0d\u0091H\u009d\u00e3E\u00a4`I\u0090\u00b8!\u0015\u000e\u0088\u00a6".length();
            byte b0 = 0;

            do {
               byte b2 = b0;
               b0 += 8;
               byte[] abyte1 = s.substring(b2, b0).getBytes("ISO-8859-1");
               int k3 = l++;
               long j1 = (abyte1[0] & 255L) << 56
                  | (abyte1[1] & 255L) << 48
                  | (abyte1[2] & 255L) << 40
                  | (abyte1[3] & 255L) << 32
                  | (abyte1[4] & 255L) << 24
                  | (abyte1[5] & 255L) << 16
                  | (abyte1[6] & 255L) << 8
                  | abyte1[7] & 255L;
               byte[] abyte2 = cipher1.doFinal(
                  new byte[]{
                     (byte)(j1 >>> 56),
                     (byte)(j1 >>> 48),
                     (byte)(j1 >>> 40),
                     (byte)(j1 >>> 32),
                     (byte)(j1 >>> 24),
                     (byte)(j1 >>> 16),
                     (byte)(j1 >>> 8),
                     (byte)j1
                  }
               );
               long j4 = (abyte2[0] & 255L) << 56
                  | (abyte2[1] & 255L) << 48
                  | (abyte2[2] & 255L) << 40
                  | (abyte2[3] & 255L) << 32
                  | (abyte2[4] & 255L) << 24
                  | (abyte2[5] & 255L) << 16
                  | (abyte2[6] & 255L) << 8
                  | abyte2[7] & 255L;
               byte b4 = -1;
               along[k3] = j4;
            } while (b0 < i1);

            g = along;
            h = new Integer[3];
            Cipher cipher;
            cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte4[ix] = (byte)(k2 << ix * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
            long jx = -5578035393130017059L;
            byte[] abyte = cipher.doFinal(
               new byte[]{
                  (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
               }
            );
            long l3 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            byte b3 = -1;
            k = l3;
            u = new t0();
            f = new oy((short)l2, i3, (char)j3);
            return;
         }

         c0 = s1.charAt(l1);
      }
   }

   public static void Q(int var0) {
      j = var0;
   }

   public static int B() {
      return j;
   }

   public static int P() {
      int ix = B();

      try {
         return ix == 0 ? 12 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12633;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/t0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30499;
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/t0", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = kx;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/t0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
