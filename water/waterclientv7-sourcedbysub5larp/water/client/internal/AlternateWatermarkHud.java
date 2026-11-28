package water.client.internal;

import java.net.SocketAddress;
import java.util.Calendar;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

@Environment(EnvType.CLIENT)
public class AlternateWatermarkHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();

  public static void getCurrentFps(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    Renderer2D.Drawing.computeCountWithCountCount(
        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 50);
    String text =
        instance.player != null
            ? ProtectedNameText.isBlank(instance.player.getName().getString())
            : "";
    Calendar instance2 = Calendar.getInstance();
    int intValue = instance2.get(11);
    int intValue2 = instance2.get(12);
    String text2 = String.format("%d:%02d", intValue, intValue2);
    float floatValue =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text, 28.0F).amount + 148.0F;
    float floatValue2 =
        renderer2D.computeFontObject(
                    FontRegistry.tertiaryFontObject,
                    String.valueOf(FpsFixModule.isEnabled(instance.getCurrentFps())),
                    28.0F)
                .amount
            + renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, "fps", 28.0F).amount
            + 40.0F;
    float amount = renderer2D.computeFontObject(FontRegistry.fontObject, text2, 28.0F).amount;
    float amount2 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, "Water Client", 30.0F).amount;
    float floatValue3 = (42.0F + amount2 + 12.0F) + 9.0F;
    AlternateDragManager.DragState dragState =
        AlternateDragManager.getINSTANCE()
            .beginDrag(
                "watermarkTop",
                20.0F,
                20.0F,
                (floatValue3 + (floatValue + floatValue2 + amount - 55.0F)),
                40.64F);
    float amount3 = dragState.getAmount();
    float primaryAmount = dragState.getPrimaryAmount();
    water.client.internal.alternate.HudModule.applyRenderer2D(
        renderer2D, amount3, primaryAmount, (42.0F + amount2 + 12.0F), 40.64F, 13.0F, 1.0F);
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        amount3 + 14.0F,
        primaryAmount + 25.5F,
        30.0F,
        "Water Client",
        Renderer2D.Drawing.getRGBAndAlternateTheme());
    water.client.internal.alternate.HudModule.applyRenderer2D(
        renderer2D,
        (amount3 + floatValue3),
        primaryAmount,
        (floatValue + floatValue2 + amount - 55.0F),
        40.64F,
        13.0F,
        1.0F);
    float floatValue4 = amount3 + floatValue3 - 103.5F;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue4 + 140.75F,
        primaryAmount + 25.5F,
        28.0F,
        text,
        Renderer2D.Drawing.getRGBAndAlternateTheme());
    renderer2D.applyRenderer2D(
        floatValue4 + floatValue,
        primaryAmount + 15.0F,
        2.34F,
        11.21F,
        4.0F,
        Renderer2D.Drawing.computeCountWithCountCount(
            Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 80));
    float floatValue5 = floatValue4 + floatValue + 33.0F;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue5,
        primaryAmount + 25.5F,
        28.0F,
        String.valueOf(FpsFixModule.isEnabled(instance.getCurrentFps())),
        Renderer2D.Drawing.getRGBAndAlternateTheme());
    floatValue5 +=
        renderer2D.computeFontObject(
                FontRegistry.tertiaryFontObject,
                String.valueOf(FpsFixModule.isEnabled(instance.getCurrentFps())),
                28.0F)
            .amount;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue5,
        primaryAmount + 25.5F,
        28.0F,
        "fps",
        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
    renderer2D.applyRenderer2D(
        floatValue4 + floatValue + floatValue2,
        primaryAmount + 15.0F,
        2.34F,
        11.21F,
        4.0F,
        Renderer2D.Drawing.computeCountWithCountCount(
            Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 80));
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue4 + floatValue + floatValue2 + 33.0F,
        primaryAmount + 25.5F,
        28.0F,
        text2,
        Renderer2D.Drawing.getRGBAndAlternateTheme());
    AlternateDragManager.getINSTANCE().remove(dragState);
    String text3 = getNetworkHandler();
    String text4 = getNetworkHandlerForInstance();
    String text5 = text3;
    String text6 = "";
    int intValue3 = text3.lastIndexOf(46);
    if (intValue3 > 0 && intValue3 < text3.length() - 1) {
      text5 = text3.substring(0, intValue3);
      text6 = text3.substring(intValue3);
    }
    float amount4 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text5, 28.0F).amount;
    float amount5 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text6, 28.0F).amount;
    float floatValue6 = amount4 + amount5 + 44.0F;
    String text7 = text4.replace("ms", "");
    float amount6 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text7, 28.0F).amount;
    float amount7 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, "ms", 28.0F).amount;
    AlternateDragManager.DragState dragState2 =
        AlternateDragManager.getINSTANCE()
            .beginDrag(
                "watermarkBottom",
                20.0F,
                69.6F,
                (floatValue6 + (amount6 + amount7 + 42.0F)),
                40.64F);
    float amount8 = dragState2.getAmount();
    float primaryAmount2 = dragState2.getPrimaryAmount();
    water.client.internal.alternate.HudModule.applyRenderer2D(
        renderer2D,
        amount8,
        primaryAmount2,
        (floatValue6 + (amount6 + amount7 + 42.0F)),
        40.64F,
        13.0F,
        1.0F);
    float floatValue7 = amount8 + 38.0F;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue7,
        primaryAmount2 + 24.5F,
        28.0F,
        text5,
        Renderer2D.Drawing.getRGBAndAlternateTheme());
    floatValue7 += amount4;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue7,
        primaryAmount2 + 24.5F,
        28.0F,
        text6,
        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
    renderer2D.applyRenderer2D(
        amount8 + floatValue6,
        primaryAmount2 + 14.5F,
        2.34F,
        11.21F,
        4.0F,
        Renderer2D.Drawing.computeCountWithCountCount(
            Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 80));
    float floatValue8 = amount8 + 28.0F + floatValue6;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue8,
        primaryAmount2 + 24.5F,
        28.0F,
        text7,
        Renderer2D.Drawing.getRGBAndAlternateTheme());
    floatValue8 += amount6;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue8,
        primaryAmount2 + 24.5F,
        28.0F,
        "ms",
        Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
    AlternateDragManager.getINSTANCE().remove(dragState2);
  }

  private static String getNetworkHandler() {
    AlternateRadarHud.ensureInitialized();
    if (instance.isConnectedToLocalServer()) {
      return "localhost";
    }
    String text = null;
    if (instance.getCurrentServerEntry() != null) {
      text = instance.getCurrentServerEntry().address;
    }
    if (text != null && !text.isEmpty() && text.matches(".*[a-zA-Z].*")) {
      int intValue = text.lastIndexOf(58);
      return intValue > 0 ? text.substring(0, intValue) : text;
    }
    if (instance.getNetworkHandler() != null
        && instance.getNetworkHandler().getConnection() != null) {
      SocketAddress address = instance.getNetworkHandler().getConnection().getAddress();
      if (address != null) {
        String text2 = address.toString();
        if (text2.startsWith("/")) {
          text2 = text2.substring(1);
        }
        int intValue2 = text2.lastIndexOf(58);
        if (intValue2 > 0) {
          return text2.substring(0, intValue2);
        }
        return text2;
      }
    }
    return "N/A";
  }

  private static String getNetworkHandlerForInstance() {
    AlternateRadarHud.ensureInitialized();
    if (instance.getNetworkHandler() != null && instance.player != null) {
      PlayerListEntry playerListEntry =
          instance.getNetworkHandler().getPlayerListEntry(instance.player.getUuid());
      if (playerListEntry != null) {
        return playerListEntry.getLatency() + "ms";
      }
    }
    return "0ms";
  }
}
