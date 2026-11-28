package water.client.internal;

public record PartyMember(String name, boolean leader, boolean online) {
  public String name() {
    return this.name;
  }

  public boolean leader() {
    return this.leader;
  }

  public boolean online() {
    return this.online;
  }
}
