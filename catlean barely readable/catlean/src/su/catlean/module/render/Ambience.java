package su.catlean.module.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.ClearColorEvent;
import su.catlean.event.events.world.ApplyFogEvent;
import su.catlean.module.Module;

public final class Ambience extends Module {
   @NotNull
   public static final Ambience n;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final IntSetting j;
   @NotNull
   private static final IntSetting U;
   @NotNull
   private static final ColorSetting G;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final IntSetting P;
   private static long L;
   private static final long a = xf.a(4282057128473808071L, 7973430168343013592L, MethodHandles.lookup().lookupClass()).a(200360580792160L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private Ambience(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 11631033037444L;
      super(b<"c">(10386, 8067452098403356992L ^ ix), SubCategories.M(), null, jx, 4, null);
   }

   private final boolean d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 122250272125161L;
      return (Boolean)r.p(this, ix, N[0]);
   }

   private final int T(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 119690545560141L;
      return ((Number)j.p(this, jx, N[1])).intValue();
   }

   private final int i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 123510325353559L;
      return ((Number)U.p(this, ix, N[2])).intValue();
   }

   private final Color y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 82132311250406L;
      return (Color)G.p(this, ix, N[3]);
   }

   private final boolean H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 70794455313743L;
      return (Boolean)M.p(this, ix, N[4]);
   }

   private final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 123604117921816L;
      return (Boolean)T.p(this, ix, N[5]);
   }

   private final int q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 33536485941301L;
      return ((Number)P.p(this, ix, N[c<"h">(32179, 1795688548063586849L ^ var1)])).intValue();
   }

   private final void e(int var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 19803199341227L;
      P.E(this, ix, N[c<"h">(7842, 729745673581030954L ^ var2)], var1);
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Ambience.txt]
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Ambience.txt]
   }

   @Flow
   private final void U(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Ambience.txt]
   }

   @Flow
   public final void V(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Ambience.txt]
   }

   @Flow
   private final void u(ApplyFogEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Ambience.txt]
   }

   @Flow
   private final void t(ClearColorEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Ambience.txt]
   }

   public final int a(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      String[] astring1 = xm.a<"m">(4826642460722628489L, ix);
      double d0 = ZonedDateTime.now().toLocalTime().toSecondOfDay();
      double d1 = d0 / 86400.0 * 24000.0;
      String[] astring = astring1;
      int k = (int)((d1 - c<"h">(7729, 8254314938494319491L ^ ix) + c<"h">(23276, 2983104476553068363L ^ ix)) % c<"h">(32158, 1136008686761089066L ^ ix));
      if (astring != null) {
         int jx = xm.a<"m">(4813089057208155521L, ix);
         xm.a<"m">(++jx, 4810972664180362192L, ix);
      }

      return k;
   }

   private static final boolean L() {
      long ix = a ^ 114624380398046L;
      long jx = ix ^ 71207139461331L;
      return n.d(jx);
   }

   private static final boolean G() {
      long ix = a ^ 114437245844969L;
      long jx = ix ^ 71018800094436L;
      return n.d(jx);
   }

   private static final boolean Y() {
      long ix = a ^ 71848011646190L;
      long jx = ix ^ 116390628386275L;
      return n.d(jx);
   }

   private static final boolean R() {
      long ix = a ^ 3873340289349L;
      long jx = ix ^ 4717794823662L;
      return n.H(jx);
   }

   private static final boolean f() {
      long ix = a ^ 35807713317236L;
      long jx = ix ^ 43286918475231L;
      return n.H(jx);
   }

   static {
      long l1 = a ^ 44912876326462L;
      long k4 = l1 ^ 125474150129466L;
      int i2 = (int)((l1 ^ 125474150129466L) >>> 32);
      int j2 = (int)((l1 ^ 125474150129466L) << 32 >>> 48);
      int k2 = (int)(k4 << 48 >>> 48);
      long l2 = l1 ^ 68219341030724L;
      long i3 = l1 ^ 63025075857820L;
      long j3 = l1 ^ 81071539939595L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[22];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Ambience/1.txt>";
      int k1 = 2319 /* encrypted table #0, raw/blobs/Ambience/0.txt */;
      char c0 = 24;
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     c = astring;
                     d = new String[22];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[17];
                     int jx = 0;
                     String s = "_\u00ef\f\u00db\u00a7\u00cd\u00b8\u0000\u00dc\u0088\u00f5\u009f\u0085\u001b$\u00bf\u000fK\u00aeX\u00e1$\u00c60\u00a9Q\u00bc\u009f\u00d6(L[\u00a1\u009d\u001e\u00eb\u00fe\u00e2\u00b8\u007f\t\u0081\u00fe\u00e9\u000e0\u00a2=\u00867\u0003K\u00a7s\u00c3\u00cc\u0084\u00f98\u009b\u0017\u0086\u0001\u0095\u0083\u0005fC\u00181\u00caP\u00d2w\u00ef\u00b7\u001d\u0087!&\u00fd\u00b1Q\u00c5f\u00d57\u0080\u00e7~<?\u0004\u00a6\u0015j\u00a3\u0010\u00f3\u00ccN\u00ec\u00c1f2^K\u00d3\u0088/K\u009c\u0085\u00ba\u00e2\u00f2\u00f1\u00f5\u0012<";
                     int k = "_\u00ef\f\u00db\u00a7\u00cd\u00b8\u0000\u00dc\u0088\u00f5\u009f\u0085\u001b$\u00bf\u000fK\u00aeX\u00e1$\u00c60\u00a9Q\u00bc\u009f\u00d6(L[\u00a1\u009d\u001e\u00eb\u00fe\u00e2\u00b8\u007f\t\u0081\u00fe\u00e9\u000e0\u00a2=\u00867\u0003K\u00a7s\u00c3\u00cc\u0084\u00f98\u009b\u0017\u0086\u0001\u0095\u0083\u0005fC\u00181\u00caP\u00d2w\u00ef\u00b7\u001d\u0087!&\u00fd\u00b1Q\u00c5f\u00d57\u0080\u00e7~<?\u0004\u00a6\u0015j\u00a3\u0010\u00f3\u00ccN\u00ec\u00c1f2^K\u00d3\u0088/K\u009c\u0085\u00ba\u00e2\u00f2\u00f1\u00f5\u0012<"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[17];
                                    KProperty[] akproperty = new KProperty[c<"h">(30785, 5080512759891630591L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Ambience.class, b<"c">(20420, 7196101737657786600L ^ l1), b<"c">(2396, 8730609512217060978L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Ambience.class, b<"c">(19499, 3144552596376642318L ^ l1), b<"c">(15897, 3222428865658065206L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       Ambience.class, b<"c">(9198, 7304521947610582239L ^ l1), b<"c">(7847, 8980690865967903124L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Ambience.class, b<"c">(7898, 6845129674440782334L ^ l1), b<"c">(2200, 4692953517124265919L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Ambience.class, b<"c">(10298, 242408148045661979L ^ l1), b<"c">(30881, 2535074127333808021L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Ambience.class, b<"c">(12548, 2943343211338571308L ^ l1), b<"c">(20022, 1720747063655457046L ^ l1), 0
                                    );
                                    akproperty[c<"h">(32179, 1795676175388122127L ^ l1)] = new MutablePropertyReference1Impl(
                                       Ambience.class, b<"c">(10512, 7571097550714308128L ^ l1), b<"c">(25286, 7415111573003128292L ^ l1), 0
                                    );
                                    N = akproperty;
                                    n = new Ambience(i2, j2, (char)k2);
                                    r = SettingFactory.r(n, b<"c">(20311, 4353892151672496250L ^ l1), true, null, null, c<"h">(27821, 5239992405007207710L ^ l1), i3, null);
                                    j = SettingFactory.i(
                                       n,
                                       l2,
                                       b<"c">(19335, 8464218230977356973L ^ l1),
                                       0,
                                       new IntRange(0, c<"h">(22262, 1954020793944880973L ^ l1)),
                                       null,
                                       Ambience::L,
                                       c<"h">(11816, 3903567668591677341L ^ l1),
                                       null
                                    );
                                    U = SettingFactory.i(
                                       n,
                                       l2,
                                       b<"c">(31203, 7463362870114047702L ^ l1),
                                       c<"h">(8011, 2957743250557566714L ^ l1),
                                       new IntRange(c<"h">(22797, 1233904151260706997L ^ l1), c<"h">(26472, 818818500215998161L ^ l1)),
                                       null,
                                       Ambience::G,
                                       c<"h">(31123, 508703900632782889L ^ l1),
                                       null
                                    );
                                    G = SettingFactory.T(
                                       n,
                                       b<"c">(29806, 7616505337214950213L ^ l1),
                                       new Color(c<"h">(8594, 2552497309485318189L ^ l1)),
                                       j3,
                                       null,
                                       Ambience::Y,
                                       4,
                                       null
                                    );
                                    M = SettingFactory.r(n, b<"c">(18419, 2495735105265461441L ^ l1), false, null, null, c<"h">(15083, 7037742073548659548L ^ l1), i3, null);
                                    T = SettingFactory.r(n, b<"c">(16667, 7973741905493913149L ^ l1), false, null, Ambience::R, 4, i3, null);
                                    P = SettingFactory.i(
                                       n,
                                       l2,
                                       b<"c">(31360, 8720896700004586915L ^ l1),
                                       c<"h">(10955, 7016775418253298553L ^ l1),
                                       new IntRange(0, c<"h">(12117, 2561546872171843304L ^ l1)),
                                       null,
                                       Ambience::f,
                                       c<"h">(31123, 508703900632782889L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00185\u00a5v\u00b8\u009a\u00bc\u00a5\u007f\u00ef^\tw'\u00d8\u0099";
                                 k = "\u00185\u00a5v\u00b8\u009a\u00bc\u00a5\u007f\u00ef^\tw'\u00d8\u0099".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "9\u00b0}\u0016\u0013\u001b\u00ffY\u00d4\u00e7&\u00a9(U\u00f8C(s\u00f0$\u000b\u009b\u00a7G}\u00e2\u00af\u00b72\u0081#\u00cf#\u0001\u00f0\bW\u00f2\u00a5\u0083\u00fa\u00a5z\u0097h\u00c3\u00cf\u0014SU<\u00bf\u00e8\u00aaoe\u001e";
                  k1 = "9\u00b0}\u0016\u0013\u001b\u00ffY\u00d4\u00e7&\u00a9(U\u00f8C(s\u00f0$\u000b\u009b\u00a7G}\u00e2\u00af\u00b72\u0081#\u00cf#\u0001\u00f0\bW\u00f2\u00a5\u0083\u00fa\u00a5z\u0097h\u00c3\u00cf\u0014SU<\u00bf\u00e8\u00aaoe\u001e"
                     .length();
                  c0 = 16;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26846;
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
            throw new RuntimeException("su/catlean/ev", exception);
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
         throw new RuntimeException("su/catlean/ev" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9804;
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
            throw new RuntimeException("su/catlean/ev", exception);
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
         throw new RuntimeException("su/catlean/ev" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
