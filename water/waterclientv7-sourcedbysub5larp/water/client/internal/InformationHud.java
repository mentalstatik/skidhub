package water.client.internal;

import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.StreamerModeModule;

public final class InformationHud {
  private static final float[][] AMOUNT_ARRAY_ARRAY;

  public InformationHud() {
    EventBus.getINSTANCE().subscribe(this);
  }

  private static float computeAmount(InformationHud.ColoredText[] coloredTextArray) {
    float floatValue = 0.0F;
    for (InformationHud.ColoredText coloredText : coloredTextArray) {
      floatValue += Render2D.width("montserrat-semibold", coloredText.text, 7.0F);
    }
    return floatValue;
  }

  private static int getNetworkHandler(MinecraftClient minecraftClient, PlayerEntity playerEntity) {
    if (minecraftClient.getNetworkHandler() == null) {
      return 0;
    }
    PlayerListEntry playerListEntry =
        minecraftClient.getNetworkHandler().getPlayerListEntry(playerEntity.getUuid());
    return playerListEntry == null ? 0 : Math.max(0, playerListEntry.getLatency());
  }

  @Subscribe
  private void onHud(GuiRenderEvent guiRenderEvent) {
    InformationHudModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(InformationHudModule.class);
    if (instance != null && instance.isEnabled()) {
      MinecraftClient instance2 = MinecraftClient.getInstance();
      ClientPlayerEntity player = instance2.player;
      if (player != null && instance2.world != null) {
        float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
        float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
        float floatValue = windowAndFramebufferHeight - 5.0F - 7.0F;
        DrawContext drawContext = guiRenderEvent.getDrawContext();
        Render2D.getBatchedBlurRenderer(drawContext);
        InformationHud.ColoredText[] coloredTextArray =
            new InformationHud.ColoredText[] {
              new InformationHud.ColoredText("BPS ", -3618608), null
            };
        PlayerEntity playerEntity = player;
        coloredTextArray[1] = new InformationHud.ColoredText(format(playerEntity), -11665561);
        InformationHud.ColoredText[] coloredTextArray2 = coloredTextArray;
        coloredTextArray =
            new InformationHud.ColoredText[] {
              new InformationHud.ColoredText("XYZ ", -3618608), null, null
            };
        double x = player.getX();
        double z = player.getZ();
        double y = player.getY();
        coloredTextArray[1] = new InformationHud.ColoredText(isEnabled(x, y, z), -11665561);
        PlayerEntity playerEntity2 = player;
        coloredTextArray[2] =
            new InformationHud.ColoredText("  " + getDimension(instance2, playerEntity2), -3618608);
        InformationHud.ColoredText[] coloredTextArray3 = coloredTextArray;
        coloredTextArray = coloredTextArray2;
        applyRender2D(coloredTextArray2, 5.0F, (floatValue - 10.0F));
        coloredTextArray = coloredTextArray3;
        applyRender2D(coloredTextArray3, 5.0F, floatValue);
        coloredTextArray =
            new InformationHud.ColoredText[] {
              new InformationHud.ColoredText("Ping ", -3618608), null
            };
        PlayerEntity playerEntity3 = player;
        coloredTextArray[1] =
            new InformationHud.ColoredText(
                getNetworkHandler(instance2, playerEntity3) + "ms", -45747);
        InformationHud.ColoredText[] coloredTextArray6 = coloredTextArray;
        InformationHud.ColoredText[] coloredTextArray7 =
            new InformationHud.ColoredText[] {
              new InformationHud.ColoredText("FPS ", -3618608),
              new InformationHud.ColoredText(
                  Integer.toString(FpsFixModule.isEnabled(instance2.getCurrentFps())), -45747)
            };
        InformationHud.ColoredText[] coloredTextArray8 =
            new InformationHud.ColoredText[] {
              new InformationHud.ColoredText("TPS ", -3618608),
              new InformationHud.ColoredText(
                  String.format(Locale.ROOT, "%.1f", PlayerHealth.getNetworkHandlerForAmount()),
                  -45747)
            };
        float floatValue2 = windowAndFramebufferWidth - 5.0F;
        floatValue2 -= computeAmount(coloredTextArray7);
        coloredTextArray = coloredTextArray7;
        applyRender2D(coloredTextArray7, floatValue2, ((floatValue - 10.0F) - 10.0F));
        floatValue2 = windowAndFramebufferWidth - 5.0F;
        floatValue2 -= computeAmount(coloredTextArray8);
        coloredTextArray = coloredTextArray8;
        applyRender2D(coloredTextArray8, floatValue2, (floatValue - 10.0F));
        floatValue2 = windowAndFramebufferWidth - 5.0F;
        floatValue2 -= computeAmount(coloredTextArray6);
        coloredTextArray = coloredTextArray6;
        applyRender2D(coloredTextArray6, floatValue2, floatValue);
        Render2D.flush();
      }
    }
  }

  private static String getDimension(MinecraftClient minecraftClient, PlayerEntity playerEntity) {
    if (StreamerModeModule.isEnabledForHideCoordsSetting()) {
      return "[#, #, #]";
    }
    boolean flag = minecraftClient.world.getDimension().coordinateScale() > 1.0;
    int intValue = (int) Math.floor(playerEntity.getX() * (flag ? 8.0 : 0.125));
    int intValue2 = (int) Math.floor(playerEntity.getZ() * (flag ? 8.0 : 0.125));
    int intValue3 = (int) Math.floor(playerEntity.getY());
    return "[" + intValue + ", " + intValue3 + ", " + intValue2 + "]";
  }

  private static void applyRender2D(
      InformationHud.ColoredText[] coloredTextArray, float floatValue, float floatValue2) {
    for (float[] floatValues : AMOUNT_ARRAY_ARRAY) {
      float floatValue3 = floatValue;
      for (InformationHud.ColoredText coloredText : coloredTextArray) {
        Render2D.applyRender2D(
            "montserrat-semibold",
            coloredText.text,
            floatValue3 + floatValues[0] * 0.2F,
            floatValue2 + floatValues[1] * 0.2F,
            7.0F,
            -16777216);
        floatValue3 += Render2D.width("montserrat-semibold", coloredText.text, 7.0F);
      }
    }
    float floatValue4 = floatValue;
    for (InformationHud.ColoredText coloredText2 : coloredTextArray) {
      Render2D.applyRender2D(
          "montserrat-semibold",
          coloredText2.text,
          floatValue4,
          floatValue2,
          7.0F,
          coloredText2.color);
      floatValue4 += Render2D.width("montserrat-semibold", coloredText2.text, 7.0F);
    }
  }

  private static String format(PlayerEntity playerEntity) {
    double doubleValue = playerEntity.getX() - playerEntity.lastRenderX;
    double doubleValue2 = playerEntity.getZ() - playerEntity.lastRenderZ;
    double doubleValue3 = Math.sqrt(doubleValue * doubleValue + doubleValue2 * doubleValue2) * 20.0;
    return String.format(Locale.ROOT, "%.2f", doubleValue3);
  }

  private static String isEnabled(double doubleValue, double doubleValue2, double doubleValue3) {
    return StreamerModeModule.isEnabledForHideCoordsSetting()
        ? "#, #, #"
        : (int) Math.floor(doubleValue)
            + ", "
            + (int) Math.floor(doubleValue2)
            + ", "
            + (int) Math.floor(doubleValue3);
  }

  static {
    float[][] floatValuesArray;
    float[][] AMOUNT_ARRAY_ARRAY2 = floatValuesArray = new float[8][];
    float[] floatValues;
    float[] floatValues2 = floatValues = new float[2];
    floatValues[0] = -1.0F;
    floatValues2[1] = -1.0F;
    floatValuesArray[0] = floatValues2;
    AMOUNT_ARRAY_ARRAY2[1] = new float[] {0.0F, -1.0F};
    AMOUNT_ARRAY_ARRAY2[2] = new float[] {1.0F, -1.0F};
    AMOUNT_ARRAY_ARRAY2[3] = new float[] {-1.0F, 0.0F};
    AMOUNT_ARRAY_ARRAY2[4] = new float[] {1.0F, 0.0F};
    AMOUNT_ARRAY_ARRAY2[5] = new float[] {-1.0F, 1.0F};
    AMOUNT_ARRAY_ARRAY2[6] = new float[] {0.0F, 1.0F};
    AMOUNT_ARRAY_ARRAY2[7] = new float[] {1.0F, 1.0F};
    AMOUNT_ARRAY_ARRAY = AMOUNT_ARRAY_ARRAY2;
  }

  public static void ensureInitialized() {}

  public record ColoredText(String text, int color) {
    public String text() {
      return this.text;
    }

    public int color() {
      return this.color;
    }
  }
}
