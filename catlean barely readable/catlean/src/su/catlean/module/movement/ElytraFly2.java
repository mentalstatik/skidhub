package su.catlean.module.movement;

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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class ElytraFly2 extends Module {
   @NotNull
   public static final ElytraFly2 N;
   @NotNull
   private static final BoolSetting d;
   private static final long a = xf.a(7184253252450658374L, 8357373917842079721L, MethodHandles.lookup().lookupClass()).a(1753783493286L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;
   private static final long o;

   private ElytraFly2(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 101743574519137L;
      super(b<"p">(1298, 5358727334635895959L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final boolean k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 59124603373126L;
      return (Boolean)d.p(this, ix, h[0]);
   }

   private final void L(long var1, boolean var3, short var4) {
      long ix = (var1 << 16 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 61976967298212L;
      d.E(this, jx, h[0], var3);
   }

   @Flow
   private final void F(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly2.txt]
   }

   static {
      long j2 = a ^ 20812395375683L;
      long k2 = j2 ^ 129805568179089L;
      long l2 = j2 ^ 33225519448738L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int l1 = 0;
      String s1 = "Z\u00df\u00a3y\u00abD \u00aef\u0087\u00db\u00c9\u0084p=\u00c7\u00b1\u00c0\u00c7\u0005\u00af\"\u00e6W\u0087<\u00a7e\u001a\u00b5\u0006\u00e1\u0018|\u0002\u0013\u00f6\u00b1>&q\u00d3ea\u00d7\u008a\u00e7\u00caQL\u00d7\u00c8\u00cd\u00eb\u00e8\u00df\u0083";
      int i2 = "Z\u00df\u00a3y\u00abD \u00aef\u0087\u00db\u00c9\u0084p=\u00c7\u00b1\u00c0\u00c7\u0005\u00af\"\u00e6W\u0087<\u00a7e\u001a\u00b5\u0006\u00e1\u0018|\u0002\u0013\u00f6\u00b1>&q\u00d3ea\u00d7\u008a\u00e7\u00caQL\u00d7\u00c8\u00cd\u00eb\u00e8\u00df\u0083"
         .length();
      char c0 = ' ';
      int i3 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[l1++] = s3;
                  if ((i3 += c0) >= i2) {
                     c = astring;
                     e = new String[4];
                     n = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int l = 0;
                     String s = "-\u0082\u0016`E\u00a1h\u00a6\u00c3V#\u009c\u0014`\u0099\u00a5\u00da[\f_\u00fc\u0091\u0096'";
                     int i1 = "-\u0082\u0016`E\u00a1h\u00a6\u00c3V#\u009c\u0014`\u0099\u00a5\u00da[\f_\u00fc\u0091\u0096'".length();
                     byte b0 = 0;

                     do {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        k3 = l++;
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
                        long l3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b2 = -1;
                        along[k3] = l3;
                     } while (b0 < i1);

                     i = along;
                     j = new Integer[3];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long jx = -6956592518718440585L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
                        }
                     );
                     long j3 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     o = j3;
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(ElytraFly2.class, b<"p">(22214, 2795303421270004819L ^ j2), b<"p">(660, 1734539873930297344L ^ j2), 0)
                     };
                     h = akproperty;
                     N = new ElytraFly2(l2);
                     d = SettingFactory.r(N, b<"p">(26437, 55797359261754834L ^ j2), true, null, null, c<"o">(3310, 3988473359847682747L ^ j2), k2, null);
                     return;
                  }

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((i3 += c0) < i2) {
                     c0 = s1.charAt(i3);
                     continue label56;
                  }

                  s1 = "\u0019H%0\u001b\u00aa\u00d9h\u00a4l\u0091\u00d5\u00894\u00cbL\u00e7\u008a{\u00ect\u00a0F\u00f9(\u008d\u00af\u00be\u0019No\u00e7|Y\u00d9\u00eeI\u0085\u00ad\u0016\u00fb'ydq\u00f34\u00d4\u00eb\u00d4|\u00eae\u00bd-\u00e5\u0096\u00dbv\u00bc,\u00e7H\u00abl";
                  i2 = "\u0019H%0\u001b\u00aa\u00d9h\u00a4l\u0091\u00d5\u00894\u00cbL\u00e7\u008a{\u00ect\u00a0F\u00f9(\u008d\u00af\u00be\u0019No\u00e7|Y\u00d9\u00eeI\u0085\u00ad\u0016\u00fb'ydq\u00f34\u00d4\u00eb\u00d4|\u00eae\u00bd-\u00e5\u0096\u00dbv\u00bc,\u00e7H\u00abl"
                     .length();
                  c0 = 24;
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22373;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ro", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/ro" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27559;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ro", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/ro" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
