package padej.soup.base.util.render.compat;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class RawFramebuffer {
    private static int framebuffer;

    private RawFramebuffer() {
    }

    public static RawFramebuffer.Binding bind(Framebuffer target) {
        RenderSystem.assertOnRenderThread();
        RawFramebuffer.Binding previous = new RawFramebuffer.Binding(GL11.glGetInteger(36006), GL11.glGetInteger(36010));
        bindDirect(target);
        return previous;
    }

    public static void bindDirect(Framebuffer target) {
        RenderSystem.assertOnRenderThread();
        if (framebuffer == 0) {
            framebuffer = GL30.glGenFramebuffers();
        }

        GL30.glBindFramebuffer(36160, framebuffer);
        GL30.glFramebufferTexture2D(36160, 36064, 3553, textureId(target == null ? null : target.getColorAttachment()), 0);
        GL30.glFramebufferTexture2D(36160, 36096, 3553, textureId(target == null ? null : target.getDepthAttachment()), 0);
        GL11.glDrawBuffer(36064);
    }

    public static boolean hasManagedBinding() {
        return framebuffer != 0 && GL11.glGetInteger(36006) == framebuffer;
    }

    public static void copy(Framebuffer source, Framebuffer target, boolean copyDepth) {
        if (isUsable(source) && isUsable(target)) {
            int width = Math.min(source.textureWidth, target.textureWidth);
            int height = Math.min(source.textureHeight, target.textureHeight);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.copyTextureToTexture(source.getColorAttachment(), target.getColorAttachment(), 0, 0, 0, 0, 0, width, height);
// Sourced by 648k.exe
            if (copyDepth && source.getDepthAttachment() != null && target.getDepthAttachment() != null) {
                encoder.copyTextureToTexture(source.getDepthAttachment(), target.getDepthAttachment(), 0, 0, 0, 0, 0, width, height);
            }
        }
    }

    public static void clear(Framebuffer target) {
        if (isUsable(target)) {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            if (target.getDepthAttachment() != null) {
                encoder.clearColorAndDepthTextures(target.getColorAttachment(), 0, target.getDepthAttachment(), 1.0);
            } else {
                encoder.clearColorTexture(target.getColorAttachment(), 0);
            }
        }
    }

    public static boolean isUsable(Framebuffer target) {
        return target != null
            && target.getColorAttachment() != null
            && !target.getColorAttachment().isClosed()
            && (target.getDepthAttachment() == null || !target.getDepthAttachment().isClosed());
    }

    public static int textureId(GpuTexture texture) {
        return texture instanceof GlTexture glTexture && !glTexture.isClosed() ? glTexture.getGlId() : 0;
    }

    public static final class Binding implements AutoCloseable {
        private final int drawFramebuffer;
        private final int readFramebuffer;
        private boolean closed;

        private Binding(int drawFramebuffer, int readFramebuffer) {
            this.drawFramebuffer = drawFramebuffer;
            this.readFramebuffer = readFramebuffer;
        }

        @Override
        public void close() {
            if (!this.closed) {
                this.closed = true;
                GL30.glBindFramebuffer(36009, this.drawFramebuffer);
                GL30.glBindFramebuffer(36008, this.readFramebuffer);
            }
        }
    }
}

