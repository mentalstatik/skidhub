package su.catlean.module.player;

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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoRespawn extends Module {
   @NotNull
   public static final AutoRespawn T;
   static final KProperty[] u;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final EnumSetting B;
   @NotNull
   private static final StringSetting j;
   @NotNull
   private static final StringSetting U;
   @NotNull
   private static final EnumSetting n;
   private static boolean s;
   private static int G;
   private static final long a = xf.a(5874169954474334722L, 7423184986581437608L, MethodHandles.lookup().lookupClass()).a(240522045078291L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AutoRespawn(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      long jx = ix ^ 122378338692879L;
      super(b<"x">(583, 8158412778369909833L ^ ix), SubCategories.H(), null, jx, 4, null);
   }

   private final boolean C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 64049452087987L;
      return (Boolean)q.p(this, ix, u[0]);
   }

   private final d6 c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 121526342698955L;
      return (d6)B.p(this, ix, u[1]);
   }

   private final String k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 61189588248394L;
      return (String)j.p(this, ix, u[2]);
   }

   private final String h(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 115161883486374L;
      return (String)U.p(this, ix, u[3]);
   }

   private final u1 N(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ a;
      long jx = ix ^ 99237733592749L;
      return (u1)n.p(this, jx, u[4]);
   }

   @Flow
   private final void A(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoRespawn.txt]
   }

   @Flow
   private final void J(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoRespawn.txt]
   }

   public final void i(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoRespawn.txt]
   }

   private static final boolean m() {
      long ix = a ^ 111167036926861L;
      long jx = ix ^ 83771742354850L;

      try {
         if (T.c(jx) == d6.KIT) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7821959376518600520L, ix);
      }

      return false;
   }

   private static final boolean X() {
      long ix = a ^ 103141504736758L;
      long jx = ix ^ 128527828421593L;

      try {
         if (T.c(jx) == d6.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 1942764795594940723L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 62804205959658L;
      int i2 = (int)((l1 ^ 6601343579493L) >>> 56);
      long j2 = (l1 ^ 6601343579493L) << 8 >>> 8;
      long k2 = l1 ^ 6314511101434L;
      long l2 = l1 ^ 124367168623007L;
      long l4 = l1 ^ 50935215302754L;
      int i3 = (int)((l1 ^ 50935215302754L) >>> 48);
      int j3 = (int)((l1 ^ 50935215302754L) << 16 >>> 32);
      int k3 = (int)(l4 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoRespawn/1.txt>";
      int k1 = 3272 /* encrypted table #0, raw/blobs/AutoRespawn/0.txt */;
      char c0 = 16;
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     c = astring;
                     d = new String[25];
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
                     int jx = 0;
                     String sx = "\u001c\u0082!\u00aa\u00da6\u00ec\r\u00c0\u00b4\u00de\u001c\u00c1\u00b3x\u0084";
                     int k = "\u001c\u0082!\u00aa\u00da6\u00ec\r\u00c0\u00b4\u00de\u001c\u00c1\u00b3x\u0084".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          AutoRespawn.class, b<"x">(24544, 2106283333638138500L ^ l1), b<"x">(9450, 2011638492724318614L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(AutoRespawn.class, b<"x">(252, 7043923645448582535L ^ l1), b<"x">(28536, 3591934440358615552L ^ l1), 0),
                                       new PropertyReference1Impl(AutoRespawn.class, b<"x">(22457, 8067855956371317467L ^ l1), b<"x">(6362, 769599627589742001L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          AutoRespawn.class, b<"x">(12538, 5578244687294743940L ^ l1), b<"x">(18425, 5755147124359934611L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(AutoRespawn.class, b<"x">(1545, 453038934872716144L ^ l1), b<"x">(6619, 1605664593456688318L ^ l1), 0)
                                    };
                                    u = akproperty;
                                    T = new AutoRespawn((byte)i2, j2);
                                    q = SettingFactory.r(T, b<"x">(24376, 8420893803627457105L ^ l1), true, null, null, c<"c">(23219, 2417327908949752468L ^ l1), l2, null);
                                    B = SettingFactory.P(T, b<"x">(9729, 6785781028363260798L ^ l1), d6.KIT, k2, null, null, c<"c">(13737, 362702953016071564L ^ l1), null);
                                    j = SettingFactory.r(
                                       T,
                                       (char)i3,
                                       b<"x">(1336, 8853375210795397200L ^ l1),
                                       b<"x">(440, 8780043627746391262L ^ l1),
                                       j3,
                                       null,
                                       AutoRespawn::m,
                                       4,
                                       null,
                                       (short)k3
                                    );
                                    U = SettingFactory.r(
                                       T,
                                       (char)i3,
                                       b<"x">(5238, 6883961127562436865L ^ l1),
                                       b<"x">(2829, 7620546045233135213L ^ l1),
                                       j3,
                                       null,
                                       AutoRespawn::X,
                                       4,
                                       null,
                                       (short)k3
                                    );
                                    n = SettingFactory.P(
                                       T, b<"x">(19899, 1259487516267788506L ^ l1), u1.DELAYED, k2, null, null, c<"c">(13737, 362702953016071564L ^ l1), null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00ef\u00e1\u008c\u0089e\u00fd\u00de\u009c\u00c5\u00dc\u0000n,\u00a8\u0098V";
                                 k = "\u00ef\u00e1\u008c\u0089e\u00fd\u00de\u009c\u00c5\u00dc\u0000n,\u00a8\u0098V".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00ca\u001de\u000b\u001b^qR\u009cO9g\u00c3\u0081\u00afeb\u00c7p\u0001GF\u001b\u0088\u009b\u0099u\u00f6(l\u00b4\u0016\u00f2m\u00a8\u00f94\u00a8^s\u00fbA\u00f9\u00cezz\u0084d,G\u00c9\u00a77\u00171\u00fa}\u009c\u009c\u0086\u00d1\u00ea\u00e1M\u00cd(;\u001cF(\u00b3\u008e\u0010\u00d5Y!\u00ca\u00b2\u0083hc&B\u0080\u00b8\u0089\u0000\u0087\u0093";
                  k1 = "\u00ca\u001de\u000b\u001b^qR\u009cO9g\u00c3\u0081\u00afeb\u00c7p\u0001GF\u001b\u0088\u009b\u0099u\u00f6(l\u00b4\u0016\u00f2m\u00a8\u00f94\u00a8^s\u00fbA\u00f9\u00cezz\u0084d,G\u00c9\u00a77\u00171\u00fa}\u009c\u009c\u0086\u00d1\u00ea\u00e1M\u00cd(;\u001cF(\u00b3\u008e\u0010\u00d5Y!\u00ca\u00b2\u0083hc&B\u0080\u00b8\u0089\u0000\u0087\u0093"
                     .length();
                  c0 = 'H';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19091;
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
            throw new RuntimeException("su/catlean/a0", exception);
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
      String sx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/a0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8153;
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
            throw new RuntimeException("su/catlean/a0", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/a0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
