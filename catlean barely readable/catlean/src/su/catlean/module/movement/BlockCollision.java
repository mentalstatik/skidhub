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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.CollisionEvent;
import su.catlean.module.Module;

public final class BlockCollision extends Module {
   @NotNull
   public static final BlockCollision J;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting L;
   private static final long d = xf.a(1213772653401886993L, -7791299139097931206L, MethodHandles.lookup().lookupClass()).a(42168466573009L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] o;
   private static final Integer[] q;
   private static final Map r;

   private BlockCollision(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 57109062524857L;
      super(b<"t">(13380, 2756465886054159672L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   private final boolean Y(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 331052425404L;
      return (Boolean)e.p(this, ix, p[0]);
   }

   private final boolean i(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 10825524573661L;
      return (Boolean)a.p(this, ix, p[1]);
   }

   private final boolean S(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 38655792381703L;
      return (Boolean)D.p(this, ix, p[2]);
   }

   private final boolean x(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 48748470647964L;
      return (Boolean)T.p(this, ix, p[3]);
   }

   private final boolean O(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 84037674888674L;
      return (Boolean)n.p(this, jx, p[4]);
   }

   private final boolean T(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 125657323350719L;
      return (Boolean)j.p(this, ix, p[5]);
   }

   private final boolean H(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 77829509005827L;
      return (Boolean)c.p(this, ix, p[c<"q">(24265, 8931568967693752984L ^ var1)]);
   }

   private final boolean L(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 138300911896835L;
      return (Boolean)H.p(this, ix, p[c<"q">(7380, 6535999238175822726L ^ var1)]);
   }

   private final boolean M(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 89151309791955L;
      return (Boolean)S.p(this, jx, p[c<"q">(15036, 6886186964914388528L ^ ix)]);
   }

   private final boolean N(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 22005444268037L;
      return (Boolean)L.p(this, jx, p[c<"q">(28091, 3386240005813468134L ^ ix)]);
   }

   @Flow
   private final void U(CollisionEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockCollision.txt]
   }

   static {
      long l1 = d ^ 52213937617874L;
      long i2 = l1 ^ 84518814779371L;
      long j2 = l1 ^ 30541428228990L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/BlockCollision/1.txt>";
      int k1 = 3471 /* encrypted table #0, raw/blobs/BlockCollision/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     g = astring;
                     h = new String[32];
                     r = new HashMap(13);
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
                     String s = "\u00a9A(\u00bc\u0081\u00d33\u0087\u00a0\u0085;\u00a2\u00b63R+\u00a0\u001cqG7\u001d\u0018\u0006\u0082\u00c1\u0006\r}\u00f5\u00b82\u0016\u00bb\u00e0\u00ad\u00ec\u00ad\u00b1\u00ab,\u00e4\u00d9\u00ebYC\u00ba\u00dd\u00ee\u00af\u0004\u00d5\u00d3J\u00a6\u00ad)\t\u0007a\u00f3{\u00fc\u00f9\u00f5\u0082\u00e0}k\u008e\u00cc\b";
                     int k = "\u00a9A(\u00bc\u0081\u00d33\u0087\u00a0\u0085;\u00a2\u00b63R+\u00a0\u001cqG7\u001d\u0018\u0006\u0082\u00c1\u0006\r}\u00f5\u00b82\u0016\u00bb\u00e0\u00ad\u00ec\u00ad\u00b1\u00ab,\u00e4\u00d9\u00ebYC\u00ba\u00dd\u00ee\u00af\u0004\u00d5\u00d3J\u00a6\u00ad)\t\u0007a\u00f3{\u00fc\u00f9\u00f5\u0082\u00e0}k\u008e\u00cc\b"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = jx++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           long i3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= k) {
                                    o = along;
                                    q = new Integer[11];
                                    KProperty[] akproperty = new KProperty[c<"q">(21492, 4823838879699626324L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(19818, 9096206485006728502L ^ l1), b<"t">(11159, 1095365921916541913L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(3940, 4756442579305004838L ^ l1), b<"t">(22938, 3566623794786707909L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(2188, 1157871016768731340L ^ l1), b<"t">(26536, 3354355683810547689L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(4474, 7031539691244085555L ^ l1), b<"t">(7334, 393932760355269865L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(29882, 6580301715500893418L ^ l1), b<"t">(8619, 6410447260301840882L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(30536, 2869622189685376781L ^ l1), b<"t">(5126, 8263648303939839061L ^ l1), 0
                                    );
                                    akproperty[c<"q">(30719, 1444647449265851736L ^ l1)] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(22951, 8668346741158652412L ^ l1), b<"t">(31160, 1642265161565112831L ^ l1), 0
                                    );
                                    akproperty[c<"q">(26126, 1100788731162844324L ^ l1)] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(10747, 7353879258234378657L ^ l1), b<"t">(6559, 2384188255905311196L ^ l1), 0
                                    );
                                    akproperty[c<"q">(18543, 399243735037965003L ^ l1)] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(3894, 8471522825750413153L ^ l1), b<"t">(14574, 3594728606374447280L ^ l1), 0
                                    );
                                    akproperty[c<"q">(24707, 6702293715617274401L ^ l1)] = new PropertyReference1Impl(
                                       BlockCollision.class, b<"t">(8809, 1228029786924634659L ^ l1), b<"t">(23122, 2077698158937942558L ^ l1), 0
                                    );
                                    p = akproperty;
                                    J = new BlockCollision(i2);
                                    e = SettingFactory.r(J, b<"t">(22546, 721767913105074260L ^ l1), false, null, null, c<"q">(25330, 9153289460777900113L ^ l1), j2, null);
                                    a = SettingFactory.r(J, b<"t">(5458, 6909151189502584089L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    D = SettingFactory.r(J, b<"t">(13787, 4566173269165589903L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    T = SettingFactory.r(J, b<"t">(23502, 2627963895600393091L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    n = SettingFactory.r(J, b<"t">(14160, 4264662706784061186L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    j = SettingFactory.r(J, b<"t">(12627, 1282867142890111246L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    c = SettingFactory.r(J, b<"t">(15574, 1656762083018624135L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    H = SettingFactory.r(J, b<"t">(21366, 5569258231312753470L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    S = SettingFactory.r(J, b<"t">(24681, 7398039108678324269L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    L = SettingFactory.r(J, b<"t">(1120, 5238674133351658550L ^ l1), false, null, null, c<"q">(21402, 5823547470868834623L ^ l1), j2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00bb\u00d4\u0085\u0097\u009e4`9\u00a7J\u00bc0\\\u00f17\u0002";
                                 k = "\u00bb\u00d4\u0085\u0097\u009e4`9\u00a7J\u00bc0\\\u00f17\u0002".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = jx++;
                           l2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "\u00b0Kc4\u00ac*X<\u00cbw0_\u00d0\u00a0\u009fm;\u00a4\u00a4V\u00b3B\u009d\u00cc\u0010\u00de\u00dce\u00dc\u0094\u00f0V\u008f\u00cfp$wYR\u000b\u001e";
                  k1 = "\u00b0Kc4\u00ac*X<\u00cbw0_\u00d0\u00a0\u009fm;\u00a4\u00a4V\u00b3B\u009d\u00cc\u0010\u00de\u00dce\u00dc\u0094\u00f0V\u008f\u00cfp$wYR\u000b\u001e"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7513;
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
            throw new RuntimeException("su/catlean/b4", exception);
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
         throw new RuntimeException("su/catlean/b4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22463;
      if (q[ix] == null) {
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
         long jx = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])r.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b4", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         q[ix] = k;
      }

      return q[ix];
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
         throw new RuntimeException("su/catlean/b4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
