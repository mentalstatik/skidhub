package com.nexonclient.render.nanovg;

import org.lwjgl.opengl.GL33C;

public final class GlStateSnapshot {
   private int program;
   private int vao;
   private int arrayBuffer;
   private int uniformBuffer;
   private int activeTexture;
   private int texture2D;
   private int sampler0;
   private int fbo;
   private int blendSrcRgb;
   private int blendDstRgb;
   private int blendSrcAlpha;
   private int blendDstAlpha;
   private int blendEqRgb;
   private int blendEqAlpha;
   private int cullFaceMode;
   private int frontFace;
   private int depthFunc;
   private boolean blend;
   private boolean cullFace;
   private boolean depthTest;
   private boolean scissorTest;
   private boolean depthMask;
   private final int[] viewport = new int[4];
   private final int[] scissorBox = new int[4];
   private final boolean[] colorMask = new boolean[4];

   private GlStateSnapshot() {
   }

   public static GlStateSnapshot capture() {
      GlStateSnapshot s = new GlStateSnapshot();
      s.program = GL33C.glGetInteger(35725);
      s.vao = GL33C.glGetInteger(34229);
      s.arrayBuffer = GL33C.glGetInteger(34964);
      s.uniformBuffer = GL33C.glGetInteger(35368);
      s.fbo = GL33C.glGetInteger(36006);
      s.activeTexture = GL33C.glGetInteger(34016);
      GL33C.glActiveTexture(33984);
      s.texture2D = GL33C.glGetInteger(32873);
      s.sampler0 = GL33C.glGetInteger(35097);
      GL33C.glBindSampler(0, 0);
      GL33C.glActiveTexture(s.activeTexture);
      s.blend = GL33C.glIsEnabled(3042);
      s.blendSrcRgb = GL33C.glGetInteger(32969);
      s.blendDstRgb = GL33C.glGetInteger(32968);
      s.blendSrcAlpha = GL33C.glGetInteger(32971);
      s.blendDstAlpha = GL33C.glGetInteger(32970);
      s.blendEqRgb = GL33C.glGetInteger(32777);
      s.blendEqAlpha = GL33C.glGetInteger(34877);
      s.cullFace = GL33C.glIsEnabled(2884);
      s.cullFaceMode = GL33C.glGetInteger(2885);
      s.frontFace = GL33C.glGetInteger(2886);
      s.depthTest = GL33C.glIsEnabled(2929);
      s.depthFunc = GL33C.glGetInteger(2932);
      s.depthMask = GL33C.glGetBoolean(2930);
      s.scissorTest = GL33C.glIsEnabled(3089);
      GL33C.glGetIntegerv(2978, s.viewport);
      GL33C.glGetIntegerv(3088, s.scissorBox);
      int[] cm = new int[4];
      GL33C.glGetIntegerv(3107, cm);

      for (int i = 0; i < 4; i++) {
         s.colorMask[i] = cm[i] != 0;
      }

      return s;
   }

   public void restore() {
      GL33C.glUseProgram(this.program);
      GL33C.glBindVertexArray(this.vao);
      GL33C.glBindBuffer(34962, this.arrayBuffer);
      GL33C.glBindBuffer(35345, this.uniformBuffer);
      GL33C.glBindFramebuffer(36160, this.fbo);
      GL33C.glActiveTexture(33984);
      GL33C.glBindTexture(3553, this.texture2D);
      GL33C.glBindSampler(0, this.sampler0);
      GL33C.glActiveTexture(this.activeTexture);
      setEnabled(3042, this.blend);
      GL33C.glBlendFuncSeparate(this.blendSrcRgb, this.blendDstRgb, this.blendSrcAlpha, this.blendDstAlpha);
      GL33C.glBlendEquationSeparate(this.blendEqRgb, this.blendEqAlpha);
      setEnabled(2884, this.cullFace);
      GL33C.glCullFace(this.cullFaceMode);
      GL33C.glFrontFace(this.frontFace);
      setEnabled(2929, this.depthTest);
      GL33C.glDepthFunc(this.depthFunc);
      GL33C.glDepthMask(this.depthMask);
      setEnabled(3089, this.scissorTest);
      GL33C.glViewport(this.viewport[0], this.viewport[1], this.viewport[2], this.viewport[3]);
      GL33C.glScissor(this.scissorBox[0], this.scissorBox[1], this.scissorBox[2], this.scissorBox[3]);
      GL33C.glColorMask(this.colorMask[0], this.colorMask[1], this.colorMask[2], this.colorMask[3]);
   }

   private static void setEnabled(int cap, boolean enabled) {
      if (enabled) {
         GL33C.glEnable(cap);
      } else {
         GL33C.glDisable(cap);
      }
   }
}
