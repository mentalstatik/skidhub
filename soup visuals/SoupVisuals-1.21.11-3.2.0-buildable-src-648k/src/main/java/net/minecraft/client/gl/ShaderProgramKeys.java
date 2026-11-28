package net.minecraft.client.gl;
// Sourced by 648k.exe

import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class ShaderProgramKeys {
    public static final ShaderProgramKey POSITION_COLOR = new ShaderProgramKey(
        Identifier.of("soupapi", "position_color"), VertexFormats.POSITION_COLOR, Defines.EMPTY
    );
    public static final ShaderProgramKey POSITION_TEX = new ShaderProgramKey(
        Identifier.of("soupapi", "position_tex"), VertexFormats.POSITION_TEXTURE, Defines.EMPTY
    );
    public static final ShaderProgramKey POSITION_TEX_COLOR = new ShaderProgramKey(
        Identifier.of("soupapi", "position_tex_color"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY
    );
    public static final ShaderProgramKey RENDERTYPE_LINES = new ShaderProgramKey(
        Identifier.of("soupapi", "rendertype_lines"), VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, Defines.EMPTY
    );

    private ShaderProgramKeys() {
    }
}

