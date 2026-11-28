package water.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import water.client.internal.ChunkFinderHud;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClickGuiScreen;
import water.client.internal.KawaseBlur;
import water.client.internal.KeyActivatedModule;
import water.client.internal.MusicScreens;
import water.client.internal.NotificationManager;
import water.client.internal.SharedGuiManager;
import water.client.internal.SpotifyQueuePanel;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;
import water.client.module.features.FreeLookModule;
import water.client.module.features.HudModule;
import water.client.module.features.NameTagsModule;
import water.client.module.features.OldDonutScoreboardModule;
import water.client.module.features.PearlESPModule;
import water.client.module.features.PlayerDetectorModule;
import water.client.module.features.StaffDetectorModule;
import water.client.module.features.WaterModule;

public class WaterRuntime {
  public static final Logger logger = LoggerFactory.getLogger("Water");
  private static KeyBinding keyBinding;

  public static boolean matchesKey(int key, int scancode) {
    return keyBinding != null && keyBinding.matchesKey(new KeyInput(key, scancode, 0));
  }

  public static int getCode() {
    if (keyBinding == null) {
      return 344;
    }
    Key key = InputUtil.fromTranslationKey(keyBinding.getBoundKeyTranslationKey());
    return key.getCategory() == Type.MOUSE && key.getCode() == 2 ? 1002 : key.getCode();
  }

  public static void createFromCode(int code) {
    if (keyBinding != null) {
      if (code == 1000 || code == 1001) {
        code = 344;
      }
      Type type = code != 1002 && (code < 0 || code > 7) ? Type.KEYSYM : Type.MOUSE;
      keyBinding.setBoundKey(
          code < 0 ? InputUtil.UNKNOWN_KEY : type.createFromCode(code == 1002 ? 2 : code));
      KeyBinding.updateKeysByCode();
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.options != null) {
        instance.options.write();
      }
    }
  }

  public static void toggleClickGui() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null) {
      instance.execute(
          () -> {
            if (ClickGuiInput.getScreen() != null) {
              ClickGuiInput.applyClickGuiInput();
            } else if (instance.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
              clickGuiScreen.close();
            } else if (instance.world != null && WaterModule.matchesStateForValue3DSetting()) {
              ClickGuiInput.getWindow(new ClickGuiScreen());
            } else {
              if (instance.currentScreen instanceof ClickGuiScreen clickGuiScreen2) {
                clickGuiScreen2.close();
              } else {
                instance.setScreen(new ClickGuiScreen());
                if (instance.mouse != null) {
                  instance.mouse.unlockCursor();
                }
              }
            }
          });
    }
  }

  public void initializeEvents() {
    logger.info("Initializing Water Client (Yarn Mappings)");
    ModuleManager.INSTANCE.init();
    keyBinding =
        KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.water.toggle_menu",
                Type.KEYSYM,
                344,
                Category.create(Identifier.of("water", "general"))));
    HudRenderCallback.EVENT.register(
        (drawContext, renderTickCounter) -> {
          try {
            StaffDetectorModule.getMatrices(drawContext);
          } catch (Exception failure) {
            logger.debug("Staff HUD render failed", failure);
          }
        });
    HudRenderCallback.EVENT.register(
        (drawContext2, renderTickCounter2) -> {
          try {
            NameTagsModule.renderHud(drawContext2, renderTickCounter2.getTickProgress(false));
            PearlESPModule.lerp(drawContext2, renderTickCounter2.getTickProgress(false));
            HudModule.isEnabled(drawContext2);
            KawaseBlur.resetPrimaryEnabled();
            SpotifyQueuePanel.enabled = HudModule.isEnabledForSpotifyQueueSetting();
            if (SpotifyQueuePanel.enabled) {
              MinecraftClient instance = MinecraftClient.getInstance();
              if (instance != null) {
                double scaleFactor = instance.getWindow().getScaleFactor();
                double doubleValue = instance.mouse.getX() / scaleFactor;
                double doubleValue2 = instance.mouse.getY() / scaleFactor;
                SpotifyQueuePanel.drawText(drawContext2, doubleValue, doubleValue2);
              }
            }
            OldDonutScoreboardModule.isEnabled(drawContext2);
            NotificationManager.INSTANCE.render(drawContext2);
            MinecraftClient instance2 = MinecraftClient.getInstance();
            if (instance2.currentScreen instanceof ChatScreen) {
              double scaleFactor2 = instance2.getWindow().getScaleFactor();
              Math.round(instance2.mouse.getX() / scaleFactor2);
              Math.round(instance2.mouse.getY() / scaleFactor2);
              MusicScreens.INSTANCE.isFinite(drawContext2);
            }
          } catch (Throwable failure2) {
          }
        });
    HudRenderCallback.EVENT.register(
        (drawContext3, renderTickCounter3) -> {
          try {
            ChunkFinderHud.getMatrices(drawContext3);
          } catch (Exception failure3) {
            logger.debug("OG chunk toast render failed", failure3);
          }
        });
    HudRenderCallback.EVENT.register(
        (drawContext4, renderTickCounter4) -> {
          try {
            PlayerDetectorModule.isEnabled(drawContext4);
          } catch (Exception failure4) {
            logger.debug("Player detector HUD render failed", failure4);
          }
        });
    ClientTickEvents.END_CLIENT_TICK.register(
        minecraftClient -> {
          ClickGuiInput.clearForScreen();
          SharedGuiManager.clearForPlayer();
          ModuleManager.INSTANCE.onTick();
          if ((minecraftClient.currentScreen == null
                  || ClickGuiInput.isWindowFocused()
                  || minecraftClient.currentScreen instanceof ClickGuiScreen clickGuiScreen
                      && clickGuiScreen.allowsGameInput())
              && minecraftClient.getWindow() != null
              && !ClickGuiInput.canCapturesOverlayInput()) {
            for (FeatureModule featureModule : ModuleManager.INSTANCE.getFeatureModules()) {
              if (minecraftClient.currentScreen == null
                  || featureModule instanceof FreeLookModule) {
                int countForCount = featureModule.getKeyBind();
                KeyActivatedModule keyActivatedModule =
                    featureModule instanceof KeyActivatedModule keyActivatedModule2
                        ? keyActivatedModule2
                        : null;
                int intValue = keyActivatedModule != null ? keyActivatedModule.getCount() : 0;
                if (countForCount >= 32 && countForCount <= 348) {
                  try {
                    boolean primaryEnabled =
                        GLFW.glfwGetKey(minecraftClient.getWindow().getHandle(), countForCount)
                            == 1;
                    if (primaryEnabled
                        && !featureModule.primaryEnabled
                        && intValue != countForCount) {
                      featureModule.onBindPressed();
                    }
                    featureModule.primaryEnabled = primaryEnabled;
                  } catch (Exception failure5) {
                  }
                } else {
                  featureModule.primaryEnabled = false;
                }
                if (keyActivatedModule != null && intValue != 0) {
                  try {
                    boolean enabled =
                        keyActivatedModule.canCount(minecraftClient.getWindow().getHandle());
                    if (enabled && !keyActivatedModule.enabled) {
                      keyActivatedModule.onActivationKeyPressed();
                    }
                    keyActivatedModule.enabled = enabled;
                  } catch (Exception failure6) {
                  }
                }
              }
            }
          }
        });
  }
}
