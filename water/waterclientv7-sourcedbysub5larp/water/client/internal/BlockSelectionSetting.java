package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class BlockSelectionSetting extends SettingValue<Set<Block>> {
  private final List<Block> blocks;
  private long value;

  public BlockSelectionSetting(String name, Block... blockArray) {
    super(name, getRemove(blockArray));
    this.blocks =
        Registries.BLOCK.stream()
            .filter(block -> block != Blocks.AIR)
            .sorted(Comparator.comparing(this::getString, String.CASE_INSENSITIVE_ORDER))
            .toList();
  }

  public void setValue(Set<Block> value2) {
    LinkedHashSet value3 = new LinkedHashSet();
    if (value2 != null) {
      for (Block block : value2) {
        if (block != null && block != Blocks.AIR) {
          value3.add(block);
        }
      }
    }
    super.setValue(value3);
    this.value = (this.value + 1L);
  }

  public boolean matchesBlock(Block val$block) {
    return val$block != null && this.getValue().contains(val$block);
  }

  public void remove(Block block) {
    if (block != null && block != Blocks.AIR) {
      var value2 = new LinkedHashSet<>(this.getValue());
      if (!value2.add(block)) {
        value2.remove(block);
      }
      this.setValue(value2);
    }
  }

  public void setValue() {
    if (!this.getValue().isEmpty()) {
      this.setValue(Collections.emptySet());
    }
  }

  public int getCount() {
    return this.getValue().size();
  }

  public long getValueForValue() {
    return this.value;
  }

  public Set<Block> unmodifiableSet() {
    return Collections.unmodifiableSet(this.getValue());
  }

  public List<Block> getBlocks() {
    return this.blocks;
  }

  public List<Block> getId(String text) {
    String text2 = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    if (text2.isEmpty()) {
      return this.blocks;
    }
    ArrayList arrayList = new ArrayList();
    for (Block value2 : this.blocks) {
      String text3 = this.getString(value2).toLowerCase(Locale.ROOT);
      Identifier id = Registries.BLOCK.getId(value2);
      String text4 = id == null ? "" : id.toString().toLowerCase(Locale.ROOT);
      if (text3.contains(text2) || text4.contains(text2)) {
        arrayList.add(value2);
      }
    }
    return arrayList;
  }

  public String getString(Block value2) {
    try {
      return value2.getName().getString();
    } catch (Exception failure) {
      Identifier id = Registries.BLOCK.getId(value2);
      return id == null ? "Block" : id.getPath();
    }
  }

  public String getString() {
    if (this.getValue().isEmpty()) {
      return "None";
    }
    Block block = this.getValue().iterator().next();
    String string = this.getString(block);
    int intValue = this.getValue().size() - 1;
    return intValue > 0 ? string + " +" + intValue : string;
  }

  private static Set getRemove(Block... blockArray) {
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    Collections.addAll(linkedHashSet, blockArray);
    linkedHashSet.remove(null);
    linkedHashSet.remove(Blocks.AIR);
    return linkedHashSet;
  }
}
