package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.model.c;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoHarvest extends Module {
   @NotNull
   public static final AutoHarvest q;
   static final KProperty[] t;
   @NotNull
   private static final EnumSetting g;
   @NotNull
   private static final IntSetting s;
   @NotNull
   private static final GroupSetting j;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting Q;
   @NotNull
   private static final oy L;
   private static final long a = xf.a(-2271456829016754703L, 2584830040601945551L, MethodHandles.lookup().lookupClass()).a(138493768912834L);
   private static final String[] c;
   private static final String[] d;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] o;
   private static final Map p;

   private AutoHarvest(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 12388757801389L;
      super(b<"o">(18491, 1855305012484096415L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final uv q(char var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 74319742973277L;
      return (uv)g.p(this, jx, t[0]);
   }

   private final void j(long var1, uv var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 5895432821179L;
      g.E(this, ix, t[0], var3);
   }

   private final int Q(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long jx = ix ^ 88498912158282L;
      return ((Number)s.p(this, jx, t[1])).intValue();
   }

   private final void b(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 22618036505226L;
      s.E(this, ix, t[1], var3);
   }

   private final Condition s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 87243576733394L;
      return (nl)j.p(this, ix, t[2]);
   }

   private final boolean J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 91557413924281L;
      return (Boolean)n.p(this, ix, t[3]);
   }

   private final void p(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 102909880298183L;
      n.E(this, ix, t[3], var3);
   }

   private final boolean t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 32627833504147L;
      return (Boolean)e.p(this, ix, t[4]);
   }

   private final void E(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 15442564962638L;
      e.E(this, ix, t[4], var3);
   }

   private final boolean v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 55496849530369L;
      return (Boolean)I.p(this, ix, t[5]);
   }

   private final void x(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 100719962595433L;
      I.E(this, ix, t[5], var3);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 56546886106937L;
      return (Boolean)W.p(this, ix, t[c<"h">(22938, 4162071975325065147L ^ var1)]);
   }

   private final void K(boolean var1, int var2, char var3, short var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 103921700864523L;
      W.E(this, jx, t[c<"h">(6728, 3317975161667544277L ^ ix)], var1);
   }

   private final boolean h(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 48855016421483L;
      return (Boolean)X.p(this, ix, t[c<"h">(18592, 5853165952963135954L ^ var1)]);
   }

   private final void V(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 29165409222434L;
      X.E(this, ix, t[c<"h">(26488, 6864303365185971405L ^ var1)], var3);
   }

   private final boolean H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 117505111504342L;
      return (Boolean)Q.p(this, ix, t[c<"h">(2486, 3457135506820629884L ^ var1)]);
   }

   private final void D(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 34631121264457L;
      Q.E(this, ix, t[c<"h">(10394, 6077749545197308747L ^ var2)], var1);
   }

   @Flow
   private final void J(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoHarvest.txt]
   }

   private final List f(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoHarvest.txt]
   }

   private static final boolean I(ItemStack var0) {
      long ix = a ^ 88218710130959L;
      Intrinsics.checkNotNullParameter(var0, b<"o">(19185, 9119667952185241979L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.BONE_MEAL);
   }

   private static final Unit P(BlockHitResult var0) {
      long ix = a ^ 66254683465909L;
      long jx = ix ^ 483278309252L;
      long k = ix ^ 118280404296249L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, var0);
      lz.l(jx).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   private static final Unit K(ga var0, BlockHitResult var1) {
      long ix = a ^ 61816714673814L;
      long j1 = ix ^ 65985788942895L;
      int jx = (int)((ix ^ 65985788942895L) >>> 48);
      int k = (int)((ix ^ 65985788942895L) << 16 >>> 48);
      int l = (int)(j1 << 32 >>> 32);
      long i1 = ix ^ 139173852473545L;
      p2.N.i(var0.S(), q.q((char)jx, (short)k, l), i1, AutoHarvest::P);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 21740428243047L;
      long i2 = l1 ^ 29899781099345L;
      long j2 = l1 ^ 80068940044874L;
      long k2 = l1 ^ 18351067577204L;
      long l2 = l1 ^ 109175330925513L;
      long j5 = l1 ^ 119589081192254L;
      int i3 = (int)((l1 ^ 119589081192254L) >>> 48);
      int j3 = (int)((l1 ^ 119589081192254L) << 16 >>> 32);
      int k3 = (int)(j5 << 48 >>> 48);
      long l3 = l1 ^ 110032666855185L;
      long i4 = l1 ^ 42062917827113L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[39];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoHarvest/1.txt>";
      int k1 = 4710 /* encrypted table #0, raw/blobs/AutoHarvest/0.txt */;
      char c0 = 16;
      int j4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j4, j4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j4 += c0) >= k1) {
                     c = astring;
                     d = new String[39];
                     p = new HashMap(13);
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
                     String sx = "N\u00edc6\u0014\u009c\u00b9QJ\u008c\u00d2\u0080v\u00e4\u00ec\u00b1\u0005\u00da\u00a5!:\u0015\u00c9W\u0082\u0002\u00f0\u009f)\u0086t\u0089\u0016\u00c2;\u00d3\u00e7\u0091\"\u000eKd9\u009f\u001d\u00cb\u0097\u00eb\u00a9\u00fb&@\u00d6|\u00d7\u0084\u0094\u00b2\rl6Y\u00e2\u00e7.k\u00c5\u00c0\u00ff\u0007\u00b0+";
                     int k = "N\u00edc6\u0014\u009c\u00b9QJ\u008c\u00d2\u0080v\u00e4\u00ec\u00b1\u0005\u00da\u00a5!:\u0015\u00c9W\u0082\u0002\u00f0\u009f)\u0086t\u0089\u0016\u00c2;\u00d3\u00e7\u0091\"\u000eKd9\u009f\u001d\u00cb\u0097\u00eb\u00a9\u00fb&@\u00d6|\u00d7\u0084\u0094\u00b2\rl6Y\u00e2\u00e7.k\u00c5\u00c0\u00ff\u0007\u00b0+"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k4 = jx++;
                        long l4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l4;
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
                           long i5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k4] = i5;
                                 if (b0 >= k) {
                                    i = along;
                                    o = new Integer[11];
                                    KProperty[] akproperty = new KProperty[c<"h">(18714, 7610006605270124691L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(14771, 6068798591910540143L ^ l1), b<"o">(12683, 4895684838567050087L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(12473, 4693425119252675141L ^ l1), b<"o">(27053, 912093271993754453L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(21981, 6998932681150406444L ^ l1), b<"o">(19588, 1102970695439615589L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(6585, 3729242107885966174L ^ l1), b<"o">(9001, 5676457637412039155L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(31531, 7325709601214837186L ^ l1), b<"o">(27844, 1495944940625962542L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(28224, 7268063030699271347L ^ l1), b<"o">(7413, 3561316166104798750L ^ l1), 0
                                    );
                                    akproperty[c<"h">(22938, 4162102355727390740L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(9631, 872043718247870317L ^ l1), b<"o">(14749, 7893664340409021248L ^ l1), 0
                                    );
                                    akproperty[c<"h">(26488, 6864254610618918645L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(9255, 1903725329423101657L ^ l1), b<"o">(270, 2013832918596897786L ^ l1), 0
                                    );
                                    akproperty[c<"h">(10394, 6077845478682716440L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoHarvest.class, b<"o">(31366, 4689606930015826047L ^ l1), b<"o">(4865, 8607904479065823721L ^ l1), 0
                                    );
                                    t = akproperty;
                                    q = new AutoHarvest(j2);
                                    g = SettingFactory.P(
                                       q,
                                       b<"o">(13725, 1559271486227513200L ^ l1),
                                       uv.SILENT_FULL,
                                       k2,
                                       null,
                                       null,
                                       c<"h">(3094, 5636672430171377045L ^ l1),
                                       null
                                    );
                                    s = SettingFactory.i(
                                       q,
                                       l2,
                                       b<"o">(29187, 1602127661677951230L ^ l1),
                                       0,
                                       new IntRange(0, c<"h">(8389, 5478099828927455557L ^ l1)),
                                       null,
                                       null,
                                       c<"h">(26656, 5844646733686745515L ^ l1),
                                       null
                                    );
                                    j = SettingFactory.f(q, b<"o">(22149, 5943545457004059744L ^ l1), ConditionMode.BOOLS, null, 4, i4, null);
                                    n = SettingFactory.r(
                                       q, b<"o">(11643, 2771075646456883093L ^ l1), true, q.s(i2), null, c<"h">(10394, 6077845478682716440L ^ l1), l3, null
                                    );
                                    e = SettingFactory.r(
                                       q, b<"o">(16410, 3150597863042452218L ^ l1), true, q.s(i2), null, c<"h">(10394, 6077845478682716440L ^ l1), l3, null
                                    );
                                    I = SettingFactory.r(q, b<"o">(813, 7053227321384913353L ^ l1), true, q.s(i2), null, c<"h">(10394, 6077845478682716440L ^ l1), l3, null);
                                    W = SettingFactory.r(
                                       q, b<"o">(25400, 3874206041664039383L ^ l1), false, q.s(i2), null, c<"h">(10394, 6077845478682716440L ^ l1), l3, null
                                    );
                                    X = SettingFactory.r(
                                       q, b<"o">(24792, 4959690560128363042L ^ l1), false, q.s(i2), null, c<"h">(10394, 6077845478682716440L ^ l1), l3, null
                                    );
                                    Q = SettingFactory.r(
                                       q, b<"o">(4160, 7405328403196533424L ^ l1), false, q.s(i2), null, c<"h">(10394, 6077845478682716440L ^ l1), l3, null
                                    );
                                    L = new oy((short)i3, j3, (char)k3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = i5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "n}\u00d2\u0089\u00e0d\u00d5\u00b4.\r\u00d0wD\u008d{\u00e1";
                                 k = "n}\u00d2\u0089\u00e0d\u00d5\u00b4.\r\u00d0wD\u008d{\u00e1".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = jx++;
                           l4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j4 += c0) < k1) {
                     c0 = s1.charAt(j4);
                     continue label54;
                  }

                  s1 = "W\u0086\u0096*x\u009c9}\u000e\u0094Z>\u00a53v\u00eb \u0010,\u0018&\b\u00de\u00e8JfM\u00d3\u0089(\u00bf\u0099K\u0019\u0006\u00bf]\u008c`0\u00e3\u00c0\u0016\"\u00c1o\u0088\u00f9\u00a1";
                  k1 = "W\u0086\u0096*x\u009c9}\u000e\u0094Z>\u00a53v\u00eb \u0010,\u0018&\b\u00de\u00e8JfM\u00d3\u0089(\u00bf\u0099K\u0019\u0006\u00bf]\u008c`0\u00e3\u00c0\u0016\"\u00c1o\u0088\u00f9\u00a1"
                     .length();
                  c0 = 16;
                  j4 = -1;
            }

            s2 = s1.substring(++j4, j4 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9102;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r4", exception);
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
         throw new RuntimeException("su/catlean/r4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10488;
      if (o[ix] == null) {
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
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r4", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         o[ix] = k;
      }

      return o[ix];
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
         throw new RuntimeException("su/catlean/r4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
