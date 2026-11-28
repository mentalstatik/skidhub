package com.nexonclient.mixin;

import com.nexonclient.modules.misc.NameProtectModule;
import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({TextVisitFactory.class})
public class NameProtectTextMixin {
   @ModifyVariable(
      method = {"visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private static String nexon$protectNames(String text) {
      return NameProtectModule.filter(text);
   }

   @ModifyVariable(
      method = {"visitForwards(Ljava/lang/String;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private static String nexon$protectNamesForwards(String text) {
      return NameProtectModule.filter(text);
   }
}
