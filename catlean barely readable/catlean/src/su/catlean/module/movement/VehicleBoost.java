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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.EventPlayerTravel;
import su.catlean.module.Module;

public final class VehicleBoost extends Module {
   @NotNull
   public static final VehicleBoost O;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final FloatSetting j;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final FloatSetting u;
   @NotNull
   private static final FloatSetting C;
   @NotNull
   private static final FloatSetting a;
   private static int y;
   private static float H;
   private static final long c = xf.a(-378496080691325996L, 6560642439828089111L, MethodHandles.lookup().lookupClass()).a(4240857031239L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map o;

   private VehicleBoost(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 137643782191005L;
      super(b<"g">(1598, 7549178797799582628L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final boolean A(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 132212037742746L;
      return (Boolean)d.p(this, ix, t[0]);
   }

   private final float s(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 125012654277864L;
      return ((Number)j.p(this, jx, t[1])).floatValue();
   }

   private final boolean R(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ c;
      long jx = ix ^ 140486538061722L;
      return (Boolean)G.p(this, jx, t[2]);
   }

   private final float U(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 132439289513133L;
      return ((Number)u.p(this, ix, t[3])).floatValue();
   }

   private final float V(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 3163479539419L;
      return ((Number)C.p(this, ix, t[4])).floatValue();
   }

   private final float n(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 33412010056850L;
      return ((Number)a.p(this, ix, t[5])).floatValue();
   }

   @Override
   public void D(int var1, int var2) {
      y = 0;
      H = 0.0F;
   }

   @Flow
   public final void b(@NotNull EventPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleBoost.txt]
   }

   @Flow
   public final void z(@NotNull ReceivePacket var1) {
      long ix = c ^ 25269202819698L;
      Module[] a_71 = xm.a<"m">(1786655665519246407L, ix);
      Intrinsics.checkNotNullParameter(var1, "e");
      Module[] a_7 = a_71;

      try {
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            H = 0.0F;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1738944550812806359L, ix);
      }

      if (a_7 != null) {
         int jx = xm.a<"m">(1764251610427975473L, ix);
         xm.a<"m">(++jx, 1762145122719076704L, ix);
      }
   }

   private final float r(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VehicleBoost.txt]
   }

   private static final boolean x() {
      long ix = c ^ 126593864054101L;
      long jx = ix ^ 84324518286379L;
      return O.A(jx);
   }

   static {
      long l1 = c ^ 19206852634690L;
      long i2 = l1 ^ 66019765189727L;
      long j2 = l1 ^ 8576945147745L;
      long k2 = l1 ^ 7503181546776L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/VehicleBoost/1.txt>";
      int k1 = 1976 /* encrypted table #0, raw/blobs/VehicleBoost/0.txt */;
      char c0 = ' ';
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
                     g = new String[20];
                     o = new HashMap(13);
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
                     String s = "\u00ca$\u00e7f\u00cc\u00bc\u00bd\u0097\u00ee\"\f\u008c\u00ecX\u00f2\u00e6\u00a9>\u00fd)\u001e\u00fa]F\u0099j\u0090\u00ff\u00c1\u00b0\u00b7`k\u00c0N\"\u009eN\u0014\u0080\u00c5\u00ff\u00e7\u00e5\t\u00fc\u00bc\u00b6\u00e3\u0007\u00a6jd\u009e\u00c8\u00c3";
                     int k = "\u00ca$\u00e7f\u00cc\u00bc\u00bd\u0097\u00ee\"\f\u008c\u00ecX\u00f2\u00e6\u00a9>\u00fd)\u001e\u00fa]F\u0099j\u0090\u00ff\u00c1\u00b0\u00b7`k\u00c0N\"\u009eN\u0014\u0080\u00c5\u00ff\u00e7\u00e5\t\u00fc\u00bc\u00b6\u00e3\u0007\u00a6jd\u009e\u00c8\u00c3"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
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
                                    KProperty[] akproperty = new KProperty[c<"l">(29877, 5912395970759817619L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       VehicleBoost.class, b<"g">(12177, 188819767966891367L ^ l1), b<"g">(6472, 5893466644535397301L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       VehicleBoost.class, b<"g">(3307, 146342496758816287L ^ l1), b<"g">(12021, 2278756420255153152L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       VehicleBoost.class, b<"g">(1681, 3065924273046443133L ^ l1), b<"g">(10206, 3830231910759101735L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       VehicleBoost.class, b<"g">(26198, 8404731642406974636L ^ l1), b<"g">(17749, 5777811888438417338L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       VehicleBoost.class, b<"g">(18442, 7106027123550165749L ^ l1), b<"g">(15210, 7891001716817553817L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       VehicleBoost.class, b<"g">(29854, 3751000482552456812L ^ l1), b<"g">(17795, 2501652510004942701L ^ l1), 0
                                    );
                                    t = akproperty;
                                    O = new VehicleBoost(i2);
                                    d = SettingFactory.r(O, b<"g">(2498, 2866337653257329455L ^ l1), true, null, null, c<"l">(12610, 1833132166748159078L ^ l1), k2, null);
                                    j = SettingFactory.H(
                                       O,
                                       b<"g">(11572, 5121375311493103557L ^ l1),
                                       9.0F,
                                       RangesKt.rangeTo(0.0F, 20.0F),
                                       null,
                                       VehicleBoost::x,
                                       c<"l">(23350, 3557764301208016407L ^ l1),
                                       null,
                                       j2
                                    );
                                    G = SettingFactory.r(O, b<"g">(15234, 738999824095930748L ^ l1), true, null, null, c<"l">(12910, 7215928851448577858L ^ l1), k2, null);
                                    u = SettingFactory.H(
                                       O,
                                       b<"g">(29655, 4510142810486219052L ^ l1),
                                       0.77F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       null,
                                       null,
                                       c<"l">(30475, 1399878222106130987L ^ l1),
                                       null,
                                       j2
                                    );
                                    C = SettingFactory.H(
                                       O,
                                       b<"g">(4103, 7176876714809410288L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       null,
                                       null,
                                       c<"l">(19526, 8893511275078795620L ^ l1),
                                       null,
                                       j2
                                    );
                                    a = SettingFactory.H(
                                       O,
                                       b<"g">(5568, 6333512176105113400L ^ l1),
                                       0.05F,
                                       RangesKt.rangeTo(0.0F, 0.5F),
                                       null,
                                       null,
                                       c<"l">(19526, 8893511275078795620L ^ l1),
                                       null,
                                       j2
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "t.^\u00cd\u00d2\u00beom\u0096\u00e3\bfe\u00b5\u0006=";
                                 k = "t.^\u00cd\u00d2\u00beom\u0096\u00e3\bfe\u00b5\u0006=".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "&xs\t\u00b2W\t\u00a1\u0089u\u001f\u00e1)|\u009d\u009d\u00b8\u00da\u00f7\f\u00bfL\u0017^\u0018\u00f6\u00ddt@&\u00ef7Q\u00c6J+(\u0003\u00db\u00a5\u00d0\u00dcgt\u0018N\u00f9^i";
                  k1 = "&xs\t\u00b2W\t\u00a1\u0089u\u001f\u00e1)|\u009d\u009d\u00b8\u00da\u00f7\f\u00bfL\u0017^\u0018\u00f6\u00ddt@&\u00ef7Q\u00c6J+(\u0003\u00db\u00a5\u00d0\u00dcgt\u0018N\u00f9^i"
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14727;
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
            throw new RuntimeException("su/catlean/ba", exception);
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
         throw new RuntimeException("su/catlean/ba" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26207;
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
            throw new RuntimeException("su/catlean/ba", exception);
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
         throw new RuntimeException("su/catlean/ba" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
