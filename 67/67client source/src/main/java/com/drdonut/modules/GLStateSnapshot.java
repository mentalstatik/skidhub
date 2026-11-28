package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import org.lwjgl.opengl.GL33C;

public final class GLStateSnapshot {

    private int shaderProgram;

    private int vertexArray;

    private int arrayBuffer;

    private int uniformBuffer;

    private int uniformBufferBinding0;

    private int activeTexture;

    private int texture2D;

    private int sampler0;

    private int blendSourceRgb;

    private int blendDestinationRgb;

    private int blendSourceAlpha;

    private int blendDestinationAlpha;

    private int blendEquationRgb;

    private int blendEquationAlpha;

    private int cullFaceMode;

    private int frontFaceMode;

    private int depthFunction;

    private int stencilFunction;

    private int stencilReference;

    private int stencilValueMask;

    private int stencilWriteMask;

    private int stencilFailOperation;

    private int stencilDepthFailOperation;

    private int stencilDepthPassOperation;

    private boolean blendEnabled;

    private boolean cullFaceEnabled;

    private boolean depthTestEnabled;

    private boolean scissorTestEnabled;

    private boolean stencilTestEnabled;

    private boolean depthWriteEnabled;

    private final int[] viewport = new int[4];

    private final int[] scissorBox = new int[4];

    private final boolean[] colorWriteMask = new boolean[4];

    private int unpackAlignment;

    private int unpackRowLength;

    private int unpackSkipRows;

    private int unpackSkipPixels;

    private int drawFramebufferBinding;

    private int readFramebufferBinding;

    private GLStateSnapshot() {
    }

    public static GLStateSnapshot capture() {
        GLStateSnapshot gLStateSnapshot = new GLStateSnapshot();
        gLStateSnapshot.shaderProgram = GL33C.glGetInteger(35725);
        gLStateSnapshot.vertexArray = GL33C.glGetInteger(34229);
        gLStateSnapshot.arrayBuffer = GL33C.glGetInteger(34964);
        gLStateSnapshot.uniformBuffer = GL33C.glGetInteger(35368);
        gLStateSnapshot.uniformBufferBinding0 = GL33C.glGetIntegeri(35368, 0);
        gLStateSnapshot.activeTexture = GL33C.glGetInteger(34016);
        GL33C.glActiveTexture(33984);
        gLStateSnapshot.texture2D = GL33C.glGetInteger(32873);
        gLStateSnapshot.sampler0 = GL33C.glGetInteger(35097);
        GL33C.glBindSampler(0, 0);
        GL33C.glActiveTexture(gLStateSnapshot.activeTexture);
        gLStateSnapshot.blendEnabled = GL33C.glIsEnabled(3042);
        gLStateSnapshot.blendSourceRgb = GL33C.glGetInteger(32969);
        gLStateSnapshot.blendDestinationRgb = GL33C.glGetInteger(32968);
        gLStateSnapshot.blendSourceAlpha = GL33C.glGetInteger(32971);
        gLStateSnapshot.blendDestinationAlpha = GL33C.glGetInteger(32970);
        gLStateSnapshot.blendEquationRgb = GL33C.glGetInteger(32777);
        gLStateSnapshot.blendEquationAlpha = GL33C.glGetInteger(34877);
        gLStateSnapshot.cullFaceEnabled = GL33C.glIsEnabled(2884);
        gLStateSnapshot.cullFaceMode = GL33C.glGetInteger(2885);
        gLStateSnapshot.frontFaceMode = GL33C.glGetInteger(2886);
        gLStateSnapshot.depthTestEnabled = GL33C.glIsEnabled(2929);
        gLStateSnapshot.depthFunction = GL33C.glGetInteger(2932);
        gLStateSnapshot.depthWriteEnabled = GL33C.glGetBoolean(2930);
        gLStateSnapshot.scissorTestEnabled = GL33C.glIsEnabled(3089);
        gLStateSnapshot.stencilTestEnabled = GL33C.glIsEnabled(2960);
        gLStateSnapshot.stencilFunction = GL33C.glGetInteger(2962);
        gLStateSnapshot.stencilReference = GL33C.glGetInteger(2967);
        gLStateSnapshot.stencilValueMask = GL33C.glGetInteger(2963);
        gLStateSnapshot.stencilWriteMask = GL33C.glGetInteger(2968);
        gLStateSnapshot.stencilFailOperation = GL33C.glGetInteger(2964);
        gLStateSnapshot.stencilDepthFailOperation = GL33C.glGetInteger(2965);
        gLStateSnapshot.stencilDepthPassOperation = GL33C.glGetInteger(2966);
        GL33C.glGetIntegerv(2978, gLStateSnapshot.viewport);
        GL33C.glGetIntegerv(3088, gLStateSnapshot.scissorBox);
        int[] value = new int[4];
        GL33C.glGetIntegerv(3107, value);
        for (int index = 0; index < 4; index++) {
            gLStateSnapshot.colorWriteMask[index] = value[index] != 0;
        }
        gLStateSnapshot.unpackAlignment = GL33C.glGetInteger(3317);
        gLStateSnapshot.unpackRowLength = GL33C.glGetInteger(3314);
        gLStateSnapshot.unpackSkipRows = GL33C.glGetInteger(3316);
        gLStateSnapshot.unpackSkipPixels = GL33C.glGetInteger(3315);
        gLStateSnapshot.drawFramebufferBinding = GL33C.glGetInteger(36006);
        gLStateSnapshot.readFramebufferBinding = GL33C.glGetInteger(36010);
        return gLStateSnapshot;
    }

    public void restore() {
        GL33C.glUseProgram(this.shaderProgram);
        GL33C.glBindVertexArray(this.vertexArray);
        GL33C.glBindBuffer(34962, this.arrayBuffer);
        GL33C.glBindBufferBase(35345, 0, this.uniformBufferBinding0);
        GL33C.glBindBuffer(35345, this.uniformBuffer);
        GL33C.glActiveTexture(33984);
        GL33C.glBindTexture(3553, this.texture2D);
        GL33C.glBindSampler(0, this.sampler0);
        GL33C.glActiveTexture(this.activeTexture);
        setEnabled(3042, this.blendEnabled);
        GL33C.glBlendFuncSeparate(this.blendSourceRgb, this.blendDestinationRgb, this.blendSourceAlpha, this.blendDestinationAlpha);
        GL33C.glBlendEquationSeparate(this.blendEquationRgb, this.blendEquationAlpha);
        setEnabled(2884, this.cullFaceEnabled);
        GL33C.glCullFace(this.cullFaceMode);
        GL33C.glFrontFace(this.frontFaceMode);
        setEnabled(2929, this.depthTestEnabled);
        GL33C.glDepthFunc(this.depthFunction);
        GL33C.glDepthMask(this.depthWriteEnabled);
        setEnabled(3089, this.scissorTestEnabled);
        setEnabled(2960, this.stencilTestEnabled);
        GL33C.glStencilFunc(this.stencilFunction, this.stencilReference, this.stencilValueMask);
        GL33C.glStencilMask(this.stencilWriteMask);
        GL33C.glStencilOp(this.stencilFailOperation, this.stencilDepthFailOperation, this.stencilDepthPassOperation);
        GL33C.glViewport(this.viewport[0], this.viewport[1], this.viewport[2], this.viewport[3]);
        GL33C.glScissor(this.scissorBox[0], this.scissorBox[1], this.scissorBox[2], this.scissorBox[3]);
        GL33C.glColorMask(this.colorWriteMask[0], this.colorWriteMask[1], this.colorWriteMask[2], this.colorWriteMask[3]);
        GL33C.glPixelStorei(3317, this.unpackAlignment);
        GL33C.glPixelStorei(3314, this.unpackRowLength);
        GL33C.glPixelStorei(3316, this.unpackSkipRows);
        GL33C.glPixelStorei(3315, this.unpackSkipPixels);
        GL33C.glBindFramebuffer(36008, this.readFramebufferBinding);
        GL33C.glBindFramebuffer(36009, this.drawFramebufferBinding);
    }

    private static void setEnabled(int x, boolean enabled) {
        if (enabled) {
            GL33C.glEnable(x);
        } else {
            GL33C.glDisable(x);
        }
    }
}
