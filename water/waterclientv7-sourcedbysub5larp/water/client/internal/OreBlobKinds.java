package water.client.internal;

import java.util.IdentityHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;

@Environment(EnvType.CLIENT)
public final class OreBlobKinds {
  private static volatile Map<Block, Byte> byteValuesByBlock;
  private static final String elementCodec = "not a blob kind: ";

  private OreBlobKinds() {}

  public static boolean matchesByteValue(byte byteValue) {
    StructureBlockClassifier.ensureInitialized();
    return byteValue >= 3 && byteValue <= 7;
  }

  public static boolean matchesByteValueWithByteValue(byte byteValue) {
    StructureBlockClassifier.ensureInitialized();
    return byteValue == 0 || byteValue == 1 || byteValue == 2;
  }

  public static int computeCount(byte byteValue) {
    StructureBlockClassifier.ensureInitialized();
    byte byteValue2;
    switch (byteValue) {
      case 4:
        byteValue2 = 1;
        break;
      case 5:
        byteValue2 = 2;
        break;
      case 6:
        byteValue2 = 4;
        break;
      case 7:
      default:
        byteValue2 = 0;
        break;
      case 8:
        byteValue2 = 8;
    }
    return byteValue2;
  }

  public static Block computeBlock(byte byteValue) {
    Block block;
    switch (byteValue) {
      case 4:
        block = Blocks.GRANITE;
        break;
      case 5:
        block = Blocks.DIORITE;
        break;
      case 6:
        block = Blocks.ANDESITE;
        break;
      case 7:
      default:
        throw new IllegalArgumentException(elementCodec + byteValue);
      case 8:
        block = Blocks.GRAVEL;
    }
    return block;
  }

  public static byte isAir(BlockState blockState) {
    StructureBlockClassifier.ensureInitialized();
    if (blockState.isAir()) {
      return 0;
    }
    Byte value2 = (Byte) getMap().get(blockState.getBlock());
    return value2 != null ? value2 : 12;
  }

  private static Map getMap() {
    StructureBlockClassifier.ensureInitialized();
    Map<Block, Byte> byteValuesByBlock2 = byteValuesByBlock;
    if (byteValuesByBlock2 != null) {
      return byteValuesByBlock2;
    }
    byteValuesByBlock2 = new IdentityHashMap();
    byteValuesByBlock2.put(Blocks.STONE, (byte) 3);
    byteValuesByBlock2.put(Blocks.DEEPSLATE, (byte) 3);
    byteValuesByBlock2.put(Blocks.GRANITE, (byte) 4);
    byteValuesByBlock2.put(Blocks.DIORITE, (byte) 5);
    byteValuesByBlock2.put(Blocks.ANDESITE, (byte) 6);
    byteValuesByBlock2.put(Blocks.TUFF, (byte) 7);
    byteValuesByBlock2.put(Blocks.GRAVEL, (byte) 8);
    byteValuesByBlock2.put(Blocks.DIRT, (byte) 9);
    byteValuesByBlock2.put(Blocks.CLAY, (byte) 10);
    byteValuesByBlock2.put(Blocks.WATER, (byte) 1);
    byteValuesByBlock2.put(Blocks.LAVA, (byte) 2);
    for (Block block :
        new Block[] {
          Blocks.COAL_ORE,
          Blocks.DEEPSLATE_COAL_ORE,
          Blocks.IRON_ORE,
          Blocks.DEEPSLATE_IRON_ORE,
          Blocks.COPPER_ORE,
          Blocks.DEEPSLATE_COPPER_ORE,
          Blocks.GOLD_ORE,
          Blocks.DEEPSLATE_GOLD_ORE,
          Blocks.REDSTONE_ORE,
          Blocks.DEEPSLATE_REDSTONE_ORE,
          Blocks.LAPIS_ORE,
          Blocks.DEEPSLATE_LAPIS_ORE,
          Blocks.DIAMOND_ORE,
          Blocks.DEEPSLATE_DIAMOND_ORE,
          Blocks.EMERALD_ORE,
          Blocks.DEEPSLATE_EMERALD_ORE,
          Blocks.RAW_IRON_BLOCK,
          Blocks.RAW_COPPER_BLOCK,
          Blocks.INFESTED_STONE,
          Blocks.INFESTED_DEEPSLATE
        }) {
      byteValuesByBlock2.put(block, (byte) 11);
    }
    byteValuesByBlock = byteValuesByBlock2;
    return byteValuesByBlock2;
  }
}
