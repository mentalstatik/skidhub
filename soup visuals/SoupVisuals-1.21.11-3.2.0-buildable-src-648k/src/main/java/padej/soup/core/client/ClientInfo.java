package padej.soup.core.client;

import java.io.File;

// Sourced by 648k.exe
public record ClientInfo(File clientDir, File filesDir, File configsDir) implements ClientInfoProvider {
}

