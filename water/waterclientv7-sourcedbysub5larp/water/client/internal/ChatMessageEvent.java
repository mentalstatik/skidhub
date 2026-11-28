package water.client.internal;

public final class ChatMessageEvent extends Event {
  private String string;

  public ChatMessageEvent(String string2) {
    this.string = string2;
  }

  public String getString() {
    return this.string;
  }

  public void setString(String string2) {
    this.string = string2;
  }
}
