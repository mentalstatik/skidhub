package water.client.internal;

import java.util.ArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public class AlternateArrayListHud {
  public static ArrayList<AlternateModule> alternateModules = new ArrayList<>();

  public static float getCurrentFps() {
    AlternateRadarHud.ensureInitialized();
    return MinecraftClient.getInstance().getCurrentFps() > 0.0F
        ? 1.0F / MinecraftClient.getInstance().getCurrentFps()
        : 1.0F;
  }

  public static void arraylist(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    alternateModules.clear();
    if (ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.manager != null) {
      for (AlternateModule alternateModule : ClientBootstrap.INSTANCE.manager.alternateModules) {
        if (alternateModule.alternateModuleCategory != AlternateModuleCategory.Render
            && !"Hud".equalsIgnoreCase(alternateModule.memberName)
            && alternateModule.enabled) {
          alternateModules.add(alternateModule);
        }
      }
    }
    if (!alternateModules.isEmpty()) {
      Renderer2D renderer2D2 = renderer2D;
      alternateModules.sort(
          (alternateModule2, alternateModule3) -> {
            AlternateRadarHud.ensureInitialized();
            return renderer2D2.computeFontObject(
                            FontRegistry.fontObject, alternateModule2.getMemberNameString(), 32.0F)
                        .amount
                    > renderer2D2.computeFontObject(
                            FontRegistry.fontObject, alternateModule3.getMemberNameString(), 32.0F)
                        .amount
                ? -1
                : 1;
          });
      float floatValue = 0.0F;
      for (AlternateModule alternateModule4 : alternateModules) {
        float floatValue2 =
            renderer2D.computeFontObject(
                        FontRegistry.fontObject, alternateModule4.memberName, 32.0F)
                    .amount
                + 12.0F;
        if (floatValue2 > floatValue) {
          floatValue = floatValue2;
        }
      }
      float floatValue3 = Math.max(floatValue, 40.0F);
      float floatValue4 = Math.max(alternateModules.size() * 24.0F + 10.0F, 39.0F);
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("arrayList", 20.0F, 120.0F, floatValue3, floatValue4);
      UnicodeFontCompatibility unicodeFontCompatibility =
          new UnicodeFontCompatibility(MinecraftClient.getInstance());
      float amount = dragState.getAmount();
      float floatValue5 = Math.max(1.0F, unicodeFontCompatibility.getWidth() - floatValue3 - 1.0F);
      float floatValue7 = computeAmount(amount, floatValue5);
      amount = dragState.getPrimaryAmount();
      float floatValue8 = Math.max(1.0F, unicodeFontCompatibility.getHeight() - floatValue4 - 1.0F);
      float floatValue10 = computeAmount(amount, floatValue8);
      int index = 0;
      for (AlternateModule alternateModule5 : alternateModules) {
        AnimationState animationState = alternateModule5.animationState;
        float floatValue11 = index * 24.0F;
        float floatValue12 = 15.0F * getCurrentFps();
        animationState.computeAmount(floatValue11, floatValue12);
        alternateModule5.tertiaryEnabled = true;
        index++;
      }
      for (AlternateModule alternateModule6 : alternateModules) {
        if (alternateModule6.tertiaryEnabled) {
          AnimationState animationState2 = alternateModule6.animationState;
          amount = animationState2.getAmount() + floatValue7;
          float floatValue13 = Math.max(1.0F, unicodeFontCompatibility.getWidth() - 1.0F);
          float floatValue15 = computeAmount(amount, floatValue13);
          float floatValue16 = animationState2.getPrimaryAmount() + floatValue10 + 5.0F;
          float floatValue17 =
              renderer2D.computeFontObject(
                          FontRegistry.fontObject, alternateModule6.memberName, 32.0F)
                      .amount
                  + 12.0F;
          if (floatValue15 + floatValue17 > unicodeFontCompatibility.getWidth() - 1.0F) {
            floatValue17 =
                Math.max(0.0F, unicodeFontCompatibility.getWidth() - 1.0F - floatValue15);
          }
          if (floatValue17 > 1.0F) {
            water.client.internal.alternate.HudModule.getColor(
                renderer2D, floatValue15, floatValue16, floatValue17, 20.0F, 6.0F, 1.0F);
          }
        }
      }
      int rgbForLEGACY_ANIMATION = Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(16, 0);
      for (AlternateModule alternateModule7 : alternateModules) {
        if (alternateModule7.tertiaryEnabled) {
          AnimationState animationState3 = alternateModule7.animationState;
          float primaryAmount =
              renderer2D.computeFontObject(
                      FontRegistry.fontObject, alternateModule7.memberName, 32.0F)
                  .primaryAmount;
          float floatValue19 = animationState3.getPrimaryAmount() + floatValue10 + 5.0F;
          amount = animationState3.getAmount() + floatValue7 + 6.0F;
          float floatValue20 = Math.max(1.0F, unicodeFontCompatibility.getWidth() - 1.0F);
          float floatValue22 = computeAmount(amount, floatValue20);
          renderer2D.applyRenderer2D(
              FontRegistry.fontObject,
              floatValue22,
              (floatValue19 + 10.0F + primaryAmount * 0.5F - 1.0F),
              32.0F,
              alternateModule7.memberName,
              rgbForLEGACY_ANIMATION);
        }
      }
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }

  private static float computeAmount(float floatValue, float floatValue2) {
    AlternateRadarHud.ensureInitialized();
    if (floatValue < 1.0F) {
      return 1.0F;
    } else {
      return floatValue > floatValue2 ? floatValue2 : floatValue;
    }
  }
}
