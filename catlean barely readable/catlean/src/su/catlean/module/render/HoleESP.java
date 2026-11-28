package su.catlean.module.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.config.r;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;

public final class HoleESP extends Module {
   @NotNull
   public static final HoleESP g;
   static final KProperty[] q;
   @NotNull
   private static final EnumSetting p;
   @NotNull
   private static final ColorSetting n;
   @NotNull
   private static final IntSetting W;
   private static int d;
   @NotNull
   private static List F;
   private static final long a = xf.a(-4255866011856276636L, -1362784136244648069L, MethodHandles.lookup().lookupClass()).a(243700091241564L);
   private static final String[] c;
   private static final String[] e;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map o;

   private HoleESP(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 74089147677627L;
      super(b<"b">(16905, 3395749767112227822L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   private final fa O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 110031782829051L;
      return (fa)p.p(this, ix, q[0]);
   }

   private final Color N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 102359026076789L;
      return (Color)n.p(this, ix, q[1]);
   }

   private final int c(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 100305207276126L;
      return ((Number)W.p(this, jx, q[2])).intValue();
   }

   private final void b(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 91900847541303L;
      W.E(this, ix, q[2], var3);
   }

   @Flow
   private final void B(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HoleESP.txt]
   }

   @Flow
   private final void z(PlayerUpdateEvent var1) {
      long ix = a ^ 6837193839817L;
      long i1 = ix ^ 103446511623287L;
      int jx = (int)((ix ^ 103446511623287L) >>> 48);
      int k = (int)((ix ^ 103446511623287L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      F = this.R((short)jx, (char)k, l);
   }

   private final List R(short param1, char param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HoleESP.txt]
   }

   static {
      long l1 = a ^ 127250365265445L;
      long i2 = l1 ^ 108431952918354L;
      long j2 = l1 ^ 106149516783134L;
      long k2 = l1 ^ 19128241186799L;
      long l2 = l1 ^ 113068667653024L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/HoleESP/1.txt>";
      int k1 = 1284 /* encrypted table #0, raw/blobs/HoleESP/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s4 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s4;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     e = new String[14];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int jx = 0;
                     String s = "m\u0086m\n\u00d7\u00f9\u0006\u00feF$\u00bb\u0081\u009e:\u00da\u0003N\u00dbH4\u00c5Rt<g\u001c\u00b7\"\u00a8\u00ae\u00ef\u00c1\u00e0\u0015\u00b8,\u00f4\u00fc \u00b6";
                     int k = "m\u0086m\n\u00d7\u00f9\u0006\u00feF$\u00bb\u0081\u009e:\u00da\u0003N\u00dbH4\u00c5Rt<g\u001c\u00b7\"\u00a8\u00ae\u00ef\u00c1\u00e0\u0015\u00b8,\u00f4\u00fc \u00b6"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          HoleESP.class, b<"b">(29149, 1044753338449016157L ^ l1), b<"b">(18114, 4194731566270808652L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          HoleESP.class, b<"b">(21590, 9093313220625830109L ^ l1), b<"b">(23747, 2776587146913978439L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          HoleESP.class, b<"b">(10220, 175552452693943137L ^ l1), b<"b">(4683, 2750125229279598280L ^ l1), 0
                                       )
                                    };
                                    q = akproperty;
                                    g = new HoleESP(j2);
                                    p = SettingFactory.P(
                                       g, b<"b">(27869, 4968409078734989400L ^ l1), fa.CROSS, i2, null, null, c<"a">(20099, 6690265092795564751L ^ l1), null
                                    );
                                    fh fh = g;
                                    String s3 = b<"b">(25064, 2093716381840352610L ^ l1);
                                    Color color = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"b">(16952, 1989091528711964340L ^ l1));
                                    n = SettingFactory.T(fh, s3, color, l2, null, null, c<"a">(6421, 5654284464266532184L ^ l1), null);
                                    W = SettingFactory.i(
                                       g,
                                       k2,
                                       b<"b">(9262, 4453072673006739628L ^ l1),
                                       c<"a">(32032, 6545197695831847274L ^ l1),
                                       new IntRange(1, c<"a">(9142, 7076658439815852025L ^ l1)),
                                       null,
                                       null,
                                       c<"a">(18261, 7781978757198351131L ^ l1),
                                       null
                                    );
                                    F = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d2[\u00ce\u00be\u00a1z\u00eb\u00c5\u00b5\u0019ro};\u00b9\u0098";
                                 k = "\u00d2[\u00ce\u00be\u00a1z\u00eb\u00c5\u00b5\u0019ro};\u00b9\u0098".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s4;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "l\u0000\u0091\u00b1p\u00e7r\u00a1\u00b6\u00e7E\u001b<\u00eb\u00da\u00e48t#\u00e8\bE\fS7\u00e8\u00a7\u00ec\u00d71R~\u0095\u001f\u00e6\u00eb\u00b5R\u00e1\u0082\u00cd(1\u00b8\u00ac$\u001f} \u00fcF\u00ed\u00f4\u00d3\u00d8{\u0088#\u0080Cm3@r\u0010\u00a1FS\u00f5in\u00bc$";
                  k1 = "l\u0000\u0091\u00b1p\u00e7r\u00a1\u00b6\u00e7E\u001b<\u00eb\u00da\u00e48t#\u00e8\bE\fS7\u00e8\u00a7\u00ec\u00d71R~\u0095\u001f\u00e6\u00eb\u00b5R\u00e1\u0082\u00cd(1\u00b8\u00ac$\u001f} \u00fcF\u00ed\u00f4\u00d3\u00d8{\u0088#\u0080Cm3@r\u0010\u00a1FS\u00f5in\u00bc$"
                     .length();
                  c0 = 16;
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8669;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e_", exception);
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
         throw new RuntimeException("su/catlean/e_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10522;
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
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e_", exception);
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
         throw new RuntimeException("su/catlean/e_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
