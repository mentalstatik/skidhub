package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(DrawContext.class)
public interface DrawContextMixin {
  @Accessor("state")
  GuiRenderState waterclient_getGuiRenderState();
}
