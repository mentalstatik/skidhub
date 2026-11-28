package com.nexonclient.modules.render;

import com.nexonclient.modules.BlockListSetting;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

public class BlockEspModule extends Module {
   public final BlockListSetting targets = this.addSetting(new BlockListSetting("Blocks", "Blocks to highlight."));
   public final ModeSetting shapeMode = this.addSetting(new ModeSetting("Shape", new String[]{"Box", "Outline", "Fill"}, "Box"));
   public final ModeSetting colorMode = this.addSetting(new ModeSetting("Colors", new String[]{"One color", "Per block"}, "One color"));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -16711736));
   public final BooleanSetting tracer;
   public final SliderSetting highlightAlpha;
   public final SliderSetting rangeExtraChunks;

   public BlockEspModule() {
      super("Block ESP", "RENDER", "Highlights configured blocks through walls.");
      this.color.visibleWhen(() -> this.colorMode.is("One color"));
      this.tracer = this.addSetting(new BooleanSetting("Tracers", false));
      this.highlightAlpha = this.addSetting(new SliderSetting("Alpha", 0.0F, 255.0F, 255.0F, 5.0F));
      this.rangeExtraChunks = this.addSetting(new SliderSetting("Extra Chunks", 0.0F, 4.0F, 1.0F, 1.0F));
      this.seedDefaults();
   }

   public int colorOf(Block block) {
      return (this.colorMode.is("One color") ? this.color.get() : this.targets.colorFor(block)) | 0xFF000000;
   }

   private void seedDefaults() {
      this.targets.add(Blocks.DIAMOND_ORE, true, -16711736);
      this.targets.add(Blocks.DEEPSLATE_DIAMOND_ORE, true, -16711736);
      this.targets.add(Blocks.EMERALD_ORE, true, -16711936);
      this.targets.add(Blocks.DEEPSLATE_EMERALD_ORE, true, -16711936);
      this.targets.add(Blocks.GOLD_ORE, true, -22016);
      this.targets.add(Blocks.DEEPSLATE_GOLD_ORE, true, -22016);
      this.targets.add(Blocks.ANCIENT_DEBRIS, true, -6697729);
   }
}
