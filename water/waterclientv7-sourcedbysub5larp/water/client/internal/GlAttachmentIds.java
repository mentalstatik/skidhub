package water.client.internal;

import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;

public final class GlAttachmentIds {
  public static int computeGetClass(Framebuffer framebuffer) {
    if (framebuffer == null) {
      return 0;
    } else {
      GpuTexture colorAttachment = framebuffer.getColorAttachment();
      if (colorAttachment == null) {
        return 0;
      } else if (((java.lang.Number) (java.lang.Number) (java.lang.Number) (Object) colorAttachment)
          instanceof Number number) {
        return number.intValue();
      } else if (colorAttachment instanceof GlTexture glTexture) {
        return glTexture.getGlId();
      } else if (((com.mojang.blaze3d.textures.GpuTextureView)
                  (com.mojang.blaze3d.textures.GpuTextureView)
                      (com.mojang.blaze3d.textures.GpuTextureView) (Object) colorAttachment)
              instanceof GpuTextureView gpuTextureView
          && gpuTextureView.texture() instanceof GlTexture glTexture2) {
        return glTexture2.getGlId();
      } else {
        try {
          Method method = colorAttachment.getClass().getMethod("getGlId");
          return ((Number) OfflineReflection.invoke(method, colorAttachment, new Object[0]))
              .intValue();
        } catch (Exception failure) {
          try {
            Method method2 = colorAttachment.getClass().getMethod("getTextureId");
            return ((Number) OfflineReflection.invoke(method2, colorAttachment, new Object[0]))
                .intValue();
          } catch (Exception failure2) {
            try {
              Method method3 = colorAttachment.getClass().getMethod("id");
              return ((Number) OfflineReflection.invoke(method3, colorAttachment, new Object[0]))
                  .intValue();
            } catch (Exception failure3) {
              for (String text :
                  new String[] {"glId", "id", "glTextureId", "textureId", "texture"}) {
                try {
                  Field declaredField = colorAttachment.getClass().getDeclaredField(text);
                  declaredField.setAccessible(true);
                  return ((Number) OfflineReflection.get(declaredField, colorAttachment))
                      .intValue();
                } catch (Exception failure4) {
                }
              }
              System.err.println(
                  "[WaterClient-Blur-Error] Unknown color attachment class: "
                      + colorAttachment.getClass().getName());
              return 0;
            }
          }
        }
      }
    }
  }

  public static int computeGetClassForErr(Framebuffer framebuffer) {
    if (framebuffer == null) {
      return 0;
    } else {
      GpuTexture depthAttachment = framebuffer.getDepthAttachment();
      if (depthAttachment == null) {
        return 0;
      } else if (((java.lang.Number) (java.lang.Number) (java.lang.Number) (Object) depthAttachment)
          instanceof Number number) {
        return number.intValue();
      } else if (depthAttachment instanceof GlTexture glTexture) {
        return glTexture.getGlId();
      } else if (((com.mojang.blaze3d.textures.GpuTextureView)
                  (com.mojang.blaze3d.textures.GpuTextureView)
                      (com.mojang.blaze3d.textures.GpuTextureView) (Object) depthAttachment)
              instanceof GpuTextureView gpuTextureView
          && gpuTextureView.texture() instanceof GlTexture glTexture2) {
        return glTexture2.getGlId();
      } else {
        try {
          Method method = depthAttachment.getClass().getMethod("getGlId");
          return ((Number) OfflineReflection.invoke(method, depthAttachment, new Object[0]))
              .intValue();
        } catch (Exception failure) {
          try {
            Method method2 = depthAttachment.getClass().getMethod("getTextureId");
            return ((Number) OfflineReflection.invoke(method2, depthAttachment, new Object[0]))
                .intValue();
          } catch (Exception failure2) {
            try {
              Method method3 = depthAttachment.getClass().getMethod("id");
              return ((Number) OfflineReflection.invoke(method3, depthAttachment, new Object[0]))
                  .intValue();
            } catch (Exception failure3) {
              for (String text :
                  new String[] {"glId", "id", "glTextureId", "textureId", "texture"}) {
                try {
                  Field declaredField = depthAttachment.getClass().getDeclaredField(text);
                  declaredField.setAccessible(true);
                  return ((Number) OfflineReflection.get(declaredField, depthAttachment))
                      .intValue();
                } catch (Exception failure4) {
                }
              }
              System.err.println(
                  "[WaterClient-Blur-Error] Unknown depth attachment class: "
                      + depthAttachment.getClass().getName());
              return 0;
            }
          }
        }
      }
    }
  }
}
