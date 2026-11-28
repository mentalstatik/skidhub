package su.catlean.module.combat;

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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class PopCounter extends Module {
   @NotNull
   public static final PopCounter G;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final ii y;
   private static final long a = xf.a(-3130934958951858919L, -3535046979137518333L, MethodHandles.lookup().lookupClass()).a(103614687064641L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private PopCounter(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 109194489951856L;
      super(b<"p">(21775, 523732110905498713L ^ var1), SubCategories.l(), null, ix, 4, null);
   }

   private final float G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 10853766528569L;
      return ((Number)i.p(this, ix, R[0])).floatValue();
   }

   private final boolean a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 123570946580548L;
      return (Boolean)S.p(this, ix, R[1]);
   }

   @Flow
   private final void b(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PopCounter.txt]
   }

   @Flow
   public final void f(@NotNull ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PopCounter.txt]
   }

   private final void b(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PopCounter.txt]
   }

   private final int Q(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PopCounter.txt]
   }

   private final float H(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 63496540751255L;
      return lz.l(jx).getHealth() + lz.l(jx).getAbsorptionAmount();
   }

   static {
      long l1 = a ^ 90437728469207L;
      long i2 = l1 ^ 107049171997991L;
      long j2 = l1 ^ 99248471828990L;
      long k2 = l1 ^ 100442446242695L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/PopCounter/1.txt>";
      int k1 = 1113 /* encrypted table #0, raw/blobs/PopCounter/0.txt */;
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
                     d = new String[10];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "/h\u00e3/\u001a9\u00c5\u0092\u00a7\u00bd;\u00cb\u0005~\u00f2j\u00f0\u00e3\u00aeqq\u00e7)B";
                     int k = "/h\u00e3/\u001a9\u00c5\u0092\u00a7\u00bd;\u00cb\u0005~\u00f2j\u00f0\u00e3\u00aeqq\u00e7)B".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = jx++;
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
                                    h = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          PopCounter.class, b<"p">(10482, 5713048971596741052L ^ l1), b<"p">(16878, 1579908616595919016L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          PopCounter.class, b<"p">(12152, 5179656101683248697L ^ l1), b<"p">(21542, 809524410674496873L ^ l1), 0
                                       )
                                    };
                                    R = akproperty;
                                    G = new PopCounter(i2);
                                    i = SettingFactory.H(
                                       G,
                                       b<"p">(13641, 6565365331393782798L ^ l1),
                                       16.0F,
                                       RangesKt.rangeTo(0.0F, 36.0F),
                                       null,
                                       null,
                                       c<"d">(2000, 6196025024854283688L ^ l1),
                                       null,
                                       j2
                                    );
                                    S = SettingFactory.r(G, b<"p">(26068, 6933320964971328657L ^ l1), false, null, null, c<"d">(18673, 2511983202874202767L ^ l1), k2, null);
                                    y = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ff\u00be\u00c2\u00b6\u00c0*\u008d\u0097\u00ed\u00aa\u00ab?_\u00cc\u00c4\u00b3";
                                 k = "\u00ff\u00be\u00c2\u00b6\u00c0*\u008d\u0097\u00ed\u00aa\u00ab?_\u00cc\u00c4\u00b3".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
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

                  s1 = "\u008a\u00f7\u00af9\u001b'\u000f\u00a8\u00e8\u009e\u0002w\u00d7\u00ea\u00ad\u0018\u0098&\u0094\u00ab\u0093@\u0003\u00f0\u00f4\u00a9\u0081S\u008b\u00b3\u00fe\u0014\u00de\u0000\u00cf\u00e3^v\u0094\u0012\u0010/7\u00dbh{\u0092\u00bc\u007f\u00b9\u00a0\u0080\u0097\u00c3\u00cbg\u001b";
                  k1 = "\u008a\u00f7\u00af9\u001b'\u000f\u00a8\u00e8\u009e\u0002w\u00d7\u00ea\u00ad\u0018\u0098&\u0094\u00ab\u0093@\u0003\u00f0\u00f4\u00a9\u0081S\u008b\u00b3\u00fe\u0014\u00de\u0000\u00cf\u00e3^v\u0094\u0012\u0010/7\u00dbh{\u0092\u00bc\u007f\u00b9\u00a0\u0080\u0097\u00c3\u00cbg\u001b"
                     .length();
                  c0 = '(';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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

   private static String c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23715;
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
            throw new RuntimeException("su/catlean/jm", exception);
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
      String s = c(ix, jx);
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
         throw new RuntimeException("su/catlean/jm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8094;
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
            throw new RuntimeException("su/catlean/jm", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = e(ix, jx);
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
         throw new RuntimeException("su/catlean/jm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
