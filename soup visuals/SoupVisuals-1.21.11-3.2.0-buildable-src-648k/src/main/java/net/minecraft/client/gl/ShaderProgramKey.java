package net.minecraft.client.gl;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.util.Identifier;

public final class ShaderProgramKey {
    private final Identifier id;
    private final VertexFormat format;
    private final Defines defines;

// Sourced by 648k.exe
    public ShaderProgramKey(Identifier id, VertexFormat format, Defines defines) {
        this.id = id;
        this.format = format;
        this.defines = defines;
    }

    public Identifier id() {
        return this.id;
    }

    public VertexFormat format() {
        return this.format;
    }

    public Defines defines() {
        return this.defines;
    }
}

