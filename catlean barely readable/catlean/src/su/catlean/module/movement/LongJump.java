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
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.model.enums.k;
import su.catlean.module.Module;

public final class LongJump extends Module {
   @NotNull
   public static final LongJump q;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final FloatSetting y;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final FloatSetting W;
   @NotNull
   private static final FloatSetting c;
   private static float n;
   private static float u;
   private static int U;
   @Nullable
   private static Vec3 t;
   private static final long a = xf.a(7168439853154538267L, 7703870102836406410L, MethodHandles.lookup().lookupClass()).a(23914875696185L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private LongJump(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 76393084304732L;
      super(b<"d">(32582, 4596648315545295366L ^ var1), SubCategories.k(), null, i, 4, null);
   }

   private final boolean q(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 54399946123893L;
      return (Boolean)L.p(this, i, v[0]);
   }

   private final float t(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 66679235100716L;
      return ((Number)y.p(this, i, v[1])).floatValue();
   }

   private final boolean C(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 61482617040535L;
      return (Boolean)V.p(this, i, v[2]);
   }

   private final float v(short var1, long var2) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long j = i ^ 21419333567527L;
      return ((Number)W.p(this, j, v[3])).floatValue();
   }

   private final float c(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 50027516760521L;
      return ((Number)c.p(this, i, v[4])).floatValue();
   }

   @Flow
   public final void V(@NotNull MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/LongJump.txt]
   }

   @Flow
   public final void r(@NotNull ReceivePacket var1) {
      long i = a ^ 124194463963246L;
      long j = i ^ 103690736645866L;

      try {
         Intrinsics.checkNotNullParameter(var1, "e");
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.p(j);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5403260843380816272L, i);
      }
   }

   @Override
   public void D(int var1, int var2) {
      long i = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long i1 = i ^ 139010905442099L;
      int j = (int)((i ^ 139010905442099L) >>> 32);
      int k = (int)((i ^ 139010905442099L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      this.M(j, (char)k, (char)l);
   }

   private final void M(int param1, char param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/LongJump.txt]
   }

   private final float I(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 79171495732631L;

      try {
         if (lz.l(i).hasEffect(MobEffects.JUMP_BOOST)) {
            return 0.2F;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5971366380131230125L, var1);
      }

      return 0.0F;
   }

   @Flow
   public final void P(@NotNull PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/LongJump.txt]
   }

   private static final boolean Q() {
      long i = a ^ 92649724612643L;
      long j = i ^ 38031694785458L;
      return q.q(j);
   }

   static {
      long l1 = a ^ 95443665308175L;
      long i2 = l1 ^ 114562068513301L;
      long j2 = l1 ^ 115652981049452L;
      long k2 = l1 ^ 74662618551507L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/LongJump/1.txt>";
      int k1 = 1659 /* encrypted table #0, raw/blobs/LongJump/0.txt */;
      char c0 = 24;
      int l2 = -1;

      label55:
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
                     d = astring;
                     e = new String[17];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "5\u001f\u00e6\u0093NrM\u00cf@\u0017\u00cc0\u00c4\u00d6\u00e6_\u009aMNU\u00eb1\u0086\u001a";
                     int k = "5\u001f\u00e6\u0093NrM\u00cf@\u0017\u00cc0\u00c4\u00d6\u00e6_\u009aMNU\u00eb1\u0086\u001a".length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = j++;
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
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          LongJump.class, b<"d">(23626, 6726879088032645595L ^ l1), b<"d">(21480, 5196656104841416312L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(LongJump.class, b<"d">(11991, 1217575870907511630L ^ l1), b<"d">(797, 4138741820973178507L ^ l1), 0),
                                       new PropertyReference1Impl(LongJump.class, b<"d">(9254, 449269207895341491L ^ l1), b<"d">(9010, 4886314859852988073L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          LongJump.class, b<"d">(29012, 142242687063862470L ^ l1), b<"d">(19021, 1330918916992309200L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(LongJump.class, b<"d">(16894, 591940203914763369L ^ l1), b<"d">(30968, 877244468732208486L ^ l1), 0)
                                    };
                                    v = akproperty;
                                    q = new LongJump(k2);
                                    L = SettingFactory.r(q, b<"d">(13936, 4371457802977799140L ^ l1), false, null, null, (int)along[1], j2, null);
                                    y = SettingFactory.H(
                                       q, b<"d">(23164, 7300214107596785636L ^ l1), 1.0F, RangesKt.rangeTo(0.5F, 3.0F), null, LongJump::Q, (int)along[4], null, i2
                                    );
                                    V = SettingFactory.r(q, b<"d">(5048, 6806722135731719719L ^ l1), true, null, null, (int)along[3], j2, null);
                                    W = SettingFactory.H(
                                       q, b<"d">(25581, 2461394415940746871L ^ l1), 1.35F, RangesKt.rangeTo(0.1F, 10.0F), null, null, (int)along[2], null, i2
                                    );
                                    c = SettingFactory.H(
                                       q, b<"d">(30549, 5070768175333812953L ^ l1), 10.0F, RangesKt.rangeTo(5.0F, 40.0F), null, null, (int)along[0], null, i2
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "*\u0091\u0085;\u0088\u001c9^\u001f\u00b0\u0087&'So\u00fc";
                                 k = "*\u0091\u0085;\u0088\u001c9^\u001f\u00b0\u0087&'So\u00fc".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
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
                     continue label55;
                  }

                  s1 = "6*\u00dfQ\u0097\u009b\u0081\u00b6g\u00c4\u0094\u00af@\u000e\u00ec^\f8Cm\u000b\u00a8\u00d3Y\u0018\u00a6\u0094*\u0095\u00f9FC\u0081\u00eb\u00c2\u00deF\u0014v\u0080:{\u00af\f\u00136\u00e3\u00ea\u0085";
                  k1 = "6*\u00dfQ\u0097\u009b\u0081\u00b6g\u00c4\u0094\u00af@\u000e\u00ec^\f8Cm\u000b\u00a8\u00d3Y\u0018\u00a6\u0094*\u0095\u00f9FC\u0081\u00eb\u00c2\u00deF\u0014v\u0080:{\u00af\f\u00136\u00e3\u00ea\u0085"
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31635;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bt", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         e[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/bt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
