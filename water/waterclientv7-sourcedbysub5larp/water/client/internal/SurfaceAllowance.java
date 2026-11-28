package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class SurfaceAllowance {
  public static final int COUNT = Integer.getInteger("astral.treeAllowance", 20);
  public static final int primaryCOUNT = Integer.getInteger("astral.tallTreeAllowance", 34);
  static final int secondaryCOUNT = Integer.getInteger("astral.landFloor", 57);
  private final short[] entries = new short[256];
  private final short[] primaryEntries = new short[256];

  private SurfaceAllowance() {}

  public static SurfaceAllowance computeCount(
      PredictedTerrainChunk predictedTerrainChunk,
      SurfaceBlockClassifier surfaceBlockClassifier,
      int intValue,
      int intValue2) {
    SurfaceAllowance surfaceAllowance = new SurfaceAllowance();
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < 256; index++) {
      int intValue3 = index & 15;
      int intValue4 = index >> 4;
      int count = predictedTerrainChunk.computeCount(intValue3, intValue4);
      int intValue5;
      int intValue6;
      if (surfaceBlockClassifier == null) {
        intValue5 = count - 8;
        intValue6 = count + 40;
      } else {
        int countWithCountCount =
            surfaceBlockClassifier.computeCountWithCountCount(intValue3, intValue4);
        intValue5 = Math.min(count, countWithCountCount);
        intValue6 = Math.max(count, countWithCountCount);
        if (count >= secondaryCOUNT) {
          intValue6 = Math.max(intValue6, count + intValue2);
        }
      }
      surfaceAllowance.entries[index] = (short) Math.max(intValue5 - intValue, -32768);
      surfaceAllowance.primaryEntries[index] = (short) Math.min(intValue6 + intValue, 32767);
    }
    return surfaceAllowance;
  }

  public int computeCount(int intValue, int intValue2) {
    return this.entries[(intValue & 15) + 16 * (intValue2 & 15)];
  }

  public int computeCountWithCountCount(int intValue, int intValue2) {
    return this.primaryEntries[(intValue & 15) + 16 * (intValue2 & 15)];
  }
}
