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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.module.Module;

public final class Step extends Module {
   @NotNull
   public static final Step Y;
   static final KProperty[] e;
   @NotNull
   private static final EnumSetting O;
   @NotNull
   private static final FloatSetting S;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final BoolSetting o;
   private static final long a = xf.a(-915881486215170286L, -6834325716293283121L, MethodHandles.lookup().lookupClass()).a(88023435403169L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private Step(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 100646155073313L;
      super(b<"o">(26918, 6910658374288757010L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final h I(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long jx = ix ^ 140012801048568L;
      return (h)O.p(this, jx, e[0]);
   }

   private final void N(long var1, byte var3, h var4) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 11263097496455L;
      O.E(this, jx, e[0], var4);
   }

   private final float R(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 41111956231541L;
      return ((Number)S.p(this, jx, e[1])).floatValue();
   }

   private final void J(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 79027882982997L;
      S.E(this, ix, e[1], var3);
   }

   private final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 95865138627380L;
      return (Boolean)J.p(this, ix, e[2]);
   }

   private final void e(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 119378960853925L;
      J.E(this, ix, e[2], var1);
   }

   private final boolean N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 32739598229993L;
      return (Boolean)o.p(this, ix, e[3]);
   }

   private final void V(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 45951417276606L;
      o.E(this, ix, e[3], var3);
   }

   @Override
   public void P(long var1) {
      long ix = var1 ^ 120184228051181L;
      this.z(0.6F, ix);
   }

   @Flow
   public final void B(@NotNull PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Step.txt]
   }

   @Flow
   private final void I(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Step.txt]
   }

   private final double[] q(long var1, double var3) {
      var1 = a ^ var1;
      int[] aint = xm.a<"m">(9166969881720350260L, var1);

      int ix;
      label58: {
         label59: {
            label67: {
               label36: {
                  try {
                     ix = (int)(var3 * c<"u">(10458, 2844764116648347438L ^ var1));
                     if (aint == null) {
                        break label58;
                     }

                     switch (ix) {
                        case 7500:
                        case 10000:
                           break;
                        case 8125:
                        case 8750:
                           return new double[]{0.39, 0.7};
                        case 15000:
                           break label59;
                        case 20000:
                           break label67;
                        case 25000:
                           break label36;
                        default:
                           return null;
                     }
                  } catch (NumberFormatException numberformatexception) {
                     throw xm.a<"m">(numberformatexception, 9084604933879468440L, var1);
                  }

                  ix = 2;
                  break label58;
               }

               double[] adouble = new double[c<"u">(24444, 7936142764816969867L ^ var1)];
               adouble[0] = 0.425;
               adouble[1] = 0.821;
               adouble[2] = 0.699;
               adouble[3] = 0.599;
               adouble[4] = 1.022;
               adouble[5] = 1.372;
               adouble[c<"u">(31616, 3970122259106174069L ^ var1)] = 1.652;
               adouble[c<"u">(24551, 4330747055792336918L ^ var1)] = 1.869;
               adouble[c<"u">(22939, 8904877597201512040L ^ var1)] = 2.019;
               adouble[c<"u">(3029, 5318248691293053991L ^ var1)] = 1.907;
               return adouble;
            }

            double[] adouble1 = new double[c<"u">(10104, 4801600066049230984L ^ var1)];
            adouble1[0] = 0.42;
            adouble1[1] = 0.78;
            adouble1[2] = 0.63;
            adouble1[3] = 0.51;
            adouble1[4] = 0.9;
            adouble1[5] = 1.21;
            adouble1[c<"u">(31616, 3970122259106174069L ^ var1)] = 1.45;
            adouble1[c<"u">(1753, 6826861872021989679L ^ var1)] = 1.43;
            return adouble1;
         }

         double[] adouble2 = new double[c<"u">(31660, 8028172604675888212L ^ var1)];
         adouble2[0] = 0.42;
         adouble2[1] = 0.75;
         adouble2[2] = 1.0;
         adouble2[3] = 1.16;
         adouble2[4] = 1.23;
         adouble2[5] = 1.2;
         return adouble2;
      }

      double[] adouble3 = new double[ix];
      adouble3[0] = 0.42;
      adouble3[1] = 0.753;
      return adouble3;
   }

   private final void z(float var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 22162461399324L;
      AttributeInstance attributeinstance = lz.l(ix).getAttribute(Attributes.STEP_HEIGHT);
      Intrinsics.checkNotNull(attributeinstance);
      attributeinstance.setBaseValue(var1);
   }

   private static final boolean v() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Step.txt]
   }

   private static final boolean n() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Step.txt]
   }

   static {
      long l1 = a ^ 131746498478112L;
      long i2 = l1 ^ 9369486481115L;
      long j2 = l1 ^ 137687181631687L;
      long k2 = l1 ^ 136510337804990L;
      long l2 = l1 ^ 136374620787841L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Step/1.txt>";
      int k1 = 1201 /* encrypted table #0, raw/blobs/Step/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     d = new String[13];
                     j = new HashMap(13);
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
                     String s = "\u00de]\u00e3\u00a3v\u00ee\u00f8\u0098\u0098J\u00d5\u0012\u00a6AB2\u00ca\u00fb\u00de\u00ac\u0092\u00ad\u0003\u0002\u00d0;M\u00e9\r\u0080Zf8\u00e49~\u007fJ\u009f\u00dd\u0010p\u0096v\u00e9e\u00c5\u00a5|\u009dj\u00e5lX\u0091I\u00f0\u00b7\u009a\u00b4\t\u00b7\u0098\u00a6\u00fb\u0004X5\u00a7\u00bf\u00cdo";
                     int k = "\u00de]\u00e3\u00a3v\u00ee\u00f8\u0098\u0098J\u00d5\u0012\u00a6AB2\u00ca\u00fb\u00de\u00ac\u0092\u00ad\u0003\u0002\u00d0;M\u00e9\r\u0080Zf8\u00e49~\u007fJ\u009f\u00dd\u0010p\u0096v\u00e9e\u00c5\u00a5|\u009dj\u00e5lX\u0091I\u00f0\u00b7\u009a\u00b4\t\u00b7\u0098\u00a6\u00fb\u0004X5\u00a7\u00bf\u00cdo"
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
                                    h = along;
                                    i = new Integer[11];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          Step.class, b<"o">(23473, 6659542189112488946L ^ l1), b<"o">(10237, 4763464112273035195L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Step.class, b<"o">(5150, 4781063899196472404L ^ l1), b<"o">(19347, 6951847779291718616L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Step.class, b<"o">(21692, 4425739774212504824L ^ l1), b<"o">(24508, 4898872660986198009L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Step.class, b<"o">(5555, 534918681465372154L ^ l1), b<"o">(31256, 2708265401984635480L ^ l1), 0
                                       )
                                    };
                                    e = akproperty;
                                    Y = new Step(l2);
                                    O = SettingFactory.P(
                                       Y,
                                       b<"o">(27214, 8985838809047417356L ^ l1),
                                       su.catlean.model.enums.h.NCP,
                                       i2,
                                       null,
                                       null,
                                       c<"u">(9383, 8371566863052779592L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.H(
                                       Y,
                                       b<"o">(30776, 6887161870242664575L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(1.0F, 2.5F),
                                       null,
                                       Step::v,
                                       c<"u">(22939, 8904743653445291389L ^ l1),
                                       null,
                                       j2
                                    );
                                    J = SettingFactory.r(Y, b<"o">(19420, 8906756486975382417L ^ l1), true, null, Step::n, 4, k2, null);
                                    o = SettingFactory.r(Y, b<"o">(14925, 5965916347403440652L ^ l1), false, null, null, c<"u">(32351, 8698877662980696753L ^ l1), k2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0081[\u00a6\u00f8L+\u00dc\u00abL[E\u00fc\u0003\u00e2Z\u0084";
                                 k = "\u0081[\u00a6\u00f8L+\u00dc\u00abL[E\u00fc\u0003\u00e2Z\u0084".length();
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
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "A\u0007\u00ec\rmz+\u0002\u00b7\u00de)\u0003\u0085\u00ed\u00f5\u0007\u0010o!$\u001e\u00f9\u00dd\u00ef$n?4\u0010D<\u00fd\u007f";
                  k1 = "A\u0007\u00ec\rmz+\u0002\u00b7\u00de)\u0003\u0085\u00ed\u00f5\u0007\u0010o!$\u001e\u00f9\u00dd\u00ef$n?4\u0010D<\u00fd\u007f".length();
                  c0 = 16;
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11420;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bc", exception);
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
         throw new RuntimeException("su/catlean/bc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4154;
      if (i[ix] == null) {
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
            throw new RuntimeException("su/catlean/bc", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/bc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
