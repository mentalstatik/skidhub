package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class LyricsAnimation {
  private final String string;
  private final Vec3d vec3D;
  private final long timestamp;
  private final long primaryTimestamp;
  private final float amount;
  private final float primaryAmount;
  private boolean enabled;

  public LyricsAnimation(
      String string2, Vec3d vec3D2, long timestamp2, long primaryTimestamp2, float amount2) {
    this.enabled = false;
    this.string = string2;
    this.vec3D = vec3D2;
    this.timestamp = timestamp2;
    this.primaryTimestamp = primaryTimestamp2;
    this.amount = amount2;
    this.primaryAmount = Math.random() > 0.5 ? 1.0F : -1.0F;
  }

  public Vec3d getVec3D() {
    return this.vec3D;
  }

  public void resetEnabled() {
    this.enabled = true;
  }

  public boolean matchesTimestamp(long longValue) {
    if (!this.enabled) {
      long longValue2 = longValue - this.timestamp;
      if (longValue2 < this.primaryTimestamp) {
        return false;
      }
    }
    return true;
  }

  public String getString() {
    return this.string;
  }

  public void clamp(
      MatrixStack matrixStack,
      Camera camera,
      TextRenderer textRenderer,
      String text,
      int intValue,
      long longValue) {
    long longValue2 = longValue - this.timestamp;
    if (longValue2 >= 0L) {
      if (longValue2 <= this.primaryTimestamp) {
        if (!this.enabled) {
          float floatValue = (float) longValue2;
          float floatValue2 =
              MathHelper.clamp(floatValue / (float) this.primaryTimestamp, 0.0F, 1.0F);
          double doubleValue = 0.0;
          float floatValue3 = 1.0F;
          float deg = 0.0F;
          String string2 = this.string;
          float value;
          switch (text) {
            case "Typewriter":
              if (floatValue2 < 0.3F) {
                float floatValue4 = floatValue2 / 0.3F;
                int length = this.string.length();
                int intValue2 =
                    Math.min(length, (int) Math.ceil(this.string.length() * floatValue4));
                string2 = this.string.substring(0, Math.max(1, intValue2));
                value = Math.min(1.0F, floatValue2 / 0.08F);
                double doubleValue2 = floatValue2;
                doubleValue = doubleValue2 * (this.amount * 0.2);
              } else if (floatValue2 < 0.75F) {
                string2 = this.string;
                value = 1.0F;
                double doubleValue3 = floatValue2;
                doubleValue = doubleValue3 * (this.amount * 0.2);
              } else {
                float floatValue5 = (floatValue2 - 0.75F) / 0.25F;
                int length2 = this.string.length();
                int intValue3 =
                    Math.max(0, length2 - (int) Math.floor(this.string.length() * floatValue5));
                string2 = this.string.substring(0, intValue3);
                value = 1.0F - floatValue5 * 0.7F;
                double doubleValue4 = floatValue2;
                doubleValue = doubleValue4 * (this.amount * 0.2);
              }
              break;
            case "PopScale":
              if (floatValue2 < 0.18F) {
                float floatValue6 = floatValue2 / 0.18F;
                value = computeAmount(floatValue6);
                floatValue3 = 0.35F + 0.65F * computeAmountAndPow(floatValue6);
                doubleValue = -0.04 * (1.0F - computeAmount(floatValue6));
              } else if (floatValue2 < 0.8F) {
                value = 1.0F;
                floatValue3 = 1.0F;
                doubleValue = 0.0;
              } else {
                float floatValue7 = (floatValue2 - 0.8F) / 0.2F;
                value = 1.0F - computeAmountWithAmount(floatValue7);
                floatValue3 = 1.0F - 0.05F * floatValue7;
                doubleValue = 0.03 * computeAmountWithAmount(floatValue7);
              }
              break;
            case "KineticSlide":
              if (floatValue2 < 0.2F) {
                float floatValue8 = floatValue2 / 0.2F;
                value = computeAmount(floatValue8);
                doubleValue = -0.15 * (1.0F - computeAmount(floatValue8));
                floatValue3 = 0.92F + 0.08F * floatValue8;
                floatValue = (1.0F - floatValue8) * 4.0F;
                deg = floatValue * this.primaryAmount;
              } else if (floatValue2 < 0.8F) {
                value = 1.0F;
                doubleValue = 0.0;
                floatValue3 = 1.0F;
                deg = 0.0F;
              } else {
                float floatValue9 = (floatValue2 - 0.8F) / 0.2F;
                value = 1.0F - computeAmountWithAmount(floatValue9);
                doubleValue = 0.05 * computeAmountWithAmount(floatValue9);
                floatValue3 = 1.0F - 0.04F * floatValue9;
              }
              break;
            case "Fade":
              if (floatValue2 < 0.15F) {
                value = floatValue2 / 0.15F;
              } else if (floatValue2 < 0.8F) {
                value = 1.0F;
              } else {
                value = 1.0F - (floatValue2 - 0.8F) / 0.2F;
              }
              break;
            default:
              if (floatValue2 < 0.15F) {
                float floatValue10 = floatValue2 / 0.15F;
                value = computeAmount(floatValue10);
                doubleValue = -0.06 * (1.0F - computeAmount(floatValue10));
                floatValue3 = 0.93F + 0.07F * computeAmountAndPow(floatValue10);
              } else if (floatValue2 < 0.8F) {
                value = 1.0F;
                doubleValue = 0.0;
                floatValue3 = 1.0F;
              } else {
                float floatValue11 = (floatValue2 - 0.8F) / 0.2F;
                value = 1.0F - computeAmountWithAmount(floatValue11);
                doubleValue = 0.04 * computeAmountWithAmount(floatValue11);
                floatValue3 = 1.0F - 0.03F * floatValue11;
              }
          }
          value = MathHelper.clamp(value, 0.0F, 1.0F);
          if (!(value <= 0.001F) && string2 != null && !string2.isBlank()) {
            Vec3d methods = StorageRenderer.getMethods(camera);
            double x = this.vec3D.x - methods.x;
            double y = this.vec3D.y + doubleValue - methods.y;
            double z = this.vec3D.z - methods.z;
            matrixStack.push();
            matrixStack.translate(x, y, z);
            matrixStack.multiply(camera.getRotation());
            if (deg != 0.0F) {
              matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(deg));
            }
            float x2 = 0.04F * floatValue3;
            matrixStack.scale(x2, -x2, x2);
            float width = textRenderer.getWidth(string2);
            float x3 = -width / 2.0F;
            int intValue4 = (int) (value * 255.0F);
            Matrix4f positionMatrix = matrixStack.peek().getPositionMatrix();
            Immediate entityVertexConsumers =
                MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
            textRenderer.draw(
                Text.literal(string2),
                x3,
                -3.1499999F,
                (intValue4 << 24 | intValue & 16777215),
                false,
                positionMatrix,
                entityVertexConsumers,
                TextLayerType.NORMAL,
                0,
                15728880);
            entityVertexConsumers.draw();
            matrixStack.pop();
            return;
          }
          return;
        }
      }
    }
  }

  private static float computeAmount(float floatValue) {
    return 1.0F - (float) Math.pow(1.0F - floatValue, 3.0);
  }

  private static float computeAmountWithAmount(float floatValue) {
    return (float) Math.pow(floatValue, 3.0);
  }

  private static float computeAmountAndPow(float floatValue) {
    return 1.0F
        + 2.70158F * (float) Math.pow(floatValue - 1.0F, 3.0)
        + 1.70158F * (float) Math.pow(floatValue - 1.0F, 2.0);
  }
}
