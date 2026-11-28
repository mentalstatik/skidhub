package dev.nova.client.screen.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.nova.client.loader.MappedReflection;
import java.lang.reflect.Method;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** Selects overloaded Minecraft rendering methods by their full parameter types. */
public final class GuiRenderMethods {
    private GuiRenderMethods() {}

    public static Method resolve(Class<?> owner, String name, int argumentCount) throws NoSuchMethodException {
        if (name.equals("getWidth") && argumentCount == 1 && TextRenderer.class.isAssignableFrom(owner)) {
            return exact(TextRenderer.class, name, StringVisitable.class);
        }
        if (name.equals("drawText") && argumentCount == 6 && DrawContext.class.isAssignableFrom(owner)) {
            return exact(DrawContext.class, name, TextRenderer.class, Text.class, int.class, int.class, int.class, boolean.class);
        }
        if (name.equals("drawTexture") && argumentCount == 12 && DrawContext.class.isAssignableFrom(owner)) {
            return exact(DrawContext.class, name, RenderPipeline.class, Identifier.class,
                int.class, int.class, float.class, float.class, int.class, int.class,
                int.class, int.class, int.class, int.class);
        }
        return null;
    }

    private static Method exact(Class<?> owner, String name, Class<?>... parameters) throws NoSuchMethodException {
        try {
            return owner.getMethod(name, parameters);
        } catch (NoSuchMethodException productionNames) {
            return MappedReflection.getMethod(owner, name, parameters);
        }
    }
}
