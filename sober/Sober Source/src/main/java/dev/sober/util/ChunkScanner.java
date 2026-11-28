package dev.sober.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkScanner {
   private final String name;
   private final Consumer<WorldChunk> task;
   private ExecutorService executor;

   public ChunkScanner(String name, Consumer<WorldChunk> task) {
      this.name = name;
      this.task = task;
   }

   public void start() {
      this.stop();
      this.executor = Executors.newSingleThreadExecutor(r -> {
         Thread thread = new Thread(r, "SoberClient-" + this.name);
         thread.setDaemon(true);
         return thread;
      });
   }

   public void stop() {
      if (this.executor != null) {
         this.executor.shutdownNow();
      }

      this.executor = null;
   }

   public void submit(WorldChunk chunk) {
      ExecutorService ex = this.executor;
      if (ex != null && !ex.isShutdown() && chunk != null) {
         ex.submit(() -> {
            try {
               this.task.accept(chunk);
            } catch (Throwable var3) {
            }
         });
      }
   }

   public void submitLoaded() {
      for (WorldChunk chunk : loadedChunks()) {
         this.submit(chunk);
      }
   }

   public static List<WorldChunk> loadedChunks() {
      MinecraftClient mc = MinecraftClient.getInstance();
      List<WorldChunk> chunks = new ArrayList<>();
      if (mc.world != null && mc.player != null) {
         ChunkPos center = mc.player.getChunkPos();
         int radius = mc.options.getClampedViewDistance() + 2;

         for (int x = center.x - radius; x <= center.x + radius; x++) {
            for (int z = center.z - radius; z <= center.z + radius; z++) {
               if (mc.world.getChunkManager().getChunk(x, z, ChunkStatus.FULL, false) instanceof WorldChunk chunk) {
                  chunks.add(chunk);
               }
            }
         }

         return chunks;
      } else {
         return chunks;
      }
   }
}
