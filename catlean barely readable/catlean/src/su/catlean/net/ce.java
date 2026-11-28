package su.catlean.net;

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
import kotlin.Unit;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;

public final class ce extends Thread {
   private int g;
   private int H;
   private int C;
   private boolean a;
   private static int[] t;
   private static final long b = xf.a(-7529703547021459898L, -3543346102159569382L, MethodHandles.lookup().lookupClass()).a(135712570464112L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);

   public ce(int var1, int var2, int var3, boolean var4, long var5) {
      var5 = b ^ var5;
      xm.a<"m">(-7025696337390594621L, var5);
      super();
      this.g = var1;
      this.H = var2;
      this.C = var3;
      this.a = var4;

      try {
         if (xm.a<"m">(-7033501904348716759L, var5) != 0) {
            xm.a<"m">(new int[3], -7004356276885096240L, var5);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6994238063213256003L, var5);
      }
   }

   @Override
   public void run() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ce.txt]
   }

   private static final Unit r() {
      long i = b ^ 42630066385012L;
      long j = i ^ 57220259565145L;
      long j1 = i ^ 78506130166281L;
      int k = (int)((i ^ 78506130166281L) >>> 32);
      int l = (int)((i ^ 78506130166281L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, a<"b">(23436, 2854842380342676381L ^ i), null, j);
      Packet packet = (Packet)(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      lh.r(k, packet, l, i1);
      return Unit.INSTANCE;
   }

   public static void x(int[] var0) {
      t = var0;
   }

   public static int[] l() {
      return t;
   }

   static {
      long i1 = b ^ 139728419791102L;
      int[] aint = new int[3];
      xm.a<"m">(aint, 5380618515839036592L, i1);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte2[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[5];
      int j = 0;
      String s = "\u00f1\u00ce\u0007\u00d7\u008fet\u00ee\u0002o\u00df\u00e3\u00a8\u00bd\u00d9\u00f9\u0092\u0012q\u00db\u00f3\"6c";
      int k = "\u00f1\u00ce\u0007\u00d7\u008fet\u00ee\u0002o\u00df\u00e3\u00a8\u00bd\u00d9\u00f9\u0092\u0012q\u00db\u00f3\"6c".length();
      byte b0 = 0;

      label23:
      while (true) {
         int l1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(l1, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         l1 = j++;
         long j1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte b2 = -1;

         while (true) {
            long l = j1;
            byte[] abyte1 = cipher.doFinal(
               new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l}
            );
            long k1 = (abyte1[0] & 255L) << 56
               | (abyte1[1] & 255L) << 48
               | (abyte1[2] & 255L) << 40
               | (abyte1[3] & 255L) << 32
               | (abyte1[4] & 255L) << 24
               | (abyte1[5] & 255L) << 16
               | (abyte1[6] & 255L) << 8
               | abyte1[7] & 255L;
            switch (b2) {
               case 0:
                  along1[l1] = k1;
                  if (b0 >= k) {
                     c = along;
                     d = new Integer[5];
                     return;
                  }
                  break;
               default:
                  along1[l1] = k1;
                  if (b0 < k) {
                     continue label23;
                  }

                  s = "\u00cd\u00f8\u0081\u00e2 \u0019\u00f1\u00f6(X\u00f2@=\u00b3\u00c2#";
                  k = "\u00cd\u00f8\u0081\u00e2 \u0019\u00f1\u00f6(X\u00f2@=\u00b3\u00c2#".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            l1 = j++;
            j1 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 19369;
      if (d[i] == null) {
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
         long j = c[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])e.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ce", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         d[i] = k;
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/ce" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
