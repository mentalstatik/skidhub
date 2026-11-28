package com.drdonut.modules;

import java.util.List;
import net.minecraft.world.chunk.WorldChunk;

public interface ChunkScanner<H> {

    int scan(WorldChunk worldChunk, List<H> list, int value);
}
