package com.zenya.utils.schematic.addon;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.StringJoiner;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.command.argument.BlockArgumentParser;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.nbt.NbtIo;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.block.enums.SlabType;

public final class SchematicPlan {
    public final List<Cell> cells;
    public final List<Cell> automaticCells;
    public final java.util.Map<Cell,String> manualTasks;
    public final java.util.Map<Cell,SchematicSupport.Assessment> tasks;
    public final java.util.Map<Cell,String> optionalDataTasks;
    public final java.util.Map<Cell,String> retryReasons = new LinkedHashMap<>();
    private final DependencyPasses<Cell> dependencies = new DependencyPasses<>();
    public record RetryState(int retryCount,String lastFailureReason,long lastAttemptTick,
        List<BlockPos> dependencyPositions,List<BlockState> lastObservedWorldState,boolean permanentFailure,
        int unchangedFailures,BlockPos playerPosition,int availableItems) {}
    public final java.util.Map<Cell,RetryState> retryStates=new LinkedHashMap<>();
    private BlockPos buildOrigin;
    public record Environment(java.util.Map<BlockPos,BlockState> blocks,java.util.Map<net.minecraft.item.Item,Integer> inventory,
        net.minecraft.util.math.Vec3d playerPosition,boolean onGround) {}
    public int pass;
    public final int width;
    public final int height;
    public final int length;
    private final java.util.Map<BlockPos,Cell> byPosition;
    private boolean dryPhase;
    public SchematicPlan dryStructure(){
        var dry=new ArrayList<Cell>();
        for(var cell:automaticCells){var state=WaterPlacement.dryState(cell.state());if(!state.isAir())dry.add(new Cell(cell.offset(),state));}
        var result=new SchematicPlan(dry,width,height,length);result.dryPhase=true;return result;
    }
    public static boolean placementEquivalent(BlockState expected,BlockState actual){
        if(expected==null||actual==null||expected.getBlock()!=actual.getBlock())return false;
        // Wire connections and power are neighbor-derived live state. The
        // first wire in a circuit cannot already have the final schematic's
        // UP/SIDE/NONE arms; Minecraft recomputes them as adjacent machinery
        // and conductors are placed. Requiring the final arms up front makes
        // every non-trivial redstone layer impossible to start.
        if(expected.getBlock() instanceof net.minecraft.block.RedstoneWireBlock)return true;
        // A saved redstone build is a snapshot. Power, light, trigger and
        // extension states are outputs of the completed circuit, rather than
        // properties a player chooses while placing a block. Compare every
        // structural property (facing, delay, mode, half, shape, etc.) while
        // ignoring only those live circuit outputs. This lets the machine be
        // assembled in a different activation phase without accepting a
        // wrongly oriented component.
        var expectedEntries=expected.getEntries();
        var actualEntries=actual.getEntries();
        for(var entry:expectedEntries.entrySet()){
            String name=entry.getKey().getName();
            if(runtimeRedstoneProperty(name)||neighborDerivedProperty(expected.getBlock(),name))continue;
            if(!java.util.Objects.equals(entry.getValue(),actualEntries.get(entry.getKey())))return false;
        }
        return true;
    }

    private static boolean runtimeRedstoneProperty(String name){
        return switch(name){
            case "powered","power","lit","triggered","enabled","crafting","extended","short"->true;
            default->false;
        };
    }

    private static boolean neighborDerivedProperty(Block block,String name){
        if(block instanceof net.minecraft.block.StairsBlock&&name.equals("shape"))return true;
        if(block instanceof net.minecraft.block.WallBlock)
            return name.equals("north")||name.equals("east")||name.equals("south")||name.equals("west")||name.equals("up");
        if(block instanceof net.minecraft.block.FenceBlock||block instanceof net.minecraft.block.PaneBlock)
            return name.equals("north")||name.equals("east")||name.equals("south")||name.equals("west");
        if(block instanceof net.minecraft.block.TripwireBlock)
            return name.equals("north")||name.equals("east")||name.equals("south")||name.equals("west")||name.equals("attached");
        return false;
    }

    SchematicPlan(List<Cell> cells, int width, int height, int length) {
        this.cells = List.copyOf(cells);
        var positions=new HashMap<BlockPos,Cell>();
        for(var cell:cells)positions.put(cell.offset(),cell);
        this.byPosition=java.util.Map.copyOf(positions);
        var automatic=new ArrayList<Cell>(); var manual=new LinkedHashMap<Cell,String>();
        var assessments=new LinkedHashMap<Cell,SchematicSupport.Assessment>(); var optional=new LinkedHashMap<Cell,String>();
        for(var cell:cells){
            var assessment=SchematicSupport.assess(cell.state());
            String invalid="";
            if(assessment.automatic() && ChestJoinRules.isDouble(cell.state()) && partner(cell)==null)
                invalid="Double chest is missing its matching half";
            if(assessment.automatic() && isLinked(cell) && !validLinkedPair(cell))
                invalid="Linked block is missing a matching partner state; repair the schematic";
            if(!invalid.isEmpty()) assessment=new SchematicSupport.Assessment(SchematicSupport.TaskType.MANUAL_ONLY,invalid,"");
            assessments.put(cell,assessment);
            if(assessment.automatic()) automatic.add(cell);
            else if(assessment.type()==SchematicSupport.TaskType.MANUAL_ONLY) manual.put(cell,assessment.reason());
            if(assessment.automatic() && !assessment.optionalData().isEmpty()) optional.put(cell,assessment.optionalData());
        }
        automaticCells=List.copyOf(automatic); manualTasks=java.util.Collections.unmodifiableMap(manual);
        tasks=java.util.Collections.unmodifiableMap(assessments); optionalDataTasks=java.util.Collections.unmodifiableMap(optional);
        this.width = width;
        this.height = height;
        this.length = length;
    }

    public static SchematicPlan load(Path file) throws Exception {
        return SchematicPlan.load(file, (RegistryWrapper.Impl<Block>)MinecraftClient.getInstance().world.getRegistryManager().getOrThrow(RegistryKeys.BLOCK));
    }

    public static SchematicPlan load(Path file, RegistryWrapper.Impl<Block> lookup) throws Exception {
        if (file.getFileName().toString().toLowerCase(java.util.Locale.ROOT).endsWith(".litematic")) {
            if (!net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("litematica"))
                throw new IOException("Install Litematica and MaLiLib for Minecraft 1.21.11 to load .litematic files.");
            return LitematicaBridge.load(file);
        }
        int l;
        int h;
        int w;
        if (Files.size(file) > 0x1000000L) {
            throw new IOException("Schematic compressed size exceeds 16 MiB.");
        }
        NbtCompound root = NbtIo.readCompressed((Path)file, (NbtSizeTracker)NbtSizeTracker.of((long)0x4000000L));
        if (root.contains("Schematic")) {
            root = root.getCompoundOrEmpty("Schematic");
        }
        ArrayList<Cell> cells = new ArrayList<Cell>();
        if (root.contains("Version")) {
            int index;
            NbtCompound blocks;
            int version = root.getInt("Version", -1);
            if (version != 2 && version != 3) {
                throw new IOException("Supported Sponge versions: 2 and 3.");
            }
            w = Short.toUnsignedInt(root.getShort("Width", (short)0));
            h = Short.toUnsignedInt(root.getShort("Height", (short)0));
            l = Short.toUnsignedInt(root.getShort("Length", (short)0));
            SchematicPlan.validateSize(w, h, l);
            NbtCompound compoundTag = blocks = version == 3 ? root.getCompoundOrEmpty("Blocks") : root;
            if (!root.getListOrEmpty("Entities").isEmpty()) {
                throw new IOException("Entity placement is unsupported; export without entities. Block-entity data is tracked as optional setup.");
            }
            NbtCompound palette = blocks.getCompoundOrEmpty("Palette");
            HashMap<Integer, BlockState> states = new HashMap<Integer, BlockState>();
            for (String key : palette.getKeys()) {
                index = (Integer)palette.getInt(key).orElseThrow();
                if (index >= 0 && states.put(index, BlockArgumentParser.block(lookup, (String)key, (boolean)false).blockState()) == null) continue;
                throw new IOException("Invalid or duplicate palette index.");
            }
            byte[] data = (byte[])blocks.getByteArray(version == 3 ? "Data" : "BlockData").orElseThrow();
            int cursor = 0;
            for (index = 0; index < w * h * l; ++index) {
                int b;
                int id = 0;
                int shift = 0;
                do {
                    if (cursor >= data.length || shift >= 35) {
                        throw new IOException("Invalid schematic block data.");
                    }
                    b = data[cursor++] & 0xFF;
                    if (shift == 28 && (b & 0xF8) != 0) {
                        throw new IOException("Palette index overflow.");
                    }
                    id |= (b & 0x7F) << shift;
                    shift += 7;
                } while ((b & 0x80) != 0);
                BlockState state = (BlockState)states.get(id);
                if (state == null) {
                    throw new IOException("Unknown palette index " + id);
                }
                SchematicPlan.add(cells, new BlockPos(index % w, index / (w * l), index / w % l), state);
            }
            if (cursor != data.length) {
                throw new IOException("Unexpected trailing block data.");
            }
        } else if (root.contains("palette") && root.contains("blocks")) {
            NbtList size = root.getListOrEmpty("size");
            if (size.size() != 3) {
                throw new IOException("Invalid structure size.");
            }
            w = size.getInt(0, 0);
            h = size.getInt(1, 0);
            l = size.getInt(2, 0);
            SchematicPlan.validateSize(w, h, l);
            if (!root.getListOrEmpty("entities").isEmpty()) {
                throw new IOException("Structure entities are unsupported.");
            }
            NbtList palette = root.getListOrEmpty("palette");
            ArrayList<BlockState> states = new ArrayList<BlockState>();
            for (int i = 0; i < palette.size(); ++i) {
                NbtCompound entry = palette.getCompoundOrEmpty(i);
                String name = (String)entry.getString("Name").orElseThrow();
                NbtCompound properties = entry.getCompoundOrEmpty("Properties");
                StringJoiner values = new StringJoiner(",", "[", "]");
                for (String key : properties.getKeys()) {
                    values.add(key + "=" + (String)properties.getString(key).orElseThrow());
                }
                states.add(BlockArgumentParser.block(lookup, (String)(name + (properties.isEmpty() ? "" : values.toString())), (boolean)false).blockState());
            }
            HashSet<BlockPos> seen = new HashSet<BlockPos>();
            NbtList blocks = root.getListOrEmpty("blocks");
            for (int i = 0; i < blocks.size(); ++i) {
                NbtCompound block = blocks.getCompoundOrEmpty(i);
                NbtList p = block.getListOrEmpty("pos");
                if (p.size() != 3) {
                    throw new IOException("Invalid block position.");
                }
                BlockPos pos = new BlockPos(p.getInt(0, -1), p.getInt(1, -1), p.getInt(2, -1));
                if (pos.getX() < 0 || pos.getX() >= w || pos.getY() < 0 || pos.getY() >= h || pos.getZ() < 0 || pos.getZ() >= l || !seen.add(pos)) {
                    throw new IOException("Invalid or duplicate structure position.");
                }
                int id = block.getInt("state", -1);
                if (id < 0 || id >= states.size()) {
                    throw new IOException("Invalid state index.");
                }
                SchematicPlan.add(cells, pos, (BlockState)states.get(id));
            }
        } else {
            throw new IOException("Use Sponge .schem v2/v3 or vanilla structure .nbt. Legacy numeric .schematic and .litematic need conversion.");
        }
        if (cells.isEmpty()) {
            throw new IOException("Schematic has no placeable blocks.");
        }
        cells.sort(Comparator.comparingInt(cell -> cell.offset().getY()));
        return new SchematicPlan(cells, w, h, l);
    }

    static void validateSize(int w, int h, int l) throws IOException {
        if (w < 1 || h < 1 || l < 1 || w > 512 || h > 384 || l > 512 || (long)w * (long)h * (long)l > 16_777_216L) {
            throw new IOException("Limit: 16,777,216 cells; 512 blocks horizontally and 384 vertically.");
        }
    }

    private static void add(List<Cell> cells, BlockPos pos, BlockState state) throws IOException {
        if (state.isAir()) {
            return;
        }
        cells.add(new Cell(pos, state));
    }

    public void validateBuildable() throws IOException {
        if(automaticCells.isEmpty())throw new IOException("No automatic placement tasks. Open Manual Tasks.");
    }

    private Cell partner(Cell cell){
        if(!ChestJoinRules.isDouble(cell.state()))return null;
        var desired=cell.state();
        var mate=byPosition.get(cell.offset().offset(ChestJoinRules.partnerDirection(desired.get(net.minecraft.block.ChestBlock.FACING),desired.get(net.minecraft.block.ChestBlock.CHEST_TYPE))));
        return mate!=null&&ChestJoinRules.isMatchingPair(desired,mate.state())?mate:null;
    }

    /** A double chest's first block is temporarily SINGLE until its intended partner is placed. */
    public boolean matchesDuringBuild(Cell cell,BlockPos origin,BlockState actual){
        if(placementEquivalent(cell.state(),actual) || dryPhase&&WaterPlacement.dryMatches(cell.state(),actual))return true;
        if(!ChestJoinRules.isPendingHalf(cell.state(),actual))return false;
        var mate=partner(cell);
        var world=MinecraftClient.getInstance().world;
        return mate!=null&&world!=null&&world.isChunkLoaded(origin.add(mate.offset()))&&world.getBlockState(origin.add(mate.offset())).isAir();
    }

    public LinkedHashMap<Item, Integer> remaining(BlockPos origin, int layer) {
        return remaining(origin,layer,true);
    }
    public LinkedHashMap<Item, Integer> remaining(BlockPos origin, int layer,boolean allowPendingChest) {
        return new LinkedHashMap<>(MaterialRequirementService.calculate(this,origin,layer,allowPendingChest).counts());
    }

    public boolean isLinked(Cell cell) {
        return cell.state().contains(Properties.DOUBLE_BLOCK_HALF) || cell.state().getBlock() instanceof net.minecraft.block.BedBlock;
    }
    public boolean linkedSecondary(Cell cell) {
        return cell.state().contains(Properties.DOUBLE_BLOCK_HALF) && cell.state().get(Properties.DOUBLE_BLOCK_HALF)==net.minecraft.block.enums.DoubleBlockHalf.UPPER
            || cell.state().getBlock() instanceof net.minecraft.block.BedBlock && cell.state().get(Properties.BED_PART)==net.minecraft.block.enums.BedPart.HEAD;
    }
    private Cell linkedPartner(Cell cell) {
        if(cell.state().contains(Properties.DOUBLE_BLOCK_HALF)) return byPosition.get(cell.offset().add(0,linkedSecondary(cell)?-1:1,0));
        if(cell.state().getBlock() instanceof net.minecraft.block.BedBlock)
            return byPosition.get(cell.offset().offset(net.minecraft.block.BedBlock.getOppositePartDirection(cell.state())));
        return null;
    }
    private boolean validLinkedPair(Cell cell) {
        var mate=linkedPartner(cell);
        if(mate==null || mate.state().getBlock()!=cell.state().getBlock() || linkedSecondary(mate)==linkedSecondary(cell))return false;
        if(cell.state().contains(Properties.DOUBLE_BLOCK_HALF))return mate.state().with(Properties.DOUBLE_BLOCK_HALF,cell.state().get(Properties.DOUBLE_BLOCK_HALF)).equals(cell.state());
        return mate.state().with(Properties.BED_PART,cell.state().get(Properties.BED_PART)).equals(cell.state());
    }
    /** True when the world position belongs to this schematic. Movement uses
     * this to stay on its helper lane instead of climbing onto the layer that
     * is currently being assembled. */
    boolean plannedAt(BlockPos worldPosition, BlockPos origin) {
        return worldPosition != null && origin != null
                && byPosition.containsKey(worldPosition.subtract(origin));
    }
    /** Correct schematic full blocks are legitimate construction flooring. */
    boolean verifiedAt(BlockPos worldPosition,BlockPos origin){
        if(worldPosition==null||origin==null)return false;
        var cell=byPosition.get(worldPosition.subtract(origin));
        return cell!=null&&verified(cell,origin);
    }
    public java.util.Map<BlockPos,BlockState> expectedStates(Cell cell,BlockPos origin) {
        var states=new LinkedHashMap<BlockPos,BlockState>();
        states.put(origin.add(cell.offset()),cell.state());
        var mate=linkedPartner(cell);
        if(mate!=null)states.put(origin.add(mate.offset()),mate.state());
        return java.util.Map.copyOf(states);
    }
    public BlockPos chestPartner(Cell cell,BlockPos origin) {
        var mate=partner(cell);return mate==null?null:origin.add(mate.offset());
    }
    public boolean verified(Cell cell,BlockPos origin) {
        var world=MinecraftClient.getInstance().world;
        if(!world.isChunkLoaded(origin.add(cell.offset())))return false;
        var actual=world.getBlockState(origin.add(cell.offset()));
        if(!placementEquivalent(cell.state(),actual)&&!(dryPhase&&WaterPlacement.dryMatches(cell.state(),actual)))return false;
        var mate=linkedPartner(cell);
        return mate==null || world.isChunkLoaded(origin.add(mate.offset()))
                && placementEquivalent(mate.state(),world.getBlockState(origin.add(mate.offset())));
    }
    public static int units(BlockState state) {
        if(state.contains(Properties.PICKLES)) return state.get(Properties.PICKLES);
        if(state.contains(Properties.CANDLES)) return state.get(Properties.CANDLES);
        if(state.contains(Properties.EGGS)) return state.get(Properties.EGGS);
        if(state.contains(Properties.LAYERS)) return state.get(Properties.LAYERS);
        if(state.contains(Properties.SLAB_TYPE)) return state.get(Properties.SLAB_TYPE)==SlabType.DOUBLE?2:1;
        return 1;
    }
    public boolean intermediate(Cell cell,BlockState actual) {
        if(actual==null || actual.getBlock()!=cell.state().getBlock() || units(actual)>=units(cell.state()))return false;
        var normalized=actual;
        if(actual.contains(Properties.PICKLES))normalized=normalized.with(Properties.PICKLES,cell.state().get(Properties.PICKLES));
        if(actual.contains(Properties.CANDLES))normalized=normalized.with(Properties.CANDLES,cell.state().get(Properties.CANDLES));
        if(actual.contains(Properties.EGGS))normalized=normalized.with(Properties.EGGS,cell.state().get(Properties.EGGS));
        if(actual.contains(Properties.LAYERS))normalized=normalized.with(Properties.LAYERS,cell.state().get(Properties.LAYERS));
        if(actual.contains(Properties.SLAB_TYPE))normalized=normalized.with(Properties.SLAB_TYPE,cell.state().get(Properties.SLAB_TYPE));
        return normalized.equals(cell.state());
    }
    public int materialUnits(Cell cell,BlockState actual) { if(BlockStateAdjustment.canAdjust(cell.state(),actual))return 0; return units(cell.state())-(intermediate(cell,actual)?units(actual):0); }
    public boolean predictionMatches(Cell cell,BlockPos origin,BlockState state) {
        return state!=null && (matchesDuringBuild(cell,origin,state) || intermediate(cell,state) || BlockStateAdjustment.canAdjust(cell.state(),state));
    }
    public int priority(Cell cell){
        var block=cell.state().getBlock();
        if(block instanceof net.minecraft.block.AbstractSignBlock || cell.state().contains(Properties.CANDLES)
            || cell.state().contains(Properties.EGGS)||cell.state().contains(Properties.PICKLES))return 5;
        if(isLinked(cell))return 4;
        String id=net.minecraft.registry.Registries.BLOCK.getId(block).getPath();
        if(id.contains("wall_")||id.contains("hanging_")||block instanceof net.minecraft.block.WallMountedBlock)return 3;
        if(cell.state().contains(Properties.SLAB_TYPE)||block instanceof net.minecraft.block.StairsBlock)return 2;
        return 1;
    }
    public List<Cell> passCells() {
        return automaticCells.stream().filter(c->!linkedSecondary(c) && dependencies.eligible(c) && retryReady(c))
            .sorted(Comparator.comparingInt(this::priority)).toList();
    }
    private boolean retryReady(Cell cell){
        var prior=retryStates.get(cell);
        if(prior==null||prior.unchangedFailures()<3)return true;
        var client=MinecraftClient.getInstance();
        if(!client.player.getBlockPos().equals(prior.playerPosition()) || MaterialRequirementService.snapshot().count(cell.item())!=prior.availableItems())return true;
        for(int i=0;i<prior.dependencyPositions().size();i++){
            var pos=prior.dependencyPositions().get(i);
            if(!client.world.isChunkLoaded(pos)||!client.world.getBlockState(pos).equals(prior.lastObservedWorldState().get(i)))return true;
        }
        return false;
    }
    private List<BlockPos> dependencyPositions(Cell cell){
        var positions=new ArrayList<BlockPos>();var at=buildOrigin.add(cell.offset());positions.add(at);
        for(var direction:net.minecraft.util.math.Direction.values())positions.add(at.offset(direction));
        return List.copyOf(positions);
    }
    public void defer(Cell cell,String reason) {
        dependencies.defer(cell);retryReasons.put(cell,reason);
        if(buildOrigin==null)return;
        var world=MinecraftClient.getInstance().world;
        var positions=dependencyPositions(cell);var observed=new ArrayList<BlockState>();
        for(var pos:positions)observed.add(world.getBlockState(pos));
        var previous=retryStates.get(cell);
        var playerPos=MinecraftClient.getInstance().player.getBlockPos();
        int available=MaterialRequirementService.snapshot().count(cell.item());
        boolean unchanged=previous!=null&&previous.lastFailureReason().equals(reason)&&previous.lastObservedWorldState().equals(observed)
            &&previous.playerPosition().equals(playerPos)&&previous.availableItems()==available;
        var state=new RetryState(previous==null?1:previous.retryCount()+1,reason,world.getTime(),positions,List.copyOf(observed),false,
            unchanged?previous.unchangedFailures()+1:1,playerPos,available);
        retryStates.put(cell,state);
        org.slf4j.LoggerFactory.getLogger("Auto Builder Retry").info("{} @ {} retry={} reason={} dependency={} expected={} actual={} lastAttemptTick={} permanentFailure={}",
            net.minecraft.registry.Registries.BLOCK.getId(cell.state().getBlock()),buildOrigin.add(cell.offset()).toShortString(),state.retryCount(),reason,positions,cell.state(),observed.getFirst(),state.lastAttemptTick(),false);
    }
    public void resetPasses(BlockPos origin) { buildOrigin=origin;dependencies.reset();pass=0;retryReasons.clear();retryStates.clear(); }
    public void dependenciesChanged(){
        // Preserve diagnostic history while waking cooled tasks after access/world changes.
        retryStates.replaceAll((cell,r)->new RetryState(r.retryCount(),r.lastFailureReason(),r.lastAttemptTick(),
            r.dependencyPositions(),r.lastObservedWorldState(),r.permanentFailure(),0,r.playerPosition(),r.availableItems()));
    }
    public void nextPass() { dependencies.advance();pass=dependencies.pass(); }
    /** Includes supports and the local walking corridor, so changes wake an idle build. */
    public Environment environment(BlockPos origin){
        var client=MinecraftClient.getInstance();var world=client.world;
        var positions=new HashSet<BlockPos>();
        for(var cell:automaticCells){
            var at=origin.add(cell.offset());positions.add(at);
            for(var direction:net.minecraft.util.math.Direction.values())positions.add(at.offset(direction));
        }
        var playerPos=client.player.getBlockPos();
        for(int x=-4;x<=4;x++)for(int z=-4;z<=4;z++)for(int y=-2;y<=3;y++)positions.add(playerPos.add(x,y,z));
        var states=new HashMap<BlockPos,BlockState>();
        for(var pos:positions)if(world.isChunkLoaded(pos))states.put(pos,world.getBlockState(pos));
        var exact=client.player.getEntityPos();
        var observedPosition=new net.minecraft.util.math.Vec3d(Math.round(exact.x*8)/8.0,Math.round(exact.y*8)/8.0,Math.round(exact.z*8)/8.0);
        return new Environment(java.util.Map.copyOf(states),MaterialRequirementService.snapshot().counts(),observedPosition,client.player.isOnGround());
    }
    public int automaticCompleted(BlockPos origin) { return (int)automaticCells.stream().filter(c->verified(c,origin)).count(); }
    public int retryCount(BlockPos origin) { return (int)automaticCells.stream().filter(c->!linkedSecondary(c)&&!verified(c,origin)
        && (tasks.get(c).type()==SchematicSupport.TaskType.RETRY_REQUIRED || retryReasons.containsKey(c))).count(); }
    public long skippedCount() { return (long)width*height*length-cells.size()+tasks.values().stream().filter(a->a.type()==SchematicSupport.TaskType.SKIPPED).count(); }

    /** Placement may replace dry vegetation; liquids still require explicit setup. */
    public static boolean openForPlacement(BlockState state) {
        return openForPlacement(state.isAir(), state.isReplaceable(), !state.getFluidState().isEmpty());
    }
    public static boolean openForPlacement(boolean air, boolean replaceable, boolean fluid) {
        return air || replaceable && !fluid;
    }
    public List<String> obstructions(BlockPos origin) {
        var result = new ArrayList<String>();
        var world = MinecraftClient.getInstance().world;
        for (var cell : automaticCells) {
            var pos = origin.add(cell.offset());
            if (!world.isChunkLoaded(pos)) { result.add("Unloaded position at " + pos.toShortString()); continue; }
            var actual = world.getBlockState(pos);
            if (!matchesDuringBuild(cell, origin, actual) && !intermediate(cell,actual) && !openForPlacement(actual))
                result.add(net.minecraft.registry.Registries.BLOCK.getId(actual.getBlock()) + " at " + pos.toShortString()
                    + " → needs " + net.minecraft.registry.Registries.BLOCK.getId(cell.state().getBlock()));
        }
        return result;
    }

    public record Cell(BlockPos offset, BlockState state) {
        public Item item() {
            return WaterPlacement.source(state)?net.minecraft.item.Items.WATER_BUCKET:WaterPlacement.structuralItem(state);
        }
    }
}
