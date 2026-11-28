package water.client.mixin;

import net.minecraft.block.BlockSetType;
import net.minecraft.block.TrapdoorBlock;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(TrapdoorBlock.class)
public interface TrapdoorBlockMixin {
  @Invoker("getBlockSetType")
  BlockSetType water$getType();
}
