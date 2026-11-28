package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.block.Blocks;

public class SpawnerNametags extends Module {

    public final BoolSetting nametag = this.addSetting(new BoolSetting("Nametag", "Floating type + distance label", true));

    public final BoolSetting box = this.addSetting(new BoolSetting("Box", "Through-wall box on the spawner", true));

    public final BoolSetting rangeRing = this.addSetting(new BoolSetting("Range Ring", "Draw the 16-block activation ring", true));

    public final BoolSetting distance = this.addSetting(new BoolSetting("Distance", "Append the distance in blocks", true));

    public final NumberSetting opacity = this.addSetting(new NumberSetting("Opacity", "Nametag transparency", 100.0, 10.0, 100.0, 5.0, "%"));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Thin lines from the crosshair to nearby spawners", false));

    public final BlockPositionScanner scan = new BlockPositionScanner(value -> value.isOf(Blocks.field_10260) || value.isOf(Blocks.field_47336), 12, 8, 400, 96.0);

    public SpawnerNametags() {
        super("SpawnerNametags", "Shows spawner type + activation range", Category.RENDER);
    }

    @Override
    public void onTick() {
        this.scan.scan();
    }

    @Override
    protected void onDisable() {
        this.scan.clear();
    }
}
