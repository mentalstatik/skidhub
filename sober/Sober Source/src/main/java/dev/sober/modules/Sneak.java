package dev.sober.modules;

import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.setting.lite.ModeSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public final class Sneak extends BusModule {
   public static volatile Sneak active;
   private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Vanilla", "Packet", "Vanilla"));

   public Sneak() {
      super("sneak", "Sneak", "Sneaks for you.", ModuleCategory.MOVEMENT);
   }

   @Override
   public void onEnable() {
      active = this;
   }

   @Override
   public void onDisable() {
      active = null;
   }

   public boolean doPacket() {
      return this.isEnabled() && this.mode.is("Packet") && !isFlying();
   }

   public boolean doVanilla() {
      return this.isEnabled() && this.mode.is("Vanilla") && !isFlying();
   }

   private static boolean isFlying() {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      return player == null || player.getAbilities().flying;
   }
}
