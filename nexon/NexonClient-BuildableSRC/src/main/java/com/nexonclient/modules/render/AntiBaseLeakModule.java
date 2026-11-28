package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.render.FakeSwaps;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

public class AntiBaseLeakModule extends Module {
   private static final Map<Block, Block> SWAPS = new IdentityHashMap<>();
   private static AntiBaseLeakModule instance;
   public final BooleanSetting gravel = this.addSetting(new BooleanSetting("Gravel", "Gravel shows as stone too.", true));
   public final BooleanSetting bedrock = this.addSetting(new BooleanSetting("Bedrock", "Bedrock shows as deepslate too.", true));
   private boolean lastGravel;
   private boolean lastBedrock;

   public AntiBaseLeakModule() {
      super("Anti Base Leak", "RENDER", "Ores, gravel and bedrock render as the rock around them, so clips don't give your base away.");
      instance = this;
   }

   public static Block hide(Block from) {
      AntiBaseLeakModule m = instance;
      if (m != null && m.isEnabled()) {
         Block to = SWAPS.get(from);
         if (to == null) {
            return null;
         } else if (from == Blocks.GRAVEL && !m.gravel.get()) {
            return null;
         } else {
            return from == Blocks.BEDROCK && !m.bedrock.get() ? null : to;
         }
      } else {
         return null;
      }
   }

   @Override
   protected void onEnable() {
      this.lastGravel = this.gravel.get();
      this.lastBedrock = this.bedrock.get();
      FakeSwaps.reloadChunks();
   }

   @Override
   protected void onDisable() {
      FakeSwaps.reloadChunks();
   }

   @Override
   public void onTick() {
      if (this.gravel.get() != this.lastGravel || this.bedrock.get() != this.lastBedrock) {
         this.lastGravel = this.gravel.get();
         this.lastBedrock = this.bedrock.get();
         FakeSwaps.reloadChunks();
      }
   }

   static {
      for (Block b : new Block[]{
         Blocks.COAL_ORE,
         Blocks.IRON_ORE,
         Blocks.COPPER_ORE,
         Blocks.GOLD_ORE,
         Blocks.REDSTONE_ORE,
         Blocks.LAPIS_ORE,
         Blocks.DIAMOND_ORE,
         Blocks.EMERALD_ORE,
         Blocks.GRAVEL
      }) {
         SWAPS.put(b, Blocks.STONE);
      }

      for (Block b : new Block[]{
         Blocks.DEEPSLATE_COAL_ORE,
         Blocks.DEEPSLATE_IRON_ORE,
         Blocks.DEEPSLATE_COPPER_ORE,
         Blocks.DEEPSLATE_GOLD_ORE,
         Blocks.DEEPSLATE_REDSTONE_ORE,
         Blocks.DEEPSLATE_LAPIS_ORE,
         Blocks.DEEPSLATE_DIAMOND_ORE,
         Blocks.DEEPSLATE_EMERALD_ORE,
         Blocks.BEDROCK
      }) {
         SWAPS.put(b, Blocks.DEEPSLATE);
      }
   }
}
