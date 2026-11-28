package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.StringSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

public class SpawnerProtectModule extends Module {
   public final SliderSetting targetStackCount;
   public final SliderSetting scanRange;
   public final SliderSetting rotationSpeed;
   public final BooleanSetting detectBlockUpdates;
   public final StringSetting whitelist;
   public final SliderSetting breakRange;
   public final BooleanSetting doubleCheck;
   public final SliderSetting doubleCheckWindow;
   public final StringSetting webhookUrl;
   private SpawnerProtectModule.State state = SpawnerProtectModule.State.WAITING_FOR_STRANGER;
   private boolean triggered;

   public SpawnerProtectModule() {
      super("Spawner Protect", "MISC", "Automated spawner protection bot.");
      this.targetStackCount = this.addSetting(new SliderSetting("Target Stack Count", 1.0F, 30.0F, 3.0F, 1.0F));
      this.scanRange = this.addSetting(new SliderSetting("Scan Range", 16.0F, 128.0F, 64.0F, 1.0F));
      this.rotationSpeed = this.addSetting(new SliderSetting("Rotation Speed", 1.0F, 30.0F, 15.0F, 1.0F));
      this.detectBlockUpdates = this.addSetting(new BooleanSetting("Detect Block Updates", true));
      this.whitelist = this.addSetting(new StringSetting("Whitelist", ""));
      this.breakRange = this.addSetting(new SliderSetting("Break Range", 1.0F, 8.0F, 5.5F, 0.5F));
      this.doubleCheck = this.addSetting(new BooleanSetting("Double Check", true));
      this.doubleCheckWindow = this.addSetting(new SliderSetting("Double Check Window", 1.0F, 600.0F, 60.0F, 1.0F, "s"));
      this.webhookUrl = this.addSetting(new StringSetting("Webhook URL", ""));
   }

   public boolean isTriggered() {
      return this.triggered;
   }

   public SpawnerProtectModule.State phase() {
      return this.state;
   }

   public boolean detectBlockUpdatesEnabled() {
      return this.isEnabled() && this.detectBlockUpdates.get();
   }

   @Override
   protected void onEnable() {
      this.resetModule();
   }

   @Override
   protected void onDisable() {
      this.resetModule();
   }

   private void resetModule() {
      this.state = SpawnerProtectModule.State.WAITING_FOR_STRANGER;
      this.triggered = false;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         mc.options.forwardKey.setPressed(false);
         mc.options.sneakKey.setPressed(false);
      }
   }

   public void onBlockDestructionPacket(int entityId, BlockPos pos) {
      if (this.isEnabled()) {
         this.triggered = true;
      }
   }

   public void onServerBlockUpdate(BlockPos pos, Object blockState, boolean chunkSection) {
      if (this.isEnabled() && this.detectBlockUpdates.get()) {
         this.triggered = true;
      }
   }

   @Override
   public void onTick() {
      if (this.state == SpawnerProtectModule.State.WAITING_FOR_STRANGER && this.triggered) {
         this.state = SpawnerProtectModule.State.WORKING;
      }
   }

   public static enum State {
      WAITING_FOR_STRANGER,
      WORKING,
      GOING_TO_CHEST,
      OPENING_CHEST,
      DEPOSITING_ITEMS,
      FINAL_EXIT,
      BUYING_ECHEST,
      PLACING_ECHEST;
   }
}
