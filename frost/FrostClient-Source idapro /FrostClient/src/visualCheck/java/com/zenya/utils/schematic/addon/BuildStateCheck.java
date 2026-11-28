package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.block.*;
import net.minecraft.block.enums.*;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;

/** Real 1.21.11 block states, linked task ownership and material consumption. */
public final class BuildStateCheck {
    public static void main(String[] args) {
        net.minecraft.SharedConstants.createGameVersion();
        net.minecraft.Bootstrap.initialize();
        observerChecks();
        waterChecks();
        helperChecks();
        var repeater=Blocks.REPEATER.getDefaultState();
        require(BlockStateAdjustment.canAdjust(repeater.with(Properties.DELAY,4),repeater),"Repeater delay is a post-placement interaction");
        require(!BlockStateAdjustment.canAdjust(repeater.with(Properties.HORIZONTAL_FACING,Direction.EAST),repeater),"Wrong facing cannot be fixed by delay interaction");
        var comparator=Blocks.COMPARATOR.getDefaultState();
        require(BlockStateAdjustment.canAdjust(comparator.with(Properties.COMPARATOR_MODE,ComparatorMode.SUBTRACT),comparator),"Comparator mode can be toggled");
        require(BlockStateAdjustment.canAdjust(comparator.with(Properties.COMPARATOR_MODE,ComparatorMode.SUBTRACT).with(Properties.POWERED,true),comparator),"Comparator mode remains adjustable while the circuit is powered");
        require(SchematicPlan.placementEquivalent(comparator.with(Properties.POWERED,true),comparator),"Comparator power is a live circuit output");
        require(!SchematicPlan.placementEquivalent(comparator.with(Properties.HORIZONTAL_FACING,Direction.EAST),comparator),"Comparator facing remains structural");
        var lamp=Blocks.REDSTONE_LAMP.getDefaultState();
        require(SchematicPlan.placementEquivalent(lamp.with(Properties.LIT,true),lamp),"Redstone lamp activation does not stall structure verification");
        var daylight=Blocks.DAYLIGHT_DETECTOR.getDefaultState();
        require(BlockStateAdjustment.canAdjust(daylight.with(Properties.INVERTED,true),daylight),"Daylight detector inversion is restored with ordinary use");
        var stairs=Blocks.STONE_BRICK_STAIRS.getDefaultState();
        require(SchematicPlan.placementEquivalent(stairs.with(Properties.STAIR_SHAPE,StairShape.INNER_LEFT),stairs),"Stair corner shape may settle as neighboring stairs arrive");
        require(!SchematicPlan.placementEquivalent(stairs.with(Properties.HORIZONTAL_FACING,Direction.EAST),stairs),"Stair facing remains exact");
        var door=Blocks.OAK_DOOR.getDefaultState();
        require(BlockStateAdjustment.canAdjust(door.with(Properties.OPEN,true),door),"Wood door opens by use");
        var iron=Blocks.IRON_DOOR.getDefaultState();
        require(!BlockStateAdjustment.canAdjust(iron.with(Properties.OPEN,true),iron),"Iron door requires redstone");
        var slab=Blocks.SMOOTH_STONE_SLAB.getDefaultState();
        var cells=List.of(new SchematicPlan.Cell(new BlockPos(0,0,0),door),
                new SchematicPlan.Cell(new BlockPos(0,1,0),door.with(Properties.DOUBLE_BLOCK_HALF,DoubleBlockHalf.UPPER)),
                new SchematicPlan.Cell(new BlockPos(1,0,0),slab.with(Properties.SLAB_TYPE,SlabType.DOUBLE)),
                new SchematicPlan.Cell(new BlockPos(2,0,0),Blocks.CANDLE.getDefaultState().with(Properties.CANDLES,4)),
                new SchematicPlan.Cell(new BlockPos(3,0,0),Blocks.OAK_WALL_SIGN.getDefaultState()));
        var plan=new SchematicPlan(cells,4,2,1);
        var counts=MaterialRequirementService.total(plan).counts();
        require(counts.get(Blocks.OAK_DOOR.asItem())==1,"One item supplies both door halves");
        require(counts.get(Blocks.SMOOTH_STONE_SLAB.asItem())==2,"Double slab consumes two items");
        require(counts.get(Blocks.CANDLE.asItem())==4,"Candle quantity is counted");
        require(counts.get(Blocks.OAK_WALL_SIGN.asItem())==1,"Wall sign remains an automatic physical item");
        require(plan.optionalDataTasks.containsKey(cells.get(4)),"Sign text is separate from physical placement");
        require(plan.expectedStates(cells.getFirst(),BlockPos.ORIGIN).size()==2,"One task verifies both linked parts");
        require(plan.materialUnits(cells.get(2),slab)==1,"Existing half slab removes one remaining item");
        require(plan.materialUnits(new SchematicPlan.Cell(BlockPos.ORIGIN,repeater.with(Properties.DELAY,4)),repeater)==0,"Changing repeater delay buys no replacement block");
        require(DependencyResolver.supports(Blocks.OAK_WALL_SIGN.getDefaultState().with(Properties.HORIZONTAL_FACING,Direction.NORTH),BlockPos.ORIGIN).equals(Set.of(BlockPos.ORIGIN.south())),"Wall sign depends on its actual attachment");
        require(DependencyResolver.supports(Blocks.OAK_HANGING_SIGN.getDefaultState(),BlockPos.ORIGIN).equals(Set.of(BlockPos.ORIGIN.up())),"Ceiling sign depends on upper support");
        System.out.println("Builder real states: adjustments, attachments, linked ownership, optional text and material units passed.");
    }
    private static void observerChecks(){
        var observer=Blocks.OBSERVER.getDefaultState();
        for(var face:Direction.values()){
            var expected=observer.with(Properties.FACING,face);
            var hit=Vec3d.ZERO;var eye=Vec3d.of(face.getVector()).multiply(-3);
            require(MachineryPlacement.canAim(expected,eye,hit),"Observer detecting face follows the look direction: "+face);
            require(!MachineryPlacement.canAim(expected,eye.negate(),hit),"Opposite observer placement is rejected: "+face);
            require(SchematicPlan.placementEquivalent(expected,expected.with(Properties.POWERED,true)),"Observer pulse does not invalidate correct facing");
            require(!SchematicPlan.placementEquivalent(expected,expected.with(Properties.FACING,face.getOpposite())),"Observer output and detecting faces cannot be swapped");
            require(HelperBlocks.observerFacingMatches(expected,expected.with(Properties.POWERED,true)),"Helper verification accepts a pulse with exact facing: "+face);
            require(!HelperBlocks.observerFacingMatches(expected,expected.with(Properties.FACING,face.getOpposite())),"Helper verification rejects and retries the wrong facing: "+face);
        }
        try {
            var field=sun.misc.Unsafe.class.getDeclaredField("theUnsafe");field.setAccessible(true);
            var unsafe=(sun.misc.Unsafe)field.get(null);
            var context=(ObserverContext)unsafe.allocateInstance(ObserverContext.class);
            for(var facing:Direction.values()){
                context.look=facing;
                var nativeState=Blocks.OBSERVER.getPlacementState(context);
                require(nativeState.get(Properties.FACING)==MachineryPlacement.observerFacing(Vec3d.of(facing.getVector()).negate(),Vec3d.ZERO),"Predictor matches actual ObserverBlock.getPlacementState for "+facing);
            }
        }catch(ReflectiveOperationException ex){throw new AssertionError(ex);}
        require(BuilderMovement.allowedRise(.5,1)&&BuilderMovement.allowedRise(1,1),"Half slabs and one-block climbs are allowed");
        require(!BuilderMovement.allowedRise(1.5,1)&&!BuilderMovement.allowedRise(-2,1),"Unreachable rises and unsafe drops are rejected");
    }
    private static final class ObserverContext extends net.minecraft.item.ItemPlacementContext {
        Direction look;
        private ObserverContext(){super((net.minecraft.world.World)null,null,net.minecraft.util.Hand.MAIN_HAND,net.minecraft.item.ItemStack.EMPTY,new net.minecraft.util.hit.BlockHitResult(Vec3d.ZERO,Direction.UP,BlockPos.ORIGIN,false));}
        @Override public Direction getPlayerLookDirection(){return look;}
    }
    private static void waterChecks(){
        var region=WaterContainment.regions(List.of(BlockPos.ORIGIN,BlockPos.ORIGIN.east())).getFirst();
        require(region.boundary().size()==8,"Two adjacent source cells share their interior boundary");
        require(region.boundary().contains(new WaterContainment.Face(BlockPos.ORIGIN.down(),Direction.UP)),"Floor must hold water");
        require(region.boundary().stream().noneMatch(f->f.position().equals(BlockPos.ORIGIN.up())),"Open top is retained for bucket access");
        require(region.boundary().stream().noneMatch(f->region.cells().contains(f.position())),"Planned internal water cannot require a solid wall");
        require(WaterContainment.regions(List.of(BlockPos.ORIGIN,BlockPos.ORIGIN.east(3))).size()==2,"Separate containers cannot hide one another's leaks");
        var wet=Blocks.OAK_STAIRS.getDefaultState().with(Properties.WATERLOGGED,true).with(Properties.HORIZONTAL_FACING,Direction.EAST);
        var cauldron=Blocks.WATER_CAULDRON.getDefaultState().with(Properties.LEVEL_3,3);
        var cells=List.of(new SchematicPlan.Cell(BlockPos.ORIGIN,wet),new SchematicPlan.Cell(new BlockPos(2,0,0),Blocks.WATER.getDefaultState()),new SchematicPlan.Cell(new BlockPos(4,0,0),cauldron));
        var plan=new SchematicPlan(cells,5,1,1);var totals=MaterialRequirementService.total(plan).counts();
        require(plan.manualTasks.isEmpty()&&plan.automaticCells.size()==3,"Sources, waterlogged stairs and full cauldrons are automated");
        require(totals.get(net.minecraft.item.Items.WATER_BUCKET)==3,"Each water task reserves one full bucket");
        require(totals.get(net.minecraft.item.Items.OAK_STAIRS)==1&&totals.get(net.minecraft.item.Items.CAULDRON)==1,"Water-filled blocks also require their dry block items");
        require(!totals.containsKey(net.minecraft.item.Items.AIR),"Water does not create an AIR auction requirement");
        var dry=plan.dryStructure();
        require(dry.automaticCells.size()==2,"Dry structure excludes source water positions");
        require(dry.automaticCells.getFirst().state().get(Properties.HORIZONTAL_FACING)==Direction.EAST,"Water staging preserves block orientation");
        require(!dry.automaticCells.getFirst().state().get(Properties.WATERLOGGED),"The structural stage places a dry block");
        require(WaterPlacement.dryMatches(wet,wet.with(Properties.WATERLOGGED,false)),"Dry waterloggable block can be filled");
        require(!WaterPlacement.dryMatches(wet,wet.with(Properties.HORIZONTAL_FACING,Direction.WEST)),"Water cannot hide a wrong block orientation");
        require(WaterPlacement.dryMatches(cauldron,Blocks.CAULDRON.getDefaultState()),"Cauldron shell precedes water");
        var lavaPlan=new SchematicPlan(List.of(new SchematicPlan.Cell(BlockPos.ORIGIN,Blocks.LAVA_CAULDRON.getDefaultState())),1,1,1);
        var lavaMaterials=MaterialRequirementService.total(lavaPlan).counts();
        require(lavaPlan.manualTasks.isEmpty(),"Lava cauldron is an automatic shell and fill task");
        require(lavaMaterials.get(net.minecraft.item.Items.CAULDRON)==1&&lavaMaterials.get(net.minecraft.item.Items.LAVA_BUCKET)==1,"Lava cauldron reserves its shell and lava bucket");
        require(!lavaMaterials.containsKey(net.minecraft.item.Items.WATER_BUCKET),"Lava cauldron never purchases water");
        require(lavaPlan.dryStructure().cells.getFirst().state().isOf(Blocks.CAULDRON),"Lava cauldron is placed empty first");
        require(!SchematicSupport.assess(Blocks.LAVA.getDefaultState()).automatic(),"Lava remains an explicit unsupported fluid");
        require(!SchematicSupport.assess(Blocks.WATER.getDefaultState().with(Properties.LEVEL_15,3)).automatic(),"Flowing water is derived, never replaced with an incorrect source");
    }
    private static void helperChecks(){
        require(!HelperBlocks.clearSight(java.util.List.of(new BlockPos(0,1,0)),new net.minecraft.util.math.Vec3d(-1,1.5,.5),new net.minecraft.util.math.Vec3d(2,1.5,.5)),"Virtual helpers must not obstruct the final placement ray");
        require(HelperBlocks.clearSight(java.util.List.of(new BlockPos(0,0,0)),new net.minecraft.util.math.Vec3d(-1,1.5,.5),new net.minecraft.util.math.Vec3d(2,1.5,.5)),"A lower step leaves the placement ray clear");
        require(PlacementResolver.interactive(Blocks.HOPPER.getDefaultState()),"Placing against a hopper requires crouching");
        require(PlacementResolver.interactive(Blocks.REDSTONE_WIRE.getDefaultState()),"Placing on dust crouches instead of changing its shape");
        require(HelperBlocks.upwardObserver(Blocks.OBSERVER.getDefaultState().with(Properties.FACING,Direction.UP)),"Upward observer selects its dedicated support sequence");
        require(!HelperBlocks.upwardObserver(Blocks.OBSERVER.getDefaultState().with(Properties.FACING,Direction.DOWN)),"Downward observers do not use the upward sequence");
        var observerAt=new BlockPos(4,20,7);
        require(HelperBlocks.upwardObserverSupports(observerAt).equals(List.of(observerAt,observerAt.up(),observerAt.up(2))),"Upward observer builds exactly three vertical helpers before opening its slot");
        require(!HelperBlocks.stuckResetDue(HelperBlocks.STUCK_RESET_TICKS-1),"Helper strategy remains active before the 18-second deadline");
        require(HelperBlocks.stuckResetDue(HelperBlocks.STUCK_RESET_TICKS),"Helper strategy resets at the 18-second deadline");
        require(PlacementResolver.interactive(Blocks.CHEST.getDefaultState()),"Helper placement against storage also crouches");
        require(!PlacementResolver.interactive(Blocks.STONE.getDefaultState()),"Ordinary support does not need container bypass");
        var feet=new BlockPos(3,8,4);
        require(HelperBlocks.stepSupports(feet,1).equals(List.of(new BlockPos(3,6,4),new BlockPos(3,7,4))),"A rising helper step builds its bottom attachment before its top");
        require(HelperBlocks.stepSupports(feet,0).equals(List.of(feet.down())),"Level bridge adds only a supporting floor");
        require(HelperBlocks.removable(true,true,false,false,false),"Owned unchanged helper may be removed");
        require(!HelperBlocks.removable(false,true,false,false,false),"Existing world blocks are never helper cleanup targets");
        require(!HelperBlocks.removable(true,false,false,false,false),"A changed helper is not blindly broken");
        require(!HelperBlocks.removable(true,true,true,false,false),"Schematic positions remain protected");
        require(!HelperBlocks.removable(true,true,false,true,false),"Build attachment support cannot be removed");
        require(!HelperBlocks.removable(true,true,false,false,true),"Move off the helper before breaking the player's floor");
        require(com.zenya.utils.schematic.AuctionSession.acceptableStack(64,true),"Full helper stack accepted");
        require(!com.zenya.utils.schematic.AuctionSession.acceptableStack(1,true)&&!com.zenya.utils.schematic.AuctionSession.acceptableStack(63,true),"Cheap partial stacks cannot satisfy helper stack filter");
        require(com.zenya.utils.schematic.AuctionSession.acceptableStack(8,false),"Ordinary schematic material purchases still allow partial stacks");
        var item=net.minecraft.item.Items.STONE;
        var single=new com.zenya.utils.schematic.AuctionSession.Listing(0,item,1,
                com.zenya.utils.schematic.AuctionPrice.parse("$40K"),"single");
        var stack=new com.zenya.utils.schematic.AuctionSession.Listing(1,item,64,
                com.zenya.utils.schematic.AuctionPrice.parse("$70K"),"stack");
        require(com.zenya.utils.schematic.AuctionSession.bestValueOrder(40).compare(stack,single)<0,
                "A 70k stack beats repeated 40k singles when many units are required");
        require(com.zenya.utils.schematic.AuctionSession.bestValueOrder(1).compare(single,stack)<0,
                "A single unit requirement does not overbuy an expensive stack");
        var wire=Blocks.REDSTONE_WIRE.getDefaultState();
        var wireFinal=wire.with(Properties.EAST_WIRE_CONNECTION,net.minecraft.block.enums.WireConnection.UP)
                .with(Properties.WEST_WIRE_CONNECTION,net.minecraft.block.enums.WireConnection.SIDE)
                .with(Properties.POWER,15);
        require(SchematicPlan.placementEquivalent(wireFinal,wire),
                "Redstone connection arms and power are derived as neighboring circuit blocks arrive");
    }
    private static void require(boolean value,String message){if(!value)throw new AssertionError(message);}
}
