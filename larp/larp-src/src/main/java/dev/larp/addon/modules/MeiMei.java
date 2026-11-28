package dev.larp.addon.modules;

import dev.larp.addon.scan.ChunkCapture;
import dev.larp.addon.scan.JavaEngine;
import dev.larp.addon.scan.NoiseEngine;

public final class MeiMei extends MeiMeiDebug {
   public MeiMei() {
      super("mei-mei-debug");
   }

   @Override
   public NoiseEngine createEngine(ChunkCapture capture) {
      return new JavaEngine(capture);
   }
}
