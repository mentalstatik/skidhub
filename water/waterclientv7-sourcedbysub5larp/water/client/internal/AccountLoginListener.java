package water.client.internal;

import java.util.concurrent.CompletableFuture;

public interface AccountLoginListener {
  void error(Throwable throwable);

  boolean cancelled();

  void stage(String text, Object... valueArray);

  void success(AccountSession accountSession, boolean flag);

  CompletableFuture<String> password();
}
