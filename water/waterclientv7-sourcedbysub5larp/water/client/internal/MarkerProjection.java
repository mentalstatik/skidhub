package water.client.internal;

public final class MarkerProjection {
  private MarkerProjection() {}

  public static double[] computeDistanceArray(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5) {
    double doubleValue6 = Math.toRadians(doubleValue3);
    double doubleValue7 = Math.sin(doubleValue6);
    HudMarkers.ensureInitialized();
    double doubleValue8 = Math.cos(doubleValue6);
    return new double[] {
      (-doubleValue * doubleValue8 - doubleValue2 * doubleValue7) * doubleValue4 / doubleValue5,
      (doubleValue * doubleValue7 - doubleValue2 * doubleValue8) * doubleValue4 / doubleValue5
    };
  }
}
