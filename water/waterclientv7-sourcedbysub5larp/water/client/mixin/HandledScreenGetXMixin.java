package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public interface HandledScreenGetXMixin {
  @Accessor("x")
  int water$getX();

  @Accessor("y")
  int water$getY();

  @Accessor("focusedSlot")
  Slot getHoveredSlot();
}
