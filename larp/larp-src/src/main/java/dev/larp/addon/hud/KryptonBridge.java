package dev.larp.addon.hud;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.imageio.ImageIO;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.AbstractTexture;

public final class KryptonBridge {
   private static final double HEIGHT = 26.0;
   private static final double PAD = 10.0;
   private static final double ICON_SIZE = 18.0;
   private static final double ICON_TRAIL = 14.0;
   private static final double OWN_ICON_SIZE = 24.0;
   private static Boolean available;
   private static Method roundedRect;
   private static Method fillRect;
   private static Field shapes;
   private static Method beginBatch;
   private static Method endBatch;
   private static Method textInit;
   private static Method textHas;
   private static Method textDrawIcon;
   private static Method driverGet;
   private static Method driverBegin;
   private static Method driverEnd;
   private static Method driverWidth;
   private static Method driverDraw;
   private static Constructor<?> colorCtor;
   private static Method colorPacked;
   private static Method screenSpace;
   private static Method worldSpace;
   private static Method precompileAll;
   private static Method fullscreenInit;
   private static Method[] uniformClears;
   private static Class<?> hudModuleClass;
   private static Constructor<?> iconTextureCtor;
   private static Method iconUpload;
   private static Constructor<?> iconUvCtor;
   private static Field uvU0;
   private static Field uvV0;
   private static Field uvU1;
   private static Field uvV1;
   private static Field textured;
   private static Method beginMeshes;
   private static Method isBatching;
   private static Method texturedQuad;
   private static Method drawWithTexture;
   private static Object logo;
   private static Object logoUv;
   private static boolean logoFailed;
   private static boolean bootstrapped;
   private static volatile boolean broken;

   private KryptonBridge() {
   }

   private static boolean resolve() {
      try {
         Class var17 = Class.forName("com.krypton.theme.gui.Animations");
         Class var20 = Class.forName("com.krypton.theme.util.Text");
         Class var23 = Class.forName("com.krypton.theme.gui.TextDriver");
         Class var26 = Class.forName("com.krypton.theme.util.Color");
         Class var29 = Class.forName("com.krypton.theme.util.Renderer3D");
         Class var10000 = Class.forName("com.krypton.theme.render.Pipelines");
         Class var35 = Class.forName("com.krypton.theme.render.FullscreenQuad");
         Class[] var184 = new Class[7];
         var184[0] = DrawContext.class;
         var184[1] = var26;
         Class var344 = double.class;
         var184[2] = var344;
         Class var345 = double.class;
         var184[3] = var345;
         Class var346 = double.class;
         var184[4] = var346;
         Class var347 = double.class;
         var184[5] = var347;
         Class var348 = double.class;
         var184[6] = var348;
         roundedRect = var17.getMethod("roundedRect", var184);
         Class[] var187 = new Class[5];
         Class var349 = double.class;
         var187[0] = var349;
         Class var350 = double.class;
         var187[1] = var350;
         Class var351 = double.class;
         var187[2] = var351;
         Class var352 = double.class;
         var187[3] = var352;
         Class var353 = int.class;
         var187[4] = var353;
         fillRect = var17.getMethod("fillRect", var187);
         shapes = var17.getField("SHAPES");
         Class[] var191 = new Class[0];
         beginBatch = var17.getMethod("beginBatch", var191);
         Class[] var194 = new Class[0];
         endBatch = var17.getMethod("endBatch", var194);
         Class[] var197 = new Class[0];
         textInit = var20.getMethod("init", var197);
         Class[] var200 = new Class[]{String.class};
         textHas = var20.getMethod("has", var200);
         Class[] var203 = new Class[5];
         var203[0] = String.class;
         Class var356 = double.class;
         var203[1] = var356;
         Class var357 = double.class;
         var203[2] = var357;
         Class var358 = double.class;
         var203[3] = var358;
         var203[4] = var26;
         textDrawIcon = var20.getMethod("drawIcon", var203);
         Class[] var206 = new Class[0];
         driverGet = var23.getMethod("get", var206);
         Class[] var209 = new Class[3];
         Class var360 = double.class;
         var209[0] = var360;
         Class var361 = boolean.class;
         var209[1] = var361;
         Class var362 = boolean.class;
         var209[2] = var362;
         driverBegin = var23.getMethod("begin", var209);
         Class[] var212 = new Class[0];
         driverEnd = var23.getMethod("end", var212);
         Class[] var215 = new Class[]{String.class};
         driverWidth = var23.getMethod("width", var215);
         Class[] var218 = new Class[5];
         var218[0] = String.class;
         Class var365 = double.class;
         var218[1] = var365;
         Class var366 = double.class;
         var218[2] = var366;
         var218[3] = var26;
         Class var368 = boolean.class;
         var218[4] = var368;
         driverDraw = var23.getMethod("draw", var218);
         Class[] var145 = new Class[4];
         Class var311 = int.class;
         var145[0] = var311;
         Class var312 = int.class;
         var145[1] = var312;
         Class var313 = int.class;
         var145[2] = var313;
         Class var314 = int.class;
         var145[3] = var314;
         colorCtor = var26.getConstructor(var145);
         Class[] var221 = new Class[0];
         colorPacked = var26.getMethod("packed", var221);
         Class[] var224 = new Class[0];
         screenSpace = var29.getMethod("screenSpace", var224);
         Class[] var227 = new Class[0];
         worldSpace = var29.getMethod("worldSpace", var227);
         Class[] var230 = new Class[0];
         precompileAll = var10000.getMethod("precompileAll", var230);
         Class[] var233 = new Class[0];
         fullscreenInit = var35.getMethod("init", var233);
         Method[] var75 = new Method[4];
         var10000 = Class.forName("com.krypton.theme.render.MeshUniforms");
         Class[] var371 = new Class[0];
         Method var265 = var10000.getMethod("clear", var371);
         var75[0] = var265;
         var10000 = Class.forName("com.krypton.theme.render.BlurUniforms");
         Class[] var374 = new Class[0];
         Method var269 = var10000.getMethod("clear", var374);
         var75[1] = var269;
         var10000 = Class.forName("com.krypton.theme.render.GlassUniforms");
         Class[] var377 = new Class[0];
         Method var273 = var10000.getMethod("clear", var377);
         var75[2] = var273;
         var10000 = Class.forName("com.krypton.theme.render.BlurSampleUniforms");
         Class[] var380 = new Class[0];
         Method var277 = var10000.getMethod("clear", var380);
         var75[3] = var277;
         uniformClears = var75;
         hudModuleClass = Class.forName("com.krypton.theme.modules.render.Hud");
         Class var81 = Class.forName("com.krypton.theme.util.IconTexture");
         Class var84 = Class.forName("com.krypton.theme.util.IconUv");
         Class[] var160 = new Class[5];
         Class var327 = int.class;
         var160[0] = var327;
         Class var328 = int.class;
         var160[1] = var328;
         var160[2] = TextureFormat.class;
         var160[3] = FilterMode.class;
         var160[4] = FilterMode.class;
         iconTextureCtor = var81.getConstructor(var160);
         Class[] var240 = new Class[]{byte[].class};
         iconUpload = var81.getMethod("upload", var240);
         Class[] var164 = new Class[2];
         Class var333 = double.class;
         var164[0] = var333;
         Class var334 = double.class;
         var164[1] = var334;
         iconUvCtor = var84.getConstructor(var164);
         uvU0 = var84.getField("u0");
         uvV0 = var84.getField("v0");
         uvU1 = var84.getField("u1");
         uvV1 = var84.getField("v1");
         textured = var17.getField("TEXTURED");
         Class[] var248 = new Class[0];
         beginMeshes = var17.getMethod("beginMeshes", var248);
         Class[] var251 = new Class[0];
         isBatching = var17.getMethod("isBatching", var251);
         Class[] var254 = new Class[6];
         Class var382 = double.class;
         var254[0] = var382;
         Class var383 = double.class;
         var254[1] = var383;
         Class var384 = double.class;
         var254[2] = var384;
         Class var385 = double.class;
         var254[3] = var385;
         var254[4] = var84;
         var254[5] = var26;
         texturedQuad = var17.getMethod("texturedQuad", var254);
         Class[] var257 = new Class[]{GpuTextureView.class, GpuSampler.class};
         drawWithTexture = var17.getMethod("drawWithTexture", var257);
         return true;
      } catch (Throwable var74) {
         return false;
      }
   }

   private static void bootstrap() throws Exception {
      try {
         Method var10000 = precompileAll;
         Object[] var30 = new Object[0];
         var10000.invoke(null, var30);
      } catch (Throwable var7) {
         return;
      }

      if (!bootstrapped) {
         bootstrapped = true;

         try {
            Method var89 = fullscreenInit;
            Object[] var32 = new Object[0];
            var89.invoke(null, var32);
         } catch (Throwable var6) {
         }
      }

      if (!kryptonHudRunning()) {
         for (Method var20 : uniformClears) {
            try {
               Object[] var34 = new Object[0];
               var20.invoke(null, var34);
            } catch (Throwable var5) {
            }
         }
      }
   }

   public static synchronized boolean available() {
      if (available != null) {
         return available;
      } else {
         available = resolve();
         return available;
      }
   }

   public static double draw(DrawContext var0, String var1, double var2, double var4, int var6, int var7, int var8, int var9, double var10) {
      if (!available()) {
         return 0.0;
      } else {
         double var23 = 0.0;

         try {
            bootstrap();
            Method var10000 = driverGet;
            Object[] var186 = new Object[0];
            Object var55 = var10000.invoke(null, var186);
            Object var57 = shapes.get(null);
            Constructor var542 = colorCtor;
            Object[] var164 = new Object[]{8, 18, 60, 191};
            Object var59 = var542.newInstance(var164);
            Constructor var543 = colorCtor;
            Object[] var166 = new Object[]{var6, var7, var8, var9};
            Object var61 = var543.newInstance(var166);
            Constructor var544 = colorCtor;
            Object[] var168 = new Object[4];
            Integer var295 = var6 * 9 / 10;
            var168[0] = var295;
            Integer var299 = var7 * 9 / 10;
            var168[1] = var299;
            Integer var303 = var8 * 9 / 10;
            var168[2] = var303;
            var168[3] = 90;
            Object var63 = var544.newInstance(var168);
            var10000 = colorPacked;
            Object[] var188 = new Object[0];
            int var67 = (Integer)var10000.invoke(var63, var188);
            var10000 = screenSpace;
            Object[] var190 = new Object[0];
            var10000.invoke(null, var190);
            var10000 = driverBegin;
            Object[] var192 = new Object[]{var10, false, false};
            var10000.invoke(var55, var192);
            var10000 = beginBatch;
            Object[] var194 = new Object[0];
            var10000.invoke(var57, var194);

            try {
               boolean var74 = logoReady();
               boolean var77;
               if (!var74 && !kryptonGlyph()) {
                  var77 = false;
               } else {
                  var77 = true;
               }

               double var160;
               if (var74) {
                  var160 = 24.0;
               } else {
                  var160 = 18.0;
               }

               double var158;
               if (var77) {
                  var158 = var160 + 14.0;
               } else {
                  var158 = 0.0;
               }

               Method var554 = driverWidth;
               Object[] var198 = new Object[]{var1};
               double var37 = (Double)var554.invoke(var55, var198);
               double var39 = (10.0 + var158 + 10.0) * var10 + (int)var37;
               double var41 = 26.0 * var10;
               var23 = var39;
               var10000 = roundedRect;
               Object[] var213 = new Object[]{var0, var59, var2, var4, null, null, null};
               Double var375 = var2 + var39;
               var213[4] = var375;
               Double var380 = var4 + var41;
               var213[5] = var380;
               var213[6] = 0.0;
               var10000.invoke(null, var213);
               double var216 = 10.0 * var10;
               double var43 = var2 + var216;
               double var220 = 13.0 * var10;
               double var45 = var4 + var220;
               if (var77) {
                  if (var74) {
                     double var228 = (26.0 - var160) / 2.0 * var10;
                     double var275 = var4 + var228;
                     double var386 = var160 * var10;
                     drawLogo(var57, var43, var275, var386, var61);
                  } else {
                     double var550 = var45 - 9.0 * var10 - 1.0;
                     Method var156 = textDrawIcon;
                     Object[] var263 = new Object[5];
                     var263[0] = "client";
                     Double var444 = var43;
                     var263[1] = var444;
                     Double var447 = var550;
                     var263[2] = var447;
                     Double var452 = var160 * var10;
                     var263[3] = var452;
                     var263[4] = var61;
                     var156.invoke(null, var263);
                  }

                  double var486 = var43 + (var160 + 5.0) * var10;
                  var10000 = fillRect;
                  Object[] var237 = new Object[5];
                  Double var393 = (double)((int)var486);
                  var237[0] = var393;
                  double var461 = 4.0 * var10;
                  Double var401 = (double)((int)(var4 + var461));
                  var237[1] = var401;
                  Double var409 = (double)((int)(var486 + 2.0 * var10));
                  var237[2] = var409;
                  Double var419 = (double)((int)(var4 + var41 - 4.0 * var10));
                  var237[3] = var419;
                  Integer var421 = var67;
                  var237[4] = var421;
                  var10000.invoke(null, var237);
                  var43 = var486 + 7.0 * var10;
               }

               var10000 = driverDraw;
               Object[] var243 = new Object[5];
               var243[0] = var1;
               Double var428 = (double)((int)var43);
               var243[1] = var428;
               Double var436 = (double)((int)(var45 - 8.0 * var10));
               var243[2] = var436;
               var243[3] = var61;
               var243[4] = false;
               var10000.invoke(var55, var243);
            } catch (Throwable var70) {
               endBatch.invoke(var57);
               driverEnd.invoke(var55);
               Method var10001 = worldSpace;
               Object[] var255 = new Object[0];
               var10001.invoke(null, var255);
               throw var70;
            }

            endBatch.invoke(var57);
            driverEnd.invoke(var55);
            var10000 = worldSpace;
            Object[] var249 = new Object[0];
            var10000.invoke(null, var249);
         } catch (Throwable var71) {
            broken = true;
         }

         return var23;
      }
   }

   public static boolean usable() {
      return available() && !broken;
   }

   private static void drawLogo(Object var0, double var1, double var3, double var5, Object var7) throws Exception {
      Method var10000 = isBatching;
      Object[] var42 = new Object[0];
      boolean var19 = (Boolean)var10000.invoke(var0, var42);
      if (var19) {
         var10000 = endBatch;
         Object[] var44 = new Object[0];
         var10000.invoke(var0, var44);
      }

      Object var24 = textured.get(null);
      var10000 = beginMeshes;
      Object[] var46 = new Object[0];
      var10000.invoke(var24, var46);
      var10000 = texturedQuad;
      Object[] var48 = new Object[]{var1, var3, var5, var5, null, null};
      Object var70 = logoUv;
      var48[4] = var70;
      var48[5] = var7;
      var10000.invoke(var24, var48);
      AbstractTexture var30 = (AbstractTexture)logo;
      var10000 = drawWithTexture;
      Object[] var50 = new Object[2];
      GpuTextureView var73 = var30.getGlTextureView();
      var50[0] = var73;
      GpuSampler var75 = var30.getSampler();
      var50[1] = var75;
      var10000.invoke(var24, var50);
      if (var19) {
         var10000 = beginBatch;
         Object[] var52 = new Object[0];
         var10000.invoke(var0, var52);
      }
   }

   private static boolean logoReady() {
      if (logo != null) {
         return true;
      } else if (logoFailed) {
         return false;
      } else {
         try {
            InputStream var21 = KryptonBridge.class.getResourceAsStream("/assets/larp_addon/textures/larp_icon.png");

            try {
               if (var21 == null) {
                  throw new IOException("/assets/larp_addon/textures/larp_icon.png is not in the jar");
               }

               BufferedImage var24 = ImageIO.read(var21);
               if (var24 == null) {
                  throw new IOException("/assets/larp_addon/textures/larp_icon.png did not decode");
               }

               int var37 = var24.getWidth();
               int var39 = var24.getHeight();
               int[] var41 = var24.getRGB(0, 0, var37, var39, null, 0, var37);
               byte[] var45 = new byte[var37 * var39 * 4];

               for (int var14 = 0; var14 < var41.length; var14++) {
                  int var65 = var41[var14];
                  var45[var14 * 4] = (byte)(var65 >> 16);
                  var45[var14 * 4 + 1] = (byte)(var65 >> 8);
                  var45[var14 * 4 + 2] = (byte)var65;
                  var45[var14 * 4 + 3] = (byte)(var65 >>> 24);
               }

               Constructor var10000 = iconTextureCtor;
               Object[] var81 = new Object[5];
               Integer var147 = var37;
               var81[0] = var147;
               Integer var149 = var39;
               var81[1] = var149;
               var81[2] = TextureFormat.RGBA8;
               var81[3] = FilterMode.LINEAR;
               var81[4] = FilterMode.LINEAR;
               Object var49 = var10000.newInstance(var81);
               Method var213 = iconUpload;
               Object[] var105 = new Object[]{var45};
               var213.invoke(var49, var105);
               var10000 = iconUvCtor;
               Object[] var84 = new Object[]{1.0, 1.0};
               Object var53 = var10000.newInstance(var84);
               uvU0.setDouble(var53, 0.0);
               uvV0.setDouble(var53, 0.0);
               uvU1.setDouble(var53, 1.0);
               uvV1.setDouble(var53, 1.0);
               logoUv = var53;
               logo = var49;
            } catch (Throwable var16) {
               if (var21 != null) {
                  try {
                     var21.close();
                  } catch (Throwable var15) {
                     var16.addSuppressed(var15);
                  }
               }

               throw var16;
            }

            if (var21 == null) {
               return true;
            } else {
               var21.close();
               return true;
            }
         } catch (Throwable var17) {
            logoFailed = true;
            return false;
         }
      }
   }

   public static double height(double var0) {
      return 26.0 * var0;
   }

   private static boolean kryptonHudRunning() {
      try {
         Modules var0 = Modules.get();
         if (var0 == null) {
            return false;
         } else {
            Module var10 = var0.get(hudModuleClass.asSubclass(Module.class));
            return var10 != null && var10.isActive();
         }
      } catch (Throwable var2) {
         return false;
      }
   }

   private static boolean kryptonGlyph() throws Exception {
      Method var10000 = textInit;
      Object[] var12 = new Object[0];
      var10000.invoke(null, var12);
      var10000 = textHas;
      Object[] var14 = new Object[]{"client"};
      return (Boolean)var10000.invoke(null, var14);
   }
}
