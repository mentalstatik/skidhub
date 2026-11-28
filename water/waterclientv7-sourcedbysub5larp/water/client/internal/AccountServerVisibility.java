package water.client.internal;

public enum AccountServerVisibility {
  ALWAYS("ias.config.server.always"),
  AVAILABLE("ias.config.server.available"),
  NEVER("ias.config.server.never");

  private final String string;

  AccountServerVisibility(String string2) {
    this.string = string2;
  }

  @Override
  public String toString() {
    return this.string;
  }
}
