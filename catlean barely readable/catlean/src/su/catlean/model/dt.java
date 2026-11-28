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

public final class dt implements qf {
   @NotNull
   public static final dt C;
   private static boolean P;
   private static float L;
   private static float w;
   private static final long a = xf.a(6943191235841214944L, 3445249681296070039L, MethodHandles.lookup().lookupClass()).a(119647243000310L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private dt() {
   }

   public final boolean v() {
      return P;
   }

   public final void I(boolean var1) {
      P = var1;
   }

   public final float K() {
      return L;
   }

   public final void A(float var1) {
      L = var1;
   }

   public final float d() {
      return w;
   }

   public final void q(float var1) {
      w = var1;
   }

   @Override
   public void M(@NotNull PreSyncEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dt.txt]
   }

   @Override
   public void M(int var1, short var2, @NotNull PreElytraEvent var3, int var4) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long j = i ^ 85506673913557L;
      Intrinsics.checkNotNullParameter(var3, "e");
      ElytraAutoSwap.P4.D(lz.l(j).getXRot());
      lz.l(j).setXRot(w);
   }

   @Override
   public void l(byte var1, long var2, @NotNull AfterElytraEvent var4) {
      long i = (long)var1 << 56 | var2 << 8 >>> 8;
      long j = i ^ 127938372235269L;
      Intrinsics.checkNotNullParameter(var4, "e");
      lz.l(j).setXRot(ElytraAutoSwap.P4.jI());
   }

   @Override
   public void L(@NotNull MoveEvent var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void b(long var1, @NotNull AfterSendPacket var3) {
      Intrinsics.checkNotNullParameter(var3, a<"c">(17540, 3996844660989112169L ^ var1));
   }

   @Override
   public void N(@NotNull ReceivePacket var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void I(@NotNull PlayerUpdateEvent var1, long var2) {
      long i = var2 ^ 90732595975168L;
      Intrinsics.checkNotNullParameter(var1, "e");
      w = this.t(i);
   }

   @Override
   public void m(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dt.txt]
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

   private final float t(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dt.txt]
   }

   static {
      long i1 = a ^ 36270541709589L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k1 = 0;
      String s1 = "\u00a7\u00a6>~f>\u0096\u00f1\u00a5\u00fa\u00fe\u00c4P\u0007\u00993(\u0092\u0002\u00b8\u00df\u008c\rA\u00fa\u00bd\u00c6?\u00a3\\.tx2SiY\u00b0Js\u00ca\u0004\u00f0\u00f5M\u0018Pr\u001aqk\u001a- \u0086y\u00b8 f\u00c5\u00a5\u0003\u00e8\u00bb\u00d9\u00c4\u00d59\u007f\u00b5\u00c2f\u00f48\u008f\u008e1\u00ba\u00b2\u00cf\u00f4pK\u00ee*8{\u0011l\u009c";
      int l1 = "\u00a7\u00a6>~f>\u0096\u00f1\u00a5\u00fa\u00fe\u00c4P\u0007\u00993(\u0092\u0002\u00b8\u00df\u008c\rA\u00fa\u00bd\u00c6?\u00a3\\.tx2SiY\u00b0Js\u00ca\u0004\u00f0\u00f5M\u0018Pr\u001aqk\u001a- \u0086y\u00b8 f\u00c5\u00a5\u0003\u00e8\u00bb\u00d9\u00c4\u00d59\u007f\u00b5\u00c2f\u00f48\u008f\u008e1\u00ba\u00b2\u00cf\u00f4pK\u00ee*8{\u0011l\u009c"
         .length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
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
                     String s = "\u0088vB\u0092\u00be6<\u009b\b\u00d4\u00ac\f\u00a2\u00c0\u009f\u00ec|f\u0013\u00e5Gi\u0098\u0006";
                     int k = "\u0088vB\u0092\u00be6<\u009b\b\u00d4\u00ac\f\u00a2\u00c0\u009f\u00ec|f\u0013\u00e5Gi\u0098\u0006".length();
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
                     f = new Integer[3];
                     C = new dt();
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u0093C\u009b\u0097\u00ccFi\u001e\u00ec\u009b\u0017\u00d0f\u0005\u0096\u00e3U\u00e4G\u0017\u009c\u00b4\u00af\u00bd\u00b6A|\u0017x\u0011\u00ce\u0001Z\u00d2\u00af\u00ce\u009c\u00da\u00be\u00b0\u0010X\"\u0087\u008b\u0096K~\u00af\u00e0\u00a2\u00d5\u007f\u0086T\u00f7&";
                  l1 = "\u0093C\u009b\u0097\u00ccFi\u001e\u00ec\u009b\u0017\u00d0f\u0005\u0096\u00e3U\u00e4G\u0017\u009c\u00b4\u00af\u00bd\u00b6A|\u0017x\u0011\u00ce\u0001Z\u00d2\u00af\u00ce\u009c\u00da\u00be\u00b0\u0010X\"\u0087\u008b\u0096K~\u00af\u00e0\u00a2\u00d5\u007f\u0086T\u00f7&"
                     .length();
                  c0 = '(';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 23525;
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
            throw new RuntimeException("su/catlean/dt", exception);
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
         throw new RuntimeException("su/catlean/dt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4972;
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
            throw new RuntimeException("su/catlean/dt", exception);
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
         throw new RuntimeException("su/catlean/dt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
