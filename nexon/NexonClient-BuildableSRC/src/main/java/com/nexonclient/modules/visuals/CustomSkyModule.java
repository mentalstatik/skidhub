package com.nexonclient.modules.visuals;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.nexonclient.NexonClient;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.SkyGenerator;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.World;

public class CustomSkyModule extends Module {
   private static final Identifier TEXTURE = Identifier.of("nexonclient", "custom_sky");
   private static final String[] PROFILES = new String[]{"Nebula", "Aurora", "Sunset", "Galaxy", "Planet", "Your image"};
   private static final int COLS = 96;
   private static final int ROWS = 48;
   private static final float RADIUS = 50.0F;
   public final ModeSetting profile = this.addSetting(new ModeSetting("Profile", PROFILES, "Nebula"));
   public final ModeSetting resolution = this.addSetting(
      new ModeSetting("Resolution", "How sharp the built-in skies are painted. 4K looks best, 2K uses less memory.", new String[]{"4K", "2K"}, "4K")
   );
   public final ModeSetting show = this.addSetting(
      new ModeSetting("Show", "Always, or only at night (it fades in at sunset and out at sunrise).", new String[]{"Always", "Night only"}, "Always")
   );
   public final SliderSetting brightness = this.addSetting(new SliderSetting("Brightness", 10.0F, 100.0F, 100.0F, 1.0F, "%"));
   public final SliderSetting drift = this.addSetting(new SliderSetting("Drift", "How fast the sky slowly turns. 0 keeps it still.", 0.0F, 5.0F, 0.5F, 0.1F));
   public final SliderSetting turn = this.addSetting(
      new SliderSetting("Turn", "Spins the whole sky around to put the best part where you want it.", 0.0F, 359.0F, 0.0F, 1.0F, " deg")
   );
   public final BooleanSetting below = this.addSetting(
      new BooleanSetting("Sky below horizon", "Mirrors the sky under the horizon, so it's sky all the way round instead of a dark band.", true)
   );
   public final BooleanSetting dimOnRain = this.addSetting(new BooleanSetting("Dim in rain", "Darkens the sky while it rains, like the normal one.", true));
   public final BooleanSetting hideClouds = this.addSetting(
      new BooleanSetting("Hide clouds", "The game draws clouds in front of the sky, so they'd drift across your panorama. Leave this on for a clean sky.", true)
   );
   public final ButtonSetting openFolder = this.addSetting(
      new ButtonSetting("Open sky folder", "Put a 360 panorama (sky.png or sky.jpg, twice as wide as tall) in here.", this::openFolder)
   );
   public final ButtonSetting reload = this.addSetting(new ButtonSetting("Reload image", "Loads your picture again after you change it.", this::reloadImage));
   private static RenderLayer layer;
   private static boolean layerFailed;
   private Immediate buffer;
   private String shown = "";
   private String painting = "";
   private volatile CustomSkyModule.Ready ready;
   private final AtomicInteger job = new AtomicInteger();
   private boolean texture;
   private boolean drawFailed;
   private static volatile boolean drewSky;
   private static CustomSkyModule instance;

   public CustomSkyModule() {
      super("Custom Sky", "VISUALS", "Replaces the sky with a 360 panorama: Nebula, Aurora, Sunset, Galaxy, Planet or your own picture.");
      this.openFolder.visibleWhen(() -> this.profile.is("Your image"));
      this.reload.visibleWhen(() -> this.profile.is("Your image"));
      this.resolution.visibleWhen(() -> !this.profile.is("Your image"));
      WorldRenderEvents.START_MAIN.register(ctx -> this.render());
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   @Override
   public void onTick() {
      super.onTick();
      this.openFolder.poll();
      this.reload.poll();
   }

   private String wanted() {
      return this.profile.is("Your image") ? "image" : this.profile.get() + "@" + this.resolution.get();
   }

   private void tick(MinecraftClient mc) {
      if (mc.getTextureManager() != null) {
         if (!this.isEnabled()) {
            if (this.texture) {
               mc.getTextureManager().destroyTexture(TEXTURE);
               this.texture = false;
            }

            this.shown = "";
            this.painting = "";
            CustomSkyModule.Ready r = this.ready;
            this.ready = null;
            if (r != null && r.image() != null) {
               r.image().close();
            }
         } else {
            CustomSkyModule.Ready r = this.ready;
            if (r != null) {
               this.ready = null;
               if (r.job() != this.job.get()) {
                  if (r.image() != null) {
                     r.image().close();
                  }
               } else if (r.image() == null) {
                  if (this.texture) {
                     mc.getTextureManager().destroyTexture(TEXTURE);
                     this.texture = false;
                  }

                  this.painting = "";
                  this.shown = r.key();
                  Notifications.push("Custom Sky", r.error(), Icons.Type.SUN, -38037, 6000L);
               } else {
                  try {
                     mc.getTextureManager().registerTexture(TEXTURE, new CustomSkyModule.SkyTexture(r.image()));
                     this.texture = true;
                     this.shown = r.key();
                  } catch (RuntimeException var4) {
                     r.image().close();
                     this.shown = r.key();
                     System.out.println("[Nexon Client] Custom Sky: couldn't upload the sky: " + var4);
                  }

                  this.painting = "";
               }
            }

            String want = this.wanted();
            if (!want.equals(this.shown) && !want.equals(this.painting)) {
               this.paint(want);
            }
         }
      }
   }

   private void paint(String key) {
      this.painting = key;
      int id = this.job.incrementAndGet();
      boolean own = key.equals("image");
      String name = this.profile.get();
      int w = this.resolution.is("2K") ? 2048 : 4096;
      Thread t = new Thread(() -> {
         CustomSkyModule.Ready result;
         try {
            if (own) {
               result = loadOwn(id, key);
            } else {
               SkyGenerator.Profile p = SkyGenerator.Profile.valueOf(name.toUpperCase());
               int[] px = SkyGenerator.generate(p, w, w / 2);
               result = new CustomSkyModule.Ready(id, key, toImage(px, w, w / 2), null);
            }
         } catch (Throwable var9) {
            result = new CustomSkyModule.Ready(id, key, null, "Couldn't make the sky: " + var9.getMessage());
         }

         if (id == this.job.get()) {
            this.ready = result;
         } else if (result.image() != null) {
            result.image().close();
         }
      }, "nexon-custom-sky");
      t.setDaemon(true);
      t.setPriority(1);
      t.start();
   }

   private static Path folder() {
      return NexonClient.configDirectory().resolve("skies");
   }

   private static CustomSkyModule.Ready loadOwn(int id, String key) throws Exception {
      Path dir = folder();
      Files.createDirectories(dir);
      File found = null;

      for (String n : new String[]{"sky.png", "sky.jpg", "sky.jpeg", "sky.webp", "sky.bmp"}) {
         File f = dir.resolve(n).toFile();
         if (f.isFile()) {
            found = f;
            break;
         }
      }

      if (found == null) {
         File[] all = dir.toFile().listFiles((d, nx) -> nx.toLowerCase().matches(".*\\.(png|jpe?g|webp|bmp)"));
         if (all != null && all.length > 0) {
            found = all[0];
         }
      }

      if (found == null) {
         return new CustomSkyModule.Ready(id, key, null, "No picture yet. Press 'Open sky folder' and drop a 360 panorama in as sky.png.");
      } else {
         BufferedImage img = ImageIO.read(found);
         if (img == null) {
            return new CustomSkyModule.Ready(id, key, null, found.getName() + " isn't a picture this can read. Use PNG or JPG.");
         } else {
            int w = img.getWidth();
            int h = img.getHeight();
            int[] px = img.getRGB(0, 0, w, h, null, 0, w);
            int step = 1;

            while (w / step > 4096 || h / step > 4096) {
               step++;
            }

            if (step > 1) {
               int nw = w / step;
               int nh = h / step;
               px = shrink(px, w, h, step, nw, nh);
               w = nw;
               h = nh;
            }

            return new CustomSkyModule.Ready(id, key, toImage(px, w, h), null);
         }
      }
   }

   private static int[] shrink(int[] px, int w, int h, int step, int nw, int nh) {
      int[] out = new int[nw * nh];
      int n = step * step;

      for (int y = 0; y < nh; y++) {
         for (int x = 0; x < nw; x++) {
            int r = 0;
            int g = 0;
            int b = 0;

            for (int dy = 0; dy < step; dy++) {
               int row = (y * step + dy) * w + x * step;

               for (int dx = 0; dx < step; dx++) {
                  int c = px[row + dx];
                  r += c >> 16 & 0xFF;
                  g += c >> 8 & 0xFF;
                  b += c & 0xFF;
               }
            }

            out[y * nw + x] = 0xFF000000 | r / n << 16 | g / n << 8 | b / n;
         }
      }

      return out;
   }

   private static NativeImage toImage(int[] px, int w, int h) {
      NativeImage img = new NativeImage(w, h, false);

      for (int y = 0; y < h; y++) {
         int row = y * w;

         for (int x = 0; x < w; x++) {
            img.setColorArgb(x, y, 0xFF000000 | px[row + x]);
         }
      }

      return img;
   }

   private void openFolder() {
      try {
         Path dir = folder();
         Files.createDirectories(dir);
         Util.getOperatingSystem().open(dir);
      } catch (Exception var2) {
         Notifications.push("Custom Sky", "Couldn't open the folder: " + folder(), Icons.Type.FOLDER, -38037, 6000L);
      }
   }

   private void reloadImage() {
      if (this.profile.is("Your image")) {
         this.shown = "";
      }

      this.painting = "";
   }

   private static RenderLayer layer() {
      if (layer == null && !layerFailed) {
         try {
            RenderPipeline pipeline = RenderPipelines.register(
               RenderPipeline.builder()
                  .withLocation(Identifier.of("nexonclient", "pipeline/custom_sky"))
                  .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                  .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                  .withVertexShader("core/position_tex_color")
                  .withFragmentShader("core/position_tex_color")
                  .withSampler("Sampler0")
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
                  .withCull(false)
                  .withDepthWrite(false)
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .build()
            );
            layer = RenderLayer.of("nexonclient_custom_sky", RenderSetup.builder(pipeline).texture("Sampler0", TEXTURE).build());
         } catch (Throwable var1) {
            layerFailed = true;
            System.out.println("[Nexon Client] Custom Sky: couldn't set up drawing: " + var1);
         }
      }

      return layer;
   }

   public static boolean coversClouds() {
      CustomSkyModule m = instance;
      return drewSky && m != null && m.hideClouds.get();
   }

   private void render() {
      drewSky = false;
      instance = this;
      if (this.isEnabled() && this.texture && !this.drawFailed && this.profile.is("Your image") == this.shown.equals("image")) {
         MinecraftClient mc = MinecraftClient.getInstance();
         ClientWorld world = mc.world;
         if (world != null && world.getRegistryKey() == World.OVERWORLD) {
            CameraSubmersionType sub = mc.gameRenderer.getCamera().getSubmersionType();
            if (sub != CameraSubmersionType.LAVA && sub != CameraSubmersionType.POWDER_SNOW) {
               float alpha = this.show.is("Night only") ? night(world.getTimeOfDay() % 24000L) : 1.0F;
               if (!(alpha <= 0.003F)) {
                  float light = this.brightness.getFloat() / 100.0F;
                  if (this.dimOnRain.get()) {
                     light *= 1.0F - world.getRainGradient(1.0F) * 0.45F - world.getThunderGradient(1.0F) * 0.25F;
                  }

                  int gray = Math.round(Math.max(0.0F, Math.min(1.0F, light)) * 255.0F);
                  int color = Math.round(alpha * 255.0F) << 24 | gray << 16 | gray << 8 | gray;
                  RenderLayer l = layer();
                  if (l != null) {
                     try {
                        if (this.buffer == null) {
                           this.buffer = VertexConsumerProvider.immediate(new BufferAllocator(443392));
                        }

                        double seconds = Util.getMeasuringTimeMs() % 86400000L / 1000.0;
                        float shift = (float)((seconds * this.drift.getFloat() * 0.3 + this.turn.getFloat()) / 360.0 % 1.0) + this.baseTurn();
                        VertexConsumer out = this.buffer.getBuffer(l);
                        sphere(out, shift, color, this.below.get());
                        this.buffer.draw();
                        drewSky = alpha >= 0.5F;
                     } catch (Throwable var13) {
                        this.drawFailed = true;
                        System.out.println("[Nexon Client] Custom Sky: drawing failed, sky turned off: " + var13);
                     }
                  }
               }
            }
         }
      }
   }

   private float baseTurn() {
      return this.profile.is("Sunset") ? 0.25F : 0.0F;
   }

   private static float night(long t) {
      if (t < 12000L) {
         return 0.0F;
      } else {
         return t < 18000L ? smooth(12000.0F, 13600.0F, (float)t) : 1.0F - smooth(22300.0F, 23800.0F, (float)t);
      }
   }

   private static float smooth(float a, float b, float v) {
      float x = Math.max(0.0F, Math.min(1.0F, (v - a) / (b - a)));
      return x * x * (3.0F - 2.0F * x);
   }

   private static void sphere(VertexConsumer out, float shift, int color, boolean mirror) {
      for (int j = 0; j < 48; j++) {
         float v0 = j / 48.0F;
         float v1 = (j + 1) / 48.0F;
         float t0 = mirror && v0 > 0.5F ? 1.0F - v0 : v0;
         float t1 = mirror && v1 > 0.5F ? 1.0F - v1 : v1;
         double lat0 = (Math.PI / 2) - v0 * Math.PI;
         double lat1 = (Math.PI / 2) - v1 * Math.PI;
         float y0 = (float)Math.sin(lat0) * 50.0F;
         float y1 = (float)Math.sin(lat1) * 50.0F;
         float r0 = (float)Math.cos(lat0) * 50.0F;
         float r1 = (float)Math.cos(lat1) * 50.0F;

         for (int i = 0; i < 96; i++) {
            float u0 = i / 96.0F;
            float u1 = (i + 1) / 96.0F;
            double lon0 = u0 * Math.PI * 2.0 - Math.PI;
            double lon1 = u1 * Math.PI * 2.0 - Math.PI;
            float s0 = -((float)Math.sin(lon0));
            float c0 = (float)Math.cos(lon0);
            float s1 = -((float)Math.sin(lon1));
            float c1 = (float)Math.cos(lon1);
            float a = u0 - shift;
            float b = u1 - shift;
            out.vertex(s0 * r0, y0, c0 * r0).texture(a, t0).color(color);
            out.vertex(s1 * r0, y0, c1 * r0).texture(b, t0).color(color);
            out.vertex(s1 * r1, y1, c1 * r1).texture(b, t1).color(color);
            out.vertex(s0 * r1, y1, c0 * r1).texture(a, t1).color(color);
         }
      }
   }

   private record Ready(int job, String key, NativeImage image, String error) {
   }

   private static final class SkyTexture extends NativeImageBackedTexture {
      SkyTexture(NativeImage image) {
         super(() -> "nexonclient_custom_sky", image);
         this.sampler = RenderSystem.getSamplerCache().get(AddressMode.REPEAT, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }
}
