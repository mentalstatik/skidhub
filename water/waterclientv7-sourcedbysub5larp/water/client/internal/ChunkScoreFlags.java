package water.client.internal;

public final class ChunkScoreFlags {
  private ChunkScoreFlags() {}

  public static boolean canCountArray(int intValue) {
    RemoteScanBridge.getCountArray();
    return (intValue != 0);
  }
}
