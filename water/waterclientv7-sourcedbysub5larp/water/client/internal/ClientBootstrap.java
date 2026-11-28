package water.client.internal;

import java.io.File;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class ClientBootstrap {
  public static ClientBootstrap INSTANCE;
  public AlternateModuleManager manager;
  public final String string = "WaterClient";
  public final String primaryString = "v1";
  public final String secondaryString = "1.21.4";
  public final File preRoot = new File("C:\\", "WaterClient\\");
  public final File root = new File(this.preRoot, "WaterClient");
  public final String tertiaryString = "waterclient";
  public static AcousticEngine acousticEngine;
  public GuiConfigStore guiManager;
  public RotationModes componentManager;
  public AlternateConfigManager configManager;
  public FriendManager friendManager;
  private final ClientServices rpc = new ClientServices();
  private static GlRenderBackend glRenderBackend;
  private static Renderer2D renderer2D;
  private static FontObject fontObject;
  private static volatile boolean enabled = false;
  private static volatile boolean primaryEnabled = false;

  public ClientBootstrap() {
    FeatureModule.ensureInitialized();
  }

  public static Renderer2D getApplyClientBootstrap() {
    resetGlRenderBackend();
    return renderer2D;
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  public void getAlternateTheme() {
    System.out.println("[WaterClient] onInitializeClient() START");
    INSTANCE = this;
    this.manager = new AlternateModuleManager();
    this.friendManager = new FriendManager();
    this.configManager = new AlternateConfigManager();
    FriendManager.getParent();
    this.guiManager = new GuiConfigStore();
    this.componentManager = new RotationModes();
    this.componentManager.init();
    this.guiManager.getParentFile();
    ThemeTransition.alternateTheme = this.guiManager.getAlternateTheme();
    ThemeTransition.primaryAlternateTheme = this.guiManager.getAlternateTheme();
    acousticEngine = AcousticEngine.getAcousticEngine();
    acousticEngine.initialize();
    AlternateClientServices.getINSTANCE();
    AlternateEventManager.computeGetClass(this);
    primaryEnabled = true;
    System.out.println(
        "[WaterClient] onInitializeClient() COMPLETE - modInitialized=" + primaryEnabled);
  }

  public static void resetGlRenderBackend() {
    if (!enabled) {
      bindBuffer();
    }
  }

  private static synchronized void bindBuffer() {
    if (!enabled) {
      GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
      try {
        glRenderBackend = new GlRenderBackend();
        renderer2D = new Renderer2D(glRenderBackend);
        FontRegistry.setGlRenderBackend(glRenderBackend, renderer2D);
        fontObject = FontRegistry.fontObject;
        enabled = true;
      } finally {
        GlStateTracker.bindBuffer(integer);
      }
    }
  }

  public static void getWindow() {
    if (primaryEnabled) {
      GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
      try {
        if (!enabled) {
          bindBuffer();
        }
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance == null || instance.getWindow() == null) {
          return;
        }
        int framebufferWidth = instance.getWindow().getFramebufferWidth();
        int framebufferHeight = instance.getWindow().getFramebufferHeight();
        if (framebufferWidth > 0 && framebufferHeight > 0) {
          AnimationSystem.getINSTANCE().update();
          AlternateDragManager instance2 = AlternateDragManager.getINSTANCE();
          instance2.isFinite(instance, renderer2D, framebufferWidth, framebufferHeight);
          try {
            renderer2D.clear(framebufferWidth, framebufferHeight);
            try {
              AlternateEventManager.computeGetClass(
                  new UnderlayRenderEvent(
                      instance, renderer2D, fontObject, framebufferWidth, framebufferHeight));
              return;
            } finally {
              renderer2D.clearForBackendShapes();
            }
          } finally {
            instance2.resetEnabled();
          }
        }
      } finally {
        GlStateTracker.bindBuffer(integer);
      }
    }
  }

  public AlternateModuleManager getManager() {
    return this.manager;
  }

  public String getName() {
    return "WaterClient";
  }

  public String getVersion() {
    return "v1";
  }

  public String getTitle() {
    return "1.21.4";
  }

  public File getPreRoot() {
    return this.preRoot;
  }

  public File getRoot() {
    return this.root;
  }

  public String getRootRes() {
    return "waterclient";
  }

  public GuiConfigStore getGuiManager() {
    return this.guiManager;
  }

  public RotationModes getComponentManager() {
    return this.componentManager;
  }

  public AlternateConfigManager getConfigManager() {
    return this.configManager;
  }

  public FriendManager getFriendManager() {
    return this.friendManager;
  }

  public ClientServices getRpc() {
    return this.rpc;
  }

  public void setManager(AlternateModuleManager manager2) {
    this.manager = manager2;
  }

  public void setGuiManager(GuiConfigStore guiManager2) {
    this.guiManager = guiManager2;
  }

  public void setComponentManager(RotationModes componentManager2) {
    this.componentManager = componentManager2;
  }

  public void setConfigManager(AlternateConfigManager configManager2) {
    this.configManager = configManager2;
  }

  public void setFriendManager(FriendManager friendManager2) {
    this.friendManager = friendManager2;
  }
}
