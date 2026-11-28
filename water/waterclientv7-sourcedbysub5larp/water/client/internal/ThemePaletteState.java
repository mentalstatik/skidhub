package water.client.internal;

public record ThemePaletteState(
    int mode,
    int[] shades,
    int[] palette,
    boolean movement,
    boolean usesSecond,
    int gradientStyleId,
    float rainbowSpeed,
    float rainbowSpread,
    float rainbowSaturation,
    float rainbowBrightness,
    float sweepAngle,
    float sweepSpeed) {
  public void update(long longValue) {}

  public int[] palette6() {
    WorldGuiRenderer.ensureInitialized();
    if (this.shades != null) {
      if (this.shades.length >= 6) {
        return this.shades;
      }
    }
    return new int[6];
  }

  public float phase() {
    return 0.0F;
  }

  public int styleId() {
    return this.gradientStyleId;
  }

  public boolean closed() {
    return false;
  }

  public float cornerRadius() {
    return 6.0F;
  }

  public int primaryColor() {
    WorldGuiRenderer.ensureInitialized();
    if (this.shades != null) {
      if (this.shades.length > 0) {
        return this.shades[0];
      }
    }
    return -1;
  }

  public int secondaryColor() {
    WorldGuiRenderer.ensureInitialized();
    if (this.palette != null) {
      if (this.palette.length > 1) {
        return this.palette[1];
      }
    }
    return this.primaryColor();
  }

  public int accent() {
    return this.primaryColor();
  }

  public int accent(float floatValue) {
    return this.primaryColor();
  }

  public int accentBright() {
    return this.primaryColor();
  }

  public int accentBright(float floatValue) {
    return this.primaryColor();
  }

  public int accentSoft() {
    return this.primaryColor();
  }

  public int accentSoft(float floatValue) {
    return this.primaryColor();
  }

  public int gradientA() {
    return this.primaryColor();
  }

  public int gradientA(float floatValue) {
    return this.primaryColor();
  }

  public int gradientB() {
    return this.secondaryColor();
  }

  public int gradientB(float floatValue) {
    return this.secondaryColor();
  }

  public int gradientColor(float floatValue) {
    return this.primaryColor();
  }

  public int gradientColor(float floatValue, float floatValue2) {
    return this.primaryColor();
  }

  public int colorOffset(float floatValue) {
    return this.primaryColor();
  }

  public int colorOffset() {
    return this.primaryColor();
  }

  public boolean isThemeMode() {
    WorldGuiRenderer.ensureInitialized();
    return this.mode != 0;
  }

  public float glowIntensity() {
    return 1.0F;
  }

  public float glowRadius() {
    return 10.0F;
  }

  public float glowBlend() {
    return 1.0F;
  }

  public float backdropBlur() {
    return 10.0F;
  }

  public float edgeSharpness() {
    return 1.0F;
  }

  public float edgeStrength() {
    return 1.0F;
  }

  public float refraction() {
    return 0.0F;
  }

  public static ThemePaletteState computeThemePaletteState(SharedThemeState sharedThemeState) {
    return sharedThemeState == null
        ? new ThemePaletteState(
            0, new int[] {-1}, new int[] {-1}, false, false, 0, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F)
        : new ThemePaletteState(
            sharedThemeState.mode(),
            sharedThemeState.shades(),
            sharedThemeState.palette(),
            sharedThemeState.movement(),
            sharedThemeState.usesSecond(),
            sharedThemeState.gradientStyleId(),
            sharedThemeState.rainbowSpeed(),
            sharedThemeState.rainbowSpread(),
            sharedThemeState.rainbowSaturation(),
            1.0F,
            sharedThemeState.gradientSweep(),
            1.0F);
  }

  public int mode() {
    return this.mode;
  }

  public int[] shades() {
    return this.shades;
  }

  public int[] palette() {
    return this.palette;
  }

  public boolean movement() {
    return this.movement;
  }

  public boolean usesSecond() {
    return this.usesSecond;
  }

  public int gradientStyleId() {
    return this.gradientStyleId;
  }

  public float rainbowSpeed() {
    return this.rainbowSpeed;
  }

  public float rainbowSpread() {
    return this.rainbowSpread;
  }

  public float rainbowSaturation() {
    return this.rainbowSaturation;
  }

  public float rainbowBrightness() {
    return this.rainbowBrightness;
  }

  public float sweepAngle() {
    return this.sweepAngle;
  }

  public float sweepSpeed() {
    return this.sweepSpeed;
  }
}
