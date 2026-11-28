package dev.sober.mixin;

import dev.sober.gui.Theme;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.StyleSpriteSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextRenderer.class)
public abstract class TextRendererMixin {
   @ModifyVariable(method = "getGlyphs", at = @At("HEAD"), argsOnly = true)
   private StyleSpriteSource sober$gameFont(StyleSpriteSource source) {
      return Theme.gameFont(source);
   }
}
