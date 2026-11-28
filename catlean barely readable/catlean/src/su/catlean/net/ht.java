package su.catlean.net;

import com.google.common.collect.Queues;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.enums.h;
import su.catlean.model.s;

public final class ht {
   @NotNull
   public static final ht l;
   @NotNull
   private static final ConcurrentLinkedQueue M;
   @NotNull
   private static final ConcurrentLinkedQueue q;
   @Nullable
   private static Player p;
   @Nullable
   private static Vec3 Z;
   @Nullable
   private static Vec3 h;
   private static long b;
   private static final long a = xf.a(794070296417093758L, -2003384459382432392L, MethodHandles.lookup().lookupClass()).a(124152429637783L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;

   private ht() {
   }

   @Nullable
   public final Player b() {
      return p;
   }

   public final void f(@Nullable Player var1) {
      p = var1;
   }

   public final void c(long param1, @NotNull Render3DEvent param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ht.txt]
   }

   public final void o(@NotNull ReceivePacket param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ht.txt]
   }

   public final void Y(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ht.txt]
   }

   public final void L(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ht.txt]
   }

   public final void m(boolean var1) {
      M.removeIf(ht::t);
   }

   public static void U(ht var0, long var1, boolean var3, int var4, Object var5) {
      var1 = a ^ var1;
      String s = xm.a<"m">(-2999308648108489439L, var1);

      label21: {
         int ix;
         label20: {
            try {
               ix = var4 & 1;
               if (s != null) {
                  break label20;
               }

               if (ix == 0) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -2959308010557819997L, var1);
            }

            ix = 0;
         }

         var3 = ix;
      }

      var0.m((boolean)var3);
   }

   public final void N() {
      M.removeIf(ht::q);
      p = null;
      Z = null;
   }

   private static final boolean z(Packet var0) {
      long ix = a ^ 55235357485371L;
      long j = ix ^ 52714078314353L;
      ht ht = l;

      try {
         boolean flag = false;
         Intrinsics.checkNotNull(var0, a<"n">(29306, 1208178311485635517L ^ ix));
         var0.handle((PacketListener)lz.x(j));
         Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }

      return true;
   }

   private static final boolean R(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean m(boolean param0, zx param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ht.txt]
   }

   private static final boolean t(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean t(zx var0) {
      long ix = a ^ 33378424506714L;
      long j = ix ^ 3945147137808L;
      ht ht = l;

      try {
         boolean flag = false;
         Packet packet = var0.x();
         Intrinsics.checkNotNull(packet, a<"n">(2309, 4442563217754136738L ^ ix));
         packet.handle((PacketListener)lz.x(j));
         Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }

      return true;
   }

   private static final boolean q(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 4140845428011L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ht/2.txt>";
      int k1 = 2021 /* encrypted table #0, raw/blobs/ht/0.txt */;
      char c0 = '0';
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
                     c = astring;
                     d = new String[6];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u0094\u0096\u0004VFa\u00f3ga\u00f4\u0019-\u00e3\u008cX\u00cec\u00b6!a\u00bc\u00d1,\u00f9";
                     int k = "\u0094\u0096\u0004VFa\u00f3ga\u00f4\u0019-\u00e3\u008cX\u00cec\u00b6!a\u00bc\u00d1,\u00f9".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
                        long lx = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(lx >>> 56),
                              (byte)(lx >>> 48),
                              (byte)(lx >>> 40),
                              (byte)(lx >>> 32),
                              (byte)(lx >>> 24),
                              (byte)(lx >>> 16),
                              (byte)(lx >>> 8),
                              (byte)lx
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
                     g = new Integer[3];
                     l = new ht();
                     ConcurrentLinkedQueue concurrentlinkedqueue = Queues.newConcurrentLinkedQueue();
                     Intrinsics.checkNotNullExpressionValue(concurrentlinkedqueue, a<"n">(14030, 2563521900110691103L ^ l1));
                     M = concurrentlinkedqueue;
                     ConcurrentLinkedQueue concurrentlinkedqueue1 = Queues.newConcurrentLinkedQueue();
                     Intrinsics.checkNotNullExpressionValue(concurrentlinkedqueue1, a<"n">(3889, 4929661029411980005L ^ l1));
                     q = concurrentlinkedqueue1;
                     b = lz.S();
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

                  s1 = "<encrypted string table #3 — raw/blobs/ht/3.txt>";
                  k1 = 658 /* encrypted table #1, raw/blobs/ht/1.txt */;
                  c0 = 128;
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32056;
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
            throw new RuntimeException("su/catlean/ht", exception);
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
         throw new RuntimeException("su/catlean/ht" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13057;
      if (g[ix] == null) {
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
            throw new RuntimeException("su/catlean/ht", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/ht" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
