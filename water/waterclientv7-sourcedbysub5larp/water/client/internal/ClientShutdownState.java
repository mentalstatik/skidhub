package water.client.internal;

public final class ClientShutdownState {
  private static boolean enabled = false;

  private ClientShutdownState() {}

  public static synchronized void initialize() throws Exception {}
}
