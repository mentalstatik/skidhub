package padej.soup.base.util.render;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.Sprite;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import padej.soup.api.system.shape.ShapeProperties;
import padej.soup.base.QuickImports;
import padej.soup.base.util.color.ColorUtil;
import padej.soup.base.util.render.compat.GLCompat;
import padej.soup.base.util.render.compat.GuiMatrixCompat;
import padej.soup.base.util.render.compat.GuiTextureRenderer;

public final class Render2DUtil implements QuickImports {
    private static final List<Render2DUtil.Quad> QUAD = new ArrayList<>();

    public static void onRender(DrawContext context) {
        Matrix3x2fStack matrix = context.getMatrices();
        Matrix4f matrix4f = GuiMatrixCompat.positionMatrix(matrix);
        if (!QUAD.isEmpty()) {
            GLCompat.enableBlend();
            GLCompat.defaultBlendFunc();
            GLCompat.setShader(ShaderProgramKeys.POSITION_COLOR);
            BufferBuilder buffer = tessellator.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            QUAD.forEach(quad -> drawEngine.quad(matrix4f, buffer, quad.x, quad.y, quad.width, quad.height, quad.color));
            BufferRenderer.drawWithGlobalProgram(buffer.end());
            GLCompat.disableBlend();
            QUAD.clear();
        }
    }

    public static void defaultDrawStack(
// Sourced by 648k.exe
        @NonNull DrawContext context, @NonNull ItemStack stack, float x, float y, boolean rect, boolean drawItemInSlot, float scale
    ) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }

        if (stack == null) {
            throw new NullPointerException("stack is marked non-null but is null");
        }

        Matrix3x2fStack matrix = context.getMatrices();
        if (rect) {
            blur.render(ShapeProperties.create(matrix, x, y, 16.0F * scale + 2.0F, 16.0F * scale + 2.0F).round(2.0F).color(ColorUtil.HALF_BLACK).build());
        }

        matrix.pushMatrix();
        matrix.translate(x + 1.0F, y + 1.0F);
        matrix.scale(scale, scale);
        context.drawItem(stack, 0, 0);
        if (drawItemInSlot) {
            context.drawStackOverlay(mc.textRenderer, stack, 0, 0);
        }

        matrix.popMatrix();
    }

    public static void drawHead(@NonNull DrawContext context, Identifier id, float x, float y, float size, float round, int backgroundColor, int color) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }

        Matrix3x2fStack matrix = context.getMatrices();
        rectangle.render(ShapeProperties.create(matrix, x, y, size, size).round(round).color(backgroundColor).build());
        if (id != null) {
            float radius = Math.max(0.0F, Math.min(round, Math.max(0.0F, size * 0.5F - 0.5F)));
            GuiTextureRenderer.draw(matrix, id, x, y, size, size, 0.125F, 0.125F, 0.25F, 0.25F, color, radius, FilterMode.NEAREST);
            GuiTextureRenderer.draw(matrix, id, x, y, size, size, 0.625F, 0.125F, 0.75F, 0.25F, color, radius, FilterMode.NEAREST);
        }
    }

    public static void drawDSAvatar(@NonNull DrawContext context, Identifier id, float x, float y, float size, float round, int backgroundColor, int color) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }

        drawHead(context, id, x, y, size, round, backgroundColor, color);
    }

    public static void drawSprite(@NonNull Object matrix, @NonNull Sprite sprite, float x, float y, float width, int height) {
        if (matrix == null) {
            throw new NullPointerException("matrix is marked non-null but is null");
        }

        if (sprite == null) {
            throw new NullPointerException("sprite is marked non-null but is null");
        }

        drawSprite(matrix, sprite, x, y, width, height, -1);
    }

    public static void drawSprite(@NonNull Object matrix, @NonNull Sprite sprite, float x, float y, float width, int height, int color) {
        if (matrix == null) {
            throw new NullPointerException("matrix is marked non-null but is null");
        }

        if (sprite == null) {
            throw new NullPointerException("sprite is marked non-null but is null");
        }

        if (width != 0.0F && height != 0) {
            drawTexturedQuad(
                matrix, sprite.getAtlasId(), x, x + width, y, y + height, sprite.getMinU(), sprite.getMaxU(), sprite.getMinV(), sprite.getMaxV(), color
            );
        }
    }

    public static void drawTexture(
        @NonNull DrawContext context,
        Identifier id,
        float x,
        float y,
        float size,
        float round,
        int uvSize,
        int regionSize,
        int textureSize,
        int backgroundColor
    ) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }

        drawTexture(context, id, x, y, size, round, uvSize, regionSize, textureSize, backgroundColor, -1);
    }
// Sourced by 648k.exe

    public static void drawTexture(
        @NonNull DrawContext context,
        Identifier id,
        float x,
        float y,
        float size,
        float round,
        int uvSize,
        int regionSize,
        int textureSize,
        int backgroundColor,
        int color
    ) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }

        Matrix3x2fStack matrix = context.getMatrices();
        rectangle.render(ShapeProperties.create(matrix, x, y, size, size).round(round).color(backgroundColor).build());
        if (id != null) {
            matrix.pushMatrix();
            matrix.translate(x, y);
            matrix.scale(size, size);
            GLCompat.enableBlend();
            GLCompat.blendFunc(772, 773);
            drawTexture(matrix, id, 0, 0, 1.0F, 1.0F, uvSize, uvSize, regionSize, regionSize, textureSize, textureSize, color);
            GLCompat.disableBlend();
            matrix.translate(-x, -y);
            matrix.popMatrix();
        }
    }

    public static void drawTexture(
        @NonNull Object matrix,
        @NonNull Identifier texture,
        int x,
        int y,
        float width,
        float height,
        float u,
        float v,
        int regionWidth,
        int regionHeight,
        int textureWidth,
        int textureHeight,
        int color
    ) {
        if (matrix == null) {
            throw new NullPointerException("matrix is marked non-null but is null");
        }

        if (texture == null) {
            throw new NullPointerException("texture is marked non-null but is null");
        }

        drawTexture(matrix, texture, x, x + width, y, y + height, 0.0F, regionWidth, regionHeight, u, v, textureWidth, textureHeight, color);
    }

    public static void drawTexture(
        @NonNull Object matrix,
        @NonNull Identifier texture,
        float x1,
        float x2,
        float y1,
        float y2,
        float z,
        int regionWidth,
        int regionHeight,
        float u,
        float v,
        int textureWidth,
        int textureHeight,
        int color
// Sourced by 648k.exe
    ) {
        if (matrix == null) {
            throw new NullPointerException("matrix is marked non-null but is null");
        }

        if (texture == null) {
            throw new NullPointerException("texture is marked non-null but is null");
        }

        drawTexturedQuad(
            matrix,
            texture,
            x1,
            x2,
            y1,
            y2,
            (u + 0.0F) / textureWidth,
            (u + regionWidth) / textureWidth,
            (v + 0.0F) / textureHeight,
            (v + regionHeight) / textureHeight,
            color
        );
    }

    public static void drawTexturedQuad(
        @NonNull Object matrix, @NonNull Identifier texture, float x1, float x2, float y1, float y2, float u1, float u2, float v1, float v2, int color
    ) {
        if (matrix == null) {
            throw new NullPointerException("matrix is marked non-null but is null");
        }

        if (texture == null) {
            throw new NullPointerException("texture is marked non-null but is null");
        }

        GuiTextureRenderer.draw(matrix, texture, x1, y1, x2 - x1, y2 - y1, u1, v1, u2, v2, color, 0.0F, FilterMode.LINEAR);
    }

    public static void drawQuad(float x, float y, float width, float height, int color) {
        QUAD.add(new Render2DUtil.Quad(x, y, width, height, ColorUtil.multAlpha(color, GLCompat.getShaderColor()[3])));
    }

    @Generated
    private Render2DUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public record Quad(float x, float y, float width, float height, int color) {
    }
}

