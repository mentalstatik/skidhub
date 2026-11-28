package com.zenya.module.modules.misc;

import java.util.function.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

/** Bounded stride sampling shared by movement and the velocity-based edge guard. */
public final class AutoMinerBridgePlanner {
    private AutoMinerBridgePlanner() {}
    public static BlockPos firstGap(Vec3d position, Vec3d motion, double lookAhead, Predicate<BlockPos> supported) {
        if (motion.horizontalLengthSquared() < 1e-6) return null;
        Vec3d direction = motion.multiply(1, 0, 1).normalize();
        int steps = Math.max(1, (int)Math.ceil(Math.clamp(lookAhead, 0, 2) / .08));
        for (int i = 0; i <= steps; i++) {
            double distance = Math.clamp(lookAhead, 0, 2) * i / steps;
            BlockPos feet = BlockPos.ofFloored(position.x + direction.x * distance,
                    Math.floor(position.y + .05), position.z + direction.z * distance);
            if (!supported.test(feet.down())) return feet;
        }
        return null;
    }
}
