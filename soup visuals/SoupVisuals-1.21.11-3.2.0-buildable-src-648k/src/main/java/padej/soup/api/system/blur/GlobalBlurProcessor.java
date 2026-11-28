package padej.soup.api.system.blur;

import com.mojang.blaze3d.opengl.GlStateManager;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import padej.soup.base.QuickImports;
import padej.soup.base.util.logger.LoggerUtil;
import padej.soup.base.util.render.compat.GLCompat;
import padej.soup.base.util.render.compat.RawFramebuffer;
import padej.soup.base.util.render.shader.Shader;
import padej.soup.base.util.render.shader.ShaderHelper;

public class GlobalBlurProcessor implements QuickImports {
    public static final GlobalBlurProcessor INSTANCE = new GlobalBlurProcessor();
    private Shader blurShader;
    private SimpleFramebuffer blurBuffer;
    private boolean initialized = false;
    private boolean initFailed = false;

    private void init() {
        try {
            this.blurShader = new Shader("blur", "prepass");
            this.initialized = true;
        } catch (Exception e) {
            this.initFailed = true;
            LoggerUtil.error("GlobalBlurProcessor: failed to init shader: " + e.getMessage());
        }
    }

    public void prepare() {
        if (!this.initFailed) {
            if (!this.initialized) {
                this.init();
            }

            if (this.initialized) {
                Framebuffer mcBuffer = mc.getFramebuffer();
                int fw = mcBuffer.textureWidth;
                int fh = mcBuffer.textureHeight;
                if (this.blurBuffer == null || this.blurBuffer.textureWidth != fw || this.blurBuffer.textureHeight != fh) {
                    if (this.blurBuffer != null) {
                        this.blurBuffer.delete();
                    }

                    this.blurBuffer = new SimpleFramebuffer("soup_global_blur", fw, fh, false);
                }

                try (RawFramebuffer.Binding ignored = RawFramebuffer.bind(this.blurBuffer)) {
                    GlStateManager._viewport(0, 0, fw, fh);
                    GLCompat.clearColor(0.0F, 0.0F, 0.0F, 0.0F);
                    GLCompat.clear(16384);
                    GlStateManager._activeTexture(33984);
                    GLCompat.bindTexture(mcBuffer.getColorAttachment());
                    this.blurShader.bind();
                    this.blurShader.setUniform2f("Resolution", fw, fh);
                    this.blurShader.setUniform1f("Radius", 6.0F);
                    this.blurShader.setUniform1i("Sampler0", 0);
                    ShaderHelper.drawFullScreenQuad();
                    this.blurShader.unbind();
                }

                GlStateManager._viewport(0, 0, fw, fh);
            }
        }
// Sourced by 648k.exe
    }

    public int getBlurredTexture() {
        return this.blurBuffer != null
            ? RawFramebuffer.textureId(this.blurBuffer.getColorAttachment())
            : RawFramebuffer.textureId(mc.getFramebuffer().getColorAttachment());
    }

    public boolean isReady() {
        return this.blurBuffer != null;
    }
}

