package padej.soup.base.util.render.compat;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public final class RawGlState implements AutoCloseable {
    private static final int TRACKED_TEXTURE_UNITS = 3;
    private final int drawFramebuffer;
    private final int readFramebuffer;
    private final int viewportX;
    private final int viewportY;
    private final int viewportWidth;
    private final int viewportHeight;
    private final int scissorX;
    private final int scissorY;
    private final int scissorWidth;
    private final int scissorHeight;
    private final int program;
    private final int vertexArray;
    private final int arrayBuffer;
    private final int activeTexture;
    private final int[] textureBindings = new int[3];
    private final boolean blend;
    private final boolean depthTest;
    private final boolean cull;
    private final boolean scissor;
    private final boolean depthMask;
    private final boolean colorMaskRed;
    private final boolean colorMaskGreen;
    private final boolean colorMaskBlue;
    private final boolean colorMaskAlpha;
    private final int blendSrcRgb;
    private final int blendDstRgb;
    private final int blendSrcAlpha;
    private final int blendDstAlpha;
    private final int blendEquationRgb;
    private final int blendEquationAlpha;
    private final int depthFunction;
    private final int cullFace;
    private final int frontFace;
    private final float clearRed;
    private final float clearGreen;
    private final float clearBlue;
    private final float clearAlpha;
    private boolean closed;

    private RawGlState() {
        RenderSystem.assertOnRenderThread();
        this.drawFramebuffer = GL11.glGetInteger(36006);
        this.readFramebuffer = GL11.glGetInteger(36010);
        this.program = GL11.glGetInteger(35725);
        this.vertexArray = GL11.glGetInteger(34229);
        this.arrayBuffer = GL11.glGetInteger(34964);
        IntBuffer integers = BufferUtils.createIntBuffer(4);
        GL11.glGetIntegerv(2978, integers);
        this.viewportX = integers.get(0);
        this.viewportY = integers.get(1);
        this.viewportWidth = integers.get(2);
        this.viewportHeight = integers.get(3);
        integers.clear();
        GL11.glGetIntegerv(3088, integers);
        this.scissorX = integers.get(0);
        this.scissorY = integers.get(1);
        this.scissorWidth = integers.get(2);
        this.scissorHeight = integers.get(3);
        this.activeTexture = GL11.glGetInteger(34016);

        for (int unit = 0; unit < 3; unit++) {
            GlStateManager._activeTexture(33984 + unit);
            this.textureBindings[unit] = GL11.glGetInteger(32873);
        }

        GlStateManager._activeTexture(this.activeTexture);
        this.blend = GL11.glIsEnabled(3042);
        this.depthTest = GL11.glIsEnabled(2929);
        this.cull = GL11.glIsEnabled(2884);
        this.scissor = GL11.glIsEnabled(3089);
        this.depthMask = GL11.glGetBoolean(2930);
        ByteBuffer colorMask = BufferUtils.createByteBuffer(4);
        GL11.glGetBooleanv(3107, colorMask);
        this.colorMaskRed = colorMask.get(0) != 0;
        this.colorMaskGreen = colorMask.get(1) != 0;
        this.colorMaskBlue = colorMask.get(2) != 0;
        this.colorMaskAlpha = colorMask.get(3) != 0;
        this.blendSrcRgb = GL11.glGetInteger(32969);
        this.blendDstRgb = GL11.glGetInteger(32968);
        this.blendSrcAlpha = GL11.glGetInteger(32971);
        this.blendDstAlpha = GL11.glGetInteger(32970);
        this.blendEquationRgb = GL11.glGetInteger(32777);
        this.blendEquationAlpha = GL11.glGetInteger(34877);
        this.depthFunction = GL11.glGetInteger(2932);
        this.cullFace = GL11.glGetInteger(2885);
        this.frontFace = GL11.glGetInteger(2886);
        FloatBuffer clearColor = BufferUtils.createFloatBuffer(4);
        GL11.glGetFloatv(3106, clearColor);
        this.clearRed = clearColor.get(0);
        this.clearGreen = clearColor.get(1);
// Sourced by 648k.exe
        this.clearBlue = clearColor.get(2);
        this.clearAlpha = clearColor.get(3);
    }

    public static RawGlState capture() {
        return new RawGlState();
    }

    @Override
    public void close() {
        if (!this.closed) {
            this.closed = true;
            GL30.glBindFramebuffer(36009, this.drawFramebuffer);
            GL30.glBindFramebuffer(36008, this.readFramebuffer);
            GlStateManager._viewport(this.viewportX, this.viewportY, this.viewportWidth, this.viewportHeight);
            GlStateManager._scissorBox(this.scissorX, this.scissorY, this.scissorWidth, this.scissorHeight);

            for (int unit = 0; unit < 3; unit++) {
                GlStateManager._activeTexture(33984 + unit);
                GlStateManager._bindTexture(this.textureBindings[unit]);
            }

            GlStateManager._activeTexture(this.activeTexture);
            GlStateManager._blendFuncSeparate(this.blendSrcRgb, this.blendDstRgb, this.blendSrcAlpha, this.blendDstAlpha);
            GL20.glBlendEquationSeparate(this.blendEquationRgb, this.blendEquationAlpha);
            GlStateManager._depthFunc(this.depthFunction);
            GlStateManager._depthMask(this.depthMask);
            GlStateManager._colorMask(this.colorMaskRed, this.colorMaskGreen, this.colorMaskBlue, this.colorMaskAlpha);
            GL11.glCullFace(this.cullFace);
            GL11.glFrontFace(this.frontFace);
            GL11.glClearColor(this.clearRed, this.clearGreen, this.clearBlue, this.clearAlpha);
            setBlend(this.blend);
            setDepthTest(this.depthTest);
            setCull(this.cull);
            setScissor(this.scissor);
            GL20.glUseProgram(this.program);
            GL30.glBindVertexArray(this.vertexArray);
            GL15.glBindBuffer(34962, this.arrayBuffer);
        }
    }

    private static void setBlend(boolean enabled) {
        if (enabled) {
            GlStateManager._enableBlend();
        } else {
            GlStateManager._disableBlend();
// Sourced by 648k.exe
        }
    }

    private static void setDepthTest(boolean enabled) {
        if (enabled) {
            GlStateManager._enableDepthTest();
        } else {
            GlStateManager._disableDepthTest();
        }
    }

    private static void setCull(boolean enabled) {
        if (enabled) {
            GlStateManager._enableCull();
        } else {
            GlStateManager._disableCull();
        }
    }

    private static void setScissor(boolean enabled) {
        if (enabled) {
            GlStateManager._enableScissorTest();
        } else {
            GlStateManager._disableScissorTest();
        }
    }
}

