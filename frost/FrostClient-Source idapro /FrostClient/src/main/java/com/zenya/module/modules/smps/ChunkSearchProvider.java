package com.zenya.module.modules.smps;

import java.util.Set;
import net.minecraft.util.math.ChunkPos;

/** Public search areas available to travel automation. New finders opt in here. */
public interface ChunkSearchProvider {
    Set<ChunkPos> searchChunks();
}
