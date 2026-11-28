package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

@Environment(EnvType.CLIENT)
public final class DepthRenderTarget {
  public int framebuffer = 0;
  public int texture = 0;
  public int textureCount = 0;
  public int width = 0;
  public int height = 0;
  private static final String elementCodec = "DepthRenderTarget incomplete: status=";

  public void bindTexture(int width2, int height2) {
    if (width2 > 0
        && height2 > 0
        && (this.framebuffer == 0
            || this.texture == 0
            || this.textureCount == 0
            || this.width != width2
            || this.height != height2)) {
      this.resetFramebuffer();
      this.width = width2;
      this.height = height2;
      this.texture = GL11.glGenTextures();
      GL11.glBindTexture(3553, this.texture);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexImage2D(3553, 0, 32856, this.width, this.height, 0, 6408, 5121, 0L);
      GL11.glBindTexture(3553, 0);
      this.textureCount = GL11.glGenTextures();
      GL11.glBindTexture(3553, this.textureCount);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 34892, 0);
      GL11.glTexImage2D(3553, 0, 33190, this.width, this.height, 0, 6402, 5125, 0L);
      GL11.glBindTexture(3553, 0);
      this.framebuffer = GL30.glGenFramebuffers();
      GL30.glBindFramebuffer(36160, this.framebuffer);
      GL30.glFramebufferTexture2D(36160, 36064, 3553, this.texture, 0);
      GL30.glFramebufferTexture2D(36160, 36096, 3553, this.textureCount, 0);
      GL11.glDrawBuffer(36064);
      GL11.glReadBuffer(36064);
      int intValue = GL30.glCheckFramebufferStatus(36160);
      GL30.glBindFramebuffer(36160, 0);
      if (intValue != 36053) {
        this.resetFramebuffer();
        throw new IllegalStateException(elementCodec + intValue);
      }
    }
  }

  public void resetFramebuffer() {
    if (this.framebuffer != 0) {
      GL30.glDeleteFramebuffers(this.framebuffer);
      this.framebuffer = 0;
    }
    if (this.texture != 0) {
      GL11.glDeleteTextures(this.texture);
      this.texture = 0;
    }
    if (this.textureCount != 0) {
      GL11.glDeleteTextures(this.textureCount);
      this.textureCount = 0;
    }
    this.width = 0;
    this.height = 0;
  }
}
