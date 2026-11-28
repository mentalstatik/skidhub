package su.catlean.render;

import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.event.GofraState;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.FrameBufferEvent;
import su.catlean.mixin.accessors.GameRendererAccessor;

public final class dz {
   @NotNull
   public static final dz i;
   private static boolean R;
   @Nullable
   private static MainTarget T;
   private static final long a = xf.a(9185235015440865740L, -8360741354726935498L, MethodHandles.lookup().lookupClass()).a(156701899379803L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private dz() {
   }

   @Nullable
   public final MainTarget j() {
      return T;
   }

   public final void U(@Nullable MainTarget var1) {
      T = var1;
   }

   public final void o(@NotNull PoseStack var1, short var2, @NotNull Entity var3, long var4) {
      long ix = ((long)var2 << 48 | var4 << 16 >>> 16) ^ a;
      long j = ix ^ 2114243081259L;
      int k = (int)((ix ^ 123346187941145L) >>> 56);
      long l = (ix ^ 123346187941145L) << 8 >>> 8;
      long i1 = ix ^ 8720660484123L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(17217, 4757443143556245856L ^ ix));
      Intrinsics.checkNotNullParameter(var3, a<"d">(10977, 8597053183134482633L ^ ix));
      Camera camera1 = lz.B(j).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, a<"d">(26307, 5046090194846911737L ^ ix));
      Camera camera = camera1;
      this.A(i1);
      double d0 = h3.M.I((byte)k, l);
      String[] astring1 = xm.a<"m">(2408231437486055664L, ix);
      double d1 = Mth.lerp(d0, var3.xOld, var3.getX()) - camera.position().x;
      double d2 = Mth.lerp(d0, var3.yOld, var3.getY()) - camera.position().y;
      double d3 = Mth.lerp(d0, var3.zOld, var3.getZ()) - camera.position().z;
      R = true;
      String[] astring = astring1;
      camera1 = (Camera)lz.B(j).options.entityShadows().get();
      Intrinsics.checkNotNullExpressionValue(camera1, a<"d">(17644, 649263145605148355L ^ ix));
      boolean flag = (Boolean)camera1;
      lz.B(j).options.entityShadows().set(false);
      RenderSystem.backupProjectionMatrix();
      RenderSystem.setProjectionMatrix(q6.B.N().getBuffer(h3.M.E()), RenderSystem.getProjectionType());
      GofraState.INSTANCE.setModifyBuffer(true);
      EntityRenderState entityrenderstate1 = lz.B(j).getEntityRenderDispatcher().getRenderer(var3).createRenderState(var3, h3.M.I((byte)k, l));
      Intrinsics.checkNotNullExpressionValue(entityrenderstate1, a<"d">(32481, 6105154387470882010L ^ ix));
      EntityRenderState entityrenderstate = entityrenderstate1;
      SubmitNodeStorage submitnodestorage = new SubmitNodeStorage();
      GameRenderer gamerenderer = lz.B(j).gameRenderer;
      Intrinsics.checkNotNull(gamerenderer, a<"d">(25679, 8000156983396011632L ^ ix));
      CameraRenderState camerarenderstate1 = ((GameRendererAccessor)gamerenderer).catlean$getGameRenderState().levelRenderState.cameraRenderState;
      Intrinsics.checkNotNullExpressionValue(camerarenderstate1, a<"d">(29565, 603260475174721876L ^ ix));
      CameraRenderState camerarenderstate = camerarenderstate1;
      lz.B(j).getEntityRenderDispatcher().submit(entityrenderstate, camerarenderstate, d1, d2, d3, var1, (SubmitNodeCollector)submitnodestorage);
      lz.B(j).gameRenderer.featureRenderDispatcher().renderAllFeatures(submitnodestorage);
      GofraState.INSTANCE.setModifyBuffer(false);
      lz.B(j).options.entityShadows().set(flag);
      RenderSystem.restoreProjectionMatrix();
      R = false;
      if (astring == null) {
         int j1 = xm.a<"m">(2393534730689994365L, ix);
         xm.a<"m">(++j1, 2393680789099620396L, ix);
      }
   }

   public final void Q(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dz.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/dz.txt]
   public final void v(@NotNull PoseStack var1, int var2, @NotNull Entity var3, char var4, float var5, char var6) {
      long ix = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long j = ix ^ 48506929030860L;
      long k = ix ^ 14377850062020L;
      long l = ix ^ 67335618357706L;
      long i1 = ix ^ 118981170740383L;
      int j1 = (int)((ix ^ 103213990963198L) >>> 56);
      long k1 = (ix ^ 103213990963198L) << 8 >>> 8;
      long l1 = ix ^ 1740556835909L;
      int i2 = (int)((ix ^ 63236724400098L) >>> 32);
      long j2 = (ix ^ 63236724400098L) << 32 >>> 32;
      long k2 = ix ^ 31051271735791L;
      long l2 = ix ^ 44096157114133L;
      long i3 = ix ^ 36350068744811L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(5496, 1631592355103206840L ^ ix));
      Intrinsics.checkNotNullParameter(var3, a<"d">(24387, 6583882111541192591L ^ ix));
      Camera camera1 = lz.B(j).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, a<"d">(2007, 8547386877744611093L ^ ix));
      Camera camera = camera1;
      GpuTextureView gputextureview1 = lz.B(j).getTextureManager().getTexture(hh.S()).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"d">(25949, 119184091445075331L ^ ix));
      GpuTextureView gputextureview = gputextureview1;
      double d0 = sf.q.v(var3.xo, var3.getX(), h3.M.I((byte)j1, k1)) - camera.position().x;
      double d1 = sf.q.v(var3.yo, var3.getY(), h3.M.I((byte)j1, k1)) - camera.position().y;
      double d2 = sf.q.v(var3.zo, var3.getZ(), h3.M.I((byte)j1, k1)) - camera.position().z;
      double d3 = sf.q.v(var3.tickCount - 1.0, var3.tickCount, h3.M.I((byte)j1, k1));
      String[] astring1 = xm.a<"m">(3714603595459195415L, ix);
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"d">(30148, 5956289653518470415L ^ ix));
      wg wg = new wg(vertexformat, b<"n">(23657, 6255067328871328284L ^ ix), false, 4, l1, null);
      String[] astring = astring1;
      boolean flag = lz.l(k).hasLineOfSight(var3);
      int j3 = 0;

      while (true) {
         if (j3 < 3) {
            if (astring == null) {
               break;
            }

            int k3 = 0;

            label60: {
               label59:
               while (true) {
                  if (k3 < b<"n">(29454, 8528962568970716529L ^ ix)) {
                     double d4 = Math.toRadians(
                        ((k3 / 1.5F + d3) * b<"n">(29779, 1501475411787629097L ^ ix) + j3 * b<"n">(25706, 1299396101622354456L ^ ix))
                           % b<"n">(17478, 3647884552794927677L ^ ix)
                     );
                     double d5 = Math.sin(Math.toRadians(d3 * 2.5F + k3 * (j3 + 1)) * 3.0F) / 1.8F;
                     float fx = (float)k3 / b<"n">(28650, 6493438394540022164L ^ ix);
                     PoseStack posestack = new PoseStack();
                     posestack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(camera.xRot()));
                     posestack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(camera.yRot() + 180.0F));
                     posestack.translate(d0 + Math.cos(d4) * var3.getBbWidth(), d1 + 1 + d5, d2 + Math.sin(d4) * var3.getBbWidth());
                     posestack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(-camera.yRot()));
                     posestack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(camera.xRot()));
                     Matrix4f matrix4f1 = posestack.last().pose();
                     Intrinsics.checkNotNullExpressionValue(matrix4f1, a<"d">(19700, 8680826929741640759L ^ ix));
                     Matrix4f matrix4f = matrix4f1;
                     Color color = sf.q.x(l, zo.p.P((int)(b<"n">(10808, 3808687170348424256L ^ ix) * fx), l2), fx * var5);
                     float f1 = (float)Math.max((double)(0.24F * fx), 0.2);
                     v0 v0 = v0.FIREFLY;

                     try {
                        wg.U(matrix4f, -f1, i2, f1, 0.0F, j2).J(i1, v0.R(), v0.b()).q(color, i3);
                        wg.U(matrix4f, f1, i2, f1, 0.0F, j2).J(i1, v0.A(), v0.b()).q(color, i3);
                        wg.U(matrix4f, f1, i2, -f1, 0.0F, j2).J(i1, v0.A(), v0.N()).q(color, i3);
                        wg.U(matrix4f, -f1, i2, -f1, 0.0F, j2).J(i1, v0.R(), v0.N()).q(color, i3);
                        k3++;
                     } catch (NumberFormatException numberformatexception) {
                        throw xm.a<"m">(numberformatexception, 3684511777158764039L, ix);
                     }

                     do {
                        try {
                           astring2 = astring;
                           if (var4 < 0) {
                              break label60;
                           }

                           if (astring == null) {
                              break label59;
                           }

                           if (astring != null) {
                              continue label59;
                           }
                        } catch (NumberFormatException numberformatexception2) {
                           throw xm.a<"m">(numberformatexception2, 3684511777158764039L, ix);
                        }
                     } while (var4 <= 0);
                  }

                  j3++;
                  break;
               }

               astring2 = astring;
            }

            if (astring2 != null) {
               continue;
            }
         }

         var1.pushPose();
         var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees(-camera.yRot() + 180.0F));
         var1.mulPose((Quaternionfc)Axis.XP.rotationDegrees(-camera.xRot()));
         if (var4 > 0) {
         }
         break;
      }

      RenderPipeline renderpipeline;
      label38: {
         try {
            wgx = wg;
            if (flag) {
               renderpipeline = l0.f.Y();
               break label38;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 3684511777158764039L, ix);
         }

         renderpipeline = l0.f.r();
      }

      wg.P(
         wgx,
         renderpipeline,
         null,
         null,
         var1.last().pose(),
         null,
         MapsKt.mapOf(TuplesKt.to(a<"d">(24883, 2280615705024895478L ^ ix), gputextureview)),
         null,
         b<"n">(21776, 4534908036537377636L ^ ix),
         null,
         k2
      );
      var1.popPose();
   }

   public static void P(dz var0, PoseStack var1, Entity var2, float var3, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      long l = var5 ^ 10163469964456L;
      int ix = (int)((var5 ^ 10163469964456L) >>> 32);
      int j = (int)((var5 ^ 10163469964456L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      if ((var4 & 4) != 0) {
         var3 = 1.0F;
      }

      var0.v(var1, ix, var2, (char)j, var3, (char)k);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/dz.txt]
   public final void h(@NotNull PoseStack var1, @NotNull Entity var2, long var3, float var5) {
      var3 = a ^ var3;
      long ix = var3 ^ 135143879601528L;
      long j = var3 ^ 101051420938096L;
      long k = var3 ^ 118513435222654L;
      long l = var3 ^ 64605749737259L;
      int i1 = (int)((var3 ^ 12279947832394L) >>> 56);
      long j1 = (var3 ^ 12279947832394L) << 8 >>> 8;
      long k1 = var3 ^ 96074222819313L;
      int l1 = (int)((var3 ^ 122557811872854L) >>> 32);
      long i2 = (var3 ^ 122557811872854L) << 32 >>> 32;
      long j2 = var3 ^ 82231253811803L;
      long k2 = var3 ^ 139563543434401L;
      long l2 = var3 ^ 131920663325151L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(22437, 2762003375043339472L ^ var3));
      String[] astring1 = xm.a<"m">(-560492827191920221L, var3);
      Intrinsics.checkNotNullParameter(var2, a<"d">(24387, 6583966961781173307L ^ var3));
      Camera camera1 = lz.B(ix).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, a<"d">(2007, 8547337175235343521L ^ var3));
      Camera camera = camera1;
      GpuTextureView gputextureview1 = lz.B(ix).getTextureManager().getTexture(hh.S()).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"d">(23015, 911908720538905241L ^ var3));
      GpuTextureView gputextureview = gputextureview1;
      double d0 = sf.q.v(var2.xo, var2.getX(), h3.M.I((byte)i1, j1)) - camera.position().x;
      double d1 = sf.q.v(var2.yo, var2.getY(), h3.M.I((byte)i1, j1)) - camera.position().y;
      double d2 = sf.q.v(var2.zo, var2.getZ(), h3.M.I((byte)i1, j1)) - camera.position().z;
      double d3 = sf.q.v(var2.tickCount - 1.0, var2.tickCount, h3.M.I((byte)i1, j1));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"d">(21707, 2016588159271626678L ^ var3));
      wg wg = new wg(vertexformat, b<"n">(24868, 4830661114022665449L ^ var3), false, 4, k1, null);
      boolean flag = lz.l(j).hasLineOfSight(var2);
      int i3 = b<"n">(10877, 6755764710808639412L ^ var3);
      String[] astring = astring1;
      int j3 = 0;

      while (true) {
         if (j3 < b<"n">(21202, 8159833232391548689L ^ var3)) {
            if (astring == null) {
               break;
            }

            int k3 = 0;

            label74: {
               label73:
               while (true) {
                  if (k3 < i3) {
                     double d4 = (double)k3 / i3 * (Math.PI * 2);
                     double d5 = Math.cos(d4) * var2.getBbWidth();
                     double d6 = Math.sin(d4) * var2.getBbWidth();
                     double d7 = Math.sin(Math.toRadians((d3 - j3 / 2.0F) * 2.5F) * 3.0F) / 1.2F;
                     float fx = (float)k3 / (i3 + 1);
                     PoseStack posestack = new PoseStack();
                     posestack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(camera.xRot()));
                     posestack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(camera.yRot() + 180.0F));
                     posestack.translate(d0 + d5, d1 + 1 + d7, d2 + d6);
                     posestack.mulPose((Quaternionfc)Axis.YP.rotationDegrees(-camera.yRot()));
                     posestack.mulPose((Quaternionfc)Axis.XP.rotationDegrees(camera.xRot()));
                     Matrix4f matrix4f1 = posestack.last().pose();
                     Intrinsics.checkNotNullExpressionValue(matrix4f1, a<"d">(27832, 6964503194687627201L ^ var3));
                     Matrix4f matrix4f = matrix4f1;
                     Color color = sf.q.x(k, zo.p.P((int)(b<"n">(5334, 3313287516034820372L ^ var3) * fx), k2), var5 / (j3 + 1));
                     float f1 = 0.12F;
                     v0 v0 = v0.FIREFLY;

                     try {
                        wg.U(matrix4f, -f1, l1, f1, 0.0F, i2).J(l, v0.R(), v0.b()).q(color, l2);
                        wg.U(matrix4f, f1, l1, f1, 0.0F, i2).J(l, v0.A(), v0.b()).q(color, l2);
                        wg.U(matrix4f, f1, l1, -f1, 0.0F, i2).J(l, v0.A(), v0.N()).q(color, l2);
                        wg.U(matrix4f, -f1, l1, -f1, 0.0F, i2).J(l, v0.R(), v0.N()).q(color, l2);
                        k3++;
                     } catch (NumberFormatException numberformatexception) {
                        throw xm.a<"m">(numberformatexception, -534146026288489037L, var3);
                     }

                     do {
                        try {
                           astring1 = astring;
                           if (var3 < 0L) {
                              break label74;
                           }

                           if (astring == null) {
                              break label73;
                           }

                           if (astring != null) {
                              continue label73;
                           }
                        } catch (NumberFormatException numberformatexception3) {
                           throw xm.a<"m">(numberformatexception3, -534146026288489037L, var3);
                        }
                     } while (var3 < 0L);
                  }

                  j3++;
                  break;
               }

               astring1 = astring;
            }

            if (astring1 != null) {
               continue;
            }
         }

         var1.pushPose();
         var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees(-camera.yRot() + 180.0F));
         var1.mulPose((Quaternionfc)Axis.XP.rotationDegrees(-camera.xRot()));
         if (var3 >= 0L) {
         }
         break;
      }

      label52: {
         try {
            wgx = wg;
            if (flag) {
               renderpipeline = l0.f.Y();
               break label52;
            }
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -534146026288489037L, var3);
         }

         renderpipeline = l0.f.r();
      }

      try {
         wg.P(
            wgx,
            renderpipeline,
            null,
            null,
            var1.last().pose(),
            null,
            MapsKt.mapOf(TuplesKt.to(a<"d">(31304, 2454200425868806435L ^ var3), gputextureview)),
            null,
            b<"n">(23054, 194314622279067590L ^ var3),
            null,
            j2
         );
         var1.popPose();
         int l3 = xm.a<"m">(-548049225476438226L, var3);
         if (var3 >= 0L) {
            if (l3 == 0) {
               return;
            }

            l3 = 5;
         }

         xm.a<"m">(new String[l3], -537267164359877451L, var3);
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, -534146026288489037L, var3);
      }
   }

   public static void L(dz var0, PoseStack var1, Entity var2, float var3, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      long ix = var5 ^ 31921111528638L;
      if ((var4 & 4) != 0) {
         var3 = 1.0F;
      }

      var0.h(var1, var2, ix, var3);
   }

   private final void A(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dz.txt]
   }

   @Flow
   private final void t(FrameBufferEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dz.txt]
   }

   static {
      long i1 = a ^ 104699140983348L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[21];
      int k1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/dz/2.txt>";
      int l1 = 2125 /* encrypted table #0, raw/blobs/dz/0.txt */;
      char c0 = 16;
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[21];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int j = 0;
                     String s = "\u00c8(\u001bj\u00fdB\u0013\u0089\u0097(f\u00d8FW\u00ae\u00ab\u001d\u0006\t\u0018\u00e3bZ\u00f4/\u009e\u009a<Z\u00daWY\u0090xBFiN'7\u00ect\n\u00e6\u00dc\u0090/\u0095\u00ec\u00f4p\u0010\u00c1>\u0093\u0005I\u0096\u00a9\u001bD&$xO\u00e1[\u00fb\u00f0c5\u00e8\u009a\u00e1V\u00b8s\u00ac\u000f\n]\u0013\u00825R\u008f\u0016\u001e";
                     int k = "\u00c8(\u001bj\u00fdB\u0013\u0089\u0097(f\u00d8FW\u00ae\u00ab\u001d\u0006\t\u0018\u00e3bZ\u00f4/\u009e\u009a<Z\u00daWY\u0090xBFiN'7\u00ect\n\u00e6\u00dc\u0090/\u0095\u00ec\u00f4p\u0010\u00c1>\u0093\u0005I\u0096\u00a9\u001bD&$xO\u00e1[\u00fb\u00f0c5\u00e8\u009a\u00e1V\u00b8s\u00ac\u000f\n]\u0013\u00825R\u008f\u0016\u001e"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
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
                                    f = new Integer[13];
                                    i = new dz();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\t\u00fa\u00f9F\u0012\u0084r\u0016&\u00a2{\u0094v\u00e3o\u000f";
                                 k = "\t\u00fa\u00f9F\u0012\u0084r\u0016&\u00a2{\u0094v\u00e3o\u000f".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/dz/3.txt>";
                  l1 = 744 /* encrypted table #1, raw/blobs/dz/1.txt */;
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18988;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/dz", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/dz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1182;
      if (f[ix] == null) {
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
         long j = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/dz", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = k;
      }

      return f[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/dz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
