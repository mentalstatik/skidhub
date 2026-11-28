package water.client.internal;

import java.awt.Color;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

final class ElectricTargetRenderer implements AutoCloseable {
  private final ColoredWorldMesh coloredWorldMesh = new ColoredWorldMesh(false);
  private long updatedAtNanos;
  private double distance;
  private float amount;
  private double primaryDistance;

  void render(
      MatrixStack matrixStack,
      float floatValue,
      Predicate<AbstractClientPlayerEntity> predicate,
      String text,
      Color color,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      int intValue,
      double primaryDistance2) {
    this.primaryDistance = primaryDistance2;
    this.amount = Math.clamp(intValue, 0, 255) / 255.0F;
    if (this.amount != 0.0F) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Camera camera = StorageRenderer.getCamera();
      if (instance.world != null && camera != null) {
        long updatedAtNanos2 = System.nanoTime();
        if (this.updatedAtNanos != 0L) {
          this.distance =
              (this.distance
                      + Math.min(0.1, (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9)
                          * Math.toRadians(doubleValue3))
                  % 6.283185307179586;
        }
        this.updatedAtNanos = updatedAtNanos2;
        Vec3d methods = StorageRenderer.getMethods(camera);
        this.coloredWorldMesh.begin(matrixStack);
        for (AbstractClientPlayerEntity abstractClientPlayerEntity : instance.world.getPlayers()) {
          if (predicate.test(abstractClientPlayerEntity)) {
            double doubleValue4 =
                abstractClientPlayerEntity.lastRenderX
                    + (abstractClientPlayerEntity.getX() - abstractClientPlayerEntity.lastRenderX)
                        * floatValue
                    - methods.x;
            double doubleValue5 =
                abstractClientPlayerEntity.lastRenderY
                    + (abstractClientPlayerEntity.getY() - abstractClientPlayerEntity.lastRenderY)
                        * floatValue
                    - methods.y
                    + abstractClientPlayerEntity.getHeight()
                    + doubleValue2;
            double doubleValue6 =
                abstractClientPlayerEntity.lastRenderZ
                    + (abstractClientPlayerEntity.getZ() - abstractClientPlayerEntity.lastRenderZ)
                        * floatValue
                    - methods.z;
            double doubleValue7 = this.distance + abstractClientPlayerEntity.getId() * 0.37;
            if (text.equals("Electro")) {
              long longValue =
                  updatedAtNanos2 / 110000000L + abstractClientPlayerEntity.getId() * 7919L;
              for (int index = 0; index < 3; index++) {
                for (int index2 = 0; index2 < 32; index2++) {
                  double doubleValue8 = index2 / 32.0;
                  double doubleValue9 = (index2 + 1) / 32.0;
                  double doubleValue10 =
                      doubleValue7 + index * Math.PI * 2.0 / 3.0 + doubleValue8 * 1.65;
                  double doubleValue11 =
                      doubleValue7 + index * Math.PI * 2.0 / 3.0 + doubleValue9 * 1.65;
                  long longValue2 = longValue + index * 97 + index2;
                  double doubleValue12 = doubleValue + computeDistance(longValue2) * 0.035;
                  long longValue3 = longValue + index * 97 + index2 + 1L;
                  double doubleValue13 = doubleValue + computeDistance(longValue3) * 0.035;
                  long longValue4 = longValue + index * 131 + index2 + 300L;
                  double doubleValue14 = doubleValue5 + computeDistance(longValue4) * 0.025;
                  long longValue5 = longValue + index * 131 + index2 + 301L;
                  double doubleValue15 = doubleValue5 + computeDistance(longValue5) * 0.025;
                  double x = doubleValue4 + Math.sin(doubleValue10) * doubleValue12;
                  double z = doubleValue6 - Math.cos(doubleValue10) * doubleValue12;
                  double x2 = doubleValue4 + Math.sin(doubleValue11) * doubleValue13;
                  double z2 = doubleValue6 - Math.cos(doubleValue11) * doubleValue13;
                  float floatValue2 = (float) (0.2 + 0.8 * doubleValue8);
                  this.getRed(
                      x,
                      doubleValue14,
                      z,
                      x2,
                      doubleValue15,
                      z2,
                      (0.008 + 0.007 * doubleValue8),
                      color,
                      floatValue2);
                }
              }
            } else if (text.equals("Solar")) {
              for (int index3 = 0; index3 < 96; index3++) {
                double doubleValue16 = doubleValue7 + index3 * Math.PI / 48.0;
                double doubleValue17 = doubleValue7 + (index3 + 1) * Math.PI / 48.0;
                double x3 = doubleValue4 + Math.sin(doubleValue16) * doubleValue;
                double z3 = doubleValue6 - Math.cos(doubleValue16) * doubleValue;
                double x4 = doubleValue4 + Math.sin(doubleValue17) * doubleValue;
                double z4 = doubleValue6 - Math.cos(doubleValue17) * doubleValue;
                this.getRed(x3, doubleValue5, z3, x4, doubleValue5, z4, 0.014, color, 0.9F);
              }
              for (int index4 = 0; index4 < 3; index4++) {
                for (int index5 = 0; index5 < 16; index5++) {
                  double doubleValue18 =
                      doubleValue7 * 1.5 + index4 * Math.PI * 2.0 / 3.0 - index5 * 0.025;
                  double doubleValue19 = doubleValue18 + 0.025;
                  double doubleValue20 = doubleValue * 1.12;
                  double x5 = doubleValue4 + Math.sin(doubleValue18) * doubleValue20;
                  double doubleValue21 = doubleValue5 + Math.sin(doubleValue18 * 2.0) * 0.045;
                  double z5 = doubleValue6 - Math.cos(doubleValue18) * doubleValue20;
                  double x6 = doubleValue4 + Math.sin(doubleValue19) * doubleValue20;
                  double doubleValue22 = doubleValue5 + Math.sin(doubleValue19 * 2.0) * 0.045;
                  double z6 = doubleValue6 - Math.cos(doubleValue19) * doubleValue20;
                  double doubleValue23 = 0.024 * (1.0 - index5 / 18.0);
                  float floatValue3 = 1.0F - index5 / 17.0F;
                  this.getRed(
                      x5,
                      doubleValue21,
                      z5,
                      x6,
                      doubleValue22,
                      z6,
                      doubleValue23,
                      color,
                      floatValue3);
                }
              }
            } else {
              for (int index6 = 0; index6 < 3; index6++) {
                for (int index7 = 0; index7 < 72; index7++) {
                  double doubleValue24 = index7 / 72.0;
                  double doubleValue25 =
                      doubleValue7
                          + index6 * Math.PI * 2.0 / 3.0
                          + doubleValue24 * Math.toRadians(80.0);
                  double doubleValue26 = doubleValue25 + Math.toRadians(80.0) / 72.0;
                  double x7 = doubleValue4 + Math.sin(doubleValue25) * doubleValue;
                  double z7 = doubleValue6 - Math.cos(doubleValue25) * doubleValue;
                  double x8 = doubleValue4 + Math.sin(doubleValue26) * doubleValue;
                  double z8 = doubleValue6 - Math.cos(doubleValue26) * doubleValue;
                  float floatValue4 = (float) (0.3 + 0.7 * doubleValue24);
                  this.getRed(
                      x7,
                      doubleValue5,
                      z7,
                      x8,
                      doubleValue5,
                      z8,
                      (0.008 + 0.022 * doubleValue24 * doubleValue24),
                      color,
                      floatValue4);
                }
              }
            }
          }
        }
        this.coloredWorldMesh.flush(true);
      }
    }
  }

  private static double computeDistance(long longValue) {
    longValue = (longValue ^ longValue >>> 30) * -4658895280553007687L;
    longValue = (longValue ^ longValue >>> 27) * -7723592293110705685L;
    return ((longValue ^ longValue >>> 31) & 65535L) / 32767.5 - 1.0;
  }

  private void getRed(
      double x,
      double doubleValue,
      double z,
      double x2,
      double doubleValue2,
      double z2,
      double doubleValue3,
      Color color,
      float floatValue) {
    doubleValue3 *= this.primaryDistance;
    double doubleValue4 = doubleValue3 * 3.2;
    this.getRedForColoredWorldMesh(
        x, doubleValue, z, x2, doubleValue2, z2, doubleValue4, color, floatValue);
    Color color2 =
        new Color(
            (color.getRed() + 255) / 2,
            (color.getGreen() + 255) / 2,
            (color.getBlue() + 255) / 2,
            Math.clamp((int) (Math.sqrt(floatValue) * 255.0 * this.amount), 0, 255));
    this.applyElectricTargetRenderer(x, doubleValue, z, x2, doubleValue2, z2, doubleValue3, color2);
  }

  private void getRedForColoredWorldMesh(
      double x,
      double doubleValue,
      double z,
      double x2,
      double doubleValue2,
      double z2,
      double doubleValue3,
      Color color,
      float floatValue) {
    double doubleValue4 =
        (doubleValue2 - doubleValue) * (-(z + z2) * 0.5)
            - (z2 - z) * (-(doubleValue + doubleValue2) * 0.5);
    double doubleValue5 = (z2 - z) * (-(x + x2) * 0.5) - (x2 - x) * (-(z + z2) * 0.5);
    double doubleValue6 =
        (x2 - x) * (-(doubleValue + doubleValue2) * 0.5)
            - (doubleValue2 - doubleValue) * (-(x + x2) * 0.5);
    double doubleValue7 =
        Math.sqrt(
            doubleValue4 * doubleValue4
                + doubleValue5 * doubleValue5
                + doubleValue6 * doubleValue6);
    if (!(doubleValue7 < 1.0E-8)) {
      doubleValue4 = doubleValue4 / doubleValue7 * doubleValue3;
      doubleValue5 = doubleValue5 / doubleValue7 * doubleValue3;
      doubleValue6 = doubleValue6 / doubleValue7 * doubleValue3;
      Color color2 =
          new Color(
              color.getRed(),
              color.getGreen(),
              color.getBlue(),
              Math.clamp((int) (floatValue * 140.0F * this.amount), 0, 255));
      Color color3 = new Color(color.getRed(), color.getGreen(), color.getBlue(), 0);
      for (byte byteValue = -1; byteValue <= 1; byteValue += 2) {
        this.coloredWorldMesh.vertex(x, doubleValue, z, color2);
        this.coloredWorldMesh.vertex(x2, doubleValue2, z2, color2);
        this.coloredWorldMesh.vertex(
            x2 + doubleValue4 * byteValue,
            doubleValue2 + doubleValue5 * byteValue,
            z2 + doubleValue6 * byteValue,
            color3);
        this.coloredWorldMesh.vertex(x, doubleValue, z, color2);
        this.coloredWorldMesh.vertex(
            x2 + doubleValue4 * byteValue,
            doubleValue2 + doubleValue5 * byteValue,
            z2 + doubleValue6 * byteValue,
            color3);
        this.coloredWorldMesh.vertex(
            x + doubleValue4 * byteValue,
            doubleValue + doubleValue5 * byteValue,
            z + doubleValue6 * byteValue,
            color3);
      }
    }
  }

  private void applyElectricTargetRenderer(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      double doubleValue7,
      Color color) {
    double doubleValue8 = Math.hypot((doubleValue4 - doubleValue), (doubleValue6 - doubleValue3));
    if (!(doubleValue8 < 1.0E-8)) {
      double doubleValue9 = -(doubleValue6 - doubleValue3) / doubleValue8;
      double doubleValue10 = (doubleValue4 - doubleValue) / doubleValue8;
      for (int index = 0; index < 12; index++) {
        double doubleValue11 = index * Math.PI / 6.0;
        double doubleValue12 = (index + 1) * Math.PI / 6.0;
        double doubleValue13 = Math.cos(doubleValue11) * doubleValue7;
        double doubleValue14 = Math.cos(doubleValue12) * doubleValue7;
        double doubleValue15 = Math.sin(doubleValue11) * doubleValue7;
        double doubleValue16 = Math.sin(doubleValue12) * doubleValue7;
        this.coloredWorldMesh.vertex(
            doubleValue + doubleValue9 * doubleValue13,
            doubleValue2 + doubleValue15,
            doubleValue3 + doubleValue10 * doubleValue13,
            color);
        this.coloredWorldMesh.vertex(
            doubleValue4 + doubleValue9 * doubleValue13,
            doubleValue5 + doubleValue15,
            doubleValue6 + doubleValue10 * doubleValue13,
            color);
        this.coloredWorldMesh.vertex(
            doubleValue4 + doubleValue9 * doubleValue14,
            doubleValue5 + doubleValue16,
            doubleValue6 + doubleValue10 * doubleValue14,
            color);
        this.coloredWorldMesh.vertex(
            doubleValue + doubleValue9 * doubleValue13,
            doubleValue2 + doubleValue15,
            doubleValue3 + doubleValue10 * doubleValue13,
            color);
        this.coloredWorldMesh.vertex(
            doubleValue4 + doubleValue9 * doubleValue14,
            doubleValue5 + doubleValue16,
            doubleValue6 + doubleValue10 * doubleValue14,
            color);
        this.coloredWorldMesh.vertex(
            doubleValue + doubleValue9 * doubleValue14,
            doubleValue2 + doubleValue16,
            doubleValue3 + doubleValue10 * doubleValue14,
            color);
      }
    }
  }

  @Override
  public void close() {
    this.coloredWorldMesh.close();
  }
}
