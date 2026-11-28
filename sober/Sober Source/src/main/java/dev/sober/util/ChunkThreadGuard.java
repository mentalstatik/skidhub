package dev.sober.util;

import dev.sober.SoberClient;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.World;

public final class ChunkThreadGuard {
   private static final Set<String> REPORTED = ConcurrentHashMap.newKeySet();

   private ChunkThreadGuard() {
   }

   public static boolean offThread(World world) {
      if (world != null && world.isClient()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         return mc != null && !mc.isOnThread();
      } else {
         return false;
      }
   }

   public static void defer(String what, Runnable action) {
      String thread = Thread.currentThread().getName();
      if (REPORTED.add(thread + "|" + what)) {
         SoberClient.LOG
            .warn(
               "[SoberClient] Thread \"{}\" called {} off the main thread. It now runs on the main thread so the game does not crash.",
               new Object[]{thread, what, new Throwable("caller")}
            );
      }

      MinecraftClient.getInstance().execute(action);
   }
}
