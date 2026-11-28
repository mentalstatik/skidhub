package com.zenya.module.modules.donut;

/** Counters and fixed thresholds from the supplied detector. */
public final class ChunkDebugSignals {
  /** flowers remains for config/check compatibility; the scanner no longer populates or flags it. */
  public int tallSeagrass, poweredRepeaters, repeaters, cobbled, rotated, vines, seagrass, flowers;
  public int grownBerries;
  public int dripstone, moss, artificialLights;
  public boolean tallKelp, tallSugarCane;
  public boolean light, lightNearPlayer, lichenNearPlayer, occupiedHive;
  public final AndesiteAnalyzer andesite = new AndesiteAnalyzer();

  public String reason() {
    if (tallKelp) return "Kelp 24+ blocks tall";
    if (tallSugarCane) return "Sugar cane over 15 blocks tall";
    if (grownBerries >= 40) return "Fully grown sweet berries";
    if (tallSeagrass >= 75) return "Tall seagrass";
    if (poweredRepeaters >= 3) return "Powered repeaters";
    if (dripstone >= 18 && artificialLights > 0) return "Dripstone cluster near activity";
    if (moss >= 32 && artificialLights > 0) return "Moss anomaly near activity";
    if (artificialLights >= 3 && lightNearPlayer) return "Artificial lighting cluster near player";
    if (light) return "Light near Y=0";
    if (lichenNearPlayer) return "Lichen near player";
    if (occupiedHive) return "Occupied beehive";
    if (cobbled >= 3) return "Cobbled deepslate";
    if (rotated >= 3) return "Rotated deepslate";
    if (vines >= 18000) return "Vines";
    if (seagrass >= 70) return "Seagrass";
    if (repeaters >= 3) return "Repeaters";
    return null;
  }
}
