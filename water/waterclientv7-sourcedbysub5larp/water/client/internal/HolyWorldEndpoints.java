package water.client.internal;

public final class HolyWorldEndpoints {
  private HolyWorldEndpoints() {}

  public static String getMethodBaseUrl() {
    return "http://2.26.229.40:32111/method/";
  }

  public static String getEventsBaseUrl() {
    return "http://2.26.229.40:32115";
  }

  public static String getSocketUrl() {
    return "ws://2.26.229.40:32120";
  }
}
