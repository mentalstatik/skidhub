package dev.sober.modules;

import dev.sober.event.Stage;
import dev.sober.event.impl.PacketReceiveNettyEvent;
import dev.sober.event.impl.TickEvent;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.module.ModuleRegistry;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.network.packet.s2c.play.PlayerAbilitiesS2CPacket;
import net.minecraft.util.math.Vec3d;

public final class Fly extends BusModule {
   public static volatile Fly active;
   private static final float VANILLA_FLYING_SPEED = 0.05F;
   private final ModeSetting mode = this.addSetting("fly-mode", new ModeSetting("Mode", "Abilities", "Abilities", "Velocity"));
   private final NumberSetting speed = this.addSetting("fly-speed", new NumberSetting("Speed", 0.1F, 0.0F, 10.0F).step(0.05F));
   private final BooleanSetting verticalSpeedMatch = this.addSetting("vertical-speed-match", new BooleanSetting("Vertical Speed Match", false));
   private final BooleanSetting noSneak = this.addSetting("no-sneak", new BooleanSetting("No Sneak", false));

   public Fly() {
      super("fly", "Fly", "Lets you fly.", ModuleCategory.MOVEMENT);
      this.noSneak.visibleWhen(() -> this.mode.is("Velocity"));
      this.mode.onChange(() -> {
         ClientPlayerEntity player = MinecraftClient.getInstance().player;
         if (this.isEnabled() && player != null) {
            abilitiesOff(player);
         }
      });
   }

   @Override
   public void onEnable() {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player == null) {
         this.requestDisable();
      } else {
         active = this;
         if (this.mode.is("Abilities") && !player.isSpectator()) {
            PlayerAbilities abilities = player.getAbilities();
            abilities.flying = true;
            if (!abilities.creativeMode) {
               abilities.allowFlying = true;
            }
         }

         this.on(TickEvent.TYPE, Stage.POST, this::onPostTick);
         this.on(PacketReceiveNettyEvent.TYPE, this::onPacketReceiveNetty);
      }
   }

   @Override
   public void onDisable() {
      active = null;
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null && this.mode.is("Abilities")) {
         abilitiesOff(player);
      }
   }

   private void onPostTick(TickEvent event) {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity player = mc.player;
      if (player != null) {
         if (this.mode.is("Velocity")) {
            if (!player.isSpectator()) {
               player.getAbilities().flying = false;
            }

            Vec3d velocity = Vec3d.ZERO;
            if (!isFreecamActive()) {
               double vertical = (double)this.speed.get() * (this.verticalSpeedMatch.get() ? 10.0F : 5.0F);
               if (mc.options.jumpKey.isPressed()) {
                  velocity = velocity.add(0.0, vertical, 0.0);
               }

               if (mc.options.sneakKey.isPressed()) {
                  velocity = velocity.subtract(0.0, vertical, 0.0);
               }
            }

            player.setVelocity(velocity);
            if (this.noSneak.get()) {
               player.setOnGround(false);
            }
         } else if (!player.isSpectator()) {
            PlayerAbilities abilities = player.getAbilities();
            abilities.setFlySpeed(this.speed.get());
            abilities.flying = true;
            if (!abilities.creativeMode) {
               abilities.allowFlying = true;
            }
         }
      }
   }

   private void onPacketReceiveNetty(PacketReceiveNettyEvent event) {
      if (event.packet instanceof PlayerAbilitiesS2CPacket packet && this.mode.is("Abilities")) {
         event.setCancelled(true);
         MinecraftClient mc = MinecraftClient.getInstance();
         mc.execute(() -> {
            ClientPlayerEntity player = mc.player;
            if (player != null) {
               PlayerAbilities abilities = player.getAbilities();
               abilities.invulnerable = packet.isInvulnerable();
               abilities.creativeMode = packet.isCreativeMode();
               abilities.setWalkSpeed(packet.getWalkSpeed());
            }
         });
      }
   }

   private static boolean isFreecamActive() {
      Freecam freecam = ModuleRegistry.get(Freecam.class);
      return freecam != null && freecam.isActive();
   }

   private static void abilitiesOff(ClientPlayerEntity player) {
      if (!player.isSpectator()) {
         PlayerAbilities abilities = player.getAbilities();
         abilities.flying = false;
         abilities.setFlySpeed(0.05F);
         if (!abilities.creativeMode) {
            abilities.allowFlying = false;
         }
      }
   }

   public float getOffGroundSpeed(ClientPlayerEntity player) {
      return this.isEnabled() && this.mode.is("Velocity") ? this.speed.get() * (player.isSprinting() ? 15.0F : 10.0F) : -1.0F;
   }

   public boolean noSneak() {
      return this.isEnabled() && this.mode.is("Velocity") && this.noSneak.get();
   }

   public boolean suppressFlightVerticalInput() {
      return this.isEnabled() && isFreecamActive();
   }
}
