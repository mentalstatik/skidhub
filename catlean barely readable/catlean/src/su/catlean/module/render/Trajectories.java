package su.catlean.module.render;

import java.awt.Color;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.player.FreecamStateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.c;
import su.catlean.model.ch;
import su.catlean.model.enums.k;
import su.catlean.model.enums.n;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class Trajectories extends Module {
   @NotNull
   public static final Trajectories J;
   static final KProperty[] y;
   @NotNull
   private static final KeybindSetting i;
   @NotNull
   private static final BoolSetting r;
   @Nullable
   private static Vec3 o;
   @NotNull
   private static final ch O;
   @NotNull
   private static Vec3 h;
   private static final long a = xf.a(8488282548300140928L, -4203317063232144900L, MethodHandles.lookup().lookupClass()).a(104907132783184L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] j;
   private static final Map n;

   private Trajectories(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 61356551987846L;
      super(b<"p">(25015, 1805789767546618470L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final Keybind y(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 3851123473719L;
      return (dd)i.p(this, jx, y[0]);
   }

   private final void Z(long var1, dd var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 94555964686262L;
      i.E(this, ix, y[0], var3);
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 15005719394109L;
      return (Boolean)r.p(this, ix, y[1]);
   }

   private final void H(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 25385270989205L;
      r.E(this, ix, y[1], var3);
   }

   private final boolean p(Item param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   private final float o(Item var1, long var2) {
      var2 = a ^ var2;

      try {
         if (var1 instanceof BowItem) {
            return 1.0F;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 6558938470597225197L, var2);
      }

      return 0.4F;
   }

   private final float H(long param1, Item param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   private final int g(int param1, char param2, short param3, Item param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   private final float d(long param1, Item param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   @Flow
   private final void l(FreecamStateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   @Flow
   private final void w(TickEvent var1) {
      long ix = a ^ 123338753189217L;
      long jx = ix ^ 17558252983975L;
      int k = xm.a<"m">(-8982275077245400242L, ix);

      LocalPlayer localplayer1;
      try {
         label31: {
            if (k != 0) {
               localplayer1 = lz.B(jx).player;
               if (localplayer1 != null) {
                  break label31;
               }
            }

            return;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -9000910427274300675L, ix);
      }

      LocalPlayer localplayer = localplayer1;
      boolean flag = false;
      Vec3 vec3 = localplayer.getDeltaMovement();
      Intrinsics.checkNotNullExpressionValue(vec3, b<"p">(10602, 1902902014013589811L ^ ix));
      h = vec3;
   }

   @Flow
   private final void V(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   public final void c(@NotNull Player param1, @NotNull Item param2, float param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   private final void b(Vec3 param1, float param2, long param3, Direction param5, Color param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trajectories.txt]
   }

   static {
      long k2 = a ^ 40625925851469L;
      long l5 = k2 ^ 7924207564827L;
      int l2 = (int)((k2 ^ 7924207564827L) >>> 32);
      int i3 = (int)((k2 ^ 7924207564827L) << 32 >>> 48);
      int j3 = (int)(l5 << 48 >>> 48);
      long k3 = k2 ^ 108526563630951L;
      long l3 = k2 ^ 54752998408388L;
      long i4 = k2 ^ 74133134461003L;
      long j4 = k2 ^ 63793733190271L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[30];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Trajectories/1.txt>";
      int j2 = 3901 /* encrypted table #0, raw/blobs/Trajectories/0.txt */;
      char c0 = 24;
      int k4 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k4, k4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (b1) {
               case 0:
                  astring[i2++] = s3;
                  if ((k4 += c0) >= j2) {
                     c = astring;
                     d = new String[30];
                     n = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int i1 = 0;
                     String s = "\u0086\u0083\u009d\u00c9\u0099\u00f3\u0088&^;\u00ec<o\u00c2\u0096\u001a#eB\u00b0J,R\r\u00b4f\u00e39>\\\u00fcB\u00bd\u00f3n\u00f5\u00e3\u0095\u00d0\u0003\u00aaaLnO\u00a62\u00de \u00d2 \u00a9\u00f7z\u00acqp\u0097\u00d4\u009f\re\b)";
                     int j1 = "\u0086\u0083\u009d\u00c9\u0099\u00f3\u0088&^;\u00ec<o\u00c2\u0096\u001a#eB\u00b0J,R\r\u00b4f\u00e39>\\\u00fcB\u00bd\u00f3n\u00f5\u00e3\u0095\u00d0\u0003\u00aaaLnO\u00a62\u00de \u00d2 \u00a9\u00f7z\u00acqp\u0097\u00d4\u009f\re\b)"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l4 = i1++;
                        long i5 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b5 = -1;

                        while (true) {
                           long k1 = i5;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long k5 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b5) {
                              case 0:
                                 along1[l4] = k5;
                                 if (b0 >= j1) {
                                    g = along;
                                    j = new Integer[10];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long k = -3722203594346188893L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(k >>> 56),
                                          (byte)(k >>> 48),
                                          (byte)(k >>> 40),
                                          (byte)(k >>> 32),
                                          (byte)(k >>> 24),
                                          (byte)(k >>> 16),
                                          (byte)(k >>> 8),
                                          (byte)k
                                       }
                                    );
                                    long j5 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b4 = -1;
                                    long ix = j5;
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          Trajectories.class, b<"p">(9269, 4413937244335859796L ^ k2), b<"p">(27080, 8797061995881997755L ^ k2), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Trajectories.class, b<"p">(13727, 20202812426254820L ^ k2), b<"p">(5279, 4455408231479269609L ^ k2), 0
                                       )
                                    };
                                    y = akproperty;
                                    J = new Trajectories(i4);
                                    i = SettingFactory.B(
                                       l2,
                                       J,
                                       b<"p">(28646, 114571618747229060L ^ k2),
                                       new Keybind(0, k3, false, false, c<"j">(24987, 2341736133290791815L ^ k2), null),
                                       (char)i3,
                                       null,
                                       null,
                                       c<"j">(3877, 2404746012291464502L ^ k2),
                                       (short)j3,
                                       null
                                    );
                                    r = SettingFactory.r(J, b<"p">(13717, 7454593686562961892L ^ k2), false, null, null, c<"j">(15430, 7006325056885739102L ^ k2), l3, null);
                                    O = new ch(j4, yr.OUT_QUINT, ix);
                                    Vec3 vec3 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, b<"p">(2837, 3436558627345876849L ^ k2));
                                    h = vec3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = k5;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 s = "r\u0017\u00ca\u00beU\u00f7\u00bc%\r\u00ff\u0082\u0092O,\fP";
                                 j1 = "r\u0017\u00ca\u00beU\u00f7\u00bc%\r\u00ff\u0082\u0092O,\fP".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = i1++;
                           i5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b5 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k4);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k4 += c0) < j2) {
                     c0 = s1.charAt(k4);
                     continue label64;
                  }

                  s1 = "\u0001T\u00ed\u0091\u00af\u00b4\u00d4+\u00aajOS\u0019\u00ee\u00d1T\u0018\u008d\u00fc\u00fa\u00df=\u00e5J7\u00cdV\u00e2\u00cbF.\u00cf r\u0090M3\u00a0]\u00992";
                  j2 = "\u0001T\u00ed\u0091\u00af\u00b4\u00d4+\u00aajOS\u0019\u00ee\u00d1T\u0018\u008d\u00fc\u00fa\u00df=\u00e5J7\u00cdV\u00e2\u00cbF.\u00cf r\u0090M3\u00a0]\u00992"
                     .length();
                  c0 = 16;
                  k4 = -1;
            }

            s2 = s1.substring(++k4, k4 + c0);
            b1 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25311;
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
            throw new RuntimeException("su/catlean/re", exception);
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
         throw new RuntimeException("su/catlean/re" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23741;
      if (j[ix] == null) {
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
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/re", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/re" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
