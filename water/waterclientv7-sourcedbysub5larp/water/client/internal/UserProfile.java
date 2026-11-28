package water.client.internal;

public final class UserProfile {
  private static int count = 1;
  private static String string;
  private static String primaryString;
  private static UserRole userRole;

  private UserProfile() {}

  public static int getCount() {
    return count;
  }

  public static void setCount(int count2) {
    count = count2;
  }

  public static String getString() {
    return string;
  }

  public static void setString(String string2) {
    string = string2;
  }

  public static String getPrimaryString() {
    return primaryString;
  }

  public static void setPrimaryString(String primaryString2) {
    primaryString = primaryString2;
  }

  public static UserRole getUserRole() {
    return userRole;
  }

  public static void setUserRole(UserRole userRole2) {
    userRole = userRole2;
  }

  static {
    string = "User";
    Object value = null;
    primaryString = (String) value;
    userRole = UserRole.USER;
  }
}
