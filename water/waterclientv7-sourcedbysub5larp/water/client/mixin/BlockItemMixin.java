package water.client.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(BlockItem.class)
public interface BlockItemMixin {
  @Invoker("getPlacementState")
  BlockState water$getPlacementState(ItemPlacementContext itemPlacementContext);
}
