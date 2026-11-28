package water.client.internal;

public enum CombatEventPriority {
  HIGHEST(0),
  HIGH(1),
  NORMAL(2),
  LOW(3),
  LOWEST(4);

  private final int value;

  CombatEventPriority(int value2) {
    this.value = value2;
  }

  public int getValue() {
    return this.value;
  }
}
