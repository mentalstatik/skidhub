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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.CobWebEvent;
import su.catlean.event.events.player.CollisionEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class NoWeb extends Module {
   @NotNull
   public static final NoWeb R;
   static final KProperty[] F;
   @NotNull
   private static final EnumSetting s;
   @NotNull
   private static final FloatSetting Y;
   @NotNull
   private static final FloatSetting q;
   @NotNull
   private static final BoolSetting W;
   private static final long a = xf.a(-8874087572135889331L, 4840011139820222015L, MethodHandles.lookup().lookupClass()).a(69488537320433L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private NoWeb(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 80386319723612L;
      super(b<"y">(24669, 6215489977986322111L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final mc c(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 68096150007542L;
      return (mc)s.p(this, j, F[0]);
   }

   private final void x(long var1, mc var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 47853655641461L;
      s.E(this, ix, F[0], var3);
   }

   private final float V(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 91729771195410L;
      return ((Number)Y.p(this, ix, F[1])).floatValue();
   }

   private final void C(float var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 128040937198659L;
      Y.E(this, ix, F[1], var1);
   }

   private final float N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 70269914267518L;
      return ((Number)q.p(this, ix, F[2])).floatValue();
   }

   private final void v(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 78157642805037L;
      q.E(this, ix, F[2], var3);
   }

   private final boolean T(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 59264046488204L;
      return (Boolean)W.p(this, j, F[3]);
   }

   private final void y(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 18282210989347L;
      W.E(this, ix, F[3], var1);
   }

   @Flow
   public final void R(@Nullable PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoWeb.txt]
   }

   @Flow
   public final void m(@NotNull CollisionEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoWeb.txt]
   }

   @Flow
   public final void p(@NotNull CobWebEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoWeb.txt]
   }

   private static final boolean L() {
      long ix = a ^ 78634186970290L;
      long i1 = ix ^ 67920968215456L;
      int j = (int)((ix ^ 67920968215456L) >>> 32);
      int k = (int)((ix ^ 67920968215456L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (R.c(j, (short)k, l) == mc.TIMER) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8640407570492009838L, ix);
      }

      return false;
   }

   private static final boolean v() {
      long ix = a ^ 63068317036755L;
      long i1 = ix ^ 73797659316161L;
      int j = (int)((ix ^ 73797659316161L) >>> 32);
      int k = (int)((ix ^ 73797659316161L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (R.c(j, (short)k, l) == mc.FLY) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6019511909511825677L, ix);
      }

      return false;
   }

   private static final boolean h() {
      long ix = a ^ 11387181267493L;
      long i1 = ix ^ 123253465154871L;
      int j = (int)((ix ^ 123253465154871L) >>> 32);
      int k = (int)((ix ^ 123253465154871L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (R.c(j, (short)k, l) == mc.IGNORE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7385998809439321093L, ix);
      }

      return false;
   }

   private static final Packet S(CobWebEvent var0, int var1) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0.getPos(), Direction.UP, var1));
   }

   static {
      long l1 = a ^ 138491521005138L;
      long i2 = l1 ^ 110751542540686L;
      long j2 = l1 ^ 16869609126255L;
      long k2 = l1 ^ 135152024670067L;
      long l2 = l1 ^ 136294509806858L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/NoWeb/1.txt>";
      int k1 = 1274 /* encrypted table #0, raw/blobs/NoWeb/0.txt */;
      char c0 = 16;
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
                     d = new String[14];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String sx = "\u0094\t|\u00c4\u00d4\u001a\u0088:\b{\u00af\u00ef\u0096\u00ceM\f";
                     int k = "\u0094\t|\u00c4\u00d4\u001a\u0088:\b{\u00af\u00ef\u0096\u00ceM\f".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = j++;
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
                                    g = along;
                                    h = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          NoWeb.class, b<"y">(26743, 4590948604678267425L ^ l1), b<"y">(1572, 2970201210104220789L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          NoWeb.class, b<"y">(23805, 7353713996440721058L ^ l1), b<"y">(29238, 9128291003524348004L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          NoWeb.class, b<"y">(18268, 6360054635294936328L ^ l1), b<"y">(11471, 7675277742965925535L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          NoWeb.class, b<"y">(4096, 3836720244551227998L ^ l1), b<"y">(30590, 4927046907051212069L ^ l1), 0
                                       )
                                    };
                                    F = akproperty;
                                    R = new NoWeb(i2);
                                    s = SettingFactory.P(
                                       R, b<"y">(27919, 7773847227196696407L ^ l1), mc.SOLID, j2, null, null, c<"u">(8673, 7013710351754664562L ^ l1), null
                                    );
                                    Y = SettingFactory.H(
                                       R,
                                       b<"y">(403, 2252581927214091210L ^ l1),
                                       20.0F,
                                       RangesKt.rangeTo(1.0F, 50.0F),
                                       null,
                                       NoWeb::L,
                                       c<"u">(552, 4313333566440552888L ^ l1),
                                       null,
                                       k2
                                    );
                                    q = SettingFactory.H(
                                       R,
                                       b<"y">(3979, 8667240142068942296L ^ l1),
                                       0.3F,
                                       RangesKt.rangeTo(0.0F, 10.0F),
                                       null,
                                       NoWeb::v,
                                       c<"u">(20751, 7515192628524116638L ^ l1),
                                       null,
                                       k2
                                    );
                                    W = SettingFactory.r(R, b<"y">(19268, 7897935725093536017L ^ l1), false, null, NoWeb::h, 4, l2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "P|=\u008b\u000e\u00b2\u00ed\u0099*\u0088\u00efM\u00fdG\u0090\u009c";
                                 k = "P|=\u008b\u000e\u00b2\u00ed\u0099*\u0088\u00efM\u00fdG\u0090\u009c".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = j++;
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

                  s1 = "\u00cd\u009a\u00dc\u009c\u0088\u008by\u00c9\u00ad\u0080\u00f1a\u00f7+-\u00d2\u0010\u00b2\u00b5\\%\u0016%B\u001f\u0095n\u009c\u001e\u00a3E\u0092\u001e";
                  k1 = "\u00cd\u009a\u00dc\u009c\u0088\u008by\u00c9\u00ad\u0080\u00f1a\u00f7+-\u00d2\u0010\u00b2\u00b5\\%\u0016%B\u001f\u0095n\u009c\u001e\u00a3E\u0092\u001e"
                     .length();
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
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24890;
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
            throw new RuntimeException("su/catlean/bx", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String sx = b(ix, j);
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
         throw new RuntimeException("su/catlean/bx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20728;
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/bx", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/bx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
