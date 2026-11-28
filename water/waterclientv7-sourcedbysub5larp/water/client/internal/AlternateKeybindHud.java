package water.client.internal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class AlternateKeybindHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static final List<AlternateModule> ALTERNATE_MODULES = new ArrayList<>();
  private static final TweenAnimation TWEEN_ANIMATION = new TweenAnimation();
  private static final TweenAnimation TWEEN_ANIMATIONTweenAnimation = new TweenAnimation();
  public static TweenAnimation tweenAnimation = new TweenAnimation();

  private static boolean canAmount(AlternateModule alternateModule) {
    AlternateRadarHud.ensureInitialized();
    boolean flag =
        alternateModule.enabled
            || alternateModule.legacyTweenAnimation.getTertiaryDistanceForLegacyTweenAnimation()
                != 0.0;
    boolean flag2 = alternateModule.keyIndex > 0;
    return flag && flag2;
  }

  private static void sortModules() {
    ALTERNATE_MODULES.clear();
    ALTERNATE_MODULES.addAll(
        ClientBootstrap.INSTANCE.manager.getAlternateModules().stream()
            .filter(AlternateKeybindHud::canAmount)
            .sorted(Comparator.comparing(alternateModule -> alternateModule.memberName))
            .collect(Collectors.toList()));
  }

  public static void getOrDefault(Renderer2D renderer2D) {
    ScaledResolution scaledResolution = new ScaledResolution(instance);
    AlternateRadarHud.ensureInitialized();
    sortModules();
    tweenAnimation.matchesState();
    boolean flag = !ALTERNATE_MODULES.isEmpty();
    float amount = renderer2D.computeFontObject(FontRegistry.fontObject, "Binds", 28.0F).amount;
    float toValue = (90.0F + amount);
    if (flag) {
      for (AlternateModule alternateModule : ALTERNATE_MODULES) {
        alternateModule.legacyTweenAnimation.matchesState();
        float tertiaryDistanceForLegacyTweenAnimation =
            alternateModule.legacyTweenAnimation.getTertiaryDistanceForLegacyTweenAnimation();
        if (tertiaryDistanceForLegacyTweenAnimation > 0.0F) {
          String orDefaultForName = KeyboardKey.getOrDefaultForName(alternateModule.keyIndex);
          String memberName = alternateModule.memberName;
          float amount2 =
              renderer2D.computeFontObject(FontRegistry.fontObject, memberName, 28.0F).amount;
          float amount3 =
              renderer2D.computeFontObject(
                      FontRegistry.fontObject, "[" + orDefaultForName + "]", 28.0F)
                  .amount;
          toValue =
              Math.max(
                  toValue,
                  (45.0F + amount2 + amount3 + 20.0F) * tertiaryDistanceForLegacyTweenAnimation);
        }
      }
    }
    toValue = Math.max(toValue, 130.0F);
    float floatValue = 14.0F;
    if (flag) {
      float floatValue2 = 0.0F;
      for (AlternateModule alternateModule2 : ALTERNATE_MODULES) {
        alternateModule2.legacyTweenAnimation.matchesState();
        float tertiaryDistanceForLegacyTweenAnimation2 =
            alternateModule2.legacyTweenAnimation.getTertiaryDistanceForLegacyTweenAnimation();
        floatValue2 += 20.0F * tertiaryDistanceForLegacyTweenAnimation2;
      }
      if (floatValue2 > 0.0F) {
        floatValue = 59.0F + floatValue2 + 2.0F;
      }
    }
    floatValue = Math.max(floatValue, 45.0F);
    boolean empty = ALTERNATE_MODULES.isEmpty();
    boolean flag2 = empty && !(instance.currentScreen instanceof ChatScreen);
    tweenAnimation.isDebug(flag2 ? 0.0 : 1.0, 0.15F, TweenEasings.QUAD_OUT);
    TWEEN_ANIMATION.matchesState();
    TWEEN_ANIMATIONTweenAnimation.matchesState();
    TWEEN_ANIMATION.isDebug(toValue, 0.15, TweenEasings.QUART_OUT);
    TWEEN_ANIMATIONTweenAnimation.isDebug(
        Math.max(14.0F, floatValue - 4.0F), 0.15, TweenEasings.QUART_OUT);
    float amount4 = TWEEN_ANIMATION.getAmount();
    float amount5 = TWEEN_ANIMATIONTweenAnimation.getAmount();
    if (!flag2 || tweenAnimation.getAmount() != 0.0F) {
      float floatValue3 = (scaledResolution.getWidthForWidth() - amount4) / 2.0F;
      float floatValue4 = (scaledResolution.getHeightForHeight() - amount5) / 2.0F;
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("keybinds", floatValue3, floatValue4, amount4, amount5);
      float amount6 = dragState.getAmount();
      float floatValue5 = dragState.getPrimaryAmount() - 40.0F + 40.0F * tweenAnimation.getAmount();
      float floatValue6 = 1.0F * tweenAnimation.getAmount();
      water.client.internal.alternate.HudModule.applyRenderer2D(
          renderer2D, amount6, floatValue5, amount4, amount5, 13.0F, floatValue6);
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          amount6 + 14.0F,
          floatValue5 + 28.0F,
          28.0F,
          "Binds",
          AlternateColorUtils.getColor(
              Renderer2D.Drawing.getRGBAndAlternateTheme(), tweenAnimation.getAmount()));
      renderer2D.applyRenderer2D(
          amount6 + 10.0F,
          floatValue5 + 39.52F,
          amount4 - 20.0F,
          1.0F,
          Renderer2D.Drawing.computeCountWithCountCount(
              Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1),
              (int) (25.0F * tweenAnimation.getAmount())));
      if (flag) {
        float floatValue7 = 0.0F;
        for (AlternateModule alternateModule3 : ALTERNATE_MODULES) {
          alternateModule3.legacyTweenAnimation.matchesState();
          float tertiaryDistanceForLegacyTweenAnimation3 =
              alternateModule3.legacyTweenAnimation.getTertiaryDistanceForLegacyTweenAnimation();
          if (tertiaryDistanceForLegacyTweenAnimation3 > 0.0F) {
            String orDefaultForName2 = KeyboardKey.getOrDefaultForName(alternateModule3.keyIndex);
            String memberName2 = alternateModule3.memberName;
            float amount7 =
                renderer2D.computeFontObject(FontRegistry.fontObject, orDefaultForName2, 28.0F)
                    .amount;
            int countWithCountCount =
                Renderer2D.Drawing.computeCountWithCountCount(
                    Renderer2D.Drawing.getRGBAndAlternateTheme(),
                    (int) (tertiaryDistanceForLegacyTweenAnimation3 * 255.0F));
            int countWithCountCount2 =
                Renderer2D.Drawing.computeCountWithCountCount(
                    Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1),
                    (int) (tertiaryDistanceForLegacyTweenAnimation3 * 255.0F));
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                amount6 + 14.0F + (40.0F - 40.0F * tertiaryDistanceForLegacyTweenAnimation3),
                floatValue5 + 50.0F + 14.0F + floatValue7,
                28.0F,
                memberName2,
                countWithCountCount);
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                amount6
                    + amount4
                    - 14.0F
                    - amount7
                    - (40.0F - 40.0F * tertiaryDistanceForLegacyTweenAnimation3),
                floatValue5 + 50.0F + 14.0F + floatValue7,
                28.0F,
                orDefaultForName2,
                countWithCountCount2);
            floatValue7 += 20.0F * tertiaryDistanceForLegacyTweenAnimation3;
          }
        }
      }
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
    FeatureModule.ensureInitialized();
  }
}
