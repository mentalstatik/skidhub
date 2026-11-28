package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public class EffectIconBuilder {
  public final RegistryEntry<StatusEffect> effect;
  public final float x;
  public final float y;
  public final float amount;
  public final int count;

  public EffectIconBuilder(
      RegistryEntry<StatusEffect> effect2, float x2, float y2, float amount2, int count2) {
    this.effect = effect2;
    this.x = x2;
    this.y = y2;
    this.amount = amount2;
    this.count = count2;
  }

  public EffectIconBuilder(
      RegistryEntry<StatusEffect> effect2, float x2, float y2, float floatValue) {
    this(effect2, x2, y2, floatValue, -1);
  }

  public EffectIconBuilder(
      StatusEffectInstance statusEffectInstance,
      float x2,
      float y2,
      float floatValue,
      int intValue) {
    this(
        statusEffectInstance == null ? null : statusEffectInstance.getEffectType(),
        x2,
        y2,
        floatValue,
        intValue);
  }

  public EffectIconBuilder(
      StatusEffectInstance statusEffectInstance, float x2, float y2, float floatValue) {
    this(
        statusEffectInstance == null ? null : statusEffectInstance.getEffectType(),
        x2,
        y2,
        floatValue,
        -1);
  }

  public void draw(DrawContext drawContext) {
    EffectIconRenderer.getEffectIconRenderer().draw(drawContext, this);
  }
}
