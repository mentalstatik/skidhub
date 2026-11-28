package com.zenya.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.WeakHashMap;

/** Reads front-face UVs from the actual mob model instead of guessing texture layouts. */
public final class RadarHeads {
    private static final Map<Model<?>, Face> FACES = new WeakHashMap<>();
    private RadarHeads() {}

    private record Face(int u, int v, int width, int height, float aspect) {}

    public record Head(Identifier texture, Face face) {
        public void draw(DrawContext context, int x, int y, int size) {
            int w = Math.max(1, Math.round(size * Math.min(1f, face.aspect)));
            int h = Math.max(1, Math.round(size / Math.max(1f, face.aspect)));
            // A virtual atlas preserves normalized UVs for any resource-pack resolution.
            context.drawTexture(RenderPipelines.GUI_TEXTURED, texture, x + (size - w) / 2, y + (size - h) / 2,
                    face.u, face.v, w, h, face.width, face.height, 4096, 4096);
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static Head resolve(MinecraftClient client, LivingEntity entity) {
        var renderer = client.getEntityRenderDispatcher().getRenderer(entity);
        if (!(renderer instanceof LivingEntityRenderer living)) return null;
        LivingEntityRenderState state = (LivingEntityRenderState) living.getAndUpdateRenderState(entity, 1f);
        Model<?> model = living.getModel();
        Face face = FACES.get(model);
        if (face == null && !FACES.containsKey(model)) {
            face = findFace(model);
            FACES.put(model, face);
        }
        return face == null ? null : new Head(living.getTexture(state), face);
    }

    private static Face findFace(Model<?> model) {
        ModelPart selected = null;
        // Headless mobs such as ghasts and slimes display the front of their body.
        for (String name : new String[]{"head", "body", "cube", "bone"}) {
            for (ModelPart part : model.getParts()) {
                if (part.hasChild(name)) {
                    selected = part.getChild(name);
                    break;
                }
            }
            if (selected != null) break;
        }
        if (selected == null) selected = model.getRootPart();
        Face[] best = new Face[1];
        float[] bestArea = {0};
        selected.forEachCuboid(new MatrixStack(), (entry, path, index, cuboid) -> {
            float width = cuboid.maxX - cuboid.minX;
            float height = cuboid.maxY - cuboid.minY;
            if (width <= 0 || height <= 0) return;
            // Prefer the main head over small nose/ear cuboids attached to it.
            float area = width * height / (path.isEmpty() ? 1f : 100f);
            if (area <= bestArea[0]) return;
            for (var side : cuboid.sides) {
                if (side == null || side.direction().z() > -0.5f) continue;
                float minU = Float.MAX_VALUE, minV = Float.MAX_VALUE, maxU = -Float.MAX_VALUE, maxV = -Float.MAX_VALUE;
                for (var vertex : side.vertices()) {
                    minU = Math.min(minU, vertex.u()); maxU = Math.max(maxU, vertex.u());
                    minV = Math.min(minV, vertex.v()); maxV = Math.max(maxV, vertex.v());
                }
                best[0] = new Face(Math.round(minU * 4096), Math.round(minV * 4096),
                        Math.max(1, Math.round((maxU - minU) * 4096)),
                        Math.max(1, Math.round((maxV - minV) * 4096)), width / height);
                bestArea[0] = area;
            }
        });
        return best[0];
    }
}
