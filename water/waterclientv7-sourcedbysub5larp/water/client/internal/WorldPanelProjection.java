package water.client.internal;

import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;

public final class WorldPanelProjection {
  private WorldPanelProjection() {}

  public static WorldPanelProjection.ProjectedPanel isFinite(
      Matrix4f matrix4f, Matrix4f mat, Vector3d v, int intValue) {
    ClickGuiScreen.ensureInitialized();
    float floatValue = Math.abs(matrix4f.m11());
    if (matrix4f.isFinite()
        && mat.isFinite()
        && v.isFinite()
        && intValue > 0
        && !(floatValue < 1.0E-6F)) {
      Matrix4f orientation2 = new Matrix4f(mat).invert();
      Vector3f vector3f = orientation2.transformPosition(new Vector3f(0.0F, 0.0F, -2.8F));
      Vector3d center2 = new Vector3d(v).add(vector3f.x, vector3f.y, vector3f.z);
      orientation2.setTranslation(0.0F, 0.0F, 0.0F);
      return new WorldPanelProjection.ProjectedPanel(
          center2, orientation2, (float) (5.6 / floatValue / intValue * 0.88));
    } else {
      return null;
    }
  }

  public static Matrix4f getScale(
      WorldPanelProjection.ProjectedPanel projectedPanel,
      Matrix4f mat,
      Matrix4f right,
      Vector3d v,
      int intValue,
      int intValue2) {
    if (projectedPanel == null) {
      return null;
    }
    Vector3d vector3d = new Vector3d(projectedPanel.center()).sub(v);
    Matrix4f right2 =
        new Matrix4f()
            .translation((float) vector3d.x, (float) vector3d.y, (float) vector3d.z)
            .mul(projectedPanel.orientation())
            .scale(projectedPanel.pixelScale(), -projectedPanel.pixelScale(), 1.0F)
            .translate(-intValue / 2.0F, -intValue2 / 2.0F, 0.0F);
    return new Matrix4f(mat).mul(right).mul(right2);
  }

  public record ProjectedPanel(Vector3d center, Matrix4f orientation, float pixelScale) {}
}
