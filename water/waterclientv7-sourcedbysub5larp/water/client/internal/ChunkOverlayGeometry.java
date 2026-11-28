package water.client.internal;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Set;

final class ChunkOverlayGeometry {
  static void getRed(
      ColoredWorldMesh coloredWorldMesh,
      ColoredWorldMesh coloredWorldMesh2,
      Set<ChunkRenderCache.ChunkPosition> set,
      ChunkRenderCache.ChunkPosition chunkPosition,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      Color color,
      float floatValue) {
    int x2 = chunkPosition.x();
    int z2 = chunkPosition.z();
    boolean[] flags =
        new boolean[] {
          !set.contains(new ChunkRenderCache.ChunkPosition(x2, z2 - 1)),
          !set.contains(new ChunkRenderCache.ChunkPosition(x2 + 1, z2)),
          !set.contains(new ChunkRenderCache.ChunkPosition(x2, z2 + 1)),
          !set.contains(new ChunkRenderCache.ChunkPosition(x2 - 1, z2))
        };
    ArrayList arrayList = new ArrayList();
    ArrayList arrayList2 = new ArrayList();
    ChunkOverlayGeometry.Point[] pointArray = new ChunkOverlayGeometry.Point[4];
    ChunkOverlayGeometry.Point[] pointArray2 = new ChunkOverlayGeometry.Point[4];
    for (int index = 0; index < 4; index++) {
      double doubleValue4 = flags[index] && flags[(index + 3) % 4] ? 1.25 : 0.0;
      double doubleValue5 =
          doubleValue + (index != 0 && index != 3 ? 16.0 - doubleValue4 : doubleValue4);
      double doubleValue6 = doubleValue3 + (index < 2 ? doubleValue4 : 16.0 - doubleValue4);
      int intValue = doubleValue4 > 0.0 ? 10 : 0;
      ChunkOverlayGeometry.Point point = null;
      for (int index2 = 0; index2 <= intValue; index2++) {
        double doubleValue7 =
            Math.PI
                + index * Math.PI / 2.0
                + (intValue == 0 ? 0.0 : index2 * Math.PI / (2 * intValue));
        ChunkOverlayGeometry.Point point2 =
            new ChunkOverlayGeometry.Point(
                doubleValue5 + Math.cos(doubleValue7) * doubleValue4,
                doubleValue6 + Math.sin(doubleValue7) * doubleValue4);
        arrayList.add(point2);
        if (index2 == 0) {
          pointArray[index] = point2;
        }
        if (point != null) {
          arrayList2.add(new ChunkOverlayGeometry.Point[] {point, point2});
        }
        point = point2;
      }
      pointArray2[index] = point;
    }
    for (int index3 = 0; index3 < arrayList.size(); index3++) {
      ChunkOverlayGeometry.Point point3 = (ChunkOverlayGeometry.Point) arrayList.get(index3);
      ChunkOverlayGeometry.Point point4 =
          (ChunkOverlayGeometry.Point) arrayList.get((index3 + 1) % arrayList.size());
      coloredWorldMesh.vertex(doubleValue + 8.0, doubleValue2, doubleValue3 + 8.0, color);
      coloredWorldMesh.vertex(point3.x, doubleValue2, point3.z, color);
      coloredWorldMesh.vertex(point4.x, doubleValue2, point4.z, color);
    }
    Color color2 =
        new Color(
            Math.min(255, color.getRed() + 30),
            Math.min(255, color.getGreen() + 30),
            Math.min(255, color.getBlue() + 30),
            Math.clamp(Math.round(190.0F * floatValue), 0, 255));
    for (int index4 = 0; index4 < 4; index4++) {
      ChunkOverlayGeometry.Point point5 = pointArray2[index4];
      ChunkOverlayGeometry.Point point6 = pointArray[(index4 + 1) % 4];
      if (flags[index4]) {
        arrayList2.add(new ChunkOverlayGeometry.Point[] {point5, point6});
      } else if (index4 == 0 || index4 == 3) {
        Color color3 =
            new Color(
                color2.getRed(),
                color2.getGreen(),
                color2.getBlue(),
                Math.round(32.0F * floatValue));
        coloredWorldMesh2.vertex(point5.x, doubleValue2 + 0.005, point5.z, color3);
        coloredWorldMesh2.vertex(point6.x, doubleValue2 + 0.005, point6.z, color3);
      }
    }
    for (ChunkOverlayGeometry.Point[] pointArray3 :
        (java.lang.Iterable<ChunkOverlayGeometry.Point[]>) (java.lang.Iterable<?>) arrayList2) {
      ChunkOverlayGeometry.Point point7 = pointArray3[0];
      ChunkOverlayGeometry.Point point8 = pointArray3[1];
      getRed(coloredWorldMesh, point7, point8, (doubleValue2 + 0.01), color2);
    }
  }

  private static void getRed(
      ColoredWorldMesh coloredWorldMesh,
      ChunkOverlayGeometry.Point point,
      ChunkOverlayGeometry.Point point2,
      double doubleValue,
      Color color) {
    double doubleValue2 = Math.hypot(point2.x - point.x, point2.z - point.z);
    if (!(doubleValue2 < 1.0E-8)) {
      double doubleValue3 = -(point2.z - point.z) / doubleValue2;
      double doubleValue4 = (point2.x - point.x) / doubleValue2;
      Color color2 = new Color(color.getRed(), color.getGreen(), color.getBlue(), 0);
      double[] doubleValues = new double[] {-0.16, -0.045, 0.045, 0.16};
      Color[] colorArray = new Color[] {color2, color, color, color2};
      for (int index = 0; index < 3; index++) {
        double doubleValue5 = doubleValues[index];
        double doubleValue6 = doubleValues[index + 1];
        coloredWorldMesh.vertex(
            point.x + doubleValue3 * doubleValue5,
            doubleValue,
            point.z + doubleValue4 * doubleValue5,
            colorArray[index]);
        coloredWorldMesh.vertex(
            point2.x + doubleValue3 * doubleValue5,
            doubleValue,
            point2.z + doubleValue4 * doubleValue5,
            colorArray[index]);
        coloredWorldMesh.vertex(
            point2.x + doubleValue3 * doubleValue6,
            doubleValue,
            point2.z + doubleValue4 * doubleValue6,
            colorArray[index + 1]);
        coloredWorldMesh.vertex(
            point.x + doubleValue3 * doubleValue5,
            doubleValue,
            point.z + doubleValue4 * doubleValue5,
            colorArray[index]);
        coloredWorldMesh.vertex(
            point2.x + doubleValue3 * doubleValue6,
            doubleValue,
            point2.z + doubleValue4 * doubleValue6,
            colorArray[index + 1]);
        coloredWorldMesh.vertex(
            point.x + doubleValue3 * doubleValue6,
            doubleValue,
            point.z + doubleValue4 * doubleValue6,
            colorArray[index + 1]);
      }
    }
  }

  private record Point(double x, double z) {}
}
