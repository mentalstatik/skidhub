package su.catlean.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.math.Axis;
import java.awt.Color;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionfc;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputSuggestorEvent;
import su.catlean.event.events.network.SendMessageEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.model.types.op;

public final class vc implements op {
   @NotNull
   public static final vc r;
   @NotNull
   private static String N;
   @Nullable
   private static BlockPos L;
   @NotNull
   private static final List g;
   @NotNull
   private static final CommandDispatcher C;
   private static final long a = xf.a(7594139913565968071L, 6510284679860614254L, MethodHandles.lookup().lookupClass()).a(18568180840932L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map h;

   private vc() {
   }

   @NotNull
   public final String S() {
      return N;
   }

   public final void r(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(11219, 3576902273477545504L ^ var1));
      N = var3;
   }

   @Nullable
   public final BlockPos V() {
      return L;
   }

   public final void M(@Nullable BlockPos var1) {
      L = var1;
   }

   @NotNull
   public final List P() {
      return g;
   }

   @NotNull
   public final CommandDispatcher Y() {
      return C;
   }

   private final void V(i3 var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 27493443535334L;
      this.c(var1, i);
   }

   public final void c(@NotNull i3 param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vc.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/vc.txt]
   @Flow
   private final void x(SendMessageEvent var1) {
      long i = a ^ 85974629150970L;
      long j = i ^ 91058987722043L;
      String[] astring = xm.a<"m">(-1132513086407127942L, i);

      label29: {
         label28: {
            try {
               boolean flag = StringsKt.startsWith$default(var1.getMessage(), N, false, 2, null);
               if (astring != null) {
                  break label28;
               }

               if (!flag) {
                  return;
               }
            } catch (CommandSyntaxException commandsyntaxexception2) {
               throw xm.a<"m">(commandsyntaxexception2, -1139584136477739532L, i);
            }

            try {
               CommandDispatcher commanddispatcher = C;
               String s = var1.getMessage().substring(N.length());
               Intrinsics.checkNotNullExpressionValue(s, a<"h">(28724, 4526091864142150443L ^ i));
               ClientPacketListener clientpacketlistener = lz.B(j).getConnection();
               Intrinsics.checkNotNull(clientpacketlistener);
               commanddispatcher.execute(s, clientpacketlistener.getSuggestionsProvider());
            } catch (CommandSyntaxException commandsyntaxexception1) {
               break label29;
            }
         }

         try {
            ;
         } catch (CommandSyntaxException commandsyntaxexception) {
         }
      }

      var1.cancel();
   }

   @Flow
   private final void d(InputSuggestorEvent var1) {
      long i = a ^ 13815247690312L;
      long j = i ^ 18074451922825L;
      ClientPacketListener clientpacketlistener = lz.B(j).getConnection();
      Intrinsics.checkNotNull(clientpacketlistener);
      var1.setSource(clientpacketlistener.getSuggestionsProvider());
      var1.setPrefix(N);
      var1.setDispatcher(C);
      var1.cancel();
   }

   @Flow
   private final void y(Render2DEvent var1) {
      long i = a ^ 100493244753125L;
      long j = i ^ 78637588082980L;
      long k = i ^ 49900497458893L;
      long l = i ^ 112748283532076L;
      long i1 = i ^ 129478104156623L;
      int j1 = (int)((i ^ 132746215976026L) >>> 48);
      long k1 = (i ^ 132746215976026L) << 16 >>> 16;
      long l1 = i ^ 108741747319028L;
      int i2 = (int)((i ^ 59681699704854L) >>> 56);
      long j2 = (i ^ 59681699704854L) << 8 >>> 8;
      long k2 = (i ^ 24065084575975L) >>> 8;
      int l2 = (int)((i ^ 24065084575975L) << 56 >>> 56);
      long i3 = i ^ 74226497292541L;
      long j3 = i ^ 89308767981449L;
      int k3 = (int)((i ^ 89197514945621L) >>> 32);
      int l3 = (int)((i ^ 89197514945621L) << 32 >>> 32);
      if (L != null) {
         float fx = lz.B(j).getWindow().getGuiScaledWidth() / 2.0F;
         float f1 = 40.0F;
         PoseStack posestack = new PoseStack();
         posestack.pushPose();
         posestack.translate(fx, f1, 0.0F);
         posestack.mulPose(
            (Quaternionfc)Axis.XP
               .rotationDegrees(90.0F / Math.abs(90.0F / Math.clamp(55.0F, lz.l(l).getXRot(), 90.0F)) - b<"v">(15170, 2837966536359234596L ^ i))
         );
         posestack.translate(-fx, -f1, 0.0F);
         posestack.pushPose();
         double d0 = sf.q.v(lz.l(l).xo, lz.l(l).getX(), h3.M.I((byte)i2, j2));
         double d1 = sf.q.v(lz.l(l).zo, lz.l(l).getZ(), h3.M.I((byte)i2, j2));
         BlockPos blockpos1 = L;
         Intrinsics.checkNotNull(L);
         double d2 = blockpos1.getZ() - d1;
         BlockPos blockpos2 = L;
         Intrinsics.checkNotNull(L);
         float f2 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(d2, blockpos2.getX() - d0)) - 90.0) - lz.l(l).getYRot();
         posestack.translate(fx, f1, 0.0F);
         posestack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(f2));
         posestack.translate(-fx, -f1, 0.0F);
         ESP.e.Y(posestack, fx, f1, i1, 32.0F, zo.p.P(0, i3));
         posestack.translate(fx, f1, 0.0F);
         posestack.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(-f2));
         posestack.translate(-fx, -f1, 0.0F);
         posestack.popPose();
         posestack.popPose();
         kk kk = kk.Q;
         blockpos2 = L;
         Intrinsics.checkNotNull(L);
         BlockPos blockpos = blockpos2;
         double d3 = n0.V(k3, blockpos, l3).x;
         BlockPos blockpos3 = L;
         Intrinsics.checkNotNull(L);
         blockpos = blockpos3;
         String s = (int)kk.z(d3, (short)j1, k1, n0.V(k3, blockpos, l3).z) + "m";
         float f3 = s6.i(l1).z(s, k);
         Matrix3x2fStack matrix3x2fstack = var1.getContext().pose();
         Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, a<"h">(3846, 1697959121100804101L ^ i));
         q0.O(
            matrix3x2fstack,
            fx - f3 / 2.0F - 2.0F,
            56.0F,
            f3 + 4.0F,
            11.0F,
            3.0F,
            1.5F,
            0.0F,
            k2,
            1.0F,
            zo.p.T(),
            zo.p.b(),
            0.0F,
            0.0F,
            0.0F,
            (byte)l2,
            b<"v">(32687, 4715160022244296904L ^ i),
            null
         );
         k4 k4 = s6.i(l1);
         GuiGraphicsExtractor guigraphicsextractor = var1.getContext();
         Color color = Color.WHITE;
         Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"h">(1282, 4465987665836546563L ^ i));
         k4.B(guigraphicsextractor, s, fx, j3, 60.0F, color);
      }
   }

   static {
      long l1 = a ^ 100318487622913L;
      long i2 = l1 ^ 110031614621483L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "n\u0082\b\u00b8\u00bb\u00ba\u00c7\u00e1\u00c1\u00f8c\u00d0)y\u00e8\t r\u0092\u00d3\u00cf\u008f\u0088\u00a2\u00ce{\u009a\u00eaUgye\u00d3\u009d\u001f\u00e3\\\u008f\u008b4J\u00c8s[\u0013\u00b4\u00a2-\u00bc \u009aR\u00ce2\u0098\u00beq@\u00c4\u0005\u009c\u0098MO\u0004rP\u001c-\u00c6\u0099\u0018\u009b\u00a4?\u00f5\u00f6l\u008b\u000f\u0088\u009b";
      int k1 = "n\u0082\b\u00b8\u00bb\u00ba\u00c7\u00e1\u00c1\u00f8c\u00d0)y\u00e8\t r\u0092\u00d3\u00cf\u008f\u0088\u00a2\u00ce{\u009a\u00eaUgye\u00d3\u009d\u001f\u00e3\\\u008f\u008b4J\u00c8s[\u0013\u00b4\u00a2-\u00bc \u009aR\u00ce2\u0098\u00beq@\u00c4\u0005\u009c\u0098MO\u0004rP\u001c-\u00c6\u0099\u0018\u009b\u00a4?\u00f5\u00f6l\u008b\u000f\u0088\u009b"
         .length();
      char c0 = 16;
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (k2) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     b = astring;
                     c = new String[5];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00fe!\u00fc\u009b\u0094\u00d0\u00e4\u00b9\u00bd\u00a2\u00da\u001aKJ-\u00af";
                     int k = "\u00fe!\u00fc\u009b\u0094\u00d0\u00e4\u00b9\u00bd\u00a2\u00da\u001aKJ-\u00af".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        byte b1 = -1;
                        along[k2] = l2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[2];
                     r = new vc();
                     N = "^";
                     g = new ArrayList();
                     C = new CommandDispatcher();
                     r.V(i5.G, i2);
                     r.V(iw.x, i2);
                     r.V(i7.V, i2);
                     r.V(ir.p, i2);
                     r.V(i0.L, i2);
                     r.V(iq.A, i2);
                     r.V(ip.R, i2);
                     return;
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label45;
                  }

                  s1 = "\u00d9\u0084\u0004\u00a6\f^\u00c0lX%\u00b4\u0094\u00be\u00afwm\u0010\u00df\u008cC\u0002D\u00fc\u00e8Q\u00d6\u00df\u00a5\t\u00ed\u007fn!";
                  k1 = "\u00d9\u0084\u0004\u00a6\f^\u00c0lX%\u00b4\u0094\u00be\u00afwm\u0010\u00df\u008cC\u0002D\u00fc\u00e8Q\u00d6\u00df\u00a5\t\u00ed\u007fn!"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31242;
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
            throw new RuntimeException("su/catlean/vc", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String s = a(i, j);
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
         throw new RuntimeException("su/catlean/vc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4719;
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vc", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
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
         throw new RuntimeException("su/catlean/vc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
