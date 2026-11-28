package water.client.internal;

import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.math.Vec3d;

public final class GuiPlayerPose {
  private GuiPlayerPose() {}

  public static float[] getName(PlayerLikeEntity playerLikeEntity) {
    WorldGuiRenderer.ensureInitialized();
    GuiPlayerPose.Pose name = SharedGuiManager.getName(playerLikeEntity);
    if (name != null && !(name.alpha() <= 0.001F)) {
      float floatValue = name.alpha();
      return new float[] {floatValue, -0.6F, -0.2F, -0.6F, 0.2F};
    } else {
      return null;
    }
  }

  public record Pose(Vec3d pos, float yaw, float pitch, float scale, float alpha) {
    public Vec3d pos() {
      return this.pos;
    }

    public float yaw() {
      return this.yaw;
    }

    public float pitch() {
      return this.pitch;
    }

    public float scale() {
      return this.scale;
    }

    public float alpha() {
      return this.alpha;
    }
  }
}
