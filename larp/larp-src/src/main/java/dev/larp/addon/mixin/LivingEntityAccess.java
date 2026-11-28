package dev.larp.addon.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({LivingEntity.class})
public interface LivingEntityAccess {
   @Invoker("getHandSwingDuration")
   int larp$getHandSwingDuration();

   @Accessor("itemUseTimeLeft")
   void larp$setItemUseTimeLeft(int var1);
}
