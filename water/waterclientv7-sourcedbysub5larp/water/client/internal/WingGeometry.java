package water.client.internal;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class WingGeometry {
  public static final String[] STRING_ARRAY =
      new String[] {
        "Angel",
        "Raven",
        "Dragon",
        "Phoenix",
        "Frost",
        "Seraph",
        "Celestial",
        "Bat",
        "Butterfly",
        "Crystal",
        "Void",
        "Ember",
        "Aurora",
        "Thunder",
        "Obsidian",
        "Amethyst",
        "Solar",
        "Monarch"
      };
  private static final Map<String, List<WingGeometry.Vertex>> VERTEXS_BY_STRING =
      new ConcurrentHashMap<>();
  private static final Set<String> STRINGS =
      Set.of("Angel", "Raven", "Phoenix", "Frost", "Seraph", "Celestial", "Aurora", "Solar");
  private static final Set<String> STRINGSSet =
      Set.of("Crystal", "Amethyst", "Obsidian", "Thunder");

  private WingGeometry() {}

  public static boolean matchesString(String text) {
    return STRINGS.contains(text);
  }

  public static boolean matchesStringForSTRINGSSet(String text) {
    return STRINGSSet.contains(text);
  }

  public static List<WingGeometry.Vertex> computeIfAbsent(String text) {
    return VERTEXS_BY_STRING.computeIfAbsent(text, WingGeometry::copyOf);
  }

  public static int clamp(String text, Color color, float floatValue, float floatValue2) {
    int intValue;
    switch (text) {
      case "Aurora":
        intValue = 7405521;
        break;
      case "Thunder":
        intValue = 14087167;
        break;
      case "Obsidian":
        intValue = 7827642;
        break;
      case "Amethyst":
        intValue = 16103935;
        break;
      case "Solar":
        intValue = 16773290;
        break;
      case "Monarch":
        intValue = 16764512;
        break;
      case "Raven":
        intValue = 6713472;
        break;
      case "Dragon":
        intValue = 10765141;
        break;
      case "Phoenix":
        intValue = 16758321;
        break;
      case "Frost":
        intValue = 11857919;
        break;
      case "Seraph":
        intValue = 16772304;
        break;
      case "Celestial":
        intValue = 8502783;
        break;
      case "Bat":
        intValue = 7958671;
        break;
      case "Butterfly":
        intValue = 12614399;
        break;
      case "Crystal":
        intValue = 7729376;
        break;
      case "Void":
        intValue = 9000168;
        break;
      case "Ember":
        intValue = 16737835;
        break;
      default:
        intValue = 16777215;
    }
    int intValue2 = intValue;
    switch (text) {
      case "Aurora":
        intValue = 9919976;
        break;
      case "Thunder":
        intValue = 3308013;
        break;
      case "Obsidian":
        intValue = 2235459;
        break;
      case "Amethyst":
        intValue = 8600547;
        break;
      case "Solar":
        intValue = 15895856;
        break;
      case "Monarch":
        intValue = 14574373;
        break;
      case "Phoenix":
        intValue = 13973537;
        break;
      case "Frost":
        intValue = 5541850;
        break;
      case "Celestial":
        intValue = 7624155;
        break;
      case "Butterfly":
        intValue = 4626669;
        break;
      case "Crystal":
        intValue = 4359883;
        break;
      case "Void":
        intValue = 3350611;
        break;
      case "Ember":
        intValue = 9969717;
        break;
      default:
        intValue = intValue2;
    }
    float floatValue3 = Math.clamp(floatValue, 0.0F, 1.0F);
    int intValue4 =
        Math.round(
            ((intValue2 >> 16 & 0xFF) * (1.0F - floatValue3)
                    + (intValue >> 16 & 0xFF) * floatValue3)
                * color.getRed()
                / 255.0F
                * floatValue2);
    int intValue5 =
        Math.round(
            ((intValue2 >> 8 & 0xFF) * (1.0F - floatValue3) + (intValue >> 8 & 0xFF) * floatValue3)
                * color.getGreen()
                / 255.0F
                * floatValue2);
    int intValue6 =
        Math.round(
            ((intValue2 & 0xFF) * (1.0F - floatValue3) + (intValue & 0xFF) * floatValue3)
                * color.getBlue()
                / 255.0F
                * floatValue2);
    return 0xFF000000
        | Math.clamp(intValue4, 0, 255) << 16
        | Math.clamp(intValue5, 0, 255) << 8
        | Math.clamp(intValue6, 0, 255);
  }

  private static List copyOf(String text) {
    ArrayList arrayList = new ArrayList();
    if (matchesString(text)) {
      int intValue =
          text.equals("Seraph") ? 3 : (!text.equals("Celestial") && !text.equals("Solar") ? 1 : 2);
      for (int index = 0; index < intValue; index++) {
        float floatValue = intValue == 1 ? 1.0F : 1.0F - index * 0.2F;
        float floatValue2 = index * -0.34F;
        float floatValue3 =
            !text.equals("Phoenix") && !text.equals("Solar")
                ? (text.equals("Aurora") ? 0.4F : (text.equals("Frost") ? -0.07F : 0.0F))
                : 0.24F;
        for (int index2 = 0; index2 < 16; index2++) {
          for (int index3 = 0; index3 < 12; index3++) {
            float floatValue4 = index2 / 16.0F;
            float v2 = index3 / 12.0F;
            applyWingGeometry(
                arrayList,
                computeVertex(floatValue4, v2, floatValue, floatValue2, floatValue3, index),
                computeVertex(
                    floatValue4 + 0.0625F, v2, floatValue, floatValue2, floatValue3, index),
                computeVertex(
                    floatValue4 + 0.0625F,
                    v2 + 0.083333336F,
                    floatValue,
                    floatValue2,
                    floatValue3,
                    index),
                computeVertex(
                    floatValue4, v2 + 0.083333336F, floatValue, floatValue2, floatValue3, index));
          }
        }
      }
    } else if (matchesStringForSTRINGSSet(text)) {
      for (int index4 = 0; index4 < 2; index4++) {
        for (int index5 = 0; index5 < 11; index5++) {
          double doubleValue = 0.78 - index5 * 0.145;
          double doubleValue2 =
              (1.15 + 0.8 * Math.sin((index5 + 1) / 12.0 * Math.PI)) * (index4 == 0 ? 1.0 : 0.61);
          if (text.equals("Thunder")) {
            doubleValue2 *= index5 % 2 == 0 ? 1.12 : 0.85;
          }
          float x2 = 0.13F + index4 * 0.12F;
          float y2 = 0.1F - index4 * 0.27F;
          float x3 = x2 + (float) (Math.cos(doubleValue) * doubleValue2);
          float y3 = y2 + (float) (Math.sin(doubleValue) * doubleValue2);
          float floatValue5 = index4 == 0 ? 0.125F : 0.09F;
          WingGeometry.Vertex vertex = computeVertex(x2, y2, -0.035F, index5 / 11.0F, 0.65F);
          WingGeometry.Vertex vertex2 = computeVertex(x3, y3, 0.04F, index5 / 11.0F, 1.1F);
          for (int index6 = 0; index6 < 6; index6++) {
            double doubleValue3 = index6 * Math.PI / 3.0;
            double doubleValue4 = (index6 + 1) * Math.PI / 3.0;
            WingGeometry.Vertex vertex3 =
                computeVertex(
                    (x2 + (x3 - x2) * 0.48F)
                        - (float) Math.sin(doubleValue)
                            * floatValue5
                            * (float) Math.cos(doubleValue3),
                    (y2 + (y3 - y2) * 0.48F)
                        + (float) Math.cos(doubleValue)
                            * floatValue5
                            * (float) Math.cos(doubleValue3),
                    0.04F + floatValue5 * (float) Math.sin(doubleValue3),
                    index5 / 11.0F,
                    0.62F + 0.36F * (float) Math.sin(doubleValue3));
            WingGeometry.Vertex vertex4 =
                computeVertex(
                    (x2 + (x3 - x2) * 0.48F)
                        - (float) Math.sin(doubleValue)
                            * floatValue5
                            * (float) Math.cos(doubleValue4),
                    (y2 + (y3 - y2) * 0.48F)
                        + (float) Math.cos(doubleValue)
                            * floatValue5
                            * (float) Math.cos(doubleValue4),
                    0.04F + floatValue5 * (float) Math.sin(doubleValue4),
                    index5 / 11.0F,
                    0.62F + 0.36F * (float) Math.sin(doubleValue4));
            applyWingGeometryWithListVertexVertex(arrayList, vertex, vertex4, vertex3);
            applyWingGeometryWithListVertexVertex(arrayList, vertex3, vertex4, vertex2);
          }
        }
      }
    } else if (text.equals("Void")) {
      for (int index7 = 0; index7 < 9; index7++) {
        double doubleValue5 = -1.08 + index7 * 0.19;
        double doubleValue6 = 1.25 + 0.55 * Math.sin(index7 / 8.0 * Math.PI);
        float x4 = (float) (0.15 + Math.cos(doubleValue5) * doubleValue6);
        float y4 = (float) (0.16 + Math.sin(doubleValue5) * doubleValue6);
        WingGeometry.Vertex vertex5 = computeVertex(0.12F, 0.12F, 0.0F, 0.2F, 0.7F);
        WingGeometry.Vertex vertex6 = computeVertex(x4, y4, 0.035F, index7 / 8.0F, 1.0F);
        WingGeometry.Vertex vertex7 =
            computeVertex(x4 * 0.56F - 0.11F, y4 * 0.56F, 0.12F, index7 / 8.0F, 0.95F);
        WingGeometry.Vertex vertex8 =
            computeVertex(x4 * 0.56F + 0.11F, y4 * 0.56F, -0.015F, index7 / 8.0F, 0.55F);
        applyWingGeometry(arrayList, vertex5, vertex7, vertex6);
        applyWingGeometry(arrayList, vertex5, vertex6, vertex8);
      }
    } else if (!text.equals("Butterfly") && !text.equals("Monarch")) {
      double[][] doubleValuesArray =
          text.equals("Bat")
              ? new double[][] {
                {0.08, -0.12},
                {0.48, -0.75},
                {0.75, -0.26},
                {1.24, -0.52},
                {1.39, 0.02},
                {1.95, 0.54},
                {1.45, 0.77},
                {0.65, 0.45},
                {0.08, -0.12}
              }
              : (text.equals("Ember")
                  ? new double[][] {
                    {0.08, -0.16},
                    {0.57, -0.88},
                    {1.06, -0.42},
                    {1.68, -0.34},
                    {2.05, 0.67},
                    {1.53, 0.98},
                    {0.62, 0.57},
                    {0.08, -0.16}
                  }
                  : new double[][] {
                    {0.16, -0.45},
                    {0.6, -0.67},
                    {1.2, -0.42},
                    {1.85, 0.12},
                    {2.05, 0.9},
                    {1.12, 0.68},
                    {0.52, 0.52},
                    {0.16, -0.45}
                  });
      for (int index8 = 0; index8 < doubleValuesArray.length - 1; index8++) {
        for (int index9 = 0; index9 < 10; index9++) {
          applyWingGeometry(
              arrayList,
              computeVertex(0.25F, 0.18F, 0.035F, 0.2F, 0.88F),
              computeVertex(
                  doubleValuesArray[index8], doubleValuesArray[index8 + 1], index9 / 10.0F),
              computeVertex(
                  doubleValuesArray[index8], doubleValuesArray[index8 + 1], (index9 + 1) / 10.0F));
        }
      }
    } else {
      float floatValue6 = text.equals("Monarch") ? 0.9F : 0.68F;
      computeVertex(arrayList, 0.85F, 0.45F, 0.86F, floatValue6, 0.18F);
      computeVertex(arrayList, 0.64F, -0.55F, 0.58F, 0.52F, -0.32F);
    }
    return List.copyOf(arrayList);
  }

  private static WingGeometry.Vertex computeVertex(
      float floatValue,
      float v2,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    return new WingGeometry.Vertex(
        (floatValue * 1.75F * floatValue2),
        ((0.85F - v2 * 2.3F) * floatValue2 + floatValue3 + floatValue4 * floatValue),
        (float) (0.12 * Math.sin(Math.PI * floatValue) + 0.035 * Math.sin(Math.PI * v2))
            + 0.035F * intValue,
        0.5F + floatValue * 0.5F,
        v2,
        1.0F);
  }

  private static WingGeometry.Vertex computeVertex(
      float x2, float y2, float z2, float v2, float shade2) {
    return new WingGeometry.Vertex(x2, y2, z2, 0.0F, v2, shade2);
  }

  private static WingGeometry.Vertex computeVertex(
      double[] doubleValues, double[] doubleValues2, float v2) {
    float floatValue = 1.0F - 0.22F * (float) Math.sin(Math.PI * v2);
    return computeVertex(
        (float)
            (0.25
                + (doubleValues[0] + (doubleValues2[0] - doubleValues[0]) * v2 - 0.25)
                    * floatValue),
        (float)
            (0.18
                + (doubleValues[1] + (doubleValues2[1] - doubleValues[1]) * v2 - 0.18)
                    * floatValue),
        0.0F,
        v2,
        0.54F + 0.17F * (float) Math.sin(Math.PI * v2));
  }

  private static void computeVertex(
      List list,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    for (int index = 0; index < 48; index++) {
      WingGeometry.Vertex vertex =
          computeVertex(
              floatValue,
              floatValue2,
              floatValue3,
              floatValue4,
              floatValue5,
              index * Math.PI / 24.0);
      WingGeometry.Vertex vertex2 =
          computeVertex(
              floatValue,
              floatValue2,
              floatValue3,
              floatValue4,
              floatValue5,
              (index + 1) * Math.PI / 24.0);
      applyWingGeometry(list, computeVertex(0.1F, 0.04F, 0.035F, 0.3F, 0.95F), vertex, vertex2);
    }
  }

  private static WingGeometry.Vertex computeVertex(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      double doubleValue) {
    float floatValue6 = floatValue3 * (float) Math.cos(doubleValue);
    float floatValue7 = floatValue4 * (float) Math.sin(doubleValue);
    return computeVertex(
        floatValue
            + floatValue6 * (float) Math.cos(floatValue5)
            - floatValue7 * (float) Math.sin(floatValue5),
        floatValue2
            + floatValue6 * (float) Math.sin(floatValue5)
            + floatValue7 * (float) Math.cos(floatValue5),
        0.0F,
        (float) (0.5 + 0.5 * Math.sin(doubleValue)),
        0.62F + 0.25F * (float) Math.abs(Math.sin(doubleValue * 4.0)));
  }

  private static void applyWingGeometry(
      List<WingGeometry.Vertex> list,
      WingGeometry.Vertex vertex,
      WingGeometry.Vertex vertex2,
      WingGeometry.Vertex vertex3) {
    list.add(vertex);
    list.add(vertex2);
    list.add(vertex3);
  }

  private static void applyWingGeometryWithListVertexVertex(
      List<WingGeometry.Vertex> list,
      WingGeometry.Vertex vertex,
      WingGeometry.Vertex vertex2,
      WingGeometry.Vertex vertex3) {
    list.add(new WingGeometry.Vertex(vertex.x, vertex.y, vertex.z, 0.0F, 0.0F, vertex.shade));
    list.add(new WingGeometry.Vertex(vertex2.x, vertex2.y, vertex2.z, 1.0F, 0.0F, vertex2.shade));
    list.add(new WingGeometry.Vertex(vertex3.x, vertex3.y, vertex3.z, 0.0F, 1.0F, vertex3.shade));
  }

  private static void applyWingGeometry(
      List<WingGeometry.Vertex> list,
      WingGeometry.Vertex vertex,
      WingGeometry.Vertex vertex2,
      WingGeometry.Vertex vertex3,
      WingGeometry.Vertex vertex4) {
    applyWingGeometry(list, vertex, vertex2, vertex3);
    applyWingGeometry(list, vertex, vertex3, vertex4);
  }

  public record Vertex(float x, float y, float z, float u, float v, float shade) {}
}
