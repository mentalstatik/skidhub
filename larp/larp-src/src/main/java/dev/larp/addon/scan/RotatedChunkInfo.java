package dev.larp.addon.scan;

import java.util.Set;
import net.minecraft.util.math.BlockPos;

public record RotatedChunkInfo(int selfHeat, boolean hasUngrown, Set<BlockPos> rotated) {
}
