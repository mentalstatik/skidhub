package water.client.mixin;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gui.render.SpecialGuiElementRenderer;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(SpecialGuiElementRenderer.class)
public interface SpecialGuiElementRendererMixin {
  @Accessor("textureView")
  GpuTextureView waterclient_textureView();
}
