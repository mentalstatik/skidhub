package com.nexonclient.mixin;

import com.nexonclient.modules.misc.SchematicBuilderModule;
import com.nexonclient.modules.render.FreecamModule;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardInput.class})
public abstract class FreecamInputMixin {
   @Unique
   private static final PlayerInput NONE = new PlayerInput(false, false, false, false, false, false, false);

   @Inject(
      method = {"tick()V"},
      at = {@At("TAIL")}
   )
   private void legion$freezeBody(CallbackInfo ci) {
      if (FreecamModule.isActive() && !SchematicBuilderModule.drivingPlayer()) {
         ClientInputAccessor input = (ClientInputAccessor)(Object)this;
         input.setPlayerInput(NONE);
         input.setMoveVector(Vec2f.ZERO);
      }
   }
}
