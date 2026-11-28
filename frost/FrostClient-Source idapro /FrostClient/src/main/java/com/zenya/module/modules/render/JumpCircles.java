package com.zenya.module.modules.render;

import com.zenya.setting.*;
import com.zenya.utils.RenderUtils;
import java.awt.Color;
import java.util.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.*;

/**
 * Expanding rings at the position you took off from (and optionally landed on).
 *
 * <p>Each ripple is drawn from a single normalised age so the ring, its glow
 * band and its fade all move together. Rings expand on an ease-out curve and
 * lose width as they grow, which reads as a wave spreading outwards instead of
 * a circle being scaled.
 */
public final class JumpCircles extends VisualModule {
  private final ModeSetting mode = new ModeSetting("Mode", "Glow", "Glow", "Client", "Blocks");
  private final Setting<Double> radius = new Setting<>("Radius", 3.0, 1.0, 6.0);
  private final Setting<Double> lifetime = new Setting<>("Duration", 1.0, 0.3, 3.0);
  private final Setting<Integer> waves = new Setting<>("Waves", 2, 1, 4);
  private final Setting<Double> thickness = new Setting<>("Thickness", 1.6, 0.5, 4.0);
  private final Setting<Boolean> onLand = new Setting<>("On Landing", true);

  private final List<Circle> circles = new ArrayList<>();
  private boolean grounded;
  private Vec3d lastGround;
  private Object world;

  private record Circle(Vec3d pos, long born, boolean landing) {}

  public JumpCircles() {
    super("Jump Circles");
    addSetting(mode);
    addSetting(radius);
    addSetting(lifetime);
    addSetting(waves);
    thickness.visibleWhen(() -> !mode.is("Blocks"));
    addSetting(thickness);
    addSetting(onLand);
    setDescription("Expanding rings or block ripples at your take-off position.");
  }

  @Override
  public void onEnable() {
    grounded = mc.player != null && mc.player.isOnGround();
  }

  @Override
  public void onDisable() {
    circles.clear();
    world = null;
    lastGround = null;
  }

  @Override
  public void onTick() {
    if (mc.player == null || mc.world == null) {
      onDisable();
      return;
    }
    if (world != mc.world) {
      circles.clear();
      world = mc.world;
      lastGround = null;
      grounded = mc.player.isOnGround();
    }
    long now = System.nanoTime() / 1_000_000;
    long life = lifeMillis();
    circles.removeIf(c -> now - c.born > life * (1 + (waves.getValue() - 1) * .22));
    boolean onGround = mc.player.isOnGround();
    if (grounded && !onGround && mc.player.getVelocity().y > 0.08) spawn(now, false);
    else if (onLand.getValue() && !grounded && onGround) spawn(now, true);
    grounded = onGround;
    if (grounded) lastGround = mc.player.getEntityPos();
  }

  private void spawn(long now, boolean landing) {
    if (circles.size() >= 12) circles.removeFirst();
    Vec3d origin = landing || lastGround == null ? mc.player.getEntityPos() : lastGround;
    circles.add(new Circle(origin.add(0, .025, 0), now, landing));
  }

  private long lifeMillis() {
    return Math.round(lifetime.getValue() * 1000.0);
  }

  @Override
  public void onRender(MatrixStack m, float dt) {
    if (circles.isEmpty()) return;
    Vec3d cam = RenderUtils.getCameraPos(RenderUtils.getCamera());
    var b = RenderUtils.beginVisualBatch(m);
    long now = System.nanoTime() / 1_000_000;
    long life = lifeMillis();
    int waveCount = waves.getValue();
    for (var circle : circles) {
      Vec3d pos = circle.pos.subtract(cam);
      for (int wave = 0; wave < waveCount; wave++) {
        // Later waves start later and never overtake the leading edge.
        double raw = (now - circle.born) / (double) life - wave * 0.22;
        if (raw <= 0 || raw >= 1) continue;
        double eased = 1 - Math.pow(1 - raw, 3);
        double r = .2 + radius.getValue() * eased * (circle.landing ? 0.75 : 1.0);
        // Fade out on a squared curve and thin the stroke as the wave widens.
        float fade = (float) (Math.min(1, raw / .08) * (1 - raw) * (1 - raw) * (wave == 0 ? 1.0 : 0.55));
        float width = (float) (thickness.getValue() * (1.0 - eased * 0.55));

        if (mode.is("Blocks")) {
          if (wave > 0) continue;
          drawBlockRipple(b, circle, cam, r, fade);
          continue;
        }
        if (mode.is("Glow")) {
          VisualGeometry.band(b, pos, r, .18 * (1 - eased * .4), tint(fade * .35f));
        }
        b.renderHorizontalRing(pos.x, pos.y, pos.z, r, Math.max(.012, width * .025), tint(fade), 96);
        if (mode.is("Glow")) b.renderHorizontalRing(pos.x, pos.y + .002, pos.z, r, width * .075, tint(fade * .16f), 96);
      }
    }
    b.flush();
  }

  private void drawBlockRipple(RenderUtils.WorldBatch b, Circle circle, Vec3d cam, double r, float fade) {
    int n = (int) Math.ceil(r);
    BlockPos origin = BlockPos.ofFloored(circle.pos).down();
    Color color = tint(fade * .8f);
    for (int x = -n; x <= n; x++) {
      for (int z = -n; z <= n; z++) {
        double dist = Math.hypot(x, z);
        double edge = Math.abs(dist - r);
        if (edge > .65) continue;
        BlockPos block = origin.add(x, 0, z);
        if (mc.world.getBlockState(block).isAir()) continue;
        // Blocks nearer the exact wavefront stay brighter, softening the edge.
        int alpha = Math.round(color.getAlpha() * (float) (1.0 - edge / .65));
        if (alpha <= 2) continue;
        Vec3d q = Vec3d.of(block).subtract(cam);
        Color faded = new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
        b.renderQuad(q.add(0, 1.01, 0), q.add(1, 1.01, 0), q.add(1, 1.01, 1), q.add(0, 1.01, 1), faded);
      }
    }
  }
}
