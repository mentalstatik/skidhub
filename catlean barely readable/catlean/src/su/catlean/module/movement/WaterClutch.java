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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.module.Module;

public final class WaterClutch extends Module {
   @NotNull
   public static final WaterClutch Z;
   static final KProperty[] U;
   @NotNull
   private static final EnumSetting S;
   @NotNull
   private static final IntSetting T;
   private static final long a = xf.a(-1871327232061129560L, -1880740835832461606L, MethodHandles.lookup().lookupClass()).a(261744344689153L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private WaterClutch(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 85705110852133L;
      super(b<"m">(4356, 3447720064183203040L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final sd N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 67915816368569L;
      return (sd)S.p(this, ix, U[0]);
   }

   private final int S(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 3114423844844L;
      return ((Number)T.p(this, j, U[1])).intValue();
   }

   @Flow(
      priority = -10
   )
   private final void t(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/WaterClutch.txt]
   }

   @Flow
   private final void K(PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/WaterClutch.txt]
   }

   static {
      long l1 = a ^ 37495660426132L;
      long i2 = l1 ^ 18510845022687L;
      long j2 = l1 ^ 109049359876450L;
      long k2 = l1 ^ 70075756118577L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "dp\u0098\u009c\u009c\u00df\u001b\u00f3\u00c3\u00bd\u00ca+\u00f7\u0085\u0090\u001a\u0018\u00c1\u00ccC`\u001e\u009b\u00cc!\u00e8i\u00de9\\\u00a4OW\t\u008f\t\u0087n\u00b1F\u00f7\u0018\u0006\u00b3S\u00de\u00fb\u00f6\u00b1\u0003T\u0011\u000e\u0080\u008f\u009dbP@Lk\u00c1\u0081Z\u00b6\u0016\u0010L\u00175w\u00d0S\u00fd'hr\n\u00b4H\u00a7\u0012]\u0010+H\u0018\u0092\u00c7\u00dd2\u00e5\u00b2\u00ef\u00d8\u00aa\u00af^\u0093\u008d\u0010\u00e0M`\u0004\u00c8=\u00a33l;\u0091s\u00c9\u00f25a";
      int k1 = "dp\u0098\u009c\u009c\u00df\u001b\u00f3\u00c3\u00bd\u00ca+\u00f7\u0085\u0090\u001a\u0018\u00c1\u00ccC`\u001e\u009b\u00cc!\u00e8i\u00de9\\\u00a4OW\t\u008f\t\u0087n\u00b1F\u00f7\u0018\u0006\u00b3S\u00de\u00fb\u00f6\u00b1\u0003T\u0011\u000e\u0080\u008f\u009dbP@Lk\u00c1\u0081Z\u00b6\u0016\u0010L\u00175w\u00d0S\u00fd'hr\n\u00b4H\u00a7\u0012]\u0010+H\u0018\u0092\u00c7\u00dd2\u00e5\u00b2\u00ef\u00d8\u00aa\u00af^\u0093\u008d\u0010\u00e0M`\u0004\u00c8=\u00a33l;\u0091s\u00c9\u00f25a"
         .length();
      char c0 = 16;
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     c = astring;
                     d = new String[8];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\t*JM^B6\u00f97\u00a1\u00c1v \u0002\u0080V";
                     int k = "\t*JM^B6\u00f97\u00a1\u00c1v \u0002\u0080V".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = j++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(WaterClutch.class, b<"m">(312, 651403422994667171L ^ l1), b<"m">(10995, 876334691135503726L ^ l1), 0),
                                       new PropertyReference1Impl(WaterClutch.class, b<"m">(25335, 75350091825313129L ^ l1), b<"m">(2985, 4096101575078157363L ^ l1), 0)
                                    };
                                    U = akproperty;
                                    Z = new WaterClutch(k2);
                                    S = SettingFactory.P(
                                       Z, b<"m">(13861, 8953805799992631738L ^ l1), sd.DEFAULT, i2, null, null, c<"p">(14790, 3676435113404578202L ^ l1), null
                                    );
                                    T = SettingFactory.i(
                                       Z,
                                       j2,
                                       b<"m">(2641, 8539751487611706829L ^ l1),
                                       2,
                                       new IntRange(1, c<"p">(27723, 4955293195168771093L ^ l1)),
                                       null,
                                       null,
                                       c<"p">(25801, 8808534099964912788L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ee\u00e69i\u00f4\u00da\u0087\u00c3\u00ce\u00f9ok\u00be21!";
                                 k = "\u00ee\u00e69i\u00f4\u00da\u0087\u00c3\u00ce\u00f9ok\u00be21!".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "\u00c1\\N\u0093MC\u00fe\u00f6W\u0017\u00cb\u00dc\u00e81\u00b3\u00f9\u0096k\u001d\u001f&r\u00f2!\u00ac)\u0001\u008c&\u00b3\u00ea\u00d4\u009dW#\u00daC\u00a3\u00f2w\u00fd\u008aQ(\r\u00c0qP\u00b2\u00dd\u0010\u00d92\u00a5\u00a9\u00f9\u0010\u0093-\u0005\u00cf\u00e6!\u00d1o\u00a0\u0084)\u00d0\u001af\u009a\u00c8";
                  k1 = "\u00c1\\N\u0093MC\u00fe\u00f6W\u0017\u00cb\u00dc\u00e81\u00b3\u00f9\u0096k\u001d\u001f&r\u00f2!\u00ac)\u0001\u008c&\u00b3\u00ea\u00d4\u009dW#\u00daC\u00a3\u00f2w\u00fd\u008aQ(\r\u00c0qP\u00b2\u00dd\u0010\u00d92\u00a5\u00a9\u00f9\u0010\u0093-\u0005\u00cf\u00e6!\u00d1o\u00a0\u0084)\u00d0\u001af\u009a\u00c8"
                     .length();
                  c0 = '8';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21570;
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
            throw new RuntimeException("su/catlean/bq", exception);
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
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/bq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17285;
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
         long j = g[ix];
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
            throw new RuntimeException("su/catlean/bq", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/bq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
