package com.zenya.module.modules.render;

import com.zenya.utils.RenderUtils;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;

/** Allocation-light extruded five-point star used by World. */
final class StarGeometry {
    private StarGeometry() {}

    static void render(RenderUtils.WorldBatch batch, Vec3d center, double size, double angle,
                       Color dark, Color bright, Color core, float glow) {
        Vec3d right = batch.getViewRight();
        Vec3d up = batch.getViewUp();
        Vec3d normal = batch.getViewForward();
        double depth = size * .20;
        Vec3d frontCenter = center.subtract(normal.multiply(depth));
        Vec3d backCenter = center.add(normal.multiply(depth));
        Vec3d firstFront = point(frontCenter, right, up, size, angle);
        Vec3d firstBack = point(backCenter, right, up, size, angle);
        Vec3d previousFront = firstFront, previousBack = firstBack;
        for (int i = 1; i <= 10; i++) {
            int index = i % 10;
            double radius = (index & 1) == 0 ? size : size * .43;
            Vec3d nextFront = point(frontCenter, right, up, radius, angle + index * Math.PI / 5.0);
            Vec3d nextBack = point(backCenter, right, up, radius, angle + index * Math.PI / 5.0);
            Color face = (index & 1) == 0 ? bright : core;
            batch.renderQuad(frontCenter, previousFront, nextFront, frontCenter, face);
            batch.renderQuad(backCenter, nextBack, previousBack, backCenter, dark);
            batch.renderQuad(previousFront, previousBack, nextBack, nextFront, dark, dark, bright, bright);
            previousFront = nextFront;
            previousBack = nextBack;
        }
    }

    private static Vec3d point(Vec3d center, Vec3d right, Vec3d up, double radius, double angle) {
        return center.add(right.multiply(Math.cos(angle) * radius)).add(up.multiply(Math.sin(angle) * radius));
    }
}
