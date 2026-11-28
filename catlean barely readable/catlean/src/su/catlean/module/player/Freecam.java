package su.catlean.module.player;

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
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.FreecamStateEvent;
import su.catlean.event.events.player.KeyboardInputEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.UpdateCrosshairTarget;
import su.catlean.event.events.render.SetupTerrainEvent;
import su.catlean.game.v1;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class Freecam extends Module {
   @NotNull
   public static final Freecam o;
   static final KProperty[] v;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final FloatSetting O;
   @NotNull
   private static final BoolSetting T;
   private static float G;
   private static float L;
   private static float N;
   private static float P;
   @NotNull
   private static Vec3 M;
   @NotNull
   private static Vec3 p;
   private static float q;
   private static float d;
   private static float j;
   @NotNull
   private static Vec3 H;
   @NotNull
   private static v1 J;
   private static final long a = xf.a(2904024192184325135L, -7247235754728363537L, MethodHandles.lookup().lookupClass()).a(35589701342662L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map n;

   private Freecam(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 4099237656684L;
      super(b<"q">(10339, 1573865343092161387L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final float q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 38067701639833L;
      return ((Number)Z.p(this, ix, v[0])).floatValue();
   }

   private final float f(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 33146292028742L;
      return ((Number)O.p(this, jx, v[1])).floatValue();
   }

   private final boolean A(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 109060890759794L;
      return (Boolean)T.p(this, jx, v[2]);
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Override
   public void P(long var1) {
      long ix = var1 ^ 43072706971396L;
      long jx = var1 ^ 6746748052748L;
      long l1 = var1 ^ 70120603503281L;
      int k = (int)((var1 ^ 70120603503281L) >>> 48);
      int l = (int)((var1 ^ 70120603503281L) << 16 >>> 32);
      int i1 = (int)(l1 << 48 >>> 48);
      long j1 = var1 ^ 84425580392628L;
      String s = xm.a<"m">(1431937231962172745L, var1);

      long k1;
      label44: {
         label43: {
            label42: {
               try {
                  flag = this.F(j1);
                  if (s == null) {
                     break label42;
                  }

                  if (!flag) {
                     return;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, 1337804295895875417L, var1);
               }

               try {
                  k1 = ix;
                  if (var1 <= 0L) {
                     break label44;
                  }

                  lz.B(ix).smartCull = true;
                  if (s == null) {
                     break label43;
                  }

                  flag = this.A((short)k, l, (char)i1);
               } catch (NumberFormatException numberformatexception1) {
                  throw xm.a<"m">(numberformatexception1, 1337804295895875417L, var1);
               }
            }

            try {
               if (!flag) {
                  return;
               }

               lz.l(jx).setDeltaMovement(H);
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 1337804295895875417L, var1);
            }
         }

         k1 = jx;
      }

      lz.l(k1).forceSetRotation(J.V(), false, J.a(), false);
   }

   @Flow(
      priority = 10
   )
   private final void o(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Flow
   private final void J(SetupTerrainEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Flow
   private final void p(FreecamStateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Flow
   private final void x(UpdateCrosshairTarget param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Flow
   private final void c(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Flow
   public final void G(@NotNull KeyboardInputEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      var1.cancel();
   }

   @Flow(
      priority = -10
   )
   private final void U(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   @Flow
   private final void M(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Freecam.txt]
   }

   private final float a(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      int jx = (int)((ix ^ 33475429982250L) >>> 56);
      long k = (ix ^ 33475429982250L) << 8 >>> 8;
      return sf.q.E(N, G, h3.M.I((byte)jx, k));
   }

   private final float L(long var1) {
      var1 = a ^ var1;
      int ix = (int)((var1 ^ 109843125188091L) >>> 56);
      long jx = (var1 ^ 109843125188091L) << 8 >>> 8;
      return sf.q.E(P, L, h3.M.I((byte)ix, jx));
   }

   private final double r(long var1) {
      var1 = a ^ var1;
      int ix = (int)((var1 ^ 71260035643209L) >>> 56);
      long jx = (var1 ^ 71260035643209L) << 8 >>> 8;
      return sf.q.v(p.x, M.x, h3.M.I((byte)ix, jx));
   }

   private final double t(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      int jx = (int)((ix ^ 38943398117440L) >>> 56);
      long k = (ix ^ 38943398117440L) << 8 >>> 8;
      return sf.q.v(p.y, M.y, h3.M.I((byte)jx, k));
   }

   private final double H(long var1) {
      var1 = a ^ var1;
      int ix = (int)((var1 ^ 126477873529845L) >>> 56);
      long jx = (var1 ^ 126477873529845L) << 8 >>> 8;
      return sf.q.v(p.z, M.z, h3.M.I((byte)ix, jx));
   }

   static {
      long l1 = a ^ 136729753058521L;
      long i2 = l1 ^ 52448538322741L;
      long j2 = l1 ^ 48214105522892L;
      long k2 = l1 ^ 47037292628149L;
      long l2 = l1 ^ 88107758912769L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/Freecam/1.txt>";
      int k1 = 2398 /* encrypted table #0, raw/blobs/Freecam/0.txt */;
      char c0 = 24;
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
                     e = new String[17];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "2_\u0087\u0014q6)\u00b0|\u0015*\u0003\u0090\u00f6\u00c8\u00e8m\u0001B\u00fe\u000b\u00c8\u00b8\u0081";
                     int k = "2_\u0087\u0014q6)\u00b0|\u0015*\u0003\u0090\u00f6\u00c8\u00e8m\u0001B\u00fe\u000b\u00c8\u00b8\u0081".length();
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
                                    i = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          Freecam.class, b<"q">(30664, 9107859766916585966L ^ l1), b<"q">(16149, 5646741771046965539L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Freecam.class, b<"q">(14290, 9150303010890045933L ^ l1), b<"q">(32554, 4371201782107672851L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(Freecam.class, b<"q">(3035, 7878994918667412965L ^ l1), b<"q">(7551, 6230779020368442186L ^ l1), 0)
                                    };
                                    v = akproperty;
                                    o = new Freecam(i2);
                                    Z = SettingFactory.H(
                                       o,
                                       b<"q">(7807, 6556176015059185740L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 3.0F),
                                       null,
                                       null,
                                       c<"o">(16621, 5657958842457146909L ^ l1),
                                       null,
                                       j2
                                    );
                                    O = SettingFactory.H(
                                       o,
                                       b<"q">(11576, 533785081079153417L ^ l1),
                                       0.42F,
                                       RangesKt.rangeTo(0.1F, 3.0F),
                                       null,
                                       null,
                                       c<"o">(12110, 4407194317574318527L ^ l1),
                                       null,
                                       j2
                                    );
                                    T = SettingFactory.r(o, b<"q">(12803, 7573369598595980344L ^ l1), true, null, null, c<"o">(18573, 3820527962481249918L ^ l1), k2, null);
                                    Vec3 vec3 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, b<"q">(21389, 191552486508117424L ^ l1));
                                    M = vec3;
                                    Vec3 vec31 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, b<"q">(31602, 3956745224539903306L ^ l1));
                                    p = vec31;
                                    Vec3 vec32 = Vec3.ZERO;
                                    Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, b<"q">(31602, 3956745224539903306L ^ l1));
                                    H = vec32;
                                    J = new v1(0.0F, 0.0F, false, l2, null, c<"o">(31189, 5943238756350394151L ^ l1), null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00be\u0016\u00a4i\u00d4\u00c2x\"\u00d4o\u00cc\u00d0\u0014\u009cH\u0019";
                                 k = "\u00be\u0016\u00a4i\u00d4\u00c2x\"\u00d4o\u00cc\u00d0\u0014\u009cH\u0019".length();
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

                  s1 = "\u00f2\f\u0005\u00ad\u008cy\u00e8\u00dc\u00f3\u00954\u009c\u0086\u00d8\\{m\u00d3\u00c3!\u00b8\u008c_\r\u0010U\u0086\u00fe(\n\u00d5}\u0091\u0085\u00ac\u009fg\u00ad^\u00e2\u0090";
                  k1 = "\u00f2\f\u0005\u00ad\u008cy\u00e8\u00dc\u00f3\u00954\u009c\u0086\u00d8\\{m\u00d3\u00c3!\u00b8\u008c_\r\u0010U\u0086\u00fe(\n\u00d5}\u0091\u0085\u00ac\u009fg\u00ad^\u00e2\u0090"
                     .length();
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18656;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rg", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/rg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8230;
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
            throw new RuntimeException("su/catlean/rg", exception);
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
         throw new RuntimeException("su/catlean/rg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
