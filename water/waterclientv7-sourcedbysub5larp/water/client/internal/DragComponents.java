package water.client.internal;

public final class DragComponents {
  public static float computeAmount(int intValue) {
    return 24.0F + intValue * 18.0F;
  }

  public static boolean matchesState() {
    return false;
  }
}
