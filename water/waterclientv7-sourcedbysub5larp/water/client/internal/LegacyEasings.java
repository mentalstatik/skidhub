package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class LegacyEasings {
  public static final LegacyEasing LINEAR = doubleValue -> doubleValue;
  public static final LegacyEasing QUAD_IN = powIn(2);
  public static final LegacyEasing QUAD_OUT = powOut(2);
  public static final LegacyEasing QUAD_IN_OUT = powBoth(2.0);
  public static final LegacyEasing CUBIC_IN = powIn(3);
  public static final LegacyEasing CUBIC_OUT = powOut(3);
  public static final LegacyEasing CUBIC_IN_OUT = powBoth(3.0);
  public static final LegacyEasing QUART_IN = powIn(4);
  public static final LegacyEasing QUART_OUT = powOut(4);
  public static final LegacyEasing QUART_IN_OUT = powBoth(4.0);
  public static final LegacyEasing QUINT_IN = powIn(5);
  public static final LegacyEasing QUINT_OUT = powOut(5);
  public static final LegacyEasing QUINT_IN_OUT = powBoth(5.0);
  public static final LegacyEasing SINE_IN =
      doubleValue2 -> 1.0 - Math.cos(doubleValue2 * Math.PI / 2.0);
  public static final LegacyEasing SINE_OUT =
      doubleValue3 -> Math.sin(doubleValue3 * Math.PI / 2.0);
  public static final LegacyEasing SINE_IN_OUT =
      doubleValue4 -> -(Math.cos(Math.PI * doubleValue4) - 1.0) / 2.0;
  public static final LegacyEasing CIRC_IN =
      doubleValue5 -> 1.0 - Math.sqrt(1.0 - Math.pow(doubleValue5, 2.0));
  public static final LegacyEasing CIRC_OUT =
      doubleValue6 -> Math.sqrt(1.0 - Math.pow(doubleValue6 - 1.0, 2.0));
  public static final LegacyEasing CIRC_IN_OUT =
      doubleValue7 ->
          doubleValue7 < 0.5
              ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * doubleValue7, 2.0))) / 2.0
              : (Math.sqrt(1.0 - Math.pow(-2.0 * doubleValue7 + 2.0, 2.0)) + 1.0) / 2.0;
  public static final LegacyEasing ELASTIC_IN =
      doubleValue8 ->
          doubleValue8 != 0.0 && doubleValue8 != 1.0
              ? Math.pow(-2.0, 10.0 * doubleValue8 - 10.0)
                  * Math.sin((doubleValue8 * 10.0 - 10.75) * 2.0943951023931953)
              : doubleValue8;
  public static final LegacyEasing ELASTIC_OUT =
      doubleValue9 ->
          doubleValue9 != 0.0 && doubleValue9 != 1.0
              ? Math.pow(2.0, -10.0 * doubleValue9)
                      * Math.sin((doubleValue9 * 10.0 - 0.75) * 2.0943951023931953)
                  + 1.0
              : doubleValue9;
  public static final LegacyEasing ELASTIC_IN_OUT =
      doubleValue10 -> {
        if (doubleValue10 != 0.0 && doubleValue10 != 1.0) {
          return doubleValue10 < 0.5
              ? -(Math.pow(2.0, 20.0 * doubleValue10 - 10.0)
                      * Math.sin((20.0 * doubleValue10 - 11.125) * 1.3962634015954636))
                  / 2.0
              : Math.pow(2.0, -20.0 * doubleValue10 + 10.0)
                      * Math.sin((20.0 * doubleValue10 - 11.125) * 1.3962634015954636)
                      / 2.0
                  + 1.0;
        } else {
          return doubleValue10;
        }
      };
  public static final LegacyEasing EXPO_IN =
      doubleValue11 ->
          doubleValue11 != 0.0 ? Math.pow(2.0, 10.0 * doubleValue11 - 10.0) : doubleValue11;
  public static final LegacyEasing EXPO_OUT =
      doubleValue12 ->
          doubleValue12 != 1.0 ? 1.0 - Math.pow(2.0, -10.0 * doubleValue12) : doubleValue12;
  public static final LegacyEasing EXPO_IN_OUT =
      doubleValue13 -> {
        if (doubleValue13 != 0.0 && doubleValue13 != 1.0) {
          return doubleValue13 < 0.5
              ? Math.pow(2.0, 20.0 * doubleValue13 - 10.0) / 2.0
              : (2.0 - Math.pow(2.0, -20.0 * doubleValue13 + 10.0)) / 2.0;
        } else {
          return doubleValue13;
        }
      };
  public static final LegacyEasing BACK_IN =
      doubleValue14 ->
          2.70158 * Math.pow(doubleValue14, 3.0) - 1.70158 * Math.pow(doubleValue14, 2.0);
  public static final LegacyEasing BACK_OUT =
      doubleValue15 ->
          1.0
              + 2.70158 * Math.pow(doubleValue15 - 1.0, 3.0)
              + 1.70158 * Math.pow(doubleValue15 - 1.0, 2.0);
  public static final LegacyEasing BACK_IN_OUT =
      doubleValue16 ->
          doubleValue16 < 0.5
              ? Math.pow(2.0 * doubleValue16, 2.0) * (7.189819 * doubleValue16 - 2.5949095) / 2.0
              : (Math.pow(2.0 * doubleValue16 - 2.0, 2.0)
                          * (3.5949095 * (doubleValue16 * 2.0 - 2.0) + 2.5949095)
                      + 2.0)
                  / 2.0;
  public static final LegacyEasing BOUNCE_OUT =
      doubleValue17 -> {
        if (doubleValue17 < 0.36363636363636365) {
          return 7.5625 * Math.pow(doubleValue17, 2.0);
        } else if (doubleValue17 < 0.7272727272727273) {
          return 7.5625 * Math.pow(doubleValue17 - 0.5454545454545454, 2.0) + 0.75;
        } else {
          return doubleValue17 < 0.9090909090909091
              ? 7.5625 * Math.pow(doubleValue17 - 0.8181818181818182, 2.0) + 0.9375
              : 7.5625 * Math.pow(doubleValue17 - 0.9545454545454546, 2.0) + 0.984375;
        }
      };
  public static final LegacyEasing BOUNCE_IN =
      doubleValue18 -> 1.0 - BOUNCE_OUT.computeDistance(1.0 - doubleValue18);
  public static final LegacyEasing BOUNCE_IN_OUT =
      doubleValue19 ->
          doubleValue19 < 0.5
              ? (1.0 - BOUNCE_OUT.computeDistance(1.0 - 2.0 * doubleValue19)) / 2.0
              : (1.0 + BOUNCE_OUT.computeDistance(2.0 * doubleValue19 - 1.0)) / 2.0;

  private LegacyEasings() {}

  public static LegacyEasing powIn(double doubleValue) {
    return doubleValue2 -> Math.pow(doubleValue2, doubleValue);
  }

  public static LegacyEasing powIn(int intValue) {
    return powIn((double) intValue);
  }

  public static LegacyEasing powOut(double doubleValue) {
    return doubleValue2 -> 1.0 - Math.pow(1.0 - doubleValue2, doubleValue);
  }

  public static LegacyEasing powOut(int intValue) {
    return powOut((double) intValue);
  }

  public static LegacyEasing powBoth(double doubleValue) {
    double doubleValue2 = doubleValue;
    return doubleValue3 ->
        doubleValue3 < 0.5
            ? Math.pow(2.0, doubleValue2 - 1.0) * Math.pow(doubleValue3, doubleValue2)
            : 1.0 - Math.pow(-2.0 * doubleValue3 + 2.0, doubleValue2) / 2.0;
  }

  public static void ensureInitialized() {}
}
