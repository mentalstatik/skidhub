package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.font.FontStorage;
import net.minecraft.client.font.GlyphMetrics;
import org.spongepowered.asm.mixin.injection.At;
import water.client.internal.ChatHeadsConfig;

@org.spongepowered.asm.mixin.Mixin(FontStorage.class)
public abstract class FontStorageMixin {
  @ModifyExpressionValue(
      method = "<clinit>",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/GlyphMetrics;empty(F)Lnet/minecraft/client/font/GlyphMetrics;"),
      require = 0)
  private static GlyphMetrics chatheads_addPaddingInsideChat(GlyphMetrics glyphMetrics) {
    return new ChatHeadsConfig(glyphMetrics);
  }
}
