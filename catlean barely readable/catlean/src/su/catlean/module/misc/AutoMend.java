package su.catlean.module.misc;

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
import kotlin.Unit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.e;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoMend extends Module {
   @NotNull
   public static final AutoMend i;
   static final KProperty[] P;
   @NotNull
   private static final IntSetting y;
   @NotNull
   private static final IntSetting j;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final IntSetting n;
   @NotNull
   private static final GroupSetting X;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final ii O;
   private static boolean H;
   private static final long a = xf.a(-2840914727298712208L, 7743515950796094586L, MethodHandles.lookup().lookupClass()).a(22123531032931L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] o;
   private static final Map p;

   private AutoMend(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 108086091756528L;
      super(b<"h">(17046, 6319443355691489280L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final int s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 118132722226377L;
      return ((Number)y.p(this, ix, P[0])).intValue();
   }

   private final int S(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 116123844867623L;
      return ((Number)j.p(this, jx, P[1])).intValue();
   }

   private final boolean t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 22743192273015L;
      return (Boolean)S.p(this, ix, P[2]);
   }

   private final int Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 68294837908640L;
      return ((Number)n.p(this, ix, P[3])).intValue();
   }

   private final Condition f(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 9015359640356L;
      return (nl)X.p(this, ix, P[4]);
   }

   private final boolean c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 39663272970531L;
      return (Boolean)q.p(this, ix, P[5]);
   }

   private final boolean k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 50492519746899L;
      return (Boolean)d.p(this, ix, P[c<"w">(21763, 4417355716391040291L ^ var1)]);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 112014120627302L;
      return (Boolean)G.p(this, ix, P[c<"w">(32665, 8373749954827648642L ^ var1)]);
   }

   private final boolean N(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 73228106470696L;
      return (Boolean)Y.p(this, jx, P[c<"w">(10816, 1954258087979422232L ^ ix)]);
   }

   @NotNull
   public final ii v() {
      return O;
   }

   public final boolean J() {
      return H;
   }

   public final void v(boolean var1) {
      H = var1;
   }

   @Override
   public void P(long var1) {
      H = false;
   }

   @Flow(
      priority = -10
   )
   private final void Z(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoMend.txt]
   }

   private final float f(short param1, int param2, char param3, ItemStack param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoMend.txt]
   }

   private static final Unit b(ga var0) {
      long ix = a ^ 138011429301953L;
      long jx = ix ^ 4624916958085L;
      long k = ix ^ 9512943827968L;
      p2.N.E(var0.S(), k, i.Q(jx));
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 51102436112747L;
      long i2 = l1 ^ 107638372187051L;
      long j2 = l1 ^ 86207665282164L;
      long k2 = l1 ^ 31219482863899L;
      long l2 = l1 ^ 80532508569772L;
      long i3 = l1 ^ 12563262934420L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[32];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoMend/1.txt>";
      int k1 = 3978 /* encrypted table #0, raw/blobs/AutoMend/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i4) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     e = new String[32];
                     p = new HashMap(13);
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
                     String s = "\u00b0\u00ca\"'\u001c]\tR,:=b\u00fd\u00c4\f\u0011|\u000f*\u00a3\u00a9\u00c7.\u009f\u00f9T K2/\u0086\u00fc\u0099Q\u001aG\u00e2/\u00b6\u008b\u00df\u00ad\u00d2W\u001f\u0003\u00a3Es&\u000f\u00df\u0013'>\u00aa[\u00a3\u00bax\u00b8\u00df\u00fdLxJ\u0099\u0081\u00e1h\u00e4L\u0018\u00d1M\u00dd\u00c9t\u00fc\u00d2(\u00bd\u0019G\u00e5\u00db\u00bd\u0089\u00b37Q\u00a3\u0085\u0086\u009c\u00e8\u00be\u00841a\u009c?\u00f9\u00ee\u00d7\u009a\u00e9\u000f\u00f0\u0093\u00ab\" \u00cbI\u00c0P\f\u00a3\u00a7";
                     int k = "\u00b0\u00ca\"'\u001c]\tR,:=b\u00fd\u00c4\f\u0011|\u000f*\u00a3\u00a9\u00c7.\u009f\u00f9T K2/\u0086\u00fc\u0099Q\u001aG\u00e2/\u00b6\u008b\u00df\u00ad\u00d2W\u001f\u0003\u00a3Es&\u000f\u00df\u0013'>\u00aa[\u00a3\u00bax\u00b8\u00df\u00fdLxJ\u0099\u0081\u00e1h\u00e4L\u0018\u00d1M\u00dd\u00c9t\u00fc\u00d2(\u00bd\u0019G\u00e5\u00db\u00bd\u0089\u00b37Q\u00a3\u0085\u0086\u009c\u00e8\u00be\u00841a\u009c?\u00f9\u00ee\u00d7\u009a\u00e9\u000f\u00f0\u0093\u00ab\" \u00cbI\u00c0P\f\u00a3\u00a7"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= k) {
                                    h = along;
                                    o = new Integer[17];
                                    KProperty[] akproperty = new KProperty[c<"w">(12995, 6457094535225774231L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(7930, 3842429395052612289L ^ l1), b<"h">(446, 7750921904177894786L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(4537, 2757743800832902554L ^ l1), b<"h">(11782, 2999306863245425205L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(5053, 6435244479789287324L ^ l1), b<"h">(13473, 913780451138920588L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(27345, 8238861866240687854L ^ l1), b<"h">(15797, 6868390845748570503L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(15473, 3421932427689355347L ^ l1), b<"h">(30261, 723157162455114253L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(11541, 4877934064335681841L ^ l1), b<"h">(11990, 2576817836011453155L ^ l1), 0
                                    );
                                    akproperty[c<"w">(25041, 9216240856809063302L ^ l1)] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(28666, 6360798603500403674L ^ l1), b<"h">(17732, 7814967081361478014L ^ l1), 0
                                    );
                                    akproperty[c<"w">(12195, 3581973571673263615L ^ l1)] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(24963, 7846772039626798515L ^ l1), b<"h">(341, 7900020683997926778L ^ l1), 0
                                    );
                                    akproperty[c<"w">(14272, 1966856895862117791L ^ l1)] = new PropertyReference1Impl(
                                       AutoMend.class, b<"h">(6184, 8965928938608512002L ^ l1), b<"h">(3269, 5785713419640854771L ^ l1), 0
                                    );
                                    P = akproperty;
                                    i = new AutoMend(k2);
                                    y = SettingFactory.i(
                                       i,
                                       j2,
                                       b<"h">(32549, 6753281971059829506L ^ l1),
                                       c<"w">(13226, 4062441282709393919L ^ l1),
                                       new IntRange(0, c<"w">(28240, 4748775474343103497L ^ l1)),
                                       null,
                                       null,
                                       c<"w">(25103, 7222234458362527812L ^ l1),
                                       null
                                    );
                                    j = SettingFactory.i(
                                       i,
                                       j2,
                                       b<"h">(30290, 2774355086431855225L ^ l1),
                                       c<"w">(515, 7075766517469421661L ^ l1),
                                       new IntRange(0, c<"w">(2339, 7852830038669372274L ^ l1)),
                                       null,
                                       null,
                                       c<"w">(20129, 4296427756843003123L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.r(i, b<"h">(27355, 7842494941685300966L ^ l1), true, null, null, c<"w">(30064, 5175497226808809251L ^ l1), l2, null);
                                    n = SettingFactory.i(
                                       i,
                                       j2,
                                       b<"h">(11856, 6551535715396057710L ^ l1),
                                       1,
                                       new IntRange(1, c<"w">(27825, 7733137742823378668L ^ l1)),
                                       null,
                                       null,
                                       c<"w">(20129, 4296427756843003123L ^ l1),
                                       null
                                    );
                                    X = SettingFactory.f(i, b<"h">(4139, 5392665472335823903L ^ l1), ConditionMode.BOOLS, null, 4, i3, null);
                                    q = SettingFactory.r(
                                       i, b<"h">(5063, 8580192810801416175L ^ l1), true, i.f(i2), null, c<"w">(10816, 1954232221909354523L ^ l1), l2, null
                                    );
                                    d = SettingFactory.r(
                                       i, b<"h">(18451, 5246346673818180661L ^ l1), false, i.f(i2), null, c<"w">(10816, 1954232221909354523L ^ l1), l2, null
                                    );
                                    G = SettingFactory.r(
                                       i, b<"h">(17950, 1276162518573617714L ^ l1), false, i.f(i2), null, c<"w">(10816, 1954232221909354523L ^ l1), l2, null
                                    );
                                    Y = SettingFactory.r(
                                       i, b<"h">(925, 6106654135784232888L ^ l1), false, i.f(i2), null, c<"w">(10816, 1954232221909354523L ^ l1), l2, null
                                    );
                                    O = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0093\u00c7\u00d4\u00a6O\u0019\u00b4\"_x\u00acm\u00dc\u0099\u00c7\u00d3";
                                 k = "\u0093\u00c7\u00d4\u00a6O\u0019\u00b4\"_x\u00acm\u00dc\u0099\u00c7\u00d3".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           k3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "=\u00c9t\u00f1\u007f\u0019\u00f3\u0012f\u00b2w<\u00b0\u00e3\u00bc\f\u00e9\u00a2\u0014\u000eCZ\u00e8\u00fb\u00b6\u0091\u0083\u00fc\u0014o\u00b8s \u00ae\u0015B\u00be\u009d\u00d6\u00f7\u00a1O\u00911\u00b9\u000b\u00d1\u0006[\u00f85*)[\u00f0\u001b\u00935{\u00f8\u00e3\u00b4\fd\u00d2";
                  k1 = "=\u00c9t\u00f1\u007f\u0019\u00f3\u0012f\u00b2w<\u00b0\u00e3\u00bc\f\u00e9\u00a2\u0014\u000eCZ\u00e8\u00fb\u00b6\u0091\u0083\u00fc\u0014o\u00b8s \u00ae\u0015B\u00be\u009d\u00d6\u00f7\u00a1O\u00911\u00b9\u000b\u00d1\u0006[\u00f85*)[\u00f0\u001b\u00935{\u00f8\u00e3\u00b4\fd\u00d2"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19190;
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
            throw new RuntimeException("su/catlean/ap", exception);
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
         throw new RuntimeException("su/catlean/ap" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15508;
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/ap", exception);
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
         throw new RuntimeException("su/catlean/ap" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
