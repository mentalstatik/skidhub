package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({ClientChunkManager.class})
public abstract class ClientChunkManagerMixin {
   @ModifyVariable(
      method = {"setChunkMapCenter(II)V"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private int nexon$keepCenterX(int x) {
      MinecraftClient client = MinecraftClient.getInstance();
      return FreecamModule.isActive() && client.player != null ? MathHelper.floor(client.player.getX()) >> 4 : x;
   }

   @ModifyVariable(
      method = {"setChunkMapCenter(II)V"},
      at = {@At("HEAD")},
      ordinal = 1,
      argsOnly = true
   )
   private int nexon$keepCenterZ(int z) {
      MinecraftClient client = MinecraftClient.getInstance();
      return FreecamModule.isActive() && client.player != null ? MathHelper.floor(client.player.getZ()) >> 4 : z;
   }
}
