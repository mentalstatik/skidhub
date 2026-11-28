package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.ProjectionUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.Pair;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.HitResult;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/** ESP, landing labels, and tracers for ender pearls currently in flight. */
public final class PearlTracers extends Module {
    private static final List<Label> LABELS = new ArrayList<>();
    private static PearlTracers instance;

    private final Setting<Boolean> esp = new Setting<>("ESP", true);
    private final Setting<Boolean> tracers = new Setting<>("Tracers", true);
    private final Setting<Boolean> landingLabel = new Setting<>("Landing Label", true);
    private final Setting<Double> range = new Setting<>("Range", 256.0, 16.0, 512.0);
    private final Setting<Color> espColor = new Setting<>("ESP Color", new Color(125, 90, 255, 120));
    private final Setting<Color> tracerColor = new Setting<>("Tracer Color", new Color(180, 145, 255, 255));

    public PearlTracers() {
        super("Pearl Tracers", Category.VISUAL);
        setDescription("Shows clean ESP, tracers, and predicted landing points for ender pearls in flight.");
        addSetting(esp);
        addSetting(tracers);
        addSetting(landingLabel);
        addSetting(range);
        addSetting(espColor);
        addSetting(tracerColor);
        instance = this;
    }

    @Override
    public void onDisable() {
        LABELS.clear();
    }

    @Override
    public void onWorldChange() {
        LABELS.clear();
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;

        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        double maxDistanceSq = range.getValue() * range.getValue();
        boolean drawEsp = esp.getValue();
        boolean drawTracers = tracers.getValue();
        LABELS.clear();

        matrices.push();
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof EnderPearlEntity pearl) || !pearl.isAlive()) continue;

            Vec3d position = lerpedPosition(pearl, tickDelta);
            if (position.squaredDistanceTo(cameraPos) > maxDistanceSq) continue;
            Vec3d relative = position.subtract(cameraPos);
            Vec3d landing = predictLanding(pearl, position);
            Vec3d landingRelative = landing.subtract(cameraPos);

            if (drawEsp) {
                double radius = 0.24;
                batch.renderFilledBox(relative.x - radius, relative.y - radius, relative.z - radius,
                        relative.x + radius, relative.y + radius, relative.z + radius, espColor.getValue());
                batch.renderOutlineBox(relative.x - radius, relative.y - radius, relative.z - radius,
                        relative.x + radius, relative.y + radius, relative.z + radius,
                        opaque(espColor.getValue()));
            }
            if (drawTracers) {
                Entity owner = pearl.getOwner();
                Vec3d body = owner == null ? Vec3d.ZERO
                        : owner.getLerpedPos(tickDelta).add(0, owner.getHeight() * 0.55, 0).subtract(cameraPos);
                batch.renderSmoothTracer(tracerColor.getValue(), body, relative, ZenyaPlus.tracerLineWidth());
                Color prediction = new Color(tracerColor.getValue().getRed(), tracerColor.getValue().getGreen(),
                        tracerColor.getValue().getBlue(), 175);
                batch.renderSmoothTracer(prediction, relative, landingRelative, Math.max(1.2f, ZenyaPlus.tracerLineWidth() * .8f));
                batch.renderFilledBox(landingRelative.x - .13, landingRelative.y - .05, landingRelative.z - .13,
                        landingRelative.x + .13, landingRelative.y + .05, landingRelative.z + .13, prediction);
            }
            if (landingLabel.getValue()) {
                LABELS.add(new Label(landing.add(0.0, 0.22, 0.0), "Pearl landing"));
            }
        }
        batch.flush();
        matrices.pop();
    }

    public static void renderHud(DrawContext context) {
        PearlTracers module = instance;
        if (module == null || !module.isEnabled() || !module.landingLabel.getValue() || module.mc.world == null) return;

        for (Label label : LABELS) {
            Pair<Vec3d, Boolean> projection = ProjectionUtil.project(
                    ProjectionUtil.modelViewMatrix, ProjectionUtil.projectionMatrix, label.position());
            if (projection == null || !projection.getRight()) continue;
            Vec3d screen = projection.getLeft();
            String text = label.owner();
            int width = com.zenya.utils.ZenyaFont.width(module.mc.textRenderer, text);
            int x = (int)Math.round(screen.x) - width / 2;
            int y = (int)Math.round(screen.y) - 10;
            com.zenya.utils.ZenyaFont.draw(context, module.mc.textRenderer, text, x, y, 0xFFFFFFFF, false);
        }
    }

    private Vec3d lerpedPosition(Entity entity, float tickDelta) {
        return new Vec3d(
                MathHelper.lerp(tickDelta, entity.lastRenderX, entity.getX()),
                MathHelper.lerp(tickDelta, entity.lastRenderY, entity.getY()),
                MathHelper.lerp(tickDelta, entity.lastRenderZ, entity.getZ()));
    }

    private Vec3d predictLanding(EnderPearlEntity pearl, Vec3d start) {
        Vec3d position = start;
        Vec3d velocity = pearl.getVelocity();
        for (int i = 0; i < 180; i++) {
            Vec3d next = position.add(velocity);
            HitResult hit = mc.world.raycast(new RaycastContext(position, next,
                    RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, pearl));
            if (hit.getType() != HitResult.Type.MISS) return hit.getPos();
            position = next;
            velocity = velocity.multiply(0.99).add(0.0, -0.03, 0.0);
            if (position.y < mc.world.getBottomY() - 8) break;
        }
        return position;
    }

    private static Color opaque(Color color) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    private record Label(Vec3d position, String owner) {
    }
}
