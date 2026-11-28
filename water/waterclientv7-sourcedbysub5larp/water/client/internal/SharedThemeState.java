package water.client.internal;

import com.google.gson.JsonObject;

public record SharedThemeState(
    int mode,
    int[] shades,
    int[] palette,
    boolean movement,
    boolean usesSecond,
    int gradientStyleId,
    float rainbowSpeed,
    float rainbowSpread,
    float rainbowSaturation,
    float cornerRadius,
    float backdropBlur,
    float refraction,
    float edgeStrength,
    float edgeSharpness,
    boolean glow,
    float glowIntensity,
    float glowRadius,
    float gradientSweep,
    float gradientPrevStyle) {
  public static final SharedThemeState INSTANCE =
      new SharedThemeState(
          0,
          new int[] {0, 0, 0, 0},
          new int[] {0, 0, 0, 0},
          false,
          false,
          0,
          1.0F,
          1.0F,
          1.0F,
          8.0F,
          10.0F,
          0.0F,
          1.0F,
          1.0F,
          false,
          1.0F,
          8.0F,
          0.0F,
          0.0F);

  public static SharedThemeState getINSTANCE() {
    return INSTANCE;
  }

  public static SharedThemeState getINSTANCE(JsonObject jsonObject) {
    return INSTANCE;
  }

  public void writeTo(JsonObject jsonObject) {}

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

  public float cornerRadius() {
    return this.cornerRadius;
  }

  public float backdropBlur() {
    return this.backdropBlur;
  }

  public float refraction() {
    return this.refraction;
  }

  public float edgeStrength() {
    return this.edgeStrength;
  }

  public float edgeSharpness() {
    return this.edgeSharpness;
  }

  public boolean glow() {
    return this.glow;
  }

  public float glowIntensity() {
    return this.glowIntensity;
  }

  public float glowRadius() {
    return this.glowRadius;
  }

  public float gradientSweep() {
    return this.gradientSweep;
  }

  public float gradientPrevStyle() {
    return this.gradientPrevStyle;
  }
}
