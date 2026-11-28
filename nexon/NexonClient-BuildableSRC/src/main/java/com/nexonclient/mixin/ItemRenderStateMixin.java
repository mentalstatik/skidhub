package com.nexonclient.mixin;

import com.nexonclient.render.ItemPhysicsState;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ItemEntityRenderState.class})
public class ItemRenderStateMixin implements ItemPhysicsState {
   @Unique
   private boolean nexon$grounded;
   @Unique
   private boolean nexon$wet;

   @Override
   public boolean nexon$grounded() {
      return this.nexon$grounded;
   }

   @Override
   public boolean nexon$wet() {
      return this.nexon$wet;
   }

   @Override
   public void nexon$set(boolean grounded, boolean wet) {
      this.nexon$grounded = grounded;
      this.nexon$wet = wet;
   }
}
