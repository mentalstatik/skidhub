package padej.soup.api.system.shape.implement;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL20;
import padej.soup.api.system.font.FontRenderer;
import padej.soup.api.system.font.Fonts;
import padej.soup.api.system.shape.Shape;
import padej.soup.api.system.shape.ShapeProperties;
import padej.soup.base.QuickImports;
import padej.soup.base.util.render.compat.GLCompat;
import padej.soup.base.util.render.compat.LegacyShaderProgram;
import padej.soup.base.util.render.compat.RawFramebuffer;
import padej.soup.base.util.render.compat.RawShaderDraw;

public class Image implements Shape, QuickImports {
    private static final ShaderProgramKey TEXTURE_SHADER = new ShaderProgramKey(
        Identifier.of("minecraft", "core/soup_texture"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY
    );
    private String texture;
    private Identifier cachedTextureId;
    private int iconCodepoint = -1;

    public Image setIcon(int codepoint) {
        this.iconCodepoint = codepoint;
        this.texture = null;
        this.cachedTextureId = null;
        return this;
    }

    public Image setTexture(String texture) {
        if (texture != this.texture && (texture == null || !texture.equals(this.texture))) {
            this.cachedTextureId = null;
        }

        this.texture = texture;
        this.iconCodepoint = -1;
        return this;
    }

    @Override
    public void render(ShapeProperties shape) {
        if (this.iconCodepoint >= 0) {
            this.renderIcon(shape);
        } else {
            this.renderTexture(shape);
        }
    }

    private void renderIcon(ShapeProperties shape) {
        MatrixStack matrix = shape.getMatrix();
        float size = Math.min(shape.getWidth(), shape.getHeight());
        FontRenderer iconFont = Fonts.getSize((int)size, Fonts.Type.ICONS);
        if (iconFont.getPixelSize() != size) {
            iconFont = new FontRenderer(iconFont.getMsdfFont(), size);
        }

        int color = shape.getColor().x;
        float rotation = shape.getRotation();
        if (rotation != 0.0F) {
            float cx = shape.getX() + size * 0.5F;
            float cy = shape.getY() + size * 0.5F;
            matrix.push();
            matrix.translate(cx, cy, 0.0F);
            matrix.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rotation));
            matrix.translate(-cx, -cy, 0.0F);
            iconFont.drawIcon(matrix, this.iconCodepoint, shape.getX(), shape.getY(), size, color);
            matrix.pop();
        } else {
            iconFont.drawIcon(matrix, this.iconCodepoint, shape.getX(), shape.getY(), size, color);
        }
    }

    private void renderTexture(ShapeProperties shape) {
        MatrixStack matrix = shape.getMatrix();
        GLCompat.enableBlend();
        GLCompat.defaultBlendFunc();
        GLCompat.disableCull();
        GLCompat.disableDepthTest();
        Identifier id = this.cachedTextureId;
        if (id == null) {
            id = Identifier.of(this.texture);
            this.cachedTextureId = id;
        }

// Sourced by 648k.exe
        GLCompat.setShaderTexture(0, id);
        AbstractTexture tex = mc.getTextureManager().getTexture(id);
        if (tex != null) {
            int glId = RawFramebuffer.textureId(tex.getGlTexture());
            GlStateManager._activeTexture(33984);
            GlStateManager._bindTexture(glId);
            GL20.glTexParameteri(3553, 10241, 9729);
            GL20.glTexParameteri(3553, 10240, 9729);
        }

        float width = shape.getWidth();
        float x = shape.getX() + width;
        float y = shape.getY();
        matrix.push();
        matrix.translate(x, y, 0.0F);
        matrix.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(shape.getRotation()));
        matrix.translate(-x, -y, 0.0F);
        BufferBuilder buffer = tessellator.begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        Matrix4f positionMatrix = matrix.peek().getPositionMatrix();
        float rotatedWidth = shape.getHeight();
        float rotatedHeight = width;
        int color = shape.getColor().x;
        buffer.vertex(positionMatrix, x, y + rotatedHeight, 0.0F).texture(0.0F, 0.0F).color(color);
        buffer.vertex(positionMatrix, x + rotatedWidth, y + rotatedHeight, 0.0F).texture(0.0F, 1.0F).color(color);
        buffer.vertex(positionMatrix, x + rotatedWidth, y, 0.0F).texture(1.0F, 1.0F).color(color);
        buffer.vertex(positionMatrix, x, y, 0.0F).texture(1.0F, 0.0F).color(color);
        LegacyShaderProgram.bind(TEXTURE_SHADER);
        RawShaderDraw.draw(buffer.end());
        matrix.pop();
        GLCompat.enableCull();
        GLCompat.disableBlend();
    }
}

