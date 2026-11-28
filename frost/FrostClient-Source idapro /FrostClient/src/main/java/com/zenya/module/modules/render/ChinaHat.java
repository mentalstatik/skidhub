package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import java.awt.Color;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/**
 * Cone hat above players.
 *
 * <p>The cone is built once per player from a single ring of vertices, so the
 * rim line, the fill and the spokes all share the same geometry and cannot
 * disagree. Colour is sampled per vertex from the selected palette and faded
 * towards the tip, which keeps the shape readable without the harsh banding the
 * previous per-segment hue walk produced.
 */
public final class ChinaHat extends Module {
  private final Setting<Boolean> self = new Setting<>("Self", true);
  private final Setting<Boolean> players = new Setting<>("Players", false);

  private final ModeSetting colorMode =
      new ModeSetting("Color Mode", "Theme", "Theme", "Custom", "Spectrum", "Aurora");
  private final Setting<Color> color = new Setting<>("Color", new Color(85, 190, 255, 210));
  private final Setting<Double> gradientSpeed = new Setting<>("Gradient Speed", 5.0, 1.0, 10.0);

  private final Setting<Double> radiusSetting = new Setting<>("Radius", .7, .2, 3.0);
  private final Setting<Double> heightSetting = new Setting<>("Height", .25, .05, .8);
  private final Setting<Double> offset = new Setting<>("Height Offset", .1, -.5, .5);
  private final Setting<Integer> segments = new Setting<>("Smoothness", 72, 12, 128);

  private final Setting<Boolean> filled = new Setting<>("Filled", true);
  private final Setting<Integer> fillOpacity = new Setting<>("Fill Opacity", 55, 0, 160);
  private final Setting<Boolean> rim = new Setting<>("Rim Outline", true);
  private final Setting<Integer> spokes = new Setting<>("Spokes", 8, 0, 32);
  private final Setting<Double> spin = new Setting<>("Spin Speed", 12.0, 0.0, 90.0);
  private final Setting<Double> bob = new Setting<>("Bob", .02, 0.0, .12);

  public ChinaHat() {
    super("China Hat", Category.VISUAL);
    setDescription("Smooth animated cone hats above players.");
    addSetting(self);
    addSetting(players);
    addSetting(colorMode);
    color.visibleWhen(() -> colorMode.is("Custom"));
    addSetting(color);
    gradientSpeed.visibleWhen(() -> !colorMode.is("Custom"));
    addSetting(gradientSpeed);
    addSetting(radiusSetting);
    addSetting(heightSetting);
    addSetting(offset);
    addSetting(segments);
    addSetting(filled);
    fillOpacity.visibleWhen(filled::getValue);
    addSetting(fillOpacity);
    addSetting(rim);
    addSetting(spokes);
    addSetting(spin);
    addSetting(bob);
  }

  @Override
  public void onRender(MatrixStack matrices, float delta) {
    if (mc.world == null || mc.player == null) return;
    Camera camera = RenderUtils.getCamera();
    if (camera == null) return;
    Vec3d cam = RenderUtils.getCameraPos(camera);

    double seconds = System.nanoTime() / 1_000_000_000.0;
    double spinRad = Math.toRadians(seconds * spin.getValue());
    int count = Math.max(12, segments.getValue());
    double radius = radiusSetting.getValue();
    double height = heightSetting.getValue();
    int spokeEvery = spokes.getValue() <= 0 ? 0 : Math.max(1, count / spokes.getValue());

    RenderUtils.WorldBatch batch = RenderUtils.beginVisualBatch(matrices);
    for (PlayerEntity p : mc.world.getPlayers()) {
      if (p == mc.player ? !self.getValue() : !players.getValue()) continue;
      if (p == mc.player && mc.options.getPerspective().isFirstPerson()) continue;

      Vec3d pos = p.getLerpedPos(delta).subtract(cam);
      // A slow vertical drift keeps the hat from looking welded to the head.
      double lift = bob.getValue() * Math.sin(seconds * 1.6 + p.getId() * 0.7);
      double y = pos.y + p.getHeight() + offset.getValue() + lift;
      Vec3d tip = new Vec3d(pos.x, y + height, pos.z);

      Vec3d previous = rimPoint(pos, y, radius, spinRad, 0, count);
      Color previousColor = sample(seconds, 0.0, p.getId());
      for (int i = 1; i <= count; i++) {
        double t = i / (double) count;
        Vec3d current = rimPoint(pos, y, radius, spinRad, i, count);
        Color currentColor = sample(seconds, t, p.getId());

        if (filled.getValue() && fillOpacity.getValue() > 0) {
          Color face = withAlpha(previousColor, fillOpacity.getValue());
          Color faded = withAlpha(previousColor, Math.round(fillOpacity.getValue() * 0.25f));
          // Fade the fill towards the tip so the cone reads as a surface rather
          // than a flat disc of colour.
          batch.renderQuad(previous, current, tip, tip, face, face, faded, faded);
        }
        if (rim.getValue()) batch.renderLine(previousColor, previous, current, 1.6f);
        if (spokeEvery > 0 && i % spokeEvery == 0) {
          batch.renderLine(withAlpha(currentColor, 110), tip, current, 1.0f);
        }
        previous = current;
        previousColor = currentColor;
      }
    }
    batch.flush();
  }

  private static Vec3d rimPoint(Vec3d base, double y, double radius, double spin, int index, int count) {
    double angle = spin + index * Math.PI * 2.0 / count;
    return new Vec3d(base.x + Math.cos(angle) * radius, y, base.z + Math.sin(angle) * radius);
  }

  /** Colour for a point {@code t} of the way around the rim. */
  private Color sample(double seconds, double t, int seed) {
    Color base = colorMode.is("Custom")
        ? color.getValue()
        : com.zenya.module.modules.client.ZenyaPlus.getAccentColor();
    if (colorMode.is("Custom") || colorMode.is("Theme")) return base;

    float phase = (float) ((seconds / Math.max(0.5, gradientSpeed.getValue()) + t + seed * 0.05) % 1.0);
    if (colorMode.is("Spectrum")) {
      Color hue = Color.getHSBColor(phase, 0.62f, 1f);
      return new Color(hue.getRed(), hue.getGreen(), hue.getBlue(), base.getAlpha());
    }
    // Aurora keeps the theme hue and only breathes brightness and saturation,
    // which stays legible against bright terrain.
    float[] hsb = Color.RGBtoHSB(base.getRed(), base.getGreen(), base.getBlue(), null);
    float wave = 0.5f + 0.5f * MathHelper.sin(phase * (float) Math.PI * 2f);
    Color shifted = Color.getHSBColor(
        (hsb[0] + wave * 0.06f) % 1f,
        MathHelper.clamp(hsb[1] * (0.75f + wave * 0.35f), 0f, 1f),
        MathHelper.clamp(hsb[2] * (0.80f + wave * 0.25f), 0f, 1f));
    return new Color(shifted.getRed(), shifted.getGreen(), shifted.getBlue(), base.getAlpha());
  }

  private static Color withAlpha(Color source, int alpha) {
    return new Color(source.getRed(), source.getGreen(), source.getBlue(),
        Math.max(0, Math.min(255, alpha)));
  }
}
