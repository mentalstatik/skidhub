package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.FakeElytraModule;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PlayerEntityRenderer.class})
public class FakeElytraRenderMixin {
   @Inject(
      method = {"updateRenderState"},
      at = {@At("TAIL")},
      require = 0
   )
   private void nexon$fakeElytra(PlayerLikeEntity avatar, PlayerEntityRenderState state, float partialTick, CallbackInfo ci) {
      FakeElytraModule m = FakeElytraModule.active();
      if (m != null && FakeElytraModule.appliesTo(avatar)) {
         state.equippedChestStack = m.chestOverride();
         state.leftWingPitch = m.rotX(partialTick);
         state.leftWingYaw = m.rotY(partialTick);
         state.leftWingRoll = m.rotZ(partialTick);
         if (m.isGliding()) {
            state.isGliding = true;
            state.glidingTicks = m.fallFlyingTicks(partialTick);
            Vec3d view = avatar.getRotationVec(partialTick);
            Vec3d delta = avatar.getVelocity();
            if (delta.horizontalLengthSquared() > 1.0E-5 && view.horizontalLengthSquared() > 1.0E-5) {
               double dot = delta.getHorizontal().normalize().dotProduct(view.getHorizontal().normalize());
               double cross = delta.x * view.z - delta.z * view.x;
               state.applyFlyingRotation = true;
               state.flyingRotation = (float)(Math.signum(cross) * Math.acos(Math.min(1.0, Math.abs(dot))));
            } else {
               state.applyFlyingRotation = false;
               state.flyingRotation = 0.0F;
            }
         }
      }
   }
}
