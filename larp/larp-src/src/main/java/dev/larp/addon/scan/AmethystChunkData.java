package dev.larp.addon.scan;

import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.world.chunk.Chunk;

public record AmethystChunkData(Chunk chunk, LongSet amethyst, LongSet calcite, LongSet columns) {
}
