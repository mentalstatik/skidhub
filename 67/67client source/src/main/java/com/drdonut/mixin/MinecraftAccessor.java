package com.drdonut.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MinecraftAccessor {

    @Accessor("field_1752")
    void sixsevenclient$setRightClickDelay(int delay);

    @Accessor("field_1771")
    int sixsevenclient$getAttackCooldown();

    @Accessor("field_1771")
    void sixsevenclient$setAttackCooldown(int cooldown);

    @Invoker("method_1536")
    boolean sixsevenclient$startAttack();

    @Invoker("method_1583")
    void sixsevenclient$startUseItem();
}
