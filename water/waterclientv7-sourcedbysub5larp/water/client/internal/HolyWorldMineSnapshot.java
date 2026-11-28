package water.client.internal;

import java.util.List;

public record HolyWorldMineSnapshot(
    List<HolyWorldMine> mines, long generatedAt, boolean online, String error) {
  public static HolyWorldMineSnapshot computeHolyWorldMineSnapshot(String error2) {
    return new HolyWorldMineSnapshot(List.of(), 0L, false, error2);
  }

  public List<HolyWorldMine> mines() {
    return this.mines;
  }

  public long generatedAt() {
    return this.generatedAt;
  }

  public boolean online() {
    return this.online;
  }

  public String error() {
    return this.error;
  }
}
