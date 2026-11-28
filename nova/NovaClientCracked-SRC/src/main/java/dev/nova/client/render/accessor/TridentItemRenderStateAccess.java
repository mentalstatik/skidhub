package dev.nova.client.render.accessor;

import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;

/** Ordinary duck interface: kept outside packages reserved by Mixin. */
public interface TridentItemRenderStateAccess {
    ItemStackEntityRenderState nova$getItemRenderState();
    boolean nova$isCustomItemRendering();
    void nova$setCustomItemRendering(boolean enabled);
}
