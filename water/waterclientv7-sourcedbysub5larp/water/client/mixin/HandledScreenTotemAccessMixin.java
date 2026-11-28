package water.client.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public interface HandledScreenTotemAccessMixin {
  @Accessor("focusedSlot")
  @Nullable
  Slot water$getFocusedSlot();
}
