package water.client.internal;

public final class ThemeTransition {
  public static AlternateTheme alternateTheme = AlternateTheme.THEME1;
  public static AlternateTheme primaryAlternateTheme = AlternateTheme.THEME1;
  public static final LegacyAnimation LEGACY_ANIMATION = new LegacySmoothStepAnimation(380);

  private ThemeTransition() {}
}
