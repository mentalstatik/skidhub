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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.world.EntitySpawn;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.render.q;
import su.catlean.setting.Keybind;

public final class AutoCrystal extends Module {
   @NotNull
   public static final AutoCrystal y;
   static final KProperty[] s;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final KeybindSetting B;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static Vec3 W;
   @NotNull
   private static ii r;
   private static final long a = xf.a(-6216652252266769937L, 6112398951728290469L, MethodHandles.lookup().lookupClass()).a(88157660789629L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AutoCrystal(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 94774799555929L;
      super(b<"z">(10055, 8915789275663803654L ^ var1), SubCategories.r(), null, ix, 4, null);
   }

   private final int Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 80052659960892L;
      return ((Number)t.p(this, ix, s[0])).intValue();
   }

   private final Keybind s(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 6561770732847L;
      return (dd)B.p(this, jx, s[1]);
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 106951075190851L;
      return (Boolean)P.p(this, ix, s[2]);
   }

   private final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 15865407145331L;
      return (Boolean)e.p(this, ix, s[3]);
   }

   private final boolean q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 87947530722947L;
      return (Boolean)o.p(this, ix, s[4]);
   }

   @Flow
   private final void h(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoCrystal.txt]
   }

   @Flow
   private final void R(EntitySpawn param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoCrystal.txt]
   }

   private static final void D(int var0) {
      long ix = a ^ 10415688072456L;
      long jx = ix ^ 37814425161562L;
      p2.N.T(var0, jx);
   }

   private static final void O(int param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoCrystal.txt]
   }

   private static final void T(int var0, int var1) {
      long ix = a ^ 5252639665904L;
      long jx = ix ^ 52620693249186L;
      long k = ix ^ 23143069958512L;
      long l = ix ^ 12803143795496L;
      p2.N.T(var0, jx);
      mt.U(mt.h, y.Q(l), (byte)0, false, AutoCrystal::O, 2, k, null);
   }

   private static final void z(int var0) {
      long ix = a ^ 8364329254067L;
      long jx = ix ^ 48954924175073L;
      p2.N.T(var0, jx);
   }

   private static final void Q(int param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoCrystal.txt]
   }

   static {
      long l1 = a ^ 97252038291654L;
      long i2 = l1 ^ 103431784680991L;
      long l4 = l1 ^ 19606610167568L;
      int j2 = (int)((l1 ^ 19606610167568L) >>> 32);
      int k2 = (int)((l1 ^ 19606610167568L) << 32 >>> 48);
      int l2 = (int)(l4 << 48 >>> 48);
      long i3 = l1 ^ 127911472226412L;
      long j3 = l1 ^ 35684489024279L;
      long k3 = l1 ^ 43077844484047L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[28];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoCrystal/1.txt>";
      int k1 = 6390 /* encrypted table #0, raw/blobs/AutoCrystal/0.txt */;
      char c0 = 'x';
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
                     d = new String[28];
                     j = new HashMap(13);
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
                     String sx = "\u00c6\t\u009e\u00f0\u00d8m#\u001e\nF\u00ad\u00ccB~p\u007f?.=cH\u00c9\u00e7x\u001ej\u00c2U|\u00b4\u00ae\u001e\u00c7\u0018+\u00e9\u00b8-\u00f9\u008d";
                     int k = "\u00c6\t\u009e\u00f0\u00d8m#\u001e\nF\u00ad\u00ccB~p\u007f?.=cH\u00c9\u00e7x\u001ej\u00c2U|\u00b4\u00ae\u001e\u00c7\u0018+\u00e9\u00b8-\u00f9\u008d"
                        .length();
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
                                    h = along;
                                    i = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          AutoCrystal.class, b<"z">(4588, 6067440475680292048L ^ l1), b<"z">(13934, 4296861523455122252L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoCrystal.class, b<"z">(8801, 8365346755384479557L ^ l1), b<"z">(18641, 4908873497264186860L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(AutoCrystal.class, b<"z">(88, 2768722424124943713L ^ l1), b<"z">(20639, 7132115049511091623L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          AutoCrystal.class, b<"z">(18770, 1935403213671359593L ^ l1), b<"z">(28395, 2978079035446805441L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(AutoCrystal.class, b<"z">(7258, 4738829709981757821L ^ l1), b<"z">(2017, 1947040590971513543L ^ l1), 0)
                                    };
                                    s = akproperty;
                                    y = new AutoCrystal(i2);
                                    t = SettingFactory.i(
                                       y,
                                       j3,
                                       b<"z">(5992, 9047612454418004544L ^ l1),
                                       0,
                                       new IntRange(0, c<"c">(31032, 5503029349538896980L ^ l1)),
                                       null,
                                       null,
                                       c<"c">(2469, 817314900457385164L ^ l1),
                                       null
                                    );
                                    B = SettingFactory.B(
                                       j2,
                                       y,
                                       b<"z">(3889, 7073714589481247235L ^ l1),
                                       new Keybind(0, i3, false, false, c<"c">(31980, 878348158205696391L ^ l1), null),
                                       (char)k2,
                                       null,
                                       null,
                                       c<"c">(2458, 5418275260839521527L ^ l1),
                                       (short)l2,
                                       null
                                    );
                                    P = SettingFactory.r(y, b<"z">(20352, 3763277469547225781L ^ l1), false, null, null, c<"c">(10380, 7594013487562477026L ^ l1), k3, null);
                                    e = SettingFactory.r(y, b<"z">(2046, 1171614024161340126L ^ l1), false, null, null, c<"c">(10380, 7594013487562477026L ^ l1), k3, null);
                                    o = SettingFactory.r(y, b<"z">(23442, 815908588948321954L ^ l1), false, null, null, c<"c">(10380, 7594013487562477026L ^ l1), k3, null);
                                    Vec3 vec3 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, b<"z">(27326, 7597502633588869005L ^ l1));
                                    W = vec3;
                                    r = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00ba\"x\u00a2\u00ca\u00c4\u00a5\u00ea\u009d\u00fc\u00a5\u0019\u0091w\u00c5/";
                                 k = "\u00ba\"x\u00a2\u00ca\u00c4\u00a5\u00ea\u009d\u00fc\u00a5\u0019\u0091w\u00c5/".length();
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

                  s1 = "\u00e6\u00e5E\u0011m\u008c\u0098\u00be\u00bf\u00f9\u00e9\u00ad]\u00e6\u00ff\u00c3\u0096\u0000.bi\u0018\u009f\fb&&)R\u0085\u0015\u00dc(\u00d3\u001e\u00cb\u0097n\u0002\u0088sP\u0010\u00b5\u00fe0\u00c8\u001bz\u00f476v\u00a4_\u0083'W\u00bf\u0016\u00fbg\u0014\u00e2\u00f6\u001a_\u0091\u00eb&I\n\u001d";
                  k1 = "\u00e6\u00e5E\u0011m\u008c\u0098\u00be\u00bf\u00f9\u00e9\u00ad]\u00e6\u00ff\u00c3\u0096\u0000.bi\u0018\u009f\fb&&)R\u0085\u0015\u00dc(\u00d3\u001e\u00cb\u0097n\u0002\u0088sP\u0010\u00b5\u00fe0\u00c8\u001bz\u00f476v\u00a4_\u0083'W\u00bf\u0016\u00fbg\u0014\u00e2\u00f6\u001a_\u0091\u00eb&I\n\u001d"
                     .length();
                  c0 = ' ';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31901;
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
            throw new RuntimeException("su/catlean/jo", exception);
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
         throw new RuntimeException("su/catlean/jo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13508;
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
            throw new RuntimeException("su/catlean/jo", exception);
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
         throw new RuntimeException("su/catlean/jo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
