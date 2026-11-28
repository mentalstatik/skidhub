package su.catlean.render;

import com.mojang.blaze3d.vertex.PoseStack;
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Camera;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.mixin.accessors.EndCrystalRendererAccessor;
import su.catlean.net.su;

public final class k7 {
   @NotNull
   public static final k7 j;
   private static boolean h;
   private static final long a = xf.a(-4953845824866030439L, 9049722389725081304L, MethodHandles.lookup().lookupClass()).a(142717759749372L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private k7() {
   }

   public final void E(@NotNull PoseStack param1, long param2, @NotNull c2 param4, @NotNull Color param5, @NotNull Color param6, int param7, int param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k7.txt]
   }

   public final void n(
      @NotNull PoseStack param1,
      @NotNull c2 param2,
      long param3,
      @NotNull Color param5,
      @NotNull Color param6,
      @NotNull Color param7,
      @NotNull Color param8,
      int param9,
      int param10
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k7.txt]
   }

   public final void T(
      long param1,
      @NotNull PoseStack param3,
      @NotNull c2 param4,
      @NotNull Color param5,
      @NotNull Color param6,
      @NotNull ArrayList param7,
      int param8,
      int param9
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k7.txt]
   }

   private final void T(PoseStack param1, long param2, Entity param4, Color param5, c2 param6, wg param7, float param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k7.txt]
   }

   static void I(k7 var0, PoseStack var1, Entity var2, long var3, Color var5, c2 var6, wg var7, float var8, int var9, Object var10) {
      var3 = a ^ var3;
      long i = var3 ^ 75519982096305L;
      int jx = (int)((var3 ^ 104766683832947L) >>> 56);
      long k = (var3 ^ 104766683832947L) << 8 >>> 8;
      if ((var9 & b<"u">(1781, 6189100473138023017L ^ var3)) != 0) {
         var8 = h3.M.I((byte)jx, k);
      }

      var0.T(var1, i, var2, var5, var6, var7, var8);
   }

   public final void K(
      @NotNull PoseStack var1,
      @NotNull PlayerModel var2,
      @NotNull AvatarRenderState var3,
      int var4,
      @NotNull Vec3 var5,
      @NotNull Color var6,
      @NotNull c2 var7,
      int var8,
      int var9,
      @NotNull wg var10
   ) {
      long i = ((long)var4 << 32 | (long)var8 << 48 >>> 32 | (long)var9 << 48 >>> 48) ^ a;
      long jx = i ^ 50199682099048L;
      long k = i ^ 126086895857398L;
      long l = i ^ 90351196043955L;
      Intrinsics.checkNotNullParameter(var1, a<"k">(24210, 7480077618821884896L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"k">(18362, 980724039716991687L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"k">(14229, 1684208522297737971L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"k">(19340, 1803835020606996192L ^ i));
      boolean flag1 = xm.a<"m">(3618244145973300023L, i);
      Intrinsics.checkNotNullParameter(var6, a<"k">(19038, 5989448434572885798L ^ i));
      Intrinsics.checkNotNullParameter(var7, a<"k">(32751, 8495130897073326741L ^ i));
      Intrinsics.checkNotNullParameter(var10, a<"k">(19583, 2949220845508032777L ^ i));
      ou ou = new ou(var10, var7, var6, l);
      var1.pushPose();
      Camera camera2 = lz.B(jx).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera2);
      Vec3 vec31 = camera2.position();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"k">(21725, 1012943426095767996L ^ i));
      Vec3 vec3 = vec31;
      boolean flag = flag1;
      double d0 = var5.x - vec3.x;
      double d1 = var5.y - vec3.y;
      double d2 = var5.z - vec3.z;
      Camera camera1 = lz.B(jx).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, a<"k">(11063, 4601375523067534912L ^ i));
      Camera camera = camera1;
      var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees(-camera.yRot() + 180.0F));
      var1.mulPose((Quaternionfc)Axis.XP.rotationDegrees(-camera.xRot()));
      var1.translate((float)d0, (float)d1, (float)d2);
      var1.scale(var3.scale, var3.scale, var3.scale);
      TabList.p.f(k, var3, var1, var3.bodyRot);
      var1.scale(-1.0F, -1.0F, 1.0F);
      var1.scale(0.9375F, 0.9375F, 0.9375F);
      var1.translate(0.0F, -1.501F, 0.0F);
      var2.setupAnim(var3);
      var2.jacket.visible = false;
      var2.leftSleeve.visible = false;
      var2.rightSleeve.visible = false;
      var2.leftPants.visible = false;
      var2.rightPants.visible = false;
      var2.hat.visible = false;
      var2.renderToBuffer(var1, ou, b<"u">(11087, 8695002717919454206L ^ i), 0, -1);
      var1.popPose();
      if (!flag) {
         int i1 = xm.a<"m">(3635714845805595966L, i);
         xm.a<"m">(++i1, 3637540408343968623L, i);
      }
   }

   private final void A(PoseStack var1, Entity var2, long var3, Color var5, c2 var6, wg var7, float var8) {
      var3 = a ^ var3;
      long i = var3 ^ 70638751114515L;
      int jx = (int)((var3 ^ 54959922521121L) >>> 56);
      long k = (var3 ^ 54959922521121L) << 8 >>> 8;
      long l = var3 ^ 70069663250632L;

      try {
         if (!(var2 instanceof EndCrystal)) {
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1131604026257515019L, var3);
      }

      ou ou = new ou(var7, var6, var5, l);
      EntityRenderer entityrenderer1 = lz.B(i).getEntityRenderDispatcher().getRenderer(var2);
      Intrinsics.checkNotNullExpressionValue(entityrenderer1, a<"k">(8077, 3571855830748129410L ^ var3));
      EntityRenderer entityrenderer = entityrenderer1;
      EndCrystalModel endcrystalmodel = ((EndCrystalRendererAccessor)((EndCrystalRenderer)entityrenderer)).getModel();
      EntityRenderState entityrenderstate = ((EndCrystalRenderer)entityrenderer).createRenderState(var2, h3.M.I((byte)jx, k));
      Intrinsics.checkNotNullExpressionValue(entityrenderstate, a<"k">(18778, 1037789223552204364L ^ var3));
      EndCrystalRenderState endcrystalrenderstate = (EndCrystalRenderState)entityrenderstate;
      Camera camera1 = lz.B(i).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera1);
      Vec3 vec31 = camera1.position();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"k">(21938, 3293534372163625660L ^ var3));
      Vec3 vec3 = vec31;
      double d0 = ((EndCrystal)var2).getX() - vec3.x;
      double d1 = ((EndCrystal)var2).getY() - vec3.y;
      double d2 = ((EndCrystal)var2).getZ() - vec3.z;
      var1.pushPose();
      Camera camera2 = lz.B(i).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera2, a<"k">(11063, 4601327787298315323L ^ var3));
      Camera camera = camera2;
      var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees(-camera.yRot() + 180.0F));
      var1.mulPose((Quaternionfc)Axis.XP.rotationDegrees(-camera.xRot()));
      var1.translate(d0, d1, d2);
      var1.scale(var8, var8, var8);
      var1.scale(2.0F, 2.0F, 2.0F);
      var1.translate(0.0F, -0.5F, 0.0F);
      endcrystalmodel.setupAnim(endcrystalrenderstate);
      endcrystalmodel.renderToBuffer(var1, ou, b<"u">(11087, 8694963729658798469L ^ var3), 0, -1);
      var1.popPose();
   }

   static {
      long l1 = a ^ 21881747123106L;
      xm.a<"m">(false, -818661431909500080L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[29];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/k7/1.txt>";
      int k1 = 4669 /* encrypted table #0, raw/blobs/k7/0.txt */;
      char c0 = '(';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[29];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int jx = 0;
                     String s = "nH\u00d6\u0089e\u00a9x\u0010#g\u00ec\u00a9\u009aP\u00edh\u0019\u0093\u00cd\u009eZ\u00ef\u00db\u009f\u00a65\u00fb>\u00cc\u00f2-\u0011\u00e9=\u00bc]\u00a81\u00fe\u00cfsW\u00cb\u001bw]\u00b4\u00ebZ@\u00bbv}\u00f8t`\u00a7\u00e2.\u00af\u0087g\u00dd\u0012\u00ceX\u00b3?/\u0006d\u0013";
                     int k = "nH\u00d6\u0089e\u00a9x\u0010#g\u00ec\u00a9\u009aP\u00edh\u0019\u0093\u00cd\u009eZ\u00ef\u00db\u009f\u00a65\u00fb>\u00cc\u00f2-\u0011\u00e9=\u00bc]\u00a81\u00fe\u00cfsW\u00cb\u001bw]\u00b4\u00ebZ@\u00bbv}\u00f8t`\u00a7\u00e2.\u00af\u0087g\u00dd\u0012\u00ceX\u00b3?/\u0006d\u0013"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[11];
                                    j = new k7();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ec3W?\u00c4VM\u00da:\u00faW\u00ceO>\u00a5\u009b";
                                 k = "\u00ec3W?\u00c4VM\u00da:\u00faW\u00ceO>\u00a5\u009b".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u007f\u0093{\u00e0\u00d7k\u000ba\u00d4\u00abm\u00c0\u00b1\u00b0\f\u00bfk\u00cck\u0092\u0012#\u001fz Z\u008d\u00e7\u0084$h\u00aa!\u00d2\u00dfCoA}\u00aeu\u00d9]\u00e2~\u0013\u0005\u00cd\u0003\u0084Q\u009e\u00d3C\u008e\no";
                  k1 = "\u007f\u0093{\u00e0\u00d7k\u000ba\u00d4\u00abm\u00c0\u00b1\u00b0\f\u00bfk\u00cck\u0092\u0012#\u001fz Z\u008d\u00e7\u0084$h\u00aa!\u00d2\u00dfCoA}\u00aeu\u00d9]\u00e2~\u0013\u0005\u00cd\u0003\u0084Q\u009e\u00d3C\u008e\no"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void D(boolean var0) {
      h = var0;
   }

   public static boolean N() {
      return h;
   }

   public static boolean q() {
      boolean flag = N();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1584;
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
            throw new RuntimeException("su/catlean/k7", exception);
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
         throw new RuntimeException("su/catlean/k7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15351;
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
            throw new RuntimeException("su/catlean/k7", exception);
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
         throw new RuntimeException("su/catlean/k7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
