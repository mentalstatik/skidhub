package water.client.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class AlternatePotionHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static final Map<RegistryEntry<StatusEffect>, Integer> INTEGERS_BY_REGISTRY_ENTRY =
      new HashMap<>();
  private static final Map<RegistryEntry<StatusEffect>, Float> FLOAT_VALUES_BY_REGISTRY_ENTRY =
      new HashMap<>();
  private static final Map<RegistryEntry<StatusEffect>, Float> FLOAT_VALUES_BY_REGISTRY_ENTRYMap =
      new HashMap<>();
  private static final Map<RegistryEntry<StatusEffect>, Float>
      primaryFLOAT_VALUES_BY_REGISTRY_ENTRY = new HashMap<>();
  private static final Map<RegistryEntry<StatusEffect>, LegacyTweenAnimation>
      LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY = new HashMap<>();
  private static final Map<RegistryEntry<StatusEffect>, StatusEffectInstance>
      STATUS_EFFECT_INSTANCES_BY_REGISTRY_ENTRY = new HashMap<>();

  public static void potions(Renderer2D renderer2D, DrawContext drawContext) {
    AlternateRadarHud.ensureInitialized();
    new UnicodeFontCompatibility(instance);
    if (instance.player != null) {
      var set =
          instance.player.getStatusEffects().stream()
              .map(StatusEffectInstance::getEffectType)
              .collect(Collectors.toSet());
      for (StatusEffectInstance statusEffectInstance : instance.player.getStatusEffects()) {
        STATUS_EFFECT_INSTANCES_BY_REGISTRY_ENTRY.put(
            statusEffectInstance.getEffectType(), statusEffectInstance);
        var effectType = statusEffectInstance.getEffectType();
        if (!LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.containsKey(effectType)) {
          LegacyTweenAnimation legacyTweenAnimation = new LegacyTweenAnimation();
          legacyTweenAnimation.getLegacyTweenAnimation();
          LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.put(effectType, legacyTweenAnimation);
        }
      }
      LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.forEach(
          (registryEntry, legacyTweenAnimation2) -> {
            double doubleValue = set.contains(registryEntry) ? 1.0 : 0.0;
            legacyTweenAnimation2.isEnabled(doubleValue, 0.6, LegacyEasings.QUART_OUT, true);
            legacyTweenAnimation2.matchesState();
          });
      HashSet hashSet = new HashSet(set);
      LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.forEach(
          (registryEntry2, legacyTweenAnimation3) -> {
            AlternateRadarHud.ensureInitialized();
            if (legacyTweenAnimation3.getTertiaryDistanceForLegacyTweenAnimation() > 0.01F) {
              hashSet.add(registryEntry2);
            }
          });
      float floatValue = 0.0F;
      ArrayList arrayList = new ArrayList(hashSet);
      arrayList.sort(
          (value2, value3) -> {
            boolean flag = set.contains(value2);
            AlternateRadarHud.ensureInitialized();
            boolean flag2 = set.contains(value3);
            if (flag != flag2) {
              return flag ? -1 : 1;
            } else {
              return 0;
            }
          });
      int index = 0;
      float floatValue2 = 0.0F;
      float floatValue3 = 0.0F;
      for (RegistryEntry registryEntry3 :
          (java.lang.Iterable<RegistryEntry>) (java.lang.Iterable<?>) arrayList) {
        StatusEffectInstance statusEffectInstance2 =
            STATUS_EFFECT_INSTANCES_BY_REGISTRY_ENTRY.get(registryEntry3);
        if (statusEffectInstance2 != null) {
          LegacyTweenAnimation legacyTweenAnimation4 =
              LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.get(registryEntry3);
          if (legacyTweenAnimation4 != null) {
            float tertiaryDistanceForLegacyTweenAnimation =
                legacyTweenAnimation4.getTertiaryDistanceForLegacyTweenAnimation();
            String text =
                statusEffectInstance2.getTranslationKey().replace("effect.minecraft.", "");
            String text2 =
                text.substring(0, 1).toUpperCase()
                    + text.substring(1).replace("_", " ")
                    + " "
                    + String.valueOf(statusEffectInstance2.getAmplifier() + 1).replace("1", "");
            float amount =
                renderer2D.computeFontObject(FontRegistry.fontObject, text2, 28.0F).amount;
            if ((100.0F + amount) > floatValue2) {
              floatValue2 = (100.0F + amount);
            }
            floatValue3 += 45.0F * tertiaryDistanceForLegacyTweenAnimation;
          }
        }
      }
      float floatValue4 = Math.max(floatValue2, 120.0F);
      float floatValue5 = Math.max(floatValue3, 40.64F);
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("potionsHUD", 20.0F, 474.0F, floatValue4, floatValue5);
      float amount2 = dragState.getAmount();
      float primaryAmount = dragState.getPrimaryAmount();
      float scaleFactor = instance.getWindow().getScaleFactor();
      if (scaleFactor <= 0.0F) {
        scaleFactor = 1.0F;
      }
      float quaternaryAmount = dragState.getQuaternaryAmount();
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(amount2 / scaleFactor, primaryAmount / scaleFactor);
      drawContext.getMatrices().scale(quaternaryAmount, quaternaryAmount);
      drawContext.getMatrices().translate(-amount2 / scaleFactor, -primaryAmount / scaleFactor);
      try {
        for (RegistryEntry registryEntry4 :
            (java.lang.Iterable<RegistryEntry>) (java.lang.Iterable<?>) arrayList) {
          StatusEffectInstance statusEffectInstance3 =
              STATUS_EFFECT_INSTANCES_BY_REGISTRY_ENTRY.get(registryEntry4);
          if (statusEffectInstance3 != null) {
            int intValue = set.contains(registryEntry4) ? statusEffectInstance3.getDuration() : 0;
            LegacyTweenAnimation legacyTweenAnimation5 =
                LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.get(registryEntry4);
            if (legacyTweenAnimation5 != null) {
              float tertiaryDistanceForLegacyTweenAnimation2 =
                  legacyTweenAnimation5.getTertiaryDistanceForLegacyTweenAnimation();
              String text3 =
                  statusEffectInstance3.getTranslationKey().replace("effect.minecraft.", "");
              String text4 =
                  text3.substring(0, 1).toUpperCase()
                      + text3.substring(1).replace("_", " ")
                      + " "
                      + String.valueOf(statusEffectInstance3.getAmplifier() + 1).replace("1", "");
              float amount3 =
                  renderer2D.computeFontObject(FontRegistry.fontObject, text4, 28.0F).amount;
              String text5 = format(intValue);
              float amount4 =
                  renderer2D.computeFontObject(FontRegistry.fontObject, text5, 22.0F).amount;
              float floatValue6 = 75.0F + amount3 + (amount4 + 8.0F);
              boolean flag3 = amount2 > instance.getWindow().getScaledWidth() / 2.0F;
              float rainGradient =
                  (flag3 ? amount2 + floatValue4 - floatValue6 : amount2)
                      + (flag3
                          ? 80.0F - 80.0F * tertiaryDistanceForLegacyTweenAnimation2
                          : -80.0F + 80.0F * tertiaryDistanceForLegacyTweenAnimation2);
              float floatValue7 = primaryAmount + floatValue;
              float orDefault =
                  primaryFLOAT_VALUES_BY_REGISTRY_ENTRY.getOrDefault(registryEntry4, floatValue7);
              orDefault =
                  FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
                      orDefault, floatValue7, 0.1F);
              primaryFLOAT_VALUES_BY_REGISTRY_ENTRY.put(registryEntry4, orDefault);
              if (tertiaryDistanceForLegacyTweenAnimation2 <= 0.01F) {
                floatValue += 45.0F * tertiaryDistanceForLegacyTweenAnimation2;
                index++;
              } else {
                renderer2D.applyRenderer2DForFloatValues(tertiaryDistanceForLegacyTweenAnimation2);
                if (!INTEGERS_BY_REGISTRY_ENTRY.containsKey(registryEntry4)
                    || intValue > INTEGERS_BY_REGISTRY_ENTRY.get(registryEntry4)) {
                  INTEGERS_BY_REGISTRY_ENTRY.put(registryEntry4, intValue);
                }
                int duration = statusEffectInstance3.getDuration();
                String text6 = format(duration);
                float amount5 =
                    renderer2D.computeFontObject(FontRegistry.fontObject, text6, 22.0F).amount;
                float floatValue8 = amount5 + 8.0F;
                water.client.internal.alternate.HudModule.getColor(
                    renderer2D, rainGradient, orDefault, floatValue6, 40.64F, 13.0F, 1.0F);
                int intValue2 = INTEGERS_BY_REGISTRY_ENTRY.get(registryEntry4);
                float floatValue10 = intValue2 > 0 ? (float) intValue / intValue2 : 0.0F;
                float orDefault2 =
                    FLOAT_VALUES_BY_REGISTRY_ENTRY.getOrDefault(
                        registryEntry4, (floatValue6 * floatValue10));
                orDefault2 =
                    FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
                        orDefault2, (floatValue6 * floatValue10), 0.1F);
                FLOAT_VALUES_BY_REGISTRY_ENTRY.put(registryEntry4, orDefault2);
                int countWithCountCount =
                    Renderer2D.Drawing.computeCountWithCountCount(
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 0);
                int countWithCountCount2 =
                    Renderer2D.Drawing.computeCountWithCountCount(
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 28);
                if (orDefault2 > 2.0F) {
                  float floatValue11 = orDefault2 - 2.0F;
                  float orDefault3 =
                      FLOAT_VALUES_BY_REGISTRY_ENTRYMap.getOrDefault(
                          registryEntry4,
                          (flag3
                              ? rainGradient + floatValue6 - floatValue11
                              : rainGradient + floatValue11));
                  orDefault3 =
                      FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
                          orDefault3,
                          (flag3
                              ? rainGradient + floatValue6 - floatValue11
                              : rainGradient + floatValue11),
                          0.1F);
                  FLOAT_VALUES_BY_REGISTRY_ENTRYMap.put(registryEntry4, orDefault3);
                  renderer2D.applyRenderer2D(
                      rainGradient, orDefault, floatValue6, 40.64F, 13.0F, 13.0F, 13.0F, 13.0F);
                  if (flag3) {
                    float floatValue12 = rainGradient + floatValue6 - orDefault3;
                    renderer2D.applyRenderer2D(
                        orDefault3,
                        orDefault,
                        floatValue12,
                        0.0F,
                        3.0F,
                        3.0F,
                        0.0F,
                        countWithCountCount2,
                        countWithCountCount);
                    renderer2D.applyRenderer2D(
                        orDefault3 - 2.0F,
                        orDefault,
                        2.0F,
                        40.64F,
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
                  } else {
                    renderer2D.applyRenderer2D(
                        rainGradient,
                        orDefault,
                        floatValue11,
                        3.0F,
                        0.0F,
                        0.0F,
                        3.0F,
                        countWithCountCount,
                        countWithCountCount2);
                    renderer2D.applyRenderer2D(
                        orDefault3,
                        orDefault,
                        2.0F,
                        40.64F,
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
                  }
                  renderer2D.applyRenderer2DForClipAreas();
                }
                var effectType2 = statusEffectInstance3.getEffectType();
                Identifier sprite = getEffectTexture(effectType2);
                float floatValue16 =
                    (flag3 ? rainGradient + floatValue6 - 10.0F - 18.0F : rainGradient + 10.0F)
                        / scaleFactor;
                float floatValue17 = (orDefault + 11.32F) / scaleFactor;
                drawContext.drawGuiTexture(
                    RenderPipelines.GUI_TEXTURED,
                    sprite,
                    (int) floatValue16,
                    (int) floatValue17,
                    (int) (18.0F / scaleFactor),
                    (int) (18.0F / scaleFactor));
                renderer2D.applyRenderer2D(
                    (flag3 ? rainGradient + floatValue6 - 39.5F : rainGradient + 37.5F),
                    orDefault + 15.0F,
                    2.0F,
                    11.0F,
                    4.0F,
                    Renderer2D.Drawing.computeCountWithCountCount(
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 51));
                boolean beneficial = statusEffectInstance3.getEffectType().value().isBeneficial();
                int intValue3 = beneficial ? Renderer2D.Drawing.getRGBAndAlternateTheme() : -44205;
                renderer2D.applyRenderer2D(
                    FontRegistry.fontObject,
                    (flag3 ? rainGradient + floatValue6 - 47.0F - amount3 : rainGradient + 47.0F),
                    orDefault + 25.5F,
                    28.0F,
                    text4,
                    intValue3);
                float floatValue18 =
                    flag3
                        ? rainGradient + floatValue6 - 55.0F - amount3 - floatValue8
                        : rainGradient + 55.0F + amount3;
                float floatValue19 = orDefault + 13.0F;
                renderer2D.applyRenderer2D(
                    floatValue18,
                    floatValue19,
                    floatValue8,
                    16.03F,
                    3.0F,
                    Renderer2D.Drawing.computeCountWithCountCount(
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 25),
                    1.0F);
                renderer2D.applyRenderer2D(
                    floatValue18,
                    floatValue19,
                    floatValue8,
                    16.03F,
                    3.0F,
                    Renderer2D.Drawing.computeCountWithCountCount(
                        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 25));
                float floatValue20 = floatValue18 + (floatValue8 - amount5) / 2.0F;
                renderer2D.applyRenderer2D(
                    FontRegistry.fontObject,
                    floatValue20,
                    orDefault + 25.5F,
                    22.0F,
                    text6,
                    Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
                renderer2D.applyRenderer2DForFloatValues();
                floatValue += 45.0F * tertiaryDistanceForLegacyTweenAnimation2;
                index++;
              }
            }
          }
        }
      } finally {
        drawContext.getMatrices().popMatrix();
      }
      INTEGERS_BY_REGISTRY_ENTRY
          .keySet()
          .removeIf(
              registryEntry5 ->
                  instance.player.getStatusEffects().stream()
                      .noneMatch(
                          statusEffectInstance4 ->
                              statusEffectInstance4.getEffectType().equals(registryEntry5)));
      FLOAT_VALUES_BY_REGISTRY_ENTRY
          .keySet()
          .removeIf(
              registryEntry6 ->
                  instance.player.getStatusEffects().stream()
                      .noneMatch(
                          statusEffectInstance5 ->
                              statusEffectInstance5.getEffectType().equals(registryEntry6)));
      FLOAT_VALUES_BY_REGISTRY_ENTRYMap.keySet()
          .removeIf(
              registryEntry7 ->
                  instance.player.getStatusEffects().stream()
                      .noneMatch(
                          statusEffectInstance6 ->
                              statusEffectInstance6.getEffectType().equals(registryEntry7)));
      primaryFLOAT_VALUES_BY_REGISTRY_ENTRY
          .keySet()
          .removeIf(
              registryEntry8 ->
                  instance.player.getStatusEffects().stream()
                      .noneMatch(
                          statusEffectInstance7 ->
                              statusEffectInstance7.getEffectType().equals(registryEntry8)));
      Set set2 = STATUS_EFFECT_INSTANCES_BY_REGISTRY_ENTRY.keySet();
      set2.removeIf(
          value4 -> {
            AlternateRadarHud.ensureInitialized();
            return !set.contains(value4)
                && (LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.get(value4) == null
                    || LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY
                            .get(value4)
                            .getTertiaryDistanceForLegacyTweenAnimation()
                        <= 0.01F);
          });
      set2 = LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.keySet();
      set2.removeIf(
          value5 -> {
            AlternateRadarHud.ensureInitialized();
            LegacyTweenAnimation legacyTweenAnimation6 =
                LEGACY_TWEEN_ANIMATIONS_BY_REGISTRY_ENTRY.get(value5);
            return legacyTweenAnimation6 == null
                || legacyTweenAnimation6.getTertiaryDistanceForLegacyTweenAnimation() <= 0.01F
                    && !set.contains(value5);
          });
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }

  private static String format(int intValue) {
    int intValue2 = intValue / 20;
    int intValue3 = intValue2 / 60;
    int intValue4 = intValue2 % 60;
    return String.format("%02d:%02d", intValue3, intValue4);
  }

  private static Identifier getEffectTexture(RegistryEntry<?> registryEntry) {
    return registryEntry
        .getKey()
        .map(RegistryKey::getValue)
        .map(identifier -> identifier.withPrefixedPath("mob_effect/"))
        .orElseGet(MissingSprite::getMissingSpriteId);
  }
}
