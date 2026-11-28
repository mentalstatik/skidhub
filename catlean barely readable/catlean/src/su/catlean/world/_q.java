package su.catlean.world;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.combat.AbstractBlockAuraBase;

public final class _q extends AbstractBlockAuraBase {
   @NotNull
   public static final _q w;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final GroupSetting Z;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting C;
   private static final long c = xf.a(7047314575166632327L, -242478751818793018L, MethodHandles.lookup().lookupClass()).a(185055049736359L);
   private static final String[] e;
   private static final String[] g;
   private static final Map n = new HashMap(13);
   private static final long[] J;
   private static final Integer[] Q;
   private static final Map R;

   private _q(int var1, char var2, short var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 91343939758665L;
      super(c<"a">(14038, 2669113431927340957L ^ i), SubCategories.s(), 0, j, false, f<"g">(2104, 4479827264832525811L ^ i), null);
   }

   private final boolean H(int var1, int var2, short var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 87206860058402L;
      return (Boolean)L.p(this, j, P[0]);
   }

   private final Condition w(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 4385891369127L;
      return (nl)Z.p(this, i, P[1]);
   }

   private final boolean V(int var1, int var2, byte var3) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ c;
      long j = i ^ 74213874344318L;
      return (Boolean)D.p(this, j, P[2]);
   }

   private final boolean b(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 117078455707668L;
      return (Boolean)S.p(this, i, P[3]);
   }

   private final boolean c(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 137705842596202L;
      return (Boolean)U.p(this, i, P[4]);
   }

   private final boolean L(int var1, int var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 74228333039625L;
      return (Boolean)C.p(this, j, P[5]);
   }

   @Flow
   private final void C(PlayerUpdateEvent var1) {
      long i = c ^ 132169013523563L;
      long j = i ^ 35981868334346L;
      long j1 = i ^ 4066011184209L;
      int k = (int)((i ^ 4066011184209L) >>> 32);
      int l = (int)((i ^ 4066011184209L) << 32 >>> 40);
      int i1 = (int)(j1 << 56 >>> 56);
      AbstractBlockAuraBase.t(this, this.I(j), false, k, false, null, l, (byte)i1, false, f<"g">(8109, 1691315000845084648L ^ i), null);
   }

   private final List I(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_q.txt]
   }

   @NotNull
   @Override
   protected List r(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_q.txt]
   }

   private final boolean M(long param1, Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_q.txt]
   }

   private final boolean H(AABB param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_q.txt]
   }

   @NotNull
   @Override
   protected t2 N() {
      return t2.NONE;
   }

   static {
      long l1 = c ^ 14925897461709L;
      long i2 = l1 ^ 81100367838862L;
      long k4 = l1 ^ 79175482533663L;
      int j2 = (int)((l1 ^ 79175482533663L) >>> 32);
      int k2 = (int)((l1 ^ 79175482533663L) << 32 >>> 48);
      int l2 = (int)(k4 << 48 >>> 48);
      long i3 = l1 ^ 100177786706075L;
      long j3 = l1 ^ 27827196388771L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/_q/1.txt>";
      int k1 = 2494 /* encrypted table #0, raw/blobs/_q/0.txt */;
      char c0 = '8';
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     e = astring;
                     g = new String[24];
                     R = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "\u00b0\u00ca@kCz6\u00b4X?Q\u00b6Ze\u0018\u00a5\u0086\u00fe\u00d4\u00dc\u00be\u000e\u00deX\u00d0o\u00a9`]\u0084g\t\u00d0Z\u0004\u0010!\u00df\u00e8\u00b7";
                     int k = "\u00b0\u00ca@kCz6\u00b4X?Q\u00b6Ze\u0018\u00a5\u0086\u00fe\u00d4\u00dc\u00be\u000e\u00deX\u00d0o\u00a9`]\u0084g\t\u00d0Z\u0004\u0010!\u00df\u00e8\u00b7"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = j++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    J = along;
                                    Q = new Integer[7];
                                    KProperty[] akproperty = new KProperty[f<"g">(10393, 4174983112325892990L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       _q.class, c<"a">(27005, 7461222196288298527L ^ l1), c<"a">(19714, 1676880147533806180L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       _q.class, c<"a">(24728, 1771449504612292600L ^ l1), c<"a">(31317, 2468095753642708259L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       _q.class, c<"a">(22774, 820167446738186119L ^ l1), c<"a">(14367, 7870343271301893992L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       _q.class, c<"a">(28088, 609378167579450052L ^ l1), c<"a">(5839, 1747129909357699511L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       _q.class, c<"a">(5613, 6340286918512927378L ^ l1), c<"a">(31284, 8044487081913388368L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       _q.class, c<"a">(25514, 4050848082402251999L ^ l1), c<"a">(32075, 5570652663298787896L ^ l1), 0
                                    );
                                    P = akproperty;
                                    w = new _q(j2, (char)k2, (short)l2);
                                    L = SettingFactory.r(w, c<"a">(18031, 8372264685475016980L ^ l1), false, null, null, f<"g">(7587, 7457202512229776966L ^ l1), i3, null);
                                    Z = SettingFactory.f(w, c<"a">(10081, 5334767584133795867L ^ l1), ConditionMode.BOOLS, null, 4, j3, null);
                                    D = SettingFactory.r(
                                       w, c<"a">(16413, 3916166607341664122L ^ l1), true, w.w(i2), null, f<"g">(12616, 8682449331442193068L ^ l1), i3, null
                                    );
                                    S = SettingFactory.r(
                                       w, c<"a">(1910, 1791719464835444744L ^ l1), true, w.w(i2), null, f<"g">(24299, 5740196710779452683L ^ l1), i3, null
                                    );
                                    U = SettingFactory.r(
                                       w, c<"a">(23378, 4309882506004638767L ^ l1), true, w.w(i2), null, f<"g">(24299, 5740196710779452683L ^ l1), i3, null
                                    );
                                    C = SettingFactory.r(
                                       w, c<"a">(9198, 3375160449021007002L ^ l1), true, w.w(i2), null, f<"g">(24299, 5740196710779452683L ^ l1), i3, null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "3\u00da\u00d8\u00f8\u00fa\u00aa\u00a0u\u00fd=\u00ed%\u00f8\u0017dI";
                                 k = "3\u00da\u00d8\u00f8\u00fa\u00aa\u00a0u\u00fd=\u00ed%\u00f8\u0017dI".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = j++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "Aw\u00b2\u00ae\u00a8}\u001c\u00b5\u00baf\u00ea@\u00d7\u00d9\u0084\u0096 \u0089w\u00e6\u008a\u00a6\u00d1\u0012Q\u001d\u00eazN\u00d1Wn\u00a1}\u00eb\u00e4\u00ba\u00f9>\u0007s7j\u00a3\u00c9v&E\u00a8";
                  k1 = "Aw\u00b2\u00ae\u00a8}\u001c\u00b5\u00baf\u00ea@\u00d7\u00d9\u0084\u0096 \u0089w\u00e6\u008a\u00a6\u00d1\u0012Q\u001d\u00eazN\u00d1Wn\u00a1}\u00eb\u00e4\u00ba\u00f9>\u0007s7j\u00a3\u00c9v&E\u00a8"
                     .length();
                  c0 = 16;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 398;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_q", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[i].getBytes("ISO-8859-1");
         g[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/_q" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 21785;
      if (Q[i] == null) {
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
         long j = J[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])R.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               R.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_q", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         Q[i] = k;
      }

      return Q[i];
   }

   private static int f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = f(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_q" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
