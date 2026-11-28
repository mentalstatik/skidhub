package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class NameTagsModuleWrapper extends Module {
   private static NameTagsModuleWrapper instance;
   public final BooleanSetting players = this.addSetting(new BooleanSetting("Players", true));
   public final BooleanSetting self = this.addSetting(new BooleanSetting("Self", false));
   public final BooleanSetting items = this.addSetting(new BooleanSetting("Items", true));
   public final BooleanSetting hidePlayerTags = this.addSetting(new BooleanSetting("Hide Player Tags", true));
   public final BooleanSetting hideOwnTag = this.addSetting(new BooleanSetting("Hide Own Tag", true));
   public final BooleanSetting hideOtherTags = this.addSetting(new BooleanSetting("Hide Other Tags", false));
   public final BooleanSetting armor = this.addSetting(new BooleanSetting("Armor", true));
   public final BooleanSetting heldItem = this.addSetting(new BooleanSetting("Held Item", true));
   public final BooleanSetting health = this.addSetting(new BooleanSetting("Health", true));
   public final BooleanSetting distance = this.addSetting(new BooleanSetting("Distance", true));
   public final BooleanSetting itemAmount = this.addSetting(new BooleanSetting("Item Amount", true));
   public final SliderSetting scale = this.addSetting(new SliderSetting("Scale", 0.5F, 2.0F, 1.0F));
   public final SliderSetting opacity = this.addSetting(new SliderSetting("Opacity", 10.0F, 100.0F, 100.0F));
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 8.0F, 256.0F, 64.0F));

   public NameTagsModuleWrapper() {
      super("Name tags", "RENDER", "Custom name tag rendering.");
      instance = this;
   }

   @Override
   protected void onEnable() {
      this.syncSettings();
      NameTagsModule.setEnabled(true);
   }

   @Override
   protected void onDisable() {
      NameTagsModule.setEnabled(false);
   }

   private void syncSettings() {
      NameTagsModule.players = this.players.get();
      NameTagsModule.self = this.self.get();
      NameTagsModule.items = this.items.get();
      NameTagsModule.hidePlayerTags = this.hidePlayerTags.get();
      NameTagsModule.hideOwnTag = this.hideOwnTag.get();
      NameTagsModule.hideOtherTags = this.hideOtherTags.get();
      NameTagsModule.armor = this.armor.get();
      NameTagsModule.heldItem = this.heldItem.get();
      NameTagsModule.health = this.health.get();
      NameTagsModule.distance = this.distance.get();
      NameTagsModule.itemAmount = this.itemAmount.get();
      NameTagsModule.scale = this.scale.getFloat();
      NameTagsModule.opacity = this.opacity.getFloat();
      NameTagsModule.range = this.range.getFloat();
   }

   public static NameTagsModuleWrapper getInstance() {
      return instance;
   }
}
