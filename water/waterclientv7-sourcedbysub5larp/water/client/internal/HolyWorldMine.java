package water.client.internal;

public record HolyWorldMine(
    String serverId,
    String serverRuName,
    String mineName,
    String rarity,
    String nextRarity,
    long refillAtMs) {
  public String serverId() {
    return this.serverId;
  }

  public String serverRuName() {
    return this.serverRuName;
  }

  public String mineName() {
    return this.mineName;
  }

  public String rarity() {
    return this.rarity;
  }

  public String nextRarity() {
    return this.nextRarity;
  }

  public long refillAtMs() {
    return this.refillAtMs;
  }

  public static void ensureInitialized() {}
}
