package dev.larp.addon.util;

import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class GifFrames {
   public final BufferedImage[] frames;
   public final int[] delays;
   public final int totalMs;

   private GifFrames(BufferedImage[] var1, int[] var2, int var3) {
      this.frames = var1;
      this.delays = var2;
      this.totalMs = var3;
   }

   public static GifFrames read(File var0) throws IOException {
      Iterator var32 = ImageIO.getImageReadersByFormatName("gif");
      if (!var32.hasNext()) {
         throw new IOException("no gif reader available");
      } else {
         ImageReader var38 = (ImageReader)var32.next();

         GifFrames var116;
         try (ImageInputStream var40 = ImageIO.createImageInputStream(var0)) {
            if (var40 == null) {
               String var184 = String.valueOf(var0);
               String var185 = "could not open " + var184;
               throw new IOException(var185);
            }

            var38.setInput(var40, false, false);
            int var44 = var38.getNumImages(true);
            if (var44 <= 0) {
               throw new IOException("gif has no frames");
            }

            int[] var57 = logicalScreen(var38, var44);
            int var59 = var57[0];
            int var61 = var57[1];
            BufferedImage[] var63 = new BufferedImage[var44];
            int[] var65 = new int[var44];
            int var16 = 0;
            BufferedImage var17 = new BufferedImage(var59, var61, 2);
            Graphics2D var18 = var17.createGraphics();

            for (int var19 = 0; var19 < var44; var19++) {
               BufferedImage var73 = var38.read(var19);
               Element var76 = child(var38.getImageMetadata(var19), "ImageDescriptor");
               Element var79 = child(var38.getImageMetadata(var19), "GraphicControlExtension");
               int var81 = attr(var76, "imageLeftPosition", 0);
               int var83 = attr(var76, "imageTopPosition", 0);
               String var122;
               if (var79 == null) {
                  var122 = "none";
               } else {
                  var122 = var79.getAttribute("disposalMethod");
               }

               int var26 = attr(var79, "delayTime", 0) * 10;
               if (var26 < 20) {
                  var26 = 100;
               }

               var65[var19] = var26;
               var16 += var26;
               BufferedImage var98;
               if ("restoreToPrevious".equals(var122)) {
                  var98 = copy(var17);
               } else {
                  var98 = null;
               }

               var18.drawImage(var73, var81, var83, null);
               var63[var19] = copy(var17);
               if ("restoreToBackgroundColor".equals(var122)) {
                  var18.setComposite(AlphaComposite.Clear);
                  var18.fillRect(var81, var83, var73.getWidth(), var73.getHeight());
                  var18.setComposite(AlphaComposite.SrcOver);
               } else if (var98 != null) {
                  var18.dispose();
                  var17 = var98;
                  var18 = var98.createGraphics();
               }
            }

            var18.dispose();
            int var200 = Math.max(var16, 20);
            var116 = new GifFrames(var63, var65, var200);
         } catch (Throwable var25) {
            var38.dispose();
            throw var25;
         }

         var38.dispose();
         return var116;
      }
   }

   private static BufferedImage copy(BufferedImage var0) {
      int var14 = var0.getWidth();
      int var16 = var0.getHeight();
      BufferedImage var1 = new BufferedImage(var14, var16, 2);
      Graphics2D var8 = var1.createGraphics();
      var8.drawImage(var0, 0, 0, null);
      var8.dispose();
      return var1;
   }

   private static Element child(IIOMetadata var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         String var27 = var0.getNativeMetadataFormatName();
         NodeList var13 = var0.getAsTree(var27).getChildNodes();

         for (int var6 = 0; var6 < var13.getLength(); var6++) {
            Node var18 = var13.item(var6);
            if (var18.getNodeName().equals(var1) && var18 instanceof Element) {
               return (Element)var18;
            }
         }

         return null;
      }
   }

   private static int attr(Element var0, String var1, int var2) {
      if (var0 == null) {
         return var2;
      } else {
         String var9 = var0.getAttribute(var1);
         if (var9 != null && !var9.isEmpty()) {
            try {
               return Integer.parseInt(var9);
            } catch (NumberFormatException var5) {
               return var2;
            }
         } else {
            return var2;
         }
      }
   }

   private static int[] logicalScreen(ImageReader var0, int var1) throws IOException {
      try {
         IIOMetadata var11 = var0.getStreamMetadata();
         if (var11 != null) {
            Element var14 = child(var11, "LogicalScreenDescriptor");
            int var16 = attr(var14, "logicalScreenWidth", 0);
            int var18 = attr(var14, "logicalScreenHeight", 0);
            if (var16 > 0 && var18 > 0) {
               return new int[]{var16, var18};
            }
         }
      } catch (Exception var6) {
      }

      int var87 = 0;
      int var88 = 0;

      for (int var89 = 0; var89 < var1; var89++) {
         Element var30 = child(var0.getImageMetadata(var89), "ImageDescriptor");
         var87 = Math.max(var87, attr(var30, "imageLeftPosition", 0) + var0.getWidth(var89));
         var88 = Math.max(var88, attr(var30, "imageTopPosition", 0) + var0.getHeight(var89));
      }

      if (var87 > 0 && var88 > 0) {
         return new int[]{var87, var88};
      } else {
         throw new IOException("gif has no usable size");
      }
   }
}
