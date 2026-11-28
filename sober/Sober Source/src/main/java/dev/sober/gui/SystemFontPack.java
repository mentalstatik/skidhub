package dev.sober.gui;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackInfo;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourcePack.ResultConsumer;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class SystemFontPack implements ResourcePack {
   private static final String NAMESPACE = "sober";
   private static final Map<String, String> FILES = Map.of("font/consolas-regular.ttf", "consola.ttf", "font/consolas-bold.ttf", "consolab.ttf");
   private static final ResourcePackInfo INFO = new ResourcePackInfo(
      "sober_system_fonts", Text.literal("SoberClient system fonts"), ResourcePackSource.BUILTIN, Optional.empty()
   );
   private final Map<String, Path> found = new LinkedHashMap<>();

   public SystemFontPack() {
      for (Entry<String, String> entry : FILES.entrySet()) {
         Path path = locate(entry.getValue());
         if (path != null) {
            this.found.put(entry.getKey(), path);
         }
      }
   }

   public boolean isEmpty() {
      return this.found.isEmpty();
   }

   private static Path locate(String file) {
      String[] roots = new String[]{
         System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts",
         "C:\\Windows\\Fonts",
         System.getenv("LOCALAPPDATA") == null ? null : System.getenv("LOCALAPPDATA") + "\\Microsoft\\Windows\\Fonts"
      };

      for (String root : roots) {
         if (root != null) {
            try {
               Path path = Path.of(root, file);
               if (Files.isRegularFile(path)) {
                  return path;
               }
            } catch (RuntimeException var7) {
            }
         }
      }

      return null;
   }

   public InputSupplier<InputStream> openRoot(String... segments) {
      return null;
   }

   public InputSupplier<InputStream> open(ResourceType type, Identifier id) {
      if (type == ResourceType.CLIENT_RESOURCES && "sober".equals(id.getNamespace())) {
         Path path = this.found.get(id.getPath());
         return path == null ? null : InputSupplier.create(path);
      } else {
         return null;
      }
   }

   public void findResources(ResourceType type, String namespace, String prefix, ResultConsumer consumer) {
      if (type == ResourceType.CLIENT_RESOURCES && "sober".equals(namespace)) {
         String start = prefix.endsWith("/") ? prefix : prefix + "/";

         for (Entry<String, Path> entry : this.found.entrySet()) {
            if (entry.getKey().startsWith(start)) {
               consumer.accept(Identifier.of("sober", entry.getKey()), InputSupplier.create(entry.getValue()));
            }
         }
      }
   }

   public Set<String> getNamespaces(ResourceType type) {
      return type == ResourceType.CLIENT_RESOURCES && !this.found.isEmpty() ? Set.of("sober") : Set.of();
   }

   public <T> T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) {
      return null;
   }

   public ResourcePackInfo getInfo() {
      return INFO;
   }

   public void close() {
   }
}
