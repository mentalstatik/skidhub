package water.client.internal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import water.client.module.FeatureModule;

public final class AccountStorage {
  private static final List<String> STRINGS =
      List.of("READ_ME_IMPORTANT.txt", "ПРОЧТИ_МЕНЯ_ВАЖНО.txt");
  public static final Logger logger = LoggerFactory.getLogger("IAS/IASStorage");
  public static final List<Account> ACCOUNTS = new ArrayList<>(0);
  public static boolean regularFile = false;

  private AccountStorage(long longValue) {
    throw new AssertionError("Utility class cannot be instantiated.");
  }

  public static void isRegularFile(Path path) {
    AccountSwitcherConfig.ensureInitialized();
    try {
      logger.debug("IAS: Loading storage for {}...", path);
      Path path2 = path.resolve("_IAS_ACCOUNTS_DO_NOT_SEND_TO_ANYONE/.hidden");
      Path path3 = path2.resolve("accounts_v1.do_not_send_to_anyone");
      Path path4 = path2.resolve("game_disclaimer_shown");
      LinkOption[] linkOptionArray = new LinkOption[] {LinkOption.NOFOLLOW_LINKS};
      regularFile = Files.isRegularFile(path4, linkOptionArray);
      LinkOption[] linkOptionArray2 = new LinkOption[] {LinkOption.NOFOLLOW_LINKS};
      Path path5 = path3;
      if (!Files.isRegularFile(path5, linkOptionArray2)) {
        logger.debug("IAS: Storage not found. Saving...");
        save(path);
      } else {
        path3 = path3.toRealPath(LinkOption.NOFOLLOW_LINKS);
        byte[] allBytes = Files.readAllBytes(path3);
        try (DataInputStream dataInputStream =
            new DataInputStream(new InflaterInputStream(new ByteArrayInputStream(allBytes)))) {
          int unsignedShort = dataInputStream.readUnsignedShort();
          ArrayList arrayList = new ArrayList(unsignedShort);
          for (int index = 0; index < unsignedShort; index++) {
            arrayList.add(Account.readUTF(dataInputStream));
          }
          ACCOUNTS.addAll(arrayList);
          HashSet hashSet = new HashSet(ACCOUNTS.size());
          ACCOUNTS.removeIf(Predicate.not(hashSet::add));
          logger.debug(
              "IAS: Loaded {} (currently: {}) accounts from {}.",
              arrayList.size(),
              ACCOUNTS.size(),
              path3);
        }
      }
    } catch (Throwable failure) {
      throw new RuntimeException("Unable to load IAS storage.", failure);
    }
  }

  public static void save(Path path) {
    AccountSwitcherConfig.ensureInitialized();
    try {
      logger.debug("IAS: Saving storage into {}...", path);
      Path path2 =
          path.resolve(
              "_IAS_ACCOUNTS_DO_NOT_SEND_TO_ANYONE/.hidden/accounts_v1.do_not_send_to_anyone");
      byte[] bytes;
      Account[] accountArray;
      try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
          DeflaterOutputStream deflaterOutputStream =
              new DeflaterOutputStream(byteArrayOutputStream);
          DataOutputStream dataOutputStream = new DataOutputStream(deflaterOutputStream); ) {
        accountArray = ACCOUNTS.toArray(Account[]::new);
        dataOutputStream.writeShort(accountArray.length);
        for (Account account : accountArray) {
          Account.writeUTF(dataOutputStream, account);
        }
        deflaterOutputStream.finish();
        bytes = byteArrayOutputStream.toByteArray();
      }
      Path parent = path2.getParent();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(parent, fileAttributeArray);
      try {
        parent = path2.getParent();
        Boolean flag = true;
        LinkOption[] linkOptionArray = new LinkOption[] {LinkOption.NOFOLLOW_LINKS};
        Files.setAttribute(parent, "dos:hidden", flag, linkOptionArray);
      } catch (Throwable failure) {
      }
      try {
        parent = path2.getParent();
        Boolean flag2 = true;
        LinkOption[] linkOptionArray2 = new LinkOption[] {LinkOption.NOFOLLOW_LINKS};
        Files.setAttribute(parent, "dos:system", flag2, linkOptionArray2);
      } catch (Throwable failure2) {
      }
      OpenOption[] openOptionArray = new OpenOption[6];
      openOptionArray[0] = StandardOpenOption.CREATE;
      openOptionArray[1] = StandardOpenOption.TRUNCATE_EXISTING;
      openOptionArray[2] = StandardOpenOption.WRITE;
      openOptionArray[3] = StandardOpenOption.SYNC;
      openOptionArray[4] = StandardOpenOption.DSYNC;
      openOptionArray[5] = LinkOption.NOFOLLOW_LINKS;
      Files.write(path2, bytes, openOptionArray);
      logger.debug("IAS: Saved {} accounts to {}.", accountArray.length, path2);
    } catch (Throwable failure3) {
      throw new RuntimeException("Unable to save IAS storage.", failure3);
    }
    FeatureModule.ensureInitialized();
  }

  public static void getParent(Path path) {
    try {
      logger.debug("IAS: Marking in-game disclaimers as shown into {}...", path);
      regularFile = true;
      Path path2 =
          path.resolve("_IAS_ACCOUNTS_DO_NOT_SEND_TO_ANYONE/.hidden/game_disclaimer_shown");
      Path parent = path2.getParent();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(parent, fileAttributeArray);
      FileAttribute[] fileAttributeArray2 = new FileAttribute[0];
      Files.createFile(path2, fileAttributeArray2);
      logger.debug("IAS: Marked in-game disclaimers as shown to {}.", path2);
    } catch (Throwable failure) {
      throw new RuntimeException("Unable to mark game disclaimer as shown.", failure);
    }
  }

  public static void createDirectories(Path path) {
    AccountSwitcherConfig.ensureInitialized();
    try {
      logger.debug("IAS: Writing disclaimers into {}...", path);
      path = path.resolve("_IAS_ACCOUNTS_DO_NOT_SEND_TO_ANYONE");
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(path, fileAttributeArray);
      byte[] bytes =
          "> ENGLISH\nNotification about security of accounts stored in the \"In-Game Account Switcher\" mod:\nUNDER NO CIRCUMSTANCES SHOULD YOU SEND THIS FOLDER TO *ANYONE* (INCLUDING DEVELOPERS OF THIS MOD),\nEVEN IF IT APPEARS THAT THIS FOLDER IS FULLY EMPTY.\nIF YOU ACCIDENTALLY SENT THIS FOLDER TO ANYONE, PLEASE, VISIT THE FOLLOWING WEBSITE:\nhttps://account.microsoft.com/security\nAND CHANGE YOUR PASSWORD, THEN VISIT THE FOLLOWING WEBSITE:\nhttps://account.live.com/consent/manage\nAND REVOKE THE PERMISSIONS (ACCESS) TO THE \"In-Game Account Switcher\" APPLICATION,\nAND/OR ANY OTHER THAT YOU DO CAN'T RECOGNIZE OR YOU SUSPECT IT COULD ACCESS YOUR GAME ACCOUNT.\nAFTER REVOKING ACCESS YOU SHOULD *NOT* USE THIS MODIFICATION FOR 31 DAYS.\n(If you suspect someone has got access to your game account, revoke ALL permissions\nfor ALL applications and do *NOT* launch the game for 31 days at all)\n\n> РУССКИЙ (RUSSIAN)\nУведомление о безопасности аккаунтов из мода \"In-Game Account Switcher\":\nНИ ПРИ КАКИХ ОБСТОЯТЕЛЬСТВАХ НЕ ОТПРАВЛЯЙТЕ ЭТУ ПАПКУ *КОМУ-ЛИБО* (В ТОМ ЧИСЛЕ И РАЗРАБОТЧИКАМ ЭТОГО МОДА),\nДАЖЕ ЕСЛИ ВАМ КАЖЕТСЯ, ЧТО ЭТА ПАПКА ПОЛНОСТЬЮ ПУСТАЯ.\nЕСЛИ ВЫ СЛУЧАЙНО ОТПРАВИЛИ ЭТУ ПАПКУ КОМУ-ЛИБО, ПОЖАЛУЙСТА, ЗАЙДИТЕ НА СЛЕДУЮЩИЙ ВЕБСАЙТ:\nhttps://account.microsoft.com/security\nИ СМЕНИТЕ СВОЙ ПАРОЛЬ, ПОТОМ ЗАЙДИТЕ НА СЛЕДУЮЩИЙ ВЕБСАЙТ:\nhttps://account.live.com/consent/manage\nИ ОТЗОВИТЕ РАЗРЕШЕНИЯ (ДОСТУП) К ПРИЛОЖЕНИЮ \"In-Game Account Switcher\"\nИ/ИЛИ ЛЮБОМУ ДРУГОМУ, КОТОРОЕ ВЫ НЕ МОЖЕТЕ ОПОЗНАТЬ ИЛИ ПОДОЗРЕВАЕТЕ, ЧТО ОНО МОЖЕТ\nПОЛУЧИТЬ ДОСТУП К ВАШЕМУ ИГРОВОМУ АККАУНТУ.\nПОСЛЕ ОТЗЫВА ДОСТУПА ВЫ *НЕ* ДОЛЖНЫ ИСПОЛЬЗОВАТЬ ЭТУ МОДИФИКАЦИЮ КАК МИНИМУМ 31 ДЕНЬ.\n(Если вы подозреваете, что кто-то получил доступ к вашему игровому аккаунту, отзовите ВСЕ разрешения\nдля ВСЕХ приложений и *НЕ* запускайте игру вообще как минимум 31 день)\n"
              .getBytes(StandardCharsets.UTF_8);
      for (String text : STRINGS) {
        try {
          Path path3 = path.resolve(text);
          LinkOption[] linkOptionArray = new LinkOption[] {LinkOption.NOFOLLOW_LINKS};
          if (Files.isRegularFile(path3, linkOptionArray)) {
            if (Files.size(path3) == bytes.length) {
              continue;
            }
          }
          OpenOption[] openOptionArray =
              new OpenOption[] {
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE,
                LinkOption.NOFOLLOW_LINKS
              };
          Files.write(path3, bytes, openOptionArray);
        } catch (Throwable failure) {
          if (text.equals("READ_ME_IMPORTANT.txt")) {
            throw failure;
          }
        }
      }
      logger.debug("IAS: Disclaimers ({}) written to {}.", STRINGS, path);
    } catch (Throwable failure2) {
      logger.error("Unable to write IAS disclaimers.", failure2);
    }
  }
}
