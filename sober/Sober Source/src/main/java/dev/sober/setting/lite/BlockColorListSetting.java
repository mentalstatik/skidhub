package dev.sober.setting.lite;

import dev.sober.setting.BlockListSetting;
import dev.sober.setting.Setting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class BlockColorListSetting extends LiteSetting {
   private final List<String> defaults;
   private BlockListSetting setting;

   private BlockColorListSetting(String name, List<String> defaults) {
      super(name);
      this.defaults = defaults;
   }

   public static BlockColorListSetting blockList(String name, List<String> defaults) {
      return new BlockColorListSetting(name, List.copyOf(defaults));
   }

   @Override
   protected Setting<?> create() {
      List<Block> blocks = new ArrayList<>();

      for (String id : this.defaults) {
         Identifier key = Identifier.tryParse(id);
         if (key != null && Registries.BLOCK.containsId(key)) {
            blocks.add((Block)Registries.BLOCK.get(key));
         }
      }

      this.setting = new BlockListSetting(this.name(), "", blocks.toArray(new Block[0]));
      this.setting.onChanged(v -> this.notifyChanged());
      return this.setting;
   }

   public Set<Block> enabledBlocks() {
      return this.setting == null ? Set.of() : Set.copyOf(this.setting.get());
   }

   public boolean isEnabled(Block block) {
      return this.setting != null && this.setting.contains(block);
   }

   public boolean hasAnyEnabled() {
      return this.setting != null && !this.setting.get().isEmpty();
   }

   public int colorArgb(Block block) {
      Integer rgb = this.setting == null ? null : this.setting.color(block);
      return 0xFF000000 | (rgb == null ? 16777215 : rgb);
   }

   public static BlockColorListSetting createDefault() {
      return new BlockColorListSetting("Block Colors", List.of());
   }

   public Set<String> enabledIds() {
      if (this.setting == null) {
         return Set.of();
      }

      Set<String> ids = new HashSet<>();

      for (Block block : this.setting.get()) {
         ids.add(Registries.BLOCK.getId(block).toString());
      }

      return Set.copyOf(ids);
   }

   public int tracerColorArgb(Block block) {
      return this.isEnabled(block) ? this.colorArgb(block) : 0;
   }

   public boolean hasAnyTracerEnabled() {
      return this.hasAnyEnabled();
   }
}
