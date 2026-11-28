package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class BlockEsp extends Module {

    public final BlockListSetting targets = this.addSetting(new BlockListSetting("Target Blocks", "Pick which blocks to highlight"));

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Zerio box style", "Outline", "Outline", "Full"));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Zerio screen-space tracers to nearby blocks", false));

    public final NumberSetting highlightAlpha = this.addSetting(new NumberSetting("Highlight Alpha", "Box opacity", 255.0, 0.0, 255.0, 5.0));

    public final NumberSetting rangeExtraChunks = this.addSetting(new NumberSetting("Range Extra Chunks", "Extra scan radius beyond render distance", 1.0, 0.0, 4.0, 1.0));

    public BlockEsp() {
        super("BlockESP", "Highlights chosen blocks through walls", Category.RENDER);
        this.targets.seedDefaults();
    }

    @Override
    public void onTick() {
        BlockEspScanner.scan(this);
    }

    @Override
    protected void onDisable() {
        BlockEspScanner.clear();
    }
}
