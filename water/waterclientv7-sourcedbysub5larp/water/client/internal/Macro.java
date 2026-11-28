package water.client.internal;

import water.client.module.FeatureModule;

public record Macro(String name, String message, int key) {
  public Macro(String name, String message, int key) {
    this.name = name;
    this.message = message;
    this.key = key;
    FeatureModule.ensureInitialized();
  }

  public String name() {
    return this.name;
  }

  public String message() {
    return this.message;
  }

  public int key() {
    return this.key;
  }
}
