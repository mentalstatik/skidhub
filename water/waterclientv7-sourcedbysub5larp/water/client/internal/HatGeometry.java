package water.client.internal;

import java.util.ArrayList;
import java.util.List;

public final class HatGeometry {
  public static final String[] STRING_ARRAY =
      new String[] {"Classic", "Top Hat", "Cowboy", "Bucket", "Wizard"};

  public static List<HatGeometry.Vertex> copyOf(String text) {
    double[][] doubleValuesArray;
    switch (text) {
      case "Top Hat":
        doubleValuesArray =
            new double[][] {
              {0.0, 0.0},
              {0.48, 0.0},
              {0.51, 0.025},
              {0.5, 0.05},
              {0.32, 0.055},
              {0.3, 0.1},
              {0.31, 0.62},
              {0.34, 0.66},
              {0.33, 0.69},
              {0.0, 0.69}
            };
        break;
      case "Cowboy":
        doubleValuesArray =
            new double[][] {
              {0.0, 0.0},
              {0.66, 0.0},
              {0.68, 0.025},
              {0.65, 0.05},
              {0.34, 0.07},
              {0.32, 0.12},
              {0.29, 0.35},
              {0.24, 0.4},
              {0.12, 0.37},
              {0.0, 0.36}
            };
        break;
      case "Bucket":
        doubleValuesArray =
            new double[][] {
              {0.0, -0.03},
              {0.48, -0.03},
              {0.5, 0.0},
              {0.4, 0.11},
              {0.35, 0.14},
              {0.31, 0.34},
              {0.28, 0.37},
              {0.0, 0.37}
            };
        break;
      case "Wizard":
        doubleValuesArray =
            new double[][] {
              {0.0, 0.0},
              {0.59, 0.0},
              {0.62, 0.025},
              {0.58, 0.055},
              {0.34, 0.08},
              {0.3, 0.17},
              {0.24, 0.34},
              {0.17, 0.55},
              {0.09, 0.76},
              {0.025, 0.94},
              {0.0, 0.97}
            };
        break;
      default:
        doubleValuesArray =
            new double[][] {
              {0.0, 0.0},
              {0.6, 0.0},
              {0.64, 0.012},
              {0.65, 0.028},
              {0.63, 0.046},
              {0.36, 0.055},
              {0.33, 0.08},
              {0.32, 0.17},
              {0.29, 0.37},
              {0.27, 0.4},
              {0.23, 0.41},
              {0.18, 0.385},
              {0.0, 0.385}
            };
    }
    ArrayList arrayList = new ArrayList();
    computeVertex(arrayList, doubleValuesArray, text, false);
    switch (text) {
      case "Top Hat":
        doubleValuesArray = new double[][] {{0.306, 0.075}, {0.31, 0.17}};
        break;
      case "Cowboy":
        doubleValuesArray = new double[][] {{0.331, 0.08}, {0.321, 0.155}};
        break;
      case "Bucket":
        doubleValuesArray = new double[][] {{0.355, 0.14}, {0.343, 0.205}};
        break;
      case "Wizard":
        doubleValuesArray = new double[][] {{0.342, 0.09}, {0.303, 0.17}};
        break;
      default:
        doubleValuesArray = new double[][] {{0.339, 0.062}, {0.333, 0.092}, {0.326, 0.145}};
    }
    computeVertex(arrayList, doubleValuesArray, text, true);
    return List.copyOf(arrayList);
  }

  private static void computeVertex(
      List list, double[][] doubleValuesArray, String text, boolean band2) {
    for (int index = 0; index < doubleValuesArray.length - 1; index++) {
      for (int index2 = 0; index2 < 64; index2++) {
        double doubleValue = index2 * Math.PI * 2.0 / 64.0;
        double doubleValue2 = (index2 + 1) * Math.PI * 2.0 / 64.0;
        HatGeometry.Vertex vertex =
            computeVertex(doubleValuesArray, index, doubleValue, text, band2);
        HatGeometry.Vertex vertex2 =
            computeVertex(doubleValuesArray, index, doubleValue2, text, band2);
        int intValue3 = index + 1;
        HatGeometry.Vertex vertex3 =
            computeVertex(doubleValuesArray, intValue3, doubleValue2, text, band2);
        intValue3 = index + 1;
        HatGeometry.Vertex vertex4 =
            computeVertex(doubleValuesArray, intValue3, doubleValue, text, band2);
        applyHatGeometry(list, vertex, vertex2, vertex3);
        applyHatGeometry(list, vertex, vertex3, vertex4);
      }
    }
  }

  private static void applyHatGeometry(
      List list,
      HatGeometry.Vertex vertex,
      HatGeometry.Vertex vertex2,
      HatGeometry.Vertex vertex3) {
    double doubleValue = vertex2.x - vertex.x;
    double doubleValue2 = vertex2.y - vertex.y;
    double doubleValue3 = vertex2.z - vertex.z;
    double doubleValue4 = vertex3.x - vertex.x;
    double doubleValue5 = vertex3.y - vertex.y;
    double doubleValue6 = vertex3.z - vertex.z;
    if (!((doubleValue2 * doubleValue6 - doubleValue3 * doubleValue5)
                * (doubleValue2 * doubleValue6 - doubleValue3 * doubleValue5)
            + (doubleValue3 * doubleValue4 - doubleValue * doubleValue6)
                * (doubleValue3 * doubleValue4 - doubleValue * doubleValue6)
            + (doubleValue * doubleValue5 - doubleValue2 * doubleValue4)
                * (doubleValue * doubleValue5 - doubleValue2 * doubleValue4)
        < 1.0E-16)) {
      list.add(vertex);
      list.add(vertex2);
      list.add(vertex3);
    }
  }

  private static HatGeometry.Vertex computeVertex(
      double[][] doubleValuesArray, int index, double doubleValue, String text, boolean band2) {
    double doubleValue2 = doubleValuesArray[index][0];
    double doubleValue3 = doubleValuesArray[index][1];
    double doubleValue4 = Math.cos(doubleValue) * doubleValue2;
    double doubleValue5 = Math.sin(doubleValue) * doubleValue2;
    if (text.equals("Cowboy")) {
      if (doubleValue2 > 0.4) {
        doubleValue3 += 0.13 * Math.pow(Math.cos(doubleValue), 2.0) * (doubleValue2 - 0.4) / 0.28;
      }
      doubleValue5 *= 1.1;
    }
    if (text.equals("Wizard")) {
      doubleValue4 += 0.24 * doubleValue3 * doubleValue3;
    }
    int index2 = Math.max(0, index - 1);
    int index3 = Math.min(doubleValuesArray.length - 1, index + 1);
    double doubleValue6 = doubleValuesArray[index3][0] - doubleValuesArray[index2][0];
    double doubleValue7 = doubleValuesArray[index3][1] - doubleValuesArray[index2][1];
    double doubleValue8 = Math.max(1.0E-8, Math.hypot(doubleValue6, doubleValue7));
    double doubleValue9 =
        (doubleValue7 * Math.cos(doubleValue) * -0.35
                - doubleValue6 * 0.85
                + doubleValue7 * Math.sin(doubleValue) * -0.4)
            / doubleValue8;
    float shade2 = (float) (0.55 + 0.45 * Math.max(0.0, doubleValue9));
    return new HatGeometry.Vertex(
        (float) doubleValue4, (float) doubleValue3, (float) doubleValue5, shade2, band2);
  }

  public record Vertex(float x, float y, float z, float shade, boolean band) {}
}
