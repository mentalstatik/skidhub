package su.catlean.module.misc;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class ChatSpammer extends Module {
   @NotNull
   public static final ChatSpammer i;
   static final KProperty[] q;
   @NotNull
   private static final ButtonSetting n;
   @NotNull
   private static final EnumSetting s;
   @NotNull
   private static final StringSetting D;
   @NotNull
   private static final BoolSetting Z;
   @NotNull
   private static final FloatSetting g;
   @NotNull
   private static final ii v;
   @NotNull
   private static List r;
   private static long V;
   @NotNull
   private static final File J;
   private static final long a = xf.a(4303321182221277960L, 2591988672470909036L, MethodHandles.lookup().lookupClass()).a(39946992601265L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map o;

   private ChatSpammer(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 73842689393759L;
      super(b<"t">(15737, 7242689663197450435L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final CallbackPayload H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 132226395247074L;
      return (cr)n.p(this, ix, q[0]);
   }

   private final void b(long var1, cr var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 108393876481702L;
      n.E(this, ix, q[0], var3);
   }

   private final c4 s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 7123175761967L;
      return (c4)s.p(this, ix, q[1]);
   }

   private final void Z(c4 var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 35112618795383L;
      s.E(this, ix, q[1], var1);
   }

   private final String n(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 36073117816405L;
      return (String)D.p(this, jx, q[2]);
   }

   private final void j(long var1, String var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 74767189362744L;
      D.E(this, ix, q[2], var3);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 101472512763477L;
      return (Boolean)Z.p(this, ix, q[3]);
   }

   private final void r(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 119638895159300L;
      Z.E(this, ix, q[3], var1);
   }

   private final float M(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 40482536998370L;
      return ((Number)g.p(this, jx, q[4])).floatValue();
   }

   private final void m(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 120838302899650L;
      g.E(this, ix, q[4], var3);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long jx = ix ^ 116863145854542L;
      r = this.t(jx);
   }

   @Flow
   public final void n(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatSpammer.txt]
   }

   private final String b(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 33407072477618L;
      Collection collection = lz.x(ix).getOnlinePlayers();
      Intrinsics.checkNotNullExpressionValue(collection, b<"t">(29316, 4572835304274703046L ^ var1));
      return CollectionsKt.randomOrNull(
         SequencesKt.toList(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(collection), ChatSpammer::q), ChatSpammer::M)), Random.Default
      );
   }

   private final String N(long var1) {
      var1 = a ^ var1;
      return "["
         + (char)(Random.Default.nextInt(c<"h">(12925, 3994445657335917534L ^ var1)) + c<"h">(18669, 5271387828394398022L ^ var1))
         + Random.Default.nextInt(c<"h">(1109, 8494964914434989563L ^ var1))
         + (char)(Random.Default.nextInt(c<"h">(13845, 3457051783377481652L ^ var1)) + c<"h">(181, 6336916642518587673L ^ var1))
         + "]";
   }

   private final List t(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatSpammer.txt]
   }

   private static final Unit J() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatSpammer.txt]
   }

   private static final boolean c() {
      long ix = a ^ 15625244514480L;
      long jx = ix ^ 87826952118651L;

      try {
         if (i.s(jx) == c4.WHISPERS) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6038883814564493043L, ix);
      }

      return false;
   }

   private static final String q(PlayerInfo var0) {
      long ix = a ^ 38055758041379L;
      Intrinsics.checkNotNullParameter(var0, b<"t">(1328, 6856371922705738724L ^ ix));
      return var0.getProfile().name();
   }

   private static final boolean M(String var0) {
      long ix = a ^ 31920909518171L;
      return Pattern.matches(b<"t">(29106, 1972976219770096405L ^ ix), var0);
   }

   static {
      long l1 = a ^ 134302318211299L;
      long i2 = l1 ^ 54922211635527L;
      long j2 = l1 ^ 90436563425146L;
      long k2 = l1 ^ 43964029215078L;
      long l2 = l1 ^ 42752874408735L;
      long i3 = l1 ^ 115853706483516L;
      long i5 = l1 ^ 133784312091362L;
      int j3 = (int)((l1 ^ 133784312091362L) >>> 48);
      int k3 = (int)((l1 ^ 133784312091362L) << 16 >>> 32);
      int l3 = (int)(i5 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[23];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ChatSpammer/1.txt>";
      int k1 = 2377 /* encrypted table #0, raw/blobs/ChatSpammer/0.txt */;
      char c0 = 16;
      int i4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i4, i4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i4 += c0) >= k1) {
                     c = astring;
                     d = new String[23];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int jx = 0;
                     String sx = "\u00f2\u00d4\u00f8\u00985\u00e0}d%\u0081\u00b7c\u0083\u00cf\u00ac\"\u0097\u00a6~h\u0098'\u00fc\u00c6\u007f\u00a7e\u0004fE*\u00cf\u0095\u00ab\u00a6\u00d6\u00b2\u0018\u00d1\u009d\u0096r\u00db?y\u0090X\u00f8\u00be&\u00c3\u0017\u00ef\u00fb\u00b5\u00f1;$D\u0095\u009e\u00ef\u00ee>&&%3\u00d9\u00f5\u00cb0";
                     int k = "\u00f2\u00d4\u00f8\u00985\u00e0}d%\u0081\u00b7c\u0083\u00cf\u00ac\"\u0097\u00a6~h\u0098'\u00fc\u00c6\u007f\u00a7e\u0004fE*\u00cf\u0095\u00ab\u00a6\u00d6\u00b2\u0018\u00d1\u009d\u0096r\u00db?y\u0090X\u00f8\u00be&\u00c3\u0017\u00ef\u00fb\u00b5\u00f1;$D\u0095\u009e\u00ef\u00ee>&&%3\u00d9\u00f5\u00cb0"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int j4 = jx++;
                        long k4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = k4;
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
                           long l4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[j4] = l4;
                                 if (b0 >= k) {
                                    h = along;
                                    j = new Integer[11];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          ChatSpammer.class, b<"t">(30601, 2253569694010816664L ^ l1), b<"t">(18295, 241647451534461035L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ChatSpammer.class, b<"t">(17716, 2989673798707382830L ^ l1), b<"t">(18922, 3892367829631207164L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ChatSpammer.class, b<"t">(16590, 3807005147125977049L ^ l1), b<"t">(2364, 7732538966723839522L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ChatSpammer.class, b<"t">(13864, 4087839037737433389L ^ l1), b<"t">(19275, 1946510266644038731L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ChatSpammer.class, b<"t">(27667, 9056147032981349128L ^ l1), b<"t">(26790, 9116834403409995684L ^ l1), 0
                                       )
                                    };
                                    q = akproperty;
                                    i = new ChatSpammer(i3);
                                    n = SettingFactory.D(i, b<"t">(18436, 534205572767811350L ^ l1), ChatSpammer::J, null, null, c<"h">(12173, 8444036832603007917L ^ l1), i2, null);
                                    s = SettingFactory.P(
                                       i, b<"t">(1792, 4224583156594821124L ^ l1), c4.GLOBAL, j2, null, null, c<"h">(8953, 7320926488665450196L ^ l1), null
                                    );
                                    D = SettingFactory.r(
                                       i,
                                       (char)j3,
                                       b<"t">(8701, 3207867192505200366L ^ l1),
                                       b<"t">(31341, 4782281224620160363L ^ l1),
                                       k3,
                                       null,
                                       ChatSpammer::c,
                                       4,
                                       null,
                                       (short)l3
                                    );
                                    Z = SettingFactory.r(i, b<"t">(2767, 2606025192769308127L ^ l1), false, null, null, c<"h">(8953, 7320926488665450196L ^ l1), l2, null);
                                    g = SettingFactory.H(
                                       i,
                                       b<"t">(5937, 8417730331229509686L ^ l1),
                                       5.0F,
                                       RangesKt.rangeTo(0.0F, 30.0F),
                                       null,
                                       null,
                                       c<"h">(32039, 594689725070489870L ^ l1),
                                       null,
                                       k2
                                    );
                                    v = new ii();
                                    r = CollectionsKt.emptyList();
                                    J = new File(y7.b(), b<"t">(26297, 3631015285577197985L ^ l1));
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = l4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00aa\u00f4\u00df\u0000m\u0004\u0000\u0015\u00fc\u00e4\u0018c\u0096T\u0014\u00f0";
                                 k = "\u00aa\u00f4\u00df\u0000m\u0004\u0000\u0015\u00fc\u00e4\u0018c\u0096T\u0014\u00f0".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = jx++;
                           k4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i4 += c0) < k1) {
                     c0 = s1.charAt(i4);
                     continue label54;
                  }

                  s1 = "\u00c4\u0000\u00f4\u00c2sS\u00b9\u0091m\u00ae\u00bc/\u00b0f'1\u00ef6\u00b2\u00b7\u00e82h\u00f3T\u00dd~{\u00ad\u00f3H\u00b9&\u00ac\u00e06\u0085\u0094\u00e6\u00df\u0018}\u0010Os\u0080|\u007f\u008d\u0004\n\u008a\\&B\u000eV*\u0002\u009b\u00b0bc1\u00f6";
                  k1 = "\u00c4\u0000\u00f4\u00c2sS\u00b9\u0091m\u00ae\u00bc/\u00b0f'1\u00ef6\u00b2\u00b7\u00e82h\u00f3T\u00dd~{\u00ad\u00f3H\u00b9&\u00ac\u00e06\u0085\u0094\u00e6\u00df\u0018}\u0010Os\u0080|\u007f\u008d\u0004\n\u008a\\&B\u000eV*\u0002\u009b\u00b0bc1\u00f6"
                     .length();
                  c0 = '(';
                  i4 = -1;
            }

            s2 = s1.substring(++i4, i4 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19048;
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
            throw new RuntimeException("su/catlean/a_", exception);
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
         throw new RuntimeException("su/catlean/a_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16725;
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/a_", exception);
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
         throw new RuntimeException("su/catlean/a_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
