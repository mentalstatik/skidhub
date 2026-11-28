package water.client.internal;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.loader.api.FabricLoader;
import water.client.module.FeatureModule;

public final class AccountManager {
  private static boolean enabled;
  private static final String elementCodec = "ias:offline";

  private AccountManager() {}

  public static void remove(Account account) {
    getGameDir();
    AccountStorage.ACCOUNTS.remove(account);
    AccountSessionStore.secondaryInitialize();
    if (AccountSwitcherConfig.matchesAccount(account)) {
      AccountSwitcherConfig.resetLastAccountName();
      AccountSessionStore.quaternaryInitialize();
    }
    FeatureModule.ensureInitialized();
  }

  public static void online(AccountSession accountSession) {
    OfflineSession.online(accountSession);
  }

  public static synchronized void resetEnabled() {
    if (enabled) {
      AccountSessionStore.initialize();
      enabled = false;
    }
  }

  public static synchronized void getGameDir() {
    if (!enabled) {
      FabricLoader.getInstance().getGameDir();
      FabricLoader.getInstance().getConfigDir();
      AccountSessionStore.initializeForAccountSessionStore();
      findFirst();
      enabled = true;
    }
  }

  public static List<Account> getGameDirForACCOUNTS() {
    getGameDir();
    return AccountStorage.ACCOUNTS;
  }

  public static void getGameDir(Account account, Account account2) {
    getGameDir();
    if (AccountSwitcherConfig.matchesAccount(account)) {
      AccountSwitcherConfig.updateLastAccountName(
          account2, AccountSwitcherConfig.lastAccountOnline);
      AccountSessionStore.quaternaryInitialize();
    }
  }

  public static void getGameDir(Account account, boolean lastAccountOnline) {
    getGameDir();
    AccountSwitcherConfig.updateLastAccountName(account, lastAccountOnline);
    AccountSessionStore.quaternaryInitialize();
  }

  public static void addOffline(String name) {
    getGameDir();
    String text = name;
    AccountStorage.ACCOUNTS.removeIf(
        account ->
            account instanceof OfflineAccount
                && ((OfflineAccount) account).name().equalsIgnoreCase(text));
    AccountStorage.ACCOUNTS.add(new OfflineAccount(name));
    AccountSessionStore.secondaryInitialize();
  }

  private static void findFirst() {
    if (AccountSwitcherConfig.restoreLastAccount
        && AccountSwitcherConfig.lastAccountName != null
        && AccountSwitcherConfig.lastAccountUuid != null) {
      Account account =
          AccountStorage.ACCOUNTS.stream()
              .filter(AccountSwitcherConfig::matchesAccount)
              .findFirst()
              .orElse(null);
      if (account != null) {
        if (AccountSwitcherConfig.lastAccountOnline && !(account instanceof OfflineAccount)) {
          account.canLogin();
          account.login(
              new AccountLoginListener() {
                @Override
                public void error(Throwable throwable) {}

                @Override
                public boolean cancelled() {
                  return false;
                }

                @Override
                public void stage(String text, Object... valueArray) {}

                @Override
                public void success(AccountSession accountSession, boolean flag) {
                  OfflineSession.online(accountSession);
                }

                @Override
                public CompletableFuture<String> password() {
                  return CompletableFuture.completedFuture(null);
                }
              });
        } else {
          OfflineSession.online(
              new AccountSession(
                  account.name(), OfflineAccount.uuid(account.name()), elementCodec, false));
        }
      }
    }
  }

  public static boolean matchesAccount(Account account) {
    getGameDir();
    return AccountSwitcherConfig.matchesAccount(account);
  }

  public static void applyAccountManager(boolean flag) {
    if (flag) {
      AccountSessionStore.secondaryInitialize();
    }
  }
}
