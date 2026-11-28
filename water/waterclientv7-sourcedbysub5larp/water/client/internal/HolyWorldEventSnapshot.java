package water.client.internal;

import java.util.List;

public record HolyWorldEventSnapshot(
    List<HolyWorldEvent> current,
    List<HolyWorldEvent> nearest,
    long generatedAt,
    boolean online,
    String error) {
  public static HolyWorldEventSnapshot computeHolyWorldEventSnapshot(String error2) {
    return new HolyWorldEventSnapshot(List.of(), List.of(), 0L, false, error2);
  }

  public List<HolyWorldEvent> current() {
    return this.current;
  }

  public List<HolyWorldEvent> nearest() {
    return this.nearest;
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
