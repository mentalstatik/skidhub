package water.client.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public interface HandledScreenCombatAccessMixin {
  @Accessor("focusedSlot")
  Slot getFocusedSlot();
}
