package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import water.client.WaterRuntime;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class CombatAssistModule extends KeyActivatedModule {
  private static final List<CombatAssistModule> COMBAT_ASSIST_MODULES = new ArrayList<>();
  private final CombatModule combatModule;
  private final List<Runnable> runnables = new ArrayList<>();
  private final List<CombatAssistModule.Handler> handlers = new ArrayList<>();
  private CombatKeySettingValue combatKeySettingValue;
  private static final String g = "Liquid combat module failed: {}";

  public CombatAssistModule(CombatModule combatModule2) {
    this(combatModule2, FeatureCategory.COMBAT);
  }

  public CombatAssistModule(CombatModule combatModule2, FeatureCategory COMBAT) {
    super(combatModule2.getString(), COMBAT);
    this.combatModule = combatModule2;
    for (CombatSettingValue combatSettingValue : combatModule2.getCombatSettingValues()) {
      String name = combatSettingValue.getCharSequence().toString();
      if (combatSettingValue instanceof CombatKeySettingValue combatKeySettingValue2) {
        this.combatKeySettingValue = combatKeySettingValue2;
        this.updateCount(combatKeySettingValue2.getPrimaryCount());
      } else {
        if (combatSettingValue instanceof CombatBooleanSettingValue combatBooleanSettingValue) {
          var settingValue = new SettingValue<>(name, combatBooleanSettingValue.isPrimaryEnabled());
          this.addSetting(settingValue);
          this.runnables.add(() -> combatBooleanSettingValue.setEnabled(settingValue.getValue()));
        } else if (combatSettingValue
            instanceof CombatNumberSettingValue combatNumberSettingValue) {
          var settingValue2 =
              new SettingValue<>(
                  name,
                  combatNumberSettingValue.getQuaternaryDistance(),
                  combatNumberSettingValue.getDistance(),
                  combatNumberSettingValue.getPrimaryDistance());
          this.addSetting(settingValue2);
          this.runnables.add(
              () -> combatNumberSettingValue.updateSecondaryDistance(settingValue2.getValue()));
        } else if (combatSettingValue instanceof CombatEnumSettingValue combatEnumSettingValue) {
          String[] textArray =
              (java.lang.String[])
                  combatEnumSettingValue.getList().stream()
                      .map(Object::toString)
                      .toArray(String[]::new);
          ModeSetting modeSetting =
              new ModeSetting(name, textArray[combatEnumSettingValue.getCount()], textArray);
          this.addSetting(modeSetting);
          this.runnables.add(
              () -> {
                for (int index = 0; index < textArray.length; index++) {
                  if (textArray[index].equals(modeSetting.getValue())) {
                    combatEnumSettingValue.setCommandSuggestionScroll(index);
                    break;
                  }
                }
              });
        } else if (combatSettingValue instanceof CombatModeSettingValue combatModeSettingValue) {
          ModeSetting modeSetting2 =
              new ModeSetting(
                  name,
                  combatModeSettingValue.getSettings(),
                  combatModeSettingValue.getStrings().toArray(String[]::new));
          this.addSetting(modeSetting2);
          this.runnables.add(() -> combatModeSettingValue.matchesString(modeSetting2.getValue()));
        } else if (combatSettingValue instanceof CombatTextSettingValue combatTextSettingValue) {
          var settingValue3 = new SettingValue<>(name, combatTextSettingValue.getString());
          this.addSetting(settingValue3);
          this.runnables.add(() -> combatTextSettingValue.updateString(settingValue3.getValue()));
        }
        if (!this.getSettings().isEmpty()) {
          this.getSettings()
              .getLast()
              .visibleWhen(
                  () -> CombatSettingRegistry.matchesCombatSettingValue(combatSettingValue));
        }
      }
    }
    for (Method method2 : combatModule2.getClass().getDeclaredMethods()) {
      if ((method2.isAnnotationPresent(CombatSubscribe.class)
              || method2.isAnnotationPresent(CombatServerRestriction.class))
          && method2.getParameterCount() == 1) {
        method2.setAccessible(true);
        this.handlers.add(new CombatAssistModule.Handler(method2.getParameterTypes()[0], method2));
      }
    }
    COMBAT_ASSIST_MODULES.add(this);
  }

  public boolean matchesState() {
    return this.combatKeySettingValue != null;
  }

  private void setPrimaryCount() {
    for (Runnable runnable : this.runnables) {
      runnable.run();
    }
    if (this.combatKeySettingValue != null) {
      this.combatKeySettingValue.setPrimaryCount(this.computeCount());
    }
    if (this.combatModule instanceof CombatNotificationModule combatNotificationModule) {
      for (CombatSetting combatSetting : combatNotificationModule.getCombatSettings()) {
        combatSetting.applyCombatSettingAndSnapshot();
      }
    }
  }

  @Override
  public void onActivationKeyPressed() {}

  @Override
  public void onEnable() {
    this.setPrimaryCount();
    this.combatModule.onEnable(true);
  }

  @Override
  public void onDisable() {
    this.combatModule.onEnable(false);
  }

  @Override
  public void onTick() {
    this.setPrimaryCount();
    Object value =
        this.combatModule instanceof CombatNotificationModule
            ? new CombatClientTickEvent()
            : new CombatTickEvent();
    this.dispatchOne(value);
    if (this.isEnabled() && !this.combatModule.isEnabled()) {
      this.updateEnabled(false);
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (this.combatModule instanceof CombatNotificationModule) {
      CombatPacketEvent combatPacketEvent = new CombatPacketEvent(packet);
      this.dispatchOne(combatPacketEvent);
    }
  }

  @Override
  public boolean isConfiguredEnabled() {
    return !(this.combatModule instanceof CombatNotificationModule combatNotificationModule
            && !combatNotificationModule.persistEnabled())
        && super.isConfiguredEnabled();
  }

  public static TpaHereBotModule isEnabledForCombatModule() {
    for (CombatAssistModule combatAssistModule : COMBAT_ASSIST_MODULES) {
      if (combatAssistModule.isEnabled()) {
        if (combatAssistModule.combatModule instanceof TpaHereBotModule tpaHereBotModule) {
          return tpaHereBotModule;
        }
      }
    }
    return null;
  }

  private void dispatchOne(Object value) {
    if (this.isEnabled()) {
      for (CombatAssistModule.Handler handler : this.handlers) {
        if (handler.type().isInstance(value)) {
          try {
            Method method2 = handler.method();
            OfflineReflection.invoke(method2, this.combatModule, new Object[] {value});
          } catch (ReflectiveOperationException failure) {
            MinecraftClient.getInstance().execute(() -> this.updateEnabled(false));
            WaterRuntime.logger.error(g, this.getName(), failure);
            break;
          }
        }
      }
    }
  }

  public static void applyCombatAssistModule(Object value) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null && instance.world != null) {
      for (CombatAssistModule combatAssistModule : COMBAT_ASSIST_MODULES) {
        combatAssistModule.dispatchOne(value);
      }
    }
  }

  public static List<FeatureModule> of() {
    return List.of(
        new CombatAssistModule(new CombatElytraSwap()),
        new CombatAssistModule(new CombatMaceSwap()),
        new CombatAssistModule(new CombatHitBox()),
        new CombatAssistModule(new CombatStaticHitBoxes()),
        new CombatAssistModule(new CombatAutoTotem()),
        new CombatAssistModule(new CombatHoverTotem()),
        new CombatAssistModule(new CombatAutoInventoryTotem()),
        new CombatAssistModule(new CombatAnchorMacro()),
        new CombatAssistModule(new CombatAutoCrystal()),
        new CombatAssistModule(new CombatDoubleAnchor()));
  }

  private record Handler(Class<?> type, Method method) {
    public Class<?> type() {
      return this.type;
    }

    public Method method() {
      return this.method;
    }
  }
}
