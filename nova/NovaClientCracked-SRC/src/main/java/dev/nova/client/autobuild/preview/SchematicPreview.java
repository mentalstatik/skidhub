package dev.nova.client.autobuild.preview;

import dev.nova.client.autobuild.schematic.MaterialPalette;
import fi.dy.masa.litematica.config.Configs;
import fi.dy.masa.litematica.data.DataManager;
import fi.dy.masa.litematica.data.SchematicHolder;
import fi.dy.masa.litematica.schematic.LitematicaSchematic;
import fi.dy.masa.litematica.schematic.container.LitematicaBlockStateContainer;
import fi.dy.masa.litematica.schematic.placement.SchematicPlacement;
import fi.dy.masa.litematica.schematic.placement.SchematicPlacementManager;
import fi.dy.masa.litematica.selection.AreaSelection;
import fi.dy.masa.litematica.selection.Box;
import fi.dy.masa.malilib.util.LayerMode;
import fi.dy.masa.malilib.util.LayerRange;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public final class SchematicPreview {
    private static final String C = "main";
    private static SchematicPlacement A;
    private static LitematicaSchematic B;

    private SchematicPreview() {
    }

    public static boolean A() {
        return A != null;
    }

    public static String A(MaterialPalette materialPalette, BlockPos blockPos) {
        if (A != null) {
            SchematicPreview.B();
            return "Preview disabled.";
        }
        return SchematicPreview.B(materialPalette, blockPos);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void B() {
        try {
            SchematicPlacementManager schematicPlacementManager = DataManager.getSchematicPlacementManager();
            if (A != null) {
                boolean bl = schematicPlacementManager.removeSchematicPlacement(A);
            }
            if (B != null) {
                boolean bl = SchematicHolder.getInstance().removeSchematic(B);
            }
            SchematicPreview.A(schematicPlacementManager);
            DataManager.getRenderLayerRange().setLayerMode(LayerMode.ALL);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        A = null;
        B = null;
    }

    public static void C() {
        try {
            SchematicPreview.A(DataManager.getSchematicPlacementManager());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        A = null;
        B = null;
    }

    private static String B(MaterialPalette materialPalette, BlockPos blockPos) {
        boolean bl;
        int n = materialPalette.D;
        int n2 = materialPalette.Q;
        int n3 = materialPalette.F;
        if (materialPalette.A == null || materialPalette.D <= 0 || materialPalette.Q <= 0 || materialPalette.F <= 0) {
            return "Preview failed: empty schematic.";
        }
        AreaSelection areaSelection = new AreaSelection();
        areaSelection.setName("autobuild_preview");
        areaSelection.setExplicitOrigin(BlockPos.ORIGIN);
        BlockPos blockPos2 = BlockPos.ORIGIN;
        BlockPos blockPos3 = new BlockPos(materialPalette.D - 1, materialPalette.Q - 1, materialPalette.F - 1);
        Box box = new Box(blockPos2, blockPos3, C);
        boolean bl2 = areaSelection.addSubRegionBox(box, false);
        LitematicaSchematic litematicaSchematic = LitematicaSchematic.createEmptySchematic(areaSelection, "autobuild");
        if (litematicaSchematic == null) {
            return "Preview failed: could not create schematic.";
        }
        LitematicaBlockStateContainer litematicaBlockStateContainer = litematicaSchematic.getSubRegionContainer(C);
        if (litematicaBlockStateContainer == null) {
            return "Preview failed: no block container.";
        }
        int n4 = 0;
        Iterator<MaterialPalette.State> iterator = materialPalette.D().iterator();
        while (bl = iterator.hasNext()) {
            MaterialPalette.State state = iterator.next();
            int n5 = state.A;
            int n6 = state.D;
            int n7 = state.C;
            BlockState blockState = state.B;
            litematicaBlockStateContainer.set(n5, n6, n7, blockState);
            ++n4;
        }
        String string = materialPalette.B;
        litematicaSchematic.getMetadata().setName(string);
        SchematicHolder.getInstance().addSchematic(litematicaSchematic, false);
        SchematicPlacement schematicPlacement = SchematicPlacement.createFor(litematicaSchematic, blockPos, "autobuild: " + materialPalette.B, true, true);
        Configs.Visuals.ENABLE_RENDERING.setBooleanValue(true);
        Configs.Visuals.ENABLE_SCHEMATIC_RENDERING.setBooleanValue(true);
        Configs.Visuals.ENABLE_SCHEMATIC_BLOCKS.setBooleanValue(true);
        SchematicPlacementManager schematicPlacementManager = DataManager.getSchematicPlacementManager();
        SchematicPreview.A(schematicPlacementManager);
        schematicPlacementManager.addSchematicPlacement(schematicPlacement, false);
        schematicPlacementManager.setSelectedSchematicPlacement(schematicPlacement);
        schematicPlacementManager.markChunksForRebuild(schematicPlacement);
        A = schematicPlacement;
        B = litematicaSchematic;
        SchematicPreview.A(blockPos.getY());
        String string2 = materialPalette.E() ? " [MapArt]" : "";
        return "Litematica preview (layer-by-layer): " + n + "x" + n2 + "x" + n3 + ", " + n4 + " blocks" + string2 + " at " + blockPos.toShortString();
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private static void A(SchematicPlacementManager manager) {
        if (manager == null) return;
        for (SchematicPlacement placement : new ArrayList<>(manager.getAllSchematicsPlacements())) {
            if (placement != null && placement.getName() != null && placement.getName().startsWith("autobuild:")) {
                LitematicaSchematic schematic = placement.getSchematic();
                manager.removeSchematicPlacement(placement);
                if (schematic != null) SchematicHolder.getInstance().removeSchematic(schematic);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void A(int n) {
        if (A == null) {
            return;
        }
        try {
            LayerRange layerRange = DataManager.getRenderLayerRange();
            layerRange.setLayerMode(LayerMode.SINGLE_LAYER);
            layerRange.setLayerSingle(n);
            DataManager.getSchematicPlacementManager().markChunksForRebuild(A);
            return;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

