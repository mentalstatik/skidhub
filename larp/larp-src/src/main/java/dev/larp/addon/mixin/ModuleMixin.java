package dev.larp.addon.mixin;

import meteordevelopment.meteorclient.systems.modules.Module;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(
   value = {Module.class},
   remap = false
)
public class ModuleMixin {
   public ModuleMixin() {
   }

   @ModifyArg(
      method = {"<init>(Lmeteordevelopment/meteorclient/systems/modules/Category;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V"},
      at = @At(
         value = "INVOKE",
         target = "Lmeteordevelopment/meteorclient/utils/Utils;nameToTitle(Ljava/lang/String;)Ljava/lang/String;"
      ),
      index = 0
   )
   private String larp$displayName(String var1) {
      if ("larp-chunk-finder-v3".equals(var1)) {
         return "larp-chunkfinder-v3";
      } else {
         return "amethyst-chunk-finder".equals(var1) ? "amethyst-chunkfinder-recode" : var1;
      }
   }
}
