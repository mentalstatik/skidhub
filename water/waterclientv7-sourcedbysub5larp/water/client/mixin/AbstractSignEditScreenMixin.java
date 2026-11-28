package water.client.mixin;

import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(AbstractSignEditScreen.class)
public interface AbstractSignEditScreenMixin {
  @Accessor("blockEntity")
  SignBlockEntity water$getSign();
}
