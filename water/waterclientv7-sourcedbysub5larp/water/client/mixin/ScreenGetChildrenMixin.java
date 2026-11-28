package water.client.mixin;

import java.util.List;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(Screen.class)
public interface ScreenGetChildrenMixin {
  @Accessor("children")
  List<Element> getChildren();

  @Accessor("selectables")
  List<Selectable> getNarratables();

  @Accessor("drawables")
  List<Drawable> getRenderables();
}
