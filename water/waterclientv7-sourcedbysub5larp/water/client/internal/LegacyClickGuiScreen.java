package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class LegacyClickGuiScreen extends Screen {
  public static final LegacyClickGuiScreen INSTANCE = new LegacyClickGuiScreen();
  private static final String elementCodec = "WaterClient";

  private LegacyClickGuiScreen() {
    super(Text.literal(elementCodec));
  }

  @Override
  public void onDisplayed() {
    MinecraftClient.getInstance().setScreen(new ClickGuiScreen());
  }

  public void warmupRender() {}

  public static boolean matchesState() {
    return MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen;
  }

  public static void setScreen(Screen screen) {
    MinecraftClient.getInstance().setScreen(screen);
  }

  public static boolean isTyping() {
    return MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen clickGuiScreen
        && clickGuiScreen.isTyping();
  }

  public static GuiShatterState getINSTANCE() {
    return GuiShatterState.INSTANCE;
  }

  public static boolean matchesStateForLegacyClickGuiScreen() {
    return false;
  }

  public static void initialize() {}

  public static void initializeForLegacyClickGuiScreen() {}

  public static void primaryInitialize() {}

  public static void acceptEnabled(boolean flag, boolean flag2) {}

  public static void secondaryInitialize() {}

  public static void tertiaryInitialize() {}

  public static void quaternaryInitialize() {}

  public static void quinaryInitialize() {}

  public static void ensureInitialized() {}
}
