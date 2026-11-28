package water.client.internal;

public record IrcMessage(
    long id, long timestamp, String user, String prefix, String text, String to) {
  public IrcMessage(long id, long timestamp, String user, String prefix, String text, String to) {
    this.id = id;
    IrcPrefixStyle.ensureInitialized();
    this.timestamp = timestamp;
    this.user = user;
    this.prefix = prefix;
    this.text = text;
    this.to = to;
  }

  public boolean isPrivate() {
    IrcPrefixStyle.ensureInitialized();
    if (this.to != null) {
      if (!this.to.isBlank()) {
        return true;
      }
    }
    return false;
  }

  public long id() {
    return this.id;
  }

  public long timestamp() {
    return this.timestamp;
  }

  public String user() {
    return this.user;
  }

  public String prefix() {
    return this.prefix;
  }

  public String text() {
    return this.text;
  }

  public String to() {
    return this.to;
  }
}
