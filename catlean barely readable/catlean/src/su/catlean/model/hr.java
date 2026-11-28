package su.catlean.model;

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

public final class hr implements qf {
   @NotNull
   public static final hr n;
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private hr() {
   }

   @Override
   public void M(@NotNull PreSyncEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hr.txt]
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
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hr.txt]
   }

   @Override
   public void b(long var1, @NotNull AfterSendPacket var3) {
      Intrinsics.checkNotNullParameter(var3, a);
   }

   @Override
   public void N(@NotNull ReceivePacket var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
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

   static {
      long i1 = xf.a(-7743570722659274130L, -4512913595829283254L, MethodHandles.lookup().lookupClass()).a(146884123127916L) ^ 61360013545706L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      byte[] abyte2 = cipher1.doFinal("\u00f2\u00d8\u00e2Q\u00ba\u0004\u00c3\u00ac".getBytes("ISO-8859-1"));
      String s1 = a(abyte2).intern();
      int k1 = -1;
      a = s1;
      d = new HashMap(13);
      Cipher cipher;
      cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte3[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      long[] along = new long[3];
      int j = 0;
      String s = ":,\rm\u00efL,\u0088\u008d\u00e8\u00c6\u00bb\u0006\fWt\u00c4\u008c\u00e8=\u00a6S\u00fb^";
      int k = ":,\rm\u00efL,\u0088\u008d\u00e8\u00c6\u00bb\u0006\fWt\u00c4\u008c\u00e8=\u00a6S\u00fb^".length();
      byte b0 = 0;

      do {
         k1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(k1, b0).getBytes("ISO-8859-1");
         k1 = j++;
         long l = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte[] abyte1 = cipher.doFinal(
            new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l}
         );
         long l1 = (abyte1[0] & 255L) << 56
            | (abyte1[1] & 255L) << 48
            | (abyte1[2] & 255L) << 40
            | (abyte1[3] & 255L) << 32
            | (abyte1[4] & 255L) << 24
            | (abyte1[5] & 255L) << 16
            | (abyte1[6] & 255L) << 8
            | abyte1[7] & 255L;
         byte b1 = -1;
         along[k1] = l1;
      } while (b0 < k);

      b = along;
      c = new Integer[3];
      n = new hr();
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31311;
      if (c[i] == null) {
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
         long j = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])d.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hr", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = k;
      }

      return c[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/hr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
