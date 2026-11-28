package su.catlean.game;

import net.minecraft.world.level.GameType;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/zj.txt]
public final class zj {
   public static final int[] B;
   public static final int[] h;
   public static final int[] Q;

   static {
      int[] aint = new int[m5.values().length];

      try {
         aint[m5.FULL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         aint[m5.SEMI.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[m5.DEFAULT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      B = aint;
      aint = new int[GameType.values().length];

      try {
         aint[GameType.SURVIVAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[GameType.CREATIVE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[GameType.SPECTATOR.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[GameType.ADVENTURE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      h = aint;
      aint = new int[d3.values().length];

      try {
         aint[d3.ScoreBoard.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[d3.PlayerList.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      Q = aint;
   }
}
