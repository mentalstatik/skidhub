package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class StorageEsp extends Module {

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Box style — hollow outline or translucent fill", "Outline", "Outline", "Full"));

    public final NumberSetting range = this.addSetting(new NumberSetting("Range", "Max distance a container is highlighted", 128.0, 16.0, 256.0, 8.0));

    public final NumberSetting highlightAlpha = this.addSetting(new NumberSetting("Highlight Alpha", "Box opacity (0-255)", 200.0, 0.0, 255.0, 1.0));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Thin lines from the crosshair to nearby containers", false));

    public final ItemListSetting containers = this.addSetting(new ItemListSetting("Containers", "Which container types to highlight"));

    public final BoolSetting hideOpened;

    private final Set<Long> interactedBlocks = new HashSet<>();

    public StorageEsp() {
        super("StorageESP", "Highlights chests, barrels, shulkers", Category.RENDER);
        for (StorageType storageType : StorageType.values()) {
            this.containers.add(storageType.key, storageType.label, storageType.icon, storageType.enabledByDefault, storageType.color);
        }
        this.hideOpened = this.addSetting(new BoolSetting("Hide Opened", "Don't highlight containers you've already opened", false));
    }

    public boolean isTypeEnabled(StorageType storageType2) {
        return this.containers.isEnabled(storageType2.key);
    }

    public int colorFor(StorageType storageType3) {
        return this.containers.color(storageType3.key);
    }

    public boolean hideOpened() {
        return this.hideOpened.get();
    }

    public boolean isInteracted(int x, int y, int value) {
        return !this.interactedBlocks.isEmpty() && this.interactedBlocks.contains(BlockPos.asLong(x, y, value));
    }

    public void trackInteraction(BlockPos pos) {
        if (pos != null) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.world != null) {
                this.interactedBlocks.add(pos.asLong());
                BlockEntity blockEntity = client.world.getBlockEntity(pos);
                if (blockEntity instanceof ChestBlockEntity) {
                    BlockState blockState = client.world.getBlockState(pos);
                    if (blockState.getBlock() instanceof ChestBlock) {
                        ChestType chestType = (ChestType) blockState.get(ChestBlock.CHEST_TYPE);
                        if (chestType != ChestType.field_12569) {
                            Direction direction = (Direction) blockState.get(ChestBlock.FACING);
                            BlockPos adjacentPos = pos.offset(chestType == ChestType.field_12574 ? direction.rotateYClockwise() : direction.rotateYCounterclockwise());
                            this.interactedBlocks.add(adjacentPos.asLong());
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void onEnable() {
        this.interactedBlocks.clear();
        StorageEspScanner.clear();
    }

    @Override
    public void onTick() {
        StorageEspScanner.scan(this);
    }

    @Override
    protected void onDisable() {
        StorageEspScanner.clear();
    }
}
