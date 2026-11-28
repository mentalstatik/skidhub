package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class SusChunkFinder extends Module {

    public final NumberSetting sensitivity = this.addSetting(new NumberSetting("Sensitivity", "Higher = stricter: more weighted evidence before a chunk flags", 3.0, 1.0, 10.0, 1.0).withLabel(value -> (int) value + " (" + (int) value * 5 + ")"));

    public final BoolSetting amethyst = this.addSetting(new BoolSetting("Amethyst", "Hidden grown clusters via Zerio-style block-light halo detection", true));

    public final BoolSetting kelp = this.addSetting(new BoolSetting("Kelp", "Fully grown / unusually tall kelp columns", true));

    public final BoolSetting bamboo = this.addSetting(new BoolSetting("Bamboo", "Fully grown, max-height bamboo", true));

    public final BoolSetting berries = this.addSetting(new BoolSetting("Berries", "Sweet berry bushes at max growth stage", true));

    public final BoolSetting vines = this.addSetting(new BoolSetting("Vines", "Vines grown far down from their support", true));

    public final BoolSetting dripstone = this.addSetting(new BoolSetting("Dripstone", "Dripstone spikes longer than natural generation", true));

    public final NumberSetting scanSpeed = this.addSetting(new NumberSetting("Scan Speed", "Chunks scanned per tick", 10.0, 2.0, 24.0, 1.0));

    public final NumberSetting renderY = this.addSetting(new NumberSetting("Render Y", "Height the flat chunk highlights render at", 100.0, -64.0, 320.0, 1.0));

    public final NumberSetting fillOpacity = this.addSetting(new NumberSetting("Fill Opacity", "Fill opacity of the chunk quads", 90.0, 0.0, 255.0, 1.0));

    public final BoolSetting outline = this.addSetting(new BoolSetting("Outline", "Crisp border along the chunk edges", true));

    public final NumberSetting outlineOpacity = this.addSetting(new NumberSetting("Outline Opacity", "Border opacity", 200.0, 0.0, 255.0, 1.0));

    public final BoolSetting smartMode = this.addSetting(new BoolSetting("Smart Mode", "Merge nearby flags into zones with a centroid marker", true));

    public final NumberSetting mergeRadius = this.addSetting(new NumberSetting("Merge Radius", "Flags within this many chunks merge into one zone", 3.0, 1.0, 8.0, 1.0, " ch"));

    public final BoolSetting centroidMarker = this.addSetting(new BoolSetting("Centroid Marker", "Mark each zone's weighted centre — the likely base spot", true));

    public final BoolSetting showOnRadar = this.addSetting(new BoolSetting("Show on Radar", "Pulse sus zones on the Radar; far zones clamp to the edge", true));

    public final ModeSetting notifications = this.addSetting(new ModeSetting("Notifications", "Announce each new zone once, with coords and distance", "Toast", "Toast", "Chat", "Off"));

    public final SuspiciousChunkScanner scanner = new SuspiciousChunkScanner(this);

    public SusChunkFinder() {
        super("SusChunkFinder", "Finds long-loaded chunks — bases — via amethyst light & growth", Category.RENDER);
        this.outlineOpacity.visibleWhen(this.outline::get);
    }

    @Override
    public void onTick() {
        this.scanner.tick();
    }

    @Override
    protected void onDisable() {
        this.scanner.clear();
        SusChunkRenderer.reset();
    }
}
