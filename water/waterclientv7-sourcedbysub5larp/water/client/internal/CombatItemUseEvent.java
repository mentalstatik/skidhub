package water.client.internal;

public class CombatItemUseEvent extends CombatEvent {
  public int itemUseCooldown;

  public CombatItemUseEvent(int itemUseCooldown2) {
    this.itemUseCooldown = itemUseCooldown2;
  }
}
