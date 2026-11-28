package padej.soup.base.util.render.compat;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
// Sourced by 648k.exe
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL11;

public final class GLCompat {
    private static Identifier boundTextureIdentifier;
    private static int boundTextureId;
    private static float shaderRed = 1.0F;
    private static float shaderGreen = 1.0F;
    private static float shaderBlue = 1.0F;
    private static float shaderAlpha = 1.0F;
    private static ShaderProgramKey shaderKey;
    private static int blendSrcRgb = 770;
    private static int blendDstRgb = 771;
    private static boolean depthTestEnabled = true;

    private GLCompat() {
    }

    public static void enableBlend() {
        GlStateManager._enableBlend();
    }

    public static void disableBlend() {
        GlStateManager._disableBlend();
    }

    public static void defaultBlendFunc() {
        blendFuncSeparate(770, 771, 1, 0);
    }

    public static void blendFunc(com.mojang.blaze3d.platform.GlStateManager.SrcFactor srcFactor, com.mojang.blaze3d.platform.GlStateManager.DstFactor dstFactor) {
        blendFuncSeparate(srcFactor.glValue(), dstFactor.glValue(), 1, 0);
    }

    public static void blendFunc(int srcFactor, int dstFactor) {
        blendFuncSeparate(srcFactor, dstFactor, 1, 0);
    }

    public static void blendFuncSeparate(int srcRgb, int dstRgb, int srcAlpha, int dstAlpha) {
        blendSrcRgb = srcRgb;
        blendDstRgb = dstRgb;
        GlStateManager._blendFuncSeparate(srcRgb, dstRgb, srcAlpha, dstAlpha);
    }

    public static void blendFuncSeparate(
        com.mojang.blaze3d.platform.GlStateManager.SrcFactor srcRgb,
        com.mojang.blaze3d.platform.GlStateManager.DstFactor dstRgb,
        com.mojang.blaze3d.platform.GlStateManager.SrcFactor srcAlpha,
        com.mojang.blaze3d.platform.GlStateManager.DstFactor dstAlpha
    ) {
        blendFuncSeparate(srcRgb.glValue(), dstRgb.glValue(), srcAlpha.glValue(), dstAlpha.glValue());
    }

    public static void enableCull() {
        GlStateManager._enableCull();
    }

    public static void disableCull() {
        GlStateManager._disableCull();
    }

    public static void enableDepthTest() {
        depthTestEnabled = true;
        GlStateManager._enableDepthTest();
    }

    public static void disableDepthTest() {
        depthTestEnabled = false;
        GlStateManager._disableDepthTest();
    }

    public static boolean isDepthTestEnabled() {
        return depthTestEnabled;
    }

    public static LegacyRenderLayers.BlendMode getLegacyBlendMode() {
        if (blendSrcRgb == 770 && blendDstRgb == 1) {
            return LegacyRenderLayers.BlendMode.ADDITIVE;
        } else if (blendSrcRgb == 1 && blendDstRgb == 769) {
            return LegacyRenderLayers.BlendMode.SCREEN;
        } else if (blendSrcRgb == 770 && blendDstRgb == com.mojang.blaze3d.platform.GlStateManager.DstFactor.ONE_MINUS_CONSTANT_ALPHA.glValue()) {
            return LegacyRenderLayers.BlendMode.CONSTANT_ALPHA;
        } else if (blendSrcRgb == 772 && blendDstRgb == 773) {
            return LegacyRenderLayers.BlendMode.DESTINATION_ALPHA;
        } else {
            return blendSrcRgb == 775 && blendDstRgb == 769 ? LegacyRenderLayers.BlendMode.INVERT : LegacyRenderLayers.BlendMode.TRANSLUCENT;
        }
    }

    public static void depthMask(boolean mask) {
        GlStateManager._depthMask(mask);
    }

    public static void lineWidth(float width) {
    }

    public static void enablePolygonOffset() {
        GlStateManager._enablePolygonOffset();
    }

    public static void disablePolygonOffset() {
        GlStateManager._disablePolygonOffset();
    }

    public static void polygonOffset(float factor, float units) {
        GlStateManager._polygonOffset(factor, units);
    }

    public static void setShaderTexture(int slot, Identifier texture) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && texture != null) {
            AbstractTexture abstractTexture = client.getTextureManager().getTexture(texture);
            bindTextureUnit(slot, abstractTexture == null ? null : abstractTexture.getGlTexture());
        }

        if (slot == 0) {
            boundTextureIdentifier = texture;
            boundTextureId = 0;
        }
    }

    public static void setShaderTexture(int slot, int textureId) {
        if (slot == 0) {
            boundTextureIdentifier = null;
            boundTextureId = textureId;
        }

        activeTexture(33984 + slot);
        GlStateManager._bindTexture(textureId);
    }

    public static void activeTexture(int texture) {
        GlStateManager._activeTexture(texture);
    }

    public static void bindTexture(int textureId) {
        boundTextureIdentifier = null;
        boundTextureId = textureId;
        GlStateManager._bindTexture(textureId);
    }

    public static void bindTexture(GpuTexture texture) {
        bindTexture(RawFramebuffer.textureId(texture));
    }

    private static void bindTextureUnit(int slot, GpuTexture texture) {
        activeTexture(33984 + slot);
        GlStateManager._bindTexture(RawFramebuffer.textureId(texture));
    }

    public static Identifier getBoundTextureIdentifier() {
        return boundTextureIdentifier;
    }

    public static int getBoundTextureId() {
        return boundTextureId;
    }

    public static ShaderProgram setShader(ShaderProgramKey key) {
        shaderKey = key;
        return null;
    }

    public static ShaderProgram setShader(Object ignored) {
        shaderKey = ignored instanceof ShaderProgramKey key ? key : null;
        return null;
    }

    public static ShaderProgramKey getShaderKey() {
        return shaderKey;
    }

    public static void setShaderColor(float red, float green, float blue, float alpha) {
        shaderRed = red;
        shaderGreen = green;
        shaderBlue = blue;
        shaderAlpha = alpha;
    }

// Sourced by 648k.exe
    public static float[] getShaderColor() {
        return new float[]{shaderRed, shaderGreen, shaderBlue, shaderAlpha};
    }

    public static float getShaderRed() {
        return shaderRed;
    }

    public static float getShaderGreen() {
        return shaderGreen;
    }

    public static float getShaderBlue() {
        return shaderBlue;
    }

    public static float getShaderAlpha() {
        return shaderAlpha;
    }

    public static void enableScissor(int x, int y, int width, int height) {
        GlStateManager._enableScissorTest();
        GlStateManager._scissorBox(x, y, width, height);
        RenderSystem.enableScissorForRenderTypeDraws(x, y, width, height);
    }

    public static void disableScissor() {
        GlStateManager._disableScissorTest();
        RenderSystem.disableScissorForRenderTypeDraws();
    }

    public static void clearColor(float red, float green, float blue, float alpha) {
        GL11.glClearColor(red, green, blue, alpha);
    }

    public static void clear(int mask) {
        GL11.glClear(mask);
    }

    public static void clear(int mask, boolean ignored) {
        GL11.glClear(mask);
    }

    public static void depthFunc(int function) {
        GlStateManager._depthFunc(function);
    }

    public static void colorMask(boolean red, boolean green, boolean blue, boolean alpha) {
        GlStateManager._colorMask(red, green, blue, alpha);
    }
}

