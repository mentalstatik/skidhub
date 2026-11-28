package dev.sober.input;

import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;

public final class SoberKeyPolling {
   private SoberKeyPolling() {
   }

   public static boolean isKeyDown(Window window, int key) {
      return InputUtil.isKeyPressed(window, key);
   }
}
