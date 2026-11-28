package water.client.internal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityPose;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@Environment(EnvType.CLIENT)
public final class TargetSelector implements AlternateMinecraftAccess {
  private static final String elementCodec = "This is a utility class and cannot be instantiated";

  public static double min(double doubleValue, double doubleValue2, double doubleValue3) {
    return Math.min(doubleValue3, Math.max(doubleValue, doubleValue2));
  }

  public static int computeCount(int intValue, int intValue2, float floatValue) {
    return intValue + (int) (floatValue * (intValue2 - intValue));
  }

  public static double computeDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + doubleValue3 * (doubleValue2 - doubleValue);
  }

  public static HitResult raycast(
      Vec3d start, Vec3d end, ShapeType shapeType, FluidHandling fluidHandling) {
    return instance.world.raycast(
        new RaycastContext(start, end, shapeType, fluidHandling, instance.player));
  }

  private static double getX(
      ClientPlayerEntity clientPlayerEntity, double doubleValue, double doubleValue2) {
    double doubleValue3 = clientPlayerEntity.getX() - doubleValue;
    double doubleValue4 = clientPlayerEntity.getZ() - doubleValue2;
    return MathHelper.sqrt((float) (doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4));
  }

  private static boolean canEyePos(
      ClientPlayerEntity clientPlayerEntity, double x, double y, double z) {
    Vec3d end = new Vec3d(x, y, z);
    return instance.world != null
        && raycast(clientPlayerEntity.getEyePos(), end, ShapeType.COLLIDER, FluidHandling.NONE)
                .getType()
            != Type.BLOCK;
  }

  private static boolean canX(ClientPlayerEntity clientPlayerEntity, Vec3d end) {
    Vec3d start =
        new Vec3d(
            clientPlayerEntity.getX(), clientPlayerEntity.getEyeY(), clientPlayerEntity.getZ());
    return instance.world != null
        && raycast(start, end, ShapeType.COLLIDER, FluidHandling.NONE).getType() != Type.BLOCK;
  }

  private static boolean canEyePos(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
    boolean flag;
    if (true) {
      double z = vec3d.z;
      double y = vec3d.y;
      double x = vec3d.x;
      flag = canEyePos(clientPlayerEntity, x, y, z);
    } else {
      double z2 = vec3d.z;
      double y2 = vec3d.y;
      double x2 = vec3d.x;
      if (canEyePos(clientPlayerEntity, x2, y2, z2)) {
        double doubleValue = vec3d.y + 0.0;
        double z3 = vec3d.z;
        double y3 = doubleValue;
        double x3 = vec3d.x;
        if (canEyePos(clientPlayerEntity, x3, y3, z3)) {
          doubleValue = vec3d.y - 0.0;
          double z4 = vec3d.z;
          double y4 = doubleValue;
          double x4 = vec3d.x;
          if (canEyePos(clientPlayerEntity, x4, y4, z4)) {
            double doubleValue2 = vec3d.x + 0.0;
            double z5 = vec3d.z;
            double y5 = vec3d.y;
            double x5 = doubleValue2;
            if (canEyePos(clientPlayerEntity, x5, y5, z5)) {
              doubleValue2 = vec3d.x - 0.0;
              double z6 = vec3d.z;
              double y6 = vec3d.y;
              double x6 = doubleValue2;
              if (canEyePos(clientPlayerEntity, x6, y6, z6)) {
                double doubleValue3 = vec3d.z + 0.0;
                double z7 = doubleValue3;
                double y7 = vec3d.y;
                double x7 = vec3d.x;
                if (canEyePos(clientPlayerEntity, x7, y7, z7)) {
                  doubleValue3 = vec3d.z - 0.0;
                  double z8 = doubleValue3;
                  double y8 = vec3d.y;
                  double x8 = vec3d.x;
                  if (canEyePos(clientPlayerEntity, x8, y8, z8)) {
                    return true;
                  }
                }
              }
            }
          }
        }
      }
      flag = false;
    }
    return flag;
  }

  public static List<Vec3d> computeDistance(Box box) {
    ArrayList arrayList = new ArrayList();
    box = box.offset(-0.01F, -0.01F, -0.01F);
    double[] doubleValues =
        new double[] {box.maxX - box.minX, box.maxY - box.minY, (box.maxY - box.minY) / 1.05};
    double[] doubleValues2 =
        new double[] {box.minX + doubleValues[0] / 2.0, box.minY, box.minZ + doubleValues[0] / 2.0};
    double[] doubleValues3 = new double[] {box.minX, box.minY, box.minZ};
    double[] doubleValues4 = new double[] {box.maxX, box.maxY, box.maxZ};
    float floatValue =
        (float)
                Math.sqrt(
                    doubleValues[0] * doubleValues[0]
                        + doubleValues[0] * doubleValues[0]
                        + doubleValues[0] * doubleValues[0])
            / 2.0F;
    ClientPlayerEntity player = instance.player;
    if (player == null) {
      return null;
    }
    Vec3d vec3d = new Vec3d(player.getX(), player.getY(), player.getZ());
    float floatValue2 =
        (float)
            ((1.0
                    - Math.min(
                        vec3d.distanceTo(
                                new Vec3d(doubleValues2[0], doubleValues2[1], doubleValues2[2]))
                            / 5.0,
                        1.0))
                * Math.min(
                    vec3d.distanceTo(new Vec3d(doubleValues2[0], player.getY(), doubleValues2[2]))
                        / 0.6F,
                    1.0));
    int intValue = computeCount(5, 17, floatValue2);
    int intValue2 = computeCount(6, 24, floatValue2);
    int[] intValues = IntStream.range(0, intValue).toArray();
    int length = intValues.length;
    for (int index = 0; index < length; index++) {
      Integer intValue3 = intValues[index];
      double x =
          computeDistance(
              doubleValues3[0], doubleValues4[0], (float) intValue3.intValue() / (intValue - 1));
      int[] intValues2 = IntStream.range(0, intValue).toArray();
      int length2 = intValues2.length;
      for (int index2 = 0; index2 < length2; index2++) {
        Integer intValue4 = intValues2[index2];
        double z =
            computeDistance(
                doubleValues3[2], doubleValues4[2], (float) intValue4.intValue() / (intValue - 1));
        int[] intValues3 = IntStream.range(0, intValue2).toArray();
        int length3 = intValues3.length;
        for (int index3 = 0; index3 < length3; index3++) {
          Integer intValue5 = intValues3[index3];
          double y =
              computeDistance(
                  doubleValues3[1],
                  doubleValues4[1],
                  (float) intValue5.intValue() / (intValue2 - 1));
          Vec3d vec3d2 = new Vec3d(x, y, z);
          if (((intValue3 == 0 || intValue3 == intValue - 1)
                  || (intValue4 == 0 || intValue4 == intValue - 1)
                  || (intValue5 == 0 || intValue5 == intValue2 - 1))
              && !(vec3d.distanceTo(vec3d2.add(0.0, -player.getEyeHeight(EntityPose.STANDING), 0.0))
                  < floatValue)) {
            if (canEyePos(player, vec3d2) && !arrayList.add(vec3d2)) {
              break;
            }
          }
        }
      }
    }
    return arrayList;
  }

  private static double sqrt(Vec3d vec3d, Vec3d vec3d2) {
    double doubleValue;
    double doubleValue2;
    double doubleValue3;
    return Math.sqrt(
        (doubleValue = vec3d.x - vec3d2.x) * doubleValue
            + (doubleValue2 = vec3d.y - vec3d2.y) * doubleValue2
            + (doubleValue3 = vec3d.z - vec3d2.z) * doubleValue3);
  }

  public static Vec3d getBestVector3dOnEntityBox(Box box) {
    return getBestVector3dOnEntityBox(box, true);
  }

  public static Vec3d getBestVector3dOnEntityBox(Box box, boolean flag) {
    if (box == null) {
      return instance.player.getEyePos();
    }
    double[] doubleValues =
        new double[] {box.maxX - box.minX, box.maxY - box.minY, (box.maxY - box.minY) / 1.1F};
    double[] doubleValues2 =
        new double[] {box.minX + doubleValues[0] / 2.0, box.minY, box.minZ + doubleValues[0] / 2.0};
    double[] doubleValues3 = new double[] {instance.player.getY() - doubleValues2[1], 0.0};
    double doubleValue = doubleValues2[0];
    double doubleValue2 = doubleValues2[2];
    ClientPlayerEntity player = instance.player;
    doubleValues3[1] = getX(player, doubleValue, doubleValue2);
    double doubleValue3 =
        min(
            TweenEasings.QUART_OUT.computeDistance(
                (doubleValues3[1] - doubleValues[0] / 2.0) / (5.0 + doubleValues[0] / 2.0)),
            0.1,
            0.95);
    double doubleValue4 = min(doubleValue3 * doubleValue3, 0.0, 1.0);
    double doubleValue5 =
        min(
            doubleValues[2] / 2.0 * doubleValue4
                + doubleValues[2] / 2.0 * min(doubleValues3[0] + doubleValue4, 0.0, 1.0),
            0.0,
            doubleValues[2]);
    Vec3d vec3d = new Vec3d(doubleValues2[0], doubleValues2[1] + doubleValue5, doubleValues2[2]);
    if (!flag) {
      Vec3d end = vec3d;
      ClientPlayerEntity player2 = instance.player;
      if (!canX(player2, end)) {
        vec3d = vec3d.add(0.0, -doubleValue5 / 2.0, 0.0);
      }
    }
    if (!(doubleValues[1] <= 1.0)) {
      if (!flag) {
        Vec3d end2 = vec3d;
        ClientPlayerEntity player3 = instance.player;
        if (canX(player3, end2)) {
          return vec3d;
        }
      }
      var list = computeDistance(box);
      float floatValue =
          1.0F - (float) Math.max(Math.min((doubleValues3[1] - 2.0) / 3.0, 1.0), 0.0);
      Vec3d vec3d2 =
          new Vec3d(
              instance.player.getX(),
              instance.player.getY()
                  + 0.6F
                  + computeDistance(doubleValue5, doubleValue5 / 2.5, floatValue),
              instance.player.getZ());
      if (list != null && list.size() > 1) {
        list.sort(
            Comparator.comparing(
                vec3d3 -> {
                  return sqrt(vec3d2, vec3d3);
                }));
      }
      return list != null && !list.isEmpty() ? list.getFirst() : vec3d;
    } else {
      return vec3d;
    }
  }

  private TargetSelector() {
    throw new UnsupportedOperationException(elementCodec);
  }
}
