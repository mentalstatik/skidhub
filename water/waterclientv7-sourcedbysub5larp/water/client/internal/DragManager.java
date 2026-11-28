package water.client.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import water.client.legacy.module.InterfaceModule;

public final class DragManager {
  private static final DragManager INSTANCE = new DragManager();
  private final List<DraggableComponent> aliases = new ArrayList<>();
  private final Set<String> strings = new HashSet<>();
  private DraggableComponent get;
  private static final long h = 100000L;

  private DragManager() {
    Object value = null;
    this.get = (DraggableComponent) value;
  }

  public static DragManager getINSTANCE() {
    return INSTANCE;
  }

  public void applyDragManager(DraggableComponent draggableComponent) {
    this.aliases.add(draggableComponent);
  }

  public void has() {
    new InformationHud();
    ConfigManager.hasForConfigManager();
    EventBus.getINSTANCE().subscribe(this);
  }

  public void remove(DraggableComponent draggableComponent) {
    DragCoordinates.ensureInitialized();
    this.aliases.remove(draggableComponent);
    if (this.get == draggableComponent) {
      Object value = null;
      this.get = (DraggableComponent) value;
    }
  }

  @Subscribe
  public void onCloseScreen(ScreenOpenEvent screenOpenEvent) {
    DragCoordinates.ensureInitialized();
    if (screenOpenEvent.getScreen() instanceof ChatScreen) {
      if (this.get != null) {
        this.get.getDragPosition().setPrimaryAmountForPrimaryDragSpring();
        Object value = null;
        this.get = (DraggableComponent) value;
        ConfigManager.createDirectories();
      }
    }
  }

  public void removeForAliases(DraggableComponent settings) {
    DragCoordinates.ensureInitialized();
    int intValue = this.aliases.indexOf(settings);
    if (intValue >= 0) {
      if (intValue != this.aliases.size() - 1) {
        this.aliases.remove(intValue);
        this.aliases.add(settings);
        return;
      }
    }
  }

  public boolean matchesState() {
    return MinecraftClient.getInstance().currentScreen instanceof ChatScreen;
  }

  private void computeGetClass(DraggableComponent draggableComponent, Throwable throwable) {
    try {
      HudDrawing.resetTertiaryEnabled();
      Render2D.flush();
    } catch (Throwable failure) {
    }
    String name = draggableComponent.getClass().getName();
    if (this.strings.add(name)) {
      ClientLog.logger.error(
          "[DragSystem] Component {} failed to render and was isolated", name, throwable);
    }
  }

  private void resetPrimaryEnabled() {
    DragCoordinates.ensureInitialized();
    boolean flag = false;
    if (this.get != null) {
      this.get.getDragPosition().setPrimaryAmountForPrimaryDragSpring();
      Object value = null;
      this.get = (DraggableComponent) value;
      flag = true;
    }
    for (DraggableComponent draggableComponent : this.aliases) {
      if (draggableComponent.getDragPosition().isEnabled()) {
        draggableComponent.getDragPosition().setPrimaryAmountForPrimaryDragSpring();
        flag = true;
      }
    }
    if (flag) {
      ConfigManager.createDirectories();
    }
  }

  public void getResetPrimaryDragSpring(Framebuffer framebuffer) {
    DragCoordinates.ensureInitialized();
    if (framebuffer != null
        && this.matchesState()
        && framebuffer.textureWidth > 0
        && framebuffer.textureHeight > 0) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE == null
          || !instanceForINSTANCE.dragStyleSetting.is("Обычный")
              && instanceForINSTANCE.dragWavesSetting.getValue()) {
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance.getWindow() != null) {
          float floatValue = Math.max(1.0F, DragCoordinates.getWindowAndFramebufferWidth());
          float floatValue2 = Math.max(1.0F, DragCoordinates.getWindowAndFramebufferHeight());
          float floatValue3 =
              (float) framebuffer.textureWidth / Math.max(1, framebuffer.textureHeight);
          long longValue = System.currentTimeMillis();
          float amountAndCurrentTimeMillis = DragPosition.getAmountAndCurrentTimeMillis();
          float floatValue4 = Math.max(0.0F, Math.min(1.0F, amountAndCurrentTimeMillis / 0.12F));
          float[] floatValues = new float[152];
          int index = 0;
          for (DraggableComponent draggableComponent : this.aliases) {
            if (index >= 16) {
              break;
            }
            if (draggableComponent.getDragPosition().isEnabled()) {
              float floatValue5 = draggableComponent.width();
              float floatValue6 = draggableComponent.height();
              float floatValue7 =
                  draggableComponent.getDragPosition().getRenderX() + floatValue5 * 0.5F;
              float floatValue8 =
                  draggableComponent.getDragPosition().getRenderY() + floatValue6 * 0.5F;
              float floatValue9 = floatValue7 / floatValue;
              float floatValue10 = 1.0F - floatValue8 / floatValue2;
              float floatValue11 = Math.max(floatValue5, floatValue6) * 0.5F / floatValue2;
              float floatValue12 = Math.max(0.04F, Math.min(0.15F, floatValue11 * 0.6F));
              int index2 = 24 + index * 8;
              floatValues[index2] = floatValue9;
              floatValues[index2 + 1] = floatValue10;
              floatValues[index2 + 2] = (amountAndCurrentTimeMillis * (floatValue11 + 0.1F));
              floatValues[index2 + 3] = floatValue12;
              floatValues[index2 + 4] =
                  (0.02F * (floatValue4 * (1.0F - amountAndCurrentTimeMillis)));
              floatValues[index2 + 5] = (floatValue4 * (1.0F - amountAndCurrentTimeMillis));
              floatValues[index2 + 6] = floatValue11;
              index++;
            }
          }
          if (index != 0) {
            floatValues[0] = index;
            floatValues[1] = floatValue3;
            floatValues[2] = (float) (longValue % h) / 1000.0F;
            floatValues[3] = 0.0F;
            floatValues[4] = 1.0F;
          }
        }
      }
    }
  }

  public List<DraggableComponent> unmodifiableList() {
    return Collections.unmodifiableList(this.aliases);
  }

  @Subscribe
  public void onHud(GuiRenderEvent guiRenderEvent) {
    DragCoordinates.ensureInitialized();
    if (!HudRenderLayers.canOverlay(MinecraftClient.getInstance())) {
      DrawContext drawContext = guiRenderEvent.getDrawContext();
      boolean flag = this.matchesState();
      if (!flag) {
        this.resetPrimaryEnabled();
      }
      float window = DragCoordinates.getWindow();
      float windowForMouse = DragCoordinates.getWindowForMouse();
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      boolean flag2 =
          instanceForINSTANCE != null && instanceForINSTANCE.dragStyleSetting.is("Обычный");
      boolean flag3 = flag2 && instanceForINSTANCE.dragTiltSetting.getValue();
      SplitLayout instance = SplitLayout.getINSTANCE();
      instance.beginFrame();
      instance.getDragPosition();
      if (flag) {
        for (DraggableComponent draggableComponent : this.aliases) {
          if (draggableComponent.isEnabled()
              && !instance.matchesDraggableComponent(draggableComponent)) {
            draggableComponent
                .getDragPosition()
                .resetPrimaryDragSpring(
                    window,
                    windowForMouse,
                    draggableComponent.widthForDraggableComponent(),
                    draggableComponent.heightForDraggableComponent(),
                    flag2);
          }
        }
      }
      for (DraggableComponent draggableComponent2 : this.aliases) {
        draggableComponent2.getDragPosition().clamp(window, flag3);
      }
      for (DraggableComponent draggableComponent3 : this.aliases) {
        DragPosition dragPosition = draggableComponent3.getDragPosition();
        if (!dragPosition.isEnabled() && !instance.matchesDraggableComponent(draggableComponent3)) {
          dragPosition.updateAmount(draggableComponent3.width(), draggableComponent3.height());
        }
      }
      for (DraggableComponent draggableComponent4 : this.aliases) {
        if (draggableComponent4.isEnabledForEnabled()
            && !instance.matchesDraggableComponent(draggableComponent4)) {
          SplitLayout.SnapTarget snapTarget = instance.computeSnapTarget(draggableComponent4);
          if (snapTarget != null) {
            HudDrawing.updateTertiaryEnabled(
                snapTarget.x,
                snapTarget.y,
                snapTarget.width,
                snapTarget.height,
                snapTarget.amount,
                snapTarget.splitIndex,
                snapTarget.xAmount,
                snapTarget.yAmount,
                snapTarget.widthAmount,
                snapTarget.heightAmount,
                snapTarget.primaryAmount);
            try {
              draggableComponent4.getMatrices(drawContext);
            } catch (Throwable failure) {
              this.computeGetClass(draggableComponent4, failure);
            } finally {
              HudDrawing.resetTertiaryEnabled();
            }
          } else {
            try {
              draggableComponent4.getMatrices(drawContext);
            } catch (Throwable failure2) {
              this.computeGetClass(draggableComponent4, failure2);
            }
          }
        }
      }
      if (flag) {
        for (DraggableComponent draggableComponent5 : this.aliases) {
          if (draggableComponent5.isEnabled()
              && !instance.matchesDraggableComponent(draggableComponent5)) {
            try {
              DragPosition dragPosition2 = draggableComponent5.getDragPosition();
              float floatValue = draggableComponent5.width();
              float floatValue2 = draggableComponent5.height();
              float floatValue3 = draggableComponent5.heightForDraggableComponent();
              float floatValue4 = draggableComponent5.widthForDraggableComponent();
              dragPosition2.getAmount(floatValue, floatValue2, floatValue4, floatValue3);
            } catch (Throwable failure3) {
              this.computeGetClass(draggableComponent5, failure3);
            }
          }
        }
      }
    }
  }

  public JsonObject getAddProperty() {
    JsonObject jsonObject = new JsonObject();
    DragCoordinates.ensureInitialized();
    for (DraggableComponent draggableComponent : this.aliases) {
      JsonObject value = new JsonObject();
      value.addProperty("x", draggableComponent.getDragPosition().getAmount());
      value.addProperty("y", draggableComponent.getDragPosition().getPrimaryAmount());
      jsonObject.add(draggableComponent.getString(), value);
    }
    return jsonObject;
  }

  public void has(JsonObject jsonObject) {
    DragCoordinates.ensureInitialized();
    if (jsonObject != null) {
      for (DraggableComponent draggableComponent : this.aliases) {
        JsonElement jsonElement =
            jsonObject.has(draggableComponent.getString())
                ? jsonObject.get(draggableComponent.getString())
                : null;
        if (jsonElement != null && jsonElement.isJsonObject()) {
          JsonObject asJsonObject = jsonElement.getAsJsonObject();
          try {
            if (asJsonObject.has("x")) {
              draggableComponent.getDragPosition().updateAmount(asJsonObject.get("x").getAsFloat());
            }
            if (asJsonObject.has("y")) {
              draggableComponent
                  .getDragPosition()
                  .updatePrimaryAmount(asJsonObject.get("y").getAsFloat());
            }
            draggableComponent.getDragPosition().updateAmount();
          } catch (Exception failure) {
          }
        }
      }
    }
  }

  @Subscribe
  public void onMouseButton(MouseButtonEvent mouseButtonEvent) {
    DragCoordinates.ensureInitialized();
    if (this.matchesState()) {
      float window = DragCoordinates.getWindow();
      float windowForMouse = DragCoordinates.getWindowForMouse();
      if (mouseButtonEvent.action == MouseButtonEvent.Action.PRESS && mouseButtonEvent.count == 1) {
        if (this.get != null) {
          this.get.getDragPosition().setPrimaryAmount();
          Object value = null;
          this.get = (DraggableComponent) value;
          ConfigManager.createDirectories();
          mouseButtonEvent.resetEnabled();
          return;
        }
      }
      if (mouseButtonEvent.action == MouseButtonEvent.Action.PRESS && mouseButtonEvent.count == 1) {
        for (int index = this.aliases.size() - 1; index >= 0; index--) {
          DraggableComponent draggableComponent = this.aliases.get(index);
          if (draggableComponent.isEnabled()
              && draggableComponent.matchesAmount(window, windowForMouse)) {
            SplitLayout.getINSTANCE().matchesState();
          }
        }
      } else if (mouseButtonEvent.count == 0) {
        if (mouseButtonEvent.action == MouseButtonEvent.Action.PRESS) {
          SplitLayout instance = SplitLayout.getINSTANCE();
          for (int index2 = this.aliases.size() - 1; index2 >= 0; index2--) {
            DraggableComponent get2 = this.aliases.get(index2);
            if (get2.isEnabled() && !instance.matchesDraggableComponentForSplitAnimations(get2)) {
              SplitComponent splitComponent;
              if (get2 instanceof SplitComponent
                  && (splitComponent = (SplitComponent) get2).getDraggableComponent() != null
                  && !splitComponent
                      .getDraggableComponent()
                      .buildHudSettingsForSettingWidgets()
                      .isEmpty()) {
                get2.getDragPosition().getRenderX();
                get2.getDragPosition().getRenderY();
                get2.width();
                DragComponents.matchesState();
              }
              if (get2.getDragPosition()
                  .matchesAmount(window, windowForMouse, get2.width(), get2.height())) {
                this.get = get2;
                this.removeForAliases(get2);
                mouseButtonEvent.resetEnabled();
                return;
              }
            }
          }
        } else if (mouseButtonEvent.action == MouseButtonEvent.Action.RELEASE) {
          if (this.get != null) {
            this.get.getDragPosition().setPrimaryAmountForPrimaryDragSpring();
            Object value2 = null;
            this.get = (DraggableComponent) value2;
            ConfigManager.createDirectories();
            mouseButtonEvent.resetEnabled();
          }
        }
      }
    }
  }
}
