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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.StopUsingItemEvent;
import su.catlean.event.events.player.UsingItemEvent;
import su.catlean.module.Module;

public final class AutoEat extends Module {
   @NotNull
   public static final AutoEat I;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final BoolSetting F;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting S;
   private static boolean N;
   private static int Y;
   private static final long a = xf.a(-7170571403492252228L, 8495849057390418998L, MethodHandles.lookup().lookupClass()).a(12390104653793L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map p;

   private AutoEat(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 51695716831680L;
      super(b<"v">(30560, 2295693118647075726L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final int R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 48239230324012L;
      return ((Number)d.p(this, ix, o[0])).intValue();
   }

   private final boolean k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 116045077950934L;
      return (Boolean)F.p(this, ix, o[1]);
   }

   private final boolean O(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 67674102444696L;
      return (Boolean)s.p(this, jx, o[2]);
   }

   private final boolean n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 28562135605887L;
      return (Boolean)c.p(this, ix, o[3]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 67791758803188L;
      return (Boolean)H.p(this, ix, o[4]);
   }

   private final boolean t(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 105560226646279L;
      return (Boolean)j.p(this, jx, o[5]);
   }

   private final boolean v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 45522850928644L;
      return (Boolean)S.p(this, ix, o[c<"j">(6409, 1980290612655838819L ^ var1)]);
   }

   @Flow(
      priority = -10
   )
   private final void F(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoEat.txt]
   }

   private final void N(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoEat.txt]
   }

   private final boolean s(int param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoEat.txt]
   }

   private final boolean q(InteractionHand param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoEat.txt]
   }

   @Flow
   private final void o(UsingItemEvent var1) {
      long ix = a ^ 63714068849476L;

      try {
         if (N) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -536137598028747386L, ix);
      }
   }

   @Flow
   private final void d(StopUsingItemEvent var1) {
      long ix = a ^ 135419957227459L;

      try {
         if (N) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3749250445915267329L, ix);
      }
   }

   static {
      long l1 = a ^ 41477693956631L;
      long i2 = l1 ^ 99979093364823L;
      long j2 = l1 ^ 55407922838066L;
      long k2 = l1 ^ 58536366839530L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[24];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoEat/1.txt>";
      int k1 = 2540 /* encrypted table #0, raw/blobs/AutoEat/0.txt */;
      char c0 = '(';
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
                     e = astring;
                     g = new String[24];
                     p = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int jx = 0;
                     String sx = "\u001c\u00e7_\u0098\u00f4\u00a66\u00a0Op\u0081\r\u00bbe\u00bd\u00dd=`\u00ed\u00c8@\u0090\u00de)4V,,\b\u00deK\u00ccLD\u00b6*\u00ba\u00b4S\u00a4k\u0003\u00a2B2t\u00eb\u00f5\u00b5\u00aa7\u009dh\u00daa\u0099";
                     int k = "\u001c\u00e7_\u0098\u00f4\u00a66\u00a0Op\u0081\r\u00bbe\u00bd\u00dd=`\u00ed\u00c8@\u0090\u00de)4V,,\b\u00deK\u00ccLD\u00b6*\u00ba\u00b4S\u00a4k\u0003\u00a2B2t\u00eb\u00f5\u00b5\u00aa7\u009dh\u00daa\u0099"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(k3, b0).getBytes("ISO-8859-1");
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
                                    i = along;
                                    n = new Integer[9];
                                    KProperty[] akproperty = new KProperty[c<"j">(20940, 9184243172845629380L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(19280, 3249161697152300396L ^ l1), b<"v">(29819, 2409251063530539585L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(19215, 7396121697490629937L ^ l1), b<"v">(30015, 2551947133830187786L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(21173, 4663837441839688851L ^ l1), b<"v">(7687, 7773026139506516006L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(4076, 3106045596346462673L ^ l1), b<"v">(9958, 2273406966411827413L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(7707, 3066855324279578687L ^ l1), b<"v">(21414, 3076102887293840793L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(17465, 7958451746458008091L ^ l1), b<"v">(21483, 8500462161617743314L ^ l1), 0
                                    );
                                    akproperty[c<"j">(7706, 1436534236945571859L ^ l1)] = new PropertyReference1Impl(
                                       AutoEat.class, b<"v">(16318, 237676849949507983L ^ l1), b<"v">(8464, 5042569967921667879L ^ l1), 0
                                    );
                                    o = akproperty;
                                    I = new AutoEat(i2);
                                    d = SettingFactory.i(
                                       I,
                                       j2,
                                       b<"v">(7185, 7146630375385768481L ^ l1),
                                       c<"j">(25049, 6211599493401845717L ^ l1),
                                       new IntRange(0, c<"j">(14693, 1335836360157022059L ^ l1)),
                                       null,
                                       null,
                                       c<"j">(13681, 5502309453311953788L ^ l1),
                                       null
                                    );
                                    F = SettingFactory.r(I, b<"v">(23289, 3439320492556182748L ^ l1), true, null, null, c<"j">(15044, 3186108022970008782L ^ l1), k2, null);
                                    s = SettingFactory.r(I, b<"v">(16129, 3124815754619355426L ^ l1), true, null, null, c<"j">(1581, 7979229965609236514L ^ l1), k2, null);
                                    c = SettingFactory.r(I, b<"v">(23685, 176613271016366782L ^ l1), false, null, null, c<"j">(1581, 7979229965609236514L ^ l1), k2, null);
                                    H = SettingFactory.r(I, b<"v">(29898, 6823257533939731178L ^ l1), false, null, null, c<"j">(1581, 7979229965609236514L ^ l1), k2, null);
                                    j = SettingFactory.r(I, b<"v">(23042, 3514145192881906746L ^ l1), false, null, null, c<"j">(1581, 7979229965609236514L ^ l1), k2, null);
                                    S = SettingFactory.r(I, b<"v">(8943, 523252027401903321L ^ l1), false, null, null, c<"j">(1581, 7979229965609236514L ^ l1), k2, null);
                                    Y = -1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "x/\u00b7\u00caM\u009f(\f\u00can\u00f9\u0086\u00ff\u0011\u00c0\u00b4";
                                 k = "x/\u00b7\u00caM\u009f(\f\u00can\u00f9\u0086\u00ff\u0011\u00c0\u00b4".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u0006+\u00d0&\u008dT\u0004\u00df+\u008b\u00a9\u00ae\u00ed\u0093\u00e7\u00e8R\u008a][\t\u00bb\u009f\"\u0018\u0015\\\u0082/\u001e\u00bb\u0015r?\u00a63\u009bI\u00fb\u0010\u0081\u00b08\u00f77\u00a0M\u00ba\u0000";
                  k1 = "\u0006+\u00d0&\u008dT\u0004\u00df+\u008b\u00a9\u00ae\u00ed\u0093\u00e7\u00e8R\u008a][\t\u00bb\u009f\"\u0018\u0015\\\u0082/\u001e\u00bb\u0015r?\u00a63\u009bI\u00fb\u0010\u0081\u00b08\u00f77\u00a0M\u00ba\u0000"
                     .length();
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18110;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/a5", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/a5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1666;
      if (n[ix] == null) {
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
            throw new RuntimeException("su/catlean/a5", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/a5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
