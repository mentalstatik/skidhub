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

public final class _v implements qf {
   @NotNull
   public static final _v H;
   @NotNull
   private static final ii k;
   @NotNull
   private static final ii f;
   private static final String[] a;
   private static final String[] b;
   private static final Map c = new HashMap(13);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map g;

   private _v() {
   }

   @NotNull
   public final ii S() {
      return k;
   }

   @Override
   public void M(@NotNull PreSyncEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_v.txt]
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
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_v.txt]
   }

   @Override
   public void b(long var1, @NotNull AfterSendPacket var3) {
      Intrinsics.checkNotNullParameter(var3, a<"u">(2180, 1379601569745071550L ^ var1));
   }

   @Override
   public void N(@NotNull ReceivePacket var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void I(@NotNull PlayerUpdateEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_v.txt]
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
   public void W(@NotNull ReceivePacket param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_v.txt]
   }

   static {
      long l2 = xf.a(-415623640890859628L, -7124496852795725979L, MethodHandles.lookup().lookupClass()).a(6855379928537L);
      long i1 = l2 ^ 86826736087738L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l1 = 0;
      String s1 = "N\u00eeo\u0016\u00b8N]\u00a4B\u00c1\u00ad(2\u0012\u00a8\u00bc|\u00fa\u0014\u00a9\u00efKu\u0099bw<-\u00f0B\u00e7\t\u00c6\u00e8\u0017s\u0089\u00c2B\u0094\u0010\u00af\u009f>{\u00f1\u00b0\u00ee^\u001f9\u009f[`\u00bd\u00d1\u00ac(\u0018\u0010\u00dcO\u00c8B-)\\5<o!\u00bc\u0015(\u00ee\u00f8z\fJT$W\u0016\u00c5\u0017\u00a7\u00cfC\u0083\u00c7\u00c0\u000fc\u00f9\u00dc\tv\u00c9";
      int i2 = "N\u00eeo\u0016\u00b8N]\u00a4B\u00c1\u00ad(2\u0012\u00a8\u00bc|\u00fa\u0014\u00a9\u00efKu\u0099bw<-\u00f0B\u00e7\t\u00c6\u00e8\u0017s\u0089\u00c2B\u0094\u0010\u00af\u009f>{\u00f1\u00b0\u00ee^\u001f9\u009f[`\u00bd\u00d1\u00ac(\u0018\u0010\u00dcO\u00c8B-)\\5<o!\u00bc\u0015(\u00ee\u00f8z\fJT$W\u0016\u00c5\u0017\u00a7\u00cfC\u0083\u00c7\u00c0\u000fc\u00f9\u00dc\tv\u00c9"
         .length();
      char c0 = '(';
      int k1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++k1, k1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int i3 = -1;
         astring[l1++] = s2;
         if ((k1 += c0) >= i2) {
            a = astring;
            b = new String[3];
            g = new HashMap(13);
            Cipher cipher;
            Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i1 << i * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[5];
            int j = 0;
            String s = "L\u00ef\u00b1\u00e6\u00f7\u009f\u00bd\u0082$\u00dc\u00f5n\u001c\u007fZ\u008aT\u008c\u00f0)\u00f7r\u00a3\u00e5";
            int kx = "L\u00ef\u00b1\u00e6\u00f7\u009f\u00bd\u0082$\u00dc\u00f5n\u001c\u007fZ\u008aT\u008c\u00f0)\u00f7r\u00a3\u00e5".length();
            byte b0 = 0;

            label32:
            while (true) {
               i3 = b0;
               b0 += 8;
               byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
               long[] along1 = along;
               i3 = j++;
               long j2 = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte b2 = -1;

               while (true) {
                  long l = j2;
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
                  switch (b2) {
                     case 0:
                        along1[i3] = k2;
                        if (b0 >= kx) {
                           d = along;
                           e = new Integer[5];
                           H = new _v();
                           k = new ii();
                           f = new ii();
                           return;
                        }
                        break;
                     default:
                        along1[i3] = k2;
                        if (b0 < kx) {
                           continue label32;
                        }

                        s = "\u00c1\u0013\u00e9\u00a7\u00b1\u00d6\u00fef\u0018\u0095lry)\u00a1\u00f0";
                        kx = "\u00c1\u0013\u00e9\u00a7\u00b1\u00d6\u00fef\u0018\u0095lry)\u00a1\u00f0".length();
                        b0 = 0;
                  }

                  byte b1 = b0;
                  b0 += 8;
                  abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                  along1 = along;
                  i3 = j++;
                  j2 = (abyte[0] & 255L) << 56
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

         c0 = s1.charAt(k1);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 21815;
      if (b[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])c.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               c.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_v", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = a[i].getBytes("ISO-8859-1");
         b[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return b[i];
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
         throw new RuntimeException("su/catlean/_v" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 20669;
      if (e[i] == null) {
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
         long j = d[i];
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
            throw new RuntimeException("su/catlean/_v", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         e[i] = kx;
      }

      return e[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(i, j);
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
         throw new RuntimeException("su/catlean/_v" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
