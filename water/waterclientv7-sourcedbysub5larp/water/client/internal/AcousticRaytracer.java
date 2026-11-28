package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public class AcousticRaytracer {
  private ClientPlayerEntity clientPlayerEntity;
  private boolean enabled;
  private boolean primaryEnabled;
  private final List<Vec3d> vec3Ds;

  public AcousticRaytracer() {
    this.enabled = false;
    this.primaryEnabled = false;
    this.vec3Ds = new ArrayList<>();
  }

  public static AcousticRaytracer getAcousticRaytracer() {
    return new AcousticRaytracer();
  }

  public float[] clamp() {
    if (this.clientPlayerEntity != null && MinecraftClient.getInstance().world != null) {
      ClientWorld world = MinecraftClient.getInstance().world;
      BlockPos blockPos = this.clientPlayerEntity.getBlockPos();
      int intValue = this.primaryEnabled ? 3 : 5;
      int intValue2 = this.primaryEnabled ? 2 : 3;
      int index = 0;
      int index2 = 0;
      int index3 = 0;
      for (int index4 = -intValue; index4 <= intValue; index4++) {
        for (int index5 = -intValue2; index5 <= intValue2; index5++) {
          for (int index6 = -intValue; index6 <= intValue; index6++) {
            BlockPos pos = blockPos.add(index4, index5, index6);
            BlockState blockState = world.getBlockState(pos);
            index2++;
            if (!blockState.isAir()) {
              index++;
              if (this.enabled) {
                if (this.vec3Ds.size() < 100) {
                  this.vec3Ds.add(new Vec3d(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5));
                }
              }
            } else {
              index3++;
            }
          }
        }
      }
      float floatValue = index2 > 0 ? (float) index / index2 : 0.0F;
      float floatValue2 = MathHelper.clamp(floatValue * 2.0F, 0.0F, 1.5F);
      float floatValue3 = MathHelper.clamp(floatValue * 1.5F, 0.0F, 1.0F);
      float floatValue4 = MathHelper.clamp(1.0F - floatValue * 0.3F, 0.5F, 1.0F);
      float floatValue5 = MathHelper.clamp(1.0F - floatValue * 0.5F, 0.3F, 1.0F);
      if (this.clientPlayerEntity.isSubmergedInWater()) {
        floatValue2 *= 0.3F;
        floatValue3 *= 0.5F;
        floatValue4 *= 0.6F;
        floatValue5 *= 0.4F;
      }
      if (this.clientPlayerEntity.isInLava()) {
        floatValue2 *= 0.2F;
        floatValue3 *= 0.3F;
        floatValue4 *= 0.5F;
        floatValue5 *= 0.3F;
      }
      return new float[] {floatValue2, floatValue3, floatValue4, floatValue5};
    } else {
      return new float[] {0.0F, 0.0F, 1.0F, 1.0F};
    }
  }

  public ClientPlayerEntity getClientPlayerEntity() {
    return this.clientPlayerEntity;
  }

  public void setClientPlayerEntity(ClientPlayerEntity clientPlayerEntity2) {
    this.clientPlayerEntity = clientPlayerEntity2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void resetEnabled() {
    this.enabled = false;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public void setPrimaryEnabled(boolean primaryEnabled2) {
    this.primaryEnabled = primaryEnabled2;
  }

  public List<Vec3d> getVec3Ds() {
    return this.vec3Ds;
  }

  public static void ensureInitialized() {}
}
