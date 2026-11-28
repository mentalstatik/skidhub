package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.font.DrawnSpriteGlyph;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(DrawnSpriteGlyph.class)
public interface DrawnSpriteGlyphMixin {
  @Shadow
  int shadowColor();

  @ModifyExpressionValue(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/font/DrawnSpriteGlyph;shadowColor()I"),
      require = 0)
  default int chatheads_disableShadow(int intValue) {
    if (ChatHeads.tertiaryEnabled) {
      ChatHeads.chatHeadsOptions.drawShadow();
    }
    return intValue;
  }

  @ModifyArg(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/DrawnSpriteGlyph;draw(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;IFFFI)V",
              ordinal = 1),
      index = 4,
      require = 0)
  default float chatheads_moveDownWhenShadowDisabled(float floatValue) {
    if (ChatHeads.tertiaryEnabled) {
      ChatHeads.chatHeadsOptions.drawShadow();
    }
    return floatValue;
  }
}
