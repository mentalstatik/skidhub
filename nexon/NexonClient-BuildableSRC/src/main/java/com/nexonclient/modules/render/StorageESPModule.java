package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;

public class StorageESPModule extends Module {
   public final ModeSetting mode;
   public final SliderSetting range;
   public final SliderSetting fillOpacity;
   public final BooleanSetting tracers;
   public final BooleanSetting hideOpened;
   private final BooleanSetting[] enabled = new BooleanSetting[StorageESPModule.StorageType.values().length];
   private final ColorSetting[] colors = new ColorSetting[StorageESPModule.StorageType.values().length];

   public StorageESPModule() {
      super("Storage ESP", "RENDER", "Fills chests, shulkers and other storage through walls, latch and all.");
      this.mode = this.addSetting(new ModeSetting("Mode", new String[]{"Outline + Fill", "Outline", "Fill"}, "Outline + Fill"));
      this.range = this.addSetting(new SliderSetting("Range", 16.0F, 256.0F, 128.0F, 4.0F, " blocks"));
      this.fillOpacity = this.addSetting(new SliderSetting("Fill strength", 10.0F, 100.0F, 55.0F, 5.0F, "%"));
      this.tracers = this.addSetting(new BooleanSetting("Tracers", false));
      this.mode.visibleWhen(() -> false);
      this.hideOpened = this.addSetting(new BooleanSetting("Hide opened", false));

      for (StorageESPModule.StorageType t : StorageESPModule.StorageType.values()) {
         BooleanSetting on = this.addSetting(new BooleanSetting(t.label, t.defaultOn));
         ColorSetting c = this.addSetting(new ColorSetting(t.label + " color", t.defaultColor));
         c.visibleWhen(on::get);
         this.enabled[t.ordinal()] = on;
         this.colors[t.ordinal()] = c;
      }
   }

   public static StorageESPModule.StorageType classify(Block block) {
      if (block == Blocks.TRAPPED_CHEST) {
         return StorageESPModule.StorageType.TRAPPED;
      } else if (block == Blocks.CHEST) {
         return StorageESPModule.StorageType.CHEST;
      } else if (block == Blocks.ENDER_CHEST) {
         return StorageESPModule.StorageType.ENDER;
      } else if (block instanceof ShulkerBoxBlock) {
         return StorageESPModule.StorageType.SHULKER;
      } else if (block == Blocks.BARREL) {
         return StorageESPModule.StorageType.BARREL;
      } else if (block == Blocks.SPAWNER) {
         return StorageESPModule.StorageType.SPAWNER;
      } else if (block == Blocks.HOPPER || block == Blocks.DROPPER || block == Blocks.DISPENSER) {
         return StorageESPModule.StorageType.HOPPER;
      } else {
         return block != Blocks.FURNACE && block != Blocks.BLAST_FURNACE && block != Blocks.SMOKER ? null : StorageESPModule.StorageType.FURNACE;
      }
   }

   public boolean isTypeEnabled(StorageESPModule.StorageType type) {
      return this.enabled[type.ordinal()].get();
   }

   public int colorOf(StorageESPModule.StorageType type) {
      return this.colors[type.ordinal()].get() | 0xFF000000;
   }

   public static enum StorageType {
      CHEST("Chest", -19641, true),
      TRAPPED("Trapped chest", -41892, true),
      ENDER("Ender chest", -5214977, true),
      SHULKER("Shulker box", -36904, true),
      BARREL("Barrel", -3631782, true),
      SPAWNER("Spawner", -10300533, true),
      HOPPER("Hopper/dropper/dispenser", -6643546, false),
      FURNACE("Furnace", -5196614, false);

      public final String label;
      public final int defaultColor;
      public final boolean defaultOn;

      private StorageType(String label, int defaultColor, boolean defaultOn) {
         this.label = label;
         this.defaultColor = defaultColor;
         this.defaultOn = defaultOn;
      }
   }
}
