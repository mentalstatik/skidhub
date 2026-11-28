package com.zenya.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Uses the item's native standing/wall and multi-block placement selection. */
@Mixin(BlockItem.class)
public interface BlockItemPlacementInvoker {
    @Invoker("getPlacementState")
    BlockState frost$getPlacementState(ItemPlacementContext context);
}
