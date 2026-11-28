package dev.sober.gui;

import dev.sober.SoberClient;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class BrandWindow {
   private static final int[] SIZES = new int[]{16, 32, 48, 64, 128, 256};

   private BrandWindow() {
   }

   public static String title(String vanilla) {
      return vanilla == null ? "Minecraft | SoberClient" : vanilla + " | SoberClient";
   }

   public static void apply(MinecraftClient client) {
      int platform = GLFW.glfwGetPlatform();
      if (platform != 393217 && platform != 393220) {
         client.updateWindowTitle();
      } else {
         List<ByteBuffer> buffers = new ArrayList<>();

         try {
            MemoryStack stack = MemoryStack.stackPush();

            try {
               Buffer images = GLFWImage.malloc(SIZES.length, stack);
               int count = 0;

               for (int size : SIZES) {
                  try (InputStream stream = client.getResourceManager().open(Identifier.of("sober", "textures/brand/icon_" + size + ".png"))) {
                     NativeImage image = NativeImage.read(stream);

                     try {
                        ByteBuffer pixels = MemoryUtil.memAlloc(image.getWidth() * image.getHeight() * 4);
                        buffers.add(pixels);
                        pixels.asIntBuffer().put(image.copyPixelsAbgr());
                        images.position(count);
                        images.width(image.getWidth());
                        images.height(image.getHeight());
                        images.pixels(pixels);
                        count++;
                     } catch (Throwable var26) {
                        if (image != null) {
                           try {
                              image.close();
                           } catch (Throwable var25) {
                              var26.addSuppressed(var25);
                           }
                        }

                        throw var26;
                     }

                     if (image != null) {
                        image.close();
                     }
                  }
               }

               if (count > 0) {
                  images.position(0);
                  images.limit(count);
                  GLFW.glfwSetWindowIcon(client.getWindow().getHandle(), images);
               }
            } catch (Throwable var28) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var23) {
                     var28.addSuppressed(var23);
                  }
               }

               throw var28;
            }

            if (stack != null) {
               stack.close();
            }
         } catch (Exception e) {
            SoberClient.LOG.warn("Could not set the SoberClient window icon", e);
         } finally {
            buffers.forEach(MemoryUtil::memFree);
         }

         client.updateWindowTitle();
      }
   }
}
