package dev.sober.modules;

import dev.sober.event.Stage;
import dev.sober.event.impl.PacketReceiveNettyEvent;
import dev.sober.event.impl.TickEvent;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.modules.speed.SpeedMode;
import dev.sober.modules.speed.StrafeSpeedMode;
import dev.sober.modules.speed.VanillaSpeedMode;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.ModeSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;

public final class Speed extends BusModule {
   public static volatile Speed active;
   public static volatile float timerMultiplier = 1.0F;
   private final ModeSetting mode = this.addSetting("mode", new ModeSetting("Mode", "Vanilla", "Strafe", "Vanilla"));
   private final NumberSetting vanillaSpeed = this.addSetting("vanilla-speed", new NumberSetting("Vanilla Speed", 5.6F, 0.0F, 20.0F).step(0.1F));
   private final NumberSetting strafeSpeed = this.addSetting("strafe-speed", new NumberSetting("Strafe Speed", 1.6F, 0.0F, 3.0F).step(0.1F));
   private final BooleanSetting speedLimit = this.addSetting("speed-limit", new BooleanSetting("Speed Limit", false));
   private final NumberSetting timer = this.addSetting("timer", new NumberSetting("Timer", 1.0F, 0.01F, 10.0F).step(0.01F));
   private final BooleanSetting inLiquids = this.addSetting("in-liquids", new BooleanSetting("In Liquids", false));
   private final BooleanSetting whenSneaking = this.addSetting("when-sneaking", new BooleanSetting("When Sneaking", false));
   private final BooleanSetting onlyOnGround = this.addSetting("only-on-ground", new BooleanSetting("Only On Ground", false));
   private SpeedMode currentMode;
   private volatile boolean rubberband;

   public Speed() {
      super("speed", "Speed", "Modifies your movement speed when moving on the ground.", ModuleCategory.MOVEMENT);
      this.vanillaSpeed.visibleWhen(() -> this.mode.is("Vanilla"));
      this.strafeSpeed.visibleWhen(() -> this.mode.is("Strafe"));
      this.speedLimit.visibleWhen(() -> this.mode.is("Strafe"));
      this.onlyOnGround.visibleWhen(() -> this.mode.is("Vanilla"));
      this.mode.onChange(() -> this.currentMode = this.createMode());
      this.currentMode = this.createMode();
   }

   @Override
   public void onEnable() {
      this.currentMode = this.createMode();
      this.rubberband = false;
      active = this;
      this.currentMode.onActivate();
      this.on(TickEvent.TYPE, Stage.PRE, this::onPreTick);
      this.on(PacketReceiveNettyEvent.TYPE, this::onPacketReceive);
   }

   @Override
   public void onDisable() {
      active = null;
      timerMultiplier = 1.0F;
      this.currentMode.onDeactivate();
   }

   private SpeedMode createMode() {
      return this.mode.is("Strafe") ? new StrafeSpeedMode(this) : new VanillaSpeedMode(this);
   }

   private void onPreTick(TickEvent event) {
      if (this.rubberband) {
         this.rubberband = false;
         this.currentMode.onRubberband();
      }

      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player == null) {
         timerMultiplier = 1.0F;
      } else if (!this.stopSpeed(player)) {
         this.currentMode.onTick(player);
      }
   }

   private void onPacketReceive(PacketReceiveNettyEvent event) {
      if (event.packet instanceof PlayerPositionLookS2CPacket) {
         this.rubberband = true;
      } else if (event.packet instanceof BundleS2CPacket bundle) {
         for (Packet<?> packet : bundle.getPackets()) {
            if (packet instanceof PlayerPositionLookS2CPacket) {
               this.rubberband = true;
               break;
            }
         }
      }
   }

   public Vec3d onSelfMove(ClientPlayerEntity player, Vec3d movement) {
      if (player == MinecraftClient.getInstance().player && !this.stopSpeed(player)) {
         float timerValue = this.timer.get();
         timerMultiplier = timerValue != 1.0F && isMoving(player) ? timerValue : 1.0F;
         Vec3d result = this.currentMode.onMove(player, movement);
         if (result != movement && movement == player.getVelocity()) {
            player.setVelocity(result);
         }

         return result;
      } else {
         return movement;
      }
   }

   private boolean stopSpeed(ClientPlayerEntity player) {
      if (player.isGliding() || player.isClimbing() || player.getVehicle() != null) {
         return true;
      } else if (!this.whenSneaking.get() && player.isSneaking()) {
         return true;
      } else {
         return this.onlyOnGround.get() && !player.isOnGround() && this.mode.is("Vanilla")
            ? true
            : !this.inLiquids.get() && (player.isTouchingWater() || player.isInLava());
      }
   }

   public static boolean isMoving(ClientPlayerEntity player) {
      return player.forwardSpeed != 0.0F || player.sidewaysSpeed != 0.0F;
   }

   public double vanillaSpeed() {
      return this.vanillaSpeed.get();
   }

   public double strafeSpeed() {
      return this.strafeSpeed.get();
   }

   public boolean speedLimit() {
      return this.speedLimit.get();
   }
}
