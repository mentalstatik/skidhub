package su.catlean.module.misc;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.Entity.RemovalReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class FakePlayer extends Module {
   @NotNull
   public static final FakePlayer L;
   static final KProperty[] y;
   @NotNull
   private static final ButtonSetting B;
   @NotNull
   private static final ButtonSetting i;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final StringSetting N;
   @Nullable
   private static RemotePlayer R;
   @NotNull
   private static final List q;
   private static int U;
   private static boolean s;
   private static boolean C;
   private static final long a = xf.a(1931918281823765116L, -6647540440978085321L, MethodHandles.lookup().lookupClass()).a(155623082130664L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private FakePlayer(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 84340637096737L;
      super(b<"u">(3005, 3260404396544393313L ^ ix), SubCategories.h(), null, jx, 4, null);
   }

   private final CallbackPayload w(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 87268336300307L;
      return (cr)B.p(this, jx, y[0]);
   }

   private final CallbackPayload R(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 138423351510105L;
      return (cr)i.p(this, jx, y[1]);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 55539085967431L;
      return (Boolean)S.p(this, ix, y[2]);
   }

   private final String U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 99467479806606L;
      return (String)N.p(this, ix, y[3]);
   }

   @Nullable
   public final RemotePlayer q() {
      return R;
   }

   public final void J(@Nullable RemotePlayer var1) {
      R = var1;
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FakePlayer.txt]
   }

   @Flow
   private final void f(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FakePlayer.txt]
   }

   @Flow
   private final void B(PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FakePlayer.txt]
   }

   @Override
   public void P(long var1) {
      String[] astring = xm.a<"m">(1303280765280661896L, var1);

      RemotePlayer remoteplayer;
      label27: {
         try {
            if (var1 <= 0L) {
               return;
            }

            remoteplayer = R;
            if (astring != null) {
               break label27;
            }

            if (R == null) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 1366867214445826780L, var1);
         }

         remoteplayer = R;
         Intrinsics.checkNotNull(R);
         remoteplayer.setRemoved(RemovalReason.KILLED);
         remoteplayer = R;
         Intrinsics.checkNotNull(R);
      }

      remoteplayer.onClientRemoval();
      R = null;
      q.clear();
   }

   private static final Unit s() {
      long ix = a ^ 11133228021275L;
      String[] astring = xm.a<"m">(-5240195240254270247L, ix);

      boolean flag;
      label22: {
         label21: {
            try {
               flag = s;
               if (astring != null) {
                  break label22;
               }

               if (!s) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -5212583693884885107L, ix);
            }

            flag = false;
            break label22;
         }

         flag = true;
      }

      s = flag;
      return Unit.INSTANCE;
   }

   private static final boolean n() {
      long ix = a ^ 38374051559836L;
      String[] astring = xm.a<"m">(8701023714304351070L, ix);

      try {
         if (astring != null) {
            return C;
         }

         if (!C) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8659866254474000394L, ix);
      }

      return false;
   }

   private static final Unit y() {
      long ix = a ^ 117555878400770L;
      String[] astring = xm.a<"m">(-3288059853721439808L, ix);

      boolean flag;
      label22: {
         label21: {
            try {
               flag = C;
               if (astring != null) {
                  break label22;
               }

               if (!C) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -3265023462074674540L, ix);
            }

            flag = false;
            break label22;
         }

         flag = true;
      }

      C = flag;
      return Unit.INSTANCE;
   }

   private static final boolean h() {
      long ix = a ^ 25535104983904L;
      String[] astring = xm.a<"m">(-2144827055501033054L, ix);

      try {
         if (astring != null) {
            return s;
         }

         if (!s) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2102561287950425354L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 126876691165032L;
      long i2 = l1 ^ 30030791351089L;
      long j2 = l1 ^ 13476158816617L;
      long i5 = l1 ^ 122608164378569L;
      int k2 = (int)((l1 ^ 122608164378569L) >>> 48);
      int l2 = (int)((l1 ^ 122608164378569L) << 16 >>> 32);
      int i3 = (int)(i5 << 48 >>> 48);
      i5 = l1 ^ 91322046920852L;
      int j3 = (int)((l1 ^ 91322046920852L) >>> 48);
      int k3 = (int)((l1 ^ 91322046920852L) << 16 >>> 32);
      int l3 = (int)(i5 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/FakePlayer/1.txt>";
      int k1 = 1897 /* encrypted table #0, raw/blobs/FakePlayer/0.txt */;
      char c0 = '(';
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
                     d = new String[16];
                     j = new HashMap(13);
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
                     String sx = "\u00d3\u00b26\u00bb\u00c72\u0095\u0094[\u00ae\u0000\u00f2\u00b1\u00e6q\u0099\u0016\u0011\u00e8\u0096\u00b8\u00a4\u00fe\u00c6_\u00f3\u0086E>\u00c0\u00f4q#\u00d4\u0085zFCn\u00cdy\u0093\u00f6\u0087\u00d5ah\u00c1\u00a0\u009e\u00a7\u0004-\u0098\u00be\u00f3";
                     int k = "\u00d3\u00b26\u00bb\u00c72\u0095\u0094[\u00ae\u0000\u00f2\u00b1\u00e6q\u0099\u0016\u0011\u00e8\u0096\u00b8\u00a4\u00fe\u00c6_\u00f3\u0086E>\u00c0\u00f4q#\u00d4\u0085zFCn\u00cdy\u0093\u00f6\u0087\u00d5ah\u00c1\u00a0\u009e\u00a7\u0004-\u0098\u00be\u00f3"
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
                                    g = along;
                                    h = new Integer[9];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          FakePlayer.class, b<"u">(3057, 7842774449280898952L ^ l1), b<"u">(27153, 7462717944242615918L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(FakePlayer.class, b<"u">(10522, 969283848652649836L ^ l1), b<"u">(6849, 1096619915156145841L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          FakePlayer.class, b<"u">(31499, 1332256323026691961L ^ l1), b<"u">(8996, 3283835131437481818L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          FakePlayer.class, b<"u">(23646, 7033422782362681379L ^ l1), b<"u">(17693, 6354203524080671080L ^ l1), 0
                                       )
                                    };
                                    y = akproperty;
                                    L = new FakePlayer((char)k2, l2, i3);
                                    B = SettingFactory.D(L, b<"u">(17279, 919443235682262798L ^ l1), FakePlayer::s, null, FakePlayer::n, 4, i2, null);
                                    i = SettingFactory.D(L, b<"u">(31182, 4407972715007092157L ^ l1), FakePlayer::y, null, FakePlayer::h, 4, i2, null);
                                    S = SettingFactory.r(L, b<"u">(27869, 7978227874958979239L ^ l1), true, null, null, c<"h">(6348, 8824286864246796732L ^ l1), j2, null);
                                    N = SettingFactory.r(
                                       L,
                                       (char)j3,
                                       b<"u">(8912, 5875291152856284840L ^ l1),
                                       b<"u">(29598, 2848277684897001442L ^ l1),
                                       k3,
                                       null,
                                       null,
                                       c<"h">(4483, 6587442762801641718L ^ l1),
                                       null,
                                       (short)l3
                                    );
                                    q = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = l4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u0094\u0091my7\u00b3\u00e2NW\u0018\u00cc\u00cd=\u00b9Z\u0098";
                                 k = "\u0094\u0091my7\u00b3\u00e2NW\u0018\u00cc\u00cd=\u00b9Z\u0098".length();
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

                  s1 = "7v\u00afo\u00be\u00ad G\u009f#\u00b8\u00eaU\u008f\u00c5\u00d1Q\u00e6\u00c6\u00bb \u0012\u00e3\u00af\u0081\u001f\u00b0c&\u00d7>\u0007\u00ab\u009d&\u00c5(\u0013J\u0081\u00b2\u00c6?\u00e3c=]\u00b6\u00b7p\u00a0;\u00a1\u008fv\u00fa \u00bd\u0004^\u00c6\u008aj\u00bdv\u00dczt\u0082\u00f2[\u0000\u00ba\u0016\u00bc\u00ee\u00d4\u00dd\u00fbcd\u0084?\u0081m5\u00a0\u00f2\u00dd";
                  k1 = "7v\u00afo\u00be\u00ad G\u009f#\u00b8\u00eaU\u008f\u00c5\u00d1Q\u00e6\u00c6\u00bb \u0012\u00e3\u00af\u0081\u001f\u00b0c&\u00d7>\u0007\u00ab\u009d&\u00c5(\u0013J\u0081\u00b2\u00c6?\u00e3c=]\u00b6\u00b7p\u00a0;\u00a1\u008fv\u00fa \u00bd\u0004^\u00c6\u008aj\u00bdv\u00dczt\u0082\u00f2[\u0000\u00ba\u0016\u00bc\u00ee\u00d4\u00dd\u00fbcd\u0084?\u0081m5\u00a0\u00f2\u00dd"
                     .length();
                  c0 = '8';
                  i4 = -1;
            }

            s2 = s1.substring(++i4, i4 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29556;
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
            throw new RuntimeException("su/catlean/r1", exception);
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
         throw new RuntimeException("su/catlean/r1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18044;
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
         long jx = g[ix];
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
            throw new RuntimeException("su/catlean/r1", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/r1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
