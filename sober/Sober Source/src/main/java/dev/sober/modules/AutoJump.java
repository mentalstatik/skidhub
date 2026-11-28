package dev.sober.modules;

import dev.sober.event.Stage;
import dev.sober.event.impl.TickEvent;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class AutoJump extends BusModule {
   private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Jump", "Jump", "LowHop"));
   private final ModeSetting jumpIf = this.addSetting("jump-if", new ModeSetting("Jump If", "Always", "Sprinting", "Walking", "Always"));
   private final NumberSetting velocityHeight = this.addSetting("velocity-height", new NumberSetting("Velocity Height", 0.25F, 0.0F, 2.0F).step(0.05F));

   public AutoJump() {
      super("auto-jump", "Auto Jump", "Automatically jumps.", ModuleCategory.MOVEMENT);
   }

   @Override
   public void onEnable() {
      this.on(TickEvent.TYPE, Stage.PRE, this::onPreTick);
   }

   private void onPreTick(TickEvent event) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null && player.isOnGround() && !player.isSneaking() && this.shouldJump(player)) {
         if (this.mode.is("Jump")) {
            player.jump();
         } else {
            Vec3d velocity = player.getVelocity();
            player.setVelocity(velocity.x, this.velocityHeight.get(), velocity.z);
         }
      }
   }

   private boolean shouldJump(ClientPlayerEntity player) {
      boolean moving = player.forwardSpeed != 0.0F || player.sidewaysSpeed != 0.0F;
      String var3 = this.jumpIf.get();

      return switch (var3) {
         case "Sprinting" -> player.isSprinting() && moving;
         case "Walking" -> moving;
         default -> true;
      };
   }
}
