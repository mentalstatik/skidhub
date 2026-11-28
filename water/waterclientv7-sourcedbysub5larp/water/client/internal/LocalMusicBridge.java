package water.client.internal;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LocalMusicBridge implements AutoCloseable {
  private long timestamp;

  private BufferedImage bufferedImage;

  private static final Logger logger = LoggerFactory.getLogger(LocalMusicBridge.class);
  private final ExecutorService executorService =
      Executors.newSingleThreadExecutor(
          runnable -> {
            Thread thread = new Thread(runnable, "Water Music");
            thread.setDaemon(true);
            return thread;
          });
  private volatile LocalMusicBridge.PlaybackState state;
  private volatile Process process;
  private volatile Path path;
  private volatile boolean enabled;
  private volatile boolean primaryEnabled;
  private final AtomicLong atomicLong;
  private String string;

  private final Path primaryPath;

  private static LocalMusicBridge.PlaybackState getPlaybackState() {
    return new LocalMusicBridge.PlaybackState(
        false,
        "Spotify",
        "Open Spotify to play music",
        false,
        0L,
        0L,
        0L,
        false,
        false,
        false,
        false,
        null,
        0L);
  }

  public LocalMusicBridge() {
    this(FabricLoader.getInstance().getConfigDir());
  }

  public LocalMusicBridge(Path primaryPath2) {
    this.state = getPlaybackState();
    this.atomicLong = new AtomicLong();
    this.string = "";
    this.primaryPath = primaryPath2;
  }

  public LocalMusicBridge.PlaybackState state() {
    return this.state;
  }

  public synchronized void start() {
    SpotifyAuth.ensureInitialized();
    if (!this.primaryEnabled) {
      if (!this.enabled) {
        this.primaryEnabled = true;
        this.executorService.execute(this::initialize);
        return;
      }
    }
  }

  private void initialize() {}

  public boolean command(String text) {
    LocalMusicBridge.PlaybackState state2 = this.state;
    String text2 = text;
    SpotifyAuth.ensureInitialized();
    boolean flag;
    switch (text2) {
      case "next":
        flag = state2.next;
        break;
      case "previous":
        flag = state2.previous;
        break;
      case "toggle":
        flag = state2.toggle;
        break;
      default:
        label47:
        {
          if (text.matches("seek:[0-9]{1,12}")) {
            if (state2.seek) {
              flag = true;
              break label47;
            }
          }
          flag = false;
        }
    }
    boolean flag2 = flag;
    if (!this.enabled) {
      if (state2.available && flag2) {
        if (this.path != null) {
          if (this.process != null) {
            if (this.process.isAlive()) {
              try {
                Locale ROOT = Locale.ROOT;
                Object[] valueArray = new Object[] {System.currentTimeMillis(), null};
                valueArray[1] = this.atomicLong.incrementAndGet();
                text2 = String.format(ROOT, "%020d-%06d.cmd", valueArray);
                Path path2 = this.path.resolve(text2 + ".tmp");
                Charset UTF_8 = StandardCharsets.UTF_8;
                OpenOption[] openOptionArray = new OpenOption[0];
                Files.writeString(path2, text, UTF_8, openOptionArray);
                Path path3 = this.path.resolve(text2);
                CopyOption[] copyOptionArray = new CopyOption[] {StandardCopyOption.ATOMIC_MOVE};
                Files.move(path2, path3, copyOptionArray);
                return true;
              } catch (IOException failure) {
                logger.warn("Cannot send Spotify control", failure);
                return false;
              }
            }
          }
        }
      }
    }
    return false;
  }

  @Override
  public void close() {
    SpotifyAuth.ensureInitialized();
    this.enabled = true;
    Process process2 = this.process;
    if (process2 != null) {
      process2.destroy();
    }
    this.executorService.shutdownNow();
  }

  public record PlaybackState(
      boolean available,
      String title,
      String artist,
      boolean playing,
      long position,
      long duration,
      long updated,
      boolean previous,
      boolean next,
      boolean toggle,
      boolean seek,
      BufferedImage cover,
      long coverVersion) {
    public PlaybackState(
        boolean available,
        String title,
        String artist,
        boolean playing,
        long position,
        long duration,
        long updated,
        boolean previous,
        boolean next,
        boolean toggle,
        boolean seek,
        BufferedImage cover,
        long coverVersion) {
      this.available = available;
      SpotifyAuth.ensureInitialized();
      this.title = title;
      this.artist = artist;
      this.playing = playing;
      this.position = position;
      this.duration = duration;
      this.updated = updated;
      this.previous = previous;
      this.next = next;
      this.toggle = toggle;
      this.seek = seek;
      this.cover = cover;
      this.coverVersion = coverVersion;
    }

    public long progress() {
      long longValue;
      if (this.playing) {
        long longValue2 = System.currentTimeMillis();
        longValue = Math.max(0L, longValue2 - this.updated);
      } else {
        longValue = 0L;
      }
      return Math.max(0L, Math.min(this.duration, this.position + longValue));
    }

    public boolean available() {
      return this.available;
    }

    public String title() {
      return this.title;
    }

    public String artist() {
      return this.artist;
    }

    public boolean playing() {
      return this.playing;
    }

    public long position() {
      return this.position;
    }

    public long duration() {
      return this.duration;
    }

    public long updated() {
      return this.updated;
    }

    public boolean previous() {
      return this.previous;
    }

    public boolean next() {
      return this.next;
    }

    public boolean toggle() {
      return this.toggle;
    }

    public boolean seek() {
      return this.seek;
    }

    public BufferedImage cover() {
      return this.cover;
    }

    public long coverVersion() {
      return this.coverVersion;
    }
  }
}
