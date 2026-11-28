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
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class CritJump extends Module {
   @NotNull
   public static final CritJump X;
   @NotNull
   private static final FloatSetting a;
   @NotNull
   private static final IntSetting e;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting d;
   private static int S;
   private static final long c = xf.a(-2545034874549551010L, -7417472246078588768L, MethodHandles.lookup().lookupClass()).a(89553725025075L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] o;
   private static final Map p;

   private CritJump(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 91092827858063L;
      super(b<"k">(12400, 7599119267297584357L ^ var1), SubCategories.r(), null, ix, 4, null);
   }

   private final float k(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 97041629114827L;
      return ((Number)a.p(this, ix, w[0])).floatValue();
   }

   private final int U(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 36056393087555L;
      return ((Number)e.p(this, ix, w[1])).intValue();
   }

   private final boolean T(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 10872079148118L;
      return (Boolean)O.p(this, ix, w[2]);
   }

   private final boolean f(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 105418938663167L;
      return (Boolean)P.p(this, ix, w[3]);
   }

   private final boolean C(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 21158681413306L;
      return (Boolean)n.p(this, jx, w[4]);
   }

   private final boolean X(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 31308841177243L;
      return (Boolean)d.p(this, ix, w[5]);
   }

   @Flow
   private final void s(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CritJump.txt]
   }

   static {
      long l1 = c ^ 58956481306660L;
      long i2 = l1 ^ 67482254460940L;
      long j2 = l1 ^ 64975484153517L;
      long k2 = l1 ^ 66253870989941L;
      long l2 = l1 ^ 60563304310571L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[19];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/CritJump/1.txt>";
      int k1 = 2311 /* encrypted table #0, raw/blobs/CritJump/0.txt */;
      char c0 = '(';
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
                     g = astring;
                     h = new String[19];
                     p = new HashMap(13);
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
                     String s = "\u0010\u00fa\u00c7\u0003\u0089\u0014\u001bQ\u00b5(l\u00bb\u00dfa\u00bd\u00d1\u001e\u00e6\u00a3\"7\u00d10\u0082\u000b\u0011\u00cdkWl\u0007\u00a2\u00c7\u00f4g\u00c0\u00d2\u00dcy\u00d6";
                     int k = "\u0010\u00fa\u00c7\u0003\u0089\u0014\u001bQ\u00b5(l\u00bb\u00dfa\u00bd\u00d1\u001e\u00e6\u00a3\"7\u00d10\u0082\u000b\u0011\u00cdkWl\u0007\u00a2\u00c7\u00f4g\u00c0\u00d2\u00dcy\u00d6"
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
                                    j = along;
                                    o = new Integer[7];
                                    KProperty[] akproperty = new KProperty[c<"s">(874, 736525364438908454L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       CritJump.class, b<"k">(4607, 7007305260131413629L ^ l1), b<"k">(16597, 4653533212285845332L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       CritJump.class, b<"k">(8136, 6678778813543243853L ^ l1), b<"k">(25386, 992155768471329965L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       CritJump.class, b<"k">(29428, 5428257970327063930L ^ l1), b<"k">(26684, 3189832687641040804L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       CritJump.class, b<"k">(30100, 4183715145234680348L ^ l1), b<"k">(26485, 4547916311093582063L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       CritJump.class, b<"k">(14562, 278388445884401519L ^ l1), b<"k">(18731, 10587001451361968L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       CritJump.class, b<"k">(4266, 2412792121314799406L ^ l1), b<"k">(19102, 7971140749985166615L ^ l1), 0
                                    );
                                    w = akproperty;
                                    X = new CritJump(l2);
                                    a = SettingFactory.H(
                                       X,
                                       b<"k">(23680, 5107106574804951814L ^ l1),
                                       3.0F,
                                       RangesKt.rangeTo(1.0F, 7.0F),
                                       null,
                                       null,
                                       c<"s">(16484, 8386114538208558378L ^ l1),
                                       null,
                                       i2
                                    );
                                    e = SettingFactory.i(
                                       X,
                                       j2,
                                       b<"k">(5647, 3376119144992860556L ^ l1),
                                       1,
                                       new IntRange(0, c<"s">(7328, 5673100486387409385L ^ l1)),
                                       null,
                                       null,
                                       c<"s">(5325, 6649655280705120642L ^ l1),
                                       null
                                    );
                                    O = SettingFactory.r(X, b<"k">(8182, 4182545945909190780L ^ l1), false, null, null, c<"s">(20818, 8140511854088809497L ^ l1), k2, null);
                                    P = SettingFactory.r(X, b<"k">(20879, 9035994707310128644L ^ l1), false, null, null, c<"s">(10084, 684808082488007209L ^ l1), k2, null);
                                    n = SettingFactory.r(X, b<"k">(6828, 273449113210545443L ^ l1), false, null, null, c<"s">(10084, 684808082488007209L ^ l1), k2, null);
                                    d = SettingFactory.r(X, b<"k">(15997, 5780572331275469309L ^ l1), false, null, null, c<"s">(10084, 684808082488007209L ^ l1), k2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0090\u00b4U\u00cd\u00020\u00d5\u009f\u0087W\u0084\u0084?0\u00a4\u00aa";
                                 k = "\u0090\u00b4U\u00cd\u00020\u00d5\u009f\u0087W\u0084\u0084?0\u00a4\u00aa".length();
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

                  s1 = "\u00c97Z0\u008cc\u00de\u0015\u00e6\u00bb\u0090\u00cd\u00b3\u00f5\u00d7\u0011\u001b\"\u00de<\u008c5,]\u00eb\u00aa7S\u00b7\u00a3\u00ac\u0097\u00b5\u00c6kf\u00f1`\u009d\u009d8^\u00b5?\u00e9\u00d9\u00e4M\u00fe\u00f1\u0019\u00e0\u00bcr\u00dc\u000b\u0017w\u0093g\u00b1\u00a4|\u00b7I\u00ff\u00e11'J\u00f9\u00b3\t_\u0093\u0016\u00b2\u00cbh\u00e9\u0086\u00d4$\u00d6&\u00be\u0089\\\u009e\u00a7];\u0018\u00e70/H";
                  k1 = "\u00c97Z0\u008cc\u00de\u0015\u00e6\u00bb\u0090\u00cd\u00b3\u00f5\u00d7\u0011\u001b\"\u00de<\u008c5,]\u00eb\u00aa7S\u00b7\u00a3\u00ac\u0097\u00b5\u00c6kf\u00f1`\u009d\u009d8^\u00b5?\u00e9\u00d9\u00e4M\u00fe\u00f1\u0019\u00e0\u00bcr\u00dc\u000b\u0017w\u0093g\u00b1\u00a4|\u00b7I\u00ff\u00e11'J\u00f9\u00b3\t_\u0093\u0016\u00b2\u00cbh\u00e9\u0086\u00d4$\u00d6&\u00be\u0089\\\u009e\u00a7];\u0018\u00e70/H"
                     .length();
                  c0 = '(';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5020;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jk", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/jk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20825;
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
         long jx = j[ix];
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
            throw new RuntimeException("su/catlean/jk", exception);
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
         throw new RuntimeException("su/catlean/jk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
