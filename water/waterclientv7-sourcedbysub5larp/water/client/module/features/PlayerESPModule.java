package water.client.module.features;

import com.mojang.authlib.GameProfile;
import dev.wateroffline.OfflineReflection;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import water.client.internal.BoxIndices;
import water.client.internal.ColoredWorldMesh;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class PlayerESPModule extends FeatureModule {
  public static PlayerESPModule INSTANCE;
  private final SettingValue<Boolean> skeletonSetting = new SettingValue<>("Skeleton", false);
  private final SettingValue<Boolean> skeletonFillSetting =
      new SettingValue<>("Skeleton Fill", false).visibleWhen(() -> this.skeletonSetting.getValue());
  private final SettingValue<Color> skeletonColorSetting =
      new SettingValue<>("Skeleton Color", Color.WHITE)
          .visibleWhen(() -> this.skeletonSetting.getValue());
  private final Map<UUID, PlayerESPModule.PlayerBoxes> playerBoxessByUUID = new HashMap<>();
  private Object object;
  private ColoredWorldMesh coloredWorldMesh;
  private ColoredWorldMesh primaryColoredWorldMesh;
  private final SettingValue<Double> fillAlphaSetting =
      new SettingValue<>("Fill Alpha", 180.0, 0.0, 255.0);
  private final SettingValue<Double> rangeSetting = new SettingValue<>("Range", 256.0, 16.0, 512.0);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", false);
  private final SettingValue<Boolean> arrowsSetting = new SettingValue<>("Arrows", false);
  private final SettingValue<Double> tracerWidthSetting =
      new SettingValue<>("Tracer Width", 0.5, 0.1, 2.0);
  private final SettingValue<Double> arrowSizeSetting =
      new SettingValue<>("Arrow Size", 3.0, 1.0, 8.0);
  private final SettingValue<Color> fillColorSetting =
      new SettingValue<>("Fill color", new Color(255, 0, 0));
  private final SettingValue<Color> tracerColorSetting =
      new SettingValue<>("Tracer color", new Color(255, 0, 0));
  private StorageRenderer.Batch batch;
  private StorageRenderer.Batch primaryBatch;
  private static final long o = 250000000L;

  public boolean isEnabledForSkeletonSetting() {
    return this.isEnabled() && this.skeletonSetting.getValue();
  }

  public void captureSkeleton(
      PlayerEntity playerEntity2, BipedEntityModel<?> model, MatrixStack matrices) {
    if (this.isEnabledForSkeletonSetting()
        && playerEntity2 != instance.player
        && playerEntity2.isAlive()
        && !playerEntity2.isSpectator()) {
      if (!(playerEntity2.squaredDistanceTo(instance.player)
          > this.rangeSetting.getValue() * this.rangeSetting.getValue())) {
        if (this.object != instance.world) {
          this.playerBoxessByUUID.clear();
          this.object = instance.world;
        }
        ArrayList boxes2 = new ArrayList(6);
        for (ModelPart modelPart :
            new ModelPart[] {
              model.head, model.body, model.leftArm, model.rightArm, model.leftLeg, model.rightLeg
            }) {
          modelPart.forEachCuboid(
              matrices,
              (entry, text, intValue, cuboid) -> {
                float x2 = cuboid.minX / 16.0F;
                float y2 = cuboid.minY / 16.0F;
                float z2 = cuboid.minZ / 16.0F;
                float x3 = cuboid.maxX / 16.0F;
                float y3 = cuboid.maxY / 16.0F;
                float z3 = cuboid.maxZ / 16.0F;
                Vector3f[] vector3fArray =
                    new Vector3f[] {
                      new Vector3f(x2, y2, z2),
                      new Vector3f(x3, y2, z2),
                      new Vector3f(x3, y2, z3),
                      new Vector3f(x2, y2, z3),
                      new Vector3f(x2, y3, z2),
                      new Vector3f(x3, y3, z2),
                      new Vector3f(x3, y3, z3),
                      new Vector3f(x2, y3, z3)
                    };
                for (Vector3f v : vector3fArray) {
                  entry.getPositionMatrix().transformPosition(v);
                }
                boxes2.add(vector3fArray);
              });
        }
        this.playerBoxessByUUID.put(
            playerEntity2.getUuid(), new PlayerESPModule.PlayerBoxes(boxes2, System.nanoTime()));
      }
    }
  }

  private void drawSkeleton(MatrixStack matrixStack, List list) {
    java.awt.Color color2;
    if (this.object != instance.world) {
      this.playerBoxessByUUID.clear();
      this.object = instance.world;
    }
    long longValue = System.nanoTime();
    var set = this.playerBoxessByUUID.entrySet();
    set.removeIf(entry -> longValue - entry.getValue().time() > o);
    if (this.coloredWorldMesh == null) {
      this.coloredWorldMesh = new ColoredWorldMesh(true);
    }
    if (this.primaryColoredWorldMesh == null) {
      this.primaryColoredWorldMesh = new ColoredWorldMesh(false);
    }
    this.coloredWorldMesh.begin(matrixStack);
    if (this.skeletonFillSetting.getValue()) {
      this.primaryColoredWorldMesh.begin(matrixStack);
    }
    for (PlayerESPModule.PlayerBox playerBox :
        (java.lang.Iterable<PlayerESPModule.PlayerBox>) (java.lang.Iterable<?>) list) {
      PlayerESPModule.PlayerBoxes playerBoxes =
          this.playerBoxessByUUID.get(playerBox.playerEntity.getUuid());
      if (playerBoxes != null) {
        label52:
        {
          if (FriendsModule.matchesStateForEspColorSetting()) {
            PlayerEntity playerEntity2 = playerBox.playerEntity;
            if (FriendsModule.isEnabledForINSTANCE(this.computeGetClass(playerEntity2))) {
              color2 = FriendsModule.getFriendColor();
              break label52;
            }
          }
          color2 = this.skeletonColorSetting.getValue();
        }
        Color color3 = color2;
        for (Vector3f[] vector3fArray : playerBoxes.boxes()) {
          for (int index : BoxIndices.COUNT_ARRAY) {
            Vector3f vector3f = vector3fArray[index];
            this.coloredWorldMesh.vertex(
                playerBox.x + vector3f.x,
                playerBox.y + vector3f.y,
                playerBox.z + vector3f.z,
                color3);
          }
          if (this.skeletonFillSetting.getValue()) {
            for (int index2 : BoxIndices.COUNT_ARRAYCountArray) {
              Vector3f vector3f2 = vector3fArray[index2];
              this.primaryColoredWorldMesh.vertex(
                  playerBox.x + vector3f2.x,
                  playerBox.y + vector3f2.y,
                  playerBox.z + vector3f2.z,
                  playerBox.color);
            }
          }
        }
      }
    }
    if (this.skeletonFillSetting.getValue()) {
      this.primaryColoredWorldMesh.flush(false);
    }
    this.coloredWorldMesh.flush(false);
  }

  public PlayerESPModule() {
    super("Player ESP", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.skeletonSetting);
    this.addSetting(this.skeletonFillSetting);
    this.addSetting(this.skeletonColorSetting);
    this.addSetting(this.fillAlphaSetting);
    this.addSetting(this.rangeSetting);
    this.addSetting(this.tracersSetting);
    this.addSetting(this.arrowsSetting);
    this.addSetting(this.tracerWidthSetting);
    this.addSetting(this.arrowSizeSetting);
    this.addSetting(this.fillColorSetting);
    this.addSetting(this.tracerColorSetting);
  }

  @Override
  public void onEnable() {
    this.playerBoxessByUUID.clear();
    this.object = instance.world;
    this.batch = StorageRenderer.getBatch();
    this.primaryBatch = StorageRenderer.getBatch();
  }

  @Override
  public void onDisable() {
    this.playerBoxessByUUID.clear();
    this.object = null;
    if (this.coloredWorldMesh != null) {
      this.coloredWorldMesh.close();
      this.coloredWorldMesh = null;
    }
    if (this.primaryColoredWorldMesh != null) {
      this.primaryColoredWorldMesh.close();
      this.primaryColoredWorldMesh = null;
    }
    if (this.batch != null) {
      this.batch.close();
      this.batch = null;
    }
    if (this.primaryBatch != null) {
      this.primaryBatch.close();
      this.primaryBatch = null;
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        if (this.batch == null) {
          this.batch = StorageRenderer.getBatch();
        }
        if (this.primaryBatch == null) {
          this.primaryBatch = StorageRenderer.getBatch();
        }
        Vec3d methods = StorageRenderer.getMethods(camera);
        StorageRenderer.normalize(camera);
        double x2 = methods.x;
        double y2 = methods.y;
        double z2 = methods.z;
        double doubleValue = this.rangeSetting.getValue() * this.rangeSetting.getValue();
        double value = this.fillAlphaSetting.getValue();
        int intValue = this.max(value);
        boolean value2 = this.tracersSetting.getValue();
        FreecamModule.isEnabled(methods, floatValue);
        Vec3d vec = StorageRenderer.normalize(StorageRenderer.getCamera()).multiply(0.1);
        ArrayList arrayList = new ArrayList();
        for (PlayerEntity playerEntity2 : instance.world.getPlayers()) {
          if (playerEntity2 != instance.player
              && playerEntity2.isAlive()
              && !playerEntity2.isSpectator()) {
            boolean flag;
            label98:
            {
              if (FriendsModule.matchesStateForEspColorSetting()) {
                if (FriendsModule.isEnabledForINSTANCE(this.computeGetClass(playerEntity2))) {
                  flag = true;
                  break label98;
                }
              }
              flag = false;
            }
            boolean flag2 = flag;
            Vec3d vec3d = this.lerp(playerEntity2, floatValue);
            double x3 = vec3d.x - x2;
            double y3 = vec3d.y - y2;
            double z3 = vec3d.z - z2;
            if (!(x3 * x3 + y3 * y3 + z3 * z3 > doubleValue)) {
              Color color2 =
                  flag2 ? FriendsModule.getFriendColor() : this.fillColorSetting.getValue();
              Color color3 =
                  flag2 ? FriendsModule.getFriendColor() : this.tracerColorSetting.getValue();
              double y4 = y3 + playerEntity2.getHeight() * 0.5;
              double doubleValue2 = playerEntity2.getWidth() / 2.0;
              double height = playerEntity2.getHeight();
              Color alpha = this.getAlpha(color2, intValue);
              arrayList.add(
                  new PlayerESPModule.PlayerBox(
                      playerEntity2,
                      x3,
                      y3,
                      z3,
                      y4,
                      doubleValue2,
                      height,
                      alpha,
                      this.getAlpha(color3, 255)));
            }
          }
        }
        if (!arrayList.isEmpty()) {
          if (this.skeletonSetting.getValue()) {
            this.drawSkeleton(matrixStack, arrayList);
          } else {
            this.batch.begin(matrixStack);
            for (PlayerESPModule.PlayerBox playerBox :
                (java.lang.Iterable<PlayerESPModule.PlayerBox>) (java.lang.Iterable<?>) arrayList) {
              this.batch.addFilledBox(
                  playerBox.x - playerBox.distance,
                  playerBox.y,
                  playerBox.z - playerBox.distance,
                  playerBox.x + playerBox.distance,
                  playerBox.y + playerBox.primaryDistance,
                  playerBox.z + playerBox.distance,
                  playerBox.color);
            }
            this.batch.flush();
          }
          if (value2 || this.arrowsSetting.getValue()) {
            float floatValue2 = this.tracerWidthSetting.getValue().floatValue();
            boolean value3 = this.arrowsSetting.getValue();
            float floatValue3 = this.arrowSizeSetting.getValue().floatValue();
            this.primaryBatch.begin(matrixStack);
            for (PlayerESPModule.PlayerBox playerBox2 :
                (java.lang.Iterable<PlayerESPModule.PlayerBox>) (java.lang.Iterable<?>) arrayList) {
              Vec3d vec3d2 = new Vec3d(playerBox2.x, playerBox2.yDistance, playerBox2.z);
              Color primaryColor2 = playerBox2.primaryColor;
              if (value2) {
                this.primaryBatch.addTracer(
                    vec,
                    vec3d2,
                    playerBox2.y,
                    playerBox2.y + playerBox2.primaryDistance,
                    primaryColor2,
                    floatValue2);
              }
              if (value3) {
                Vec3d vec3d3 = vec3d2.subtract(vec);
                double length = vec3d3.length();
                if (!(length < 0.5)) {
                  Vec3d vec3d4 = vec3d3.normalize();
                  Vec3d vec3d5 = vec.add(vec3d4.multiply(length * 0.4));
                  Vec3d vec2 = new Vec3d(0.0, 1.0, 0.0);
                  Vec3d vec3d6 = vec3d4.crossProduct(vec2).normalize();
                  if (vec3d6.lengthSquared() < 0.001) {
                    vec3d6 = vec3d4.crossProduct(new Vec3d(1.0, 0.0, 0.0)).normalize();
                  }
                  double value4 = floatValue3 * 0.25;
                  Vec3d vec3d7 = vec3d5.add(vec3d4.multiply(value4));
                  Vec3d vec3d8 =
                      vec3d5
                          .subtract(vec3d4.multiply(value4 * 0.3))
                          .add(vec3d6.multiply((floatValue3 * 0.12)));
                  Vec3d vec3d9 =
                      vec3d5
                          .subtract(vec3d4.multiply(value4 * 0.3))
                          .subtract(vec3d6.multiply((floatValue3 * 0.12)));
                  float floatValue4 = floatValue2 + 1.5F;
                  Color color4 = getRed(primaryColor2, 255);
                  this.primaryBatch.addLine(vec3d8, vec3d7, color4, floatValue4);
                  this.primaryBatch.addLine(vec3d9, vec3d7, color4, floatValue4);
                  this.primaryBatch.addLine(
                      vec3d8, vec3d9, getRed(primaryColor2, 200), floatValue4 * 0.6F);
                }
              }
            }
            this.primaryBatch.flush();
          }
        }
      }
    }
  }

  private static Color getRed(Color color2, int intValue) {
    return new Color(
        color2.getRed(), color2.getGreen(), color2.getBlue(), Math.max(0, Math.min(255, intValue)));
  }

  private int max(double doubleValue) {
    return Math.max(0, Math.min(255, (int) Math.round(doubleValue)));
  }

  private Color getAlpha(Color color2, int intValue) {
    int intValue2 = Math.max(0, Math.min(255, Math.round(color2.getAlpha() / 255.0F * intValue)));
    return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), intValue2);
  }

  private Vec3d lerp(PlayerEntity playerEntity2, float deltaTicks) {
    try {
      return playerEntity2.getLerpedPos(deltaTicks);
    } catch (Throwable failure) {
      return new Vec3d(
          MathHelper.lerp(deltaTicks, playerEntity2.lastRenderX, playerEntity2.getX()),
          MathHelper.lerp(deltaTicks, playerEntity2.lastRenderY, playerEntity2.getY()),
          MathHelper.lerp(deltaTicks, playerEntity2.lastRenderZ, playerEntity2.getZ()));
    }
  }

  private String computeGetClass(PlayerEntity playerEntity2) {
    if (playerEntity2 == null) {
      return "";
    }
    try {
      GameProfile gameProfile = playerEntity2.getGameProfile();
      if (gameProfile != null) {
        try {
          if (OfflineReflection.invoke(
                      gameProfile.getClass().getMethod("getName"), gameProfile, new Object[0])
                  instanceof String text
              && !text.isBlank()) {
            return text;
          }
        } catch (Throwable failure) {
        }
        try {
          if (OfflineReflection.invoke(
                      gameProfile.getClass().getMethod("name"), gameProfile, new Object[0])
                  instanceof String text2
              && !text2.isBlank()) {
            return text2;
          }
        } catch (Throwable failure2) {
        }
      }
    } catch (Throwable failure3) {
    }
    return playerEntity2.getName().getString();
  }

  private static final class PlayerBox {
    final double x;
    final double y;
    final double z;
    final double yDistance;
    final double distance;
    final double primaryDistance;
    final Color color;
    final Color primaryColor;
    final PlayerEntity playerEntity;

    PlayerBox(
        PlayerEntity playerEntity2,
        double x2,
        double y2,
        double z2,
        double y3,
        double distance2,
        double primaryDistance2,
        Color color2,
        Color primaryColor2) {
      this.playerEntity = playerEntity2;
      this.x = x2;
      this.y = y2;
      this.z = z2;
      this.yDistance = y3;
      this.distance = distance2;
      this.primaryDistance = primaryDistance2;
      this.color = color2;
      this.primaryColor = primaryColor2;
    }
  }

  private record PlayerBoxes(List<Vector3f[]> boxes, long time) {}
}
