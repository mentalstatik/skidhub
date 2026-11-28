package water.client.legacy.module;

import java.awt.Color;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import water.client.internal.ColorSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class HitColorModule extends LegacyModule {
  private static HitColorModule INSTANCE;
  private static final Map<LivingEntityRenderState, Integer>
      INTEGERS_BY_LIVING_ENTITY_RENDER_STATE = Collections.synchronizedMap(new WeakHashMap<>());
  private final ColorSetting colorSetting =
      this.getRunnable(
          new ColorSetting(
              "Цвет", "Цвет игрока при получении урона.", new Color(255, 110, 110, 255)));

  public HitColorModule() {
    super("Hit Color", "Меняет цвет игрока при получении урона.", LegacyCategory.VISUALS);
    INSTANCE = this;
  }

  private static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static int getColor() {
    int intValue;
    if (INSTANCE != null) {
      HitColorModule hitColorModule = INSTANCE;
      intValue = hitColorModule.colorSetting.getColor();
    } else {
      intValue = -1;
    }
    return intValue;
  }

  public static boolean isEnabled(LivingEntity livingEntity) {
    return isEnabledForINSTANCE()
        && livingEntity instanceof PlayerEntity
        && livingEntity.hurtTime > 0;
  }

  public static Integer isEnabled(LivingEntityRenderState livingEntityRenderState) {
    return isEnabledForINSTANCE()
        ? INTEGERS_BY_LIVING_ENTITY_RENDER_STATE.get(livingEntityRenderState)
        : null;
  }

  @Override
  protected void onDisable() {
    INTEGERS_BY_LIVING_ENTITY_RENDER_STATE.clear();
  }

  public static void isEnabled(LivingEntityRenderState val$block, LivingEntity livingEntity) {
    if (isEnabledForINSTANCE()) {
      if (isEnabled(livingEntity)) {
        INTEGERS_BY_LIVING_ENTITY_RENDER_STATE.put(val$block, getColor());
      } else {
        INTEGERS_BY_LIVING_ENTITY_RENDER_STATE.remove(val$block);
      }
    }
  }
}
