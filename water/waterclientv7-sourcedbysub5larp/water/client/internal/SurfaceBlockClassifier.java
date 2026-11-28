package water.client.internal;

import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.world.chunk.PalettedContainer;

@Environment(EnvType.CLIENT)
public final class SurfaceBlockClassifier {
  public final int chunkX;
  public final int chunkZ;
  private final byte[][] bytesArray = new byte[24][];
  private final byte[] bytes = new byte[24];
  private final short[] entries = new short[256];
  private final boolean[] enabledArray = new boolean[256];
  private final short[] primaryEntries = new short[256];

  private SurfaceBlockClassifier(int chunkX2, int chunkZ2) {
    this.chunkX = chunkX2;
    this.chunkZ = chunkZ2;
    Arrays.fill(this.entries, (short) -64);
    Arrays.fill(this.primaryEntries, (short) -64);
  }

  public static SurfaceBlockClassifier isAir(
      int chunkX2, int chunkZ2, PalettedContainer<BlockState>[] palettedContainerArray) {
    SurfaceBlockClassifier surfaceBlockClassifier = new SurfaceBlockClassifier(chunkX2, chunkZ2);
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < 24; index++) {
      PalettedContainer palettedContainer =
          index < palettedContainerArray.length ? palettedContainerArray[index] : null;
      if (palettedContainer == null) {
        surfaceBlockClassifier.bytes[index] = 0;
      } else {
        boolean flag = -64 + (index << 4) <= 207;
        byte air = OreBlobKinds.isAir((BlockState) palettedContainer.get(0, 0, 0));
        byte[] bytes2 = null;
        for (int index2 = 0; index2 < 4096; index2++) {
          int x = index2 & 15;
          int y = index2 >> 8;
          int z = index2 >> 4 & 15;
          BlockState blockState = (BlockState) palettedContainer.get(x, y, z);
          byte air2 = OreBlobKinds.isAir(blockState);
          int intValue = -64 + (index << 4) + y + 1;
          int index3 = x + 16 * z;
          if (air2 != 0
              && blockState.blocksMovement()
              && intValue > surfaceBlockClassifier.primaryEntries[index3]) {
            surfaceBlockClassifier.primaryEntries[index3] = (short) intValue;
          }
          if (canBlock(blockState, air2) && intValue > surfaceBlockClassifier.entries[index3]) {
            surfaceBlockClassifier.entries[index3] = (short) intValue;
            surfaceBlockClassifier.enabledArray[index3] = isOf(blockState);
          }
          if (flag) {
            if (bytes2 == null) {
              if (air2 == air) {
                continue;
              }
              bytes2 = new byte[2048];
              for (int index4 = 0; index4 < index2; index4++) {
                applySurfaceBlockClassifier(bytes2, index4, air);
              }
            }
            applySurfaceBlockClassifier(bytes2, index2, air2);
          }
        }
        surfaceBlockClassifier.bytes[index] = flag ? air : 15;
        surfaceBlockClassifier.bytesArray[index] = bytes2;
      }
    }
    return surfaceBlockClassifier;
  }

  static boolean canBlock(BlockState blockState, byte byteValue) {
    StructureBlockClassifier.ensureInitialized();
    if (byteValue == 0 || byteValue == 1 || byteValue == 2) {
      return false;
    }
    if (byteValue != 12) {
      return true;
    }
    if (!blockState.blocksMovement()) {
      return false;
    }
    String path = Registries.BLOCK.getId(blockState.getBlock()).getPath();
    return path.endsWith("dirt")
        || path.equals("grass_block")
        || path.equals("podzol")
        || path.equals("mycelium")
        || path.endsWith("sand")
        || path.endsWith("sandstone")
        || path.endsWith("terracotta")
        || path.equals("snow_block")
        || path.equals("packed_ice")
        || path.equals("blue_ice")
        || path.equals("mud")
        || path.equals("calcite")
        || path.equals("powder_snow")
        || path.equals("moss_block")
        || path.equals("clay")
        || path.equals("dripstone_block")
        || path.equals("magma_block")
        || path.equals("smooth_basalt");
  }

  static boolean isOf(BlockState blockState) {
    StructureBlockClassifier.ensureInitialized();
    return blockState.isOf(Blocks.PACKED_ICE)
        || blockState.isOf(Blocks.BLUE_ICE)
        || blockState.isOf(Blocks.SNOW_BLOCK);
  }

  private static void applySurfaceBlockClassifier(byte[] bytes2, int intValue, byte byteValue) {
    StructureBlockClassifier.ensureInitialized();
    int index = intValue >> 1;
    bytes2[index] =
        (intValue & 1) == 0
            ? (byte) (bytes2[index] & 240 | byteValue)
            : (byte) (bytes2[index] & 15 | byteValue << 4);
  }

  public byte computeByteValue(int intValue, int intValue2, int intValue3) {
    StructureBlockClassifier.ensureInitialized();
    if (intValue2 >= -64 && intValue2 < 320) {
      byte[] bytes2 = this.bytesArray[(intValue2 - -64 >> 4)];
      if (bytes2 == null) {
        return this.bytes[(intValue2 - -64 >> 4)];
      }
      byte byteValue = bytes2[((intValue2 & 15) << 8 | (intValue3 & 15) << 4 | intValue & 15) >> 1];
      return (byte)
          ((((intValue2 & 15) << 8 | (intValue3 & 15) << 4 | intValue & 15) & 1) == 0
              ? byteValue & 15
              : byteValue >> 4 & 15);
    } else {
      return 0;
    }
  }

  public int computeCount(int intValue, int intValue2) {
    StructureBlockClassifier.ensureInitialized();
    return this.enabledArray[((intValue & 15) + 16 * (intValue2 & 15))]
        ? Integer.MIN_VALUE
        : this.entries[((intValue & 15) + 16 * (intValue2 & 15))];
  }

  public int computeCountWithCountCount(int intValue, int intValue2) {
    return this.primaryEntries[(intValue & 15) + 16 * (intValue2 & 15)];
  }
}
