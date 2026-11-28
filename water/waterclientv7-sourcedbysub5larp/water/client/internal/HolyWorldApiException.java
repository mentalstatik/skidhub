package water.client.internal;

public final class HolyWorldApiException extends Exception {
  private final int status;
  private final String type;

  public HolyWorldApiException(int status2, String type2, String text) {
    super(text);
    HolyWorldMine.ensureInitialized();
    this.status = status2;
    this.type = type2 == null ? "" : type2;
  }

  public String type() {
    return this.type;
  }

  public int status() {
    return this.status;
  }

  public boolean isRateLimited() {
    HolyWorldMine.ensureInitialized();
    return this.status == 429;
  }

  public boolean isUnauthorized() {
    HolyWorldMine.ensureInitialized();
    return this.status == 401;
  }
}
