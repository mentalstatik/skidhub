package water.client.internal;

public final class Easings {
  public static final EasingFunction EASING_FUNCTION = doubleValue -> doubleValue;
  public static final EasingFunction EASING_FUNCTIONEasingFunction =
      doubleValue2 -> 1.0 - (1.0 - doubleValue2) * (1.0 - doubleValue2);
  public static final EasingFunction primaryEASING_FUNCTION =
      doubleValue3 -> 1.0F - (float) Math.pow(1.0 - doubleValue3, 3.0);
  public static final EasingFunction secondaryEASING_FUNCTION =
      doubleValue4 -> 1.0F - (float) Math.pow(1.0 - doubleValue4, 4.0);
  public static final EasingFunction tertiaryEASING_FUNCTION =
      doubleValue5 ->
          doubleValue5 == 0.0 ? 0.0 : (float) Math.pow(2.0, 10.0 * (doubleValue5 - 1.0));
  public static final EasingFunction quaternaryEASING_FUNCTION =
      doubleValue6 ->
          doubleValue6 == 1.0 ? 1.0 : 1.0F - (float) Math.pow(2.0, -10.0 * doubleValue6);
  public static final EasingFunction quinaryEASING_FUNCTION =
      doubleValue7 -> {
        if (doubleValue7 == 0.0) {
          return 0.0;
        } else if (doubleValue7 == 1.0) {
          return 1.0;
        } else {
          return doubleValue7 < 0.5
              ? (float) Math.pow(2.0, 20.0 * doubleValue7 - 10.0) / 2.0F
              : (2.0F - (float) Math.pow(2.0, -20.0 * doubleValue7 + 10.0)) / 2.0F;
        }
      };
  public static final EasingFunction senaryEASING_FUNCTION =
      doubleValue8 -> (float) Math.sin(doubleValue8 * Math.PI / 2.0);
  public static final EasingFunction septenaryEASING_FUNCTION =
      doubleValue9 ->
          1.0F
              + 2.70158F * (float) Math.pow(doubleValue9 - 1.0, 3.0)
              + 1.70158F * (float) Math.pow(doubleValue9 - 1.0, 2.0);
  private static final String elementCodec = "This is a utility class and cannot be instantiated";

  private Easings(long longValue) {
    throw new UnsupportedOperationException(elementCodec);
  }
}
