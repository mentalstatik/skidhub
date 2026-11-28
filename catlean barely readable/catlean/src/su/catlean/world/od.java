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
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.model.types.qf;

public final class od implements qf {
   @NotNull
   public static final od K;
   private static boolean s;
   private static final long a = xf.a(4896141732111967975L, 1852927233526670650L, MethodHandles.lookup().lookupClass()).a(271735262979236L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private od() {
   }

   @Override
   public void M(@NotNull PreSyncEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/od.txt]
   }

   @Override
   public void M(int var1, short var2, @NotNull PreElytraEvent var3, int var4) {
      Intrinsics.checkNotNullParameter(var3, "e");
   }

   @Override
   public void l(byte var1, long var2, @NotNull AfterElytraEvent var4) {
      Intrinsics.checkNotNullParameter(var4, "e");
   }

   @Override
   public void L(@NotNull MoveEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/od.txt]
   }

   @Override
   public void b(long var1, @NotNull AfterSendPacket var3) {
      Intrinsics.checkNotNullParameter(var3, a<"n">(28533, 5666562936355840476L ^ var1));
   }

   @Override
   public void N(@NotNull ReceivePacket param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/od.txt]
   }

   @Override
   public void I(@NotNull PlayerUpdateEvent var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void m(long var1) {
   }

   @Override
   public void l(int var1, short var2, short var3) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long j = i ^ 80424376851320L;
      lz.l(j).getAbilities().flying = false;
      lz.l(j).getAbilities().setFlyingSpeed(0.05F);
   }

   @Override
   public void o(int var1, int var2, @NotNull FireWorkVelocityEvent var3, int var4) {
      Intrinsics.checkNotNullParameter(var3, "e");
   }

   @Override
   public void b(@NotNull SetPoseEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void W(@NotNull ReceivePacket var1, long var2, int var4) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   public final boolean c(char var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = i ^ 15390935190454L;
      long k = i ^ 14075536764654L;
      return lz.M(j).getBlockCollisions((Entity)lz.l(k), lz.l(k).getBoundingBox().inflate(-0.25, 0.0, -0.25).move(0.0, -0.3, 0.0)).iterator().hasNext();
   }

   static {
      long i2 = a ^ 1318690871207L;
      xm.a<"m">(false, -58503459673637562L, i2);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/od/1.txt>";
      int l1 = 746 /* encrypted table #0, raw/blobs/od/0.txt */;
      char c0 = 16;
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int j2 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            b = astring;
            c = new String[2];
            g = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i2 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[2];
            int j = 0;
            String sx = "\u0081\b!\u001fxp(\u0090~\u00c8\u0014\u001c\u00e7\u00fb.\u00e6";
            int k = "\u0081\b!\u001fxp(\u0090~\u00c8\u0014\u001c\u00e7\u00fb.\u00e6".length();
            byte b0 = 0;

            do {
               j2 = b0;
               b0 += 8;
               byte[] abyte = sx.substring(j2, b0).getBytes("ISO-8859-1");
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
                     (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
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
            K = new od();
            return;
         }

         c0 = s1.charAt(j1);
      }
   }

   public static void h(boolean var0) {
      s = var0;
   }

   public static boolean T() {
      return s;
   }

   public static boolean G() {
      boolean flag = T();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16037;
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
            throw new RuntimeException("su/catlean/od", exception);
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
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/od" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2150;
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
            throw new RuntimeException("su/catlean/od", exception);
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
         throw new RuntimeException("su/catlean/od" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
