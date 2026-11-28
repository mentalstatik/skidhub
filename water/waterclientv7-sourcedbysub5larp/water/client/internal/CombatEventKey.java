package water.client.internal;

public final class CombatEventKey<E> {
  private final Class<E> classValue;

  public CombatEventKey(Class<E> classValue2) {
    this.classValue = classValue2;
  }

  public Class<E> getClassValue() {
    return this.classValue;
  }
}
