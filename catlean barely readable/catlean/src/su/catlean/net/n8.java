package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.EventPlayerTravel;
import su.catlean.event.events.player.EventPostPlayerTravel;
import su.catlean.event.events.player.FixVelocityEvent;
import su.catlean.event.events.player.JumpEvent;
import su.catlean.event.events.player.KeyboardInputEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PostInteractItemEvent;
import su.catlean.event.events.player.PostSyncEvent;
import su.catlean.event.events.player.PreInteractItemEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.render.LookRenderEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.world.FireWorkVectorEvent;
import su.catlean.game.v1;
import su.catlean.mixin.accessors.ClientInputAccessor;
import su.catlean.model.p8;
import su.catlean.model.types.op;

public final class n8 implements op {
   @NotNull
   public static final n8 D;
   @NotNull
   private static ArrayList T;
   @NotNull
   private static ArrayList j;
   @NotNull
   private static v1 n;
   @Nullable
   private static v1 u;
   @Nullable
   private static v1 Q;
   @Nullable
   private static v1 N;
   @Nullable
   private static v1 P;
   @Nullable
   private static p8 w;
   @Nullable
   private static p8 W;
   private static float R;
   private static float I;
   private static float y;
   private static Module[] F;
   private static final long a = xf.a(-2417322370540944228L, 6381348972706049208L, MethodHandles.lookup().lookupClass()).a(206899890150591L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private n8() {
   }

   @Nullable
   public final v1 W() {
      return Q;
   }

   public final void S(@Nullable v1 var1) {
      Q = var1;
   }

   @Nullable
   public final v1 L() {
      return N;
   }

   public final void X(@Nullable v1 var1) {
      N = var1;
   }

   public final void p(long var1, @NotNull p8 var3) {
      var1 = a ^ var1;
      long i = var1 ^ 133752319748923L;
      Intrinsics.checkNotNullParameter(var3, a<"x">(28311, 5777564961997753663L ^ var1));
      VelocityBase.X.x(i);
      T.add(var3);
   }

   public final void Y(@NotNull p8 var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 100914873636175L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(20864, 445826644364299357L ^ var2));
      VelocityBase.X.x(i);
      j.add(var1);
   }

   public final void v(@NotNull v1 var1, long var2, int var4) {
      var2 = a ^ var2;
      long i1 = var2 ^ 68121612856468L;
      int i = (int)((var2 ^ 68121612856468L) >>> 32);
      int jx = (int)((var2 ^ 68121612856468L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      long l = var2 ^ 91311846422523L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(14874, 1788663898776733046L ^ var2));
      VelocityBase.X.x(l);
      T.add(new p8(i, (char)jx, var1, var4, n8::i, k));
   }

   public static void T(n8 var0, v1 var1, long var2, int var4, int var5, Object var6) {
      var2 = a ^ var2;
      long i = var2 ^ 127556568872059L;
      String s = xm.a<"m">(-4890513833125885059L, var2);

      label21: {
         int jx;
         label20: {
            try {
               jx = var5 & 2;
               if (s == null) {
                  break label20;
               }

               if (jx == 0) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -4872745593514955559L, var2);
            }

            jx = b<"h">(28257, 7616357093509305711L ^ var2);
         }

         var4 = jx;
      }

      var0.v(var1, i, var4);
   }

   @NotNull
   public final v1 N(long param1, boolean param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   public static v1 o(n8 var0, long var1, boolean var3, int var4, Object var5) {
      var1 = a ^ var1;
      long i = var1 ^ 92104701316697L;
      String s = xm.a<"m">(7350475051897524574L, var1);

      int jx;
      label20: {
         try {
            jx = var4 & 1;
            if (s == null) {
               break label20;
            }

            if (jx == 0) {
               return var0.N(i, (boolean)var3);
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 7368946969813464826L, var1);
         }

         jx = 0;
      }

      var3 = jx;
      return var0.N(i, (boolean)var3);
   }

   @Flow(
      priority = 20
   )
   private final void H(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow(
      priority = -20
   )
   private final void x(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow(
      priority = 20
   )
   private final void M(PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow(
      priority = -20
   )
   private final void D(PostSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void Y(LookRenderEvent var1) {
      long i = a ^ 114502933154381L;
      int jx = (int)((i ^ 52389293658422L) >>> 56);
      long k = (i ^ 52389293658422L) << 8 >>> 8;
      String s = xm.a<"m">(4983585702497104501L, i);

      v1 v1xx;
      label26: {
         try {
            v1xx = Q;
            if (s == null) {
               break label26;
            }

            if (Q == null) {
               return;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 5001424328778782161L, i);
         }

         v1xx = N;
      }

      try {
         if (v1xx != null) {
            R = var1.getBodyYaw();
            sf sf = sf.q;
            v1 v1x = N;
            Intrinsics.checkNotNull(N);
            float fx = v1x.V();
            v1 v1xx = Q;
            Intrinsics.checkNotNull(Q);
            var1.setBodyYaw(Mth.wrapDegrees(sf.E(fx, v1xx.V(), h3.M.I((byte)jx, k))));
            var1.setYaw(0.0F);
            sf = sf.q;
            v1x = N;
            Intrinsics.checkNotNull(N);
            float f1 = v1x.a();
            v1xx = Q;
            Intrinsics.checkNotNull(Q);
            var1.setPitch(Mth.wrapDegrees(sf.E(f1, v1xx.a(), h3.M.I((byte)jx, k))));
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5001424328778782161L, i);
      }
   }

   @Flow
   private final void v(JumpEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void K(FixVelocityEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void p(KeyboardInputEvent var1) {
      long i = a ^ 1352189833671L;
      long jx = i ^ 120579316598342L;
      long k = i ^ 24671109990790L;
      if (this.p(jx)) {
         float fx = lz.l(k).input.getMoveVector().y;
         float f1 = lz.l(k).input.getMoveVector().x;
         float f2 = lz.l(k).getYRot();
         v1 v1 = u;
         Intrinsics.checkNotNull(u);
         float f3 = (f2 - v1.V()) * (float) (Math.PI / 180.0);
         float f4 = (float)Math.cos(f3);
         float f5 = (float)Math.sin(f3);
         float f6 = MathKt.roundToInt(fx * f4 + f1 * f5);
         float f7 = MathKt.roundToInt(f1 * f4 - fx * f5);

         ClientInput clientinput;
         Input input1;
         boolean flag;
         label39: {
            try {
               clientinput = lz.l(k).input;
               Intrinsics.checkNotNull(clientinput, a<"x">(31173, 2279326309242699319L ^ i));
               ((ClientInputAccessor)clientinput).setMoveVector(new Vec2(f7, f6));
               clientinput = lz.l(k).input;
               input = new Input;
               input1 = input;
               if (f6 > 0.0F) {
                  flag = true;
                  break label39;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 4531406228013215323L, i);
            }

            flag = false;
         }

         input1./* $VF: Unable to resugar constructor */<init>(
            flag,
            f6 < 0.0F,
            f7 > 0.0F,
            f7 < 0.0F,
            lz.l(k).input.keyPresses.jump(),
            lz.l(k).input.keyPresses.shift(),
            h0.h.H() ? false : lz.l(k).input.keyPresses.sprint()
         );
         clientinput.keyPresses = input;
      }
   }

   @Flow
   private final void I(PreInteractItemEvent var1) {
      long i = a ^ 109674987397428L;
      long jx = i ^ 128597073205621L;
      long k = i ^ 64386319517195L;
      I = lz.l(jx).getYRot();
      y = lz.l(jx).getXRot();
      v1 v1 = this.N(k, true);
      lz.l(jx).setYRot(v1.V());
      lz.l(jx).setXRot(v1.a());
   }

   @Flow
   private final void A(PostInteractItemEvent var1) {
      long i = a ^ 95470340634204L;
      long jx = i ^ 72149272972829L;
      lz.l(jx).setYRot(I);
      lz.l(jx).setXRot(y);
   }

   private final boolean p(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   private final boolean H(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void R(EventPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void f(EventPostPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void l(FireWorkVectorEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   @Flow
   private final void i(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   public final float C(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   public final void B(float var1, float var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 133741523001244L;
      LocalPlayer localplayer = lz.l(i);
      boolean flag = false;
      localplayer.connection
         .send(
            (Packet)(
               new PosRot(localplayer.getX(), localplayer.getY(), localplayer.getZ(), var1, var2, localplayer.onGround(), localplayer.horizontalCollision)
            )
         );
   }

   @NotNull
   public final v1 C(@NotNull Vec3 var1, long var2) {
      var2 = a ^ var2;
      long l1 = var2 ^ 110387408935416L;
      int i = (int)((var2 ^ 110387408935416L) >>> 32);
      int jx = (int)((var2 ^ 110387408935416L) << 32 >>> 48);
      int k = (int)(l1 << 48 >>> 48);
      long l = var2 ^ 138819475072234L;
      long i1 = var2 ^ 13145071409699L;
      long j1 = var2 ^ 126708640783439L;
      long k1 = var2 ^ 64822633172944L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(18631, 6537317261769071765L ^ var2));
      double d0 = Mth.wrapDegrees(
         Math.toDegrees(Math.atan2(var1.z - lz.l(i1).getZ(), var1.x - lz.l(i1).getX())) - b<"h">(2821, 6613294062580588846L ^ var2) - kk.Q.C(l)
      );
      double d1 = -Math.toDegrees(
            Math.atan2(
               var1.y - (VelocityBase.X.h((Entity)lz.l(i1), j1).y + lz.l(i1).getEyeHeight(lz.l(i1).getPose())),
               Math.hypot(var1.x - lz.l(i1).getX(), var1.z - lz.l(i1).getZ())
            )
         )
         - kk.Q.E(i, (char)jx, (char)k);
      double d2 = kk.Q.C(l) + d0;
      double d3 = kk.Q.E(i, (char)jx, (char)k) + d1;
      return new v1((float)d2, (float)d3, false, k1, null, b<"h">(19868, 4950262429592987574L ^ var2), null);
   }

   private final Vec3 m(float param1, long param2, Vec3 param4, float param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   private static final Unit i() {
      return Unit.INSTANCE;
   }

   private static final boolean k(p8 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n8.txt]
   }

   private static final boolean n(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 58768607740641L;
      long i2 = l1 ^ 21139371913043L;
      xm.a<"m">(null, 5594886061257424961L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/n8/1.txt>";
      int k1 = 1033 /* encrypted table #0, raw/blobs/n8/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     b = astring;
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "\u00bd\u009a\u0019\u00d3lG\u0089;@ah\u00a4\u00c7\u00fa\u00b2\u00ec";
                     int k = "\u00bd\u009a\u0019\u00d3lG\u0089;@ah\u00a4\u00c7\u00fa\u00b2\u00ec".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = jx++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[4];
                                    D = new n8();
                                    T = new ArrayList();
                                    j = new ArrayList();
                                    n = new v1(0.0F, 0.0F, false, i2, null, b<"h">(19868, 4950288041242314549L ^ l1), null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u000f\u008d\u00b7N&\u00a3\u00f2\u00fb9p \u00dd6\u00acU\u00d8";
                                 k = "\u000f\u008d\u00b7N&\u00a3\u00f2\u00fb9p \u00dd6\u00acU\u00d8".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = jx++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "L\u00e6\u0001\u00f0\u0094\u00f3\u00a8g\u00df\u0002\u0095\u00ab\u00d6\u007f\u00f7\u00ed\u00d0Y\u00abV\u00c6\u00f0\u001c<\u0018\u00f75\u009cm\u0092\u00b0\u00e5\u0001\u00c37/\u00eb5+\u001e\u00b3\u0013\u00a0\u00cd>Na\u00f9\u00e1";
                  k1 = "L\u00e6\u0001\u00f0\u0094\u00f3\u00a8g\u00df\u0002\u0095\u00ab\u00d6\u007f\u00f7\u00ed\u00d0Y\u00abV\u00c6\u00f0\u001c<\u0018\u00f75\u009cm\u0092\u00b0\u00e5\u0001\u00c37/\u00eb5+\u001e\u00b3\u0013\u00a0\u00cd>Na\u00f9\u00e1"
                     .length();
                  c0 = 24;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   public static void n(Module[] var0) {
      F = var0;
   }

   public static Module[] A() {
      return F;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 14417;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/n8", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/n8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17967;
      if (f[i] == null) {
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
         long jx = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/n8", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/n8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
