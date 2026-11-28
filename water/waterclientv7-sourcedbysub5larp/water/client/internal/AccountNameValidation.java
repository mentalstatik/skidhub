package water.client.internal;

public final class AccountNameValidation {
  public static boolean isBlank(String text) {
    return text == null || text.isBlank();
  }
}
