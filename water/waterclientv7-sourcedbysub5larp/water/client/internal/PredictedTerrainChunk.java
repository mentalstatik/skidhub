package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ProtoChunk;

@Environment(EnvType.CLIENT)
public final class PredictedTerrainChunk {
  public final int count;
  public final int primaryCount;
  private final byte[][] bytesArray = new byte[24][];
  private final byte[] bytes = new byte[24];
  private final short[] entries = new short[256];

  private PredictedTerrainChunk(int count2, int primaryCount2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
  }

  static PredictedTerrainChunk getPos(ProtoChunk protoChunk) {
    int x = protoChunk.getPos().x;
    int z = protoChunk.getPos().z;
    PredictedTerrainChunk predictedTerrainChunk = new PredictedTerrainChunk(x, z);
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < 24; index++) {
      ChunkSection section = protoChunk.getSection(index);
      if (section.isEmpty()) {
        predictedTerrainChunk.bytes[index] = 0;
      } else {
        byte air = OreBlobKinds.isAir(section.getBlockState(0, 0, 0));
        byte[] bytes2 = null;
        for (int index2 = 0; index2 < 4096; index2++) {
          BlockState blockState = section.getBlockState(index2 & 15, index2 >> 8, index2 >> 4 & 15);
          byte air2 = OreBlobKinds.isAir(blockState);
          if (bytes2 == null) {
            if (air2 == air) {
              continue;
            }
            bytes2 = new byte[2048];
            for (int index3 = 0; index3 < index2; index3++) {
              applyPredictedTerrainChunk(bytes2, index3, air);
            }
          }
          applyPredictedTerrainChunk(bytes2, index2, air2);
        }
        predictedTerrainChunk.bytes[index] = air;
        predictedTerrainChunk.bytesArray[index] = bytes2;
      }
    }
    for (int index4 = 0; index4 < 16; index4++) {
      for (int index5 = 0; index5 < 16; index5++) {
        predictedTerrainChunk.entries[index5 + 16 * index4] =
            (short) (protoChunk.sampleHeightmap(Type.OCEAN_FLOOR_WG, index5, index4) + 1);
      }
    }
    return predictedTerrainChunk;
  }

  private static void applyPredictedTerrainChunk(byte[] bytes2, int intValue, byte byteValue) {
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
    return this.entries[(intValue & 15) + 16 * (intValue2 & 15)];
  }
}
