package water.client.internal;

import water.client.module.FeatureModule;

final class ImageVertexLayout {
  final float amount;
  final float primaryAmount;
  final float intensity;
  final float intensityAmount;
  final float primaryIntensity;
  final float secondaryIntensity;
  final float tertiaryIntensity;
  final float quaternaryIntensity;
  final float quinaryIntensity;
  final int count;
  final int primaryCount;
  final int secondaryCount;
  final int tertiaryCount;
  final float u;
  final float v;
  final float uAmount;
  final float vAmount;
  final float secondaryAmount;
  final float tertiaryAmount;
  final float quaternaryAmount;

  ImageVertexLayout(
      float amount2,
      float primaryAmount2,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6,
      float intensity7,
      float intensity8,
      int count2,
      int primaryCount2,
      int secondaryCount2,
      int tertiaryCount2,
      float u2,
      float v2,
      float u3,
      float v3,
      float secondaryAmount2,
      float tertiaryAmount2,
      float quaternaryAmount2) {
    this.amount = amount2;
    ImageRenderer.ensureInitialized();
    this.primaryAmount = primaryAmount2;
    this.intensity = intensity2;
    this.intensityAmount = intensity3;
    this.primaryIntensity = intensity4;
    this.secondaryIntensity = intensity5;
    this.tertiaryIntensity = intensity6;
    this.quaternaryIntensity = intensity7;
    this.quinaryIntensity = intensity8;
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.tertiaryCount = tertiaryCount2;
    this.u = u2;
    this.v = v2;
    this.uAmount = u3;
    this.vAmount = v3;
    this.secondaryAmount = secondaryAmount2;
    this.tertiaryAmount = tertiaryAmount2;
    this.quaternaryAmount = quaternaryAmount2;
    FeatureModule.ensureInitialized();
  }

  ImageVertexLayout(
      float floatValue,
      float floatValue2,
      float intensity2,
      float intensity3,
      float intensity4,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    this(
        floatValue,
        floatValue2,
        intensity2,
        intensity3,
        intensity4,
        intensity4,
        intensity4,
        intensity4,
        0.0F,
        intValue,
        intValue2,
        intValue3,
        intValue4,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        0.0F,
        0.0F,
        0.0F);
  }
}
