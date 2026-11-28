package water.client.internal;

public enum TextAlignment {
  LEFT("ias.config.textAlign.left"),
  CENTER("ias.config.textAlign.center"),
  RIGHT("ias.config.textAlign.right");

  private final String string;

  TextAlignment(String string2) {
    this.string = string2;
  }

  @Override
  public String toString() {
    return this.string;
  }
}
