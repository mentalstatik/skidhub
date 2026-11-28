package Yuki.lumiclient.render.nanovg;

import Yuki.lumiclient.module.Category;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.nanovg.NSVGImage;
import org.lwjgl.nanovg.NanoSVG;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.system.MemoryUtil;

public final class NVGIcons {
   private static final int RASTER_SIZE = 64;
   private static final Map<String, Integer> ICONS = new HashMap();
   private static boolean loaded;
   private static int brand = -1;

   private NVGIcons() {
   }

   public static int get(Category category) {
      ensureLoaded();
      return (Integer)ICONS.getOrDefault(category.getIconId(), -1);
   }

   public static int brand() {
      ensureLoaded();
      return brand;
   }

   private static void ensureLoaded() {
      if (!loaded) {
         loaded = true;

         for(Category category : Category.values()) {
            int handle = loadSvg("assets/lumiclient/icons/" + category.getIconId() + ".svg");
            if (handle > 0) {
               ICONS.put(category.getIconId(), handle);
            }
         }

         brand = loadSvg("assets/lumiclient/icons/brand.svg");
      }

   }

   private static int loadSvg(String resourcePath) {
      long ctx = NVGRenderer.get().ctx();

      try {
         InputStream in = NVGIcons.class.getClassLoader().getResourceAsStream(resourcePath);

         byte var23;
         label200: {
            byte var24;
            label201: {
               int var12;
               try {
                  if (in == null) {
                     var23 = -1;
                     break label200;
                  }

                  String svg = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                  svg = svg.replaceAll("#[0-9a-fA-F]{6}", "#ffffff").replaceAll("#[0-9a-fA-F]{3}\\b", "#fff").replace("currentColor", "#ffffff").replace("\"black\"", "\"white\"");
                  ByteBuffer svgData = MemoryUtil.memUTF8(svg, true);
                  ByteBuffer units = MemoryUtil.memASCII("px");
                  NSVGImage image = null;
                  long rasterizer = 0L;
                  ByteBuffer pixels = null;

                  try {
                     image = NanoSVG.nsvgParse(svgData, units, 96.0F);
                     if (image == null) {
                        var24 = -1;
                        break label201;
                     }

                     rasterizer = NanoSVG.nsvgCreateRasterizer();
                     float scale = 64.0F / Math.max(image.width(), image.height());
                     pixels = MemoryUtil.memAlloc(16384);
                     NanoSVG.nsvgRasterize(rasterizer, image, 0.0F, 0.0F, scale, pixels, 64, 64, 256);
                     var12 = NanoVG.nvgCreateImageRGBA(ctx, 64, 64, 0, pixels);
                  } finally {
                     if (pixels != null) {
                        MemoryUtil.memFree(pixels);
                     }

                     if (rasterizer != 0L) {
                        NanoSVG.nsvgDeleteRasterizer(rasterizer);
                     }

                     if (image != null) {
                        NanoSVG.nsvgDelete(image);
                     }

                     MemoryUtil.memFree(svgData);
                     MemoryUtil.memFree(units);
                  }
               } catch (Throwable var22) {
                  if (in != null) {
                     try {
                        in.close();
                     } catch (Throwable var18) {
                        var22.addSuppressed(var18);
                     }
                  }

                  throw var22;
               }

               if (in != null) {
                  in.close();
               }

               return var12;
            }

            if (in != null) {
               in.close();
            }

            return var24;
         }

         if (in != null) {
            in.close();
         }

         return var23;
      } catch (Exception var231) {
         return -1;
      }
   }
}
