package water.client.legacy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import water.client.internal.ClientBootstrap;
import water.client.internal.ClientLog;
import water.client.internal.EventBus;
import water.client.internal.KeyActivatedModule;
import water.client.internal.KeyBind;
import water.client.internal.KeyboardEvent;
import water.client.internal.MouseButtonEvent;
import water.client.internal.MouseScrollEvent;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.ServerModulePolicy;
import water.client.internal.Subscribe;
import water.client.internal.alternate.RegionMapModule;
import water.client.legacy.module.AmbienceModule;
import water.client.legacy.module.ClickGuiModule;
import water.client.legacy.module.ClientSoundsModule;
import water.client.legacy.module.DeathCoordsModule;
import water.client.legacy.module.ElytraSwapModule;
import water.client.legacy.module.FreelookModule;
import water.client.legacy.module.NameTagsModule;
import water.client.legacy.module.NoRenderModule;
import water.client.legacy.module.TargetESPModule;
import water.client.legacy.module.WaterClientModuleModule;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class LegacyModuleManager {
  private static final LegacyModuleManager INSTANCE = new LegacyModuleManager();
  private final List<LegacyModule> aliases = new ArrayList<>();
  private final Set<String> strings = new HashSet<>();
  private final MinecraftClient instance = MinecraftClient.getInstance();

  private LegacyModuleManager() {}

  public <T extends LegacyModule> T isInstance(Class<T> type) {
    for (LegacyModule legacyModule : this.aliases) {
      if (type.isInstance(legacyModule)) {
        return (T) legacyModule;
      }
    }
    return null;
  }

  public static LegacyModuleManager getINSTANCE() {
    return INSTANCE;
  }

  private void getString(LegacyModule... legacyModuleArray) {
    for (LegacyModule legacyModule : legacyModuleArray) {
      if (legacyModule != null) {
        String string = legacyModule.getString();
        String text = computeString(string);
        if (this.strings.add(text)) {
          this.aliases.add(legacyModule);
        }
      }
    }
  }

  public void getString() {
    this.getStringForINSTANCE();
    LegacyModule[] legacyModuleArray =
        new LegacyModule[] {
          new AmbienceModule(),
          new ClickGuiModule(),
          new FreelookModule(),
          new NameTagsModule(),
          new NoRenderModule(),
          new TargetESPModule(),
          new ClientSoundsModule(),
          new DeathCoordsModule(),
          new ElytraSwapModule()
        };
    this.getString(legacyModuleArray);
    EventBus.getINSTANCE().subscribe(this);
  }

  private void getStringForINSTANCE() {
    try {
      ModuleManager.INSTANCE.init();
      ArrayList arrayList = new ArrayList();
      RegionMapModule regionMapModule = ClientBootstrap.INSTANCE.manager.get(RegionMapModule.class);
      arrayList.add(new water.client.legacy.module.RegionMapModule(regionMapModule));
      for (FeatureModule val$active : ModuleManager.INSTANCE.getFeatureModules()) {
        arrayList.add(new WaterClientModuleModule(val$active));
      }
      Object[] valueArray = arrayList.toArray(new LegacyModule[0]);
      LegacyModule[] legacyModuleArray = (LegacyModule[]) valueArray;
      this.getString(legacyModuleArray);
    } catch (Throwable failure) {
      ClientLog.logger.error("Failed to register Water modules in Water Client GUI", failure);
    }
  }

  private static String computeString(String text) {
    return text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "");
  }

  public List<LegacyModule> unmodifiableList() {
    return Collections.unmodifiableList(this.aliases);
  }

  @Subscribe
  public void onKey(KeyboardEvent keyboardEvent) {
    if (!this.matchesState()) {
      if (keyboardEvent.action == KeyboardEvent.Action.PRESS) {
        int count = keyboardEvent.count;
        this.canINSTANCE(count, true);
      } else if (keyboardEvent.action == KeyboardEvent.Action.RELEASE) {
        int count2 = keyboardEvent.count;
        this.canINSTANCE(count2, false);
      }
    }
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      var currentServerEntry = ServerModulePolicy.getCurrentServerEntry();
      for (LegacyModule legacyModule : this.aliases) {
        if (legacyModule.isEnabled()) {
          if (ServerModulePolicy.canClass(legacyModule, currentServerEntry)) {
            legacyModule.getINSTANCEAndOnDisable();
          } else {
            String getClass = ServerModulePolicy.computeGetClass(legacyModule, currentServerEntry);
            if (getClass != null) {
              legacyModule.getINSTANCEAndOnDisable();
              ServerModulePolicy.isPrimaryEnabled(getClass);
            }
          }
        }
      }
    }
  }

  private boolean canBindMode(LegacyModule legacyModule, boolean flag) {
    if (legacyModule.getBindMode() == LegacyModule.BindMode.HOLD) {
      legacyModule.getINSTANCE(flag);
      return true;
    } else if (flag) {
      legacyModule.isEnabledAndINSTANCE();
      return true;
    } else {
      return false;
    }
  }

  @Subscribe
  public void onMouse(MouseButtonEvent mouseButtonEvent) {
    if (!this.matchesState()) {
      if (mouseButtonEvent.action == MouseButtonEvent.Action.PRESS) {
        int count = mouseButtonEvent.count;
        this.canComputeCount(count, true);
      } else if (mouseButtonEvent.action == MouseButtonEvent.Action.RELEASE) {
        int count2 = mouseButtonEvent.count;
        this.canComputeCount(count2, false);
      }
    }
  }

  public List<LegacyModule> getList() {
    return this.aliases.stream().filter(LegacyModule::isEnabled).toList();
  }

  @Subscribe
  public void onScroll(MouseScrollEvent mouseScrollEvent) {
    if (!this.matchesState()) {
      int intValue =
          mouseScrollEvent.getDistance() > 0.0
              ? 1000
              : (mouseScrollEvent.getDistance() < 0.0 ? 1001 : -1);
      if (intValue != -1) {
        if (this.canINSTANCE(intValue)) {
          mouseScrollEvent.resetEnabled();
        }
      }
    }
  }

  public List<LegacyModule> getByCategory(LegacyCategory legacyCategory) {
    var stream = this.aliases.stream();
    LegacyCategory legacyCategory2 = legacyCategory;
    return stream
        .filter(legacyModule -> legacyModule.getLegacyCategory() == legacyCategory2)
        .toList();
  }

  private boolean canINSTANCE(int intValue) {
    boolean flag = false;
    for (LegacyModule legacyModule : this.aliases) {
      KeyBind keyBind;
      if (!(legacyModule instanceof ClickGuiModule)
          && (keyBind = legacyModule.getINSTANCE()).matchesStateForKeyBind()
          && keyBind.getKey() == intValue) {
        legacyModule.isEnabledAndINSTANCE();
        flag = true;
      }
    }
    return flag;
  }

  private boolean canComputeCount(int intValue, boolean flag) {
    int key = KeyBind.computeCount(intValue).getKey();
    getCount(key, flag);
    boolean flag2 = false;
    for (LegacyModule legacyModule : this.aliases) {
      if (!canCount(legacyModule, key)) {
        KeyBind instance2 = legacyModule.getINSTANCE();
        if (instance2.matchesStateForKeyBind() && instance2.canBindDevice(intValue)) {
          flag2 |= this.canBindMode(legacyModule, flag);
        }
      }
    }
    return flag2;
  }

  private boolean canINSTANCE(int intValue, boolean flag) {
    getCount(intValue, flag);
    boolean flag2 = false;
    for (LegacyModule legacyModule : this.aliases) {
      KeyBind keyBind;
      if (!(legacyModule instanceof ClickGuiModule)
          && (keyBind = legacyModule.getINSTANCE()).matchesStateForKeyBind()
          && keyBind.getKey() == intValue) {
        if (!canCount(legacyModule, intValue)) {
          flag2 |= this.canBindMode(legacyModule, flag);
        }
      }
    }
    return flag2;
  }

  private boolean matchesState() {
    if (this.instance != null) {
      if (this.instance.currentScreen == null) {
        return false;
      }
    }
    return true;
  }

  private static boolean canCount(LegacyModule legacyModule, int intValue) {
    return legacyModule instanceof WaterClientModuleModule waterClientModuleModule
        && waterClientModuleModule.getVal$active() instanceof KeyActivatedModule keyActivatedModule
        && keyActivatedModule.computeCount() == intValue;
  }

  private static void getCount(int intValue, boolean enabled) {
    if (intValue >= 0) {
      for (FeatureModule featureModule : ModuleManager.INSTANCE.getFeatureModules()) {
        if (featureModule instanceof KeyActivatedModule keyActivatedModule
            && keyActivatedModule.computeCount() == intValue) {
          boolean enabled2 = keyActivatedModule.enabled;
          keyActivatedModule.enabled = enabled;
          if (enabled && !enabled2) {
            keyActivatedModule.onActivationKeyPressed();
          }
        }
      }
    }
  }

  public LegacyModule getString(String headAccessory) {
    for (LegacyModule legacyModule : this.aliases) {
      if (legacyModule.getString().equalsIgnoreCase(headAccessory)) {
        return legacyModule;
      }
    }
    return null;
  }
}
