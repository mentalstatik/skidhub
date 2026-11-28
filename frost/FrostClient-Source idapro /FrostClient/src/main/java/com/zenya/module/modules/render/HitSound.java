package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.*;
import net.minecraft.sound.SoundEvents;

public final class HitSound extends Module {
  public static HitSound INSTANCE;
  private final ModeSetting sound =
      new ModeSetting("Sound", "Bell", "Bell", "Pop", "Critical", "Click");
  private final Setting<Float> volume = new Setting<>("Volume", .6f, 0f, 2f),
      pitch = new Setting<>("Pitch", 1f, .5f, 2f);
  private final Setting<Boolean> critical = new Setting<>("Only Critical", false);

  public HitSound() {
    super("Hit Sound", Category.VISUAL);
    INSTANCE = this;
    addSetting(sound);
    addSetting(volume);
    addSetting(pitch);
    addSetting(critical);
    setDescription("Local attack feedback using built-in sound assets.");
  }

  public static void play() {
    var s = INSTANCE;
    if (s == null || !s.isEnabled() || mc.player == null) return;
    if (s.critical.getValue()
        && (mc.player.isOnGround()
            || mc.player.fallDistance <= 0
            || mc.player.isTouchingWater()
            || mc.player.isClimbing()
            || mc.player.hasVehicle()
            || mc.player.isSprinting()
            || mc.player.getAttackCooldownProgress(.5f) < .9f)) return;
    var event =
        s.sound.is("Bell")
            ? SoundEvents.BLOCK_NOTE_BLOCK_BELL.value()
            : s.sound.is("Pop")
                ? SoundEvents.ENTITY_ITEM_PICKUP
                : s.sound.is("Critical")
                    ? SoundEvents.ENTITY_PLAYER_ATTACK_CRIT
                    : SoundEvents.UI_BUTTON_CLICK.value();
    mc.getSoundManager()
        .play(
            net.minecraft.client.sound.PositionedSoundInstance.ui(
                event, s.pitch.getValue(), s.volume.getValue()));
  }
}
