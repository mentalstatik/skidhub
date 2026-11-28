package water.client.internal;

public record PartyInvitation(String id, String leader, String partyName, long expiresAt) {
  public String id() {
    return this.id;
  }

  public String leader() {
    return this.leader;
  }

  public String partyName() {
    return this.partyName;
  }

  public long expiresAt() {
    return this.expiresAt;
  }
}
