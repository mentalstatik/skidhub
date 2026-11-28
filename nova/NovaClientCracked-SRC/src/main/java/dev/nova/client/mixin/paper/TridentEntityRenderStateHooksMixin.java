package dev.nova.client.mixin.paper;

import dev.nova.client.render.accessor.TridentItemRenderStateAccess;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.client.render.entity.state.TridentEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(TridentEntityRenderState.class)
public abstract class TridentEntityRenderStateHooksMixin implements TridentItemRenderStateAccess {
    @Unique private final ItemStackEntityRenderState nova$customItemRenderState = new ItemStackEntityRenderState();
    @Unique private boolean nova$customItemRendering;

    @Override public ItemStackEntityRenderState nova$getItemRenderState() {
        return nova$customItemRenderState;
    }

    @Override public boolean nova$isCustomItemRendering() {
        return nova$customItemRendering;
    }

    @Override public void nova$setCustomItemRendering(boolean enabled) {
        nova$customItemRendering = enabled;
    }
}
