package water.client.internal;

public final class AccountProfile {
  private AccountProfile() {}

  public static int max() {
    return Math.max(0, UserProfile.getCount());
  }

  public static String getString(String text) {
    String string = UserProfile.getString();
    return string != null && !string.isBlank() && !"Guest".equalsIgnoreCase(string) ? string : text;
  }

  public static String getPrimaryString() {
    String primaryString = UserProfile.getPrimaryString();
    if (primaryString != null && !primaryString.isBlank()) {
      return primaryString;
    }
    int intValue = max();
    return intValue > 0 ? "https://waterclient_tech/api/account/avatar/" + intValue : null;
  }
}
