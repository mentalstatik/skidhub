package com.nexonclient.util;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;

public final class FocusFix {
   private static boolean registered;
   private static boolean wasFocused = true;

   private FocusFix() {
   }

   public static void init() {
      if (!registered) {
         registered = true;
         ClientTickEvents.START_CLIENT_TICK.register(FocusFix::tick);
      }
   }

   private static void tick(MinecraftClient mc) {
      boolean focused = mc.isWindowFocused();
      if (focused != wasFocused) {
         wasFocused = focused;
         if (!focused) {
            KeyBinding.unpressAll();
         } else {
            KeyBinding.updatePressedStates();
         }
      }
   }
}
