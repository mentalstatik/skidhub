package water.client.internal;

public @interface ServerRestriction {
  ServerRestriction.Rule mode();

  SupportedServer[] servers();

  enum Rule {
    ONLY,
    BLOCK,
    HIDE;
  }
}
