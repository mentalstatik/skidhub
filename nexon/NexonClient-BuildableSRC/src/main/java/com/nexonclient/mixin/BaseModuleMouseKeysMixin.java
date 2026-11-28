package com.nexonclient.mixin;

import com.nexonclient.modules.client.ChatMacroModule;
import com.nexonclient.modules.combat.DoubleAnchorModule;
import com.nexonclient.modules.combat.ElytraSwapModule;
import com.nexonclient.modules.misc.CoordSnapperModule;
import com.nexonclient.util.Keys;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(
   value = {ElytraSwapModule.class, DoubleAnchorModule.class, ChatMacroModule.class, CoordSnapperModule.class},
   remap = false
)
public class BaseModuleMouseKeysMixin {
   @Redirect(
      method = {"onTick", "update"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwGetKey(JI)I"
      )},
      require = 0
   )
   private int nexon$keyOrMouse(long window, int key) {
      return Keys.state(window, key);
   }
}
