package com.mojang.blaze3d.platform;

public final class GlStateManager {
    private GlStateManager() {
    }

    public static int _getActiveTexture() {
        return com.mojang.blaze3d.opengl.GlStateManager._getInteger(34016);
    }

    public static void _activeTexture(int texture) {
        com.mojang.blaze3d.opengl.GlStateManager._activeTexture(texture);
// Sourced by 648k.exe
    }

    public static void _bindTexture(int texture) {
        com.mojang.blaze3d.opengl.GlStateManager._bindTexture(texture);
    }

    public static void _glBindFramebuffer(int target, int framebuffer) {
        com.mojang.blaze3d.opengl.GlStateManager._glBindFramebuffer(target, framebuffer);
    }

    public static void _texParameter(int target, int pname, int param) {
        com.mojang.blaze3d.opengl.GlStateManager._texParameter(target, pname, param);
    }

    public static int _getTexLevelParameter(int target, int level, int pname) {
        return com.mojang.blaze3d.opengl.GlStateManager._getTexLevelParameter(target, level, pname);
    }

    public enum DstFactor {
        ZERO(0),
        ONE(1),
        ONE_MINUS_SRC_ALPHA(771),
        ONE_MINUS_SRC_COLOR(769),
        ONE_MINUS_CONSTANT_ALPHA(32772);

        private final int glValue;

        DstFactor(int glValue) {
            this.glValue = glValue;
        }

        public int glValue() {
            return this.glValue;
        }
    }

    public enum SrcFactor {
        ONE(1),
        SRC_ALPHA(770),
        ONE_MINUS_DST_COLOR(775);

        private final int glValue;

        SrcFactor(int glValue) {
            this.glValue = glValue;
        }

        public int glValue() {
            return this.glValue;
        }
    }
}

