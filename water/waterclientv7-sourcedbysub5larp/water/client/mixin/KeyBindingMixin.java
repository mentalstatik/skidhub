package water.client.mixin;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(KeyBinding.class)
public interface KeyBindingMixin {
  @Accessor("timesPressed")
  int water$getPressCount();

  @Accessor("timesPressed")
  void water$setPressCount(int intValue);

  @Accessor("boundKey")
  Key key();
}
