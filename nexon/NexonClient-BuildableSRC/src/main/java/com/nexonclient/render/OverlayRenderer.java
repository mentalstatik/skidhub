package com.nexonclient.render;

import com.nexonclient.render.nanovg.GlStateSnapshot;
import com.nexonclient.render.nanovg.NVGRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.Window;
import org.lwjgl.opengl.GL33C;

public final class OverlayRenderer {
   private static int fbo = -1;
   private static boolean crashed;

   private OverlayRenderer() {
   }

   public static float uiScale() {
      Window window = MinecraftClient.getInstance().getWindow();
      return (float)window.getFramebufferWidth() / window.getScaledWidth();
   }

   public static void render() {
      if (!crashed) {
         if (MinecraftClient.getInstance().currentScreen instanceof NvgDrawable drawable) {
            Framebuffer fb = MinecraftClient.getInstance().getFramebuffer();
            if (fb != null) {
               if (fb.getColorAttachment() instanceof GlTexture glTex) {
                  try {
                     GlStateSnapshot snapshot = GlStateSnapshot.capture();

                     try {
                        if (!bindOverlayFbo(glTex.getGlId(), fb.textureWidth, fb.textureHeight)) {
                           return;
                        }

                        NVGRenderer nvg = NVGRenderer.get();
                        if (nvg.hasFont()) {
                           MinecraftClient mc = MinecraftClient.getInstance();
                           Window window = mc.getWindow();
                           float fbW = fb.textureWidth;
                           float fbH = fb.textureHeight;
                           float uiScale = (float)window.getFramebufferWidth() / window.getScaledWidth();
                           nvg.beginFrame(fbW, fbH, 1.0F);
                           float mouseX = (float)mc.mouse.getScaledX(window) * uiScale;
                           float mouseY = (float)mc.mouse.getScaledY(window) * uiScale;
                           drawable.renderNvg(nvg, mouseX, mouseY, fbW, fbH);
                           nvg.endFrame();
                           return;
                        }
                     } finally {
                        snapshot.restore();
                     }
                  } catch (Throwable var18) {
                     crashed = true;
                     var18.printStackTrace();
                  }
               }
            }
         }
      }
   }

   private static boolean bindOverlayFbo(int texGlId, int width, int height) {
      if (fbo == -1) {
         fbo = GL33C.glGenFramebuffers();
      }

      GL33C.glBindFramebuffer(36160, fbo);
      GL33C.glFramebufferTexture2D(36160, 36064, 3553, texGlId, 0);
      if (GL33C.glCheckFramebufferStatus(36160) != 36053) {
         return false;
      } else {
         GL33C.glViewport(0, 0, width, height);
         GL33C.glDisable(3089);
         return true;
      }
   }
}
