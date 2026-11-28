package dev.sober.mixin;

import dev.sober.gui.SystemFontPack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ResourcePackManager.class)
public abstract class ResourcePackManagerMixin {
   @Inject(method = "createResourcePacks", at = @At("RETURN"), cancellable = true, require = 0)
   private void sober$systemFonts(CallbackInfoReturnable<List<ResourcePack>> cir) {
      try {
         SystemFontPack pack = new SystemFontPack();
         if (pack.isEmpty()) {
            return;
         }

         List<ResourcePack> packs = new ArrayList<>(((List)cir.getReturnValue()).size() + 1);
         packs.add(pack);
         packs.addAll((Collection<? extends ResourcePack>)cir.getReturnValue());
         cir.setReturnValue(packs);
      } catch (RuntimeException var4) {
      }
   }
}
