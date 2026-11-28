package Yuki.lumiclient.module.impl;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.module.Category;
import Yuki.lumiclient.module.Module;
import Yuki.lumiclient.settings.BooleanSetting;
import Yuki.lumiclient.staff.StaffDetector;
import Yuki.lumiclient.staff.StaffEntry;
import Yuki.lumiclient.staff.StaffTracker;
import java.util.List;
import java.util.Set;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class StaffListModule extends Module {
   public final BooleanSetting showOnHud = (BooleanSetting)this.addSetting(new BooleanSetting("Show on HUD", "Display the fixed StaffList panel", true));
   public final StaffTracker tracker = new StaffTracker(this);

   public StaffListModule() {
      super("StaffList", "Lists online staff using the normal preset", Category.MISC);
   }

   protected void onEnable() {
      this.tracker.reset();
   }

   protected void onDisable() {
      this.tracker.clear();
   }

   public void onTick() {
      this.tracker.tick();
   }

   public List<StaffEntry> staff() {
      return this.tracker.current();
   }

   public boolean isHudVisible() {
      return this.isEnabled() && (Boolean)this.showOnHud.get();
   }

   public StaffDetector.DetectConfig detectConfig() {
      return new StaffDetector.DetectConfig("Marker + Rank", Set.of(), StaffDetector.DEFAULT_RANK_KEYWORDS, "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟", true, true);
   }

   public boolean showRank() {
      return true;
   }

   public boolean showPing() {
      return false;
   }

   public int maxRows() {
      return 6;
   }

   public void onStaffAppear(StaffEntry entry) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player != null) {
         String rank = entry.rankLabel().isEmpty() ? "Staff" : entry.rankLabel();
         String tail = entry.vanished() ? " (vanished)" : "";
         if (LumiClient.notifications() != null) {
            LumiClient.notifications().pushInfo(rank + " " + entry.name() + " online" + tail);
         }

         client.getSoundManager().play(PositionedSoundInstance.master((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_BELL.comp_349(), 1.5F, 0.6F));
      }

   }
}
