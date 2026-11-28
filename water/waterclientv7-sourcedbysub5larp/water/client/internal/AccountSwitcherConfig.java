package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AccountSwitcherConfig {
  private static final Gson GSON = new GsonBuilder().excludeFieldsWithModifiers(128, 16).create();
  public static final Logger LOGGER = LoggerFactory.getLogger("IAS/IASConfig");
  public static boolean titleText = true;
  public static String titleTextX = null;
  public static String titleTextY = null;
  public static TextAlignment titleTextAlign = TextAlignment.LEFT;
  public static boolean titleButton = true;
  public static String titleButtonX = null;
  public static String titleButtonY = null;
  public static boolean serversText = true;
  public static String serversTextX = null;
  public static String serversTextY = null;
  public static TextAlignment serversTextAlign = TextAlignment.LEFT;
  public static boolean serversButton = true;
  public static String serversButtonX = null;
  public static String serversButtonY = null;
  public static boolean allowNoCrypt = false;
  public static boolean nickWarns = true;
  public static boolean unexpectedPigs = true;
  public static boolean barNick = false;
  public static AccountServerVisibility server = AccountServerVisibility.AVAILABLE;
  public static boolean passwordEchoing = true;
  public static boolean restoreLastAccount = true;
  public static String lastAccountName = null;
  public static String lastAccountUuid = null;
  public static boolean lastAccountOnline = true;

  private AccountSwitcherConfig() {}

  public static void has(Path path) {
    try {
      LOGGER.debug("IAS: Loading config for {}...", path);
      Path path2 = path.resolve("ias.json");
      LinkOption[] linkOptionArray = new LinkOption[0];
      if (Files.isRegularFile(path2, linkOptionArray)) {
        String string = Files.readString(path2);
        JsonObject json = GSON.fromJson(string, JsonObject.class);
        int intValue = json.has("version") ? RequiredJsonProperty.has(json, "version") : 1;
        LOGGER.trace("IAS: Loaded config version is {}.", intValue);
        AccountConfigMigration.getAccountConfigMigration();
        GSON.fromJson(json, AccountSwitcherConfig.class);
        LOGGER.debug("IAS: Config loaded.");
        return;
      }
      LOGGER.debug("IAS: Config not found. Saving...");
      addProperty(path);
    } catch (Throwable failure) {
      throw new RuntimeException("Unable to load IAS config.", failure);
    } finally {
      titleTextAlign = Objects.requireNonNullElse(titleTextAlign, TextAlignment.LEFT);
      serversTextAlign = Objects.requireNonNullElse(serversTextAlign, TextAlignment.LEFT);
      server = Objects.requireNonNullElse(server, AccountServerVisibility.AVAILABLE);
    }
  }

  public static void addProperty(Path path) {
    try {
      LOGGER.debug("IAS: Saving config into {}...", path);
      titleTextAlign = Objects.requireNonNullElse(titleTextAlign, TextAlignment.LEFT);
      serversTextAlign = Objects.requireNonNullElse(serversTextAlign, TextAlignment.LEFT);
      server = Objects.requireNonNullElse(server, AccountServerVisibility.AVAILABLE);
      Path path2 = path.resolve("ias.json");
      JsonObject jsonElement = (JsonObject) GSON.toJsonTree(new AccountSwitcherConfig());
      jsonElement.addProperty("version", 4);
      String text = GSON.toJson(jsonElement);
      Path parent = path2.getParent();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(parent, fileAttributeArray);
      OpenOption[] openOptionArray =
          new OpenOption[] {
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING,
            StandardOpenOption.WRITE,
            StandardOpenOption.SYNC,
            StandardOpenOption.DSYNC
          };
      Files.writeString(path2, text, openOptionArray);
      LOGGER.debug("IAS: Config saved to {}.", path2);
    } catch (Throwable failure) {
      throw new RuntimeException("Unable to save IAS config.", failure);
    }
  }

  public static void updateLastAccountName(Account account, boolean lastAccountOnline2) {
    lastAccountName = account.name();
    lastAccountUuid = account.uuid().toString();
    lastAccountOnline = lastAccountOnline2;
  }

  public static void resetLastAccountName() {
    lastAccountName = null;
    lastAccountUuid = null;
    lastAccountOnline = true;
  }

  public static boolean matchesAccount(Account account) {
    return account != null && lastAccountName != null && lastAccountUuid != null
        ? lastAccountName.equalsIgnoreCase(account.name())
            && lastAccountUuid.equalsIgnoreCase(account.uuid().toString())
        : false;
  }

  public static boolean matchesState() {
    if (server == null) {
      return true;
    }
    boolean flag;
    switch (server) {
      case ALWAYS:
        flag = true;
        break;
      case NEVER:
        flag = false;
        break;
      case AVAILABLE:
        flag = true;
        break;
      default:
        throw new MatchException(null, null);
    }
    return flag;
  }

  public static void ensureInitialized() {}
}
