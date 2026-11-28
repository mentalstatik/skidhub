package water.client.internal;

public record HolyWorldEvent(String name, int anarchy, int seconds, String status, String rarity) {
  public String name() {
    return this.name;
  }

  public int anarchy() {
    return this.anarchy;
  }

  public int seconds() {
    return this.seconds;
  }

  public String status() {
    return this.status;
  }

  public String rarity() {
    return this.rarity;
  }
}
