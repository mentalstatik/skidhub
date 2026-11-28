package com.nexonclient.modules.render;

import com.nexonclient.render.PlayerEspRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

public final class PlayerESPModule {
   private PlayerESPModule() {
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(PlayerEspRenderer::render);
   }
}
