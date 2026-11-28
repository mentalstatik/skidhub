package com.zenya.module.modules.render;

import com.zenya.setting.*;
import com.zenya.utils.RenderUtils;
import java.util.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.*;
import net.minecraft.entity.projectile.thrown.*;
import net.minecraft.item.*;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

public final class Prediction extends VisualModule {
  private final Setting<Boolean> inHand = new Setting<>("Held Trajectory", true),
      flying = new Setting<>("Flying Projectiles", true),
      landing = new Setting<>("Landing Marker", true);
  private final ModeSetting style = new ModeSetting("Style", "Glow", "Glow", "Line");
  private final Setting<Integer> steps = new Setting<>("Simulation Steps", 80, 20, 200);
  private final Setting<Integer> maximum = new Setting<>("Max Projectiles", 8, 1, 24);

  private record Path(List<Vec3d> points, boolean collided) {}

  private final List<Path> paths = new ArrayList<>();

  public Prediction() {
    super("Prediction");
    addSetting(inHand);
    addSetting(flying);
    addSetting(landing);
    addSetting(style);
    addSetting(steps);
    addSetting(maximum);
    setDescription(
        "Predicts bow, crossbow, trident and throwable trajectories with collision markers.");
  }

  public void onDisable() {
    paths.clear();
  }

  public void onTick() {
    paths.clear();
    if (mc.world == null || mc.player == null) return;
    if (flying.getValue()) {
      int count = 0;
      for (Entity e : mc.world.getEntities()) {
        if (!(e instanceof PersistentProjectileEntity || e instanceof ThrownItemEntity)
            || e.getVelocity().lengthSquared() < .0001
            || e.squaredDistanceTo(mc.player) > 4096) continue;
        if (++count > maximum.getValue()) break;
        double g =
            e instanceof PersistentProjectileEntity
                ? .05
                : e instanceof ExperienceBottleEntity
                    ? .07
                    : e instanceof ThrownItemEntity ? .03 : .05;
        paths.add(simulate(e, e.getEntityPos(), e.getVelocity(), g));
      }
    }
    if (inHand.getValue()) {
      ItemStack stack = mc.player.getMainHandStack();
      if (!throwable(stack)) stack = mc.player.getOffHandStack();
      if (throwable(stack)) {
        Item item = stack.getItem();
        double speed = 1.5, gravity = .03;
        float pitch = mc.player.getPitch();
        if (item instanceof BowItem) {
          if (!mc.player.isUsingItem()) return;
          speed = BowItem.getPullProgress(mc.player.getItemUseTime()) * 3;
          gravity = .05;
          if (speed < .1) return;
        } else if (item instanceof CrossbowItem) {
          if (!CrossbowItem.isCharged(stack)) return;
          speed = 3.15;
          gravity = .05;
        } else if (item instanceof TridentItem) {
          speed = 2.5;
          gravity = .05;
        } else if (item instanceof SplashPotionItem || item instanceof LingeringPotionItem) {
          speed = .5;
          gravity = .05;
          pitch -= 20;
        } else if (item == Items.EXPERIENCE_BOTTLE) {
          speed = .7;
          gravity = .07;
          pitch -= 20;
        }
        Vec3d velocity =
            Vec3d.fromPolar(pitch, mc.player.getYaw())
                .multiply(speed)
                .add(
                    mc.player.getVelocity().x,
                    mc.player.isOnGround() ? 0 : mc.player.getVelocity().y,
                    mc.player.getVelocity().z);
        paths.add(simulate(mc.player, mc.player.getEyePos().add(0, -.1, 0), velocity, gravity));
      }
    }
  }

  private boolean throwable(ItemStack s) {
    Item i = s.getItem();
    return i instanceof BowItem
        || i instanceof CrossbowItem
        || i instanceof TridentItem
        || i instanceof SplashPotionItem
        || i instanceof LingeringPotionItem
        || i == Items.ENDER_PEARL
        || i == Items.SNOWBALL
        || i == Items.EGG
        || i == Items.EXPERIENCE_BOTTLE;
  }

  private Path simulate(Entity source, Vec3d start, Vec3d velocity, double gravity) {
    List<Vec3d> points = new ArrayList<>();
    boolean collided = false;
    Vec3d p = start;
    points.add(p);
    for (int i = 0; i < steps.getValue(); i++) {
      Vec3d next = p.add(velocity);
      var block =
          mc.world.raycast(
              new RaycastContext(
                  p,
                  next,
                  RaycastContext.ShapeType.COLLIDER,
                  RaycastContext.FluidHandling.NONE,
                  source));
      if (block.getType() != HitResult.Type.MISS) next = block.getPos();
      Entity owner = source instanceof ProjectileEntity projectile ? projectile.getOwner() : source;
      var hit =
          ProjectileUtil.getEntityCollision(
              mc.world,
              source,
              p,
              next,
              new Box(p, next).expand(.3),
              e -> e != source && e != owner && e.isAlive() && !e.isSpectator(),
              .2f);
      if (hit != null) {
        collided = true;
        points.add(hit.getPos());
        break;
      }
      points.add(next);
      if (block.getType() != HitResult.Type.MISS) {
        collided = true;
        break;
      }
      if (next.y < mc.world.getBottomY()) break;
      boolean water =
          mc.world
              .getFluidState(BlockPos.ofFloored(next))
              .isIn(net.minecraft.registry.tag.FluidTags.WATER);
      velocity = velocity.multiply(water ? .8 : .99).add(0, -gravity, 0);
      p = next;
    }
    return new Path(List.copyOf(points), collided);
  }

  public void onRender(MatrixStack matrices, float delta) {
    if (paths.isEmpty()) return;
    Vec3d cam = RenderUtils.getCameraPos(RenderUtils.getCamera());
    var b = RenderUtils.beginVisualBatch(matrices);
    for (var prediction : paths) {
      var path = prediction.points();
      for (int i = 1; i < path.size(); i++) {
        Vec3d a = path.get(i - 1).subtract(cam), z = path.get(i).subtract(cam);
        if (style.is("Glow")) b.renderLine(tint(.18f), a, z, 4f);
        b.renderLine(tint(.9f), a, z, 1.4f);
      }
      if (landing.getValue() && prediction.collided() && !path.isEmpty())
        VisualGeometry.ring(b, path.getLast().subtract(cam).add(0, .025, 0), .22, tint(1), 1.8f);
    }
    b.flush();
  }
}
