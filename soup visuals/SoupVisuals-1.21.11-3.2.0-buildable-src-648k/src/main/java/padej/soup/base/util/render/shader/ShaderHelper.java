package padej.soup.base.util.render.shader;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import lombok.Generated;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import padej.soup.base.QuickImports;
import padej.soup.base.util.logger.LoggerUtil;
import padej.soup.base.util.render.compat.RawShaderDraw;

public class ShaderHelper implements QuickImports {
    private static Shader chromaShader;
    private static Shader solidShader;
    private static Shader balatroShader;
    private static Shader smokeShader;
    private static Shader stripesShader;
    private static Shader glowShader;
    private static Shader glassShader;
    private static Shader snowShader;
    private static Shader invertShader;
    private static Shader blendShader;
    private static SimpleFramebuffer copyFbo;
    private static SimpleFramebuffer shader1Fbo;
    private static SimpleFramebuffer shader2Fbo;
    private static boolean initialized = false;

    public static void initShadersIfNeeded() {
        if (!initialized) {
            try {
                chromaShader = new Shader("hand", "chroma");
                solidShader = new Shader("hand", "solid");
                balatroShader = new Shader("hand", "balatro");
                smokeShader = new Shader("hand", "smoke");
                stripesShader = new Shader("hand", "stripes");
                glowShader = new Shader("hand", "glow");
                glassShader = new Shader("hand", "glass");
                snowShader = new Shader("hand", "snow");
                invertShader = new Shader("hand", "invert");
                blendShader = new Shader("hand", "blend");
                initialized = true;
            } catch (Exception e) {
                LoggerUtil.error("Failed to initialize hand shaders: " + e.getMessage());
            }
        }
    }

    public static void checkFramebuffers() {
        if (mc != null && mc.getWindow() != null) {
            int width = mc.getWindow().getFramebufferWidth();
            int height = mc.getWindow().getFramebufferHeight();
            if (copyFbo == null || copyFbo.textureWidth != width || copyFbo.textureHeight != height) {
                if (copyFbo != null) {
                    copyFbo.delete();
                    if (shader1Fbo != null) {
                        shader1Fbo.delete();
                    }

                    if (shader2Fbo != null) {
                        shader2Fbo.delete();
                    }
                }

                copyFbo = new SimpleFramebuffer("soup_hand_copy", width, height, true);
                shader1Fbo = new SimpleFramebuffer("soup_hand_shader_1", width, height, true);
                shader2Fbo = new SimpleFramebuffer("soup_hand_shader_2", width, height, true);
            }
        }
// Sourced by 648k.exe
    }

    public static void drawFullScreenQuad() {
        RenderSystem.assertOnRenderThread();
        BufferBuilder bufferBuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION);
        bufferBuilder.vertex(-1.0F, -1.0F, 0.0F);
        bufferBuilder.vertex(1.0F, -1.0F, 0.0F);
        bufferBuilder.vertex(1.0F, 1.0F, 0.0F);
        bufferBuilder.vertex(-1.0F, 1.0F, 0.0F);
        RawShaderDraw.draw(bufferBuilder.end());
    }

    @Generated
    public static Shader getChromaShader() {
        return chromaShader;
    }

    @Generated
    public static Shader getSolidShader() {
        return solidShader;
    }

    @Generated
    public static Shader getBalatroShader() {
        return balatroShader;
    }

    @Generated
    public static Shader getSmokeShader() {
        return smokeShader;
    }

    @Generated
    public static Shader getStripesShader() {
        return stripesShader;
    }

    @Generated
    public static Shader getGlowShader() {
        return glowShader;
    }

    @Generated
    public static Shader getGlassShader() {
        return glassShader;
    }

    @Generated
    public static Shader getSnowShader() {
        return snowShader;
    }

    @Generated
    public static Shader getInvertShader() {
        return invertShader;
    }

    @Generated
    public static Shader getBlendShader() {
        return blendShader;
    }

    @Generated
    public static SimpleFramebuffer getCopyFbo() {
        return copyFbo;
    }

    @Generated
    public static SimpleFramebuffer getShader1Fbo() {
        return shader1Fbo;
    }

    @Generated
    public static SimpleFramebuffer getShader2Fbo() {
        return shader2Fbo;
    }

    @Generated
    public static boolean isInitialized() {
        return initialized;
    }
}

